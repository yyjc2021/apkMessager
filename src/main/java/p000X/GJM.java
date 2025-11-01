package p000X;

import android.os.Bundle;
import com.facebook.browser.iabcontext.IabCommonTrait;
import com.facebook.privacy.zone.policy.ZonePolicy;
import com.facebook.xapp.messaging.browser.model.MessengerInAppBrowserLaunchParam;
import com.facebook.xapp.messaging.browser.model.MessengerWebViewParams;

/* loaded from: classes7.dex */
public final class GJM {
    public Bundle A00;
    public IabCommonTrait A01;
    public ZonePolicy A02;
    public EnumC93794aH A03;
    public MessengerWebViewParams A04;
    public String A05;
    public String A06;
    public String A07;
    public String A08;
    public String A09;
    public String A0A;
    public String A0B;
    public String A0C;
    public String A0D;
    public boolean A0E;
    public boolean A0F;
    public boolean A0G;

    public GJM(MessengerInAppBrowserLaunchParam messengerInAppBrowserLaunchParam) {
        this.A0G = false;
        this.A04 = messengerInAppBrowserLaunchParam.A04;
        this.A0E = messengerInAppBrowserLaunchParam.A0E;
        this.A03 = messengerInAppBrowserLaunchParam.A03;
        this.A0B = messengerInAppBrowserLaunchParam.A0B;
        this.A0D = messengerInAppBrowserLaunchParam.A0D;
        this.A0C = messengerInAppBrowserLaunchParam.A0C;
        this.A06 = messengerInAppBrowserLaunchParam.A06;
        this.A05 = messengerInAppBrowserLaunchParam.A05;
        this.A00 = messengerInAppBrowserLaunchParam.A00;
        this.A07 = messengerInAppBrowserLaunchParam.A07;
        this.A0A = messengerInAppBrowserLaunchParam.A0A;
        this.A08 = messengerInAppBrowserLaunchParam.A08;
        this.A09 = messengerInAppBrowserLaunchParam.A09;
        this.A0F = messengerInAppBrowserLaunchParam.A0F;
        this.A0G = messengerInAppBrowserLaunchParam.A0G;
        this.A02 = messengerInAppBrowserLaunchParam.A02;
        this.A01 = messengerInAppBrowserLaunchParam.A01;
    }

    public GJM() {
        this.A0G = false;
    }
}
