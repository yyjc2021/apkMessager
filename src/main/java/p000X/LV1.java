package p000X;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;

/* loaded from: classes9.dex */
public final class LV1 extends NH4 implements InterfaceC50584Ob0, InterfaceC50583Oaz, InterfaceC50582Oay {
    private final void A00(EnumC46579MGi enumC46579MGi, String str) {
        Integer num;
        String str2;
        String stringExtra;
        String stringExtra2;
        Intent intent = this.mIntent;
        if (intent == null || (stringExtra2 = intent.getStringExtra("BrowserLiteIntent.EXTRA_TAB_ID")) == null || stringExtra2.length() == 0) {
            Intent intent2 = this.mIntent;
            String stringExtra3 = intent2 != null ? intent2.getStringExtra("BrowserLiteIntent.SESSION_AD_TYPE") : null;
            Boolean boolValueOf = null;
            if (stringExtra3 == null) {
                num = null;
            } else if (stringExtra3.equals("DEFAULT")) {
                num = C0RG.A00;
            } else if (stringExtra3.equals("OC_OE")) {
                num = C0RG.A01;
            } else if (stringExtra3.equals("LPV")) {
                num = C0RG.A0C;
            } else {
                if (!stringExtra3.equals("LINK_CLICK")) {
                    throw AnonymousClass001.A0L(stringExtra3);
                }
                num = C0RG.A0N;
            }
            if (this.mFragmentController != null) {
                InterfaceC50550OYb interfaceC50550OYb = this.mWebViewController;
                if (interfaceC50550OYb == null || (str2 = ((LLK) interfaceC50550OYb).A0k) == null) {
                    str2 = "";
                }
                Intent intent3 = this.mIntent;
                if (intent3 == null || (stringExtra = intent3.getStringExtra("BrowserLiteIntent.EXTRA_TRACKING_CODES")) == null) {
                    stringExtra = "";
                }
                boolValueOf = Boolean.valueOf(AbstractC47072Mbq.A00().A6o(enumC46579MGi, num, str, str2, stringExtra));
            }
            if (!AbstractC22359AkK.A1Y(boolValueOf) || this.mFragmentController == null) {
                return;
            }
            AbstractC47072Mbq.A00().BHb();
        }
    }

    private final void A01(EnumC46573MGa enumC46573MGa, LVK lvk) {
        String stringExtra;
        Intent intent;
        InterfaceC50561OYr interfaceC50561OYr = this.mFragmentController;
        if (interfaceC50561OYr == null || (intent = interfaceC50561OYr.getIntent()) == null || (stringExtra = intent.getStringExtra("BrowserLiteIntent.IABLoggingExtras.IAB_SESSION_ID")) == null) {
            stringExtra = "";
        }
        Object obj = this.mFragmentController;
        if (obj != null) {
            FragmentActivity activity = ((Fragment) obj).getActivity();
            AbstractC47072Mbq.A00().Ctc(activity != null ? activity.getWindow() : null, enumC46573MGa, lvk, stringExtra);
        }
    }

    private final void A02(EnumC46574MGb enumC46574MGb, LVK lvk) {
        String stringExtra;
        Intent intent;
        InterfaceC50561OYr interfaceC50561OYr = this.mFragmentController;
        if (interfaceC50561OYr == null || (intent = interfaceC50561OYr.getIntent()) == null || (stringExtra = intent.getStringExtra("BrowserLiteIntent.IABLoggingExtras.IAB_SESSION_ID")) == null) {
            stringExtra = "";
        }
        Object obj = this.mFragmentController;
        if (obj != null) {
            FragmentActivity activity = ((Fragment) obj).getActivity();
            AbstractC47072Mbq.A00().DHW(activity != null ? activity.getWindow() : null, enumC46574MGb, lvk, stringExtra);
        }
    }

    @Override // p000X.NH4, p000X.InterfaceC50584Ob0
    public void onActivityCreated(Bundle bundle) {
        Uri data;
        Intent intent = this.mIntent;
        if (intent == null || (data = intent.getData()) == null) {
            return;
        }
        A00(EnumC46579MGi.A02, C24750yX.A03(data));
    }

    @Override // p000X.NH4, p000X.InterfaceC50584Ob0
    public void onBrowserClose() {
        LVK lvkBKL;
        String strA0H;
        if (this.mFragmentController != null && AbstractC47559MkP.A00.A01()) {
            AbstractC47072Mbq.A00().D4W();
        }
        InterfaceC50550OYb interfaceC50550OYb = this.mWebViewController;
        if (interfaceC50550OYb != null && (lvkBKL = interfaceC50550OYb.BKL()) != null && (strA0H = lvkBKL.A0H()) != null) {
            A00(EnumC46579MGi.A03, strA0H);
        }
        InterfaceC50550OYb interfaceC50550OYb2 = this.mWebViewController;
        A02(EnumC46574MGb.A02, interfaceC50550OYb2 != null ? interfaceC50550OYb2.BKL() : null);
        InterfaceC50550OYb interfaceC50550OYb3 = this.mWebViewController;
        A01(EnumC46573MGa.A02, interfaceC50550OYb3 != null ? interfaceC50550OYb3.BKL() : null);
    }

    @Override // p000X.NH4, p000X.InterfaceC50583Oaz
    public void onDomLoaded(LVK lvk) {
        C24750yX.A0G(lvk, 0);
        String strA0H = lvk.A0H();
        if (strA0H != null) {
            A00(EnumC46579MGi.A04, strA0H);
        }
        A02(EnumC46574MGb.A03, lvk);
        A01(EnumC46573MGa.A03, lvk);
    }

    @Override // p000X.NH4, p000X.InterfaceC50583Oaz
    public void onFirstContentfulPaint(LVK lvk, long j) {
        C24750yX.A0G(lvk, 0);
        String strA0H = lvk.A0H();
        if (strA0H != null) {
            A00(EnumC46579MGi.A05, strA0H);
        }
        A02(EnumC46574MGb.A04, lvk);
        A01(EnumC46573MGa.A04, lvk);
    }

    @Override // p000X.NH4, p000X.InterfaceC50583Oaz
    public void onLargestContentfulPaint(LVK lvk, long j) {
        C24750yX.A0G(lvk, 0);
        String strA0H = lvk.A0H();
        if (strA0H != null) {
            A00(EnumC46579MGi.A06, strA0H);
        }
        A02(EnumC46574MGb.A05, lvk);
        A01(EnumC46573MGa.A05, lvk);
    }

    @Override // p000X.NH4, p000X.InterfaceC50583Oaz
    public void onLoadExternalUrl(LVK lvk, String str) {
        C24750yX.A0G(str, 1);
        A00(EnumC46579MGi.A07, str);
    }

    @Override // p000X.NH4, p000X.InterfaceC50582Oay
    public void onPageFinished(LVK lvk, String str) {
        C24750yX.A0I(lvk, str);
        A00(EnumC46579MGi.A08, str);
        A02(EnumC46574MGb.A06, lvk);
        A01(EnumC46573MGa.A06, lvk);
    }

    @Override // p000X.NH4, p000X.InterfaceC50583Oaz
    public void onPageInteractive(LVK lvk, long j) {
        C24750yX.A0G(lvk, 0);
        String strA0H = lvk.A0H();
        if (strA0H != null) {
            A00(EnumC46579MGi.A09, strA0H);
        }
        A02(EnumC46574MGb.A07, lvk);
        A01(EnumC46573MGa.A07, lvk);
    }

    @Override // p000X.NH4, p000X.InterfaceC50584Ob0
    public void onPause(boolean z) {
        LVK lvkBKL;
        String strA0H;
        InterfaceC50550OYb interfaceC50550OYb = this.mWebViewController;
        if (interfaceC50550OYb != null && (lvkBKL = interfaceC50550OYb.BKL()) != null && (strA0H = lvkBKL.A0H()) != null) {
            A00(EnumC46579MGi.A0A, strA0H);
        }
        InterfaceC50550OYb interfaceC50550OYb2 = this.mWebViewController;
        A02(EnumC46574MGb.A08, interfaceC50550OYb2 != null ? interfaceC50550OYb2.BKL() : null);
        InterfaceC50550OYb interfaceC50550OYb3 = this.mWebViewController;
        A01(EnumC46573MGa.A08, interfaceC50550OYb3 != null ? interfaceC50550OYb3.BKL() : null);
    }
}
