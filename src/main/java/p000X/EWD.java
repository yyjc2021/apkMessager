package p000X;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.LiveData;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.LithoView;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.google.common.collect.ImmutableList;

/* loaded from: classes7.dex */
public final class EWD extends C62082rd implements HQF, InterfaceC36304HNf {
    public static final String __redex_internal_original_name = "MessageSearchM4MessageListFragment";
    public FbUserSession A00;
    public LithoView A01;
    public ThreadKey A02;
    public ThreadSummary A03;
    public C30231EEc A04;
    public String A05;
    public C0M4 A06;
    public C44101wk A07;
    public C44811xz A08;
    public C30236EEi A09;
    public GE7 A0A;
    public final C1F6 A0C = ECF.A17();
    public Integer A0B = C0RG.A0C;
    public final InterfaceC36305HNg A0D = new C35420Grk(this, 5);

    /* JADX WARN: Removed duplicated region for block: B:84:0x002f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void A01(EWD ewd) {
        C0M4 c0m4;
        boolean z;
        LithoView lithoView;
        ThreadKey threadKey;
        if (ewd.A05 == null || ewd.A03 == null || ewd.A0A == null || ewd.A01 == null || ewd.A08 == null || ewd.A07 == null || (c0m4 = ewd.A06) == null) {
            return;
        }
        C126125wc c126125wc = (C126125wc) c0m4.get();
        if (c126125wc != null) {
            z = c126125wc.A00.A0T();
        }
        C44811xz c44811xz = ewd.A08;
        ThreadSummary threadSummary = ewd.A03;
        GE7 ge7 = ewd.A0A;
        if (c44811xz == null || ge7 == null || threadSummary == null || (lithoView = ewd.A01) == null) {
            return;
        }
        C2Sd c2SdA05 = C2SV.A05(ewd.A07);
        C32115EzF c32115EzF = new C32115EzF();
        c32115EzF.A05 = (MigColorScheme) AbstractC165617oR.A0l(ewd, 66203);
        String str = ewd.A05;
        if (str == null) {
            str = "";
        }
        c32115EzF.A08 = str;
        c32115EzF.A02 = threadSummary;
        ThreadSummary threadSummary2 = ewd.A03;
        c32115EzF.A09 = String.valueOf((threadSummary2 == null || (threadKey = threadSummary2.A0i) == null) ? null : AbstractC165617oR.A0j(threadKey));
        c32115EzF.A0A = z;
        InterfaceC36305HNg interfaceC36305HNg = ewd.A0D;
        c32115EzF.A04 = interfaceC36305HNg;
        c32115EzF.A03 = ge7;
        c32115EzF.A01 = c44811xz;
        c32115EzF.A06 = ewd.A0C;
        FbUserSession fbUserSession = ewd.A00;
        if (fbUserSession == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        c32115EzF.A00 = fbUserSession;
        c32115EzF.A07 = ewd.A0B;
        c2SdA05.A2W(c32115EzF);
        c2SdA05.A2a(true);
        C2SV c2sv = c2SdA05.A01;
        c2sv.A0Y = true;
        BZP bzpA05 = C25452Bwq.A05(ewd.A07);
        FbUserSession fbUserSession2 = ewd.A00;
        if (fbUserSession2 == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        bzpA05.A2Q(fbUserSession2);
        bzpA05.A2R((MigColorScheme) AbstractC165617oR.A0l(ewd, 66203));
        c2SdA05.A2U(bzpA05.A2N());
        C26u c26uA00 = C26D.A00(ewd.A07);
        c26uA00.A2V();
        C2HE c2heA0o = AbstractC165607oQ.A0o(ewd.A07, false);
        c2heA0o.A2h(2132020782);
        c2heA0o.A2d();
        c2heA0o.A2U();
        c2heA0o.A2p((MigColorScheme) AbstractC165617oR.A0l(ewd, 66203));
        c2heA0o.A2Q();
        c2heA0o.A0G();
        c26uA00.A2O(c2heA0o);
        c2sv.A0B = c26uA00.A2N();
        FbUserSession fbUserSession3 = ewd.A00;
        if (fbUserSession3 == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        C44101wk c44101wk = ewd.A07;
        C24750yX.A0F(c44101wk);
        String str2 = ewd.A05;
        C24750yX.A0F(str2);
        MigColorScheme migColorScheme = (MigColorScheme) AbstractC165617oR.A0l(ewd, 66203);
        C24750yX.A0F(ewd.A0A);
        AbstractC93764aE.A0j(1, c44101wk, str2, migColorScheme);
        C24750yX.A0G(interfaceC36305HNg, 6);
        Ev1 ev1A07 = C32060EyK.A07(c44101wk);
        ev1A07.A2P(fbUserSession3);
        ev1A07.A2Q(migColorScheme);
        ev1A07.A2R(true);
        C32060EyK c32060EyK = ev1A07.A01;
        c32060EyK.A08 = interfaceC36305HNg;
        ev1A07.A2O(z ? 2132032668 : 2132032681);
        c32060EyK.A0A = str2;
        C32060EyK c32060EyKA06 = Ev1.A06(ev1A07);
        C24750yX.A0C(c32060EyKA06);
        c2SdA05.A2T(c32060EyKA06);
        c2SdA05.A0K();
        lithoView.A10(c2SdA05.A2N());
    }

    @Override // p000X.C62082rd
    public void A1S(Bundle bundle) {
        Integer num;
        this.A06 = C273518x.A00(65825);
        this.A00 = C18P.A0L(this);
        if (bundle != null) {
            this.A05 = bundle.getString("query_key");
            this.A02 = AbstractC22355AkG.A0T(bundle);
            String string = bundle.getString("surface_key");
            Integer[] numArrA1b = AbstractC22354AkF.A1b();
            int length = numArrA1b.length;
            int i = 0;
            while (true) {
                if (i >= length) {
                    num = C0RG.A0C;
                    break;
                }
                num = numArrA1b[i];
                if (C24750yX.areEqual(C3DZ.A00(num), string)) {
                    break;
                } else {
                    i++;
                }
            }
            this.A0B = num;
            if (this.A02 != null) {
                E9N e9nA0Z = AbstractC22359AkK.A0Z();
                ThreadKey threadKey = this.A02;
                C24750yX.A0F(threadKey);
                LiveData liveDataAU7 = e9nA0Z.AU7(threadKey);
                liveDataAU7.observe(this, new C34559GbW(liveDataAU7, this, 15));
            }
        }
    }

    @Override // p000X.HQF
    public ImmutableList Asg() {
        ImmutableList immutableListA01;
        C30231EEc c30231EEc = this.A04;
        if (c30231EEc == null) {
            immutableListA01 = C18N.A0c();
        } else {
            ImmutableList immutableListAsList = this.A0C.build().asList();
            C24750yX.A0C(immutableListAsList);
            if (this.A00 == null) {
                throw AnonymousClass001.A0O();
            }
            immutableListA01 = c30231EEc.A01(immutableListAsList);
        }
        ImmutableList.Builder builder = ImmutableList.builder();
        C4GG c4ggA0e = C18N.A0e(immutableListA01);
        while (c4ggA0e.hasNext()) {
            C5EG c5eg = (C5EG) c4ggA0e.next();
            Object objApply = c5eg.A01.apply(c5eg.A02);
            if (objApply != null) {
                builder.add(objApply);
            }
        }
        return C1C4.A01(builder);
    }

    @Override // p000X.InterfaceC36304HNf
    public void BTU(FbUserSession fbUserSession, C30236EEi c30236EEi, GLF glf, GE7 ge7, Integer num) {
        AbstractC93764aE.A0k(1, c30236EEi, num, fbUserSession);
        this.A0A = ge7;
        ge7.A0E = this;
        this.A09 = c30236EEi;
        this.A08 = C30236EEi.A00(c30236EEi, __redex_internal_original_name).A00;
        C30236EEi c30236EEi2 = this.A09;
        C24750yX.A0F(c30236EEi2);
        C30231EEc c30231EEc = C30236EEi.A00(c30236EEi2, __redex_internal_original_name).A01;
        this.A04 = c30231EEc;
        C24750yX.A0F(c30231EEc);
        c30231EEc.A00.A00.A08();
        C30236EEi c30236EEi3 = this.A09;
        C24750yX.A0F(c30236EEi3);
        c30236EEi3.A01(__redex_internal_original_name, true);
        this.A0B = num;
    }

    @Override // p000X.HQF
    public void Cyl(String str) {
    }

    @Override // p000X.HQF
    public void D3m(ThreadSummary threadSummary, String str) {
        this.A05 = str;
        this.A03 = threadSummary;
        this.A02 = threadSummary.A0i;
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int iA02 = C0DX.A02(1191214342);
        LithoView lithoViewA0J = ECI.A0J(this);
        this.A01 = lithoViewA0J;
        C41681s6 c41681s6 = lithoViewA0J.A0A;
        C24750yX.A0C(c41681s6);
        this.A07 = new C44101wk(c41681s6);
        A01(this);
        GE7 ge7 = this.A0A;
        if (ge7 != null) {
            ge7.A0E = this;
        }
        LithoView lithoView = this.A01;
        C0DX.A08(-950600345, iA02);
        return lithoView;
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroyView() {
        int iA02 = C0DX.A02(48774223);
        super.onDestroyView();
        GE7 ge7 = this.A0A;
        if (ge7 != null) {
            ge7.A0E = null;
        }
        C30236EEi c30236EEi = this.A09;
        if (c30236EEi != null) {
            c30236EEi.A01(__redex_internal_original_name, false);
        }
        this.A01 = null;
        C0DX.A08(224009500, iA02);
    }

    @Override // p000X.C62082rd, androidx.fragment.app.Fragment
    public void onSaveInstanceState(Bundle bundle) {
        C24750yX.A0G(bundle, 0);
        super.onSaveInstanceState(bundle);
        String str = this.A05;
        if (str != null) {
            bundle.putString("query_key", str);
        }
        ThreadKey threadKey = this.A02;
        if (threadKey != null) {
            ECF.A1K(bundle, threadKey);
        }
        bundle.putString("surface_key", C3DZ.A00(this.A0B));
    }

    @Override // p000X.C62082rd, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        C24750yX.A0G(view, 0);
        super.onViewCreated(view, bundle);
        View view2 = this.mView;
        if (view2 != null) {
            C18P.A11(view2, AbstractC22361AkM.A0V(this));
        }
        GwR.A00(this, ECI.A0a(), 13);
    }
}
