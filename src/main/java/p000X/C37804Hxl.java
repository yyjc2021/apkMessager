package p000X;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.view.ViewStub;
import android.widget.LinearLayout;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.orca.R;
import com.facebook.orca.R$layout.C01932;
import com.facebook.privacy.zone.policy.ZonePolicy;
import com.facebook.resources.p103ui.FbTextView;
import java.util.HashMap;

/* renamed from: X.Hxl, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C37804Hxl extends NH4 implements InterfaceC50584Ob0, InterfaceC50583Oaz {
    public Context A00;
    public Intent A01;
    public Bundle A02;
    public View A03;
    public NOT A04;
    public FbTextView A05;
    public FbTextView A06;
    public String A07;
    public String A08;
    public HashMap A09;
    public LinearLayout A0A;
    public String A0B;
    public String A0C;
    public String A0D;
    public String A0E;
    public String A0F;

    public static void A00(C37804Hxl c37804Hxl, String str) {
        c37804Hxl.A01 = new Intent(str).setData(C0C4.A04(AbstractC10760Rg.A0Z("tel:", c37804Hxl.A08)));
    }

    public static final void A01(C37804Hxl c37804Hxl, String str) {
        Bundle bundle;
        InterfaceC50561OYr interfaceC50561OYr = c37804Hxl.mFragmentController;
        ZonePolicy zonePolicy = null;
        if (interfaceC50561OYr != null) {
            LLK llk = (LLK) interfaceC50561OYr;
            bundle = llk.A0A;
            zonePolicy = llk.A0g;
        } else {
            bundle = null;
        }
        HashMap map = c37804Hxl.A09;
        NOT not = c37804Hxl.A04;
        C24750yX.A0G(map, 1);
        if (not != null) {
            not.A06(bundle, zonePolicy, str, map);
        }
    }

    @Override // p000X.NH4, p000X.InterfaceC50583Oaz
    public void newWebViewCreated(LVK lvk) {
        ViewStub viewStub;
        Bundle bundle;
        InterfaceC50561OYr interfaceC50561OYr;
        Bundle bundle2;
        C24750yX.A0G(lvk, 0);
        View view = this.mRootView;
        if (view == null || (viewStub = (ViewStub) view.findViewById(R.id._name_removed__res_0x7f0b0394)) == null) {
            return;
        }
        Bundle bundle3 = this.A02;
        this.A0B = bundle3.getString("EXTRA_IAB_CALL_EXTENSION_AD_ID");
        viewStub.setLayoutResource(C01932._name_removed__res_0x7f1e00f3);
        View viewInflate = viewStub.inflate();
        C24750yX.A0K(viewInflate, AbstractC22351AkC.A00(27));
        LinearLayout linearLayout = (LinearLayout) viewInflate;
        this.A0A = linearLayout;
        ZonePolicy zonePolicy = null;
        this.A06 = linearLayout != null ? AbstractC36435HSq.A0z(linearLayout, R.id._name_removed__res_0x7f0b0392) : null;
        LinearLayout linearLayout2 = this.A0A;
        this.A03 = linearLayout2 != null ? linearLayout2.findViewById(R.id._name_removed__res_0x7f0b038e) : null;
        LinearLayout linearLayout3 = this.A0A;
        this.A05 = linearLayout3 != null ? AbstractC36435HSq.A0z(linearLayout3, R.id._name_removed__res_0x7f0b038f) : null;
        this.A08 = bundle3.getString("EXTRA_IAB_CALL_EXTENSION_TELPHONE_NUMBER");
        this.A0D = bundle3.getString("EXTRA_IAB_CALL_EXTENSION_PAGE_ID");
        this.A0E = bundle3.getString("EXTRA_IAB_CALL_EXTENSION_PAGE_NAME");
        this.A07 = bundle3.getString("EXTRA_IAB_CALL_EXTENSION_DISPLAY_TELPHONE_NUMBER");
        this.A0F = bundle3.getString("EXTRA_IAB_CALL_EXTENSION_TRACKING_CODES");
        this.A0C = bundle3.getString("EXTRA_IAB_CALL_EXTENSION_ENTRY_POINT");
        String str = this.A0D;
        if (str != null) {
            this.A09.put("EXTRA_IAB_CALL_EXTENSION_PAGE_ID", str);
            if (this.A04 != null && (interfaceC50561OYr = this.mFragmentController) != null && ((LLK) interfaceC50561OYr).A0A != null && this.A0E == null) {
                HashMap mapA0w = AnonymousClass001.A0w();
                mapA0w.put("EXTRA_IAB_CALL_EXTENSION_PAGE_ID", str);
                NOT not = this.A04;
                if (not != null) {
                    InterfaceC50561OYr interfaceC50561OYr2 = this.mFragmentController;
                    if (interfaceC50561OYr2 != null) {
                        LLK llk = (LLK) interfaceC50561OYr2;
                        bundle2 = llk.A0A;
                        zonePolicy = llk.A0g;
                    } else {
                        bundle2 = null;
                    }
                    not.A05(bundle2, zonePolicy, "CALL_EXTENSION_DATA_FETCH", mapA0w);
                }
            }
        }
        String str2 = this.A0F;
        if (str2 != null) {
            this.A09.put("EXTRA_IAB_CALL_EXTENSION_TRACKING_CODES", str2);
        }
        String str3 = this.A0B;
        if (str3 != null) {
            this.A09.put("EXTRA_IAB_CALL_EXTENSION_AD_ID", str3);
        }
        String str4 = this.A0C;
        if (str4 != null) {
            this.A09.put("EXTRA_IAB_CALL_EXTENSION_ENTRY_POINT", str4);
        }
        this.A04 = NOT.A00();
        FbTextView fbTextView = this.A06;
        if (fbTextView != null) {
            if (this.A07 == null) {
                fbTextView.setText("");
            } else {
                String strA0b = AbstractC10760Rg.A0b(this.A00.getResources().getString(R.string._name_removed__res_0x7f1400bd), this.A07, ' ');
                FbTextView fbTextView2 = this.A06;
                if (fbTextView2 != null) {
                    fbTextView2.setText(strA0b);
                }
            }
        }
        FbUserSession fbUserSessionA0M = AbstractC93754aD.A0M(this.A00);
        View view2 = this.A03;
        if (view2 != null && this.mFragmentController != null && this.A08 != null && this.A07 != null && this.A04 != null) {
            K0A.A02(view2, this, fbUserSessionA0M, 3);
            FbTextView fbTextView3 = this.A05;
            if (fbTextView3 != null) {
                AbstractC36436HSr.A14(this.A00.getResources(), fbTextView3, R.string._name_removed__res_0x7f14011b);
            }
        }
        HashMap map = this.A09;
        NOT not2 = this.A04;
        InterfaceC50561OYr interfaceC50561OYr3 = this.mFragmentController;
        ZonePolicy zonePolicy2 = null;
        if (interfaceC50561OYr3 != null) {
            LLK llk2 = (LLK) interfaceC50561OYr3;
            bundle = llk2.A0A;
            zonePolicy2 = llk2.A0g;
        } else {
            bundle = null;
        }
        C24750yX.A0G(map, 1);
        if (not2 != null) {
            not2.A06(bundle, zonePolicy2, "CALL_EXTENSION_RENDER", map);
        }
        A00(this, ECE.A00(4));
        if (bundle3.getBoolean("EXTRA_IAB_CALL_EXTENSION_SKIP_NATIVE_CALL_FOR_CE_ELIGIBILITY_CHECK", false)) {
            return;
        }
        boolean z = bundle3.getBoolean("EXTRA_IAB_CALL_EXTENSION_SHOULD_USE_NATIVE_CALL", false);
        boolean z2 = bundle3.getBoolean("EXTRA_IAB_CALL_EXTENSION_IS_ADVERTISER_ELIGIBLE_FOR_NATIVE_CALL", false);
        if (z && z2) {
            ((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36320682996417248L);
        }
    }

    @Override // p000X.NH4, p000X.InterfaceC50584Ob0
    public void onRequestPermissionResult(boolean z) {
        String str;
        if (z) {
            A00(this, "android.intent.action.CALL");
            str = "CALL_EXTENSION_CALL_INITIATED_DIRECTLY";
        } else {
            str = "CALL_EXTENSION_CALL_INITIATED_INDIRECTLY";
        }
        A01(this, str);
        AbstractC93754aD.A14(this.A00);
        Intent intent = this.A01;
        if (intent != null) {
            AbstractC10200Or.A0B(this.A00, intent);
        }
    }
}
