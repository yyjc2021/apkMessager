package p000X;

import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.mig.scheme.schemes.LightColorScheme;
import com.google.common.collect.ImmutableList;
import java.util.List;

/* renamed from: X.AtF */
/* loaded from: classes6.dex */
public abstract class AbstractC22883AtF {
    /* JADX WARN: Code restructure failed: missing block: B:172:0x0099, code lost:
    
        if (r9.equals("close") != false) goto L173;
     */
    /* JADX WARN: Code restructure failed: missing block: B:214:0x0191, code lost:
    
        if (r22 == false) goto L175;
     */
    /* JADX WARN: Removed duplicated region for block: B:141:0x001b  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x0026  */
    /* JADX WARN: Removed duplicated region for block: B:148:0x002f  */
    /* JADX WARN: Removed duplicated region for block: B:152:0x003b A[PHI: r0
      0x003b: PHI (r0v11 X.HTZ) = (r0v10 X.HTZ), (r0v69 X.HTZ) binds: [B:147:0x002d, B:151:0x0039] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:155:0x0057  */
    /* JADX WARN: Removed duplicated region for block: B:158:0x005f  */
    /* JADX WARN: Removed duplicated region for block: B:161:0x0069  */
    /* JADX WARN: Removed duplicated region for block: B:163:0x007a  */
    /* JADX WARN: Removed duplicated region for block: B:176:0x00a2  */
    /* JADX WARN: Removed duplicated region for block: B:181:0x00b6  */
    /* JADX WARN: Removed duplicated region for block: B:214:0x0191  */
    /* JADX WARN: Removed duplicated region for block: B:216:0x0195  */
    /* JADX WARN: Removed duplicated region for block: B:218:0x019c  */
    /* JADX WARN: Removed duplicated region for block: B:224:0x01af  */
    /* JADX WARN: Removed duplicated region for block: B:230:0x01c2  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final C93914aV A00(LE1 le1, C45761zk c45761zk, C41681s6 c41681s6, MigColorScheme migColorScheme, InterfaceC36401HRb interfaceC36401HRb, HTZ htz, boolean z) {
        HTZ htzB0l;
        int i;
        String strA0G;
        List<HTZ> listAeZ;
        int i2;
        String strA0E;
        Object c114015Wm;
        EnumC34121dP enumC34121dP;
        int i3;
        InterfaceC44543KyP interfaceC44543KyPAnO;
        InterfaceC36401HRb c28256DSc = interfaceC36401HRb;
        C18O.A1M(c41681s6, 0, c45761zk);
        HTZ htzA00 = htz;
        int i4 = htz.A05;
        if (i4 == 13675) {
            i = 45;
        } else {
            if (!AbstractC22881AtD.A00(htz) || (htzA00 = AbstractC22882AtE.A00(htz)) == null) {
                htzB0l = null;
                if (i4 != 13675) {
                    strA0G = htz.getString(44);
                } else if (!AbstractC22881AtD.A00(htz)) {
                    strA0G = null;
                } else if (AnonymousClass001.A1P(i4, 13690)) {
                    strA0G = htz.getString(41);
                    if (strA0G == null) {
                        strA0G = "";
                    }
                } else if (i4 == 13785) {
                    strA0G = htz.A0G();
                } else {
                    AbstractC36971HgL.A02("BloksScreenNavbarUtils", "Navbar should be an instance of BloksScreenNavbar or BloksScreenNavbarV2");
                    strA0G = "";
                }
                HTZ htzA002 = htz;
                if (i4 != 13675) {
                    i2 = 43;
                } else {
                    if (!AbstractC22881AtD.A00(htz) || (htzA002 = AbstractC22882AtE.A00(htz)) == null) {
                        listAeZ = null;
                        HTZ htzA003 = htz;
                        strA0E = (i4 == 13675 || (AbstractC22881AtD.A00(htz) && (htzA003 = AbstractC22882AtE.A00(htz)) != null)) ? htzA003.A0E() : null;
                        AbstractC165637oT.A12(c41681s6.A0C);
                        C93934aX c93934aXA0l = AbstractC22354AkF.A0l(c41681s6, migColorScheme);
                        boolean z2 = !z;
                        c93934aXA0l.A2Z(z2);
                        c93934aXA0l.A2a(z2);
                        HTZ htzA004 = htz;
                        if (i4 != 13675) {
                            i3 = (AbstractC22881AtD.A00(htz) && (htzA004 = AbstractC22882AtE.A00(htz)) != null) ? 41 : 42;
                            c93934aXA0l.A2V(c28256DSc);
                            if (htzB0l == null) {
                                c93934aXA0l.A2X(htzB0l.A0G());
                                c93934aXA0l.A01.A09 = htzB0l.A0E();
                            } else if (strA0G != null) {
                                c93934aXA0l.A2X(strA0G);
                            }
                            if (strA0E == null && strA0E.length() != 0) {
                                int iHashCode = strA0E.hashCode();
                                if (iHashCode == 3015911) {
                                    if (strA0E.equals("back")) {
                                        enumC34121dP = EnumC34121dP.A02;
                                        c93934aXA0l.A2U(enumC34121dP);
                                    }
                                    throw AnonymousClass001.A0L("Unsupported dismiss button type!");
                                }
                                if (iHashCode != 3387192) {
                                    if (iHashCode == 94756344) {
                                    }
                                } else if (strA0E.equals("none")) {
                                    enumC34121dP = EnumC34121dP.A06;
                                    c93934aXA0l.A2U(enumC34121dP);
                                }
                                throw AnonymousClass001.A0L("Unsupported dismiss button type!");
                                if (listAeZ != null && !listAeZ.isEmpty()) {
                                    ImmutableList.Builder builder = ImmutableList.builder();
                                    for (HTZ htz2 : listAeZ) {
                                        C24750yX.A0F(htz2);
                                        HTZ htzB0l2 = htz2.B0l(36);
                                        boolean z3 = true;
                                        boolean z4 = htzB0l2 != null;
                                        String string = htz2.getString(41);
                                        if (string != null && string.length() != 0) {
                                            z3 = false;
                                        }
                                        int i5 = htz2.getInt(45, 0);
                                        if (z4) {
                                            if (!z3) {
                                                throw AnonymousClass001.A0P("Nav bar button cannot have both a title and an icon. Set one or the other.");
                                            }
                                            if (htzB0l2 == null) {
                                                throw AnonymousClass001.A0O();
                                            }
                                            String string2 = htz2.getString(35);
                                            if (string2 == null) {
                                                string2 = "";
                                            }
                                            int i6 = AbstractC93944aY.A00;
                                            C141436jZ c141436jZ = new C141436jZ(string2);
                                            c141436jZ.A00 = c45761zk.A03(AbstractC22966Aud.A00(AbstractC22357AkI.A11(htzB0l2, "", 35)), C2JK.SIZE_32);
                                            c141436jZ.A09 = htz2.getBoolean(38, true);
                                            c141436jZ.A06 = migColorScheme;
                                            c141436jZ.A04 = new DS3(htz2, le1, 2);
                                            if (i5 > 0) {
                                                c141436jZ.A03 = new C42271tO(i5, C18M.A00(24));
                                            }
                                            HTZ htzB0l3 = htz2.B0l(52);
                                            if (htzB0l3 != null) {
                                                c141436jZ.A01 = migColorScheme.CsG(AbstractC22879AtB.A00(htzB0l3));
                                            }
                                            c114015Wm = new C114015Wm(c141436jZ);
                                        } else if (z3) {
                                            continue;
                                        } else {
                                            int i7 = AbstractC93944aY.A00;
                                            String string3 = htz2.getString(35);
                                            LightColorScheme.A00();
                                            String string4 = htz2.getString(41);
                                            if (string4 == null) {
                                                throw AnonymousClass001.A0O();
                                            }
                                            c114015Wm = new C93954aZ(null, new DS3(htz2, le1, 2), migColorScheme, string4, htz2.getString(44), string3, null, htz2.getBoolean(38, true));
                                        }
                                        builder.add(c114015Wm);
                                    }
                                    c93934aXA0l.A2Y(C1C4.A01(builder));
                                }
                                return c93934aXA0l.A2N();
                            }
                            enumC34121dP = EnumC34121dP.A03;
                            c93934aXA0l.A2U(enumC34121dP);
                            if (listAeZ != null) {
                                ImmutableList.Builder builder2 = ImmutableList.builder();
                                while (r13.hasNext()) {
                                }
                                c93934aXA0l.A2Y(C1C4.A01(builder2));
                            }
                            return c93934aXA0l.A2N();
                        }
                        interfaceC44543KyPAnO = htzA004.AnO(i3);
                        if (interfaceC44543KyPAnO != null) {
                            c28256DSc = new C28256DSc(0, htz, interfaceC44543KyPAnO, le1);
                        }
                        c93934aXA0l.A2V(c28256DSc);
                        if (htzB0l == null) {
                        }
                        if (strA0E == null) {
                        }
                        if (listAeZ != null) {
                        }
                        return c93934aXA0l.A2N();
                    }
                    i2 = 42;
                }
                listAeZ = htzA002.AeZ(i2);
                HTZ htzA0032 = htz;
                if (i4 == 13675) {
                }
                AbstractC165637oT.A12(c41681s6.A0C);
                C93934aX c93934aXA0l2 = AbstractC22354AkF.A0l(c41681s6, migColorScheme);
                boolean z22 = !z;
                c93934aXA0l2.A2Z(z22);
                c93934aXA0l2.A2a(z22);
                HTZ htzA0042 = htz;
                if (i4 != 13675) {
                }
                interfaceC44543KyPAnO = htzA0042.AnO(i3);
                if (interfaceC44543KyPAnO != null) {
                }
                c93934aXA0l2.A2V(c28256DSc);
                if (htzB0l == null) {
                }
                if (strA0E == null) {
                }
                if (listAeZ != null) {
                }
                return c93934aXA0l2.A2N();
            }
            i = 43;
        }
        htzB0l = htzA00.B0l(i);
        if (i4 != 13675) {
        }
        HTZ htzA0022 = htz;
        if (i4 != 13675) {
        }
        listAeZ = htzA0022.AeZ(i2);
        HTZ htzA00322 = htz;
        if (i4 == 13675) {
        }
        AbstractC165637oT.A12(c41681s6.A0C);
        C93934aX c93934aXA0l22 = AbstractC22354AkF.A0l(c41681s6, migColorScheme);
        boolean z222 = !z;
        c93934aXA0l22.A2Z(z222);
        c93934aXA0l22.A2a(z222);
        HTZ htzA00422 = htz;
        if (i4 != 13675) {
        }
        interfaceC44543KyPAnO = htzA00422.AnO(i3);
        if (interfaceC44543KyPAnO != null) {
        }
        c93934aXA0l22.A2V(c28256DSc);
        if (htzB0l == null) {
        }
        if (strA0E == null) {
        }
        if (listAeZ != null) {
        }
        return c93934aXA0l22.A2N();
    }
}
