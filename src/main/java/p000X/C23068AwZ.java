package p000X;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import com.facebook.oxygen.sdk.app.installapi.contract.common.ErrorType;
import com.facebook.tigon.tigonhuc.HucClient;

/* renamed from: X.AwZ, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C23068AwZ extends AbstractC883449r {
    public static final String __redex_internal_original_name = "ProgressFragment";
    public final C0K4 A00;
    public final C0K4 A01;

    public C23068AwZ() {
        C29689Dwi c29689DwiA01 = C29689Dwi.A01(this, 42);
        Integer num = C0RG.A0C;
        C0K4 c0k4A00 = C29689Dwi.A00(num, c29689DwiA01, 44);
        C08O c08oA1G = AbstractC93734aB.A1G(C23105AxC.class);
        this.A00 = AbstractC22352AkD.A0C(C29689Dwi.A01(c0k4A00, 45), C29679DwY.A00(this, c0k4A00, 23), C29679DwY.A00(c0k4A00, null, 22), c08oA1G);
        C0K4 c0k4A002 = C29689Dwi.A00(num, C29689Dwi.A01(this, 43), 46);
        C08O c08oA1G2 = AbstractC93734aB.A1G(C23133Axk.class);
        this.A01 = AbstractC22352AkD.A0C(C29689Dwi.A01(c0k4A002, 47), C29679DwY.A00(this, c0k4A002, 25), C29679DwY.A00(c0k4A002, null, 24), c08oA1G2);
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int iA02 = C0DX.A02(-740962578);
        C24750yX.A0G(layoutInflater, 0);
        View viewInflate = layoutInflater.inflate(((C23913BQq) C23133Axk.A00(this.A01).A07).A01, viewGroup, false);
        C0DX.A08(261741192, iA02);
        return viewInflate;
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        CHM chm;
        C24750yX.A0G(view, 0);
        C0K4 c0k4 = this.A00;
        AbstractC22353AkE.A0k(c0k4).A01(CDT.A00);
        try {
            TextView textView = (TextView) AbstractC22353AkE.A0G(view, ((C23913BQq) C23133Axk.A00(this.A01).A07).A00);
            DFH.A02(textView, this, 165);
            Integer num = ((C23913BQq) C23133Axk.A00(this.A01).A07).A08;
            if (num != null) {
                int iIntValue = num.intValue();
                Bundle bundle2 = requireParentFragment().mArguments;
                boolean z = bundle2 != null ? bundle2.getBoolean("show_back_in_progress") : false;
                View viewFindViewById = view.findViewById(iIntValue);
                viewFindViewById.setVisibility(z ? 0 : 8);
                DFH.A02(viewFindViewById, this, 166);
            }
            ProgressBar progressBar = (ProgressBar) AbstractC22353AkE.A0G(view, ((C23913BQq) C23133Axk.A00(this.A01).A07).A07);
            TextView textView2 = (TextView) AbstractC22353AkE.A0G(view, ((C23913BQq) C23133Axk.A00(this.A01).A07).A03);
            TextView textView3 = (TextView) AbstractC22353AkE.A0G(view, ((C23913BQq) C23133Axk.A00(this.A01).A07).A02);
            View viewA0G = AbstractC22353AkE.A0G(view, ((C23913BQq) C23133Axk.A00(this.A01).A07).A05);
            TextView textView4 = (TextView) AbstractC22353AkE.A0G(view, ((C23913BQq) C23133Axk.A00(this.A01).A07).A04);
            DFH.A02(textView4, this, 167);
            DGL.A00(this, AbstractC22353AkE.A0k(c0k4).A05, new C22428AlS(9, viewA0G, (TextView) AbstractC22353AkE.A0G(view, ((C23913BQq) C23133Axk.A00(this.A01).A07).A06), textView4, this), HucClient.BODY_UPLOAD_TIMEOUT_SECONDS);
            this.A01.getValue();
            DGL.A00(this, AbstractC22353AkE.A0k(c0k4).A07, new C22419AlJ(34, this, progressBar, textView, textView3, textView2), HucClient.BODY_UPLOAD_TIMEOUT_SECONDS);
        } catch (Throwable th) {
            C23105AxC.A00(th, c0k4);
            Fragment fragment = this.mParentFragment;
            if (!(fragment instanceof CHM) || (chm = (CHM) fragment) == null) {
                return;
            }
            CHM.A0A(chm, ErrorType.INTERNAL_UNRECOVERABLE);
        }
    }
}
