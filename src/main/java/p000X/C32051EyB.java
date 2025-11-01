package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.graphql.calls.GraphQlCallInput;
import com.facebook.graphql.query.GraphQlQueryParamSet;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.messaging.marketplace.banner.messagingcommerce.ShippingCarrier;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.mig.scheme.schemes.LightColorScheme;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.payments.p2m.logging.McomThreadIds;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableMap;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.BitSet;
import java.util.concurrent.Executor;
import redex.C$StoreFenceHelper;

/* renamed from: X.EyB */
/* loaded from: classes7.dex */
public final class C32051EyB extends AbstractC63432tz {
    public static final MigColorScheme A07 = LightColorScheme.A00();

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public FbUserSession A00;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C33801Fvw A01;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public MigColorScheme A02;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public McomThreadIds A03;

    @Comparable(type = 5)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public ImmutableList A04;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public Boolean A05;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public String A06;

    public C32051EyB() {
        super("MarkAsShippedShipmentDetailsComponent");
        this.A02 = A07;
    }

    public static void A05(C41681s6 c41681s6, Boolean bool) {
        if (c41681s6.A02 != null) {
            c41681s6.A0S(new C52122Sr(new Object[]{bool}, 2), "updateState:MarkAsShippedShipmentDetailsComponent.updateIsSendingData");
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000X.AbstractC63432tz
    public Object A0l(C89744Gn c89744Gn, Object obj) {
        C41681s6 c41681s6;
        C52122Sr c52122Sr;
        String str;
        switch (c89744Gn.A01) {
            case -1124855265:
                C1GF c1gf = c89744Gn.A00;
                C4AQ c4aq = c1gf.A01;
                C41681s6 c41681s62 = c1gf.A00;
                C32051EyB c32051EyB = (C32051EyB) c4aq;
                C32099Eyx c32099Eyx = (C32099Eyx) AbstractC165617oR.A0K(c41681s62);
                FbUserSession fbUserSession = c32051EyB.A00;
                ImmutableList immutableList = c32051EyB.A04;
                C33801Fvw c33801Fvw = c32051EyB.A01;
                McomThreadIds mcomThreadIds = c32051EyB.A03;
                Boolean bool = c32051EyB.A05;
                Integer num = c32099Eyx.A02;
                String str2 = c32099Eyx.A03;
                Executor executor = (Executor) C272118f.A01(16421);
                NLB nlb = (NLB) C272118f.A01(115349);
                Object objA05 = AbstractC272018e.A05(68401);
                ImmutableMap.Builder builderA15 = ECF.A15();
                C06T c06tA0Q = AbstractC93734aB.A0Q(GraphQlCallInput.A02, mcomThreadIds.A04, "message_thread_id");
                C06T.A00(c06tA0Q, "MARK_AS_SHIPPED", AbstractC165597oP.A00(198));
                C06T.A00(c06tA0Q, bool, AbstractC93724aA.A00(1592));
                C06T.A00(c06tA0Q, "MESSENGER_BANNER", "surface");
                String str3 = mcomThreadIds.A01;
                if (str3 != null) {
                    C06T.A00(c06tA0Q, str3, "invoice_id");
                }
                if (num != null) {
                    int iIntValue = num.intValue();
                    if (((ShippingCarrier) immutableList.get(iIntValue)).A01 != null) {
                        C06T.A00(c06tA0Q, ((ShippingCarrier) immutableList.get(iIntValue)).A01, "shipment_provider");
                        builderA15.put("shipment_provider", ((ShippingCarrier) immutableList.get(iIntValue)).A01);
                    }
                }
                if (str2 != null && !str2.isEmpty()) {
                    C06T.A00(c06tA0Q, str2, "tracking_number");
                    builderA15.put("tracking_number", "included");
                }
                C193849Dc c193849Dc = new C193849Dc();
                GraphQlQueryParamSet.A00(c06tA0Q, ((C84783ws) c193849Dc).A00, "input");
                ListenableFuture listenableFutureA05 = C1O9.A02(fbUserSession).A05(new C99824lL(c193849Dc), C1081055s.A01);
                nlb.A02(fbUserSession, ML0.INIT, ML2.MARK_AS_SHIPPED, mcomThreadIds, builderA15.build(), "mas_update_invoice_with_shipment_details");
                C1E6.A0E(new C35946H8k(2, objA05, fbUserSession, nlb, c41681s62, builderA15, mcomThreadIds, c33801Fvw), listenableFutureA05, executor);
                A05(c41681s62, AnonymousClass001.A0K());
                return null;
            case -1048037474:
                C1GB.A04(c89744Gn, obj);
                return null;
            case 378110312:
                c41681s6 = c89744Gn.A00.A00;
                String str4 = ((C27484Cvt) obj).A01;
                if (c41681s6.A02 != null) {
                    c52122Sr = AbstractC165627oS.A0W(str4, 1);
                    str = "updateState:MarkAsShippedShipmentDetailsComponent.updateTrackingNumber";
                    break;
                }
                return null;
            case 1734348244:
                G0N g0n = (G0N) obj;
                c41681s6 = c89744Gn.A00.A00;
                Integer num2 = g0n.A01;
                Boolean bool2 = g0n.A00;
                if (c41681s6.A02 != null) {
                    c52122Sr = new C52122Sr(new Object[]{num2, bool2}, 0);
                    str = "updateState:MarkAsShippedShipmentDetailsComponent.updateSelectedCarrier";
                    break;
                }
                return null;
            default:
                return null;
        }
        c41681s6.A0S(c52122Sr, str);
        return null;
    }

    @Override // p000X.AbstractC63432tz
    public C1GB A0m(C41681s6 c41681s6) {
        int i;
        C32099Eyx c32099Eyx = (C32099Eyx) AbstractC165617oR.A0K(c41681s6);
        FbUserSession fbUserSession = this.A00;
        ImmutableList immutableList = this.A04;
        C33801Fvw c33801Fvw = this.A01;
        McomThreadIds mcomThreadIds = this.A03;
        String str = this.A06;
        MigColorScheme migColorScheme = this.A02;
        Integer num = c32099Eyx.A02;
        Boolean bool = c32099Eyx.A00;
        Boolean bool2 = c32099Eyx.A01;
        boolean zA1X = C18N.A1X(C1CO.A08(), 36311100928494317L);
        MobileConfigUnsafeContext mobileConfigUnsafeContext = (MobileConfigUnsafeContext) C1CO.A08();
        if (mobileConfigUnsafeContext.Ac4(36311100928494317L)) {
            i = 2132025212;
            if (mobileConfigUnsafeContext.BGD(36874050882896167L).equals("mark_as_shipped")) {
                i = 2132033092;
            }
        } else {
            i = 2132025189;
        }
        C26u c26uA01 = C26D.A01(c41681s6, null, 0);
        C93934aX c93934aXA0X = AbstractC22355AkG.A0X(c41681s6, false);
        c93934aXA0X.A2T(migColorScheme);
        c93934aXA0X.A2S(i);
        c93934aXA0X.A2P();
        c93934aXA0X.A2V(GwU.A00(c33801Fvw, 18));
        c93934aXA0X.A0l(0.0f);
        c26uA01.A2P(c93934aXA0X.A2N());
        C26u c26uA012 = C26D.A01(c41681s6, null, 0);
        C25298Btz c25298Btz = new C25298Btz();
        C31815Etq c31815Etq = new C31815Etq(c25298Btz, c41681s6, 0, 0);
        c31815Etq.A03 = new String[]{"fbUserSession", "textChangedEventHandler"};
        BitSet bitSetA1D = AbstractC93734aB.A1D(2);
        c31815Etq.A02 = bitSetA1D;
        c31815Etq.A01 = c25298Btz;
        c31815Etq.A00 = c41681s6;
        bitSetA1D.clear();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c25298Btz.A00 = fbUserSession;
        bitSetA1D.set(0);
        C89744Gn c89744GnA07 = c41681s6.A07(C32051EyB.class, "MarkAsShippedShipmentDetailsComponent");
        C25298Btz c25298Btz2 = c31815Etq.A01;
        c25298Btz2.A01 = c89744GnA07;
        BitSet bitSet = c31815Etq.A02;
        bitSet.set(1);
        c25298Btz2.A02 = migColorScheme;
        AbstractC88894Cm.A05(bitSet, c31815Etq.A03, 2);
        c31815Etq.A0D();
        c26uA012.A2P(c31815Etq.A01);
        C32020Exg c32020Exg = new C32020Exg();
        C31813Eto c31813Eto = new C31813Eto(c32020Exg, c41681s6, 0, 0);
        c31813Eto.A03 = new String[]{"carriers", "fbUserSession", "hasIndicatedCarrierNotListed", "selectedCarrierIndex", "threadIds"};
        BitSet bitSetA1D2 = AbstractC93734aB.A1D(5);
        c31813Eto.A02 = bitSetA1D2;
        c31813Eto.A01 = c32020Exg;
        c31813Eto.A00 = c41681s6;
        bitSetA1D2.clear();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c32020Exg.A00 = fbUserSession;
        bitSetA1D2.set(1);
        c32020Exg.A06 = num;
        bitSetA1D2.set(3);
        c32020Exg.A04 = immutableList;
        bitSetA1D2.set(0);
        c32020Exg.A05 = bool;
        bitSetA1D2.set(2);
        C89744Gn c89744GnA0E = c41681s6.A0E(C32051EyB.class, "MarkAsShippedShipmentDetailsComponent", 1734348244);
        C32020Exg c32020Exg2 = c31813Eto.A01;
        c32020Exg2.A01 = c89744GnA0E;
        c32020Exg2.A02 = migColorScheme;
        c32020Exg2.A03 = mcomThreadIds;
        BitSet bitSet2 = c31813Eto.A02;
        bitSet2.set(4);
        AbstractC88894Cm.A05(bitSet2, c31813Eto.A03, 5);
        c31813Eto.A0D();
        c26uA012.A2P(c31813Eto.A01);
        c26uA012.A0K();
        c26uA01.A2P(c26uA012.A00);
        C32016Exc c32016Exc = new C32016Exc();
        C31814Etp c31814Etp = new C31814Etp(c32016Exc, c41681s6, 0, 0);
        c31814Etp.A03 = new String[]{"adminText", "fbUserSession", "isEnabled", "textResId"};
        BitSet bitSetA1D3 = AbstractC93734aB.A1D(4);
        c31814Etp.A02 = bitSetA1D3;
        c31814Etp.A01 = c32016Exc;
        c31814Etp.A00 = c41681s6;
        bitSetA1D3.clear();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c32016Exc.A01 = fbUserSession;
        bitSetA1D3.set(1);
        C89744Gn c89744GnA0E2 = c41681s6.A0E(C32051EyB.class, "MarkAsShippedShipmentDetailsComponent", -1124855265);
        C32016Exc c32016Exc2 = c31814Etp.A01;
        c32016Exc2.A02 = c89744GnA0E2;
        boolean zBooleanValue = bool2.booleanValue();
        c32016Exc2.A04 = AbstractC22353AkE.A0q(zBooleanValue);
        c31814Etp.A02.set(2);
        String strA0u = AbstractC165617oR.A0u(c41681s6, str, zA1X ? 2132025141 : 2132025145);
        C32016Exc c32016Exc3 = c31814Etp.A01;
        c32016Exc3.A05 = strA0u;
        BitSet bitSet3 = c31814Etp.A02;
        bitSet3.set(0);
        if (zBooleanValue) {
            i = 2132025148;
        }
        c32016Exc3.A00 = i;
        bitSet3.set(3);
        c32016Exc3.A03 = migColorScheme;
        AbstractC88894Cm.A05(bitSet3, c31814Etp.A03, 4);
        c31814Etp.A0D();
        return AbstractC165607oQ.A0X(c26uA01, c31814Etp.A01);
    }

    @Override // p000X.AbstractC63432tz
    public /* bridge */ /* synthetic */ AbstractC64162vT A0n() {
        return new C32099Eyx();
    }

    @Override // p000X.AbstractC63432tz
    public void A0w(C41681s6 c41681s6, AbstractC64162vT abstractC64162vT) {
        C32099Eyx c32099Eyx = (C32099Eyx) abstractC64162vT;
        Boolean boolA0g = C18N.A0g();
        c32099Eyx.A02 = null;
        c32099Eyx.A00 = boolA0g;
        c32099Eyx.A03 = null;
        c32099Eyx.A01 = boolA0g;
    }

    @Override // p000X.AbstractC63432tz
    public boolean A0y() {
        return true;
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        return new Object[]{this.A06, this.A04, this.A02, this.A00, this.A01, this.A05, this.A03};
    }

    @Override // p000X.C1GB
    public /* bridge */ /* synthetic */ C1GB makeShallowCopy() {
        return super.makeShallowCopy();
    }
}
