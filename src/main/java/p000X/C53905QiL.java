package p000X;

import android.util.Pair;
import com.facebook.videolite.transcoder.base.composition.MediaEffect;
import java.io.File;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.concurrent.TimeUnit;
import org.json.JSONArray;
import redex.C$StoreFenceHelper;

/* renamed from: X.QiL, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C53905QiL {
    public static final double A00(C53778Qax c53778Qax, float f) {
        Iterator it = c53778Qax.A07.iterator();
        float f2 = 1.0f;
        while (it.hasNext()) {
            MediaEffect mediaEffectA00 = C53906QiN.A00(it);
            if (mediaEffectA00 instanceof P6T) {
                f2 = ((P6T) mediaEffectA00).A00;
            }
        }
        return f2 * f;
    }

    public static final float A01(C54044Qmv c54044Qmv) {
        List<C53906QiN> listA14 = AbstractC50863Ofy.A14(PfR.A02, c54044Qmv.A00);
        float f = 1.0f;
        if (listA14 != null) {
            for (C53906QiN c53906QiN : listA14) {
                if ((c53906QiN != null ? c53906QiN.A01 : null) instanceof P6T) {
                    MediaEffect mediaEffect = c53906QiN.A01;
                    C24750yX.A0K(mediaEffect, "null cannot be cast to non-null type com.facebook.videolite.transcoder.base.composition.effects.audio.VolumeEffect");
                    f = ((P6T) mediaEffect).A00;
                }
            }
        }
        return f;
    }

    public final void A02(C52702Pru c52702Pru, String str) throws C52293Pk7 {
        C51846P6d c51846P6d;
        C53778Qax c53778Qax;
        C52891PvD c52891PvD;
        C51764P1g c51764P1g;
        boolean zA0Q = C24750yX.A0Q(0, str, c52702Pru);
        QSS qss = c52702Pru.A02;
        if (qss.A0D()) {
            C53540QNf c53540QNf = c52702Pru.A01;
            if (c53540QNf != null) {
                c53540QNf.A00 = c53540QNf.A01.now();
                C53540QNf.A00(c53540QNf, "media_upload_media_accuracy_spec_validation_started");
            }
            try {
                Pair pairA01 = QC0.A00.A01(c52702Pru.A05, str);
                if (c52702Pru.A04 == null) {
                    throw AnonymousClass001.A0P("Required value was null.");
                }
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                Object obj = pairA01.first;
                if (obj == null) {
                    throw AnonymousClass001.A0P("Required value was null.");
                }
                C54044Qmv c54044Qmv = (C54044Qmv) obj;
                Object obj2 = pairA01.second;
                if (obj2 == null) {
                    throw AnonymousClass001.A0P("Required value was null.");
                }
                C53733QZw c53733QZw = (C53733QZw) obj2;
                C54044Qmv c54044Qmv2 = c52702Pru.A06;
                if (c54044Qmv2 == null) {
                    throw AnonymousClass001.A0P("Required value was null.");
                }
                C53733QZw c53733QZw2 = c52702Pru.A03;
                if (c53733QZw2 == null) {
                    throw AnonymousClass001.A0P("Required value was null.");
                }
                C24750yX.A0G(c54044Qmv, 0);
                C24750yX.A0G(c53733QZw, zA0Q ? 1 : 0);
                QJ3 qj3 = new QJ3();
                PfR pfR = PfR.A05;
                HashMap map = c53733QZw.A0K;
                long jA04 = AbstractC54082QoB.A04(pfR, c54044Qmv, map != null ? (HashMap) map.get(pfR) : null);
                HashMap map2 = c53733QZw2.A0K;
                long jA042 = AbstractC54082QoB.A04(pfR, c54044Qmv2, map2 != null ? (HashMap) map2.get(pfR) : null);
                if (jA04 == Long.MIN_VALUE || jA042 == Long.MIN_VALUE || jA04 != jA042) {
                    TimeUnit timeUnit = TimeUnit.MICROSECONDS;
                    String strA0w = AbstractC10760Rg.A0w("Upload spec duration ", "ms does not match preview spec duration ", "ms", timeUnit.toMillis(jA042), timeUnit.toMillis(jA04));
                    C24750yX.A0G(strA0w, zA0Q ? 1 : 0);
                    P6Z p6z = new P6Z(strA0w);
                    p6z.errorType = EnumC52205Pft.A0A;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    qj3.A02.add(p6z);
                }
                HashMap mapA0E = c54044Qmv.A0E(pfR);
                HashMap mapA0E2 = c54044Qmv2.A0E(pfR);
                if (mapA0E2 != null) {
                    Iterator itA10 = AnonymousClass001.A10(mapA0E2);
                    loop0: while (itA10.hasNext()) {
                        Map.Entry entryA13 = AnonymousClass001.A13(itA10);
                        int iA0G = AbstractC50864Ofz.A0G(entryA13);
                        C53778Qax c53778Qax2 = (C53778Qax) entryA13.getValue();
                        List list = c53778Qax2.A04;
                        int size = AnonymousClass001.A0v(list).size();
                        for (int i = 0; i < size; i++) {
                            C51764P1g c51764P1g2 = AbstractC50864Ofz.A0e(list, i).A03;
                            if (mapA0E == null || (c53778Qax = (C53778Qax) AbstractC50863Ofy.A0o(mapA0E, iA0G)) == null || (c52891PvD = (C52891PvD) AbstractC12100Xa.A0a(AnonymousClass001.A0v(c53778Qax.A04), i)) == null || (c51764P1g = c52891PvD.A03) == null) {
                                c51846P6d = new C51846P6d(c51764P1g2, null, iA0G, i);
                                qj3.A02.add(c51846P6d);
                                break loop0;
                            }
                            TimeUnit timeUnit2 = TimeUnit.MILLISECONDS;
                            Long lValueOf = Long.valueOf(c51764P1g2.A02(timeUnit2));
                            if (lValueOf.longValue() == -1) {
                                lValueOf = null;
                            }
                            long jLongValue = lValueOf != null ? lValueOf.longValue() : 0L;
                            long jA02 = c51764P1g.A02(timeUnit2);
                            long j = jA02 != -1 ? jA02 : 0L;
                            long jA01 = c51764P1g2.A01(timeUnit2);
                            if (jA01 == -1) {
                                jA01 = TimeUnit.MICROSECONDS.toMillis(AbstractC54082QoB.A00(c53733QZw2, null, c53778Qax2, zA0Q));
                            }
                            long jA012 = c51764P1g.A01(timeUnit2);
                            if (jA012 == -1) {
                                jA012 = TimeUnit.MICROSECONDS.toMillis(AbstractC54082QoB.A00(c53733QZw, null, c53778Qax, zA0Q));
                            }
                            if (Math.abs(jLongValue - j) + Math.abs(jA01 - jA012) > 300) {
                                c51846P6d = new C51846P6d(c51764P1g2, c51764P1g, iA0G, i);
                                qj3.A02.add(c51846P6d);
                                break loop0;
                            }
                        }
                    }
                }
                float fA01 = A01(c54044Qmv);
                float fA012 = A01(c54044Qmv2);
                PfR pfR2 = PfR.A02;
                HashMap mapA0E3 = c54044Qmv.A0E(pfR2);
                HashMap mapA0E4 = c54044Qmv2.A0E(pfR2);
                if (mapA0E3 != null && mapA0E4 != null) {
                    Iterator itA102 = AnonymousClass001.A10(mapA0E3);
                    while (true) {
                        if (!itA102.hasNext()) {
                            break;
                        }
                        Map.Entry entryA132 = AnonymousClass001.A13(itA102);
                        int iA0G2 = AbstractC50864Ofz.A0G(entryA132);
                        boolean z = false;
                        boolean zA1O = AnonymousClass001.A1O((A00((C53778Qax) entryA132.getValue(), fA01) > 0.0d ? 1 : (A00((C53778Qax) entryA132.getValue(), fA01) == 0.0d ? 0 : -1)));
                        C53778Qax c53778Qax3 = (C53778Qax) AbstractC50863Ofy.A0o(mapA0E4, iA0G2);
                        if (c53778Qax3 != null) {
                            z = A00(c53778Qax3, fA012) == 0.0d;
                        }
                        if (zA1O != z) {
                            Boolean boolValueOf = Boolean.valueOf(zA1O);
                            Boolean boolValueOf2 = Boolean.valueOf(z);
                            StringBuilder sbA0k = AnonymousClass001.A0k();
                            sbA0k.append("Upload spec audio muted ");
                            sbA0k.append(boolValueOf2);
                            String strA0Z = AnonymousClass001.A0Z(boolValueOf, " does not match preview spec audio muted ", sbA0k);
                            C24750yX.A0G(strA0Z, 1);
                            P6Y p6y = new P6Y(strA0Z);
                            p6y.errorType = EnumC52205Pft.A0C;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            qj3.A02.add(p6y);
                            break;
                        }
                    }
                }
                QJi qJi = new QJi(qj3);
                List<AbstractC52295Pk9> list2 = qJi.A02;
                boolean z2 = false;
                for (AbstractC52295Pk9 abstractC52295Pk9 : list2) {
                    if (c53540QNf != null) {
                        c53540QNf.A01(abstractC52295Pk9);
                    }
                    if ((abstractC52295Pk9.A00() == EnumC52205Pft.A0A && qss.A0A()) || ((abstractC52295Pk9.A00() == EnumC52205Pft.A0F && qss.A0C()) || (abstractC52295Pk9.A00() == EnumC52205Pft.A0C && qss.A0B()))) {
                        z2 = true;
                    }
                }
                if (c53540QNf != null) {
                    Map map3 = c53540QNf.A02;
                    ArrayList arrayListA1R = AnonymousClass177.A1R(list2);
                    Iterator it = list2.iterator();
                    while (it.hasNext()) {
                        AnonymousClass001.A1J(arrayListA1R, ((AbstractC52295Pk9) it.next()).A00().value);
                    }
                    Integer[] numArr = (Integer[]) arrayListA1R.toArray(new Integer[0]);
                    JSONArray jSONArrayA12 = AbstractC44810L6p.A12();
                    for (Integer num : numArr) {
                        jSONArrayA12.put(num.intValue());
                    }
                    map3.put("media_accuracy_error_codes", C24750yX.A03(jSONArrayA12));
                    C53540QNf.A00(c53540QNf, "media_upload_media_accuracy_spec_validation_finished");
                }
                if (z2 && qss.A0E()) {
                    C52293Pk7 c52293Pk7 = new C52293Pk7("Media Accuracy Spec Validation finished with errors");
                    c52293Pk7.msg = "Media Accuracy Spec Validation finished with errors";
                    c52293Pk7.validationResult = qJi;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    throw c52293Pk7;
                }
            } catch (Exception e) {
                if (c53540QNf != null) {
                    AbstractC36436HSr.A1U(e, "media_accuracy_error_description", c53540QNf.A02);
                    C53540QNf.A00(c53540QNf, "media_upload_media_accuracy_validation_infra_failed");
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0045  */
    /* JADX WARN: Removed duplicated region for block: B:156:0x0395  */
    /* JADX WARN: Removed duplicated region for block: B:178:0x03e6  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void A03(C52702Pru c52702Pru, String str, List list) throws C52293Pk7 {
        boolean z;
        long jA03;
        boolean zBooleanValue;
        Boolean boolValueOf;
        boolean z2;
        C52891PvD c52891PvD;
        C51764P1g c51764P1g;
        List list2;
        boolean zA0Q = C24750yX.A0Q(0, str, c52702Pru);
        QSS qss = c52702Pru.A02;
        Boolean boolValueOf2 = null;
        if (qss.A08()) {
            C53540QNf c53540QNf = c52702Pru.A01;
            if (c53540QNf != null) {
                c53540QNf.A00 = c53540QNf.A01.now();
                C53540QNf.A00(c53540QNf, "media_upload_media_accuracy_validation_started");
            }
            try {
                Pair pairA01 = QC0.A00.A01(c52702Pru.A05, str);
                InterfaceC56008RuC interfaceC56008RuC = c52702Pru.A00;
                boolean z3 = false;
                if (interfaceC56008RuC == null || interfaceC56008RuC.Ar4() != zA0Q) {
                    z = false;
                } else {
                    z = true;
                    if (!qss.A0G()) {
                    }
                }
                InterfaceC56077RvR interfaceC56077RvR = c52702Pru.A04;
                if (interfaceC56077RvR == null) {
                    throw AnonymousClass001.A0P("Required value was null.");
                }
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                Object obj = pairA01.first;
                if (obj == null) {
                    throw AnonymousClass001.A0P("Required value was null.");
                }
                C54044Qmv c54044Qmv = (C54044Qmv) obj;
                Object obj2 = pairA01.second;
                if (obj2 == null) {
                    throw AnonymousClass001.A0P("Required value was null.");
                }
                C53733QZw c53733QZw = (C53733QZw) obj2;
                C54044Qmv c54044Qmv2 = c52702Pru.A06;
                File fileA0G = AnonymousClass001.A0G(c52702Pru.A07);
                boolean z4 = c52702Pru.A08;
                C24750yX.A0G(c54044Qmv, 0);
                C24750yX.A0G(c53733QZw, zA0Q ? 1 : 0);
                QJ3 qj3 = new QJ3();
                TimeUnit timeUnit = TimeUnit.MICROSECONDS;
                PfR pfR = PfR.A05;
                HashMap map = c53733QZw.A0K;
                long millis = timeUnit.toMillis(AbstractC54082QoB.A04(pfR, c54044Qmv, map != null ? (HashMap) map.get(pfR) : null));
                if (list != null) {
                    Iterator it = list.iterator();
                    if (!z4) {
                        while (it.hasNext()) {
                            C53774Qan c53774Qan = (C53774Qan) it.next();
                            if (c53774Qan.A0O) {
                                jA03 = c53774Qan.A0J;
                            }
                        }
                        throw new NoSuchElementException(AbstractC22351AkC.A00(5));
                    }
                    jA03 = 0;
                    while (it.hasNext()) {
                        C53774Qan c53774Qan2 = (C53774Qan) it.next();
                        jA03 += c53774Qan2.A0L.equals(pfR) ? c53774Qan2.A0J : 0L;
                    }
                } else {
                    jA03 = AbstractC54082QoB.A03(interfaceC56077RvR, pfR, c54044Qmv, zA0Q);
                }
                long millis2 = timeUnit.toMillis(jA03);
                if (Math.abs(millis2 - millis) > 300) {
                    String strA0w = AbstractC10760Rg.A0w("Asset duration ", "ms does not match preview spec duration ", "ms", millis2, millis);
                    C24750yX.A0G(strA0w, zA0Q ? 1 : 0);
                    C51844P6b c51844P6b = new C51844P6b(strA0w);
                    c51844P6b.actualDurationMs = millis2;
                    c51844P6b.expectedDurationMs = millis;
                    c51844P6b.errorType = EnumC52205Pft.A0J;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    qj3.A02.add(c51844P6b);
                }
                if (list != null) {
                    HashMap mapA0E = c54044Qmv.A0E(pfR);
                    HashMap map2 = map != null ? (HashMap) map.get(pfR) : null;
                    HashMap mapA0w = AnonymousClass001.A0w();
                    Iterator it2 = list.iterator();
                    while (it2.hasNext()) {
                        C53774Qan c53774Qan3 = (C53774Qan) it2.next();
                        Map map3 = c53774Qan3.A0N;
                        if (c53774Qan3.A0L == pfR && map3 != null) {
                            Iterator itA12 = AnonymousClass001.A12(map3);
                            while (itA12.hasNext()) {
                                Map.Entry entryA13 = AnonymousClass001.A13(itA12);
                                int iA0G = AbstractC50864Ofz.A0G(entryA13);
                                Iterator itA122 = AnonymousClass001.A12((Map) entryA13.getValue());
                                while (itA122.hasNext()) {
                                    Map.Entry entryA132 = AnonymousClass001.A13(itA122);
                                    int iA0G2 = AbstractC50864Ofz.A0G(entryA132);
                                    Integer numValueOf = Integer.valueOf(iA0G);
                                    Object objA0w = mapA0w.get(numValueOf);
                                    if (objA0w == null) {
                                        objA0w = AnonymousClass001.A0w();
                                        mapA0w.put(numValueOf, objA0w);
                                    }
                                    ((HashMap) objA0w).put(Integer.valueOf(iA0G2), new C51764P1g(timeUnit, ((QR4) entryA132.getValue()).A03, ((QR4) entryA132.getValue()).A00));
                                }
                            }
                        }
                    }
                    Iterator itA10 = AnonymousClass001.A10(mapA0w);
                    loop4: while (true) {
                        if (!itA10.hasNext()) {
                            break;
                        }
                        Map.Entry entryA133 = AnonymousClass001.A13(itA10);
                        int iA0G3 = AbstractC50864Ofz.A0G(entryA133);
                        C53778Qax c53778Qax = mapA0E != null ? (C53778Qax) AbstractC50863Ofy.A0o(mapA0E, iA0G3) : null;
                        C53733QZw c53733QZw2 = (map2 == null || (list2 = (List) AbstractC50863Ofy.A0o(map2, iA0G3)) == null) ? null : (C53733QZw) AbstractC12100Xa.A0V(list2);
                        if (c53778Qax != null) {
                            long jA00 = c53733QZw2 != null ? AbstractC54082QoB.A00(c53733QZw2, null, c53778Qax, zA0Q) : -1L;
                            Iterator itA123 = AnonymousClass001.A12((Map) entryA133.getValue());
                            while (itA123.hasNext()) {
                                Map.Entry entryA134 = AnonymousClass001.A13(itA123);
                                int iA0G4 = AbstractC50864Ofz.A0G(entryA134);
                                C53778Qax c53778Qax2 = (C53778Qax) AbstractC50863Ofy.A0o(mapA0E, iA0G3);
                                if (c53778Qax2 != null && (c52891PvD = (C52891PvD) AbstractC12100Xa.A0a(AnonymousClass001.A0v(c53778Qax2.A04), iA0G4)) != null && (c51764P1g = c52891PvD.A03) != null) {
                                    TimeUnit timeUnit2 = TimeUnit.MILLISECONDS;
                                    if (c51764P1g.A02(timeUnit2) == -1) {
                                        c51764P1g = new C51764P1g(timeUnit2, 0L, c51764P1g.A01(timeUnit2));
                                    }
                                    if (c53733QZw2 != null && c51764P1g.A01(timeUnit2) == -1) {
                                        c51764P1g = new C51764P1g(timeUnit2, c51764P1g.A02(timeUnit2), TimeUnit.MICROSECONDS.toMillis(jA00));
                                    }
                                    C51764P1g c51764P1g2 = (C51764P1g) entryA134.getValue();
                                    if (c51764P1g2.A02(timeUnit2) < c51764P1g.A02(timeUnit2) || c51764P1g2.A01(timeUnit2) > c51764P1g.A01(timeUnit2)) {
                                        if (Math.abs(c51764P1g.A00(timeUnit2) - c51764P1g2.A00(timeUnit2)) > 300) {
                                            StringBuilder sbA0k = AnonymousClass001.A0k();
                                            sbA0k.append("Asset trim start ");
                                            sbA0k.append(c51764P1g2.A02(timeUnit2));
                                            sbA0k.append("ms and duration ");
                                            sbA0k.append(c51764P1g2.A00(timeUnit2));
                                            sbA0k.append("ms does not match preview spec trim start ");
                                            sbA0k.append(c51764P1g.A02(timeUnit2));
                                            sbA0k.append("ms and duration ");
                                            sbA0k.append(c51764P1g.A00(timeUnit2));
                                            sbA0k.append("ms for track ");
                                            sbA0k.append(iA0G3);
                                            sbA0k.append(" and segment ");
                                            String strA1A = AbstractC93734aB.A1A(sbA0k, iA0G4);
                                            C24750yX.A0G(strA1A, zA0Q ? 1 : 0);
                                            C51845P6c c51845P6c = new C51845P6c(strA1A);
                                            c51845P6c.actualTrimRange = c51764P1g2;
                                            c51845P6c.expectedTrimRange = c51764P1g;
                                            c51845P6c.trackId = iA0G3;
                                            c51845P6c.segmentId = iA0G4;
                                            c51845P6c.errorType = EnumC52205Pft.A0N;
                                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                            qj3.A02.add(c51845P6c);
                                            break loop4;
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
                if (!z) {
                    boolean z5 = false;
                    if (c54044Qmv2 == null) {
                        if (InterfaceC56077RvR.A00(interfaceC56077RvR, fileA0G).A0M) {
                            zBooleanValue = false;
                            break;
                        }
                        zBooleanValue = true;
                    } else {
                        ArrayList arrayListA0t = AnonymousClass001.A0t();
                        HashMap mapA0E2 = c54044Qmv2.A0E(PfR.A02);
                        if (mapA0E2 != null) {
                            Iterator itA11 = AnonymousClass001.A11(mapA0E2);
                            while (itA11.hasNext()) {
                                Iterator itA00 = C53778Qax.A00((C53778Qax) itA11.next());
                                while (itA00.hasNext()) {
                                    File file = AbstractC50863Ofy.A0W(itA00).A04.A01;
                                    if (file != null) {
                                        arrayListA0t.add(file);
                                    }
                                }
                            }
                        }
                        if (!(arrayListA0t instanceof Collection) || !arrayListA0t.isEmpty()) {
                            Iterator it3 = arrayListA0t.iterator();
                            while (it3.hasNext()) {
                                File file2 = (File) it3.next();
                                C24750yX.A0G(file2, zA0Q ? 1 : 0);
                                if (InterfaceC56077RvR.A00(interfaceC56077RvR, file2).A0M) {
                                    zBooleanValue = false;
                                    break;
                                }
                            }
                        }
                        zBooleanValue = true;
                    }
                    float fA01 = A01(c54044Qmv);
                    HashMap mapA0E3 = c54044Qmv.A0E(PfR.A02);
                    boolean zA07 = AbstractC54082QoB.A07(c53733QZw);
                    if (mapA0E3 != null) {
                        Collection<C53778Qax> collectionValues = mapA0E3.values();
                        C24750yX.A0C(collectionValues);
                        if (collectionValues.isEmpty()) {
                            z2 = true;
                            boolValueOf = Boolean.valueOf(z2);
                        } else {
                            for (C53778Qax c53778Qax3 : collectionValues) {
                                C24750yX.A0F(c53778Qax3);
                                if (A00(c53778Qax3, fA01) != 0.0d) {
                                    z2 = false;
                                    break;
                                }
                            }
                            z2 = true;
                            boolValueOf = Boolean.valueOf(z2);
                        }
                    } else {
                        boolValueOf = null;
                    }
                    if (zA07) {
                        boolean z6 = C18O.A1Y(boolValueOf, zA0Q);
                        if (list != null) {
                            if (!(list instanceof Collection) || !list.isEmpty()) {
                                Iterator it4 = list.iterator();
                                while (it4.hasNext()) {
                                    if (InterfaceC56077RvR.A00(interfaceC56077RvR, ((C53774Qan) it4.next()).A0M).A0M) {
                                        break;
                                    }
                                }
                            }
                            z5 = true;
                            boolValueOf2 = Boolean.valueOf(z5);
                        }
                        if (!zBooleanValue) {
                            if (list != null) {
                                if (!C24750yX.areEqual(Boolean.valueOf(z6), boolValueOf2)) {
                                    if (boolValueOf2 != null) {
                                        zBooleanValue = boolValueOf2.booleanValue();
                                    }
                                    String strA1A2 = AbstractC10760Rg.A1A("Asset audio muted ", " does not match preview spec audio muted ", zBooleanValue, z6);
                                    C24750yX.A0G(strA1A2, zA0Q ? 1 : 0);
                                    C51843P6a c51843P6a = new C51843P6a(strA1A2);
                                    c51843P6a.isPreviewAudioMuted = z6;
                                    c51843P6a.isAssetAudioMuted = zBooleanValue;
                                    c51843P6a.errorType = EnumC52205Pft.A0L;
                                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                    qj3.A02.add(c51843P6a);
                                }
                            } else if (z6 == zBooleanValue) {
                            }
                        }
                    }
                }
                qj3.A01 = c54044Qmv2;
                qj3.A00 = c54044Qmv;
                QJi qJi = new QJi(qj3);
                List<AbstractC52295Pk9> list3 = qJi.A02;
                for (AbstractC52295Pk9 abstractC52295Pk9 : list3) {
                    if (c53540QNf != null) {
                        c53540QNf.A01(abstractC52295Pk9);
                    }
                    if ((abstractC52295Pk9.A00() == EnumC52205Pft.A0J && qss.A03()) || ((abstractC52295Pk9.A00() == EnumC52205Pft.A0N && qss.A07()) || (abstractC52295Pk9.A00() == EnumC52205Pft.A0L && qss.A04()))) {
                        z3 = true;
                    }
                }
                if (c53540QNf != null) {
                    Map map4 = c53540QNf.A02;
                    ArrayList arrayListA1R = AnonymousClass177.A1R(list3);
                    Iterator it5 = list3.iterator();
                    while (it5.hasNext()) {
                        AnonymousClass001.A1J(arrayListA1R, ((AbstractC52295Pk9) it5.next()).A00().value);
                    }
                    Integer[] numArr = (Integer[]) arrayListA1R.toArray(new Integer[0]);
                    JSONArray jSONArrayA12 = AbstractC44810L6p.A12();
                    for (Integer num : numArr) {
                        jSONArrayA12.put(num.intValue());
                    }
                    map4.put("media_accuracy_error_codes", C24750yX.A03(jSONArrayA12));
                    map4.put("media_accuracy_preview_spec", String.valueOf(qJi.A00));
                    map4.put("media_composition", String.valueOf(qJi.A01));
                    C53540QNf.A00(c53540QNf, "media_upload_media_accuracy_validation_finished");
                }
                if (z3 && qss.A09()) {
                    C52293Pk7 c52293Pk7 = new C52293Pk7("Media Accuracy Asset Validation finished with errors");
                    c52293Pk7.msg = "Media Accuracy Asset Validation finished with errors";
                    c52293Pk7.validationResult = qJi;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    throw c52293Pk7;
                }
            } catch (Exception e) {
                if (c53540QNf != null) {
                    AbstractC36436HSr.A1U(e, "media_accuracy_error_description", c53540QNf.A02);
                    C53540QNf.A00(c53540QNf, "media_upload_media_accuracy_validation_infra_failed");
                }
            }
        }
    }
}
