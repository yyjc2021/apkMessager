package p000X;

import android.os.Bundle;
import com.facebook.browser.lite.ipc.BrowserLiteJSBridgeCall;
import com.google.common.base.Platform;
import com.mapbox.mapboxsdk.style.layers.Property;

/* renamed from: X.Nha */
/* loaded from: classes9.dex */
public final class C49150Nha implements OTL, InterfaceC50585Ob1 {
    public String A00;
    public final C0M4 A03 = AbstractC44811L6q.A0E();
    public final C0M4 A01 = AbstractC93744aC.A0G();
    public final C47082Mc0 A02 = (C47082Mc0) C272118f.A01(131536);

    public static AbstractC62122ri A00(Bundle bundle, C49150Nha c49150Nha, String str) {
        C35291fi c35291fiA09 = AbstractC44810L6p.A09(c49150Nha.A03);
        if (LNH.A00 == null) {
            synchronized (LNH.class) {
                if (LNH.A00 == null) {
                    LNH.A00 = new LNH(c35291fiA09);
                }
            }
        }
        AbstractC62122ri abstractC62122riA0G = ECF.A0G(LNH.A00, str);
        if (!abstractC62122riA0G.A0C()) {
            return null;
        }
        abstractC62122riA0G.A09("pigeon_reserved_keyword_module", AbstractC22351AkC.A00(455));
        if (bundle == null) {
            return abstractC62122riA0G;
        }
        abstractC62122riA0G.A09("page_id", bundle.getString("JS_BRIDGE_PAGE_ID"));
        abstractC62122riA0G.A09(Property.SYMBOL_Z_ORDER_SOURCE, bundle.getString("JS_BRIDGE_LOG_SOURCE"));
        abstractC62122riA0G.A09("click_source", bundle.getString("JS_BRIDGE_CLICK_SOURCE"));
        abstractC62122riA0G.A09(ECE.A00(566), bundle.getString("JS_BRIDGE_LOGGING_TOKEN"));
        abstractC62122riA0G.A09("extension_type", bundle.getString("JS_BRIDGE_EXTENSION_TYPE"));
        return abstractC62122riA0G;
    }

    public void A01(BrowserLiteJSBridgeCall browserLiteJSBridgeCall, String str, boolean z) {
        AbstractC62122ri abstractC62122riA00 = A00(browserLiteJSBridgeCall.A01, this, "browser_extensions_permission_dialog_action");
        if (abstractC62122riA00 != null) {
            abstractC62122riA00.A09("api_endpoint", browserLiteJSBridgeCall.A05);
            abstractC62122riA00.A09("permission_requested", str);
            abstractC62122riA00.A0A("permission_accepted", z);
            abstractC62122riA00.A03();
        }
    }

    @Override // p000X.OTL
    public boolean BRt(Bundle bundle) {
        Integer numA00 = bundle == null ? C0RG.A0Y : AbstractC47083Mc1.A00(bundle);
        return numA00 == C0RG.A0N || numA00 == C0RG.A0C;
    }

    @Override // p000X.InterfaceC50585Ob1
    public void C3w(Bundle bundle) {
        AbstractC62122ri abstractC62122riA00 = A00(bundle, this, "browser_extensions_browser_closed");
        if (abstractC62122riA00 != null) {
            abstractC62122riA00.A03();
        }
    }

    @Override // p000X.InterfaceC50585Ob1
    public void CQd(Bundle bundle) {
        String str;
        AbstractC62122ri abstractC62122riA00;
        String string = bundle.getString("BrowserLiteIntent.SESSION_ID");
        if (!Platform.stringIsNullOrEmpty(string) && (((str = this.A00) == null || !string.equals(str)) && (abstractC62122riA00 = A00(bundle, this, "browser_extensions_browser_open")) != null)) {
            abstractC62122riA00.A03();
        }
        this.A00 = string;
    }
}
