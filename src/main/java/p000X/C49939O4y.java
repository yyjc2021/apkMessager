package p000X;

import android.content.Context;
import android.os.Bundle;
import android.os.Parcelable;
import com.facebook.android.instantexperiences.autofill.model.AddressAutofillData;
import com.facebook.android.instantexperiences.autofill.model.BrowserExtensionsAutofillData;
import com.facebook.android.instantexperiences.autofill.model.EmailAutofillData;
import com.facebook.android.instantexperiences.autofill.model.NameAutofillData;
import com.facebook.android.instantexperiences.autofill.model.TelephoneAutofillData;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.browser.lite.ipc.BrowserLiteJSBridgeCall;
import com.facebook.businessextension.jscalls.SaveAutofillDataJSBridgeCall;
import com.facebook.messaging.model.messages.Message;
import com.facebook.messaging.send.trigger.NavigationTrigger;
import com.google.common.collect.ImmutableMap;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* renamed from: X.O4y */
/* loaded from: classes9.dex */
public final class C49939O4y implements C4LW {

    /* renamed from: $t */
    public final int f3006$t;
    public final Object A00;
    public final Object A01;
    public final Object A02;
    public final Object A03;
    public final Object A04;
    public final String A05;

    public C49939O4y(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, String str, int i) {
        this.f3006$t = i;
        this.A00 = obj3;
        this.A01 = obj4;
        this.A03 = obj2;
        this.A04 = obj5;
        this.A02 = obj;
        this.A05 = str;
    }

    @Override // p000X.C4LW
    public void onFailure(Throwable th) {
        if (this.f3006$t == 0) {
            C18N.A0I(((LVS) this.A00).A06).softReport("SaveAutofillDataJSBridgeCallHandler", th);
        } else {
            C24750yX.A0G(th, 0);
            C18960nH.A0H(AbstractC22351AkC.A00(323), AbstractC22351AkC.A00(403), th);
        }
    }

    @Override // p000X.C4LW
    public /* bridge */ /* synthetic */ void onSuccess(Object obj) {
        String strA03;
        BrowserExtensionsAutofillData browserExtensionsAutofillData;
        if (this.f3006$t != 0) {
            C64802wd c64802wd = (C64802wd) obj;
            if (c64802wd != null) {
                DWs.A02((FbUserSession) this.A00, (DWs) this.A04, c64802wd.A00, (InterfaceC164647mX) this.A02);
            }
            DWs.A01((FbUserSession) this.A00, (DWs) this.A04, (Message) this.A03, (NavigationTrigger) this.A01, (InterfaceC164647mX) this.A02, this.A05);
            return;
        }
        List list = (List) obj;
        if (list == null || list.isEmpty()) {
            new C50302OKx(EnumC46647MJd.A06, ((ImmutableMap) this.A04).keySet());
            return;
        }
        LVS lvs = (LVS) this.A00;
        BrowserLiteJSBridgeCall browserLiteJSBridgeCall = (BrowserLiteJSBridgeCall) this.A01;
        SaveAutofillDataJSBridgeCall saveAutofillDataJSBridgeCall = lvs.A03;
        if (saveAutofillDataJSBridgeCall == null || saveAutofillDataJSBridgeCall.AdQ() == null || browserLiteJSBridgeCall.AdQ() == null || !browserLiteJSBridgeCall.AdQ().equals(lvs.A03.AdQ())) {
            C18N.A0I(lvs.A06).DBI("SaveAutofillDataJSBridgeCallHandler", "Save autofill callback ID does not match");
            return;
        }
        new C50302OKx(EnumC46647MJd.A06, C48425N4n.A00(list));
        Context context = browserLiteJSBridgeCall.A00;
        ArrayList<? extends Parcelable> arrayListA0v = AnonymousClass001.A0v(list);
        boolean zA1X = C18N.A1X(C1CO.A08(), 36313871178342272L);
        Iterator it = list.iterator();
        while (true) {
            if (it.hasNext()) {
                browserExtensionsAutofillData = (BrowserExtensionsAutofillData) it.next();
                if (browserExtensionsAutofillData instanceof NameAutofillData) {
                    break;
                }
            } else {
                N3V n3v = lvs.A0B;
                if (n3v.A02().isEmpty()) {
                    strA03 = lvs.A0D.A0a.displayName;
                } else {
                    browserExtensionsAutofillData = (BrowserExtensionsAutofillData) n3v.A02().get(0);
                }
            }
        }
        if (!(browserExtensionsAutofillData instanceof TelephoneAutofillData)) {
            if (browserExtensionsAutofillData instanceof NameAutofillData) {
                CharSequence charSequence = (CharSequence) browserExtensionsAutofillData.A00.get("name");
                if (charSequence == null || charSequence.length() == 0) {
                    String strA0c = AnonymousClass001.A0c("given-name", browserExtensionsAutofillData.A00);
                    if (strA0c == null) {
                        strA0c = "";
                    }
                    String strA0c2 = AnonymousClass001.A0c("family-name", browserExtensionsAutofillData.A00);
                    if (strA0c2 == null) {
                        strA0c2 = "";
                    }
                    String strA0b = AbstractC10760Rg.A0b(strA0c, strA0c2, ' ');
                    int iA01 = ECH.A01(strA0b);
                    int i = 0;
                    boolean z = false;
                    while (i <= iA01) {
                        int i2 = iA01;
                        if (!z) {
                            i2 = i;
                        }
                        boolean zA1J = AbstractC93764aE.A1J(strA0b, i2);
                        if (z) {
                            if (!zA1J) {
                                break;
                            } else {
                                iA01--;
                            }
                        } else if (zA1J) {
                            i++;
                        } else {
                            z = true;
                        }
                    }
                    strA03 = AbstractC93754aD.A0o(iA01, i, strA0b);
                } else {
                    Object obj2 = browserExtensionsAutofillData.A00.get("name");
                    C24750yX.A0F(obj2);
                    strA03 = (String) obj2;
                }
            } else if (browserExtensionsAutofillData instanceof EmailAutofillData) {
                Map map = browserExtensionsAutofillData.A00;
                strA03 = AnonymousClass001.A0c(C18O.A0v(map).next(), map);
            } else {
                StringBuilder sbA0k = AnonymousClass001.A0k();
                if (!AddressAutofillData.A00(AnonymousClass001.A0c("street-address", browserExtensionsAutofillData.A00), sbA0k)) {
                    BrowserExtensionsAutofillData.A01("address-line1", sbA0k, browserExtensionsAutofillData.A00);
                    BrowserExtensionsAutofillData.A01("address-line2", sbA0k, browserExtensionsAutofillData.A00);
                    BrowserExtensionsAutofillData.A01("address-line3", sbA0k, browserExtensionsAutofillData.A00);
                }
                BrowserExtensionsAutofillData.A01("address-level4", sbA0k, browserExtensionsAutofillData.A00);
                BrowserExtensionsAutofillData.A01("address-level3", sbA0k, browserExtensionsAutofillData.A00);
                BrowserExtensionsAutofillData.A01("address-level2", sbA0k, browserExtensionsAutofillData.A00);
                BrowserExtensionsAutofillData.A01("address-level1", sbA0k, browserExtensionsAutofillData.A00);
                BrowserExtensionsAutofillData.A01("postal-code", sbA0k, browserExtensionsAutofillData.A00);
                if (!AddressAutofillData.A00(AnonymousClass001.A0c("country", browserExtensionsAutofillData.A00), sbA0k)) {
                    BrowserExtensionsAutofillData.A01("country-name", sbA0k, browserExtensionsAutofillData.A00);
                }
                strA03 = C24750yX.A03(sbA0k);
            }
            String str = this.A05;
            Bundle bundleA0G = C18N.A0G();
            bundleA0G.putParcelableArrayList("EXTRA_SAVE_AUTOFILL_DATA", arrayListA0v);
            bundleA0G.putString("EXTRA_SAVE_AUTOFILL_CALLBACK_ID", str);
            bundleA0G.putBoolean("EXTRA_SAVE_AUTOFILL_V2_ENABLED", zA1X);
            bundleA0G.putString("EXTRA_SAVE_AUTOFILL_DIALOG_TITLE_NAME", strA03);
            N4N.A00(context, bundleA0G, "ACTION_SHOW_SAVE_AUTOFILL_DIALOG", false);
        }
        strA03 = ((TelephoneAutofillData) browserExtensionsAutofillData).A00;
        if (strA03 == null) {
            strA03 = "";
        }
        String str2 = this.A05;
        Bundle bundleA0G2 = C18N.A0G();
        bundleA0G2.putParcelableArrayList("EXTRA_SAVE_AUTOFILL_DATA", arrayListA0v);
        bundleA0G2.putString("EXTRA_SAVE_AUTOFILL_CALLBACK_ID", str2);
        bundleA0G2.putBoolean("EXTRA_SAVE_AUTOFILL_V2_ENABLED", zA1X);
        bundleA0G2.putString("EXTRA_SAVE_AUTOFILL_DIALOG_TITLE_NAME", strA03);
        N4N.A00(context, bundleA0G2, "ACTION_SHOW_SAVE_AUTOFILL_DIALOG", false);
    }
}
