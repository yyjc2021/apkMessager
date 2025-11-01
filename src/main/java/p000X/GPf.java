package p000X;

import android.net.Uri;
import android.text.TextUtils;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.messages.ParticipantInfo;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.search.constants.ClientDataSourceIdentifier;
import com.facebook.traffic.knob.InbandTelemetryBweEstimate;
import com.facebook.user.model.User;
import com.google.common.collect.ImmutableList;
import com.mapbox.mapboxsdk.C0424R;
import java.util.Iterator;
import java.util.Set;

/* loaded from: classes7.dex */
public final class GPf {
    public FbUserSession A00;
    public C273418w A01;
    public C273418w A02;
    public InterfaceC36423HSd A03;

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:6:0x003e  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0050  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final ThreadKey A00(C2TI c2ti, FbUserSession fbUserSession, GPf gPf, Integer num, long j, long j2, boolean z) {
        C2M9 c2m9;
        switch (c2ti.ordinal()) {
            case 1:
                return ThreadKey.A0K(j, AbstractC76803hP.A01(fbUserSession));
            case 2:
            case 3:
            case 4:
            case 9:
            case 24:
            case 27:
            case 29:
            case 32:
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogo /* 33 */:
            case 34:
            default:
                C33886Fxb c33886Fxb = (C33886Fxb) C273418w.A0D(gPf.A01);
                String strA03 = C24750yX.A03(c2ti);
                C18960nH.A0E("QuickPerformanceLogger", AbstractC10760Rg.A0Z("Unknown threadType: ", strA03));
                C0M4 c0m4 = c33886Fxb.A00.A00;
                C18N.A0W(c0m4).markerStart(282145108, 0);
                C18N.A0W(c0m4).markerAnnotate(282145108, 0, "thread_type", strA03);
                C18N.A0W(c0m4).markerAnnotate(282145108, 0, "result_type", num != null ? num.intValue() : -99);
                C18N.A0W(c0m4).markerEnd(282145108, 0, (short) 2);
                return null;
            case 5:
            case 6:
                return ThreadKey.A04(j);
            case 7:
            case 8:
            case 11:
            case 12:
            case 13:
            case 14:
            case 15:
                return ThreadKey.A05(j);
            case 10:
            case 23:
                return ThreadKey.A09(j);
            case 16:
                return ThreadKey.A06(j);
            case 17:
            case 18:
                return ThreadKey.A07(j);
            case 19:
            case 20:
            case 25:
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginBottom /* 35 */:
                return ThreadKey.A0A(j);
            case 21:
            case 22:
                return ThreadKey.A08(j);
            case 26:
                return ThreadKey.A03(j);
            case 28:
                return ThreadKey.A0D(j);
            case 30:
                return ThreadKey.A0E(j);
            case 31:
                return ECI.A0P(fbUserSession, j2);
            case 36:
                if (z) {
                    c2m9 = C2M9.A01;
                    return new ThreadKey(c2m9, j, -1L, -1L, -1L, -1L, true);
                }
                C33886Fxb c33886Fxb2 = (C33886Fxb) C273418w.A0D(gPf.A01);
                String strA032 = C24750yX.A03(c2ti);
                C18960nH.A0E("QuickPerformanceLogger", AbstractC10760Rg.A0Z("Unknown threadType: ", strA032));
                C0M4 c0m42 = c33886Fxb2.A00.A00;
                C18N.A0W(c0m42).markerStart(282145108, 0);
                C18N.A0W(c0m42).markerAnnotate(282145108, 0, "thread_type", strA032);
                C18N.A0W(c0m42).markerAnnotate(282145108, 0, "result_type", num != null ? num.intValue() : -99);
                C18N.A0W(c0m42).markerEnd(282145108, 0, (short) 2);
                return null;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginRight /* 37 */:
                if (z) {
                    c2m9 = C2M9.A02;
                    return new ThreadKey(c2m9, j, -1L, -1L, -1L, -1L, true);
                }
                C33886Fxb c33886Fxb22 = (C33886Fxb) C273418w.A0D(gPf.A01);
                String strA0322 = C24750yX.A03(c2ti);
                C18960nH.A0E("QuickPerformanceLogger", AbstractC10760Rg.A0Z("Unknown threadType: ", strA0322));
                C0M4 c0m422 = c33886Fxb22.A00.A00;
                C18N.A0W(c0m422).markerStart(282145108, 0);
                C18N.A0W(c0m422).markerAnnotate(282145108, 0, "thread_type", strA0322);
                C18N.A0W(c0m422).markerAnnotate(282145108, 0, "result_type", num != null ? num.intValue() : -99);
                C18N.A0W(c0m422).markerEnd(282145108, 0, (short) 2);
                return null;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:49:0x012d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final ThreadSummary A01(ThreadKey threadKey, C31677Eqe c31677Eqe) {
        Long lA0g;
        C2MQ c2mq = new C2MQ();
        c2mq.A0i = threadKey;
        c2mq.A0c = EnumC28011By.A0M;
        Set setA18 = ECG.A18(new C2TI[]{C2TI.A02, C2TI.A08, C2TI.A04, C2TI.A0A, C2TI.A0D, C2TI.A0F, C2TI.A0H});
        C31328Ekn c31328EknA0w = c31677Eqe.A0w();
        c2mq.A2W = AbstractC12100Xa.A15(setA18, c31328EknA0w != null ? c31328EknA0w.A0h(C2TI.A0W, 1931046991) : null);
        C31328Ekn c31328EknA0w2 = c31677Eqe.A0w();
        if (c31328EknA0w2 != null) {
            c2mq.A1s = c31328EknA0w2.A0t(1615086568);
            c2mq.A1k = c31328EknA0w2.A0t(1116694660);
            String strA0t = c31328EknA0w2.A0t(-1819551619);
            c2mq.A1Y = strA0t != null ? AbstractC18180ln.A0g(strA0t) : null;
            c2mq.A1M = AbstractC22355AkG.A0n(c31328EknA0w2, 1565553213);
            ImmutableList.Builder builder = ImmutableList.builder();
            String strA0t2 = c31328EknA0w2.A0t(1782139044);
            if (strA0t2 != null && strA0t2.length() > 0) {
                try {
                    Uri uriA04 = C0C4.A04(strA0t2);
                    if (uriA04 != null) {
                        builder.add((Object) uriA04);
                    }
                } catch (SecurityException | UnsupportedOperationException unused) {
                }
            }
            String strA0t3 = c31328EknA0w2.A0t(1855301593);
            if (strA0t3 != null && strA0t3.length() > 0) {
                try {
                    Uri uriA042 = C0C4.A04(strA0t3);
                    if (uriA042 != null) {
                        builder.add((Object) uriA042);
                    }
                } catch (SecurityException | UnsupportedOperationException unused2) {
                }
            }
            ImmutableList immutableListBuild = builder.build();
            if (!immutableListBuild.isEmpty()) {
                if (immutableListBuild.size() == 1) {
                    c2mq.A0S = (Uri) immutableListBuild.get(0);
                } else if (threadKey.A1L() || threadKey.A1P()) {
                    c2mq.A1A = builder.build();
                } else if (threadKey.A11()) {
                    c2mq.A16 = builder.build();
                }
            }
        }
        C31329Eko c31329EkoA0x = c31677Eqe.A0x();
        if (c31329EkoA0x != null) {
            String strA0t4 = c31329EkoA0x.A0t(841606060);
            if (strA0t4 != null) {
                ImmutableList.Builder builder2 = ImmutableList.builder();
                String[] strArrSplit = TextUtils.split(strA0t4, InbandTelemetryBweEstimate.COMPACT_DEBUG_STR_DELIMITER_LEVEL_1);
                C24750yX.A0C(strArrSplit);
                Iterator it = AbstractC061004r.A0G(strArrSplit).iterator();
                while (it.hasNext()) {
                    String strA0h = AnonymousClass001.A0h(it);
                    C2ME c2me = new C2ME();
                    AbstractC40221pF abstractC40221pF = ParticipantInfo.A0R;
                    C1CS c1cs = C1CS.A05;
                    C79113lz c79113lzA0l = ECF.A0l();
                    c79113lzA0l.A0C = c1cs;
                    c79113lzA0l.A0A = C18N.A0a(strA0h);
                    c79113lzA0l.A08 = C1CR.A03;
                    builder2.add((Object) ECI.A0Q(c79113lzA0l, c2me));
                }
                ImmutableList immutableListA0c = builder2.build();
                if (immutableListA0c == null) {
                    immutableListA0c = C18N.A0c();
                }
                c2mq.A1B = immutableListA0c;
                c2mq.A2L = c31329EkoA0x.getBooleanValue(-245399544);
            }
        }
        HT4 ht4A0J = C18N.A0J(c31677Eqe, C31327Ekm.class, -466096608, -1336792443);
        if (ht4A0J != null) {
            C31328Ekn c31328EknA0w3 = c31677Eqe.A0w();
            if (c31328EknA0w3 != null && c31328EknA0w3.getIntValue(-537064932) == 17) {
                c2mq.A0c = EnumC28011By.A0F;
            }
            String strA0t5 = ht4A0J.A0t(-1679569615);
            c2mq.A06 = (strA0t5 == null || (lA0g = AbstractC18180ln.A0g(strA0t5)) == null) ? -1L : lA0g.longValue();
            String strA0t6 = ht4A0J.A0t(1366420531);
            if (strA0t6 != null) {
                Uri uriA043 = null;
                try {
                    uriA043 = C0C4.A04(strA0t6);
                } catch (SecurityException | UnsupportedOperationException unused3) {
                }
                c2mq.A0R = uriA043;
            }
        }
        return ECF.A0q(c2mq);
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x00f1  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0135  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final EEv A02(C31768EsK c31768EsK, C31677Eqe c31677Eqe, GPf gPf) {
        String strA0t;
        C1CQ c1cq;
        C2LD c2ld;
        Integer num;
        C1CR c1cr;
        C31328Ekn c31328EknA0w = c31677Eqe.A0w();
        if (c31328EknA0w == null) {
            return null;
        }
        C31329Eko c31329EkoA0x = c31677Eqe.A0x();
        String strA03 = new C0C9().A03(null, c31328EknA0w.A0t(1782139044), c31328EknA0w.A0t(1855301593));
        C1CP c1cpA0g = AbstractC22352AkD.A0g();
        if ((c31329EkoA0x == null || (strA0t = c31329EkoA0x.A0t(1333068768)) == null) && (strA0t = c31328EknA0w.A0t(-1819551619)) == null) {
            strA0t = "";
        }
        c1cpA0g.A04(strA0t);
        c1cpA0g.A0v = c31328EknA0w.A0t(1615086568);
        c1cpA0g.A1X = c31328EknA0w.A0t(1116694660);
        ECI.A1S(c1cpA0g, strA03, new C56662gH().A01());
        c1cpA0g.A2M = c31328EknA0w.getBooleanValue(1565553213);
        EnumC121675o9 enumC121675o9 = (EnumC121675o9) c31328EknA0w.A0h(EnumC121675o9.UNSET_OR_UNRECOGNIZED_ENUM_VALUE, -617021961);
        if (enumC121675o9 != null) {
            int iOrdinal = enumC121675o9.ordinal();
            c1cq = iOrdinal != 1 ? iOrdinal != 3 ? iOrdinal != 4 ? iOrdinal != 5 ? iOrdinal != 2 ? C1CQ.UNKNOWN : C1CQ.CANNOT_REQUEST : C1CQ.OUTGOING_REQUEST : C1CQ.INCOMING_REQUEST : C1CQ.CAN_REQUEST : C1CQ.ARE_FRIENDS;
        } else {
            c1cq = C1CQ.UNKNOWN;
        }
        c1cpA0g.A0X = c1cq;
        C8N1 c8n1 = (C8N1) c31328EknA0w.A0h(C8N1.UNSET_OR_UNRECOGNIZED_ENUM_VALUE, 850307290);
        if (c8n1 != null) {
            switch (c8n1.ordinal()) {
                case 5:
                    c2ld = C2LD.A05;
                    break;
                case 6:
                    c2ld = C2LD.A06;
                    break;
                case 7:
                    c2ld = C2LD.A07;
                    break;
                case 8:
                case 10:
                case 16:
                case 18:
                case 19:
                case 21:
                case 22:
                case 23:
                default:
                    c2ld = C2LD.A0L;
                    break;
                case 9:
                    c2ld = C2LD.A09;
                    break;
                case 11:
                    c2ld = C2LD.A0B;
                    break;
                case 12:
                    c2ld = C2LD.A0C;
                    break;
                case 13:
                    c2ld = C2LD.A0D;
                    break;
                case 14:
                    c2ld = C2LD.A0E;
                    break;
                case 15:
                    c2ld = C2LD.A0F;
                    break;
                case 17:
                    c2ld = C2LD.A0H;
                    break;
                case 20:
                    c2ld = C2LD.A0I;
                    break;
                case 24:
                    c2ld = C2LD.A0K;
                    break;
            }
        } else {
            c2ld = C2LD.A0L;
        }
        c1cpA0g.A0Z = c2ld;
        EnumC32489FMh enumC32489FMh = EnumC32489FMh.UNSET_OR_UNRECOGNIZED_ENUM_VALUE;
        c1cpA0g.A1q = C18O.A1W(c31328EknA0w.A0h(enumC32489FMh, -611806518), EnumC32489FMh.FULLY_BLOCKED);
        c1cpA0g.A2A = C18O.A1W(c31328EknA0w.A0h(enumC32489FMh, -611806518), EnumC32489FMh.MESSAGE_BLOCKED);
        c1cpA0g.A2M = c31328EknA0w.getBooleanValue(1565553213);
        c1cpA0g.A1f = c31328EknA0w.getBooleanValue(908917545);
        C273418w.A0G(gPf.A02);
        if (C18N.A1X(C1CO.A05(gPf.A00), 72342084082999520L)) {
            if (c31329EkoA0x != null) {
                boolean z = c31329EkoA0x.getBooleanValue(2096230855);
                c1cpA0g.A1w = z;
                c1cpA0g.A1i = c31329EkoA0x != null && c31329EkoA0x.getBooleanValue(-245399544);
            }
        }
        int intValue = c31328EknA0w.getIntValue(-537064932);
        if (intValue == 1) {
            num = C0RG.A01;
        } else {
            if (intValue != 2) {
                if (intValue == 4) {
                    c1cpA0g.A1W = "page";
                    c1cr = C1CR.A08;
                    c1cpA0g.A0P = c1cr;
                    User userA11 = ECF.A11(c1cpA0g);
                    C30246EEu c30246EEuA03 = C30246EEu.A03(null, ClientDataSourceIdentifier.A07, ECF.A0t(userA11), userA11);
                    if (c31768EsK != null) {
                    }
                    return EEv.A00(gPf.A03, null, c30246EEuA03);
                }
                if (intValue == 16) {
                    c1cpA0g.A1W = "user";
                    c1cpA0g.A0P = C1CR.A03;
                    c1cpA0g.A20 = true;
                } else if (intValue == 23) {
                    c1cpA0g.A1W = "user";
                    c1cpA0g.A0P = C1CR.A03;
                    c1cpA0g.A20 = true;
                    c1cpA0g.A21 = true;
                }
                User userA112 = ECF.A11(c1cpA0g);
                C30246EEu c30246EEuA032 = C30246EEu.A03(null, ClientDataSourceIdentifier.A07, ECF.A0t(userA112), userA112);
                if (c31768EsK != null) {
                    c30246EEuA032.A01 = c31768EsK;
                }
                return EEv.A00(gPf.A03, null, c30246EEuA032);
            }
            num = C0RG.A0N;
        }
        c1cpA0g.A03(num);
        c1cpA0g.A1W = "user";
        c1cr = C1CR.A03;
        c1cpA0g.A0P = c1cr;
        User userA1122 = ECF.A11(c1cpA0g);
        C30246EEu c30246EEuA0322 = C30246EEu.A03(null, ClientDataSourceIdentifier.A07, ECF.A0t(userA1122), userA1122);
        if (c31768EsK != null) {
        }
        return EEv.A00(gPf.A03, null, c30246EEuA0322);
    }
}
