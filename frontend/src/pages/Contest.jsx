import { useEffect, useMemo, useState } from 'react'
import { useParams } from 'react-router-dom'
import { getContest, submitCode, getSubmission, getLeaderboard } from '../lib/api'
import ProblemCard from '../components/ProblemCard'
import Leaderboard from '../components/Leaderboard'
import Editor from '../components/Editor'
import StatusBadge from '../components/StatusBadge'
const defaultJava = `import java.util.*;\npublic class Main{\n public static void main(String[] a){\n Scanner sc=new Scanner(System.in);\n long x=sc.nextLong(), y=sc.nextLong();\n System.out.print(x+y);\n }\n}`


export default function Contest(){
const { id: idParam } = useParams()
const id = useMemo(()=> Number(idParam||1), [idParam])


const [contest, setContest] = useState()
const [problemId, setProblemId] = useState()
const [source, setSource] = useState(defaultJava)
const [subId, setSubId] = useState()
const [status, setStatus] = useState()
const [lb, setLb] = useState([])
const [handle] = useState(()=> sessionStorage.getItem('handle') || 'coder01')

useEffect(()=>{ (async()=>{
const c = await getContest(id)
setContest(c)
if (c?.problems?.length) setProblemId(c.problems[0].id)
})() }, [id])


useEffect(()=>{
if (!subId) return
const t = setInterval(async()=>{
const s = await getSubmission(subId)
setStatus(s)
}, 2000)
return ()=> clearInterval(t)
}, [subId])


useEffect(()=>{
const t = setInterval(async()=>{
const rows = await getLeaderboard(id)
setLb(rows)
}, 20000)
;(async()=> setLb(await getLeaderboard(id)))()
return ()=> clearInterval(t)
}, [id])


async function onSubmit(){
const payload = { contestId:id, problemId, handle, language:'JAVA', sourceCode:source }
const res = await submitCode(payload)
setSubId(res.submissionId)
setStatus(res)
}


if(!contest) return <main className="p-6">Loading…</main>


return (
<main className="mx-auto max-w-6xl p-6 space-y-6">
<div className="flex items-center justify-between">
<h1 className="text-2xl font-bold">{contest.title}</h1>
<div className="text-sm text-gray-600">Contest #{id}</div>
</div>


<div className="grid gap-6 md:grid-cols-2">
<div className="space-y-4">
<div className="rounded-xl border bg-white p-4 shadow-sm">
<label className="text-sm font-medium text-gray-700">Problem</label>
<select className="mt-1 w-full rounded-lg border px-3 py-2"
value={problemId}
onChange={e=>setProblemId(Number(e.target.value))}>
{contest.problems.map(p=> (
<option key={p.id} value={p.id}>{p.title}</option>
))}
</select>
</div>

{contest.problems.filter(p=> p.id===problemId).map(p=> (
<ProblemCard key={p.id} problem={p} />
))}


<div className="space-y-3">
<div className="flex items-center justify-between">
<h3 className="text-lg font-semibold">Editor</h3>
<StatusBadge status={status?.verdict} />
</div>
<Editor value={source} onChange={setSource} />
<button onClick={onSubmit} className="rounded-lg bg-indigo-600 px-4 py-2 text-white hover:bg-indigo-700">Submit</button>
{status && <p className="text-sm text-gray-600">Submission #{status.submissionId} {status.elapsedMillis!=null && `(${status.elapsedMillis} ms)`}</p>}
</div>
</div>
<Leaderboard rows={lb} />
</div>
</main>
)
}