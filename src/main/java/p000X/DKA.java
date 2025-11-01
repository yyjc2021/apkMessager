package p000X;

import android.content.Context;
import android.net.Uri;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.LithoView;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.mig.scheme.interfaces.MigColorScheme;

/* loaded from: classes6.dex */
public final class DKA implements EB1 {
    public final /* synthetic */ C24778BlH A00;

    public DKA(C24778BlH c24778BlH) {
        this.A00 = c24778BlH;
    }

    @Override // p000X.EB1
    public void Bop() {
        C24778BlH c24778BlH = this.A00;
        C27862DAx c27862DAx = c24778BlH.A03;
        C2ON c2on = c24778BlH.A00;
        BRU bru = c24778BlH.A04;
        String str = bru.A0B;
        String str2 = bru.A08;
        String str3 = bru.A0A;
        Integer num = c24778BlH.A06;
        String str4 = c24778BlH.A07;
        long jA00 = C27862DAx.A00(num, str);
        long jA01 = C27862DAx.A01(str2);
        if (str2 == null) {
            str3 = null;
        }
        C27862DAx.A05(c2on, c27862DAx, Long.valueOf(jA00), Long.valueOf(jA01), "header_ai_studio_button_rendered", str3, str4, C27862DAx.A04(false, false, false), AbstractC27678Czn.A01(num), 0);
    }

    @Override // p000X.EB1
    public void Bq0() {
        C24778BlH c24778BlH = this.A00;
        C27862DAx c27862DAx = c24778BlH.A03;
        C2ON c2on = c24778BlH.A00;
        BRU bru = c24778BlH.A04;
        c27862DAx.A08(c2on, c24778BlH.A06, bru.A0B, bru.A08, bru.A0A, c24778BlH.A07, false);
    }

    @Override // p000X.EB1
    public void Bv6() {
        C27214Cqj c27214Cqj = this.A00.A02;
        C23341B4m c23341B4m = c27214Cqj.A00;
        C27862DAx c27862DAxA0N = AbstractC22357AkI.A0N(c23341B4m.A0Y);
        C2ON c2onA01 = C23341B4m.A01(c23341B4m);
        BRU bru = c27214Cqj.A01;
        String str = bru.A0B;
        String str2 = bru.A08;
        String str3 = bru.A0A;
        Integer num = C23341B4m.A04(c23341B4m).A09;
        String strA02 = C27840D9e.A02(c23341B4m);
        long jA00 = C27862DAx.A00(num, str);
        long jA01 = C27862DAx.A01(str2);
        if (str2 == null) {
            str3 = null;
        }
        C27862DAx.A05(c2onA01, c27862DAxA0N, Long.valueOf(jA00), Long.valueOf(jA01), "header_ai_studio_button_clicked", str3, strA02, C27862DAx.A04(false, false, false), AbstractC27678Czn.A01(num), 0);
        DWX dwx = c23341B4m.A0D;
        if (dwx != null) {
            dwx.BJJ();
        }
        C22367AkT c22367AkTA0G = C18O.A0G();
        if (c22367AkTA0G != null) {
            Context contextRequireContext = c23341B4m.requireContext();
            C0X0 c0x0 = c23341B4m.mFragmentManager;
            InterfaceC875145m interfaceC875145m = c23341B4m.A06;
            if (interfaceC875145m == null) {
                AbstractC22352AkD.A16();
                throw C0RU.createAndThrow();
            }
            C2ON c2onA012 = (!C23341B4m.A04(c23341B4m).A0E || C23341B4m.A01(c23341B4m) == C2ON.A0B || C23341B4m.A01(c23341B4m) == C2ON.A0e || C23341B4m.A01(c23341B4m) == C2ON.A0Z) ? C23341B4m.A01(c23341B4m) : C2ON.A0W;
            FbUserSession fbUserSessionA08 = AbstractC93764aE.A08(contextRequireContext);
            InterfaceC09800Mt[] interfaceC09800MtArr = C22367AkT.A09;
            if (AbstractC22357AkI.A0P(c22367AkTA0G.A00).A15(fbUserSessionA08)) {
                C22367AkT.A02(contextRequireContext, c0x0, c2onA012, fbUserSessionA08, interfaceC875145m, c22367AkTA0G, false, true, true);
            }
        }
        View view = c23341B4m.mView;
        if (view != null) {
            AbstractC22363AkO.A10(view);
        }
        C23341B4m.A04(c23341B4m);
    }

    @Override // p000X.EB1
    public void Bv8() {
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0084  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x00cd  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x00ed  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0104  */
    @Override // p000X.EB1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void Bv9() {
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        C24778BlH c24778BlH = this.A00;
        C27214Cqj c27214Cqj = c24778BlH.A02;
        ThreadKey threadKey = c24778BlH.A04.A07;
        C23341B4m c23341B4m = c27214Cqj.A00;
        C27862DAx c27862DAxA0N = AbstractC22357AkI.A0N(c23341B4m.A0Y);
        C2ON c2onA01 = C23341B4m.A01(c23341B4m);
        BRU bru = c27214Cqj.A01;
        String str = bru.A0B;
        String str2 = bru.A08;
        String str3 = bru.A0A;
        Integer num = C23341B4m.A04(c23341B4m).A09;
        String strA02 = C27840D9e.A02(c23341B4m);
        long jA00 = C27862DAx.A00(num, str);
        long jA01 = C27862DAx.A01(str2);
        if (str2 == null) {
            str3 = null;
        }
        C27862DAx.A05(c2onA01, c27862DAxA0N, Long.valueOf(jA00), Long.valueOf(jA01), "header_more_menu_button_clicked", str3, strA02, C27862DAx.A04(false, false, false), AbstractC27678Czn.A01(num), 0);
        C45761zk c45761zkA0O = AbstractC93754aD.A0O();
        View view = c23341B4m.mView;
        if (view != null) {
            AbstractC22363AkO.A10(view);
        }
        FbUserSession fbUserSessionA0C = AbstractC165607oQ.A0C(c23341B4m.A0i);
        LithoView lithoView = c23341B4m.A09;
        C24750yX.A0K(lithoView, C18M.A00(0));
        MigColorScheme migColorSchemeA0o = AbstractC165627oS.A0o(c23341B4m.A0W);
        C2ON c2onA012 = C23341B4m.A01(c23341B4m);
        BTM btm = bru.A05;
        Uri uri = (Uri) btm.A00;
        if (threadKey != null) {
            z = threadKey.A13();
        }
        boolean zA1X = C18N.A1X(AbstractC22361AkM.A0a(c23341B4m), 72342406204367610L);
        BRU bru2 = C23109AxG.A00(c23341B4m).A02;
        boolean zA1W = C18O.A1W(bru2 != null ? bru2.A02 : null, EnumC25983CMd.ONLY_ME);
        boolean z5 = bru.A0H;
        if (AbstractC22355AkG.A1Z(AbstractC165607oQ.A0C(c23341B4m.A0i), btm.A01)) {
            C23341B4m.A06(c23341B4m);
            z2 = C18N.A1X(C1CO.A0B(AbstractC165607oQ.A0C(c23341B4m.A0i), 0), 2342168481099831829L);
        }
        C23341B4m.A06(c23341B4m);
        if (C18N.A1X(C1CO.A05(AbstractC165607oQ.A0C(c23341B4m.A0i)), 72340890083334277L)) {
            z3 = bru.A0I;
        }
        if (bru.A0G) {
            z4 = C18N.A1X(AbstractC22361AkM.A0a(c23341B4m), 72341650292743591L);
        }
        AbstractC26257CaS.A00(uri, lithoView, c2onA012, fbUserSessionA0C, c45761zkA0O, migColorSchemeA0o, str, new C22368AkU(13, bru, threadKey, c23341B4m, c27214Cqj.A02), C29692Dwl.A00(c23341B4m, bru, 15), C29692Dwl.A00(c23341B4m, bru, 16), new L8D(35, bru, threadKey, c23341B4m), new L8D(36, bru, threadKey, c23341B4m), C29692Dwl.A00(c23341B4m, bru, 17), C29692Dwl.A00(c23341B4m, bru, 18), new L8D(37, bru, threadKey, c23341B4m), null, false, z, zA1X, zA1W, z5, z2, z3, z4);
    }

    @Override // p000X.EB1
    public void ByF() {
        C24778BlH c24778BlH = this.A00;
        C27862DAx c27862DAx = c24778BlH.A03;
        C2ON c2on = c24778BlH.A00;
        BRU bru = c24778BlH.A04;
        String str = bru.A0B;
        String str2 = bru.A08;
        String str3 = bru.A0A;
        Integer num = c24778BlH.A06;
        String str4 = c24778BlH.A07;
        long jA00 = C27862DAx.A00(num, str);
        long jA01 = C27862DAx.A01(str2);
        if (str2 == null) {
            str3 = null;
        }
        C27862DAx.A05(c2on, c27862DAx, Long.valueOf(jA00), Long.valueOf(jA01), "header_more_menu_button_rendered", str3, str4, C27862DAx.A04(false, false, false), AbstractC27678Czn.A01(num), 0);
    }

    @Override // p000X.EB1
    public void CGs() {
        C24778BlH c24778BlH = this.A00;
        Integer num = c24778BlH.A06;
        if (num == C0RG.A01) {
            C27862DAx c27862DAx = c24778BlH.A03;
            C2ON c2on = c24778BlH.A00;
            BRU bru = c24778BlH.A04;
            c27862DAx.A0C(c2on, bru.A0B, bru.A08, bru.A0A, c24778BlH.A07, false, false);
        } else if (num == C0RG.A0C) {
            C27862DAx c27862DAx2 = c24778BlH.A03;
            C2ON c2on2 = c24778BlH.A00;
            BRU bru2 = c24778BlH.A04;
            String str = bru2.A0B;
            String str2 = bru2.A08;
            String str3 = bru2.A0A;
            String str4 = c24778BlH.A07;
            long jA02 = C27862DAx.A02(str);
            long jA01 = C27862DAx.A01(str2);
            if (str2 == null) {
                str3 = null;
            }
            C27862DAx.A05(c2on2, c27862DAx2, Long.valueOf(jA02), Long.valueOf(jA01), "text_screen_x_button_clicked", str3, str4, C27862DAx.A04(false, false, false), C05A.A0E(), 0);
        }
        if (c24778BlH.A09) {
            C23341B4m c23341B4m = c24778BlH.A02.A00;
            FragmentActivity activity = c23341B4m.A0d.getActivity();
            if (c23341B4m.isAdded() && activity != null) {
                activity.onBackPressed();
                return;
            }
            InterfaceC875145m interfaceC875145m = c23341B4m.A06;
            if (interfaceC875145m != null) {
                if (!interfaceC875145m.Baj()) {
                    C18960nH.A0E(C23341B4m.__redex_internal_original_name, "onClickBackOnSingleBot: fragment is not attached");
                    return;
                }
                InterfaceC875145m interfaceC875145m2 = c23341B4m.A06;
                if (interfaceC875145m2 != null) {
                    interfaceC875145m2.Coh(C23341B4m.__redex_internal_original_name);
                    return;
                }
            }
            C24750yX.A0O("contentViewManager");
            throw C0RU.createAndThrow();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0058  */
    @Override // p000X.EB1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void CMl() {
        boolean z;
        C24778BlH c24778BlH = this.A00;
        C27214Cqj c27214Cqj = c24778BlH.A02;
        ThreadKey threadKey = c24778BlH.A04.A07;
        if (threadKey != null) {
            C23341B4m c23341B4m = c27214Cqj.A00;
            C27862DAx c27862DAxA0N = AbstractC22357AkI.A0N(c23341B4m.A0Y);
            C2ON c2onA01 = C23341B4m.A01(c23341B4m);
            BRU bru = c27214Cqj.A01;
            String str = bru.A0B;
            String str2 = bru.A08;
            String str3 = bru.A0A;
            Integer num = C23341B4m.A04(c23341B4m).A09;
            String strA02 = C27840D9e.A02(c23341B4m);
            long jA00 = C27862DAx.A00(num, str);
            long jA01 = C27862DAx.A01(str2);
            if (str2 == null) {
                str3 = null;
            }
            C27862DAx.A05(c2onA01, c27862DAxA0N, Long.valueOf(jA00), Long.valueOf(jA01), "header_thread_details_clicked", str3, strA02, C27862DAx.A04(false, false, false), AbstractC27678Czn.A01(num), 0);
            EnumC28021Bz enumC28021Bz = c23341B4m.A0H;
            if (enumC28021Bz != EnumC28021Bz.A09) {
                z = enumC28021Bz == EnumC28021Bz.A2e;
            }
            C35537Gu0 c35537Gu0A14 = ((HTL) C273418w.A0D(c23341B4m.A0a)).A14(c23341B4m.getContext(), AbstractC165607oQ.A0C(c23341B4m.A0i), new DR0(c23341B4m, z));
            DWX dwx = c23341B4m.A0D;
            if (dwx != null) {
                dwx.A0G.set(true);
            }
            c35537Gu0A14.DAf(threadKey, 0, true);
        }
    }

    @Override // p000X.EB1
    public void CMp() {
        C24778BlH c24778BlH = this.A00;
        C27862DAx c27862DAx = c24778BlH.A03;
        C2ON c2on = c24778BlH.A00;
        BRU bru = c24778BlH.A04;
        String str = bru.A0B;
        String str2 = bru.A08;
        String str3 = bru.A0A;
        Integer num = c24778BlH.A06;
        String str4 = c24778BlH.A07;
        long jA00 = C27862DAx.A00(num, str);
        long jA01 = C27862DAx.A01(str2);
        if (str2 == null) {
            str3 = null;
        }
        C27862DAx.A05(c2on, c27862DAx, Long.valueOf(jA00), Long.valueOf(jA01), "header_rendered", str3, str4, C27862DAx.A04(false, false, false), AbstractC27678Czn.A01(num), 0);
    }
}
