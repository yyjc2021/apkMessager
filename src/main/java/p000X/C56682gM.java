package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.messaging.montage.model.MontageBucketPreview;
import com.facebook.messaging.montage.model.MontageCard;
import com.facebook.messaging.montage.model.montagemetadata.MontageMetadata;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.presence.api.model.Note;
import com.facebook.presence.api.model.NotePrompt;
import com.facebook.presence.api.model.NotePromptResponse;
import com.facebook.presence.api.model.NoteWithUserInfo;
import com.facebook.user.model.User;
import com.facebook.user.model.UserKey;
import com.google.common.collect.ImmutableMap;
import com.google.common.collect.ImmutableSet;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* renamed from: X.2gM */
/* loaded from: classes2.dex */
public final class C56682gM {
    public double A00;
    public double A01;
    public double A02;
    public double A03;
    public double A04;
    public double A05;
    public double A06;
    public double A07;
    public double A08;
    public double A09;
    public double A0A;
    public double A0B;
    public final FbUserSession A0C;
    public final C273418w A0D;
    public final C273418w A0E;
    public final C273418w A0F;
    public final C273418w A0G;
    public final C273418w A0H;
    public final C273418w A0I;
    public final Map A0J;
    public final C2SN A0K;

    public C56682gM(FbUserSession fbUserSession) {
        C24750yX.A0G(fbUserSession, 1);
        this.A0C = fbUserSession;
        this.A0J = new HashMap(500);
        this.A0G = C273518x.A00(65608);
        this.A0E = C273518x.A00(68262);
        this.A0F = C273318u.A00(68418);
        this.A0I = C273518x.A00(98436);
        this.A0H = C273518x.A00(83206);
        C2SN c2sn = (C2SN) C1C7.A01(null, null, fbUserSession, 67890);
        this.A0K = c2sn;
        this.A0D = C273518x.A00(131160);
        String str = ((FbUserSessionImpl) fbUserSession).A00;
        this.A00 = c2sn.A01(str);
        this.A02 = c2sn.A03(str);
        this.A04 = c2sn.A05(str);
        this.A0A = c2sn.A09(str);
        this.A0B = c2sn.A0A(str);
        this.A03 = c2sn.A04(str);
        this.A01 = c2sn.A02(str);
        this.A05 = c2sn.A06(str);
        this.A08 = c2sn.A08(str);
        this.A07 = c2sn.A07(str);
        this.A09 = C2SN.A00(c2sn).AkL(C2SN.A0C.A06(str), 1.5d);
        this.A06 = C2SN.A00(c2sn).AkL(C2SN.A07.A06(str), 0.5d);
    }

    public static final double A00(C56692gN c56692gN, C56682gM c56682gM) {
        c56682gM.A0F.A00.get();
        if (!C35791gc.A04(c56682gM.A0C) || !c56692gN.A0S) {
            return 0.0d;
        }
        long j = c56692gN.A0G;
        Long l = c56692gN.A0L;
        double dA00 = AbstractC82933sy.A00(l != null ? l.longValue() : 0L, j);
        c56692gN.A05 = dA00;
        return dA00;
    }

    public static final Long A01(C56692gN c56692gN, C56682gM c56682gM) {
        boolean zAc4 = ((MobileConfigUnsafeContext) C31991Xn.A01((C31991Xn) c56682gM.A0E.A00.get())).Ac4(72340009615363954L);
        ((InterfaceC17960lN) c56682gM.A0D.A00.get()).now();
        if (zAc4 && !c56692gN.A0V) {
            return Long.valueOf(c56692gN.A0F);
        }
        return ((C46M) c56682gM.A0G.A00.get()).AvK(new UserKey(EnumC27841Bf.FACEBOOK, c56692gN.A0Y));
    }

    /* JADX WARN: In static synchronized method top region not synchronized by class const: (r11v0 X.2gM) */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:129:0x002c A[Catch: all -> 0x0182, PHI: r0
      0x002c: PHI (r0v8 java.lang.String) = (r0v3 java.lang.String), (r0v55 java.lang.String) binds: [B:128:0x002a, B:124:0x0020] A[DONT_GENERATE, DONT_INLINE], TryCatch #0 {, blocks: (B:117:0x0008, B:129:0x002c, B:131:0x0032, B:133:0x0039, B:136:0x0042, B:138:0x0046, B:139:0x0048, B:141:0x0056, B:143:0x005d, B:144:0x0065, B:146:0x006b, B:148:0x007b, B:150:0x0085, B:151:0x0089, B:147:0x0079, B:154:0x0091, B:156:0x009b, B:157:0x009d, B:159:0x00a5, B:160:0x00a7, B:162:0x00b1, B:163:0x00b3, B:165:0x00bf, B:166:0x00c1, B:168:0x00cb, B:169:0x00cd, B:171:0x00d7, B:172:0x00d9, B:174:0x00e1, B:175:0x00e3, B:177:0x00e9, B:178:0x00eb, B:180:0x00ef, B:182:0x00f3, B:183:0x00f5, B:185:0x0107, B:186:0x0109, B:188:0x0115, B:189:0x0117, B:191:0x0123, B:192:0x0125, B:194:0x0135, B:195:0x0137, B:197:0x013f, B:198:0x0141, B:200:0x0147, B:201:0x0149, B:203:0x0151, B:204:0x0153, B:206:0x0157, B:208:0x0161, B:209:0x0163, B:211:0x016d, B:212:0x016f, B:213:0x0179, B:119:0x000f, B:121:0x0018, B:127:0x0024), top: B:217:0x0002 }] */
    /* JADX WARN: Type inference failed for: r2v6, types: [X.0kr] */
    /* JADX WARN: Type inference failed for: r2v7, types: [java.lang.Object, java.util.List] */
    /* JADX WARN: Type inference failed for: r2v8, types: [java.util.AbstractCollection, java.util.ArrayList] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final synchronized void A02(C61622qr c61622qr, MontageBucketPreview montageBucketPreview, C56682gM c56682gM, NotePrompt notePrompt, NoteWithUserInfo noteWithUserInfo, Double d, Long l) {
        String strValueOf;
        ?? A1R;
        List listA0p;
        synchronized (c56682gM) {
            if (l != null && (d != null || noteWithUserInfo != null)) {
                strValueOf = l.toString();
            } else if (notePrompt != null) {
                strValueOf = String.valueOf(notePrompt.A03);
            } else if (montageBucketPreview != null) {
                strValueOf = montageBucketPreview.A05.A17;
            } else if (c61622qr != null && (strValueOf = ((User) c61622qr.A01).A17) != null) {
                C56692gN c56692gNA04 = c56682gM.A04(strValueOf);
                if (c56692gNA04 == null) {
                    c56692gNA04 = new C56692gN(strValueOf);
                }
                if (d != null) {
                    c56692gNA04.A00 = d.doubleValue();
                }
                if (notePrompt != null) {
                    if (true != c56692gNA04.A0S) {
                        c56692gNA04.A0X = true;
                    }
                    c56692gNA04.A0S = true;
                    c56692gNA04.A0T = true;
                    c56692gNA04.A0N = notePrompt.A06.A17;
                    List list = notePrompt.A09;
                    if (list == null || (listA0p = AbstractC12100Xa.A0p(list, 3)) == null) {
                        A1R = C17700kr.A00;
                    } else {
                        A1R = AnonymousClass177.A1R(listA0p);
                        Iterator it = listA0p.iterator();
                        while (it.hasNext()) {
                            A1R.add(((NotePromptResponse) it.next()).A03.A17);
                        }
                    }
                    C24750yX.A0G(A1R, 0);
                    c56692gNA04.A0O = A1R;
                    Double d2 = notePrompt.A07;
                    c56692gNA04.A07 = d2 != null ? d2.doubleValue() : 0.0d;
                }
                if (noteWithUserInfo != null) {
                    Note note = noteWithUserInfo.A00;
                    double d3 = note.A00;
                    if (d3 != c56692gNA04.A01) {
                        c56692gNA04.A0X = true;
                    }
                    c56692gNA04.A01 = d3;
                    boolean z = note.A0Q;
                    if (z != c56692gNA04.A0R) {
                        c56692gNA04.A0X = true;
                    }
                    c56692gNA04.A0R = z;
                    long j = note.A04;
                    if (j != c56692gNA04.A0G) {
                        c56692gNA04.A0X = true;
                    }
                    c56692gNA04.A0G = j;
                    Long l2 = note.A0G;
                    if (!C24750yX.areEqual(l2, c56692gNA04.A0L)) {
                        c56692gNA04.A0X = true;
                    }
                    c56692gNA04.A0L = l2;
                    float f = note.A01;
                    if (f != c56692gNA04.A0D) {
                        c56692gNA04.A0X = true;
                    }
                    c56692gNA04.A0D = f;
                    long j2 = note.A03;
                    if (j2 != c56692gNA04.A0E) {
                        c56692gNA04.A0X = true;
                    }
                    c56692gNA04.A0E = j2;
                    boolean z2 = note.A0P;
                    if (z2 != c56692gNA04.A0P) {
                        c56692gNA04.A0X = true;
                    }
                    c56692gNA04.A0P = z2;
                    if (true != c56692gNA04.A0S) {
                        c56692gNA04.A0X = true;
                    }
                    c56692gNA04.A0S = true;
                }
                if (montageBucketPreview != null) {
                    if (true != c56692gNA04.A0W) {
                        c56692gNA04.A0X = true;
                    }
                    c56692gNA04.A0W = true;
                    MontageCard montageCard = montageBucketPreview.A04;
                    Long lValueOf = Long.valueOf(montageCard.A03);
                    if (!C24750yX.areEqual(lValueOf, c56692gNA04.A0I)) {
                        c56692gNA04.A0X = true;
                    }
                    c56692gNA04.A0I = lValueOf;
                    String str = montageCard.A0G;
                    if (!C24750yX.areEqual(str, c56692gNA04.A0M)) {
                        c56692gNA04.A0X = true;
                    }
                    c56692gNA04.A0M = str;
                    Long l3 = montageCard.A0F;
                    if (!C24750yX.areEqual(l3, c56692gNA04.A0J)) {
                        c56692gNA04.A0X = true;
                    }
                    c56692gNA04.A0J = l3;
                    Long lValueOf2 = Long.valueOf(montageCard.A05);
                    if (!C24750yX.areEqual(lValueOf2, c56692gNA04.A0K)) {
                        c56692gNA04.A0X = true;
                    }
                    c56692gNA04.A0K = lValueOf2;
                    boolean z3 = montageCard.A0R;
                    if (z3 != c56692gNA04.A0Q) {
                        c56692gNA04.A0X = true;
                    }
                    c56692gNA04.A0Q = z3;
                    MontageMetadata montageMetadata = montageCard.A0A;
                    Float f2 = montageMetadata != null ? montageMetadata.A0C : null;
                    if (!C24750yX.A0S(f2, c56692gNA04.A0H)) {
                        c56692gNA04.A0X = true;
                    }
                    c56692gNA04.A0H = f2;
                }
                if (c61622qr != null) {
                    C1278960s c1278960s = (C1278960s) c61622qr.A00;
                    boolean z4 = c1278960s.A01;
                    if (z4 != c56692gNA04.A0U) {
                        c56692gNA04.A0X = true;
                    }
                    c56692gNA04.A0U = z4;
                    long j3 = c1278960s.A00;
                    if (j3 != c56692gNA04.A0F) {
                        c56692gNA04.A0X = true;
                    }
                    c56692gNA04.A0F = j3;
                    C273418w.A0H(c56682gM.A0D);
                    c56692gNA04.A0V = false;
                }
                c56682gM.A0J.put(c56692gNA04.A0Y, c56692gNA04);
            }
            if (strValueOf != null) {
            }
        }
    }

    public static final boolean A03(C56692gN c56692gN, C56682gM c56682gM) {
        boolean zAc4 = ((MobileConfigUnsafeContext) C31991Xn.A01((C31991Xn) c56682gM.A0E.A00.get())).Ac4(72340009615363954L);
        ((InterfaceC17960lN) c56682gM.A0D.A00.get()).now();
        if (zAc4 && !c56692gN.A0V) {
            return c56692gN.A0U;
        }
        return ((C46M) c56682gM.A0G.A00.get()).BcN(new UserKey(EnumC27841Bf.FACEBOOK, c56692gN.A0Y));
    }

    public final synchronized C56692gN A04(String str) {
        C24750yX.A0G(str, 0);
        return (C56692gN) this.A0J.get(str);
    }

    public final synchronized void A05(ImmutableMap immutableMap, ImmutableMap immutableMap2) {
        C56692gN c56692gNA04;
        C4GG it = ((ImmutableSet) immutableMap.keySet()).iterator();
        C24750yX.A0C(it);
        while (it.hasNext()) {
            Long l = (Long) it.next();
            if (!immutableMap2.containsKey(l) && (c56692gNA04 = A04(l.toString())) != null) {
                if (0.0d != c56692gNA04.A01) {
                    c56692gNA04.A0X = true;
                }
                c56692gNA04.A01 = 0.0d;
                if (false != c56692gNA04.A0S) {
                    c56692gNA04.A0X = true;
                }
                c56692gNA04.A0S = false;
                if (0 != c56692gNA04.A0G) {
                    c56692gNA04.A0X = true;
                }
                c56692gNA04.A0G = 0L;
                if (false != c56692gNA04.A0R) {
                    c56692gNA04.A0X = true;
                }
                c56692gNA04.A0R = false;
                if (c56692gNA04.A0L != null) {
                    c56692gNA04.A0X = true;
                }
                c56692gNA04.A0L = null;
                if (0.0f != c56692gNA04.A0D) {
                    c56692gNA04.A0X = true;
                }
                c56692gNA04.A0D = 0.0f;
                if (0 != c56692gNA04.A0E) {
                    c56692gNA04.A0X = true;
                }
                c56692gNA04.A0E = 0L;
                c56692gNA04.A0X = true;
                C56692gN.A00(c56692gNA04);
            }
        }
        for (Map.Entry entry : immutableMap2.entrySet()) {
            A02(null, null, this, null, (NoteWithUserInfo) entry.getValue(), null, (Long) entry.getKey());
        }
    }
}
