package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.inject.FbInjector;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.presence.api.model.Note;
import com.facebook.xapp.messaging.capability.vector.Capabilities;
import com.facebook.xapp.messaging.map.HeterogeneousMap;
import com.google.common.collect.ImmutableList;
import java.util.HashSet;
import redex.C$StoreFenceHelper;

/* renamed from: X.DVy, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C28355DVy implements InterfaceC162817jQ {
    public final /* synthetic */ FbUserSession A00;
    public final /* synthetic */ ThreadKey A01;
    public final /* synthetic */ C145376qb A02;
    public final /* synthetic */ C1279360w A03;
    public final /* synthetic */ C145406qe A04;
    public final /* synthetic */ boolean A05;

    public C28355DVy(FbUserSession fbUserSession, ThreadKey threadKey, C145376qb c145376qb, C1279360w c1279360w, C145406qe c145406qe, boolean z) {
        this.A03 = c1279360w;
        this.A00 = fbUserSession;
        this.A01 = threadKey;
        this.A02 = c145376qb;
        this.A04 = c145406qe;
        this.A05 = z;
    }

    /* JADX WARN: Code restructure failed: missing block: B:107:0x0202, code lost:
    
        if (p000X.C18N.A1X(p000X.C1CO.A03(), 72341950941110284L) != false) goto L108;
     */
    /* JADX WARN: Removed duplicated region for block: B:100:0x01dc  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x0207  */
    /* JADX WARN: Removed duplicated region for block: B:12:0x0048  */
    /* JADX WARN: Removed duplicated region for block: B:156:0x02e5 A[PHI: r14 r20 r21 r22 r23 r24
      0x02e5: PHI (r14v2 java.lang.Long) = (r14v1 java.lang.Long), (r14v7 java.lang.Long) binds: [B:47:0x00a6, B:49:0x00ac] A[DONT_GENERATE, DONT_INLINE]
      0x02e5: PHI (r20v6 boolean) = (r20v5 boolean), (r20v11 boolean) binds: [B:47:0x00a6, B:49:0x00ac] A[DONT_GENERATE, DONT_INLINE]
      0x02e5: PHI (r21v5 boolean) = (r21v4 boolean), (r21v10 boolean) binds: [B:47:0x00a6, B:49:0x00ac] A[DONT_GENERATE, DONT_INLINE]
      0x02e5: PHI (r22v4 boolean) = (r22v3 boolean), (r22v9 boolean) binds: [B:47:0x00a6, B:49:0x00ac] A[DONT_GENERATE, DONT_INLINE]
      0x02e5: PHI (r23v3 boolean) = (r23v2 boolean), (r23v7 boolean) binds: [B:47:0x00a6, B:49:0x00ac] A[DONT_GENERATE, DONT_INLINE]
      0x02e5: PHI (r24v1 boolean) = (r24v0 boolean), (r24v6 boolean) binds: [B:47:0x00a6, B:49:0x00ac] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:157:0x02e8 A[PHI: r20 r21 r22 r23
      0x02e8: PHI (r20v4 boolean) = (r20v3 boolean), (r20v13 boolean) binds: [B:38:0x008e, B:40:0x0094] A[DONT_GENERATE, DONT_INLINE]
      0x02e8: PHI (r21v3 boolean) = (r21v2 boolean), (r21v12 boolean) binds: [B:38:0x008e, B:40:0x0094] A[DONT_GENERATE, DONT_INLINE]
      0x02e8: PHI (r22v2 boolean) = (r22v1 boolean), (r22v11 boolean) binds: [B:38:0x008e, B:40:0x0094] A[DONT_GENERATE, DONT_INLINE]
      0x02e8: PHI (r23v1 boolean) = (r23v0 boolean), (r23v9 boolean) binds: [B:38:0x008e, B:40:0x0094] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:19:0x005c  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0060 A[PHI: r20
      0x0060: PHI (r20v16 boolean) = (r20v0 boolean), (r20v17 boolean) binds: [B:20:0x005e, B:18:0x005a] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:25:0x006c A[PHI: r20
      0x006c: PHI (r20v1 boolean) = (r20v0 boolean), (r20v16 boolean), (r20v16 boolean) binds: [B:20:0x005e, B:22:0x0064, B:24:0x006a] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0070 A[PHI: r20 r21
      0x0070: PHI (r20v15 boolean) = (r20v1 boolean), (r20v16 boolean) binds: [B:26:0x006e, B:24:0x006a] A[DONT_GENERATE, DONT_INLINE]
      0x0070: PHI (r21v14 boolean) = (r21v0 boolean), (r21v15 boolean) binds: [B:26:0x006e, B:24:0x006a] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:31:0x007c A[PHI: r20 r21
      0x007c: PHI (r20v2 boolean) = (r20v1 boolean), (r20v15 boolean), (r20v15 boolean) binds: [B:26:0x006e, B:28:0x0074, B:30:0x007a] A[DONT_GENERATE, DONT_INLINE]
      0x007c: PHI (r21v1 boolean) = (r21v0 boolean), (r21v14 boolean), (r21v14 boolean) binds: [B:26:0x006e, B:28:0x0074, B:30:0x007a] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0080 A[PHI: r20 r21 r22
      0x0080: PHI (r20v14 boolean) = (r20v2 boolean), (r20v15 boolean) binds: [B:32:0x007e, B:30:0x007a] A[DONT_GENERATE, DONT_INLINE]
      0x0080: PHI (r21v13 boolean) = (r21v1 boolean), (r21v14 boolean) binds: [B:32:0x007e, B:30:0x007a] A[DONT_GENERATE, DONT_INLINE]
      0x0080: PHI (r22v12 boolean) = (r22v0 boolean), (r22v13 boolean) binds: [B:32:0x007e, B:30:0x007a] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:37:0x008c A[PHI: r20 r21 r22
      0x008c: PHI (r20v3 boolean) = (r20v2 boolean), (r20v14 boolean), (r20v14 boolean) binds: [B:32:0x007e, B:34:0x0084, B:36:0x008a] A[DONT_GENERATE, DONT_INLINE]
      0x008c: PHI (r21v2 boolean) = (r21v1 boolean), (r21v13 boolean), (r21v13 boolean) binds: [B:32:0x007e, B:34:0x0084, B:36:0x008a] A[DONT_GENERATE, DONT_INLINE]
      0x008c: PHI (r22v1 boolean) = (r22v0 boolean), (r22v12 boolean), (r22v12 boolean) binds: [B:32:0x007e, B:34:0x0084, B:36:0x008a] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0090 A[PHI: r20 r21 r22 r23
      0x0090: PHI (r20v13 boolean) = (r20v3 boolean), (r20v14 boolean) binds: [B:38:0x008e, B:36:0x008a] A[DONT_GENERATE, DONT_INLINE]
      0x0090: PHI (r21v12 boolean) = (r21v2 boolean), (r21v13 boolean) binds: [B:38:0x008e, B:36:0x008a] A[DONT_GENERATE, DONT_INLINE]
      0x0090: PHI (r22v11 boolean) = (r22v1 boolean), (r22v12 boolean) binds: [B:38:0x008e, B:36:0x008a] A[DONT_GENERATE, DONT_INLINE]
      0x0090: PHI (r23v9 boolean) = (r23v0 boolean), (r23v10 boolean) binds: [B:38:0x008e, B:36:0x008a] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00a4 A[PHI: r14 r20 r21 r22 r23
      0x00a4: PHI (r14v1 java.lang.Long) = (r14v0 java.lang.Long), (r14v8 java.lang.Long), (r14v8 java.lang.Long) binds: [B:158:0x02e9, B:43:0x009c, B:45:0x00a2] A[DONT_GENERATE, DONT_INLINE]
      0x00a4: PHI (r20v5 boolean) = (r20v4 boolean), (r20v12 boolean), (r20v12 boolean) binds: [B:158:0x02e9, B:43:0x009c, B:45:0x00a2] A[DONT_GENERATE, DONT_INLINE]
      0x00a4: PHI (r21v4 boolean) = (r21v3 boolean), (r21v11 boolean), (r21v11 boolean) binds: [B:158:0x02e9, B:43:0x009c, B:45:0x00a2] A[DONT_GENERATE, DONT_INLINE]
      0x00a4: PHI (r22v3 boolean) = (r22v2 boolean), (r22v10 boolean), (r22v10 boolean) binds: [B:158:0x02e9, B:43:0x009c, B:45:0x00a2] A[DONT_GENERATE, DONT_INLINE]
      0x00a4: PHI (r23v2 boolean) = (r23v1 boolean), (r23v8 boolean), (r23v8 boolean) binds: [B:158:0x02e9, B:43:0x009c, B:45:0x00a2] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00a8 A[PHI: r14 r20 r21 r22 r23 r24
      0x00a8: PHI (r14v7 java.lang.Long) = (r14v1 java.lang.Long), (r14v8 java.lang.Long) binds: [B:47:0x00a6, B:45:0x00a2] A[DONT_GENERATE, DONT_INLINE]
      0x00a8: PHI (r20v11 boolean) = (r20v5 boolean), (r20v12 boolean) binds: [B:47:0x00a6, B:45:0x00a2] A[DONT_GENERATE, DONT_INLINE]
      0x00a8: PHI (r21v10 boolean) = (r21v4 boolean), (r21v11 boolean) binds: [B:47:0x00a6, B:45:0x00a2] A[DONT_GENERATE, DONT_INLINE]
      0x00a8: PHI (r22v9 boolean) = (r22v3 boolean), (r22v10 boolean) binds: [B:47:0x00a6, B:45:0x00a2] A[DONT_GENERATE, DONT_INLINE]
      0x00a8: PHI (r23v7 boolean) = (r23v2 boolean), (r23v8 boolean) binds: [B:47:0x00a6, B:45:0x00a2] A[DONT_GENERATE, DONT_INLINE]
      0x00a8: PHI (r24v6 boolean) = (r24v0 boolean), (r24v7 boolean) binds: [B:47:0x00a6, B:45:0x00a2] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:73:0x0145  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x0157  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x003f  */
    @Override // p000X.InterfaceC162817jQ
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ Object AHC(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, Object obj7, Object obj8, Object obj9, Object obj10) {
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        boolean z6;
        Long l;
        boolean z7;
        CQB cqb;
        C145756rD c145756rD;
        C145776rF c145776rF;
        boolean z8;
        boolean z9;
        CharSequence charSequenceA02;
        Object obj11;
        C130476Cb c130476Cb;
        int iIntValue;
        EnumC177648We enumC177648We;
        BRL brl;
        Object obj12;
        C145606qy c145606qy = (C145606qy) obj;
        C27328Csl c27328Csl = (C27328Csl) obj2;
        C1278960s c1278960s = (C1278960s) obj3;
        Number number = (Number) obj4;
        FbUserSession fbUserSession = this.A00;
        ThreadKey threadKey = this.A01;
        C145376qb c145376qb = this.A02;
        C145406qe c145406qe = this.A04;
        boolean z10 = this.A05;
        AbstractC22360AkL.A1O(c145376qb, c145406qe);
        AbstractC22360AkL.A1P(c145606qy, c27328Csl);
        C61Z c61z = c27328Csl.A00;
        C61Z c61z2 = c27328Csl.A05;
        C61Z c61z3 = c27328Csl.A03;
        C61Z c61z4 = c27328Csl.A04;
        C61Z c61z5 = c27328Csl.A01;
        C61Z c61z6 = c27328Csl.A02;
        if (c61z == null || (obj12 = c61z.A00) == null) {
            z = false;
        } else {
            z = true;
            if (obj12 != EnumC171237yz.A03) {
            }
        }
        if (c1278960s != null) {
            z2 = c1278960s.A01;
        }
        C145716r9 c145716r9 = new C145716r9(z2);
        if (c61z2 == null || (brl = (BRL) c61z2.A00) == null) {
            z3 = false;
            if (c61z2 != null) {
                BRL brl2 = (BRL) c61z2.A00;
                if (brl2 != null) {
                    z4 = true;
                    if (!brl2.A07) {
                        z4 = false;
                        if (c61z2 != null) {
                            BRL brl3 = (BRL) c61z2.A00;
                            if (brl3 != null) {
                                z5 = true;
                                if (!brl3.A04) {
                                    z5 = false;
                                    if (c61z2 != null) {
                                        BRL brl4 = (BRL) c61z2.A00;
                                        if (brl4 != null) {
                                            z6 = true;
                                            if (!brl4.A03) {
                                                z6 = false;
                                                if (c61z2 != null) {
                                                    BRL brl5 = (BRL) c61z2.A00;
                                                    if (brl5 != null) {
                                                        l = brl5.A01;
                                                    } else {
                                                        l = null;
                                                        if (c61z2 == null) {
                                                            z7 = false;
                                                            if (c61z2 != null) {
                                                                BRL brl6 = (BRL) c61z2.A00;
                                                                cqb = brl6 != null ? brl6.A00 : null;
                                                            }
                                                        }
                                                    }
                                                    BRL brl7 = (BRL) c61z2.A00;
                                                    if (brl7 != null) {
                                                        z7 = true;
                                                        if (!brl7.A06) {
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        } else {
            z3 = true;
            if (!brl.A05) {
            }
        }
        C145726rA c145726rA = new C145726rA(cqb, l, z3, z4, z5, z6, z7);
        C145736rB c145736rB = new C145736rB(c61z3 != null ? (EnumC168457uG) c61z3.A00 : null);
        if (c61z4 == null || (enumC177648We = (EnumC177648We) c61z4.A00) == null) {
            c145756rD = null;
        } else {
            c145756rD = new C145756rD();
            c145756rD.A00 = enumC177648We;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        }
        if (number == null || (iIntValue = number.intValue()) <= 0) {
            c145776rF = null;
        } else {
            c145776rF = new C145776rF();
            c145776rF.A00 = iIntValue;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        }
        C35821gg c35821ggA01 = C35811gf.A01(c145606qy.A07);
        c35821ggA01.A01(C145716r9.A01, c145716r9);
        c35821ggA01.A01(C145726rA.A07, c145726rA);
        c35821ggA01.A01(C145736rB.A01, c145736rB);
        c35821ggA01.A02(C145756rD.A01, c145756rD);
        c35821ggA01.A02(C145776rF.A01, c145776rF);
        c35821ggA01.A02(C145786rG.A02, obj5);
        HeterogeneousMap heterogeneousMapA00 = c35821ggA01.A00();
        int i = c145606qy.A01;
        ImmutableList immutableList = c145606qy.A08;
        String str = (i != 16 ? C5OR.A04(i) || C5OR.A02(i) || i == 26 || i == 202 : z10) ? c145606qy.A0E : null;
        C24750yX.A0G(immutableList, 1);
        InterfaceC78183kB interfaceC78183kBBJA = c145406qe.BJA(fbUserSession, c145406qe.A00(immutableList, i), str, immutableList, i);
        if (c61z5 == null || (c130476Cb = (C130476Cb) c61z5.A00) == null) {
            z8 = false;
        } else {
            z8 = true;
            if (!c130476Cb.A00()) {
            }
        }
        if (c61z6 == null || (obj11 = c61z6.A00) == null) {
            z9 = false;
        } else {
            z9 = true;
            if (obj11.equals(C130516Cf.A01)) {
            }
        }
        HashSet hashSetA0x = AnonymousClass001.A0x();
        ImmutableList.m410of();
        CharSequence charSequence = c145606qy.A09;
        String str2 = c145606qy.A0C;
        String str3 = c145606qy.A0D;
        long j = c145606qy.A05;
        long j2 = c145606qy.A04;
        int i2 = c145606qy.A03;
        int i3 = c145606qy.A02;
        int i4 = c145606qy.A00;
        Capabilities capabilities = c145606qy.A06;
        if (capabilities == null) {
            C2N6.A07(capabilities, "capabilities");
            throw C0RU.createAndThrow();
        }
        HashSet hashSetA0e = AbstractC93764aE.A0e("capabilities", hashSetA0x, hashSetA0x);
        BRL brl8 = c61z2 != null ? (BRL) c61z2.A00 : null;
        String str4 = "";
        if (AbstractC22357AkI.A0P(c145376qb.A00).A1T(C18O.A0g(threadKey))) {
            C0M4 c0m4A0I = AbstractC165607oQ.A0I(c145376qb.A01);
            if (C40501pk.A04(fbUserSession)) {
                if (brl8 == null) {
                    CharSequence charSequence2 = c145606qy.A0A;
                    if (charSequence2 != null) {
                        if (charSequence2.length() != 0) {
                            if (!C18N.A1X(C1CO.A09(c0m4A0I), 36323964354122800L)) {
                            }
                            charSequenceA02 = c145606qy.A0A;
                            if (charSequenceA02 == null) {
                            }
                        }
                    }
                    charSequenceA02 = str4;
                } else {
                    if (!brl8.A06) {
                        if (brl8.A05) {
                            charSequenceA02 = brl8.A02;
                            if (charSequenceA02 == null) {
                            }
                            if (charSequenceA02 == null) {
                            }
                        }
                        charSequenceA02 = c145606qy.A0A;
                        if (charSequenceA02 == null) {
                        }
                    }
                    charSequenceA02 = str4;
                }
            } else if (C5TP.A01(capabilities)) {
                charSequenceA02 = "Magic chat";
            } else {
                charSequenceA02 = c145606qy.A0A;
                if (charSequenceA02 == null || charSequenceA02.length() == 0) {
                    if (str2 != null) {
                        C0M4 c0m4A0I2 = AbstractC165607oQ.A0I(c145376qb.A03);
                        C271918d c271918dA00 = C271918d.A00(68418);
                        C2M9 c2m9 = threadKey.A06;
                        if (c2m9 == C2M9.A0M || c2m9 == C2M9.A02 || c2m9 == C2M9.A0L) {
                            c271918dA00.get();
                            if (C35791gc.A04(fbUserSession)) {
                                C24750yX.A0C(FbInjector.A00);
                                c0m4A0I2.get();
                                InterfaceC17960lN interfaceC17960lNA0P = C18P.A0P();
                                try {
                                    Note noteB2P = ((EB7) C1C7.A05(fbUserSession, 65623)).B2P(C18O.A0c(str2));
                                    if (noteB2P != null && noteB2P.A00(interfaceC17960lNA0P) != null) {
                                        charSequenceA02 = noteB2P.A02(C18N.A0F(FbInjector.A02));
                                        if (charSequenceA02 != null) {
                                        }
                                    }
                                } catch (NumberFormatException unused) {
                                }
                            }
                        }
                        if (c1278960s != null && AbstractC22360AkL.A1W(c145376qb.A04.A00)) {
                            String strA02 = c1278960s.A01 ? ((C1517578f) AbstractC272018e.A05(49381)).A02(C0RG.A00) : ((C1517578f) AbstractC272018e.A05(49381)).A01(fbUserSession, ((C136096Zp) C273418w.A0D(c145376qb.A02)).A04(C0RG.A01, c1278960s.A00, j, j2));
                            if (strA02 != null) {
                                str4 = strA02;
                            }
                        }
                        charSequenceA02 = str4;
                    } else {
                        charSequenceA02 = str4;
                    }
                }
            }
        }
        return new C145826rK(interfaceC78183kBBJA, capabilities, heterogeneousMapA00, immutableList, charSequence, charSequenceA02, c145606qy.A0B, str2, str3, AbstractC22362AkN.A13("metadata", hashSetA0e), i4, i3, i2, j2, j, z8, z9, z);
    }
}
