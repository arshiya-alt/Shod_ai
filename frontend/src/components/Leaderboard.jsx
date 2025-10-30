export default function Leaderboard({ rows }){
return (
<div className="rounded-xl border bg-white p-4 shadow-sm">
<h3 className="mb-3 text-lg font-semibold">Leaderboard</h3>
<div className="overflow-x-auto">
<table className="min-w-full text-left text-sm">
<thead>
<tr className="border-b bg-gray-50">
<th className="px-3 py-2">#</th>
<th className="px-3 py-2">Handle</th>
<th className="px-3 py-2">Solved</th>
<th className="px-3 py-2">Penalty (ms)</th>
</tr>
</thead>
<tbody>
{rows?.map((r, i) => (
<tr key={r.handle} className="border-b last:border-0">
<td className="px-3 py-2">{i+1}</td>
<td className="px-3 py-2">{r.handle}</td>
<td className="px-3 py-2">{r.solved}</td>
<td className="px-3 py-2">{r.penaltyMillis}</td>
</tr>
))}
</tbody>
</table>
</div>
</div>
)
}