package p000X;

import android.os.Bundle;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.business.common.calltoaction.CallToActionContextParams;
import com.facebook.messaging.model.messages.Message;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.send.trigger.NavigationTrigger;
import com.facebook.xapp.messaging.browser.model.MessengerWebViewParams;
import com.google.common.collect.ImmutableMap;

/* loaded from: classes7.dex */
public final class GJL {
    public Bundle A00;
    public C0X0 A01;
    public FbUserSession A02;
    public EnumC32459FLb A03;
    public InterfaceC21947Ad6 A04;
    public Message A05;
    public ThreadKey A06;
    public ThreadSummary A07;
    public NavigationTrigger A08;
    public EnumC28021Bz A09;
    public MessengerWebViewParams A0A;
    public String A0B;
    public String A0C;
    public String A0D;
    public String A0E;
    public boolean A0F;
    public final ImmutableMap.Builder A0G;

    public GJL(CallToActionContextParams callToActionContextParams) {
        C24750yX.A0G(callToActionContextParams, 1);
        this.A03 = EnumC32459FLb.A0W;
        this.A01 = callToActionContextParams.A01;
        this.A06 = callToActionContextParams.A06;
        this.A07 = callToActionContextParams.A07;
        this.A05 = callToActionContextParams.A05;
        this.A00 = callToActionContextParams.A00;
        this.A08 = callToActionContextParams.A08;
        this.A0B = callToActionContextParams.A0C;
        this.A0D = callToActionContextParams.A0E;
        this.A0E = callToActionContextParams.A0F;
        this.A0C = callToActionContextParams.A0D;
        this.A03 = callToActionContextParams.A03;
        this.A09 = callToActionContextParams.A09;
        this.A0A = callToActionContextParams.A0A;
        ImmutableMap.Builder builderA15 = ECF.A15();
        this.A0G = builderA15;
        ImmutableMap immutableMap = callToActionContextParams.A0B;
        if (immutableMap != null) {
            builderA15.putAll(immutableMap);
        }
        this.A0F = callToActionContextParams.A0G;
        this.A02 = callToActionContextParams.A02;
    }

    public GJL() {
        this.A03 = EnumC32459FLb.A0W;
        this.A0G = ECF.A15();
    }
}
