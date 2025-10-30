export default function ProblemCard({ problem }){
return (
<div className="rounded-xl border bg-white p-4 shadow-sm">
<h3 className="text-lg font-semibold">{problem.title}</h3>
<pre className="mt-2 whitespace-pre-wrap text-sm text-gray-700">{problem.statement}</pre>
</div>
)
}