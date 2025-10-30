import { useState } from 'react'
import { useNavigate } from 'react-router-dom'


export default function Join(){
const [contestId, setContestId] = useState('1')
const [handle, setHandle] = useState('coder01')
const nav = useNavigate()


function onSubmit(e){
e.preventDefault()
sessionStorage.setItem('handle', handle)
nav(`/contest/${contestId}`)
}


return (
<main className="mx-auto max-w-xl p-6">
<h1 className="text-2xl font-bold">Join Contest</h1>
<form onSubmit={onSubmit} className="mt-6 space-y-4 rounded-xl border bg-white p-4 shadow-sm">
<div>
<label className="block text-sm font-medium text-gray-700">Contest ID</label>
<input className="mt-1 w-full rounded-lg border px-3 py-2" value={contestId} onChange={e=>setContestId(e.target.value)} />
</div>
<div>
<label className="block text-sm font-medium text-gray-700">Username</label>
<input className="mt-1 w-full rounded-lg border px-3 py-2" value={handle} onChange={e=>setHandle(e.target.value)} />
</div>
<button type="submit" className="rounded-lg bg-indigo-600 px-4 py-2 text-white hover:bg-indigo-700">Join</button>
</form>
</main>
)
}