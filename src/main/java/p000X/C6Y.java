package p000X;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.LithoView;
import kotlin.jvm.functions.Function1;

/* loaded from: classes6.dex */
public final class C6Y extends AbstractC25831CFz {
    public static final String __redex_internal_original_name = "ReadReceiptControlFragment";
    public FbUserSession A00;
    public C27357CtL A01;
    public C6FA A02;
    public boolean A03;
    public String A04;

    @Override // p000X.AbstractC25831CFz, p000X.LT4, p000X.C62082rd
    public void A1S(Bundle bundle) {
        String strA0i;
        String string;
        super.A1S(bundle);
        this.A00 = C18P.A0L(this);
        Bundle bundle2 = this.mArguments;
        if (bundle2 == null || (strA0i = bundle2.getString("session_id")) == null) {
            strA0i = C18P.A0i();
        }
        if (bundle != null && (string = bundle.getString("session_id")) != null) {
            strA0i = string;
        }
        this.A04 = strA0i;
        C27605CyS c27605CyS = new C27605CyS();
        c27605CyS.A01 = 2132030979;
        this.A01 = AbstractC25831CFz.A09(c27605CyS, this, 0);
    }

    @Override // p000X.LT4, androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int iA02 = C0DX.A02(807259596);
        C24750yX.A0G(layoutInflater, 0);
        C273418w c273418wA0J = AbstractC165607oQ.A0J();
        FbUserSession fbUserSession = this.A00;
        if (fbUserSession == null) {
            C18N.A1A();
            throw C0RU.createAndThrow();
        }
        new C113215Ss((C4GJ) C1C7.A05(fbUserSession, 16585)).A00().addResultCallback(C273418w.A0E(c273418wA0J), new C22388Ako((Function1) C22660ApM.A00(c273418wA0J, this, 0), 91));
        A1d();
        LithoView lithoViewA08 = AbstractC25831CFz.A08(layoutInflater, viewGroup, this);
        C0DX.A08(-1464555895, iA02);
        return lithoViewA08;
    }

    @Override // p000X.LT4, androidx.fragment.app.Fragment
    public void onDestroyView() {
        int iA02 = C0DX.A02(-473433337);
        super.onDestroyView();
        C6FA c6fa = this.A02;
        if (c6fa != null) {
            c6fa.DGk();
        }
        this.A02 = null;
        C0DX.A08(295212346, iA02);
    }

    @Override // p000X.LT4, p000X.C62082rd, androidx.fragment.app.Fragment
    public void onSaveInstanceState(Bundle bundle) throws NoSuchMethodException, SecurityException {
        C24750yX.A0G(bundle, 0);
        super.onSaveInstanceState(bundle);
        String str = this.A04;
        if (str == null) {
            C24750yX.A0O("sessionId");
            throw C0RU.createAndThrow();
        }
        bundle.putString("session_id", str);
    }
}
