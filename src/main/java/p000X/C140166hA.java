package p000X;

import android.app.Application;
import android.content.Context;
import android.graphics.drawable.RippleDrawable;
import android.text.Layout;
import android.text.TextUtils;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.messages.Message;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* renamed from: X.6hA */
/* loaded from: classes4.dex */
public final class C140166hA extends C94B implements InterfaceC184578mD {
    public C0X0 A00;

    @Override // p000X.C94B
    public C1GB A04(final FbUserSession fbUserSession, C41681s6 c41681s6, InterfaceC187048r6 interfaceC187048r6, InterfaceC22305AjS interfaceC22305AjS, C181488gO c181488gO, InterfaceC187018r0 interfaceC187018r0) {
        C24750yX.A0G(fbUserSession, 0);
        C24750yX.A0G(c181488gO, 1);
        C24750yX.A0G(interfaceC22305AjS, 2);
        C24750yX.A0G(c41681s6, 3);
        Context applicationContext = c41681s6.A0C.getApplicationContext();
        if (applicationContext == null) {
            C24750yX.A0K(applicationContext, "null cannot be cast to non-null type android.app.Application");
            throw C0RU.createAndThrow();
        }
        final C96D c96d = new C96D((Application) applicationContext, this.A00, fbUserSession, interfaceC187048r6, interfaceC22305AjS, c181488gO, interfaceC187018r0);
        return new C1H4(fbUserSession, c96d) { // from class: X.96C
            public final FbUserSession A00;
            public final C96D A01;

            {
                this.A00 = fbUserSession;
                this.A01 = c96d;
            }

            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Removed duplicated region for block: B:112:0x048b A[PHI: r41
              0x048b: PHI (r41v4 java.lang.String) = (r41v3 java.lang.String), (r41v5 java.lang.String) binds: [B:64:0x030b, B:66:0x0312] A[DONT_GENERATE, DONT_INLINE]] */
            /* JADX WARN: Removed duplicated region for block: B:121:0x04c6  */
            /* JADX WARN: Removed duplicated region for block: B:123:0x04cd  */
            /* JADX WARN: Removed duplicated region for block: B:129:0x04da  */
            /* JADX WARN: Removed duplicated region for block: B:130:0x04df  */
            /* JADX WARN: Removed duplicated region for block: B:36:0x01d2  */
            @Override // p000X.C1H4
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public C1GB render(C479229a c479229a) {
                AnonymousClass271 anonymousClass271A0O;
                Enum enumA0h;
                C1GB c1gbA2N;
                CharSequence charSequenceA00;
                float f;
                C119085j7 c119085j7A0y;
                Object obj;
                C24750yX.A0G(c479229a, 0);
                C2JG c2jgA00 = C2JB.A00(c479229a, C96W.A00);
                FbUserSession fbUserSession2 = this.A00;
                Map map = (Map) c2jgA00.A00();
                C41681s6 c41681s62 = c479229a.A06;
                Context contextA00 = C41681s6.A00(c41681s62);
                C183248jn c183248jn = (C183248jn) C28231Dh.A01(contextA00, 68378);
                C96D c96d2 = this.A01;
                C181488gO c181488gO2 = c96d2.A04;
                ThreadSummary threadSummary = c181488gO2.A05;
                boolean zA0C = C2TH.A0C(threadSummary);
                MigColorScheme migColorSchemeA02 = c96d2.A02();
                Message message = c181488gO2.A03;
                C24750yX.A0B(message);
                InterfaceC22305AjS interfaceC22305AjS2 = c96d2.A03;
                InterfaceC187018r0 interfaceC187018r02 = c96d2.A05;
                ThreadKey threadKey = message.A0V;
                C8YU c8yu = c181488gO2.A04;
                C24750yX.A0B(c8yu);
                C24750yX.A0G(fbUserSession2, 1);
                AnonymousClass834 anonymousClass834A02 = c183248jn.A02(contextA00, fbUserSession2, interfaceC22305AjS2, message, c8yu, threadKey, interfaceC187018r02, C183208jj.A01(contextA00, fbUserSession2), migColorSchemeA02, "StandardDxmaComponent", zA0C);
                long j = anonymousClass834A02 != null ? anonymousClass834A02.A00 : 0L;
                if (map != null && (obj = map.get(Long.valueOf(j))) != 0) {
                    anonymousClass834A02 = obj;
                }
                Map map2 = (Map) c2jgA00.A00();
                C24750yX.A0C(contextA00);
                List<AnonymousClass834> listA03 = ((C183248jn) C28231Dh.A01(contextA00, 68378)).A03(contextA00, fbUserSession2, interfaceC22305AjS2, message, c8yu, threadKey, interfaceC187018r02, new C183258jo(interfaceC22305AjS2), C183208jj.A01(contextA00, fbUserSession2), c96d2.A02(), "StandardDxmaComponent", 3, C2TH.A0C(threadSummary));
                if (map2 != null) {
                    ArrayList arrayListA1R = AnonymousClass177.A1R(listA03);
                    for (AnonymousClass834 anonymousClass834 : listA03) {
                        Object obj2 = map2.get(Long.valueOf(anonymousClass834.A00));
                        if (obj2 != 0) {
                            anonymousClass834 = obj2;
                        }
                        arrayListA1R.add(anonymousClass834);
                    }
                    listA03 = arrayListA1R;
                }
                C29Y c29y = C29X.A02;
                Integer num = C0RG.A01;
                C29X c29xA00 = C61672qw.A00(null, num, 1.0f, 1);
                RippleDrawable rippleDrawableA04 = AbstractC50172Iv.A04(0.0f, c96d2.A02().Az7(), c96d2.A02().AbE(), c96d2.A02().Az7());
                Integer num2 = C0RG.A00;
                C29X c29xA01 = C61692qy.A01(C61692qy.A01(C61672qw.A00(AbstractC165637oT.A0R(C61692qy.A01(c29xA00, num2, rippleDrawableA04, 2), num, 2, AnonymousClass001.A1S(anonymousClass834A02)), num2, 100.0f, 0), C0RG.A1G, new C22667ApT(36, anonymousClass834A02, c479229a, c2jgA00), 2), num, "android.widget.Button", 0);
                C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s62);
                MigColorScheme migColorSchemeA022 = c96d2.A02();
                InterfaceC187048r6 interfaceC187048r62 = c96d2.A02;
                C96V c96v = (C96V) AbstractC272018e.A05(66590);
                C41681s6 c41681s63 = c2h4A0V.A00;
                C24750yX.A0G(migColorSchemeA022, 3);
                Integer numA00 = ((C183078jU) C273418w.A0D(c96v.A00)).A00(interfaceC22305AjS2, c181488gO2);
                AnonymousClass271 anonymousClass271A0p = null;
                if (numA00 != null) {
                    int iIntValue = numA00.intValue();
                    Context context = c41681s63.A0C;
                    C138736ef c138736efAyI = interfaceC22305AjS2.AyI();
                    if (c138736efAyI != null && (c119085j7A0y = c138736efAyI.A0y()) != null) {
                        int iA05 = AbstractC165607oQ.A05(c119085j7A0y);
                        Integer numValueOf = Integer.valueOf(iA05);
                        int iA04 = AbstractC165607oQ.A04(c119085j7A0y);
                        Integer numValueOf2 = Integer.valueOf(iA04);
                        if (numValueOf != null && numValueOf2 != null && Math.abs(iA05) > 0.01f && Math.abs(iA04) > 0.01f) {
                            f = iA05 / iA04;
                        }
                        C1GB c1gbA00 = ((C183108jY) C1Y5.A00("com_facebook_messaging_xma_template_plugins_interfaces_media_GenericXmaMediaSpec", "All", new Object[]{context, c181488gO2, interfaceC22305AjS2, fbUserSession2, interfaceC187048r62, Float.valueOf(f), null})).A00(c41681s63, migColorSchemeA022, iIntValue);
                        if (c1gbA00 != null) {
                        }
                    } else if (iIntValue == 2 || iIntValue == 3 || iIntValue == 5) {
                        f = 1.3333334f;
                        C1GB c1gbA002 = ((C183108jY) C1Y5.A00("com_facebook_messaging_xma_template_plugins_interfaces_media_GenericXmaMediaSpec", "All", new Object[]{context, c181488gO2, interfaceC22305AjS2, fbUserSession2, interfaceC187048r62, Float.valueOf(f), null})).A00(c41681s63, migColorSchemeA022, iIntValue);
                        anonymousClass271A0O = c1gbA002 != null ? AbstractC165647oU.A0O(c1gbA002, c41681s63, null, AbstractC165607oQ.A0t(num2, AbstractC165607oQ.A0f(-1), 2)) : null;
                    } else {
                        f = 2.0f;
                        if (iIntValue == 8) {
                        }
                        C1GB c1gbA0022 = ((C183108jY) C1Y5.A00("com_facebook_messaging_xma_template_plugins_interfaces_media_GenericXmaMediaSpec", "All", new Object[]{context, c181488gO2, interfaceC22305AjS2, fbUserSession2, interfaceC187048r62, Float.valueOf(f), null})).A00(c41681s63, migColorSchemeA022, iIntValue);
                        if (c1gbA0022 != null) {
                        }
                    }
                }
                c2h4A0V.A00(anonymousClass271A0O);
                EnumC45451zD enumC45451zD = EnumC45451zD.A04;
                C29X c29xA002 = C61682qx.A00(null, C0RG.A07, 0, C18O.A05(enumC45451zD));
                C2H4 c2h4A0V2 = AbstractC165627oS.A0V(c41681s63);
                C26T c26tA04 = null;
                if (c96d2.A03()) {
                    EnumC49622Gn enumC49622Gn = c96d2.A04() ? EnumC49622Gn.FLEX_START : EnumC49622Gn.CENTER;
                    C41681s6 c41681s64 = c2h4A0V2.A00;
                    C2H4 c2h4A0V3 = AbstractC165627oS.A0V(c41681s64);
                    if (c96d2.A04()) {
                        C83F c83f = new C83F(fbUserSession2, c96d2.A02(), C96D.A01(interfaceC22305AjS2, c96d2), null, AbstractC165637oT.A05(c2h4A0V3, 40.0d), false, false);
                        C44301x5 c44301x5 = new C44301x5();
                        C41681s6 c41681s65 = c2h4A0V3.A00;
                        c83f.measure(c41681s65, 0, 0, c44301x5);
                        AnonymousClass271 anonymousClass271A0O2 = c44301x5.A01 > 0 ? AbstractC165647oU.A0O(c83f, c41681s65, C61672qw.A00(C61672qw.A00(null, num, 0.0f, 1), C0RG.A0C, 0.0f, 1), AbstractC165607oQ.A0s(C0RG.A09, 0, C18O.A05(enumC45451zD))) : null;
                        c2h4A0V3.A00(anonymousClass271A0O2);
                        C41681s6 c41681s66 = c2h4A0V3.A00;
                        C2H4 c2h4A0V4 = AbstractC165627oS.A0V(c41681s66);
                        Layout.Alignment alignment = c96d2.A04() ? Layout.Alignment.ALIGN_NORMAL : Layout.Alignment.ALIGN_CENTER;
                        C29T c29t = c96d2.A04() ? C29T.A0C : C29T.A0D;
                        Integer numA002 = ((C183078jU) AbstractC272018e.A05(68373)).A00(interfaceC22305AjS2, c181488gO2);
                        if (numA002 == null || numA002.intValue() != 17 || C96D.A00(interfaceC22305AjS2, c96d2) == null) {
                            charSequenceA00 = C96D.A00(interfaceC22305AjS2, c96d2);
                        } else {
                            Context contextA002 = C41681s6.A00(c2h4A0V4.A00);
                            String strValueOf = String.valueOf(C96D.A00(interfaceC22305AjS2, c96d2));
                            MigColorScheme migColorSchemeA023 = c96d2.A02();
                            C118275hO c118275hOAzx = interfaceC22305AjS2.Azx();
                            charSequenceA00 = C22727AqX.A00(contextA002, migColorSchemeA023, strValueOf, C18O.A1W(c118275hOAzx != null ? c118275hOAzx.A0h(EnumC142696ls.UNSET_OR_UNRECOGNIZED_ENUM_VALUE, -1224923567) : null, EnumC142696ls.VERIFIED_FOOTER));
                        }
                        C29V c29v = C29V.A09;
                        MigColorScheme migColorSchemeA024 = c96d2.A02();
                        CharSequence charSequenceA002 = C96D.A00(interfaceC22305AjS2, c96d2);
                        long jA05 = C18O.A05(enumC45451zD);
                        Integer num3 = C0RG.A06;
                        C29X c29xA003 = C61682qx.A00(null, num3, 0, jA05);
                        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
                        InterfaceC90634Ku interfaceC90634Ku = AbstractC43861wL.A03;
                        EnumC49722Gy enumC49722Gy = EnumC49722Gy.A04;
                        c2h4A0V4.A00(new C2H1(alignment, truncateAt, interfaceC90634Ku, null, c29xA003, null, enumC49722Gy, c29v, null, c29t, migColorSchemeA024, null, charSequenceA00, null, charSequenceA002, 1.0f, Float.MAX_VALUE, 2, true, false, true, false, false, false, false));
                        HT4 ht4 = (HT4) interfaceC22305AjS2;
                        String strA0t = ht4.A0t(1752000145);
                        if (strA0t == null) {
                            strA0t = ht4.A0i();
                            C2H1 c2h1 = null;
                            if (strA0t != null) {
                                c2h1 = new C2H1(c96d2.A04() ? Layout.Alignment.ALIGN_NORMAL : Layout.Alignment.ALIGN_CENTER, truncateAt, interfaceC90634Ku, null, AbstractC165637oT.A0O(null, num3, enumC45451zD.A00(), 0), null, enumC49722Gy, C29V.A0B, null, C29T.A04, c96d2.A02(), null, strA0t, null, strA0t, 1.0f, Float.MAX_VALUE, Integer.MAX_VALUE, true, false, true, false, false, false, false);
                            }
                            AbstractC165627oS.A1G(c2h1, c41681s66, c2h4A0V4, c2h4A0V3);
                            anonymousClass271A0p = C2H5.A0p(c41681s64, c2h4A0V3, enumC49622Gn);
                        }
                    }
                }
                c2h4A0V2.A00(anonymousClass271A0p);
                C118275hO c118275hOAzx2 = interfaceC22305AjS2.Azx();
                if (c118275hOAzx2 != null && (c118275hOAzx2.A0t(1422522263) != null || c118275hOAzx2.getIntValue(1858589342) > 0)) {
                    c26tA04 = AbstractC183168jf.A04((C183148jd) C1Y5.A00("com_facebook_messaging_xma_template_plugins_interfaces_bodyextra_GenericXmaBodyExtraSpec", "All", new Object[]{c181488gO2, interfaceC22305AjS2, fbUserSession2, c96d2.A00}), c2h4A0V2.A00, c96d2.A02());
                }
                c2h4A0V2.A00(c26tA04);
                if (listA03.isEmpty()) {
                    c1gbA2N = null;
                } else {
                    ArrayList arrayListA1R2 = AnonymousClass177.A1R(listA03);
                    int i = 0;
                    for (Object obj3 : listA03) {
                        int i2 = i + 1;
                        if (i < 0) {
                            AbstractC16250gj.A1L();
                            throw C0RU.createAndThrow();
                        }
                        AnonymousClass834 anonymousClass8342 = (AnonymousClass834) obj3;
                        C6GF c6gfA05 = C6GE.A05(c2h4A0V2.A00);
                        c6gfA05.A2P(fbUserSession2);
                        c6gfA05.A29(AbstractC10760Rg.A0V("xc", i));
                        EnumC34131dQ enumC34131dQ = anonymousClass8342.A01;
                        C6GE c6ge = c6gfA05.A01;
                        c6ge.A01 = enumC34131dQ;
                        c6ge.A03 = anonymousClass8342.A03;
                        c6gfA05.A2Q(c96d2.A02());
                        CharSequence charSequence = anonymousClass8342.A05;
                        if (charSequence == null) {
                            charSequence = "";
                        }
                        c6gfA05.A2R(charSequence);
                        c6gfA05.A1a(new C49332Fj(new C22428AlS(6, anonymousClass8342, c2jgA00, c2h4A0V2, this)));
                        c6ge.A07 = anonymousClass8342.A07;
                        c6gfA05.A0Y(1.0f);
                        arrayListA1R2.add(c6gfA05.A2N());
                        i = i2;
                    }
                    float fA02 = AbstractC165607oQ.A02(enumC45451zD);
                    EnumC45451zD enumC45451zD2 = EnumC45451zD.A05;
                    float fA022 = AbstractC165607oQ.A02(enumC45451zD2);
                    float fA023 = AbstractC165607oQ.A02(enumC45451zD2);
                    float fA024 = (c96d2.A03() || (c118275hOAzx2 != null && (c118275hOAzx2.A0t(1422522263) != null || c118275hOAzx2.getIntValue(1858589342) > 0))) ? AbstractC165607oQ.A02(enumC45451zD) : 0.0f;
                    if (c118275hOAzx2 == null || (enumA0h = c118275hOAzx2.A0h(EnumC1926096h.UNSET_OR_UNRECOGNIZED_ENUM_VALUE, -1889683925)) == null) {
                        enumA0h = EnumC1926096h.HORIZONTAL_IF_POSSIBLE;
                    }
                    if (enumA0h == EnumC1926096h.ALWAYS_VERTICAL) {
                        C41681s6 c41681s67 = c2h4A0V2.A00;
                        C22790Arh c22790ArhA05 = C22789Arg.A05(c41681s67);
                        c22790ArhA05.A0q(100.0f);
                        c22790ArhA05.A2O(fA023);
                        c22790ArhA05.A10(fA02);
                        Iterator it = arrayListA1R2.iterator();
                        while (it.hasNext()) {
                            c22790ArhA05.A2Q(AbstractC165647oU.A0O((C1GB) it.next(), c41681s67, null, AbstractC165607oQ.A0q(num, 1.0f, 1)));
                        }
                        c22790ArhA05.A0s(fA024);
                        c22790ArhA05.A0D();
                        c1gbA2N = c22790ArhA05.A01;
                        C24750yX.A0C(c1gbA2N);
                    } else {
                        C83P c83pA05 = C83O.A05(c2h4A0V2.A00);
                        c83pA05.A2S(arrayListA1R2);
                        c83pA05.A2Q(fA02);
                        c83pA05.A2P(fA022);
                        c83pA05.A2R(fA023);
                        c83pA05.A0s(fA024);
                        c1gbA2N = c83pA05.A2N();
                    }
                }
                AbstractC165627oS.A1I(c1gbA2N, c41681s63, c2h4A0V2, c2h4A0V, c29xA002);
                return C2H5.A0F(c41681s62, c2h4A0V, c29xA01);
            }
        };
    }

    @Override // p000X.InterfaceC184578mD
    public void CzK(C0X0 c0x0) {
        this.A00 = c0x0;
    }
}
