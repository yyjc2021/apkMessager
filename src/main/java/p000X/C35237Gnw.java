package p000X;

import android.content.res.Resources;
import android.os.Bundle;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import androidx.fragment.app.Fragment;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.util.TriState;
import com.facebook.messaging.search.capsection.CapSectionParam;
import com.facebook.orca.R;
import com.google.common.base.Preconditions;
import redex.C$StoreFenceHelper;

/* renamed from: X.Gnw, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C35237Gnw implements InterfaceC36377HQc {

    /* renamed from: $t */
    public final int f1886$t;
    public final Object A00;

    public C35237Gnw(C34271dg c34271dg, int i) {
        this.f1886$t = i;
        this.A00 = c34271dg;
    }

    @Override // p000X.InterfaceC36377HQc
    public void Cfb() {
        C34271dg c34271dg = (C34271dg) this.A00;
        EVm eVm = new EVm();
        eVm.setArguments(C18N.A0G());
        C64492w3 c64492w3 = c34271dg.A09;
        if (c64492w3 != null) {
            c64492w3.A06 = TriState.NO;
            C64492w3.A02(c64492w3);
        }
        C0A7 c0a7 = new C0A7(c34271dg.getChildFragmentManager());
        String strA00 = C18M.A00(1246);
        c0a7.A0T(eVm, strA00, R.id._name_removed__res_0x7f0b0742);
        c0a7.A0X(strA00);
        c0a7.A06();
    }

    @Override // p000X.InterfaceC36377HQc
    public void Cfk(String str) {
        if (this.f1886$t == 0) {
            Fragment fragment = (Fragment) this.A00;
            C30599EVn c30599EVn = new C30599EVn();
            Bundle bundleA0G = C18N.A0G();
            bundleA0G.putString("global_search_param_tag", str);
            c30599EVn.setArguments(bundleA0G);
            View view = fragment.mView;
            if (view != null) {
                Object systemService = fragment.requireContext().getSystemService("input_method");
                Preconditions.checkNotNull(systemService);
                ((InputMethodManager) systemService).hideSoftInputFromWindow(view.getWindowToken(), 0);
            }
            C0A7 c0a7 = new C0A7(fragment.getChildFragmentManager());
            String strA00 = C18M.A00(446);
            c0a7.A0S(c30599EVn, strA00, R.id._name_removed__res_0x7f0b0968);
            c0a7.A0X(strA00);
            c0a7.A06();
        }
    }

    @Override // p000X.InterfaceC36377HQc
    public void Cg0(FN5 fn5, Integer num, String str, String str2) {
        boolean zIsEmpty;
        boolean z;
        C34271dg c34271dg = (C34271dg) this.A00;
        int iIntValue = num.intValue();
        if (fn5 == FN5.A06) {
            zIsEmpty = str.isEmpty();
            z = !zIsEmpty;
        } else {
            zIsEmpty = false;
            z = true;
        }
        if (fn5 == FN5.A03 || fn5 == FN5.A0W || fn5 == FN5.A0L || fn5 == FN5.A0G) {
            zIsEmpty = str.isEmpty();
            z = !zIsEmpty;
        }
        if (fn5 == FN5.A0D || fn5 == FN5.A0C || fn5 == FN5.A0B || fn5 == FN5.A08 || fn5 == FN5.A0g || fn5 == FN5.A0c || fn5 == FN5.A07 || fn5 == FN5.A0Y || fn5 == FN5.A0Z || fn5 == FN5.A0a || fn5 == FN5.A0f || fn5 == FN5.A0X || fn5 == FN5.A0U || fn5 == FN5.A0K) {
            z = false;
            zIsEmpty = true;
        }
        String strValueOf = String.valueOf(C34271dg.A01(c34271dg).A0G.A02);
        boolean zA0Q = C24750yX.A0Q(0, strValueOf, str);
        C24750yX.A0J(fn5, str2);
        String str3 = fn5.loggingName;
        C2N6.A07(str3, "messagingSearchTabType");
        CapSectionParam capSectionParam = new CapSectionParam();
        capSectionParam.A00 = 0;
        capSectionParam.A01 = 0;
        C2N6.A07(str3, "messagingSearchTabType");
        capSectionParam.A03 = str3;
        capSectionParam.A04 = str;
        capSectionParam.A05 = str2;
        capSectionParam.A07 = zIsEmpty;
        capSectionParam.A08 = false;
        capSectionParam.A09 = z;
        capSectionParam.A0A = zA0Q;
        capSectionParam.A02 = iIntValue;
        capSectionParam.A06 = strValueOf;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        EVj eVj = new EVj();
        Bundle bundleA0G = C18N.A0G();
        bundleA0G.putParcelable("cap_section_param", capSectionParam);
        eVj.setArguments(bundleA0G);
        View view = c34271dg.mView;
        if (view != null) {
            Object systemService = c34271dg.requireContext().getSystemService("input_method");
            Preconditions.checkNotNull(systemService);
            ((InputMethodManager) systemService).hideSoftInputFromWindow(view.getWindowToken(), 0);
        }
        C43961wV c43961wV = c34271dg.A0B;
        if (c43961wV != null && c43961wV.A05()) {
            c43961wV.A01().setImportantForAccessibility(4);
        }
        C0A7 c0a7 = new C0A7(c34271dg.getChildFragmentManager());
        c0a7.A0T(eVj, "cap_section_fragment_tag", R.id._name_removed__res_0x7f0b03e4);
        c0a7.A0X("cap_section_fragment_tag");
        c0a7.A06();
    }

    @Override // p000X.InterfaceC36377HQc
    public void DES(FN5 fn5) throws Resources.NotFoundException {
        C64492w3 c64492w3;
        if (this.f1886$t != 0 || (c64492w3 = ((C34271dg) this.A00).A09) == null) {
            return;
        }
        C24750yX.A0G(fn5, 0);
        c64492w3.A0E = fn5;
        C41703Jm6 c41703Jm6 = c64492w3.A0D;
        FbUserSession fbUserSession = c64492w3.A03;
        C24750yX.A0G(fbUserSession, 0);
        C41703Jm6.A00(fbUserSession, c41703Jm6);
    }
}
