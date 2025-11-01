package p000X;

import com.facebook.cameracore.ardelivery.xplat.models.XplatRemoteAsset;
import com.facebook.proxygen.TraceFieldType;
import com.facebook.quicklog.LightweightQuickPerformanceLogger;
import com.facebook.secure.strictmodedi.StrictModeDI;
import com.facebook.wearable.common.comms.hera.shared.engine.consts.ConstantsKt;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import org.json.JSONException;
import org.json.JSONObject;
import redex.C$StoreFenceHelper;

/* loaded from: classes10.dex */
public final class RVU implements Runnable {
    public static final String __redex_internal_original_name = "FOASignalStore$maybeProcessSignalEvent$2";
    public final /* synthetic */ C96224f2 A00;
    public final /* synthetic */ EnumC96304fB A01;
    public final /* synthetic */ C52832PuB A02;
    public final /* synthetic */ C52817Ptv A03;
    public final /* synthetic */ String A04;

    public RVU(C96224f2 c96224f2, EnumC96304fB enumC96304fB, C52832PuB c52832PuB, C52817Ptv c52817Ptv, String str) {
        this.A00 = c96224f2;
        this.A01 = enumC96304fB;
        this.A04 = str;
        this.A02 = c52832PuB;
        this.A03 = c52817Ptv;
    }

    /* JADX WARN: Removed duplicated region for block: B:305:0x066b  */
    /* JADX WARN: Removed duplicated region for block: B:307:0x0687  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00b2  */
    /* JADX WARN: Removed duplicated region for block: B:324:0x00d0 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00bf  */
    /* JADX WARN: Removed duplicated region for block: B:359:0x0602 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:409:0x0035 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:431:0x0035 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() throws JSONException, NumberFormatException {
        EnumC96304fB enumC96304fB;
        String strValueOf;
        double d;
        double d2;
        double d3;
        double d4;
        double d5;
        Double dValueOf;
        EnumC96304fB enumC96304fB2;
        String str;
        Long lA0h;
        Long lA0h2;
        String str2;
        C62112rg c62112rgA0A;
        C50978Ohy c50978OhyA00;
        String str3;
        C96224f2 c96224f2;
        EnumC96304fB enumC96304fB3;
        Long lValueOf;
        C56332fO c56332fO;
        Long lValueOf2;
        String str4;
        Long lA0h3;
        Long lA0h4;
        C96224f2 c96224f22 = this.A00;
        EnumC96304fB enumC96304fB4 = this.A01;
        String str5 = this.A04;
        C52617PqO c52617PqO = new C52617PqO();
        c52617PqO.A00 = c96224f22;
        c52617PqO.A01 = enumC96304fB4;
        c52617PqO.A02 = str5;
        UUID uuidRandomUUID = UUID.randomUUID();
        C24750yX.A0C(uuidRandomUUID);
        c52617PqO.A03 = uuidRandomUUID;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        List<C52488PoF> list = this.A02.A06;
        if (list == null) {
            C24750yX.A0O("signalHandlers");
            throw C0RU.createAndThrow();
        }
        for (C52488PoF c52488PoF : list) {
            if (c52488PoF.A00.A01(c52617PqO)) {
                Map map = c52488PoF.A01;
                Object obj = map.get(c96224f22);
                Object obj2 = obj;
                if (obj == null) {
                    QI2 qi2A00 = c52488PoF.A00.A00(c96224f22);
                    map.put(c96224f22, qi2A00);
                    obj2 = qi2A00;
                }
                QI2 qi2 = (QI2) obj2;
                C52817Ptv c52817Ptv = this.A03;
                if (qi2 instanceof Pav) {
                    C24750yX.A0I(c52617PqO, c52817Ptv);
                    enumC96304fB = c52617PqO.A01;
                    strValueOf = c52617PqO.A02;
                } else if (qi2 instanceof Pay) {
                    Pay pay = (Pay) qi2;
                    C24750yX.A0G(c52817Ptv, 1);
                    int i = pay.A00 + 1;
                    pay.A00 = i;
                    enumC96304fB = EnumC96304fB.A0o;
                    strValueOf = String.valueOf(i);
                } else if (qi2 instanceof Pb3) {
                    Pb3 pb3 = (Pb3) qi2;
                    boolean zA0Q = C24750yX.A0Q(0, c52617PqO, c52817Ptv);
                    double dA00 = AbstractC36437HSs.A00(System.currentTimeMillis());
                    EnumC96304fB enumC96304fB5 = c52617PqO.A01;
                    if (enumC96304fB5 == EnumC96304fB.A0d) {
                        pb3.A04 = false;
                        double d6 = pb3.A01;
                        if (d6 > 0.0d) {
                            d2 = dA00 - d6;
                            pb3.A01 = 0.0d;
                        } else {
                            d2 = 0.0d;
                        }
                        d3 = 0.0d;
                        d4 = 0.0d;
                        if (d2 > 0.0d) {
                            c52817Ptv.A01(EnumC96304fB.A0W, String.valueOf(d2));
                        }
                        if (d3 > 0.0d) {
                            c52817Ptv.A01(EnumC96304fB.A0c, String.valueOf(d3));
                        }
                        if (C18P.A1Z(QWY.A03) && d4 > 0.0d) {
                            enumC96304fB = EnumC96304fB.A0b;
                            strValueOf = String.valueOf(d4);
                        }
                    } else {
                        if (enumC96304fB5 == EnumC96304fB.A0h) {
                            pb3.A04 = zA0Q;
                            if (pb3.A06) {
                                pb3.A01 = dA00;
                            }
                        } else if (enumC96304fB5 == EnumC96304fB.A0a) {
                            String str6 = c52617PqO.A02;
                            if (C24750yX.areEqual(str6, ConstantsKt.CAMERA_ID_BACK) && !pb3.A05) {
                                pb3.A05 = zA0Q;
                                pb3.A00 = dA00;
                                if (pb3.A06) {
                                    pb3.A02 = dA00;
                                }
                            }
                            if (C24750yX.areEqual(str6, ConstantsKt.CAMERA_ID_FRONT) && pb3.A05) {
                                pb3.A05 = false;
                                d4 = dA00 - pb3.A00;
                                double d7 = pb3.A02;
                                if (d7 > 0.0d) {
                                    pb3.A02 = 0.0d;
                                    d3 = dA00 - d7;
                                    if (d3 > 0.0d) {
                                    }
                                }
                                if (C18P.A1Z(QWY.A03)) {
                                }
                            }
                        } else {
                            C24750yX.A0G(enumC96304fB5, 0);
                            if (enumC96304fB5 == EnumC96304fB.A0f || enumC96304fB5 == EnumC96304fB.A0Z) {
                                pb3.A06 = zA0Q;
                                pb3.A03 = dA00;
                                if (pb3.A04) {
                                    pb3.A01 = dA00;
                                }
                                if (pb3.A05) {
                                    pb3.A02 = dA00;
                                }
                            } else {
                                if (AbstractC156497Vj.A00(enumC96304fB5)) {
                                    pb3.A06 = false;
                                    double d8 = pb3.A03;
                                    if (d8 > 0.0d) {
                                        pb3.A03 = 0.0d;
                                        c52817Ptv.A01(EnumC96304fB.A0j, String.valueOf(dA00 - d8));
                                    }
                                    double d9 = pb3.A01;
                                    if (d9 > 0.0d) {
                                        d = dA00 - d9;
                                        pb3.A01 = 0.0d;
                                    } else {
                                        d = 0.0d;
                                    }
                                    double d10 = pb3.A02;
                                    if (d10 > 0.0d) {
                                        d3 = dA00 - d10;
                                        pb3.A02 = 0.0d;
                                        d4 = 0.0d;
                                        d2 = d;
                                        if (d2 > 0.0d) {
                                        }
                                        if (d3 > 0.0d) {
                                        }
                                        if (C18P.A1Z(QWY.A03)) {
                                        }
                                    } else {
                                        d2 = d;
                                    }
                                }
                                d3 = 0.0d;
                                d4 = 0.0d;
                                if (d2 > 0.0d) {
                                }
                                if (d3 > 0.0d) {
                                }
                                if (C18P.A1Z(QWY.A03)) {
                                }
                            }
                        }
                        d2 = 0.0d;
                        d3 = 0.0d;
                        d4 = 0.0d;
                        if (d2 > 0.0d) {
                        }
                        if (d3 > 0.0d) {
                        }
                        if (C18P.A1Z(QWY.A03)) {
                        }
                    }
                } else if (qi2 instanceof Pb1) {
                    Pb1 pb1 = (Pb1) qi2;
                    boolean zA0Q2 = C24750yX.A0Q(0, c52617PqO, c52817Ptv);
                    EnumC96304fB enumC96304fB6 = c52617PqO.A01;
                    if (enumC96304fB6 == EnumC96304fB.A0p) {
                        List listA0w = C18O.A0w(c52617PqO.A02, ".", 0);
                        if (listA0w.size() >= 3) {
                            String strA0w = C18N.A0w(listA0w, 0);
                            String strA0w2 = C18N.A0w(listA0w, zA0Q2 ? 1 : 0);
                            String strA0w3 = C18N.A0w(listA0w, 2);
                            c56332fO = new C56332fO(C18O.A0A(C273418w.A03(pb1.A00), "news_feed_photo_zoom_falco_event"), 178);
                            if (C0JZ.A00(c56332fO)) {
                                c56332fO.A0C(AbstractC44809L6o.A00(110), strA0w3);
                                c56332fO.A0B("photo_id", C18O.A0c(strA0w2));
                                c56332fO.A0B("vsid", C18O.A0c(pb1.A01.A01));
                                c56332fO.A0C("zoom_type", strA0w);
                                String str7 = pb1.A03;
                                lValueOf2 = Long.valueOf(str7 != null ? Long.parseLong(str7) : 0L);
                                str4 = "qid";
                                c56332fO.A0B(str4, lValueOf2);
                                c56332fO.Beo();
                            }
                        }
                    } else if (enumC96304fB6 == EnumC96304fB.A0m) {
                        pb1.A03 = c52617PqO.A02;
                    } else if (enumC96304fB6 == EnumC96304fB.A0l) {
                        pb1.A02 = c52617PqO.A02;
                    } else if (enumC96304fB6 == EnumC96304fB.A0k) {
                        c56332fO = new C56332fO(C18O.A0A(C273418w.A03(pb1.A00), "fb_feed_sigmate"), 53);
                        long jA0A = AbstractC93754aD.A0A(AbstractC18180ln.A0g(c52617PqO.A02));
                        long jA0A2 = AbstractC93754aD.A0A(AbstractC18180ln.A0g(pb1.A01.A01));
                        String str8 = pb1.A03;
                        long jLongValue = (str8 == null || (lA0h4 = AbstractC18180ln.A0h(str8, 10)) == null) ? 0L : lA0h4.longValue();
                        String strA00 = c52817Ptv.A00(new C96224f2(C0RG.A0u, pb1.A02), EnumC96304fB.A0o);
                        if (strA00 != null && (lA0h3 = AbstractC18180ln.A0h(strA00, 10)) != null) {
                            jLongValue = lA0h3.longValue();
                        }
                        if (C0JZ.A00(c56332fO)) {
                            c56332fO.A0B("qid", Long.valueOf(jLongValue));
                            c56332fO.A0B("vsid", Long.valueOf(jA0A2));
                            c56332fO.A0B(TraceFieldType.VideoId, Long.valueOf(jA0A));
                            lValueOf2 = Long.valueOf(jLongValue);
                            str4 = "view_more_replies_click_count";
                            c56332fO.A0B(str4, lValueOf2);
                            c56332fO.Beo();
                        }
                    }
                } else if (qi2 instanceof C52122Pau) {
                    C24750yX.A0I(c52617PqO, c52817Ptv);
                    d4 = Double.parseDouble(c52617PqO.A02) / 1000.0d;
                    if (d4 > 0.2d) {
                        enumC96304fB = EnumC96304fB.A0C;
                        strValueOf = String.valueOf(d4);
                    }
                } else if (qi2 instanceof C7MW) {
                    C7MW c7mw = (C7MW) qi2;
                    C24750yX.A0I(c52617PqO, c52817Ptv);
                    String str9 = c52617PqO.A02;
                    int iOrdinal = c52617PqO.A01.ordinal();
                    if (iOrdinal == 25 || iOrdinal == 26 || iOrdinal == 27) {
                        c7mw.A01.add(str9);
                    } else if (iOrdinal == 28) {
                        c7mw.A00.A02 = str9;
                    }
                    c7mw.A00.A00 = String.valueOf(System.currentTimeMillis());
                    List list2 = c7mw.A01;
                    if (!list2.isEmpty()) {
                        C157277Ze c157277Ze = c7mw.A00;
                        if (c157277Ze.A02 != null && c157277Ze.A00 != null) {
                            Iterator it = list2.iterator();
                            while (it.hasNext()) {
                                c157277Ze.A01 = AnonymousClass001.A0h(it);
                                try {
                                    JSONObject jSONObjectA15 = AnonymousClass001.A15();
                                    jSONObjectA15.put("signal_type", c157277Ze.A01);
                                    jSONObjectA15.put(TraceFieldType.VideoId, c157277Ze.A02);
                                    jSONObjectA15.put("event_start_time", c157277Ze.A00);
                                    c52817Ptv.A01(EnumC96304fB.A0L, C24750yX.A03(jSONObjectA15));
                                } catch (Exception unused) {
                                }
                            }
                            list2.clear();
                        }
                    }
                } else if (qi2 instanceof Pb2) {
                    Pb2 pb2 = (Pb2) qi2;
                    boolean zA0Q3 = C24750yX.A0Q(0, c52617PqO, c52817Ptv);
                    EnumC96304fB enumC96304fB7 = c52617PqO.A01;
                    if (enumC96304fB7 == EnumC96304fB.A0F) {
                        pb2.A04 = c52617PqO.A02;
                    } else if (enumC96304fB7 == EnumC96304fB.A0Q) {
                        double d11 = Double.parseDouble(c52617PqO.A02);
                        pb2.A03 = d11 == 0.0d ? C0RG.A01 : d11 >= ((QI2) pb2).A00.A00 ? C0RG.A00 : C0RG.A0C;
                        long jNow = pb2.A02.now();
                        if (d11 > 0.0d) {
                            pb2.A05.add(C18N.A17(Long.valueOf(jNow), Double.valueOf(d11)));
                        }
                        List<C03R> list3 = pb2.A05;
                        if (list3.size() > 500) {
                            list3.remove(0);
                        }
                        if (!list3.isEmpty()) {
                            long jNow2 = pb2.A02.now();
                            double d12 = 0.0d;
                            double d13 = 0.0d;
                            for (C03R c03r : list3) {
                                long jA07 = AnonymousClass001.A07(c03r.first);
                                double dA01 = AbstractC50863Ofy.A01(c03r.second);
                                double dExp = Math.exp(-Math.pow(AbstractC36437HSs.A00(jNow2 - jA07) / 300.0d, 0.5d));
                                d13 += dA01 * dExp;
                                d12 += dExp;
                            }
                            if (d12 > 0.0d && d13 > 0.0d && (dValueOf = Double.valueOf((d5 = d13 / d12))) != null && d5 > 0.0d) {
                                c52817Ptv.A01(EnumC96304fB.A0R, dValueOf.toString());
                            }
                        }
                        long j = pb2.A01;
                        long j2 = jNow - j;
                        if (j2 > 500) {
                            long j3 = j - pb2.A00;
                            if (pb2.A06) {
                                double d14 = j3;
                                C96274f8 c96274f8 = ((QI2) pb2).A00;
                                if (d14 >= c96274f8.A01 && j2 > c96274f8.A02) {
                                    c52817Ptv.A01(EnumC96304fB.A0T, pb2.A04);
                                }
                            }
                            pb2.A06 = false;
                            pb2.A00 = 0L;
                        } else if (!pb2.A06) {
                            pb2.A00 = j;
                            pb2.A06 = zA0Q3;
                        }
                        pb2.A01 = jNow;
                        enumC96304fB = EnumC96304fB.A0S;
                        switch (pb2.A03.intValue()) {
                            case 1:
                                strValueOf = "idle";
                                break;
                            case 2:
                                strValueOf = "normal";
                                break;
                            default:
                                strValueOf = "fast";
                                break;
                        }
                    }
                } else if (qi2 instanceof Pb0) {
                    Pb0 pb0 = (Pb0) qi2;
                    LightweightQuickPerformanceLogger lightweightQuickPerformanceLogger = pb0.A01;
                    int i2 = pb0.A00;
                    lightweightQuickPerformanceLogger.markerStart(203489281, i2);
                    lightweightQuickPerformanceLogger.markerAnnotate(203489281, i2, TraceFieldType.AdhocEventName, c52617PqO.A01.name());
                    lightweightQuickPerformanceLogger.markerAnnotate(203489281, i2, "value", c52617PqO.A02);
                    C96224f2 c96224f23 = ((QI2) pb0).A01;
                    lightweightQuickPerformanceLogger.markerAnnotate(203489281, i2, "context_name", QAU.A00(c96224f23.A00));
                    lightweightQuickPerformanceLogger.markerAnnotate(203489281, i2, AbstractC76793hO.A00(26), c96224f23.A01);
                    lightweightQuickPerformanceLogger.markerEnd(203489281, i2, (short) 2);
                } else if (qi2 instanceof AnonymousClass382) {
                    AnonymousClass382 anonymousClass382 = (AnonymousClass382) qi2;
                    C24750yX.A0G(c52817Ptv, 1);
                    if (!anonymousClass382.A01) {
                        EnumC96304fB enumC96304fB8 = c52617PqO.A01;
                        int iOrdinal2 = enumC96304fB8.ordinal();
                        if (iOrdinal2 == 38) {
                            Integer numA0e = AbstractC18180ln.A0e(c52617PqO.A02);
                            if (numA0e != null && numA0e.intValue() > 0 && anonymousClass382.A00) {
                                enumC96304fB2 = EnumC96304fB.A0E;
                                str = "newsfeed";
                                c52817Ptv.A01(enumC96304fB2, AnonymousClass382.A00(str));
                            }
                        } else if (iOrdinal2 == 41) {
                            String strA002 = AnonymousClass382.A00(c52617PqO.A02);
                            if (!C24750yX.areEqual(strA002, "-1")) {
                                c52817Ptv.A01(EnumC96304fB.A0E, strA002);
                            }
                        } else if (iOrdinal2 == 33) {
                            if (enumC96304fB8 == EnumC96304fB.A04) {
                                String str10 = c52617PqO.A02;
                                C24750yX.A0G(str10, 0);
                                if (AbstractC18180ln.A0h(str10, 10) != null) {
                                    anonymousClass382.A00 = true;
                                }
                            }
                            enumC96304fB2 = EnumC96304fB.A0E;
                            str = "exit";
                            c52817Ptv.A01(enumC96304fB2, AnonymousClass382.A00(str));
                        }
                        anonymousClass382.A01 = true;
                    }
                } else if (qi2 instanceof Paz) {
                    Paz paz = (Paz) qi2;
                    boolean zA0Q4 = C24750yX.A0Q(0, c52617PqO, c52817Ptv);
                    if (c52617PqO.A01 == EnumC96304fB.A04) {
                        String str11 = c52617PqO.A02;
                        C24750yX.A0G(str11, 0);
                        if (AbstractC18180ln.A0h(str11, 10) != null) {
                            continue;
                        }
                    }
                    String strA003 = c52817Ptv.A00(C96224f2.A02, EnumC96304fB.A0J);
                    if (strA003 != null && !strA003.equals("")) {
                        try {
                            List listA0N = AbstractC18130li.A0N(strA003, new String[]{"||"}, 0);
                            C50978Ohy c50978OhyA002 = QAT.A00(C18N.A0w(listA0N, 0));
                            if (c50978OhyA002 == null) {
                                throw AnonymousClass001.A0O();
                            }
                            Long lA0c = C24750yX.areEqual(listA0N.get(zA0Q4 ? 1 : 0), StrictModeDI.empty) ? null : C18O.A0c(C18N.A0w(listA0N, zA0Q4 ? 1 : 0));
                            String str12 = c50978OhyA002.A01;
                            if (str12 != null) {
                                if (C273418w.A01(paz.A01) - (lA0c != null ? lA0c.longValue() : C273418w.A01(paz.A01)) <= 10000) {
                                    lA0h = AbstractC18180ln.A0h(str12, 10);
                                    String str13 = c50978OhyA002.A02;
                                    lA0h2 = str13 != null ? AbstractC18180ln.A0h(str13, 10) : null;
                                    str2 = c50978OhyA002.A00 != null ? "video" : null;
                                    if (lA0h != null) {
                                        c62112rgA0A = C18O.A0A(C273418w.A03(paz.A00), "vi_sigmate_ads_minimized_with_ad_in_view");
                                        if (!c62112rgA0A.isSampled()) {
                                            c62112rgA0A.A6X("ad_id", lA0h);
                                            c62112rgA0A.A6X("media_id", lA0h2);
                                            c62112rgA0A.A7f("media_type", str2);
                                            c62112rgA0A.Beo();
                                        }
                                    }
                                }
                            }
                        } catch (Exception e) {
                            C18960nH.A0H("FOAFeedItem", "Error parsing FOAFeedItem", e);
                        }
                    }
                } else if (qi2 instanceof Pax) {
                    Pax pax = (Pax) qi2;
                    C24750yX.A0G(c52817Ptv, 1);
                    String strA004 = c52817Ptv.A00(C96224f2.A02, EnumC96304fB.A03);
                    if (strA004 != null && (c50978OhyA00 = QAT.A00(strA004)) != null && (str3 = c50978OhyA00.A01) != null) {
                        lA0h = AbstractC18180ln.A0h(str3, 10);
                        String str14 = c50978OhyA00.A02;
                        lA0h2 = str14 != null ? AbstractC18180ln.A0h(str14, 10) : null;
                        str2 = c50978OhyA00.A00 != null ? "video" : XplatRemoteAsset.UNKNOWN;
                        c62112rgA0A = C18O.A0A(C273418w.A03(pax.A00), "vipre_sigmate_ads_screenshot");
                        if (lA0h != null && lA0h2 != null) {
                            if (!c62112rgA0A.isSampled()) {
                            }
                        }
                    }
                } else {
                    Paw paw = (Paw) qi2;
                    boolean zA0Q5 = C24750yX.A0Q(0, c52617PqO, c52817Ptv);
                    String str15 = paw.A01.A01;
                    C50978Ohy c50978OhyA003 = QAT.A00(str15);
                    if (c50978OhyA003 != null) {
                        EnumC96304fB enumC96304fB9 = c52617PqO.A01;
                        C24750yX.A0G(enumC96304fB9, 0);
                        if (enumC96304fB9 == EnumC96304fB.A0f || enumC96304fB9 == EnumC96304fB.A0Z) {
                            EnumC96304fB enumC96304fB10 = EnumC96304fB.A03;
                            c96224f2 = C96224f2.A02;
                            C24750yX.A0G(c96224f2, zA0Q5 ? 1 : 0);
                            c52817Ptv.A01.A00(c96224f2, enumC96304fB10, str15);
                            enumC96304fB3 = EnumC96304fB.A0J;
                            lValueOf = null;
                            StringBuilder sbA0k = AnonymousClass001.A0k();
                            sbA0k.append(AbstractC10760Rg.A0o(c50978OhyA003.A02, c50978OhyA003.A01, c50978OhyA003.A00 == null ? "VIDEO" : StrictModeDI.empty, '|', '|'));
                            String strA0Z = AnonymousClass001.A0Z(lValueOf, "||", sbA0k);
                            C24750yX.A0G(strA0Z, 2);
                            c52817Ptv.A01.A00(c96224f2, enumC96304fB3, strA0Z);
                        } else if (AbstractC156497Vj.A00(enumC96304fB9)) {
                            EnumC96304fB enumC96304fB11 = EnumC96304fB.A03;
                            c96224f2 = C96224f2.A02;
                            C24750yX.A0G(c96224f2, zA0Q5 ? 1 : 0);
                            c52817Ptv.A01.A00(c96224f2, enumC96304fB11, "");
                            enumC96304fB3 = EnumC96304fB.A0J;
                            lValueOf = Long.valueOf(C273418w.A01(paw.A00));
                            StringBuilder sbA0k2 = AnonymousClass001.A0k();
                            sbA0k2.append(AbstractC10760Rg.A0o(c50978OhyA003.A02, c50978OhyA003.A01, c50978OhyA003.A00 == null ? "VIDEO" : StrictModeDI.empty, '|', '|'));
                            String strA0Z2 = AnonymousClass001.A0Z(lValueOf, "||", sbA0k2);
                            C24750yX.A0G(strA0Z2, 2);
                            c52817Ptv.A01.A00(c96224f2, enumC96304fB3, strA0Z2);
                        }
                    }
                }
                c52817Ptv.A01(enumC96304fB, strValueOf);
            }
        }
    }
}
