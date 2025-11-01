package p000X;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.LithoView;
import com.google.common.util.concurrent.SettableFuture;

/* loaded from: classes6.dex */
public final class C6R extends AbstractC25831CFz {
    public static final String __redex_internal_original_name = "ProtectIpAddressSettingFragment";
    public FbUserSession A00;
    public C27357CtL A01;
    public boolean A02;
    public String A03;
    public final C273418w A04 = AbstractC22354AkF.A0A();
    public final C273418w A05 = AbstractC22354AkF.A0B();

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
        this.A03 = strA0i;
        C27605CyS c27605CyS = new C27605CyS();
        c27605CyS.A01 = 2132030965;
        this.A01 = AbstractC25831CFz.A09(c27605CyS, this, 15);
    }

    @Override // p000X.LT4, androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int iA02 = C0DX.A02(792136700);
        C24750yX.A0G(layoutInflater, 0);
        C84793wt c84793wtA0F = C18O.A0F(AbstractC93734aB.A0U(), new C84783ws(BIW.class, null, "PrivacySettingsQuery", null, "fbandroid", null, 1488586613, 0, 3606683282L, 3606683282L, false, true));
        FbUserSession fbUserSession = this.A00;
        if (fbUserSession == null) {
            C18N.A1A();
            throw C0RU.createAndThrow();
        }
        getContext();
        SettableFuture settableFutureA0T = AbstractC93744aC.A0T(fbUserSession, c84793wtA0F);
        C273418w.A0J(this.A04, C28534DcO.A00(this, 62), settableFutureA0T);
        A1d();
        LithoView lithoViewA08 = AbstractC25831CFz.A08(layoutInflater, viewGroup, this);
        C0DX.A08(1595058369, iA02);
        return lithoViewA08;
    }

    @Override // p000X.LT4, p000X.C62082rd, androidx.fragment.app.Fragment
    public void onSaveInstanceState(Bundle bundle) throws NoSuchMethodException, SecurityException {
        C24750yX.A0G(bundle, 0);
        super.onSaveInstanceState(bundle);
        String str = this.A03;
        if (str == null) {
            C24750yX.A0O("sessionId");
            throw C0RU.createAndThrow();
        }
        bundle.putString("session_id", str);
    }
}
