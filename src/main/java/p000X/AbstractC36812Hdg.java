package p000X;

import android.content.Context;
import com.facebook.litho.ComponentTree;
import com.facebook.orca.R;

/* renamed from: X.Hdg */
/* loaded from: classes8.dex */
public abstract class AbstractC36812Hdg {
    public static final ComponentTree A00(C118825ig c118825ig, long j, boolean z) {
        C41761sE c41761sEA00;
        boolean z2 = false;
        if (z) {
            Boolean bool = false;
            if (!bool.equals(c118825ig.A01.get(R.id._name_removed__res_0x7f0b0241))) {
                z2 = true;
            }
        }
        C41761sE c41761sE = (C41761sE) c118825ig.A01.get(R.id._name_removed__res_0x7f0b0246);
        int i = AnonymousClass050.collectionLayoutHandlerPoolActiveSize;
        C07550Bi c07550BiA00 = AnonymousClass051.A00(c41761sE != null ? c41761sE.A01 : AnonymousClass050.defaultInstance);
        c07550BiA00.A0F = z2;
        AnonymousClass050 anonymousClass050A00 = c07550BiA00.A00();
        if (c41761sE != null) {
            c41761sEA00 = new C41761sE(c41761sE.A00, anonymousClass050A00, c41761sE.A02);
        } else {
            Context context = c118825ig.A00;
            C24750yX.A0C(context);
            c41761sEA00 = AbstractC41741sC.A00(context, null, anonymousClass050A00);
        }
        ComponentTree componentTreeA00 = new AnonymousClass209(new C41681s6(c118825ig.A00, c41761sEA00, null)).A00();
        componentTreeA00.A0N(new C36813Hdh(c118825ig, j));
        return componentTreeA00;
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0037 A[PHI: r1
      0x0037: PHI (r1v2 X.Jsq) = (r1v1 X.Jsq), (r1v4 X.Jsq) binds: [B:16:0x0018, B:18:0x0025] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final C2GO A01(C41681s6 c41681s6, C118825ig c118825ig, HTZ htz) {
        InterfaceC89304El c42642KFl = htz;
        AbstractC93754aD.A1K(htz, c118825ig);
        C2GO c2goA00 = C2GL.A00(c41681s6);
        if (HYL.A0A(c118825ig)) {
            C41973Jsq c41973Jsq = (C41973Jsq) HYU.A00.A01();
            if (c41973Jsq == null) {
                HYP hypA04 = HYL.A04(c118825ig);
                C2IO.A02("Evaluation Context can only be gotten from the UI Thread");
                c41973Jsq = hypA04.A07;
                if (c41973Jsq != null) {
                    c42642KFl = new C42642KFl(htz, c41973Jsq);
                }
            }
        }
        c2goA00.A2P(new C36645Hau(C29X.A02, c42642KFl, c118825ig, null, null, null, null));
        return c2goA00;
    }

    public static final C22749Aqz A02(C1GB c1gb, ComponentTree componentTree, C49632Go c49632Go, AbstractC89014Dc abstractC89014Dc, int i, int i2) {
        C24750yX.A0G(componentTree, 4);
        C24750yX.A0G(c1gb, 5);
        C44301x5 c44301x5 = new C44301x5();
        ComponentTree.A04(c1gb, componentTree, c44301x5, null, i, i2, 0, c49632Go.A03, false);
        if (c44301x5.A00 == 0 || c44301x5.A01 == 0) {
            c1gb.measureMightNotCacheInternalNode(new C41681s6(c49632Go.A04), i, i2, c44301x5);
        }
        return new C22749Aqz(abstractC89014Dc, componentTree, c44301x5.A01, c44301x5.A00);
    }
}
