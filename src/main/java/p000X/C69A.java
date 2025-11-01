package p000X;

import com.facebook.messaging.dataclasses.threadmetadata.ThreadMetadata;
import com.facebook.pando.TreeWithGraphQL;
import com.google.common.collect.ImmutableList;

/* renamed from: X.69A, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C69A implements C68G {
    public static final C69A A00 = new C69A();
    public static final InterfaceC21907AcR A01 = C69B.A00;

    @Override // p000X.C68G
    public InterfaceC21907AcR Auz() {
        return A01;
    }

    @Override // p000X.C68G
    public /* bridge */ /* synthetic */ InterfaceC118405he B0E(C186328po c186328po, C6DJ c6dj, InterfaceC165077nI interfaceC165077nI, InterfaceC161537hH interfaceC161537hH, InterfaceC21890AcA interfaceC21890AcA, InterfaceC163177k1 interfaceC163177k1, C6D4 c6d4, int i) {
        ImmutableList immutableListA00;
        C89174Dt c89174Dt;
        C24750yX.A0G(c6d4, 6);
        ThreadMetadata threadMetadata = c6d4.A02;
        if (threadMetadata == null || (immutableListA00 = threadMetadata.A00()) == null || (c89174Dt = (C89174Dt) AbstractC12100Xa.A0V(immutableListA00)) == null) {
            return null;
        }
        TreeWithGraphQL treeWithGraphQLA01 = c89174Dt.A00.A01(1917817772);
        C24750yX.A0G(treeWithGraphQLA01, 1);
        return new BWP(AbstractC152307An.A00(treeWithGraphQLA01.A00(-765567173)), treeWithGraphQLA01.A0F());
    }

    @Override // p000X.C68G
    public Integer BAX() {
        return null;
    }
}
