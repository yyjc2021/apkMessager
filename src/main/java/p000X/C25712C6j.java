package p000X;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.LithoView;
import com.facebook.proxygen.TraceFieldType;
import java.lang.reflect.InvocationTargetException;
import java.util.List;
import redex.C$StoreFenceHelper;

/* renamed from: X.C6j, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C25712C6j extends AbstractC25831CFz {
    public static final String __redex_internal_original_name = "ActiveSessionsFragment";
    public FbUserSession A00;
    public C26137CTk A01;
    public C1XN A02;
    public String A03 = "";
    public List A04;
    public InterfaceC12540aG A05;
    public C1XP A06;
    public boolean A07;

    private final void A01(String str) {
        C62112rg c62112rgA0A = C18O.A0A(this.A05, "messenger_armadillo_md_active_sessions");
        if (!c62112rgA0A.isSampled() || C24750yX.areEqual(this.A03, "")) {
            return;
        }
        c62112rgA0A.A7f(TraceFieldType.AdhocEventName, str);
        c62112rgA0A.A7f("flow_id", this.A03);
        c62112rgA0A.Beo();
    }

    @Override // p000X.AbstractC25831CFz, p000X.LT4, p000X.C62082rd
    public void A1S(Bundle bundle) {
        String strA0i;
        LiveData liveData;
        super.A1S(bundle);
        this.A00 = C18P.A0K();
        this.A05 = AbstractC93754aD.A0K();
        this.A02 = (C1XN) C272118f.A01(67354);
        Context contextA02 = AbstractC22354AkF.A02(this, 82960);
        FbUserSession fbUserSession = this.A00;
        if (fbUserSession == null) {
            C18N.A1A();
            throw C0RU.createAndThrow();
        }
        C26137CTk c26137CTk = new C26137CTk();
        c26137CTk.A00 = contextA02;
        c26137CTk.A02 = fbUserSession;
        C273418w c273418wA00 = AbstractC29061Hl.A00(contextA02, fbUserSession, 82959);
        c26137CTk.A03 = c273418wA00;
        C119785km c119785km = (C119785km) C273418w.A0D(c273418wA00);
        MutableLiveData mutableLiveDataA0A = c119785km.A00;
        if (mutableLiveDataA0A == null) {
            mutableLiveDataA0A = AbstractC22352AkD.A0A();
        }
        c119785km.A00 = mutableLiveDataA0A;
        C273418w.A0J(c119785km.A03, C28534DcO.A00(c119785km, 3), ((C1XT) C1C7.A05(fbUserSession, 65548)).A04());
        MutableLiveData mutableLiveData = c119785km.A00;
        C24750yX.A0K(mutableLiveData, "null cannot be cast to non-null type androidx.lifecycle.LiveData<kotlin.collections.List<com.facebook.advancedcryptotransport.model.PeerDevice>>");
        c26137CTk.A01 = mutableLiveData;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A01 = c26137CTk;
        this.A06 = (C1XP) AbstractC272018e.A05(68005);
        if (bundle == null || (strA0i = bundle.getString("SecurityAlertsLoggerFlowId")) == null) {
            strA0i = C18P.A0i();
        }
        this.A03 = strA0i;
        Bundle bundle2 = this.mArguments;
        this.A07 = bundle2 != null ? bundle2.getBoolean("popBackStackOnClose") : false;
        C26137CTk c26137CTk2 = this.A01;
        if (c26137CTk2 == null || (liveData = c26137CTk2.A01) == null) {
            return;
        }
        DGL.A00(this, liveData, C29965E3g.A00(this, 20), 89);
    }

    @Override // p000X.AbstractC25831CFz
    public void A1b() {
        String str;
        if (this.A06 == null) {
            str = "privacyGating";
        } else {
            if (this.A00 != null) {
                if (C1XP.A01() || this.A07) {
                    this.mFragmentManager.A0v();
                    return;
                } else {
                    super.A1b();
                    return;
                }
            }
            str = "fbUserSession";
        }
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }

    @Override // p000X.LT4, androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int iA05 = AbstractC22358AkJ.A05(layoutInflater, 2116129858);
        LithoView lithoViewA08 = AbstractC25831CFz.A08(layoutInflater, viewGroup, this);
        C0DX.A08(-949560218, iA05);
        return lithoViewA08;
    }

    @Override // androidx.fragment.app.Fragment
    public void onStart() {
        int iA02 = C0DX.A02(230350140);
        super.onStart();
        A01("armadillo_active_sessions_page_open");
        C0DX.A08(6589414, iA02);
    }

    @Override // p000X.LT4, androidx.fragment.app.Fragment
    public void onStop() throws IllegalAccessException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
        int iA02 = C0DX.A02(368542146);
        super.onStop();
        A01("armadillo_active_sessions_page_close");
        C0DX.A08(1614164812, iA02);
    }
}
