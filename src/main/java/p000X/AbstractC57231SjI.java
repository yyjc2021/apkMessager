package p000X;

/* renamed from: X.SjI */
/* loaded from: classes11.dex */
public abstract class AbstractC57231SjI {
    public U7W A00;

    /*  JADX ERROR: JadxRuntimeException in pass: IfRegionVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v20 java.lang.Object, still in use, count: 2, list:
          (r0v20 java.lang.Object) from 0x001d: IF  (r0v20 java.lang.Object) != (null java.lang.Object)  -> B:64:0x0012 A[HIDDEN]
          (r0v20 java.lang.Object) from 0x0012: PHI (r0v21 java.lang.Object) = (r0v20 java.lang.Object) binds: [B:70:0x001d] A[DONT_GENERATE, DONT_INLINE]
        	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:162)
        	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:127)
        	at jadx.core.dex.visitors.regions.TernaryMod.makeTernaryInsn(TernaryMod.java:125)
        	at jadx.core.dex.visitors.regions.TernaryMod.processRegion(TernaryMod.java:62)
        	at jadx.core.dex.visitors.regions.TernaryMod.enterRegion(TernaryMod.java:45)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:67)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
        	at java.base/java.util.Collections$UnmodifiableCollection.forEach(Collections.java:1116)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
        	at java.base/java.util.Collections$UnmodifiableCollection.forEach(Collections.java:1116)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverse(DepthRegionTraversal.java:19)
        	at jadx.core.dex.visitors.regions.TernaryMod.process(TernaryMod.java:35)
        	at jadx.core.dex.visitors.regions.IfRegionVisitor.process(IfRegionVisitor.java:34)
        	at jadx.core.dex.visitors.regions.IfRegionVisitor.visit(IfRegionVisitor.java:30)
        */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:101:0x0072  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x0015 A[PHI: r5
      0x0015: PHI (r5v3 X.TZv) = (r5v5 X.TZv), (r5v6 X.TZv), (r5v7 X.TZv) binds: [B:91:0x004c, B:83:0x003b, B:64:0x0012] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:68:0x001a A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:95:0x0053  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public p000X.U7W A01(p000X.TDS r4, p000X.U7W r5) {
        /*
            r3 = this;
            boolean r0 = r5 instanceof p000X.C58623TZw
            r2 = 0
            if (r0 == 0) goto L20
            boolean r0 = r4.A05
            if (r0 == 0) goto L16
            X.TZw r5 = (p000X.C58623TZw) r5
            androidx.compose.runtime.MutableState r1 = r5.A00
            boolean r0 = r4.A04
            if (r0 == 0) goto L1b
            r0 = 0
        L12:
            r1.D60(r0)
        L15:
            r2 = r5
        L16:
            X.U7W r2 = (p000X.U7W) r2
            if (r2 == 0) goto L4f
            return r2
        L1b:
            java.lang.Object r0 = r4.A03
            if (r0 == 0) goto L82
            goto L12
        L20:
            boolean r0 = r5 instanceof p000X.C58624TZx
            if (r0 == 0) goto L43
            boolean r1 = r4.A04
            if (r1 != 0) goto L2c
            java.lang.Object r0 = r4.A03
            if (r0 == 0) goto L16
        L2c:
            boolean r0 = r4.A05
            if (r0 != 0) goto L16
            if (r1 == 0) goto L3e
            r1 = 0
        L33:
            X.TZx r5 = (p000X.C58624TZx) r5
            java.lang.Object r0 = r5.A00
            boolean r0 = p000X.C24750yX.areEqual(r1, r0)
            if (r0 == 0) goto L16
            goto L15
        L3e:
            java.lang.Object r1 = r4.A03
            if (r1 == 0) goto L82
            goto L33
        L43:
            boolean r0 = r5 instanceof p000X.C58622TZv
            if (r0 == 0) goto L4f
            r1 = 0
            X.TZv r5 = (p000X.C58622TZv) r5
            kotlin.jvm.functions.Function1 r0 = r5.A00
            if (r1 != r0) goto L16
            goto L15
        L4f:
            boolean r0 = r4.A05
            if (r0 == 0) goto L72
            java.lang.Object r2 = r4.A03
            X.U7U r1 = r4.A02
            if (r1 != 0) goto L60
            X.TZp r1 = p000X.C58616TZp.A00
            java.lang.String r0 = "null cannot be cast to non-null type androidx.compose.runtime.SnapshotMutationPolicy<T of androidx.compose.runtime.SnapshotStateKt__SnapshotMutationPolicyKt.structuralEqualityPolicy>"
            p000X.C24750yX.A0K(r1, r0)
        L60:
            androidx.compose.runtime.ParcelableSnapshotMutableState r0 = new androidx.compose.runtime.ParcelableSnapshotMutableState
            r0.<init>(r1, r2)
            X.TZw r1 = new X.TZw
            r1.<init>()
            r1.A00 = r0
            r0 = 0
            redex.C$StoreFenceHelper.DUMMY_VOLATILE = r0
        L6f:
            X.U7W r1 = (p000X.U7W) r1
            return r1
        L72:
            boolean r0 = r4.A04
            if (r0 == 0) goto L7d
            r0 = 0
        L77:
            X.TZx r1 = new X.TZx
            r1.<init>(r0)
            goto L6f
        L7d:
            java.lang.Object r0 = r4.A03
            if (r0 == 0) goto L82
            goto L77
        L82:
            java.lang.String r0 = "Unexpected form of a provided value"
            p000X.AbstractC11020Sm.A0I(r0)
            X.0RU r0 = p000X.C0RU.createAndThrow()
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: p000X.AbstractC57231SjI.A01(X.TDS, X.U7W):X.U7W");
    }
}
