package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.rtc.interfaces.RtcCallStartParams;
import com.facebook.user.model.UserKey;
import com.google.common.collect.ImmutableMap;
import com.google.common.util.concurrent.ListenableFuture;
import com.google.common.util.concurrent.SettableFuture;
import kotlin.jvm.functions.Function0;

/* renamed from: X.93e, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C1920193e extends C0RQ implements Function0 {
    public final /* synthetic */ C191148zD $builder;
    public final /* synthetic */ AbstractC91244Nt $callStartParams;
    public final /* synthetic */ Context $context;
    public final /* synthetic */ FbUserSession $fbUserSession;
    public final /* synthetic */ C80113nm $store;
    public final /* synthetic */ AnonymousClass463 this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1920193e(Context context, FbUserSession fbUserSession, C80113nm c80113nm, AnonymousClass463 anonymousClass463, C191148zD c191148zD, AbstractC91244Nt abstractC91244Nt) {
        super(0);
        this.$callStartParams = abstractC91244Nt;
        this.$builder = c191148zD;
        this.this$0 = anonymousClass463;
        this.$context = context;
        this.$fbUserSession = fbUserSession;
        this.$store = c80113nm;
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x00e9  */
    @Override // kotlin.jvm.functions.Function0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ Object invoke() {
        ListenableFuture listenableFutureA0E;
        AbstractC91244Nt abstractC91244Nt = this.$callStartParams;
        if (abstractC91244Nt instanceof C9UY) {
            C191148zD c191148zD = this.$builder;
            C9UY c9uy = (C9UY) abstractC91244Nt;
            c191148zD.A00 = c9uy.A00;
            c191148zD.A02 = c9uy.A01;
            c191148zD.A0J = c9uy.A02;
            c191148zD.A0Q = c9uy.A03;
            RtcCallStartParams rtcCallStartParams = new RtcCallStartParams(c191148zD);
            AnonymousClass463 anonymousClass463 = this.this$0;
            Context context = this.$context;
            FbUserSession fbUserSession = this.$fbUserSession;
            C24750yX.A0H(context, 0, fbUserSession);
            C273418w.A0G(anonymousClass463.A0C);
            InterfaceC22224Ai1 interfaceC22224Ai1A00 = C8oM.A00(anonymousClass463.A0F);
            C24750yX.A0G(interfaceC22224Ai1A00, 0);
            InterfaceC22336Ajx interfaceC22336AjxDCY = interfaceC22224Ai1A00.DCY(true, AbstractC93744aC.A1X(rtcCallStartParams.A00(), C0RG.A00), rtcCallStartParams.A0M);
            C191148zD c191148zD2 = new C191148zD(rtcCallStartParams);
            c191148zD2.A09 = Long.valueOf(interfaceC22336AjxDCY.BKY());
            RtcCallStartParams rtcCallStartParams2 = new RtcCallStartParams(c191148zD2);
            interfaceC22336AjxDCY.Bin("RtcLauncher_startDirectCall", null);
            String strValueOf = String.valueOf(rtcCallStartParams2.A00);
            EnumC27841Bf enumC27841Bf = EnumC27841Bf.FACEBOOK;
            UserKey userKey = new UserKey(enumC27841Bf, strValueOf);
            InterfaceC22288Aj8 interfaceC22288Aj8 = (InterfaceC22288Aj8) C1C7.A02(null, fbUserSession, 65971);
            String str = rtcCallStartParams2.A0H;
            C24750yX.A0C(str);
            Integer numA00 = rtcCallStartParams2.A00();
            C24750yX.A0C(numA00);
            boolean z = rtcCallStartParams2.A0M;
            C0M4 c0m4 = anonymousClass463.A0A.A00;
            boolean zBcN = ((C46M) c0m4.get()).BcN(userKey);
            C0M4 c0m42 = anonymousClass463.A0J.A00;
            boolean zA05 = ((C125295v3) c0m42.get()).A05(userKey.f3830id);
            C191188zH c191188zH = (C191188zH) interfaceC22288Aj8;
            ImmutableMap immutableMapA00 = C191188zH.A00(numA00, str, zBcN, zA05);
            C191188zH.A01(c191188zH);
            C191188zH.A03(c191188zH, "ENGINE", "START_OUTGOING_CALL", immutableMapA00);
            AnonymousClass463.A08(fbUserSession, anonymousClass463, rtcCallStartParams2);
            C186958qt c186958qt = (C186958qt) C1C7.A02(null, fbUserSession, 66841);
            ThreadKey threadKey = rtcCallStartParams2.A01;
            c186958qt.A0B(threadKey, z);
            boolean zA1P = C18P.A1P(66156);
            C191148zD c191148zD3 = new C191148zD(rtcCallStartParams2);
            if (z) {
                boolean z2 = zA1P;
                c191148zD3.A0M = z2;
                RtcCallStartParams rtcCallStartParams3 = new RtcCallStartParams(c191148zD3);
                UserKey userKey2 = new UserKey(enumC27841Bf, strValueOf);
                String str2 = rtcCallStartParams3.A0E;
                C24750yX.A0C(str2);
                boolean zBcN2 = ((C46M) c0m4.get()).BcN(userKey2);
                boolean zA052 = ((C125295v3) c0m42.get()).A05(userKey2.f3830id);
                AnonymousClass463.A01(anonymousClass463).A06(str2, 14, zBcN2);
                AnonymousClass463.A01(anonymousClass463).A06(str2, 13, zA052);
                SettableFuture settableFutureA0f = C18N.A0f();
                C0M4 c0m43 = anonymousClass463.A0D.A00;
                C8BT c8bt = (C8BT) c0m43.get();
                FbUserSession fbUserSession2 = c8bt.A00;
                ThreadKey threadKeyA0N = threadKey;
                if (threadKey == null) {
                    threadKeyA0N = ThreadKey.A0N(Long.parseLong(strValueOf), AbstractC93734aB.A09(C1CL.A02(fbUserSession2).mUserId));
                }
                if (C8BT.A01(fbUserSession2, threadKeyA0N, c8bt, strValueOf) || C8BT.A00(c8bt, strValueOf).size() <= 4) {
                    settableFutureA0f.setFuture(AnonymousClass463.A04(context, fbUserSession, anonymousClass463, rtcCallStartParams3));
                } else {
                    C78343kV.A03.A05("RtcLauncherImpl", "startDirectCall -> shouldShowCallerWarningDialog", new Object[0]);
                    boolean zA0Y = ThreadKey.A0Y(threadKey);
                    C209479xd c209479xd = new C209479xd(context, fbUserSession, interfaceC22288Aj8, c186958qt, anonymousClass463, rtcCallStartParams3, interfaceC22336AjxDCY, settableFutureA0f, strValueOf, zA0Y);
                    C8p4.A00(c191188zH.A01, null, AbstractC165637oT.A0n(), zA0Y ? "soft_caller_friction_did_show_e2ee" : "soft_caller_friction_did_show", null, false);
                    C8BT c8bt2 = (C8BT) c0m43.get();
                    C24750yX.A0C(rtcCallStartParams3.A0H);
                    ((C30299EHe) C273418w.A0D(c8bt2.A07)).A03(new C21181ABl(context, c209479xd, c8bt2, zA0Y), new UserKey(enumC27841Bf, strValueOf));
                }
                C273418w.A0J(anonymousClass463.A06, new C191138zB(interfaceC22336AjxDCY, 12), settableFutureA0f);
                listenableFutureA0E = settableFutureA0f;
            }
        } else {
            if (!(abstractC91244Nt instanceof C1920293f)) {
                throw C18N.A16();
            }
            C191148zD c191148zD4 = this.$builder;
            C1920293f c1920293f = (C1920293f) abstractC91244Nt;
            c191148zD4.A0D = c1920293f.A03;
            c191148zD4.A00(c1920293f.A01);
            c191148zD4.A0P = c1920293f.A05;
            c191148zD4.A01(C0RG.A01);
            RtcCallStartParams rtcCallStartParams4 = new RtcCallStartParams(c191148zD4);
            if (((C1920293f) this.$callStartParams).A01.size() < 2) {
                AbstractC78323kT.A01("group_call_too_few_participants", ((C1920293f) this.$callStartParams).A04, null, C24750yX.A07("error"), AbstractC165637oT.A0z("trigger", ((C1920293f) this.$callStartParams).A02, C18N.A17(AbstractC76793hO.A00(94), ((C1920293f) this.$callStartParams).A00.A06.toString()), C18N.A17("peer_count", String.valueOf(AnonymousClass463.A00(this.$fbUserSession, rtcCallStartParams4)))), true);
            }
            listenableFutureA0E = this.this$0.A0E(this.$context, this.$fbUserSession, rtcCallStartParams4);
        }
        if (C18P.A1Z(this.this$0.A0O)) {
            C273418w.A0J(this.this$0.A0K, new C191138zB(this.$store, 11), listenableFutureA0E);
        }
        return listenableFutureA0E;
    }
}
