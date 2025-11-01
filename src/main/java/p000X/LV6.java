package p000X;

import android.content.Context;
import android.os.RemoteException;
import com.facebook.browser.lite.bridge.BrowserLiteJSBridgeProxy;
import com.facebook.browser.lite.extensions.promoautofill.base.PromoAutofillJSBridgeProxy;
import com.facebook.browser.lite.extensions.promoautofill.facebook.PromoAutofillController$injectPromoJS$1;
import com.facebook.browser.lite.ipc.BrowserLiteCallback;
import java.util.HashMap;
import redex.C$StoreFenceHelper;

/* loaded from: classes9.dex */
public final class LV6 extends NH4 implements InterfaceC50584Ob0, InterfaceC50583Oaz, InterfaceC50582Oay, InterfaceC90424Jx {
    public LVK A00;
    public final C273418w A01;
    public final HashMap A02;

    public LV6(int i) {
        AbstractC104534v3.A01();
        this.A01 = AbstractC93734aB.A0b();
        this.A02 = AnonymousClass001.A0w();
        ((C476427v) ECI.A0u(67668)).A01(this);
    }

    @Override // p000X.InterfaceC90424Jx
    public void AVq(C476527w c476527w) {
        C24750yX.A0G(c476527w, 0);
        c476527w.A00(18);
    }

    @Override // p000X.InterfaceC90424Jx
    public void AVr(C4GI c4gi) {
        C24750yX.A0G(c4gi, 0);
        if (c4gi.AVp() == 18) {
            throw AnonymousClass001.A0R("getType");
        }
    }

    @Override // p000X.NH4, p000X.OW1
    public void destroy() {
        this.A02.clear();
        super.destroy();
    }

    @Override // p000X.NH4, p000X.InterfaceC50583Oaz
    public void newWebViewCreated(LVK lvk) {
        C24750yX.A0G(lvk, 0);
        this.A00 = lvk;
        PromoAutofillJSBridgeProxy promoAutofillJSBridgeProxy = new PromoAutofillJSBridgeProxy();
        ((BrowserLiteJSBridgeProxy) promoAutofillJSBridgeProxy).A03 = "_PromoExtensions";
        promoAutofillJSBridgeProxy.A01 = lvk;
        promoAutofillJSBridgeProxy.A00 = this;
        promoAutofillJSBridgeProxy.A02 = "";
        promoAutofillJSBridgeProxy.A03 = "";
        synchronized (promoAutofillJSBridgeProxy) {
            ((BrowserLiteJSBridgeProxy) promoAutofillJSBridgeProxy).A01 = lvk;
            ((BrowserLiteJSBridgeProxy) promoAutofillJSBridgeProxy).A02 = lvk.A0H();
        }
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        String str = ((BrowserLiteJSBridgeProxy) promoAutofillJSBridgeProxy).A03;
        if (str == null) {
            C24750yX.A0O("name");
            throw C0RU.createAndThrow();
        }
        lvk.A0Q(promoAutofillJSBridgeProxy, str);
        this.A02.put(lvk, promoAutofillJSBridgeProxy);
    }

    @Override // p000X.NH4, p000X.InterfaceC50583Oaz
    public void onLoadExternalUrl(LVK lvk, String str) {
        C24750yX.A0I(lvk, str);
        BrowserLiteJSBridgeProxy browserLiteJSBridgeProxy = (BrowserLiteJSBridgeProxy) this.A02.get(lvk);
        if (browserLiteJSBridgeProxy != null) {
            browserLiteJSBridgeProxy.A0G(str);
        }
    }

    @Override // p000X.NH4, p000X.InterfaceC50582Oay
    public void onPageFinished(LVK lvk, String str) {
        boolean zA0V = C24750yX.A0V(lvk, str);
        C0M4 c0m4 = this.A01.A00;
        if (C18N.A1X((InterfaceC90164Io) c0m4.get(), 36310576965550699L)) {
            if (C18N.A1X((InterfaceC90164Io) c0m4.get(), 2342153586177016406L)) {
                NOT notA00 = NOT.A00();
                PromoAutofillController$injectPromoJS$1 promoAutofillController$injectPromoJS$1 = new PromoAutofillController$injectPromoJS$1(lvk);
                BrowserLiteCallback browserLiteCallback = notA00.A04;
                if (browserLiteCallback != null) {
                    try {
                        browserLiteCallback.ATT(promoAutofillController$injectPromoJS$1);
                        return;
                    } catch (RemoteException e) {
                        C18960nH.A0J("BrowserLiteCallbacker", "Error in fetchAutofillScript", e);
                        return;
                    }
                }
                return;
            }
            boolean zA1X = C18N.A1X((InterfaceC90164Io) c0m4.get(), 36310576963125844L);
            Context contextA03 = lvk.A03();
            if (zA1X) {
                contextA03 = contextA03.getApplicationContext();
            }
            C24750yX.A0F(contextA03);
            C24750yX.A0G(contextA03, zA0V ? 1 : 0);
            C49068Nfy c49068Nfy = new C49068Nfy();
            c49068Nfy.A00 = contextA03;
            c49068Nfy.A01 = new NGe();
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            MYA myaA00 = AbstractC47015Mai.A00(contextA03);
            InterfaceC90164Io interfaceC90164Io = (InterfaceC90164Io) c0m4.get();
            C24750yX.A0G(interfaceC90164Io, 2);
            C49042NfY c49042NfY = new C49042NfY();
            c49042NfY.A00 = c49068Nfy;
            if (C18N.A1X(interfaceC90164Io, 36310576963191381L)) {
                c49042NfY.A02 = AbstractC93734aB.A1C(lvk);
            } else {
                c49042NfY.A01 = lvk;
            }
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            myaA00.A00(c49042NfY, "promo_v2");
        }
    }

    @Override // p000X.NH4, p000X.InterfaceC50582Oay
    public void shouldOverrideUrlLoading(LVK lvk, String str, Boolean bool, Boolean bool2) {
        C24750yX.A0I(lvk, str);
        BrowserLiteJSBridgeProxy browserLiteJSBridgeProxy = (BrowserLiteJSBridgeProxy) this.A02.get(lvk);
        if (browserLiteJSBridgeProxy != null) {
            browserLiteJSBridgeProxy.A0G(str);
        }
    }

    @Override // p000X.NH4, p000X.InterfaceC50583Oaz
    public void webViewPopped(LVK lvk) {
        C24750yX.A0G(lvk, 0);
        this.A02.remove(lvk);
    }

    public LV6() {
        this(0);
    }
}
