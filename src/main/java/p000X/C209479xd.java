package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.rtc.interfaces.RtcCallStartParams;
import com.facebook.rtc.launch.CallStartOutcome;
import com.google.common.util.concurrent.SettableFuture;

/* renamed from: X.9xd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C209479xd {
    public final /* synthetic */ Context A00;
    public final /* synthetic */ FbUserSession A01;
    public final /* synthetic */ InterfaceC22288Aj8 A02;
    public final /* synthetic */ C186958qt A03;
    public final /* synthetic */ AnonymousClass463 A04;
    public final /* synthetic */ RtcCallStartParams A05;
    public final /* synthetic */ InterfaceC22336Ajx A06;
    public final /* synthetic */ SettableFuture A07;
    public final /* synthetic */ String A08;
    public final /* synthetic */ boolean A09;

    public C209479xd(Context context, FbUserSession fbUserSession, InterfaceC22288Aj8 interfaceC22288Aj8, C186958qt c186958qt, AnonymousClass463 anonymousClass463, RtcCallStartParams rtcCallStartParams, InterfaceC22336Ajx interfaceC22336Ajx, SettableFuture settableFuture, String str, boolean z) {
        this.A02 = interfaceC22288Aj8;
        this.A09 = z;
        this.A07 = settableFuture;
        this.A04 = anonymousClass463;
        this.A05 = rtcCallStartParams;
        this.A00 = context;
        this.A01 = fbUserSession;
        this.A08 = str;
        this.A03 = c186958qt;
        this.A06 = interfaceC22336Ajx;
    }

    public void A00() {
        InterfaceC22288Aj8 interfaceC22288Aj8 = this.A02;
        boolean z = this.A09;
        C8p4.A00(((C191188zH) interfaceC22288Aj8).A01, null, AbstractC165637oT.A0n(), z ? "soft_caller_friction_ignored_e2ee" : "soft_caller_friction_ignored", null, false);
        C209379xT c209379xT = (C209379xT) C273418w.A0D(this.A04.A0B);
        FbUserSession fbUserSession = this.A01;
        RtcCallStartParams rtcCallStartParams = this.A05;
        String str = rtcCallStartParams.A0E;
        String str2 = this.A08;
        String str3 = rtcCallStartParams.A0H;
        C24750yX.A0C(str3);
        c209379xT.A00(fbUserSession, str, str2, "P2P", str3, "UserAborted", rtcCallStartParams.A0M);
        C186958qt.A05(this.A03, 16252929, (short) 4);
        this.A06.ATA("UserAborted");
        this.A07.setFuture(new C1FJ(new CallStartOutcome(C8BI.A02, "UserAborted")));
    }

    public void A01() {
        InterfaceC22288Aj8 interfaceC22288Aj8 = this.A02;
        boolean z = this.A09;
        C8p4.A00(((C191188zH) interfaceC22288Aj8).A01, null, AbstractC165637oT.A0n(), z ? "soft_caller_friction_accepted_e2ee" : "soft_caller_friction_accepted", null, false);
        this.A07.setFuture(AnonymousClass463.A04(this.A00, this.A01, this.A04, this.A05));
    }
}
