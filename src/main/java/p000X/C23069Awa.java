package p000X;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

/* renamed from: X.Awa */
/* loaded from: classes6.dex */
public final class C23069Awa extends AbstractC883449r {
    public static final String __redex_internal_original_name = "ViewDetailsBottomSheetDialogFragment";
    public final C0K4 A00;
    public final C0K4 A01;

    public C23069Awa() {
        C29689Dwi c29689DwiA01 = C29689Dwi.A01(this, 48);
        Integer num = C0RG.A0C;
        C0K4 c0k4A00 = C29681Dwa.A00(num, c29689DwiA01, 0);
        C08O c08oA1G = AbstractC93734aB.A1G(C23105AxC.class);
        this.A00 = AbstractC22352AkD.A0C(C29681Dwa.A01(c0k4A00, 1), C29679DwY.A00(this, c0k4A00, 27), C29679DwY.A00(c0k4A00, null, 26), c08oA1G);
        C0K4 c0k4A002 = C29681Dwa.A00(num, C29689Dwi.A01(this, 49), 2);
        C08O c08oA1G2 = AbstractC93734aB.A1G(C23133Axk.class);
        this.A01 = AbstractC22352AkD.A0C(C29681Dwa.A01(c0k4A002, 3), C29679DwY.A00(this, c0k4A002, 29), C29679DwY.A00(c0k4A002, null, 28), c08oA1G2);
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int iA02 = C0DX.A02(-36371043);
        C24750yX.A0G(layoutInflater, 0);
        View viewInflate = layoutInflater.inflate(((BSP) C23133Axk.A00(this.A01).A03).A02, viewGroup, false);
        C0DX.A08(1944145115, iA02);
        return viewInflate;
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        C24750yX.A0G(view, 0);
        C0K4 c0k4 = this.A00;
        AbstractC22353AkE.A0k(c0k4).A01(CDY.A00);
        C0K4 c0k42 = this.A01;
        View viewFindViewById = view.findViewById(((BSP) C23133Axk.A00(c0k42).A03).A03);
        View viewFindViewById2 = view.findViewById(((BSP) C23133Axk.A00(c0k42).A03).A01);
        DFH.A02(view.findViewById(((BSP) C23133Axk.A00(c0k42).A03).A00), this, 168);
        DGL.A00(this, AbstractC22353AkE.A0k(c0k4).A07, new C22667ApT(41, viewFindViewById, this, viewFindViewById2), 121);
    }
}
