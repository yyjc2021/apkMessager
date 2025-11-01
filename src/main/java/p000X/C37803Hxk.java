package p000X;

import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.LithoView;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.orca.R;
import com.facebook.orca.R$layout.C01932;
import com.facebook.privacy.zone.policy.ZonePolicy;
import java.util.HashMap;
import redex.C$StoreFenceHelper;

/* renamed from: X.Hxk, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C37803Hxk extends NH4 implements InterfaceC50584Ob0, InterfaceC50583Oaz {
    public Context A00;
    public Bundle A01;
    public NOT A02;
    public String A03;
    public String A04;
    public String A05;
    public String A06;
    public String A07;
    public String A08;
    public String A09;
    public String A0A;
    public String A0B;
    public String A0C;
    public String A0D;
    public String A0E;
    public HashMap A0F;
    public boolean A0G;

    @Override // p000X.NH4, p000X.InterfaceC50583Oaz
    public void newWebViewCreated(LVK lvk) {
        View view;
        ViewStub viewStub;
        NOT not;
        C24750yX.A0G(lvk, 0);
        Bundle bundle = this.A01;
        this.A0G = bundle.getBoolean("EXTRA_IAB_CALL_EXTENSION_IS_ADVERTISER_ELIGIBLE_FOR_NATIVE_CALL");
        String string = bundle.getString("EXTRA_IAB_CALL_EXTENSION_PAGE_NAME");
        if (string == null) {
            string = "";
        }
        this.A0A = string;
        String string2 = bundle.getString("EXTRA_IAB_CALL_EXTENSION_PAGE_ID");
        if (string2 == null) {
            string2 = "";
        }
        this.A09 = string2;
        String string3 = bundle.getString("EXTRA_IAB_CALL_EXTENSION_PAGE_PROFILE_PICTURE_URI");
        if (string3 == null) {
            string3 = "";
        }
        this.A0B = string3;
        String string4 = bundle.getString("EXTRA_IAB_CALL_EXTENSION_POST_ID");
        if (string4 == null) {
            string4 = "";
        }
        this.A0D = string4;
        String string5 = bundle.getString("EXTRA_IAB_CALL_EXTENSION_CALL_LINK");
        if (string5 == null) {
            string5 = "";
        }
        this.A06 = Uri.decode(string5);
        String string6 = bundle.getString("EXTRA_IAB_CALL_EXTENSION_AD_ID");
        if (string6 == null) {
            string6 = "";
        }
        this.A04 = string6;
        String string7 = bundle.getString("EXTRA_IAB_CALL_EXTENSION_AD_CLIENT_TOKEN");
        if (string7 == null) {
            string7 = "";
        }
        this.A03 = string7;
        String string8 = bundle.getString("EXTRA_IAB_CALL_EXTENSION_TELPHONE_NUMBER");
        if (string8 == null) {
            string8 = "";
        }
        this.A0C = string8;
        String string9 = bundle.getString("EXTRA_IAB_CALL_EXTENSION_DISPLAY_TELPHONE_NUMBER");
        if (string9 == null) {
            string9 = "";
        }
        this.A07 = string9;
        String string10 = bundle.getString("EXTRA_IAB_CALL_EXTENSION_ENTRY_POINT");
        if (string10 == null) {
            string10 = "";
        }
        this.A08 = string10;
        String string11 = bundle.getString("EXTRA_IAB_CALL_EXTENSION_TRACKING_CODES");
        if (string11 == null) {
            string11 = "";
        }
        this.A0E = string11;
        String string12 = bundle.getString("EXTRA_IAB_CALL_EXTENSION_CLICK_SESSION_ID");
        String str = string12 != null ? string12 : "";
        this.A05 = str;
        if (str.length() == 0) {
            this.A05 = String.valueOf(AbstractC17160jp.A00());
        }
        HashMap map = this.A0F;
        map.put("EXTRA_IAB_CALL_EXTENSION_PAGE_ID", this.A09);
        map.put("EXTRA_IAB_CALL_EXTENSION_TRACKING_CODES", this.A0E);
        map.put("EXTRA_IAB_CALL_EXTENSION_AD_ID", this.A04);
        map.put("EXTRA_IAB_CALL_EXTENSION_ENTRY_POINT", this.A08);
        map.put("EXTRA_IAB_CALL_EXTENSION_CLICK_SESSION_ID", this.A05);
        FbUserSession fbUserSessionA02 = C1BN.A02();
        InterfaceC50561OYr interfaceC50561OYr = this.mFragmentController;
        if (interfaceC50561OYr == null || (view = ((LLK) interfaceC50561OYr).A0D) == null || (viewStub = (ViewStub) view.findViewById(R.id._name_removed__res_0x7f0b0f40)) == null) {
            return;
        }
        Context context = this.A00;
        C41681s6 c41681s6A0L = AbstractC22352AkD.A0L(context);
        Bundle bundle2 = null;
        C49332Fj c49332FjA0b = AbstractC165607oQ.A0b(new C43769Kkr(this, 8));
        C38397IJu c38397IJu = new C38397IJu();
        String str2 = this.A07;
        String str3 = this.A08;
        boolean z = true;
        if ((str3 == null || !str3.equalsIgnoreCase("SINGLE_VIDEO")) && ((str3 == null || !str3.equalsIgnoreCase("VIDEO_CHANNEL_SINGLE_VIDEO")) && (str3 == null || !str3.equalsIgnoreCase("WATCH_SINGLE_VIDEO")))) {
            z = false;
        }
        InterfaceC89594Fw interfaceC89594Fw = IQ2.A09;
        C24750yX.A0G(fbUserSessionA02, 1);
        IQ2 iq2 = new IQ2();
        iq2.A01 = fbUserSessionA02;
        iq2.A00 = context;
        iq2.A02 = c49332FjA0b;
        iq2.A04 = str2;
        iq2.A06 = true;
        iq2.A03 = c38397IJu;
        iq2.A05 = z;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        LithoView lithoViewA03 = LithoView.A03(iq2, c41681s6A0L);
        viewStub.setLayoutResource(C01932._name_removed__res_0x7f1e0522);
        View viewInflate = viewStub.inflate();
        C24750yX.A0K(viewInflate, "null cannot be cast to non-null type com.facebook.resources.ui.FbLinearLayout");
        ((ViewGroup) viewInflate).addView(lithoViewA03);
        if (!this.A01.getBoolean("EXTRA_IAB_CALL_EXTENSION_SKIP_NATIVE_CALL_FOR_CE_ELIGIBILITY_CHECK", false)) {
            boolean z2 = bundle.getBoolean("EXTRA_IAB_CALL_EXTENSION_SHOULD_USE_NATIVE_CALL", false);
            boolean z3 = bundle.getBoolean("EXTRA_IAB_CALL_EXTENSION_IS_ADVERTISER_ELIGIBLE_FOR_NATIVE_CALL", false);
            if (z2 && z3) {
                ((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36320682996417248L);
            }
        }
        this.A02 = NOT.A00();
        LLK llk = (LLK) interfaceC50561OYr;
        if (llk.A0A != null && !AbstractC18130li.A0Q(this.A09) && (not = this.A02) != null) {
            not.A05(llk.A0A, llk.A0g, "CALL_EXTENSION_DATA_FETCH", C18O.A0x("EXTRA_IAB_CALL_EXTENSION_PAGE_ID", this.A09));
        }
        InterfaceC50561OYr interfaceC50561OYr2 = this.mFragmentController;
        ZonePolicy zonePolicy = null;
        if (interfaceC50561OYr2 != null) {
            LLK llk2 = (LLK) interfaceC50561OYr2;
            bundle2 = llk2.A0A;
            zonePolicy = llk2.A0g;
        }
        HashMap map2 = this.A0F;
        NOT not2 = this.A02;
        C24750yX.A0G(map2, 1);
        if (not2 != null) {
            not2.A06(bundle2, zonePolicy, "CALL_EXTENSION_RENDER", map2);
        }
    }
}
