package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.groups.create.logging.CreateGroupAggregatedLatencyLogger;
import com.facebook.messaging.groups.create.logging.CreateGroupAggregatedReliabilityLogger;
import com.facebook.messaging.groups.create.model.CreateCustomizableGroupParams;
import com.facebook.messaging.service.model.FetchThreadResult;
import com.facebookpay.offsite.models.message.OffsiteInitAvailabilityRequestKt;
import com.google.common.base.Platform;
import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableList;
import java.util.Locale;
import redex.C$StoreFenceHelper;

/* loaded from: classes7.dex */
public final class Gn2 implements HRD {
    public final /* synthetic */ C3LB A00;

    public Gn2(C3LB c3lb) {
        this.A00 = c3lb;
    }

    public static C35261ff A00(C3LB c3lb) {
        return (C35261ff) c3lb.A04.get();
    }

    private void A01(C35211Gmw c35211Gmw) {
        C35291fi c35291fi = (C35291fi) this.A00.A0B.get();
        if (EPT.A00 == null) {
            synchronized (EPT.class) {
                if (EPT.A00 == null) {
                    EPT.A00 = new EPT(c35291fi);
                }
            }
        }
        AbstractC62122ri abstractC62122riA0G = ECF.A0G(EPT.A00, "create_group_mqtt_failure");
        if (abstractC62122riA0G.A0C()) {
            abstractC62122riA0G.A09("errorName", c35211Gmw.A01.name());
            abstractC62122riA0G.A09("error", c35211Gmw.A00());
            Integer num = c35211Gmw.A05;
            Integer num2 = C0RG.A01;
            Preconditions.checkState(C18O.A1W(num, num2));
            abstractC62122riA0G.A07("errorNumber", c35211Gmw.A00);
            Integer num3 = c35211Gmw.A05;
            Preconditions.checkState(C18O.A1W(num3, num2));
            Exception exc = c35211Gmw.A04;
            if (exc != null) {
                Preconditions.checkState(C18O.A1W(num3, num2));
                abstractC62122riA0G.A09("exception", exc.toString());
            }
            Preconditions.checkState(num3 == num2);
            String str = c35211Gmw.A06;
            if (str != null) {
                Preconditions.checkState(C18O.A1W(num3, num2));
                abstractC62122riA0G.A09("errorMessage", str);
            }
            abstractC62122riA0G.A03();
        }
    }

    @Override // p000X.HRD
    public HRC B1C() {
        return (HRC) this.A00.A06.get();
    }

    @Override // p000X.HRD
    public EnumC32527FOd Bkj(Object obj) {
        CreateCustomizableGroupParams createCustomizableGroupParams = (CreateCustomizableGroupParams) obj;
        return createCustomizableGroupParams.A00 == 0 ? EnumC32527FOd.A0J : createCustomizableGroupParams.A08 != null ? EnumC32527FOd.A0K : !Platform.stringIsNullOrEmpty(createCustomizableGroupParams.A0C) ? EnumC32527FOd.A0H : EnumC32527FOd.A0G;
    }

    @Override // p000X.HRD
    public void Brb(Object obj) {
        C3LB c3lb = this.A00;
        C1BN.A0G(AbstractC272018e.A09(c3lb.A0C, 65552));
        ((C3LX) c3lb.A0A.get()).A03((CreateCustomizableGroupParams) obj, C0RG.A00, c3lb.A01.A0R());
    }

    @Override // p000X.HRD
    public void Brc() {
        A00(this.A00).A00("create_group_mqtt_start");
    }

    @Override // p000X.HRD
    public C35211Gmw C97(HM3 hm3, Object obj) {
        EnumC32527FOd enumC32527FOd = (EnumC32527FOd) hm3;
        C3LB c3lb = this.A00;
        C1BN.A0G(AbstractC272018e.A09(c3lb.A0C, 65552));
        C3LX c3lx = (C3LX) c3lb.A0A.get();
        CreateCustomizableGroupParams createCustomizableGroupParams = (CreateCustomizableGroupParams) obj;
        String str = enumC32527FOd.message;
        boolean zA0R = c3lb.A01.A0R();
        C24750yX.A0G(createCustomizableGroupParams, 1);
        String strValueOf = String.valueOf(createCustomizableGroupParams.A00);
        String strValueOf2 = String.valueOf(zA0R);
        Integer num = C0RG.A00;
        c3lx.A00.A08(C18M.A00(1193), "skipped", C82863sq.A00("offline_threading_id", strValueOf, "mqtt_reason", str, "network_connected", strValueOf2, "network_channel", C3DY.A00(num)));
        return new C35211Gmw(enumC32527FOd, null, null, null, num, null, 0);
    }

    @Override // p000X.HRD
    public /* bridge */ /* synthetic */ Object CG8(HNA hna) {
        C35211Gmw c35211Gmw = (C35211Gmw) hna;
        A00(this.A00).A00(AbstractC10760Rg.A0Z("create_group_mqtt_", c35211Gmw.A01.name().toLowerCase(Locale.US)));
        if (c35211Gmw.A05 != C0RG.A01) {
            return null;
        }
        A01(c35211Gmw);
        return null;
    }

    @Override // p000X.HRD
    public C35211Gmw CGD(C0C8 c0c8, C0C8 c0c82, Exception exc, Object obj, int i, long j, boolean z) {
        C35211Gmw c35211GmwA01 = AbstractC34252GEv.A01(exc, EnumC32527FOd.A0D.errorCode);
        C3LB c3lb = this.A00;
        A00(c3lb).A00("create_group_mqtt_request_failed_exception");
        C3LX c3lx = (C3LX) c3lb.A0A.get();
        String strA00 = c35211GmwA01.A00();
        Preconditions.checkState(C18O.A1W(c35211GmwA01.A05, C0RG.A01));
        c3lx.A02((CreateCustomizableGroupParams) obj, c0c8, c0c82, strA00, c35211GmwA01.A00, i, j, c35211GmwA01.BcC(), z);
        return c35211GmwA01;
    }

    @Override // p000X.HRD
    public void CGE(HNA hna, C0C8 c0c8, C0C8 c0c82, Object obj, int i, long j, long j2, boolean z) {
        CreateCustomizableGroupParams createCustomizableGroupParams = (CreateCustomizableGroupParams) obj;
        C35211Gmw c35211Gmw = (C35211Gmw) hna;
        String str = hna.BcC() ? "un" : "";
        c35211Gmw.A00();
        C3LB c3lb = this.A00;
        A00(c3lb).A00(AbstractC10760Rg.A0k("create_group_mqtt_request_failed_", str, AbstractC93724aA.A00(453)));
        FbUserSession fbUserSessionA0F = ECI.A0F(c3lb.A0C);
        CreateGroupAggregatedReliabilityLogger createGroupAggregatedReliabilityLogger = (CreateGroupAggregatedReliabilityLogger) c3lb.A02.get();
        long j3 = createCustomizableGroupParams.A00;
        Integer num = c35211Gmw.A05;
        Integer num2 = C0RG.A01;
        Preconditions.checkState(C18O.A1W(num, num2));
        createGroupAggregatedReliabilityLogger.A00(fbUserSessionA0F, c35211Gmw.A00, j3);
        GQB gqb = (GQB) c3lb.A08.get();
        String strValueOf = String.valueOf(j3);
        Preconditions.checkState(C18O.A1W(c35211Gmw.A05, num2));
        gqb.A01(null, strValueOf, c35211Gmw.A00(), c35211Gmw.A00, j2, true);
        C3LX c3lx = (C3LX) c3lb.A0A.get();
        String strA00 = c35211Gmw.A00();
        Preconditions.checkState(C18O.A1W(c35211Gmw.A05, num2));
        c3lx.A02(createCustomizableGroupParams, c0c8, c0c82, strA00, c35211Gmw.A00, i, j, c35211Gmw.BcC(), z);
    }

    @Override // p000X.HRD
    public void CGF(HNA hna, C0C8 c0c8, Object obj, int i, long j, boolean z) {
        C3LB c3lb = this.A00;
        A00(c3lb).A00("create_group_mqtt_request_skipped");
        C3LX c3lx = (C3LX) c3lb.A0A.get();
        CreateCustomizableGroupParams createCustomizableGroupParams = (CreateCustomizableGroupParams) obj;
        String strA00 = ((C35211Gmw) hna).A00();
        C24750yX.A0G(createCustomizableGroupParams, 0);
        String strValueOf = String.valueOf(createCustomizableGroupParams.A00);
        String strA002 = C18M.A00(1818);
        String strValueOf2 = String.valueOf(i);
        String strA003 = C18M.A00(1416);
        String string = c0c8.toString();
        if (string == null) {
            string = OffsiteInitAvailabilityRequestKt.DEFAULT_PARTNER_ID;
        }
        c3lx.A00.A08(C18M.A00(84), "skipped", C82863sq.A00("offline_threading_id", strValueOf, "mqtt_reason", strA00, strA002, strValueOf2, strA003, string, "network_connected", String.valueOf(z), "network_channel", C3DY.A00(C0RG.A00), "send_time_delta", String.valueOf(j)));
    }

    @Override // p000X.HRD
    public void CGG(C0C8 c0c8, C0C8 c0c82, Object obj, int i, long j, boolean z) {
        CreateCustomizableGroupParams createCustomizableGroupParams = (CreateCustomizableGroupParams) obj;
        C3LB c3lb = this.A00;
        A00(c3lb).A00("create_group_mqtt_request_success");
        FbUserSession fbUserSessionA0F = ECI.A0F(c3lb.A0C);
        CreateGroupAggregatedReliabilityLogger createGroupAggregatedReliabilityLogger = (CreateGroupAggregatedReliabilityLogger) c3lb.A02.get();
        long j2 = createCustomizableGroupParams.A00;
        Integer num = C0RG.A00;
        createGroupAggregatedReliabilityLogger.A03(fbUserSessionA0F, num, j2);
        ((C3LX) c3lb.A0A.get()).A01(createCustomizableGroupParams, c0c8, c0c82, num, i, j, z);
    }

    @Override // p000X.HRD
    public /* bridge */ /* synthetic */ FetchThreadResult CGH(HNA hna) {
        C35211Gmw c35211Gmw = (C35211Gmw) hna;
        Integer num = c35211Gmw.A05;
        Integer num2 = C0RG.A0C;
        Preconditions.checkState(C18O.A1W(num, num2));
        FetchThreadResult fetchThreadResult = c35211Gmw.A03;
        if (fetchThreadResult != null) {
            Preconditions.checkState(C18O.A1W(num, num2));
        }
        A00(this.A00).A00("create_group_mqtt_success");
        Preconditions.checkState(C18O.A1W(num, num2));
        return fetchThreadResult;
    }

    @Override // p000X.HRD
    public void CVy(int i, Object obj) {
        C3LB c3lb = this.A00;
        A00(c3lb).A00("create_group_mqtt_request_start");
        FbUserSession fbUserSessionA0F = ECI.A0F(c3lb.A0C);
        CreateGroupAggregatedReliabilityLogger createGroupAggregatedReliabilityLogger = (CreateGroupAggregatedReliabilityLogger) c3lb.A02.get();
        long j = ((CreateCustomizableGroupParams) obj).A00;
        createGroupAggregatedReliabilityLogger.A02(fbUserSessionA0F, C0RG.A00, j);
        ((CreateGroupAggregatedLatencyLogger) c3lb.A09.get()).A01(fbUserSessionA0F, j);
    }

    @Override // p000X.HRD
    public Exception Cc9(HNA hna, Object obj) {
        C35211Gmw c35211Gmw = (C35211Gmw) hna;
        c35211Gmw.A00();
        A00(this.A00).A00(AbstractC10760Rg.A0Z("create_group_mqtt_", c35211Gmw.A01.name().toLowerCase(Locale.US)));
        A01(c35211Gmw);
        HQ2 hq2 = c35211Gmw.A02;
        if (hq2 != null) {
            C35150GlP c35150GlP = (C35150GlP) hq2;
            Preconditions.checkState(c35150GlP.A03);
            if (C0DB.A00(c35150GlP.A01)) {
                Preconditions.checkState(c35150GlP.A03);
                ImmutableList immutableList = c35150GlP.A01;
                C24750yX.A0G(immutableList, 1);
                FQG fqg = new FQG(C18M.A00(889));
                fqg.cannotMessageUsers = immutableList;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return fqg;
            }
        }
        String strA00 = c35211Gmw.A00();
        Preconditions.checkState(C18O.A1W(c35211Gmw.A05, C0RG.A01));
        return new FQO((CreateCustomizableGroupParams) obj, c35211Gmw.A04, strA00);
    }
}
