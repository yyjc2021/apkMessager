package p000X;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.facebook.litho.LithoView;

/* loaded from: classes6.dex */
public final class C6V extends AbstractC25831CFz {
    public static final String __redex_internal_original_name = "VerifyKeysInChatSettingFragment";
    public C23090Aww A00;
    public C27357CtL A01;
    public String A02;
    public final C273418w A03 = C273318u.A00(82246);

    @Override // p000X.AbstractC25831CFz, p000X.LT4, p000X.C62082rd
    public void A1S(Bundle bundle) {
        String strA0i;
        String string;
        super.A1S(bundle);
        C0K4 c0k4A00 = C29688Dwh.A00(C0RG.A0C, C29688Dwh.A01(this, 32), 33);
        this.A00 = (C23090Aww) AbstractC22358AkJ.A0w(C29688Dwh.A01(c0k4A00, 34), C29677DwW.A00(this, c0k4A00, 30), C29677DwW.A00(c0k4A00, null, 29), AbstractC93734aB.A1G(C23090Aww.class));
        Bundle bundle2 = this.mArguments;
        if (bundle2 == null || (strA0i = bundle2.getString("session_id")) == null) {
            strA0i = C18P.A0i();
        }
        if (bundle != null && (string = bundle.getString("session_id")) != null) {
            strA0i = string;
        }
        this.A02 = strA0i;
        this.A01 = new C27357CtL(null, S2B.A01, C28261DSh.A00(this, 93), getString(2132035123), 0, 0, false, true, false);
    }

    @Override // p000X.LT4, androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int iA05 = AbstractC22358AkJ.A05(layoutInflater, -1104083596);
        LithoView lithoViewA1Y = A1Y(layoutInflater, viewGroup);
        C0DX.A08(726826897, iA05);
        return lithoViewA1Y;
    }

    @Override // p000X.LT4, p000X.C62082rd, androidx.fragment.app.Fragment
    public void onSaveInstanceState(Bundle bundle) throws NoSuchMethodException, SecurityException {
        C24750yX.A0G(bundle, 0);
        super.onSaveInstanceState(bundle);
        String str = this.A02;
        if (str == null) {
            C24750yX.A0O("sessionId");
            throw C0RU.createAndThrow();
        }
        bundle.putString("session_id", str);
    }

    @Override // p000X.C62082rd, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        C22448Alo.A02(this, AbstractC22356AkH.A13(getViewLifecycleOwner()), 1);
    }
}
