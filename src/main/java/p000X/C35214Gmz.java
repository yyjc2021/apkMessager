package p000X;

import android.os.Parcelable;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.fbtrace.FbTraceNode;
import com.facebook.messaging.groups.create.logging.CreateGroupAggregatedLatencyLogger;
import com.facebook.messaging.groups.create.model.CreateCustomizableGroupParams;
import com.facebook.messaging.mqtt.request.MqttRetriableRequestHandler;
import com.facebook.messaging.service.model.FetchThreadResult;
import com.google.common.collect.ImmutableList;
import redex.C$StoreFenceHelper;

/* renamed from: X.Gmz */
/* loaded from: classes7.dex */
public final class C35214Gmz implements HRC {
    public C34370GKg A00;
    public HTL A01;
    public C0M4 A02;
    public C0M4 A03;
    public C0M4 A04;
    public C0M4 A05;
    public InterfaceC76673fl A06;
    public C35212Gmx A07;
    public EZL A08;
    public C81233pu A09;

    @Override // p000X.HRC
    public FAq ALd(C0NH c0nh, HPF hpf, MqttRetriableRequestHandler.Deserializer deserializer, C81243pv c81243pv, Object obj) {
        FbUserSession fbUserSessionA06 = C1BN.A06(C18Q.A09());
        return this.A09.A01(c0nh, new Gz5(fbUserSessionA06, (CreateCustomizableGroupParams) obj, deserializer, this), c81243pv, hpf.BAp());
    }

    @Override // p000X.HRC
    public FbTraceNode Ao3(Object obj) {
        FbTraceNode fbTraceNode = ((CreateCustomizableGroupParams) obj).A06;
        if (fbTraceNode != null) {
            return C34370GKg.A00(fbTraceNode);
        }
        return null;
    }

    @Override // p000X.HRC
    public HPG BD9() {
        return this.A07;
    }

    @Override // p000X.HRC
    public HPF BJO() {
        return EnumC32526FOc.A02;
    }

    @Override // p000X.HRC
    public void Boj(Object obj, long j) {
        FbUserSession fbUserSessionA06 = C1BN.A06(C18Q.A09());
        CreateGroupAggregatedLatencyLogger createGroupAggregatedLatencyLogger = (CreateGroupAggregatedLatencyLogger) this.A03.get();
        CreateCustomizableGroupParams createCustomizableGroupParams = (CreateCustomizableGroupParams) obj;
        long j2 = createCustomizableGroupParams.A00;
        C24750yX.A0G(fbUserSessionA06, 0);
        AbstractC34250GEt.A01(createGroupAggregatedLatencyLogger.A03, FL8.A06, j2);
        C3LX c3lx = (C3LX) this.A05.get();
        c3lx.A00.A08(C18M.A00(84), "pub_ack", C82863sq.A00("offline_threading_id", String.valueOf(createCustomizableGroupParams.A00), "send_time_delta", String.valueOf(C18P.A0E(this.A04) - j), C18M.A00(173), C3LX.A00(c3lx), "network_channel", C3DY.A00(C0RG.A00)));
    }

    @Override // p000X.HRC
    public void Bra(FbTraceNode fbTraceNode, int i) {
        if (fbTraceNode != null) {
            InterfaceC36433HSo interfaceC36433HSoA00 = FhW.A00(fbTraceNode);
            interfaceC36433HSoA00.put("op", "mqtt_group_create_attempt");
            C18N.A1N(AnonymousClass000.A00(42), interfaceC36433HSoA00, i);
            Parcelable.Creator creator = FbTraceNode.CREATOR;
        }
    }

    @Override // p000X.HRC
    public C35211Gmw C8d(Exception exc) {
        return AbstractC34252GEv.A01(exc, EnumC32527FOd.A0E.errorCode);
    }

    @Override // p000X.HRC
    public void C94(FbTraceNode fbTraceNode) {
        if (fbTraceNode != null) {
            Parcelable.Creator creator = FbTraceNode.CREATOR;
        }
    }

    @Override // p000X.HRC
    public HNA CIm(Exception exc) {
        return AbstractC34252GEv.A01(exc, EnumC32527FOd.A0D.errorCode);
    }

    @Override // p000X.HRC
    public HNA CNH() {
        EnumC32527FOd enumC32527FOd = EnumC32527FOd.A05;
        return AbstractC34252GEv.A00(enumC32527FOd, null, enumC32527FOd.errorCode);
    }

    @Override // p000X.HRC
    public void CNL(Object obj, long j) {
        FbUserSession fbUserSessionA0F = ECI.A0F(this.A06);
        CreateGroupAggregatedLatencyLogger createGroupAggregatedLatencyLogger = (CreateGroupAggregatedLatencyLogger) this.A03.get();
        long j2 = ((CreateCustomizableGroupParams) obj).A00;
        C24750yX.A0G(fbUserSessionA0F, 0);
        GRV grv = createGroupAggregatedLatencyLogger.A03;
        FL8 fl8 = FL8.A05;
        String strValueOf = String.valueOf(j2);
        FX5 fx5 = new FX5();
        fx5.A01 = strValueOf;
        fx5.A02 = true;
        fx5.A00 = j;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        grv.A03(fl8, fx5);
    }

    @Override // p000X.HRC
    public C35211Gmw CYQ(FZC fzc, Object obj) {
        ((CreateGroupAggregatedLatencyLogger) this.A03.get()).A02(C1BN.A06(C18Q.A09()), ((CreateCustomizableGroupParams) obj).A00);
        FetchThreadResult fetchThreadResult = ((F0d) fzc).A00;
        C24750yX.A0G(fetchThreadResult, 0);
        return new C35211Gmw(EnumC32527FOd.A0G, null, fetchThreadResult, null, C0RG.A0C, null, 0);
    }

    @Override // p000X.HRC
    public C35211Gmw Cc8(FZC fzc) {
        EnumC32527FOd enumC32527FOd;
        F0d f0d = (F0d) fzc;
        int i = ((FZC) f0d).A00;
        String str = ((FZC) f0d).A01;
        ImmutableList immutableList = f0d.A01;
        C35150GlP c35150GlP = new C35150GlP();
        c35150GlP.A01 = immutableList;
        c35150GlP.A03 = c35150GlP.A02 && ((enumC32527FOd = c35150GlP.A00) == EnumC32527FOd.A04 || enumC32527FOd == EnumC32527FOd.A02);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return new C35211Gmw(EnumC32527FOd.A04, c35150GlP, null, null, C0RG.A01, str, i);
    }
}
