package p000X;

import android.content.Context;
import android.content.res.Resources;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.inputmethod.InputMethodManager;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.LithoView;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableMap;
import java.util.List;
import redex.C$StoreFenceHelper;

/* loaded from: classes7.dex */
public final class EVV extends C62082rd {
    public static final String __redex_internal_original_name = "RestrictedListPickerFragment";
    public LithoView A00;
    public C32947Ffn A01;
    public FbUserSession A02;
    public final C0K4 A03 = C30379EKm.A00(this, 45);
    public final C0K4 A07 = C30379EKm.A00(this, 49);
    public final C0K4 A05 = C30379EKm.A00(this, 47);
    public final C0K4 A04 = C30379EKm.A00(this, 46);
    public final C0K4 A06 = C30379EKm.A00(this, 48);

    @Override // p000X.C62082rd
    public void A1S(Bundle bundle) {
        this.A02 = C18P.A0L(this);
        Context contextA02 = AbstractC22354AkF.A02(this, 164124);
        FbUserSession fbUserSession = this.A02;
        if (fbUserSession == null) {
            C18N.A1A();
            throw C0RU.createAndThrow();
        }
        C32947Ffn c32947Ffn = new C32947Ffn();
        c32947Ffn.A00 = contextA02;
        c32947Ffn.A01 = fbUserSession;
        c32947Ffn.A03 = AbstractC29061Hl.A00(contextA02, fbUserSession, 100639);
        c32947Ffn.A04 = C273318u.A01(contextA02, 66697);
        c32947Ffn.A02 = AbstractC165607oQ.A0N();
        c32947Ffn.A08 = new C35292GpZ(c32947Ffn, 8);
        Fz9 fz9 = new Fz9(c32947Ffn);
        C35382Gr3 c35382Gr3 = new C35382Gr3();
        c35382Gr3.A00 = new C35414Gre(fz9);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c32947Ffn.A05 = c35382Gr3;
        c32947Ffn.A09 = C17700kr.A00;
        c32947Ffn.A0A = true;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A01 = c32947Ffn;
    }

    public void A1X() {
        C0K4 c0k4 = this.A04;
        if (((InterfaceC875145m) c0k4.getValue()).Baj()) {
            ((InterfaceC875145m) c0k4.getValue()).Coh("restricted_list_picker_fragment");
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) throws Resources.NotFoundException {
        String str;
        int iA02 = C0DX.A02(-2104267503);
        AbstractC165627oS.A0L().A05(this);
        this.A00 = ECH.A0E(this);
        C32947Ffn c32947Ffn = this.A01;
        if (c32947Ffn == null) {
            str = "presenter";
        } else {
            c32947Ffn.A07 = this;
            c32947Ffn.A0A = true;
            C35292GpZ c35292GpZ = c32947Ffn.A08;
            C24750yX.A0G(c35292GpZ, 0);
            C0K4 c0k4 = this.A07;
            GAw gAw = (GAw) c0k4.getValue();
            LithoView lithoView = this.A00;
            if (lithoView != null) {
                MigColorScheme migColorScheme = (MigColorScheme) this.A03.getValue();
                GwU gwUA00 = GwU.A00(this, 37);
                C24750yX.A0G(migColorScheme, 1);
                gAw.A00 = lithoView;
                gAw.A02 = migColorScheme;
                gAw.A01 = c35292GpZ;
                gAw.A03 = gwUA00;
                ((GAw) c0k4.getValue()).A00(C17700kr.A00, true);
                Context context = c32947Ffn.A00;
                C32760Fb6 c32760Fb6 = (C32760Fb6) C273318u.A05(context, 99248);
                C273318u.A05(context, 98582);
                C35309Gpr c35309Gpr = new C35309Gpr(c32947Ffn, 8);
                F3M f3m = new F3M(c32947Ffn, 8);
                FbUserSession fbUserSession = c32947Ffn.A01;
                C35347GqU c35347GqU = new C35347GqU(context, null, fbUserSession, null, FN5.A0P, null, null, c32947Ffn.A05, null, null, null);
                List listA07 = C24750yX.A07(f3m);
                AbstractC22360AkL.A1O(fbUserSession, context);
                C35336GqI c35336GqI = new C35336GqI();
                c35336GqI.A00 = fbUserSession;
                c35336GqI.A01 = new C30424EMn(c35336GqI, 5);
                c35336GqI.A03 = new EEX(c35336GqI, 31);
                c35336GqI.A02 = new C35393GrH(c35336GqI, 5);
                c35336GqI.A04 = new EEX(c35336GqI, 32);
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                GCG gcg = (GCG) C273418w.A0D(c32760Fb6.A01);
                C2B8 c2b8 = c32760Fb6.A04;
                ImmutableMap immutableMapA00 = F3T.A00(fbUserSession, c2b8, gcg.A02(fbUserSession, c2b8, false, false), C273418w.A0D(c32760Fb6.A02));
                GLC glcA00 = GLC.A00(c35347GqU, listA07, c2b8._loggingName);
                F3L f3l = F3L.A01;
                ImmutableList.Builder builder = glcA00.A08;
                builder.add((Object) f3l);
                builder.add((Object) c35336GqI);
                glcA00.A09.add((Object) c35309Gpr);
                glcA00.A02(C05A.A04(immutableMapA00).keySet());
                C273418w.A0G(c32760Fb6.A03);
                c32947Ffn.A06 = new Fz8(C34259GFd.A00(context, fbUserSession, glcA00));
                Context context2 = c32947Ffn.A00;
                C273318u.A05(context2, 99249);
                List listA072 = C24750yX.A07(new F3M(c32947Ffn, 9));
                Context context3 = c32947Ffn.A00;
                C273318u.A05(context3, 98585);
                EMP empA00 = C34265GFj.A00(context3, c32947Ffn.A01, null, null, new C35236Gnv(2), null, null, c32947Ffn.A05, null);
                FbUserSession fbUserSession2 = c32947Ffn.A01;
                C18O.A1L(context2, 2, fbUserSession2);
                AbstractC272018e.A05(164215);
                C30242EEp c30242EEpA00 = C34266GFl.A00(context2, fbUserSession2, C2B8.A0R);
                GLC glcA002 = GLC.A00(empA00, listA072, "restricted_accounts_picker_null_state");
                glcA002.A02(C24750yX.A07(c30242EEpA00));
                AbstractC272018e.A05(99232);
                C34259GFd.A00(context2, fbUserSession2, glcA002).A0E(new C34222GDf(null, null, null, 0, 40, false, true));
                LithoView lithoView2 = this.A00;
                if (lithoView2 != null) {
                    C0DX.A08(-882767410, iA02);
                    return lithoView2;
                }
            }
            str = "lithoView";
        }
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroyView() {
        int iA02 = C0DX.A02(-1973565372);
        C32947Ffn c32947Ffn = this.A01;
        if (c32947Ffn == null) {
            AbstractC165607oQ.A1C();
            throw C0RU.createAndThrow();
        }
        c32947Ffn.A07 = null;
        super.onDestroyView();
        C0DX.A08(-1812909987, iA02);
    }

    @Override // androidx.fragment.app.Fragment
    public void onPause() {
        int iA02 = C0DX.A02(-2074885654);
        super.onPause();
        InputMethodManager inputMethodManager = (InputMethodManager) this.A05.getValue();
        LithoView lithoView = this.A00;
        if (lithoView == null) {
            C24750yX.A0O("lithoView");
            throw C0RU.createAndThrow();
        }
        AbstractC22359AkK.A1A(lithoView, inputMethodManager);
        C0DX.A08(-1645911672, iA02);
    }
}
