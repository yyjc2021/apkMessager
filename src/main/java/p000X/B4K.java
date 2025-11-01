package p000X;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.LithoView;
import com.facebook.messaging.internalprefs.presence.C0148x7a84fb0;
import com.facebook.user.model.User;
import kotlinx.coroutines.CoroutineExceptionHandler;

/* loaded from: classes6.dex */
public final class B4K extends C62082rd {
    public static final String __redex_internal_original_name = "PresenceDebugDialogFragment";
    public FbUserSession A00;
    public EB7 A01;
    public LithoView A02;
    public final AbstractC89004Da A06 = new C9TX(this, 0);
    public final HOJ A07 = new DUJ(this, 0);
    public final C273418w A04 = C273518x.A00(65608);
    public final C273418w A03 = AbstractC22354AkF.A0V(this);
    public final C0K4 A05 = AnonymousClass016.A01(new C21742AZd(this, 26));

    public static final void A01(FbUserSession fbUserSession, B4K b4k) {
        LithoView lithoView = b4k.A02;
        if (lithoView != null) {
            AbstractC42681u7.A02(null, new C0148x7a84fb0(CoroutineExceptionHandler.Key, b4k, lithoView), new C22378Ake(fbUserSession, lithoView, b4k, (InterfaceC09350Kg) null, 18), AbstractC22355AkG.A0E(b4k), 2);
        }
    }

    @Override // p000X.C62082rd
    public void A1S(Bundle bundle) {
        String str;
        this.A00 = C18P.A0L(this);
        ((C46M) C273418w.A0D(this.A04)).A6w(this.A06, ((User) this.A05.getValue()).A0n);
        FbUserSession fbUserSession = this.A00;
        if (fbUserSession == null) {
            str = "fbUserSession";
        } else {
            EB7 eb7 = (EB7) C1C7.A05(fbUserSession, 65623);
            this.A01 = eb7;
            if (eb7 != null) {
                eb7.CmL(this.A07);
                return;
            }
            str = "notesRepository";
        }
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int iA02 = C0DX.A02(-1124310787);
        LithoView lithoViewA0G = AbstractC22361AkM.A0G(this);
        AbstractC22359AkK.A19(lithoViewA0G);
        this.A02 = lithoViewA0G;
        C0DX.A08(-1510034461, iA02);
        return lithoViewA0G;
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        int iA02 = C0DX.A02(447248340);
        ((C46M) C273418w.A0D(this.A04)).CpB(this.A06, ((User) this.A05.getValue()).A0n);
        EB7 eb7 = this.A01;
        if (eb7 == null) {
            C24750yX.A0O("notesRepository");
            throw C0RU.createAndThrow();
        }
        eb7.DGu(this.A07);
        super.onDestroy();
        C0DX.A08(-1468801790, iA02);
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroyView() {
        int iA02 = C0DX.A02(-611277511);
        super.onDestroyView();
        this.A02 = null;
        C0DX.A08(1887863370, iA02);
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        int iA02 = C0DX.A02(-879509774);
        super.onResume();
        FbUserSession fbUserSession = this.A00;
        if (fbUserSession == null) {
            C18N.A1A();
            throw C0RU.createAndThrow();
        }
        A01(fbUserSession, this);
        C0DX.A08(-748170754, iA02);
    }
}
