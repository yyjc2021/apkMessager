package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.google.common.collect.ImmutableList;
import java.util.Arrays;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.2Ai */
/* loaded from: classes2.dex */
public final class C48182Ai {
    public final FbUserSession A00;
    public final C273418w A01;
    public final C273418w A02;
    public final Set A03;

    public C48182Ai() {
        Set setA0A = AbstractC272018e.A0A(68);
        C24750yX.A0C(setA0A);
        this.A03 = setA0A;
        FbUserSession fbUserSessionA02 = ((C19p) C272118f.A01(66011)).A02();
        this.A00 = fbUserSessionA02;
        this.A02 = AbstractC29061Hl.A02(fbUserSessionA02, 68268);
        this.A01 = C273518x.A00(68262);
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:285:0x00ab. Please report as an issue. */
    /* JADX WARN: Removed duplicated region for block: B:387:0x0392  */
    /* JADX WARN: Removed duplicated region for block: B:401:0x03b4  */
    /* JADX WARN: Removed duplicated region for block: B:408:0x03cf  */
    /* JADX WARN: Removed duplicated region for block: B:437:0x0478  */
    /* JADX WARN: Removed duplicated region for block: B:527:0x0121 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C82443s4 A00(C82193rd c82193rd, ImmutableList immutableList, String str, String[] strArr, boolean z) throws JSONException {
        Double dValueOf;
        double dAoX;
        int iIntValue;
        double dNow;
        double dA00;
        double d;
        boolean zA07;
        boolean z2;
        C56692gN c56692gNA04;
        C24750yX.A0G(str, 1);
        C24750yX.A0G(immutableList, 2);
        C24750yX.A0G(strArr, 4);
        double[] dArr = new double[c82193rd.A04.entrySet().size()];
        FbUserSession fbUserSession = this.A00;
        String[] strArr2 = (String[]) Arrays.copyOf(strArr, strArr.length);
        C24750yX.A0G(fbUserSession, 1);
        C24750yX.A0G(strArr2, 5);
        Map map = c82193rd.A03;
        C24750yX.A0C(map);
        int size = map.entrySet().size();
        double[] dArr2 = new double[size];
        JSONObject jSONObject = new JSONObject();
        for (InterfaceC76163eb interfaceC76163eb : this.A03) {
            Integer numAoW = interfaceC76163eb.AoW();
            String lowerCase = AbstractC82233rj.A00(numAoW).toLowerCase(Locale.ROOT);
            C24750yX.A0C(lowerCase);
            Number number = (Number) map.get(lowerCase);
            if (number != null) {
                if (z) {
                    C56682gM c56682gM = (C56682gM) this.A02.A00.get();
                    C24750yX.A0C(numAoW);
                    C56692gN c56692gNA042 = c56682gM.A04(str);
                    dValueOf = null;
                    if (c56692gNA042 != null) {
                        int iIntValue2 = numAoW.intValue();
                        switch (iIntValue2) {
                            case 0:
                                dA00 = C56682gM.A00(c56692gNA042, c56682gM);
                                d = c56682gM.A04;
                                dNow = dA00 * d;
                                dValueOf = Double.valueOf(dNow);
                                break;
                            case 1:
                                c56682gM.A0F.A00.get();
                                if (!C35791gc.A04(c56682gM.A0C)) {
                                    dNow = 0.0d;
                                } else if (C56682gM.A03(c56692gNA042, c56682gM)) {
                                    c56692gNA042.A06 = 1.0d;
                                    dNow = c56682gM.A08;
                                } else {
                                    long jNow = ((InterfaceC17960lN) c56682gM.A0D.A00.get()).now();
                                    dA00 = 1.0d - Math.min((jNow - (C56682gM.A01(c56692gNA042, c56682gM) != null ? r0.longValue() : 0L)) / ((MobileConfigUnsafeContext) C31991Xn.A01((C31991Xn) c56682gM.A0E.A00.get())).AxI(72621484591678091L), 1.0d);
                                    c56692gNA042.A06 = dA00;
                                    d = c56682gM.A08;
                                    dNow = dA00 * d;
                                }
                                dValueOf = Double.valueOf(dNow);
                                break;
                            case 2:
                                c56682gM.A0F.A00.get();
                                if (C35791gc.A04(c56682gM.A0C) && c56692gNA042.A0S) {
                                    double dMin = Math.min((int) c56692gNA042.A0D, 20) / 20.0d;
                                    c56692gNA042.A09 = dMin;
                                    double dMin2 = Math.min((int) c56692gNA042.A0E, 2) / 2.0d;
                                    c56692gNA042.A08 = dMin2;
                                    double d2 = c56692gNA042.A0P ? c56682gM.A05 : 0.0d;
                                    c56692gNA042.A0A = d2;
                                    dNow = (dMin * c56682gM.A03) + (dMin2 * c56682gM.A01) + d2;
                                }
                                dValueOf = Double.valueOf(dNow);
                                break;
                            case 3:
                                zA07 = C56682gM.A03(c56692gNA042, c56682gM);
                                if (zA07) {
                                    dNow = 1.0d;
                                }
                                dValueOf = Double.valueOf(dNow);
                                break;
                            case 4:
                                c56682gM.A0F.A00.get();
                                dNow = 1.0d;
                                if (C35791gc.A04(c56682gM.A0C)) {
                                    if (C56682gM.A03(c56692gNA042, c56682gM)) {
                                    }
                                    dValueOf = Double.valueOf(dNow);
                                    break;
                                } else {
                                    Long lA01 = C56682gM.A01(c56692gNA042, c56682gM);
                                    if (!C56682gM.A03(c56692gNA042, c56682gM) && lA01 != null) {
                                        long jNow2 = ((InterfaceC17960lN) c56682gM.A0D.A00.get()).now() - lA01.longValue();
                                        if (jNow2 <= 0 || jNow2 >= 3600000) {
                                        }
                                        dValueOf = Double.valueOf(dNow);
                                    }
                                }
                                break;
                            case 5:
                                zA07 = c56692gNA042.A0S;
                                if (zA07) {
                                }
                                dValueOf = Double.valueOf(dNow);
                                break;
                            case 6:
                                boolean z3 = c56692gNA042.A0T;
                                c56682gM.A0F.A00.get();
                                if (z3) {
                                    FbUserSession fbUserSession2 = c56682gM.A0C;
                                    if (C35791gc.A03(fbUserSession2)) {
                                        if (C24750yX.areEqual(c56692gNA042.A0N, ((FbUserSessionImpl) fbUserSession2).A00)) {
                                            dA00 = c56682gM.A09;
                                            d = c56692gNA042.A04;
                                            dNow = dA00 * d;
                                        } else {
                                            dNow = (c56682gM.A06 * c56692gNA042.A04) + c56692gNA042.A07 + c56682gM.A08;
                                        }
                                    }
                                    dValueOf = Double.valueOf(dNow);
                                    break;
                                } else {
                                    if (C35791gc.A04(c56682gM.A0C)) {
                                        double dA002 = c56692gNA042.A01;
                                        if (c56692gNA042.A0S && dA002 == 0.0d) {
                                            C0M4 c0m4 = c56682gM.A0E.A00;
                                            if (((MobileConfigUnsafeContext) C31991Xn.A01((C31991Xn) c0m4.get())).Ac4(72341882218225490L)) {
                                                dA002 = C56682gM.A00(c56692gNA042, c56682gM);
                                            }
                                            double dAkJ = ((MobileConfigUnsafeContext) C31991Xn.A01((C31991Xn) c0m4.get())).AkJ(73186307148415244L);
                                            if (dAkJ != 0.0d) {
                                                dA002 = dAkJ;
                                            }
                                        }
                                        dNow = c56682gM.A02 * dA002;
                                    }
                                    dValueOf = Double.valueOf(dNow);
                                }
                                break;
                            case 7:
                                dNow = (C56682gM.A03(c56692gNA042, c56682gM) || C56682gM.A01(c56692gNA042, c56682gM) == null) ? -1.0d : (((InterfaceC17960lN) c56682gM.A0D.A00.get()).now() - r1.longValue()) / 60000.0d;
                                dValueOf = Double.valueOf(dNow);
                                break;
                            case 21:
                                dNow = 0.0d;
                                if (((C36251hR) c56682gM.A0I.A00.get()).A00() && c56692gNA042.A0W) {
                                }
                                dValueOf = Double.valueOf(dNow);
                                break;
                            case 22:
                                C0M4 c0m42 = c56682gM.A0I.A00;
                                dNow = 0.0d;
                                if (((C36251hR) c0m42.get()).A00() && (c56692gNA042.A0Q || !((MobileConfigUnsafeContext) ((C36251hR) c0m42.get()).A00).Ac4(36322959330266675L))) {
                                    dA00 = c56692gNA042.A0H != null ? r0.floatValue() : 0.0d;
                                    c56692gNA042.A0C = dA00;
                                    d = c56682gM.A0B;
                                    dNow = dA00 * d;
                                }
                                dValueOf = Double.valueOf(dNow);
                                break;
                            case 23:
                                C0M4 c0m43 = c56682gM.A0I.A00;
                                dNow = 0.0d;
                                if (((C36251hR) c0m43.get()).A00() && (c56692gNA042.A0Q || !((MobileConfigUnsafeContext) ((C36251hR) c0m43.get()).A00).Ac4(36322959330266675L))) {
                                    dA00 = 0.0d;
                                    if (c56692gNA042.A0I != null && c56692gNA042.A0M != null) {
                                        double dNow2 = ((InterfaceC17960lN) c56682gM.A0D.A00.get()).now();
                                        Number numberValueOf = c56692gNA042.A0K;
                                        if (numberValueOf == null) {
                                            numberValueOf = Double.valueOf(0.0d);
                                        }
                                        Number numberValueOf2 = c56692gNA042.A0J;
                                        if (numberValueOf2 == null) {
                                            numberValueOf2 = Double.valueOf(8.64E7d);
                                        }
                                        dA00 = 1.0d - ((dNow2 - numberValueOf.doubleValue()) / numberValueOf2.doubleValue());
                                    }
                                    c56692gNA042.A0B = dA00;
                                    d = c56682gM.A0A;
                                    dNow = dA00 * d;
                                }
                                dValueOf = Double.valueOf(dNow);
                                break;
                            case 24:
                                boolean z4 = c56692gNA042.A0S;
                                C0M4 c0m44 = c56682gM.A0I.A00;
                                boolean z5 = false;
                                if (((C36251hR) c0m44.get()).A00()) {
                                    if (!c56692gNA042.A0Q) {
                                        boolean z6 = ((MobileConfigUnsafeContext) ((C36251hR) c0m44.get()).A00).Ac4(36322959330266675L);
                                        if (((C36251hR) c0m44.get()).A00() && c56692gNA042.A0W && !z6) {
                                            z5 = true;
                                        }
                                    }
                                }
                                dNow = 0.0d;
                                if (z4) {
                                    boolean z7 = c56692gNA042.A0P;
                                    if (z5) {
                                        z2 = c56692gNA042.A0Q;
                                        if (z7) {
                                            if (!z2) {
                                                dNow = c56682gM.A07;
                                            }
                                        }
                                    } else if (z7) {
                                    }
                                    dValueOf = Double.valueOf(dNow);
                                    break;
                                } else {
                                    if (z5) {
                                        z2 = c56692gNA042.A0Q;
                                        if (!z2) {
                                        }
                                    }
                                    dValueOf = Double.valueOf(dNow);
                                }
                                break;
                            case 25:
                                zA07 = ((C31951Xi) c56682gM.A0H.A00.get()).A07();
                                if (zA07) {
                                }
                                dValueOf = Double.valueOf(dNow);
                                break;
                        }
                        if (((MobileConfigUnsafeContext) C31991Xn.A01((C31991Xn) c56682gM.A0E.A00.get())).Ac4(72340009615560563L) && (c56692gNA04 = c56682gM.A04(str)) != null) {
                            if (iIntValue2 == 0) {
                                jSONObject.put("rs_note_recency_score", c56692gNA04.A05);
                                jSONObject.put("rs_note_recency_weight", c56682gM.A04);
                            } else if (iIntValue2 == 1) {
                                jSONObject.put("rs_presence_score", c56692gNA04.A06);
                                jSONObject.put("rs_presence_weight", c56682gM.A08);
                            } else if (iIntValue2 == 2) {
                                jSONObject.put("rs_note_click_score", c56692gNA04.A08);
                                jSONObject.put("rs_note_reply_score", c56692gNA04.A0A);
                                jSONObject.put("rs_note_impression_score", c56692gNA04.A09);
                                jSONObject.put("rs_note_click_weight", c56682gM.A01);
                                jSONObject.put("rs_note_reply_weight", c56682gM.A05);
                                jSONObject.put("rs_note_impression_weight", c56682gM.A03);
                            } else if (iIntValue2 != 6) {
                                switch (iIntValue2) {
                                    case 22:
                                        jSONObject.put("rs_story_score", c56692gNA04.A0C);
                                        jSONObject.put("rs_story_weight", c56682gM.A0B);
                                        break;
                                    case 23:
                                        jSONObject.put("rs_story_recency_score", c56692gNA04.A0B);
                                        jSONObject.put("rs_story_recency_weight", c56682gM.A0A);
                                        break;
                                    case 24:
                                        try {
                                            jSONObject.put("rs_pog_interacted_weight", c56682gM.A07);
                                            break;
                                        } catch (JSONException e) {
                                            C18960nH.A0J("RankingSignalStore", "Failed generating feature logging", e);
                                            break;
                                        }
                                }
                            } else {
                                jSONObject.put("rs_note_content_score", c56692gNA04.A01);
                                jSONObject.put("rs_note_content_weight", c56682gM.A02);
                            }
                        }
                    }
                    if (dValueOf != null) {
                        iIntValue = number.intValue();
                        dArr2[iIntValue] = dValueOf.doubleValue();
                        dAoX = 0.0d;
                    }
                    if (((MobileConfigUnsafeContext) C31991Xn.A01((C31991Xn) this.A01.A00.get())).Ac4(72340009620541318L) && (numAoW.equals(C0RG.A0u) || numAoW.equals(C0RG.A0F))) {
                        dArr2[iIntValue] = 0.0d;
                    }
                    if (dValueOf != null) {
                        try {
                            dAoX = dValueOf.doubleValue();
                        } catch (JSONException e2) {
                            C18960nH.A0J("MessagingValueModelScorer", "Failed generating feature logging", e2);
                        }
                    }
                    jSONObject.put(lowerCase, dAoX);
                } else {
                    dValueOf = null;
                }
                dAoX = interfaceC76163eb.AoX(fbUserSession, str, (String[]) Arrays.copyOf(strArr2, strArr2.length));
                iIntValue = number.intValue();
                dArr2[iIntValue] = dAoX;
                if (((MobileConfigUnsafeContext) C31991Xn.A01((C31991Xn) this.A01.A00.get())).Ac4(72340009620541318L)) {
                    dArr2[iIntValue] = 0.0d;
                }
                if (dValueOf != null) {
                }
                jSONObject.put(lowerCase, dAoX);
            }
        }
        C4GG it = immutableList.iterator();
        C24750yX.A0C(it);
        while (it.hasNext()) {
            C4LD c4ld = (C4LD) it.next();
            EnumC36231hP enumC36231hP = c4ld.A03;
            String lowerCase2 = enumC36231hP.toString().toLowerCase(Locale.ROOT);
            C24750yX.A0C(lowerCase2);
            Number number2 = (Number) map.get(lowerCase2);
            if (C24750yX.areEqual(c4ld.A04, str) && number2 != null) {
                double d3 = c4ld.A00;
                double d4 = d3;
                if (enumC36231hP == EnumC36231hP.A0B && z) {
                    if (((MobileConfigUnsafeContext) C31991Xn.A01((C31991Xn) this.A01.A00.get())).Ac4(72340009615101809L)) {
                        d3 *= ((C56682gM) this.A02.A00.get()).A00;
                    }
                    C56682gM c56682gM2 = (C56682gM) this.A02.A00.get();
                    Double dValueOf2 = Double.valueOf(d4);
                    if (((MobileConfigUnsafeContext) C31991Xn.A01((C31991Xn) c56682gM2.A0E.A00.get())).Ac4(72340009621458836L)) {
                        C56682gM.A02(null, null, c56682gM2, null, null, dValueOf2, Long.valueOf(Long.parseLong(str)));
                    } else {
                        C56692gN c56692gNA043 = c56682gM2.A04(str);
                        if (c56692gNA043 != null) {
                            if (dValueOf2 == null) {
                                d4 = 0.0d;
                            }
                            c56692gNA043.A00 = d4;
                        }
                    }
                }
                dArr2[number2.intValue()] = d3;
                try {
                    jSONObject.put(lowerCase2, d3);
                } catch (JSONException e3) {
                    C18960nH.A0J("MessagingValueModelScorer", "Failed generating feature logging", e3);
                }
            }
        }
        if (C18960nH.A01.BYv(3)) {
            Arrays.toString(dArr2);
            jSONObject.toString();
        }
        String string = jSONObject.toString();
        C0M4 c0m45 = this.A01.A00;
        if (((MobileConfigUnsafeContext) C31991Xn.A01((C31991Xn) c0m45.get())).Ac4(72340009621262225L) && z) {
            String lowerCase3 = EnumC36231hP.A0B.toString().toLowerCase(Locale.ROOT);
            C24750yX.A0C(lowerCase3);
            Number number3 = (Number) map.get(lowerCase3);
            if (number3 != null) {
                int iIntValue3 = number3.intValue();
                C56692gN c56692gNA044 = ((C56682gM) this.A02.A00.get()).A04(str);
                double d5 = c56692gNA044 == null ? 0.0d : c56692gNA044.A00;
                for (int i = 0; i < size; i++) {
                    if (i != iIntValue3) {
                        dArr2[i] = dArr2[i] * d5;
                    }
                }
            }
        }
        if (((MobileConfigUnsafeContext) C31991Xn.A01((C31991Xn) c0m45.get())).Ac4(72340009621327762L) && z) {
            String lowerCase4 = EnumC36231hP.A0B.toString().toLowerCase(Locale.ROOT);
            C24750yX.A0C(lowerCase4);
            Number number4 = (Number) map.get(lowerCase4);
            if (number4 != null) {
                dArr2[number4.intValue()] = 1.0d;
            }
        }
        double dScore = c82193rd.A01.score(dArr, dArr2);
        C0M4 c0m46 = this.A02.A00;
        C56692gN c56692gNA045 = ((C56682gM) c0m46.get()).A04(str);
        int i2 = 0;
        if (c56692gNA045 != null && ((c56692gNA045.A0S && ((MobileConfigUnsafeContext) C31991Xn.A01((C31991Xn) c0m45.get())).Ac4(72340009620803466L)) || ((c56692gNA045.A0W && ((MobileConfigUnsafeContext) C31991Xn.A01((C31991Xn) c0m45.get())).Ac4(72340009620672392L)) || (!c56692gNA045.A0W && !c56692gNA045.A0S && ((MobileConfigUnsafeContext) C31991Xn.A01((C31991Xn) c0m45.get())).Ac4(72340009620737929L))))) {
            i2 = -500;
        }
        double d6 = dScore + i2;
        if (((MobileConfigUnsafeContext) C31991Xn.A01((C31991Xn) c0m45.get())).Ac4(72340009621327762L) && z) {
            C56692gN c56692gNA046 = ((C56682gM) c0m46.get()).A04(str);
            d6 *= c56692gNA046 == null ? 0.0d : c56692gNA046.A00;
        }
        return new C82443s4(str, string, (float) d6);
    }
}
