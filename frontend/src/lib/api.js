const BASE = import.meta.env.VITE_API_BASE || 'http://localhost:8080/api'


export async function getContest(id){
const r = await fetch(`${BASE}/contests/${id}`)
if(!r.ok) throw new Error('contest fetch failed')
return r.json()
}


export async function submitCode(payload){
const r = await fetch(`${BASE}/submissions`, {
method: 'POST', headers: { 'Content-Type':'application/json' },
body: JSON.stringify(payload)
})
if(!r.ok) throw new Error('submit failed')
return r.json()
}


export async function getSubmission(id){
const r = await fetch(`${BASE}/submissions/${id}`)
if(!r.ok) throw new Error('submission fetch failed')
return r.json()
}


export async function getLeaderboard(contestId){
const r = await fetch(`${BASE}/contests/${contestId}/leaderboard`)
if(!r.ok) throw new Error('leaderboard fetch failed')
return r.json()
}