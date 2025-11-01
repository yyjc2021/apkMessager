package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.messages.Message;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.mig.scheme.schemes.LightColorScheme;
import com.google.common.collect.ImmutableList;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.TimeUnit;
import redex.C$StoreFenceHelper;

/* renamed from: X.9SB */
/* loaded from: classes5.dex */
public final class C9SB extends C94B {
    public C273418w A00;
    public C273418w A01;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:145:0x004f  */
    /* JADX WARN: Removed duplicated region for block: B:164:0x00a5  */
    /* JADX WARN: Removed duplicated region for block: B:179:0x00ef  */
    /* JADX WARN: Removed duplicated region for block: B:192:0x0122  */
    /* JADX WARN: Removed duplicated region for block: B:194:0x012b A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:199:0x013a  */
    /* JADX WARN: Removed duplicated region for block: B:204:0x014b A[PHI: r1 r4 r24
      0x014b: PHI (r1v12 X.HT4) = (r1v6 X.HT4), (r1v6 X.HT4), (r1v6 X.HT4), (r1v14 X.HT4) binds: [B:200:0x0143, B:201:0x0145, B:203:0x0149, B:198:0x0138] A[DONT_GENERATE, DONT_INLINE]
      0x014b: PHI (r4v3 boolean) = (r4v1 boolean), (r4v1 boolean), (r4v1 boolean), (r4v4 boolean) binds: [B:200:0x0143, B:201:0x0145, B:203:0x0149, B:198:0x0138] A[DONT_GENERATE, DONT_INLINE]
      0x014b: PHI (r24v2 java.lang.String) = (r24v0 java.lang.String), (r24v0 java.lang.String), (r24v0 java.lang.String), (r24v3 java.lang.String) binds: [B:200:0x0143, B:201:0x0145, B:203:0x0149, B:198:0x0138] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:206:0x014f  */
    /* JADX WARN: Removed duplicated region for block: B:208:0x0155 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:210:0x0159  */
    /* JADX WARN: Removed duplicated region for block: B:212:0x015d  */
    /* JADX WARN: Removed duplicated region for block: B:215:0x0169  */
    /* JADX WARN: Removed duplicated region for block: B:218:0x0187  */
    /* JADX WARN: Removed duplicated region for block: B:221:0x018d A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:225:0x01bc  */
    /* JADX WARN: Removed duplicated region for block: B:226:0x01bf  */
    /* JADX WARN: Removed duplicated region for block: B:227:0x01c2  */
    /* JADX WARN: Removed duplicated region for block: B:228:0x01c5  */
    /* JADX WARN: Removed duplicated region for block: B:234:0x01e2  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final C190438xx A00(FbUserSession fbUserSession, C41681s6 c41681s6, InterfaceC187048r6 interfaceC187048r6, InterfaceC22305AjS interfaceC22305AjS, C181488gO c181488gO, InterfaceC187018r0 interfaceC187018r0, Integer num, String str, boolean z, boolean z2, boolean z3, boolean z4) {
        MigColorScheme migColorSchemeA00;
        boolean z5;
        C9HD c9hd;
        String strA0t;
        String strA0t2;
        String strA0t3;
        boolean z6;
        HT4 ht4;
        String strA0q;
        boolean z7;
        boolean z8;
        int intValue;
        String strA0t4;
        Long lA0g;
        C119085j7 c119085j7A0y;
        C138736ef c138736efAyI = interfaceC22305AjS.AyI();
        String strA0t5 = null;
        String strA15 = (c138736efAyI == null || (c119085j7A0y = c138736efAyI.A0y()) == null) ? null : AbstractC165607oQ.A15(c119085j7A0y);
        EnumC190568yD enumC190568yDA01 = A01(interfaceC22305AjS);
        EnumC190568yD enumC190568yD = EnumC190568yD.A02;
        if (enumC190568yDA01 == enumC190568yD && enumC190568yDA01.hasTopCard && !z && strA15 == null && ((HT4) interfaceC22305AjS).A0q() == null) {
            return null;
        }
        if (interfaceC187048r6 == null || (migColorSchemeA00 = interfaceC187048r6.B0P()) == null) {
            migColorSchemeA00 = LightColorScheme.A00();
        }
        C118275hO c118275hOAzx = interfaceC22305AjS.Azx();
        Integer num2 = C0RG.A00;
        if (num != num2) {
            z5 = num != C0RG.A01;
        }
        AnonymousClass834 anonymousClass834A01 = ((C209089wn) C273418w.A0D(this.A00)).A01(fbUserSession, interfaceC22305AjS, c118275hOAzx != null ? c118275hOAzx.A11() : null, c181488gO, interfaceC187018r0, migColorSchemeA00, z5);
        AnonymousClass834 anonymousClass834A012 = z3 ? ((C209089wn) C273418w.A0D(this.A00)).A01(fbUserSession, interfaceC22305AjS, c118275hOAzx != null ? c118275hOAzx.A0y() : null, c181488gO, interfaceC187018r0, migColorSchemeA00, z5) : null;
        if (c118275hOAzx == null || (strA0t4 = c118275hOAzx.A0t(763714479)) == null || (lA0g = AbstractC18180ln.A0g(strA0t4)) == null) {
            c9hd = null;
        } else {
            long seconds = TimeUnit.MILLISECONDS.toSeconds(lA0g.longValue());
            if (num != num2) {
                boolean z9 = num == C0RG.A01;
                c9hd = new C9HD();
                c9hd.A00 = seconds;
                c9hd.A01 = z9;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            }
        }
        if (z && num == num2) {
            strA0t = AbstractC165617oR.A0u(c41681s6, c118275hOAzx != null ? c118275hOAzx.A0t(-330832521) : null, 2132031881);
        } else {
            if (c118275hOAzx == null) {
                strA0t = null;
                strA0t2 = null;
                strA0t3 = "";
                List listA0w = C18O.A0w(strA0t3, ", ", 0);
                ArrayList arrayListA0t = AnonymousClass001.A0t();
                for (Object obj : listA0w) {
                    if (((String) obj).length() != 0) {
                        arrayListA0t.add(obj);
                    }
                }
                int intValue2 = c118275hOAzx != null ? c118275hOAzx.getIntValue(-584298839) : 0;
                if (enumC190568yDA01 != enumC190568yD || z || (strA0q = (ht4 = (HT4) interfaceC22305AjS).A0q()) == null) {
                    z6 = false;
                    ht4 = (HT4) interfaceC22305AjS;
                    strA0q = ht4.A0q();
                    if (strA0q == null || c9hd != null) {
                        z7 = true;
                    } else {
                        z7 = false;
                        if (anonymousClass834A012 != null) {
                        }
                    }
                } else {
                    z6 = true;
                    if (strA15 != null) {
                    }
                }
                Integer numValueOf = z4 ? 0 : strA15 != null ? null : (z || z6) ? Integer.valueOf(migColorSchemeA00.AeB()) : Integer.valueOf(migColorSchemeA00.Ak5());
                if (!z7 || (!z && !z6)) {
                    z8 = z4;
                }
                String strA0i = ht4.A0i();
                if (c118275hOAzx != null) {
                    intValue = c118275hOAzx.getIntValue(-1297891331);
                    strA0t5 = c118275hOAzx.A0t(243764420);
                } else {
                    intValue = 3;
                }
                return new C190438xx(null, anonymousClass834A01, anonymousClass834A012, null, null, c9hd, enumC190568yDA01, z6 ? C28u.FLEX_START : C28u.CENTER, EnumC49622Gn.SPACE_BETWEEN, false, numValueOf, num, null, str, strA15, strA0q, strA0i, strA0t, strA0t5, strA0t2, arrayListA0t, (enumC190568yDA01 == EnumC190568yD.A03 && z7) ? AbstractC16250gj.A1H(0, 0, Integer.valueOf(migColorSchemeA00.AbE())) : C17700kr.A00, null, C18N.A0B(C1CO.A08(), 36601612512270192L), intValue, intValue2, z7, z8, z2);
            }
            strA0t = c118275hOAzx.A0t(-330832521);
        }
        if (c118275hOAzx != null) {
            strA0t2 = c118275hOAzx.A0t(2085014607);
            strA0t3 = c118275hOAzx.A0t(378574178);
            if (strA0t3 == null) {
            }
            List listA0w2 = C18O.A0w(strA0t3, ", ", 0);
            ArrayList arrayListA0t2 = AnonymousClass001.A0t();
            while (r5.hasNext()) {
            }
            if (c118275hOAzx != null) {
            }
            if (enumC190568yDA01 != enumC190568yD) {
                z6 = false;
                ht4 = (HT4) interfaceC22305AjS;
                strA0q = ht4.A0q();
                if (strA0q == null) {
                    z7 = true;
                }
            }
            if (z4) {
            }
            if (!z7) {
                if (z4) {
                }
            }
            String strA0i2 = ht4.A0i();
            if (c118275hOAzx != null) {
            }
            return new C190438xx(null, anonymousClass834A01, anonymousClass834A012, null, null, c9hd, enumC190568yDA01, z6 ? C28u.FLEX_START : C28u.CENTER, EnumC49622Gn.SPACE_BETWEEN, false, numValueOf, num, null, str, strA15, strA0q, strA0i2, strA0t, strA0t5, strA0t2, arrayListA0t2, (enumC190568yDA01 == EnumC190568yD.A03 && z7) ? AbstractC16250gj.A1H(0, 0, Integer.valueOf(migColorSchemeA00.AbE())) : C17700kr.A00, null, C18N.A0B(C1CO.A08(), 36601612512270192L), intValue, intValue2, z7, z8, z2);
        }
        strA0t2 = null;
        strA0t3 = "";
        List listA0w22 = C18O.A0w(strA0t3, ", ", 0);
        ArrayList arrayListA0t22 = AnonymousClass001.A0t();
        while (r5.hasNext()) {
        }
        if (c118275hOAzx != null) {
        }
        if (enumC190568yDA01 != enumC190568yD) {
        }
        if (z4) {
        }
        if (!z7) {
        }
        String strA0i22 = ht4.A0i();
        if (c118275hOAzx != null) {
        }
        return new C190438xx(null, anonymousClass834A01, anonymousClass834A012, null, null, c9hd, enumC190568yDA01, z6 ? C28u.FLEX_START : C28u.CENTER, EnumC49622Gn.SPACE_BETWEEN, false, numValueOf, num, null, str, strA15, strA0q, strA0i22, strA0t, strA0t5, strA0t2, arrayListA0t22, (enumC190568yDA01 == EnumC190568yD.A03 && z7) ? AbstractC16250gj.A1H(0, 0, Integer.valueOf(migColorSchemeA00.AbE())) : C17700kr.A00, null, C18N.A0B(C1CO.A08(), 36601612512270192L), intValue, intValue2, z7, z8, z2);
    }

    public static final EnumC190568yD A01(InterfaceC22305AjS interfaceC22305AjS) {
        C118285hP c118285hPA11;
        String strA16;
        C118275hO c118275hOAzx = interfaceC22305AjS.Azx();
        return (c118275hOAzx == null || (c118285hPA11 = c118275hOAzx.A11()) == null || (strA16 = AbstractC165607oQ.A16(c118285hPA11)) == null || strA16.hashCode() != -369553719 || !strA16.equals("xma_shared_album_viewer")) ? EnumC190568yD.A02 : C18N.A1X(C1CO.A08(), 2342163821059261286L) ? EnumC190568yD.A04 : EnumC190568yD.A03;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000X.C94B
    public C1GB A04(FbUserSession fbUserSession, C41681s6 c41681s6, InterfaceC187048r6 interfaceC187048r6, InterfaceC22305AjS interfaceC22305AjS, C181488gO c181488gO, InterfaceC187018r0 interfaceC187018r0) {
        boolean booleanValue;
        Enum enumA0h;
        MigColorScheme migColorSchemeA00;
        C2A9 c2a9A04;
        C24750yX.A0G(fbUserSession, 0);
        C18Q.A0W(c181488gO, interfaceC22305AjS, c41681s6);
        Message message = c181488gO.A03;
        InterfaceC22304AjR interfaceC22304AjR = message.A09;
        if (interfaceC22304AjR == 0) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        C118265hN c118265hNBG0 = interfaceC22304AjR.BG0();
        if (c118265hNBG0 == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        if (!interfaceC22305AjS.equals(c118265hNBG0)) {
            throw AnonymousClass001.A0P("Individual sub-attachments cannot be rendered as stacks");
        }
        String strA0m = ((HT4) interfaceC22304AjR).A0m();
        if (strA0m == null && (strA0m = message.A1f) == null) {
            strA0m = String.valueOf(System.identityHashCode(interfaceC22304AjR));
        }
        C118275hO c118275hOA0y = c118265hNBG0.A0y();
        int i = 0;
        if (c118275hOA0y != null) {
            booleanValue = c118275hOA0y.getBooleanValue(-418253892);
            enumA0h = c118275hOA0y.A0h(EnumC198349Yp.UNSET_OR_UNRECOGNIZED_ENUM_VALUE, -851461151);
        } else {
            booleanValue = false;
            enumA0h = null;
        }
        Integer num = (enumA0h == EnumC198349Yp.ERROR || (c2a9A04 = message.A04()) == C2A9.A0A) ? C0RG.A01 : (enumA0h == EnumC198349Yp.LOADING || enumA0h == EnumC198349Yp.PENDING || c2a9A04 == C2A9.A0M) ? C0RG.A00 : null;
        EnumC190568yD enumC190568yDA01 = A01(c118265hNBG0);
        boolean z = enumC190568yDA01.hasTopCard;
        int i2 = z ? 3 : 4;
        C09H c09h = new C09H(4);
        if (z) {
            c09h.add(A00(fbUserSession, c41681s6, interfaceC187048r6, c118265hNBG0, c181488gO, interfaceC187018r0, num, AbstractC10760Rg.A0Z(strA0m, "_0"), true, false, true, false));
        }
        ImmutableList immutableListA0z = c118265hNBG0.A0z();
        C24750yX.A0C(immutableListA0z);
        for (Object obj : AbstractC12100Xa.A0p(immutableListA0z, i2)) {
            int i3 = i + 1;
            if (i < 0) {
                AbstractC16250gj.A1L();
                throw C0RU.createAndThrow();
            }
            InterfaceC22305AjS interfaceC22305AjS2 = (InterfaceC22305AjS) obj;
            C24750yX.A0F(interfaceC22305AjS2);
            c09h.add(A00(fbUserSession, c41681s6, interfaceC187048r6, interfaceC22305AjS2, c181488gO, interfaceC187018r0, num, AbstractC10760Rg.A0P(strA0m, '_', i + 1), false, booleanValue, z, enumC190568yDA01.showShadowOnPhotos));
            i = i3;
        }
        BTI bti = new BTI(enumC190568yDA01.stackStyle, AbstractC12100Xa.A0j(AbstractC16950jO.A1P(c09h)));
        if (interfaceC187048r6 == null || (migColorSchemeA00 = interfaceC187048r6.B0P()) == null) {
            migColorSchemeA00 = LightColorScheme.A00();
        }
        return new C8y0(fbUserSession, bti, migColorSchemeA00, new C21376AKc(), null, null, null, null, null, null, null, null, null, new C22687Apn(10, c181488gO, this, fbUserSession, c118265hNBG0), null, false, false);
    }
}
