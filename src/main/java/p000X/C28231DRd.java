package p000X;

import com.facebook.messaging.wellbeing.selfremediation.restrict.bottomsheet.data.RestrictUserBottomSheetUserModel;
import com.facebook.mig.bottomsheet.MigBottomSheetDialogFragment;

/* renamed from: X.DRd */
/* loaded from: classes6.dex */
public final class C28231DRd implements E8N {

    /* renamed from: $t */
    public final int f1297$t;
    public final Object A00;

    public C28231DRd(Object obj, int i) {
        this.f1297$t = i;
        this.A00 = obj;
    }

    @Override // p000X.E8N
    public void C17(boolean z) {
        if (this.f1297$t == 0) {
            if (z) {
                C27551CxK c27551CxK = (C27551CxK) this.A00;
                c27551CxK.A02.Cm1();
                GLK glk = (GLK) AbstractC29061Hl.A06(c27551CxK.A01, 100639);
                RestrictUserBottomSheetUserModel restrictUserBottomSheetUserModel = c27551CxK.A07;
                long j = restrictUserBottomSheetUserModel.A00;
                glk.A02(new C31761EsB(c27551CxK.A04.A01(), c27551CxK.A05.A00(), c27551CxK.A03, c27551CxK.A08, restrictUserBottomSheetUserModel.A03, 32, j));
                return;
            }
            return;
        }
        CHG chg = MigBottomSheetDialogFragment.A00;
        C27379Ctt c27379Ctt = (C27379Ctt) this.A00;
        C0X0 c0x0 = c27379Ctt.A01;
        InterfaceC875145m interfaceC875145m = c27379Ctt.A04;
        RestrictUserBottomSheetUserModel restrictUserBottomSheetUserModel2 = c27379Ctt.A0C.A01;
        FNA fna = c27379Ctt.A07;
        EnumC32502FMu enumC32502FMu = c27379Ctt.A08;
        Cf6.A00(c0x0, interfaceC875145m, c27379Ctt.A06, fna, enumC32502FMu, c27379Ctt.A09, restrictUserBottomSheetUserModel2, c27379Ctt.A0E);
    }
}
