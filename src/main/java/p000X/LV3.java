package p000X;

import android.content.Context;
import android.net.Uri;
import android.view.View;
import android.view.ViewStub;
import android.widget.Button;
import android.widget.ImageView;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.orca.R;
import com.facebook.orca.R$layout.C01932;
import com.facebook.widget.text.BetterTextView;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes9.dex */
public final class LV3 extends NH4 implements InterfaceC50584Ob0, InterfaceC50583Oaz, InterfaceC50582Oay, InterfaceC50581Oax {
    public static final CallerContext A0C = CallerContext.A0B("P2MInAppBrowserController");
    public static final C53F A0D;
    public Uri A00;
    public EnumC56832SXu A01;
    public EnumC46657MKj A02;
    public InterfaceC90234Iy A03;
    public NOT A04;
    public C273418w A05;
    public String A06;
    public String A07;
    public String A08;
    public Map A09;
    public Map A0A;
    public boolean A0B;

    static {
        C53G c53gA0E = AbstractC165607oQ.A0E();
        ((HTF) c53gA0E).A05 = C53U.A00(8.0f);
        A0D = new C53F(c53gA0E);
    }

    public static final void A00(FbUserSession fbUserSession, LV3 lv3) {
        ViewStub viewStub;
        try {
            Map map = lv3.A09;
            String strA0c = AnonymousClass001.A0c("seller_id", map);
            Long lA0c = strA0c != null ? C18O.A0c(strA0c) : null;
            InterfaceC50561OYr interfaceC50561OYr = lv3.mFragmentController;
            if (interfaceC50561OYr != null) {
                View view = ((LLK) interfaceC50561OYr).A0D;
                try {
                    if (view != null && (viewStub = (ViewStub) view.findViewById(R.id._name_removed__res_0x7f0b105b)) != null) {
                        View viewA04 = AbstractC44811L6q.A04(viewStub, C01932._name_removed__res_0x7f1e05d3);
                        BetterTextView betterTextView = (BetterTextView) viewA04.findViewById(R.id._name_removed__res_0x7f0b08e0);
                        Uri uri = lv3.A00;
                        String queryParameter = uri.getQueryParameter("footer_title");
                        if (queryParameter == null) {
                            throw AnonymousClass001.A0P("Required value was null.");
                        }
                        betterTextView.setText(queryParameter);
                        Context context = lv3.mContext;
                        C41611rx c41611rx = C41601rw.A02;
                        betterTextView.setTextColor(c41611rx.A02(context));
                        BetterTextView betterTextView2 = (BetterTextView) viewA04.findViewById(R.id._name_removed__res_0x7f0b08de);
                        String queryParameter2 = uri.getQueryParameter("footer_subtitle");
                        if (queryParameter2 == null) {
                            throw AnonymousClass001.A0P("Required value was null.");
                        }
                        betterTextView2.setText(queryParameter2);
                        betterTextView2.setTextColor(c41611rx.A02(lv3.mContext));
                        String queryParameter3 = uri.getQueryParameter("footer_icon_url");
                        if (queryParameter3 == null) {
                            throw AnonymousClass001.A0P("Required value was null.");
                        }
                        AbstractC1286864n.A01(AbstractC93734aB.A0F(queryParameter3), (ImageView) AbstractC22353AkE.A0G(viewA04, R.id._name_removed__res_0x7f0b08da), A0D, A0C);
                        Button button = (Button) AbstractC22353AkE.A0G(viewA04, R.id._name_removed__res_0x7f0b08d3);
                        String queryParameter4 = uri.getQueryParameter("footer_cta");
                        if (queryParameter4 == null) {
                            throw AnonymousClass001.A0P("Required value was null.");
                        }
                        button.setText(queryParameter4);
                        button.setTextColor(c41611rx.A03(lv3.mContext, EnumC41571rt.A1Y));
                        ViewOnClickListenerC48817NbU.A00(button, lA0c, fbUserSession, lv3, 6);
                    }
                    C48662NFe c48662NFe = (C48662NFe) C273418w.A0D(lv3.A05);
                    EnumC46657MKj enumC46657MKj = lv3.A02;
                    String strA0c2 = AnonymousClass001.A0c("seller_id", map);
                    Long lA0c2 = strA0c2 != null ? C18O.A0c(strA0c2) : null;
                    Long lA0g = AbstractC18180ln.A0g(((FbUserSessionImpl) fbUserSession).A02);
                    String strA01 = lv3.A08;
                    MKQ mkq = MKQ.IAB_APP_SWITCH_FOOTER;
                    MKV mkv = MKV.IAB;
                    EnumC56832SXu enumC56832SXu = lv3.A01;
                    String str = lv3.A06;
                    C24750yX.A0G(enumC46657MKj, 0);
                    C62112rg c62112rgA0A = C18O.A0A(C273418w.A03(c48662NFe.A00), C18M.A00(1114));
                    if (c62112rgA0A.isSampled()) {
                        C45091LOi c45091LOiA00 = C48662NFe.A00(enumC56832SXu, mkv, null, mkq, enumC46657MKj, lA0c2, lA0g, str);
                        if (strA01 == null) {
                            strA01 = AbstractC104534v3.A01();
                        }
                        AbstractC93734aB.A1L(c62112rgA0A, strA01);
                        AbstractC22363AkO.A15(EnumC56835SXy.A0L, c45091LOiA00, c62112rgA0A);
                        c62112rgA0A.Beo();
                    }
                } catch (Exception e) {
                    e = e;
                    C48662NFe c48662NFe2 = (C48662NFe) C273418w.A0D(lv3.A05);
                    EnumC46657MKj enumC46657MKj2 = lv3.A02;
                    String strA0c3 = AnonymousClass001.A0c("seller_id", lv3.A09);
                    Long lA0c3 = strA0c3 != null ? C18O.A0c(strA0c3) : null;
                    c48662NFe2.A02(lv3.A01, MKV.IAB, MKQ.IAB_APP_SWITCH_FOOTER, enumC46657MKj2, e, lA0c3, AbstractC18180ln.A0g(((FbUserSessionImpl) fbUserSession).A02), lv3.A08, lv3.A06);
                }
            }
        } catch (Exception e2) {
            e = e2;
        }
    }

    @Override // p000X.NH4, p000X.InterfaceC50583Oaz
    public void newWebViewCreated(LVK lvk) {
        C24750yX.A0G(lvk, 0);
        FbUserSession fbUserSession = C19p.A07;
        lvk.A0Q(new C48301Myt(C1BN.A06(this.A03), this), "Android");
    }

    @Override // p000X.NH4, p000X.InterfaceC50584Ob0
    public void onBrowserClose() {
        String str = this.A07;
        if (C24750yX.areEqual(str, "post_txn") || (C24750yX.areEqual(str, "post_txn_if_payment_detected") && this.A0B)) {
            NOT not = this.A04;
            NOT.A01(new LUK(not, this.A09), not);
        }
    }

    @Override // p000X.NH4, p000X.InterfaceC50581Oax
    public void onFilePickerClose(List list) {
        C24750yX.A0G(list, 0);
        if (list.isEmpty()) {
            return;
        }
        this.A0B = true;
    }

    @Override // p000X.NH4, p000X.InterfaceC50582Oay
    public void onPageFinished(LVK lvk, String str) throws JSONException {
        String queryParameter;
        C24750yX.A0G(lvk, 0);
        C24750yX.A0G(str, 1);
        FbUserSession fbUserSession = C19p.A07;
        FbUserSession fbUserSessionA06 = C1BN.A06(this.A03);
        try {
            LinkedHashMap linkedHashMapA04 = C05A.A04(this.A0A);
            String strA00 = AbstractC50862Ofx.A00(33);
            Uri uri = this.A00;
            linkedHashMapA04.put(strA00, C24750yX.A03(uri));
            this.A0A = linkedHashMapA04;
            LinkedHashMap linkedHashMap = new LinkedHashMap(linkedHashMapA04);
            linkedHashMap.put("url", str);
            this.A0A = linkedHashMap;
            String queryParameter2 = uri.getQueryParameter("extra_data");
            if (queryParameter2 != null) {
                JSONObject jSONObjectA18 = C18N.A18(queryParameter2);
                String string = jSONObjectA18.getString("payment_account_number");
                this.A06 = jSONObjectA18.getString("external_id");
                InterfaceC90164Io interfaceC90164IoA08 = C1CO.A08();
                Map map = this.A09;
                if (!str.equals(jSONObjectA18.getString("redirect_url")) && C18N.A1X(interfaceC90164IoA08, 2342156068649835053L)) {
                    LinkedHashMap linkedHashMapA042 = C05A.A04(this.A0A);
                    linkedHashMapA042.put("url_mismatch", AbstractC44810L6p.A0r("redirect_url", jSONObjectA18));
                    this.A0A = linkedHashMapA042;
                    JSONObject jSONObjectPut = jSONObjectA18.put("redirect_url", str);
                    Uri.Builder builderClearQuery = uri.buildUpon().clearQuery();
                    Iterator<String> it = uri.getQueryParameterNames().iterator();
                    while (it.hasNext()) {
                        String strA0h = AnonymousClass001.A0h(it);
                        if (!C24750yX.areEqual(strA0h, "extra_data")) {
                            Iterator<String> it2 = uri.getQueryParameters(strA0h).iterator();
                            while (it2.hasNext()) {
                                builderClearQuery.appendQueryParameter(strA0h, AnonymousClass001.A0h(it2));
                            }
                        }
                    }
                    builderClearQuery.appendQueryParameter("extra_data", jSONObjectPut.toString());
                    Uri uriBuild = builderClearQuery.build();
                    map.put("redirect_url", str);
                    AbstractC93734aB.A1S(uriBuild, "extra_p2m_deeplink", map);
                }
                if (string != null && string.length() != 0) {
                    A00(fbUserSessionA06, this);
                    return;
                }
                String queryParameter3 = uri.getQueryParameter("url_pattern");
                if (queryParameter3 == null || !AbstractC22352AkD.A0y(queryParameter3).A07(str) || (queryParameter = uri.getQueryParameter("param_ids")) == null || queryParameter.length() == 0) {
                    return;
                }
                lvk.A0D(AbstractC18280lx.A0m(AbstractC10760Rg.A0k("\n                (function() {\n                  const observer = new MutationObserver((mutations) => {\n                    const jsonData = ", C24750yX.A03(C18N.A18(queryParameter)), ";\n                    const bankAccountNo = document.getElementById(jsonData.account_id_identifier)?.getAttribute('data');\n                    const externalId = document.getElementById(jsonData.bsp_external_id_identifier)?.getAttribute('data');\n                    const paymentAmount = document.getElementById(jsonData.payment_amount_identifier)?.getAttribute('data');\n                    const bankCode = document.getElementById(jsonData.account_code_identifier)?.getAttribute('data');\n                    console.log(bankCode, bankAccountNo, paymentAmount, externalId);\n                    if (bankAccountNo && bankCode) { \n                      Android.onDomChange(bankCode, bankAccountNo, paymentAmount, externalId);\n                    }\n                  }); \n                  observer.observe(document.body, { childList: true, subtree: true, attributes: true });\n                })();\n                ")), null);
            }
        } catch (Exception e) {
            C48662NFe c48662NFe = (C48662NFe) C273418w.A0D(this.A05);
            EnumC46657MKj enumC46657MKj = this.A02;
            String strA0c = AnonymousClass001.A0c("seller_id", this.A09);
            Long lA0c = strA0c != null ? C18O.A0c(strA0c) : null;
            c48662NFe.A02(this.A01, MKV.IAB, MKQ.IAB_APP_SWITCH_FOOTER, enumC46657MKj, e, lA0c, AbstractC18180ln.A0g(((FbUserSessionImpl) fbUserSessionA06).A02), this.A08, this.A06);
        }
    }

    @Override // p000X.NH4, p000X.InterfaceC50582Oay
    public void onPageStart(String str) {
        C24750yX.A0G(str, 0);
        if (C24750yX.areEqual(this.A07, "pre_txn")) {
            InterfaceC50550OYb interfaceC50550OYb = this.mWebViewController;
            String strValueOf = String.valueOf(interfaceC50550OYb != null ? ((LLK) interfaceC50550OYb).A09 : null);
            InterfaceC50550OYb interfaceC50550OYb2 = this.mWebViewController;
            if (C24750yX.areEqual(strValueOf, interfaceC50550OYb2 != null ? ((LLK) interfaceC50550OYb2).A0l : null)) {
                Map map = this.A09;
                map.put("type", "pre_txn");
                NOT not = this.A04;
                NOT.A01(new LUK(not, map), not);
            }
        }
    }

    @Override // p000X.NH4
    public void setFragmentController(InterfaceC50561OYr interfaceC50561OYr) {
        C24750yX.A0G(interfaceC50561OYr, 0);
        this.mFragmentController = interfaceC50561OYr;
    }
}
