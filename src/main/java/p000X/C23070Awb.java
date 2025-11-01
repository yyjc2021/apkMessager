package p000X;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CheckBox;
import androidx.fragment.app.Fragment;
import com.facebook.oxygen.sdk.app.installapi.contract.common.ErrorType;

/* renamed from: X.Awb, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C23070Awb extends AbstractC883449r {
    public static final String __redex_internal_original_name = "InstallFragment";
    public CVX A00;
    public final C0K4 A01;
    public final C0K4 A02;
    public final C0K4 A03;

    public C23070Awb() {
        C29689Dwi c29689DwiA01 = C29689Dwi.A01(this, 19);
        Integer num = C0RG.A0C;
        C0K4 c0k4A00 = C29689Dwi.A00(num, c29689DwiA01, 23);
        C08O c08oA1G = AbstractC93734aB.A1G(C23105AxC.class);
        this.A01 = AbstractC22352AkD.A0C(C29689Dwi.A01(c0k4A00, 24), C29679DwY.A00(this, c0k4A00, 15), C29679DwY.A00(c0k4A00, null, 14), c08oA1G);
        C0K4 c0k4A002 = C29689Dwi.A00(num, C29689Dwi.A01(this, 20), 25);
        C08O c08oA1G2 = AbstractC93734aB.A1G(C23133Axk.class);
        this.A02 = AbstractC22352AkD.A0C(C29689Dwi.A01(c0k4A002, 26), C29679DwY.A00(this, c0k4A002, 17), C29679DwY.A00(c0k4A002, null, 16), c08oA1G2);
        C0K4 c0k4A003 = C29689Dwi.A00(num, C29689Dwi.A01(this, 21), 27);
        C08O c08oA1G3 = AbstractC93734aB.A1G(C23131Axi.class);
        this.A03 = AbstractC22352AkD.A0C(C29689Dwi.A01(c0k4A003, 22), C29679DwY.A00(this, c0k4A003, 13), C29679DwY.A00(c0k4A003, null, 12), c08oA1G3);
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int iA02 = C0DX.A02(2144152208);
        C24750yX.A0G(layoutInflater, 0);
        View viewInflate = layoutInflater.inflate(((C23911BQo) C23133Axk.A00(this.A02).A06).A01, viewGroup, false);
        C0DX.A08(120932168, iA02);
        return viewInflate;
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        CHM chm;
        CHM chm2;
        C24750yX.A0G(view, 0);
        C0K4 c0k4 = this.A01;
        AbstractC22353AkE.A0k(c0k4).A01(CDP.A00);
        try {
            CheckBox checkBox = (CheckBox) AbstractC22353AkE.A0G(view, ((C23911BQo) C23133Axk.A00(this.A02).A06).A02);
            Fragment fragment = this.mParentFragment;
            if ((fragment instanceof CHM) && (chm2 = (CHM) fragment) != null) {
                chm2.A18(view);
            }
            int iIntValue = ((C23133Axk) this.A02.getValue()).A03.intValue();
            if (iIntValue == 0) {
                checkBox.setVisibility(0);
            } else {
                if (iIntValue != 1) {
                    throw C18N.A16();
                }
                DGL.A00(this, AbstractC22353AkE.A0k(c0k4).A04, C29978E3t.A00(checkBox, this, 7), 118);
            }
            View viewFindViewById = view.findViewById(((C23911BQo) C23133Axk.A00(this.A02).A06).A00);
            viewFindViewById.setOnClickListener(DFI.A01(checkBox, this, 73));
            Integer num = ((C23911BQo) C23133Axk.A00(this.A02).A06).A04;
            if (num != null) {
                DFH.A02(view.findViewById(num.intValue()), this, 163);
            }
            C23133Axk.A00(this.A02);
            DGL.A00(this, ((C23131Axi) this.A03.getValue()).A00, C29978E3t.A00(view, this, 8), 118);
            DFH.A02(view.findViewById(((C23911BQo) C23133Axk.A00(this.A02).A06).A03), this, 164);
            DGL.A00(this, AbstractC22353AkE.A0k(c0k4).A07, new C22667ApT(40, checkBox, this, viewFindViewById), 118);
        } catch (Throwable th) {
            C23105AxC.A00(th, c0k4);
            Fragment fragment2 = this.mParentFragment;
            if (!(fragment2 instanceof CHM) || (chm = (CHM) fragment2) == null) {
                return;
            }
            CHM.A0A(chm, ErrorType.INTERNAL_UNRECOVERABLE);
        }
    }
}
