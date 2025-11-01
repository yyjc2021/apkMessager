package p000X;

import java.util.concurrent.ConcurrentLinkedQueue;

/* renamed from: X.1Vj */
/* loaded from: classes2.dex */
public final class C31561Vj {
    public volatile boolean A03;
    public volatile boolean A04;
    public final ConcurrentLinkedQueue A01 = new ConcurrentLinkedQueue();
    public final Runnable A02 = new Runnable() { // from class: X.1Vk
        public static final String __redex_internal_original_name = "WorkMessagingPostTTRCExecutor$timeoutRunnable$1";

        public RunnableC31571Vk() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            C31561Vj.A00(this.A00);
        }
    };
    public final C273418w A00 = C273518x.A00(16424);

    /*  JADX ERROR: JadxRuntimeException in pass: ProcessVariables
        jadx.core.utils.exceptions.JadxRuntimeException: Method arg registers not loaded: X.1Vm.<init>(X.1Vj, java.util.List):void, class status: GENERATED_AND_UNLOADED
        	at jadx.core.dex.nodes.MethodNode.getArgRegs(MethodNode.java:291)
        	at jadx.core.dex.visitors.regions.variables.ProcessVariables$1.isArgUnused(ProcessVariables.java:146)
        	at jadx.core.dex.visitors.regions.variables.ProcessVariables$1.lambda$isVarUnused$0(ProcessVariables.java:131)
        	at jadx.core.utils.ListUtils.allMatch(ListUtils.java:194)
        	at jadx.core.dex.visitors.regions.variables.ProcessVariables$1.isVarUnused(ProcessVariables.java:131)
        	at jadx.core.dex.visitors.regions.variables.ProcessVariables$1.processBlock(ProcessVariables.java:82)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:64)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverse(DepthRegionTraversal.java:19)
        	at jadx.core.dex.visitors.regions.variables.ProcessVariables.removeUnusedResults(ProcessVariables.java:73)
        	at jadx.core.dex.visitors.regions.variables.ProcessVariables.visit(ProcessVariables.java:48)
        */
    public static final void A00(p000X.C31561Vj r6) {
        /*
            boolean r0 = r6.A03
            if (r0 != 0) goto L5e
            r0 = 1
            r6.A03 = r0
            r0 = 0
            r6.A04 = r0
            X.18w r0 = r6.A00
            X.0M4 r5 = r0.A00
            java.lang.Object r1 = r5.get()
            X.1CI r1 = (p000X.C1CI) r1
            java.lang.Runnable r0 = r6.A02
            r1.A05(r0)
            java.util.concurrent.ConcurrentLinkedQueue r4 = r6.A01
            java.util.ArrayList r3 = new java.util.ArrayList
            r3.<init>()
            java.util.ArrayList r2 = new java.util.ArrayList
            r2.<init>()
            java.util.Iterator r1 = r4.iterator()
            boolean r0 = r1.hasNext()
            if (r0 == 0) goto L39
            r1.next()
            java.lang.String r0 = "getCustomExecutor"
            java.lang.NullPointerException r0 = p000X.AnonymousClass001.A0R(r0)
            throw r0
        L39:
            r4.clear()
            java.util.Iterator r1 = r3.iterator()
            boolean r0 = r1.hasNext()
            if (r0 == 0) goto L50
            r1.next()
            java.lang.String r0 = "getTask"
            java.lang.NullPointerException r0 = p000X.AnonymousClass001.A0R(r0)
            throw r0
        L50:
            java.lang.Object r1 = r5.get()
            X.1CI r1 = (p000X.C1CI) r1
            X.1Vm r0 = new X.1Vm
            r0.<init>(r6)
            r1.A06(r0)
        L5e:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: p000X.C31561Vj.A00(X.1Vj):void");
    }
}
