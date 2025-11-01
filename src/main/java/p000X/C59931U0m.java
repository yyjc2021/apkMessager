package p000X;

import com.facebook.messaging.modularsync.manager.impl.MessengerMsysBasedMDCoreSyncManagerImpl;
import com.meta.common.monad.railway.Result;
import kotlin.jvm.functions.Function1;

/* renamed from: X.U0m */
/* loaded from: classes11.dex */
public final class C59931U0m extends C0L1 implements Function1 {

    /* renamed from: $t */
    public final int f3468$t;

    /* JADX WARN: Illegal instructions before constructor call */
    public C59931U0m(Object obj, int i) {
        Class cls;
        String str;
        int i2;
        int i3;
        String strA00;
        this.f3468$t = i;
        switch (i) {
            case 0:
                cls = S77.class;
                str = "onFocusChange(Z)V";
                i2 = 0;
                i3 = 1;
                strA00 = "onFocusChange";
                break;
            case 1:
                cls = C57197SiU.class;
                str = "doOnQuerySuccess(Lcom/facebook/messaging/communitymessaging/communityhighlights/model/CommunityHighlightsModuleGalleryConfig;)V";
                i2 = 0;
                i3 = 1;
                strA00 = "doOnQuerySuccess";
                break;
            case 2:
                cls = MessengerMsysBasedMDCoreSyncManagerImpl.class;
                str = "processDelta([B)V";
                i2 = 0;
                i3 = 1;
                strA00 = "processDelta";
                break;
            case 3:
                cls = C56358S3b.class;
                str = "onIsShownAggregated(Z)V";
                i2 = 0;
                i3 = 1;
                strA00 = AbstractC36434HSp.A00(8);
                break;
            case 4:
                cls = C56359S3c.class;
                str = "onIsShownAggregated(Z)V";
                i2 = 0;
                i3 = 1;
                strA00 = AbstractC36434HSp.A00(8);
                break;
            case 5:
                cls = S3W.class;
                str = "onIsShownAggregated(Z)V";
                i2 = 0;
                i3 = 1;
                strA00 = AbstractC36434HSp.A00(8);
                break;
            case 6:
                cls = C42892KPr.class;
                str = "teardownMediumUponNoMoreMediumLinkLeases(Lcom/meta/wearable/acdc/sdk/wired/device/WiredLinkSwitchJob$LinkSwitchInfo;)Lcom/meta/common/monad/railway/Result;";
                i2 = 0;
                i3 = 1;
                strA00 = "teardownMediumUponNoMoreMediumLinkLeases";
                break;
            case 7:
                cls = C42892KPr.class;
                str = "teardownHighUponNoMoreHighLinkLeases(Lcom/meta/wearable/acdc/sdk/wired/device/WiredLinkSwitchJob$LinkSwitchInfo;)Lcom/meta/common/monad/railway/Result;";
                i2 = 0;
                i3 = 1;
                strA00 = "teardownHighUponNoMoreHighLinkLeases";
                break;
            case 8:
                cls = C42892KPr.class;
                str = "upgradeFromLowToMedium(Lcom/meta/wearable/acdc/sdk/wired/device/WiredLinkSwitchJob$LinkSwitchInfo;)Lcom/meta/common/monad/railway/Result;";
                i2 = 0;
                i3 = 1;
                strA00 = "upgradeFromLowToMedium";
                break;
            case 9:
                cls = C42892KPr.class;
                str = "upgradeFromMediumToHigh(Lcom/meta/wearable/acdc/sdk/wired/device/WiredLinkSwitchJob$LinkSwitchInfo;)Lcom/meta/common/monad/railway/Result;";
                i2 = 0;
                i3 = 1;
                strA00 = "upgradeFromMediumToHigh";
                break;
            case 10:
                cls = C42892KPr.class;
                str = "downgradeFromHighToMedium(Lcom/meta/wearable/acdc/sdk/wired/device/WiredLinkSwitchJob$LinkSwitchInfo;)Lcom/meta/common/monad/railway/Result;";
                i2 = 0;
                i3 = 1;
                strA00 = "downgradeFromHighToMedium";
                break;
            case 11:
                cls = C42892KPr.class;
                str = "downgradeFromHighToLow(Lcom/meta/wearable/acdc/sdk/wired/device/WiredLinkSwitchJob$LinkSwitchInfo;)Lcom/meta/common/monad/railway/Result;";
                i2 = 0;
                i3 = 1;
                strA00 = "downgradeFromHighToLow";
                break;
            case 12:
                cls = C42892KPr.class;
                str = "downgradeFromMediumToLow(Lcom/meta/wearable/acdc/sdk/wired/device/WiredLinkSwitchJob$LinkSwitchInfo;)Lcom/meta/common/monad/railway/Result;";
                i2 = 0;
                i3 = 1;
                strA00 = "downgradeFromMediumToLow";
                break;
            case 13:
                cls = C42892KPr.class;
                str = "resetDanglingLowReadyLink(Lcom/meta/wearable/acdc/sdk/wired/device/WiredLinkSwitchJob$LinkSwitchInfo;)Lcom/meta/common/monad/railway/Result;";
                i2 = 0;
                i3 = 1;
                strA00 = "resetDanglingLowReadyLink";
                break;
            case 14:
                cls = C42892KPr.class;
                str = "resetDanglingMediumReadyLink(Lcom/meta/wearable/acdc/sdk/wired/device/WiredLinkSwitchJob$LinkSwitchInfo;)Lcom/meta/common/monad/railway/Result;";
                i2 = 0;
                i3 = 1;
                strA00 = "resetDanglingMediumReadyLink";
                break;
            case 15:
                cls = C42892KPr.class;
                str = "resetDanglingHighReadyLink(Lcom/meta/wearable/acdc/sdk/wired/device/WiredLinkSwitchJob$LinkSwitchInfo;)Lcom/meta/common/monad/railway/Result;";
                i2 = 0;
                i3 = 1;
                strA00 = "resetDanglingHighReadyLink";
                break;
            default:
                cls = C42892KPr.class;
                str = "teardownLowUponNoMoreLowLinkLeases(Lcom/meta/wearable/acdc/sdk/wired/device/WiredLinkSwitchJob$LinkSwitchInfo;)Lcom/meta/common/monad/railway/Result;";
                i2 = 0;
                i3 = 1;
                strA00 = "teardownLowUponNoMoreLowLinkLeases";
                break;
        }
        super(i3, obj, cls, strA00, str, i2);
    }

    /* JADX WARN: Removed duplicated region for block: B:435:0x03f1  */
    @Override // kotlin.jvm.functions.Function1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        C23947BRy c23947BRy;
        BTQ btq;
        EnumC52261PjT enumC52261PjTA1G;
        C0WC c0wc;
        C48M c48m;
        EnumC52261PjT enumC52261PjTA1G2;
        C42892KPr c42892KPr;
        BTQ btq2;
        BTQ btq3;
        EnumC39827IvY enumC39827IvY;
        C0WC c0wc2;
        InterfaceC12030Wt interfaceC12030Wt;
        EnumC39827IvY enumC39827IvY2;
        C0WC c0wc3;
        C48M c48m2;
        InterfaceC12030Wt interfaceC12030Wt2;
        C42892KPr c42892KPr2;
        BTQ btq4;
        Result resultA00;
        int i;
        BTQ btq5;
        HV9 hv9;
        BTQ btq6;
        BTQ btq7;
        InterfaceC12030Wt interfaceC12030Wt3;
        QR6 qr6;
        QR6 qr62;
        BTQ btq8;
        BTQ btq9;
        QR6 qr63;
        QR6 qr64;
        BTQ btq10;
        BTQ btq11;
        QR6 qr65;
        QR6 qr66;
        EnumC52261PjT enumC52261PjTA1G3;
        switch (this.f3468$t) {
            case 0:
                boolean zA1U = AnonymousClass001.A1U(obj);
                S77 s77 = (S77) this.receiver;
                if (zA1U) {
                    S77.A03(s77);
                } else {
                    if (s77.A02 != null) {
                        C42161t3 c42161t3 = s77.A0F;
                        Object[] objArr = c42161t3.A04;
                        long[] jArr = c42161t3.A03;
                        int length = jArr.length - 2;
                        if (length >= 0) {
                            int i2 = 0;
                            while (true) {
                                long j = jArr[i2];
                                if ((AbstractC56224RyX.A0M(j) & (-9187201950435737472L)) != -9187201950435737472L) {
                                    int iA06 = 8 - AbstractC56224RyX.A06(i2, length);
                                    for (int i3 = 0; i3 < iA06; i3++) {
                                        if ((255 & j) < 128) {
                                            AbstractC56224RyX.A1J(s77, AbstractC56224RyX.A0g(objArr, i2, i3), s77.A07(), 5);
                                        }
                                        j >>= 8;
                                    }
                                    if (iA06 == 8) {
                                        if (i2 != length) {
                                            i2++;
                                        }
                                    }
                                }
                            }
                        }
                    }
                    s77.A0F.A06();
                    if (s77 instanceof S43) {
                        S43.A00((S43) s77);
                    }
                }
                return C0Es.A00;
            case 1:
                C57197SiU c57197SiU = (C57197SiU) AbstractC22356AkH.A0o(obj, this);
                synchronized (c57197SiU) {
                    ((C22G) C273418w.A0D(c57197SiU.A05)).A00(c57197SiU.A02, obj);
                    c57197SiU.A06 = null;
                }
                return C0Es.A00;
            case 2:
                byte[] bArr = (byte[]) obj;
                ((MessengerMsysBasedMDCoreSyncManagerImpl) AbstractC22356AkH.A0o(bArr, this)).processDelta(bArr);
                return C0Es.A00;
            case 3:
                boolean zA1U2 = AnonymousClass001.A1U(obj);
                C56358S3b c56358S3b = (C56358S3b) this.receiver;
                if (!zA1U2) {
                    c56358S3b.post(c56358S3b.A04);
                } else if (c56358S3b.A06) {
                    c56358S3b.A02();
                }
                return C0Es.A00;
            case 4:
                boolean zA1U3 = AnonymousClass001.A1U(obj);
                C56359S3c c56359S3c = (C56359S3c) this.receiver;
                S2z s2z = c56359S3c.A01;
                Runnable runnable = c56359S3c.A04;
                if (zA1U3) {
                    s2z.removeCallbacks(runnable);
                    if (c56359S3c.A07) {
                        c56359S3c.A07 = false;
                        c56359S3c.A01.removeCallbacksAndMessages(null);
                        for (C57222Sj8 c57222Sj8 : c56359S3c.A06) {
                            c57222Sj8.A0E = true;
                            c57222Sj8.A0F = false;
                            C56359S3c.A03(c57222Sj8, c56359S3c, 0L);
                        }
                    }
                    TC7 tc7 = c56359S3c.A03;
                    if (tc7 != null) {
                        c56359S3c.A06(tc7);
                    }
                    c56359S3c.A03 = null;
                } else {
                    s2z.post(runnable);
                }
                return C0Es.A00;
            case 5:
                boolean zA1U4 = AnonymousClass001.A1U(obj);
                S3W s3w = (S3W) this.receiver;
                if (!zA1U4) {
                    s3w.removeCallbacks(s3w.A03);
                } else if (!s3w.A04.isEmpty()) {
                    s3w.A01 = 0L;
                    S3W.A00(s3w);
                }
                return C0Es.A00;
            case 6:
                c23947BRy = (C23947BRy) obj;
                C42892KPr c42892KPr3 = (C42892KPr) AbstractC22356AkH.A0o(c23947BRy, this);
                btq = (BTQ) c23947BRy.A02;
                if (btq != null && !c23947BRy.A05 && ((enumC52261PjTA1G = AbstractC36435HSq.A1G(btq)) == EnumC52261PjT.READY || enumC52261PjTA1G == EnumC52261PjT.MAIN)) {
                    C39705ItX c39705ItX = C39705ItX.A00;
                    String str = c42892KPr3.A06;
                    StringBuilder sbA0k = AnonymousClass001.A0k();
                    sbA0k.append("MEDIUM is set to ");
                    sbA0k.append(enumC52261PjTA1G);
                    AbstractC42362K4q.A06(c39705ItX, " while there are no MEDIUM link leases, tearing down connection", str, sbA0k);
                    c0wc = c42892KPr3.A0J;
                    c48m = c42892KPr3.A0N;
                    C42892KPr.A01(btq, c0wc, c48m);
                    return AbstractC42006Jte.A02(C0Es.A00);
                }
                return AbstractC42006Jte.A01(c23947BRy);
            case 7:
                c23947BRy = (C23947BRy) obj;
                C42892KPr c42892KPr4 = (C42892KPr) AbstractC22356AkH.A0o(c23947BRy, this);
                btq = (BTQ) c23947BRy.A00;
                if (btq != null && !c23947BRy.A03 && ((enumC52261PjTA1G2 = AbstractC36435HSq.A1G(btq)) == EnumC52261PjT.READY || enumC52261PjTA1G2 == EnumC52261PjT.MAIN)) {
                    C39705ItX c39705ItX2 = C39705ItX.A00;
                    String str2 = c42892KPr4.A06;
                    StringBuilder sbA0k2 = AnonymousClass001.A0k();
                    sbA0k2.append("High is set to ");
                    sbA0k2.append(enumC52261PjTA1G2);
                    AbstractC42362K4q.A06(c39705ItX2, " while there are no High link leases, tearing down connection", str2, sbA0k2);
                    c0wc = c42892KPr4.A0H;
                    c48m = c42892KPr4.A0L;
                    C42892KPr.A01(btq, c0wc, c48m);
                    return AbstractC42006Jte.A02(C0Es.A00);
                }
                return AbstractC42006Jte.A01(c23947BRy);
            case 8:
                c23947BRy = (C23947BRy) obj;
                c42892KPr = (C42892KPr) AbstractC22356AkH.A0o(c23947BRy, this);
                btq2 = (BTQ) c23947BRy.A01;
                if (btq2 != null && (btq3 = (BTQ) c23947BRy.A02) != null && AbstractC36435HSq.A1G(btq2) == EnumC52261PjT.MAIN && AbstractC36435HSq.A1G(btq3) == EnumC52261PjT.READY && c23947BRy.A05) {
                    enumC39827IvY = EnumC39827IvY.A05;
                    c0wc2 = c42892KPr.A0I;
                    interfaceC12030Wt = c42892KPr.A0D;
                    enumC39827IvY2 = EnumC39827IvY.A06;
                    c0wc3 = c42892KPr.A0J;
                    c48m2 = c42892KPr.A0N;
                    interfaceC12030Wt2 = c42892KPr.A0E;
                    C42892KPr.A00(btq2, btq3, enumC39827IvY, enumC39827IvY2, c42892KPr, interfaceC12030Wt, interfaceC12030Wt2, c0wc2, c0wc3, c48m2);
                    return AbstractC42006Jte.A02(C0Es.A00);
                }
                return AbstractC42006Jte.A01(c23947BRy);
            case 9:
                c23947BRy = (C23947BRy) obj;
                c42892KPr = (C42892KPr) AbstractC22356AkH.A0o(c23947BRy, this);
                btq2 = (BTQ) c23947BRy.A02;
                if (btq2 != null && (btq3 = (BTQ) c23947BRy.A00) != null && AbstractC36435HSq.A1G(btq2) == EnumC52261PjT.MAIN && AbstractC36435HSq.A1G(btq3) == EnumC52261PjT.READY && c23947BRy.A03) {
                    enumC39827IvY = EnumC39827IvY.A06;
                    c0wc2 = c42892KPr.A0J;
                    interfaceC12030Wt = c42892KPr.A0E;
                    enumC39827IvY2 = EnumC39827IvY.A04;
                    c0wc3 = c42892KPr.A0H;
                    c48m2 = c42892KPr.A0L;
                    interfaceC12030Wt2 = c42892KPr.A0C;
                    C42892KPr.A00(btq2, btq3, enumC39827IvY, enumC39827IvY2, c42892KPr, interfaceC12030Wt, interfaceC12030Wt2, c0wc2, c0wc3, c48m2);
                    return AbstractC42006Jte.A02(C0Es.A00);
                }
                return AbstractC42006Jte.A01(c23947BRy);
            case 10:
                c23947BRy = (C23947BRy) obj;
                c42892KPr2 = (C42892KPr) AbstractC22356AkH.A0o(c23947BRy, this);
                BTQ btq12 = (BTQ) c23947BRy.A02;
                if (btq12 != null && (btq4 = (BTQ) c23947BRy.A00) != null && AbstractC36435HSq.A1G(btq12) == EnumC52261PjT.READY && AbstractC36435HSq.A1G(btq4) == EnumC52261PjT.MAIN && c23947BRy.A05 && !c23947BRy.A03) {
                    resultA00 = C42892KPr.A00(btq4, btq12, EnumC39827IvY.A04, EnumC39827IvY.A06, c42892KPr2, c42892KPr2.A0C, c42892KPr2.A0E, c42892KPr2.A0H, c42892KPr2.A0J, c42892KPr2.A0N);
                    i = 1;
                    hv9 = new HV9(c42892KPr2, i);
                    resultA00.A06(hv9);
                    return AbstractC42006Jte.A02(C0Es.A00);
                }
                return AbstractC42006Jte.A01(c23947BRy);
            case 11:
                c23947BRy = (C23947BRy) obj;
                C24750yX.A0G(c23947BRy, 0);
                C42892KPr c42892KPr5 = (C42892KPr) this.receiver;
                BTQ btq13 = (BTQ) c23947BRy.A01;
                if (btq13 != null && (btq5 = (BTQ) c23947BRy.A00) != null && AbstractC36435HSq.A1G(btq13) == EnumC52261PjT.READY && AbstractC36435HSq.A1G(btq5) == EnumC52261PjT.MAIN && c23947BRy.A04 && !c23947BRy.A05 && !c23947BRy.A03) {
                    resultA00 = C42892KPr.A00(btq5, btq13, EnumC39827IvY.A04, EnumC39827IvY.A05, c42892KPr5, c42892KPr5.A0C, c42892KPr5.A0D, c42892KPr5.A0H, c42892KPr5.A0I, c42892KPr5.A0M);
                    hv9 = new HV9(c42892KPr5, 0);
                    resultA00.A06(hv9);
                    return AbstractC42006Jte.A02(C0Es.A00);
                }
                return AbstractC42006Jte.A01(c23947BRy);
            case 12:
                c23947BRy = (C23947BRy) obj;
                c42892KPr2 = (C42892KPr) AbstractC22356AkH.A0o(c23947BRy, this);
                BTQ btq14 = (BTQ) c23947BRy.A01;
                if (btq14 != null && (btq6 = (BTQ) c23947BRy.A02) != null && c23947BRy.A00 == null && AbstractC36435HSq.A1G(btq14) == EnumC52261PjT.READY && AbstractC36435HSq.A1G(btq6) == EnumC52261PjT.MAIN && c23947BRy.A04 && !c23947BRy.A05) {
                    resultA00 = C42892KPr.A00(btq6, btq14, EnumC39827IvY.A06, EnumC39827IvY.A05, c42892KPr2, c42892KPr2.A0E, c42892KPr2.A0D, c42892KPr2.A0J, c42892KPr2.A0I, c42892KPr2.A0M);
                    i = 2;
                    hv9 = new HV9(c42892KPr2, i);
                    resultA00.A06(hv9);
                    return AbstractC42006Jte.A02(C0Es.A00);
                }
                return AbstractC42006Jte.A01(c23947BRy);
            case 13:
                c23947BRy = (C23947BRy) obj;
                C42892KPr c42892KPr6 = (C42892KPr) AbstractC22356AkH.A0o(c23947BRy, this);
                BTQ btq15 = (BTQ) c23947BRy.A01;
                if (btq15 != null && AbstractC36435HSq.A1G(btq15) == EnumC52261PjT.READY) {
                    BTQ btq16 = (BTQ) c23947BRy.A02;
                    EnumC52261PjT enumC52261PjT = null;
                    if (btq16 != null && (qr62 = (QR6) btq16.A00) != null) {
                        enumC52261PjT = qr62.A03;
                    }
                    EnumC52261PjT enumC52261PjT2 = EnumC52261PjT.MAIN;
                    if (enumC52261PjT != enumC52261PjT2 && ((btq7 = (BTQ) c23947BRy.A00) == null || (qr6 = (QR6) btq7.A00) == null || qr6.A03 != enumC52261PjT2)) {
                        C39705ItX.A00.mo0d(c42892KPr6.A06, "Main link was severed unexpectedly and LOW was READY, so resetting LOW");
                        C42892KPr.A01(btq15, c42892KPr6.A0I, c42892KPr6.A0M);
                        interfaceC12030Wt3 = c42892KPr6.A0D;
                        interfaceC12030Wt3.DG3(EnumC39787Iuu.A04);
                        return AbstractC42006Jte.A02(C0Es.A00);
                    }
                }
                return AbstractC42006Jte.A01(c23947BRy);
            case 14:
                c23947BRy = (C23947BRy) obj;
                C42892KPr c42892KPr7 = (C42892KPr) AbstractC22356AkH.A0o(c23947BRy, this);
                BTQ btq17 = (BTQ) c23947BRy.A01;
                EnumC52261PjT enumC52261PjT3 = null;
                if (btq17 != null && (qr64 = (QR6) btq17.A00) != null) {
                    enumC52261PjT3 = qr64.A03;
                }
                EnumC52261PjT enumC52261PjT4 = EnumC52261PjT.MAIN;
                if (enumC52261PjT3 != enumC52261PjT4 && (btq8 = (BTQ) c23947BRy.A02) != null && AbstractC36435HSq.A1G(btq8) == EnumC52261PjT.READY && ((btq9 = (BTQ) c23947BRy.A00) == null || (qr63 = (QR6) btq9.A00) == null || qr63.A03 != enumC52261PjT4)) {
                    C39705ItX.A00.mo0d(c42892KPr7.A06, "Main link was severed unexpectedly and MEDIUM was READY, so resetting MEDIUM");
                    C42892KPr.A01(btq8, c42892KPr7.A0J, c42892KPr7.A0N);
                    interfaceC12030Wt3 = c42892KPr7.A0E;
                    interfaceC12030Wt3.DG3(EnumC39787Iuu.A04);
                    return AbstractC42006Jte.A02(C0Es.A00);
                }
                return AbstractC42006Jte.A01(c23947BRy);
            case 15:
                c23947BRy = (C23947BRy) obj;
                C42892KPr c42892KPr8 = (C42892KPr) AbstractC22356AkH.A0o(c23947BRy, this);
                BTQ btq18 = (BTQ) c23947BRy.A01;
                EnumC52261PjT enumC52261PjT5 = null;
                if (btq18 != null && (qr66 = (QR6) btq18.A00) != null) {
                    enumC52261PjT5 = qr66.A03;
                }
                EnumC52261PjT enumC52261PjT6 = EnumC52261PjT.MAIN;
                if (enumC52261PjT5 != enumC52261PjT6 && (((btq10 = (BTQ) c23947BRy.A02) == null || (qr65 = (QR6) btq10.A00) == null || qr65.A03 != enumC52261PjT6) && (btq11 = (BTQ) c23947BRy.A00) != null && AbstractC36435HSq.A1G(btq11) == EnumC52261PjT.READY)) {
                    C39705ItX.A00.mo0d(c42892KPr8.A06, "Main link was severed unexpectedly and High was READY, so resetting High");
                    C42892KPr.A01(btq11, c42892KPr8.A0H, c42892KPr8.A0L);
                    interfaceC12030Wt3 = c42892KPr8.A0C;
                    interfaceC12030Wt3.DG3(EnumC39787Iuu.A04);
                    return AbstractC42006Jte.A02(C0Es.A00);
                }
                return AbstractC42006Jte.A01(c23947BRy);
            default:
                c23947BRy = (C23947BRy) obj;
                C42892KPr c42892KPr9 = (C42892KPr) AbstractC22356AkH.A0o(c23947BRy, this);
                btq = (BTQ) c23947BRy.A01;
                if (btq != null && !c23947BRy.A04 && ((enumC52261PjTA1G3 = AbstractC36435HSq.A1G(btq)) == EnumC52261PjT.READY || enumC52261PjTA1G3 == EnumC52261PjT.MAIN)) {
                    C39705ItX c39705ItX3 = C39705ItX.A00;
                    String str3 = c42892KPr9.A06;
                    StringBuilder sbA0k3 = AnonymousClass001.A0k();
                    sbA0k3.append("LOW is set to ");
                    sbA0k3.append(enumC52261PjTA1G3);
                    AbstractC42362K4q.A06(c39705ItX3, " while there are no LOW link leases, tearing down connection", str3, sbA0k3);
                    c0wc = c42892KPr9.A0I;
                    c48m = c42892KPr9.A0M;
                    C42892KPr.A01(btq, c0wc, c48m);
                    return AbstractC42006Jte.A02(C0Es.A00);
                }
                return AbstractC42006Jte.A01(c23947BRy);
        }
    }
}
