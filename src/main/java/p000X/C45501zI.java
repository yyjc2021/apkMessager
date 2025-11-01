package p000X;

/* renamed from: X.1zI */
/* loaded from: classes2.dex */
public final class C45501zI {
    /*  JADX ERROR: JadxRuntimeException in pass: ProcessVariables
        jadx.core.utils.exceptions.JadxRuntimeException: Method arg registers not loaded: X.201.<init>(X.1zL, X.1zz, X.1zI, java.lang.String, int):void, class status: GENERATED_AND_UNLOADED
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
    public com.google.common.collect.ImmutableList A00(p000X.C45531zL r29, com.google.common.collect.ImmutableSet r30, java.lang.String r31) {
        /*
            r28 = this;
            r3 = r29
            X.1zJ r0 = r3.A00
            X.4Es r0 = r0.A00
            java.util.List r2 = r0.BHh()
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>()
            r0 = 0
        L10:
            int r4 = r2.size()
            if (r0 >= r4) goto L68
            java.lang.Object r5 = r2.get(r0)
            X.1zz r5 = (p000X.C45911zz) r5
            int r21 = r0 + 1
            X.1zy r9 = r5.A02
            X.1GB r7 = r5.A00
            java.lang.String r14 = r5.A06
            java.lang.String r15 = r5.A07
            X.4C0 r4 = r5.A04
            if (r4 == 0) goto L65
            X.4C0 r4 = r5.A04
        L2c:
            X.1tO r11 = r4.A00
            X.201 r12 = new X.201
            r19 = r28
            r20 = r31
            r16 = r12
            r18 = r5
            r17 = r3
            r16.<init>()
            java.lang.String r4 = r5.A07
            r6 = r30
            boolean r16 = r6.contains(r4)
            X.2hE r8 = r5.A01
            X.202 r13 = new X.202
            r22 = r13
            r24 = r5
            r23 = r3
            r25 = r19
            r26 = r20
            r27 = r21
            r22.<init>()
            X.U9Q r10 = r5.A03
            X.203 r6 = new X.203
            r6.<init>(r7, r8, r9, r10, r11, r12, r13, r14, r15, r16)
            r1.add(r6)
            int r0 = r0 + 1
            goto L10
        L65:
            X.4C0 r4 = p000X.AnonymousClass200.A00
            goto L2c
        L68:
            com.google.common.collect.ImmutableList r0 = com.google.common.collect.ImmutableList.copyOf(r1)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: p000X.C45501zI.A00(X.1zL, com.google.common.collect.ImmutableSet, java.lang.String):com.google.common.collect.ImmutableList");
    }
}
