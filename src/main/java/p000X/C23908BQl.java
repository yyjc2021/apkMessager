package p000X;

/* renamed from: X.BQl, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C23908BQl extends C0JW {
    public int A00;
    public int A01;
    public int A02;
    public int A03;
    public int A04;
    public int A05;
    public int A06;
    public long A07;
    public long A08;
    public Object A09;

    /*  JADX ERROR: JadxRuntimeException in pass: IfRegionVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v12 com.facebook.messaging.montage.model.MontageCard, still in use, count: 2, list:
          (r0v12 com.facebook.messaging.montage.model.MontageCard) from 0x0027: IF  (r0v12 com.facebook.messaging.montage.model.MontageCard) != (null com.facebook.messaging.montage.model.MontageCard)  -> B:17:0x0022 A[HIDDEN]
          (r0v12 com.facebook.messaging.montage.model.MontageCard) from 0x0022: PHI (r0v13 com.facebook.messaging.montage.model.MontageCard) = (r0v12 com.facebook.messaging.montage.model.MontageCard) binds: [B:19:0x0027] A[DONT_GENERATE, DONT_INLINE]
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
    public final java.lang.String A00() {
        /*
            r3 = this;
            java.lang.Object r2 = r3.A09
            boolean r0 = r2 instanceof com.facebook.messaging.highlightstab.model.HighlightsFeedContent
            if (r0 == 0) goto Lb
            com.facebook.messaging.highlightstab.model.HighlightsFeedContent r2 = (com.facebook.messaging.highlightstab.model.HighlightsFeedContent) r2
            java.lang.String r0 = r2.A0O
            return r0
        Lb:
            boolean r0 = r2 instanceof p000X.EGI
            if (r0 == 0) goto L32
            X.EGI r2 = (p000X.EGI) r2
            if (r2 == 0) goto L2a
            X.ApV r1 = r2.A01
            X.ApV r0 = p000X.EnumC22669ApV.A03
            if (r1 != r0) goto L1c
            java.lang.String r0 = ""
            return r0
        L1c:
            com.facebook.messaging.montage.model.MontageBucketPreview r0 = r2.A02
            if (r0 == 0) goto L25
            com.facebook.messaging.montage.model.MontageCard r0 = r0.A04
        L22:
            long r0 = r0.A03
            goto L45
        L25:
            com.facebook.messaging.montage.model.MontageCard r0 = r2.A03
            if (r0 == 0) goto L2a
            goto L22
        L2a:
            java.lang.String r1 = "Item type not recognized"
            java.lang.UnsupportedOperationException r0 = new java.lang.UnsupportedOperationException
            r0.<init>(r1)
            throw r0
        L32:
            boolean r0 = r2 instanceof p000X.EnumC25900CIy
            if (r0 == 0) goto L3d
            X.CIy r2 = (p000X.EnumC25900CIy) r2
            java.lang.String r0 = r2.name()
            return r0
        L3d:
            boolean r0 = r2 instanceof com.facebook.messaging.highlightstab.model.ChatWithFriendsRecViewModel
            if (r0 == 0) goto L4a
            com.facebook.messaging.highlightstab.model.ChatWithFriendsRecViewModel r2 = (com.facebook.messaging.highlightstab.model.ChatWithFriendsRecViewModel) r2
            long r0 = r2.A02
        L45:
            java.lang.String r0 = java.lang.String.valueOf(r0)
            return r0
        L4a:
            java.lang.String r1 = "Item not recognized"
            java.lang.UnsupportedOperationException r0 = new java.lang.UnsupportedOperationException
            r0.<init>(r1)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: p000X.C23908BQl.A00():java.lang.String");
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C23908BQl) {
                C23908BQl c23908BQl = (C23908BQl) obj;
                if (!C24750yX.areEqual(this.A09, c23908BQl.A09) || this.A00 != c23908BQl.A00 || this.A06 != c23908BQl.A06 || this.A08 != c23908BQl.A08 || this.A03 != c23908BQl.A03 || this.A01 != c23908BQl.A01 || this.A07 != c23908BQl.A07 || this.A02 != c23908BQl.A02 || this.A05 != c23908BQl.A05 || this.A04 != c23908BQl.A04) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return ((((((AnonymousClass002.A01(this.A07, (((AnonymousClass002.A01(this.A08, (((C18N.A06(this.A09) + this.A00) * 31) + this.A06) * 31) + this.A03) * 31) + this.A01) * 31) + this.A02) * 31 * 31) + AbstractC56782gY.A00()) * 31) + this.A05) * 31) + this.A04;
    }
}
