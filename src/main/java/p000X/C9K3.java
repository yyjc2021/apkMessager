package p000X;

import android.content.Context;
import android.graphics.drawable.RippleDrawable;
import android.text.Layout;
import android.text.TextUtils;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.messages.Message;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* renamed from: X.9K3, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C9K3 extends C1H4 {
    public FbUserSession A00;
    public C9AF A01;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:64:0x0369 A[PHI: r36
      0x0369: PHI (r36v3 java.lang.String) = (r36v2 java.lang.String), (r36v4 java.lang.String) binds: [B:32:0x022b, B:34:0x0232] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // p000X.C1H4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C1GB render(C479229a c479229a) {
        C2H1 c2h1;
        Enum enumA0h;
        C1GB c1gbA2N;
        C119085j7 c119085j7A0y;
        String strA15;
        Object obj;
        C24750yX.A0G(c479229a, 0);
        C2JG c2jgA00 = C2JB.A00(c479229a, AYV.A00);
        FbUserSession fbUserSession = this.A00;
        Map map = (Map) c2jgA00.A00();
        C41681s6 c41681s6 = c479229a.A06;
        Context contextA00 = C41681s6.A00(c41681s6);
        C183248jn c183248jn = (C183248jn) C28231Dh.A01(contextA00, 68378);
        C9AF c9af = this.A01;
        MigColorScheme migColorSchemeA00 = c9af.A00();
        C181488gO c181488gO = c9af.A03;
        Message message = c181488gO.A03;
        C24750yX.A0B(message);
        InterfaceC22305AjS interfaceC22305AjS = c9af.A02;
        InterfaceC187018r0 interfaceC187018r0 = c9af.A04;
        ThreadKey threadKey = message.A0V;
        C8YU c8yu = c181488gO.A04;
        C24750yX.A0B(c8yu);
        C24750yX.A0G(fbUserSession, 1);
        AnonymousClass834 anonymousClass834A02 = c183248jn.A02(contextA00, fbUserSession, interfaceC22305AjS, message, c8yu, threadKey, interfaceC187018r0, C183208jj.A01(contextA00, fbUserSession), migColorSchemeA00, "ListDxmaComponent", false);
        long j = anonymousClass834A02 != null ? anonymousClass834A02.A00 : 0L;
        if (map != null && (obj = map.get(Long.valueOf(j))) != 0) {
            anonymousClass834A02 = obj;
        }
        Map map2 = (Map) c2jgA00.A00();
        C24750yX.A0C(contextA00);
        C183248jn c183248jn2 = (C183248jn) C28231Dh.A01(contextA00, 68378);
        C9AF c9af2 = this.A01;
        MigColorScheme migColorSchemeA002 = c9af2.A00();
        InterfaceC22305AjS interfaceC22305AjS2 = c9af2.A02;
        C181488gO c181488gO2 = c9af2.A03;
        Message message2 = c181488gO2.A03;
        C24750yX.A0B(message2);
        AnonymousClass271 anonymousClass271A0O = null;
        C183258jo c183258jo = new C183258jo(interfaceC22305AjS2);
        InterfaceC187018r0 interfaceC187018r02 = c9af2.A04;
        ThreadKey threadKey2 = message2.A0V;
        C8YU c8yu2 = c181488gO2.A04;
        C24750yX.A0B(c8yu2);
        List<AnonymousClass834> listA03 = c183248jn2.A03(contextA00, fbUserSession, interfaceC22305AjS2, message2, c8yu2, threadKey2, interfaceC187018r02, c183258jo, C183208jj.A01(contextA00, fbUserSession), migColorSchemeA002, "ListDxmaComponent", 2, false);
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
        C29X c29xA0d = AbstractC165607oQ.A0d(null, AbstractC165607oQ.A0q(num, 1.0f, 1));
        C9AF c9af3 = this.A01;
        RippleDrawable rippleDrawableA04 = AbstractC50172Iv.A04(0.0f, c9af3.A00().Az7(), c9af3.A00().AbE(), c9af3.A00().Az7());
        Integer num2 = C0RG.A00;
        C29X c29xA01 = C61692qy.A01(C61692qy.A01(AbstractC165637oT.A0I(C61672qw.A00(AbstractC165637oT.A0R(C61692qy.A01(c29xA0d, num2, rippleDrawableA04, 2), num, 2, AnonymousClass001.A1S(anonymousClass834A02)), num2, 100.0f, 0), 270.0d, 0), C0RG.A1G, new C22667ApT(35, anonymousClass834A02, c479229a, c2jgA00), 2), num, "android.widget.Button", 0);
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        C9AF c9af4 = this.A01;
        InterfaceC22305AjS interfaceC22305AjS3 = c9af4.A02;
        MigColorScheme migColorSchemeA003 = c9af4.A00();
        C138736ef c138736efAyI = interfaceC22305AjS3.AyI();
        if (c138736efAyI != null && (c119085j7A0y = c138736efAyI.A0y()) != null && (strA15 = AbstractC165607oQ.A15(c119085j7A0y)) != null) {
            int iA04 = AbstractC165607oQ.A04(c119085j7A0y);
            Integer numValueOf = Integer.valueOf(iA04);
            int iA05 = AbstractC165607oQ.A05(c119085j7A0y);
            float f = (numValueOf == null || Integer.valueOf(iA05) == null) ? 1.0f : iA05 / iA04;
            C41681s6 c41681s62 = c2h4A0V.A00;
            C84Z c84zA07 = C84Z.A07(c41681s62);
            c84zA07.A2P(this.A00);
            c84zA07.A2Q(migColorSchemeA003);
            C84Y c84y = c84zA07.A01;
            c84y.A09 = strA15;
            c84y.A04 = null;
            c84y.A00 = f;
            anonymousClass271A0O = AbstractC165647oU.A0O(c84zA07.A2N(), c41681s62, null, AbstractC165607oQ.A0t(num2, AbstractC165607oQ.A0f(-1), 2));
        }
        c2h4A0V.A00(anonymousClass271A0O);
        EnumC45451zD enumC45451zD = EnumC45451zD.A04;
        C29X c29xA00 = C61682qx.A00(null, C0RG.A07, 0, C18O.A05(enumC45451zD));
        C41681s6 c41681s63 = c2h4A0V.A00;
        C2H4 c2h4A0V2 = AbstractC165627oS.A0V(c41681s63);
        C41681s6 c41681s64 = c2h4A0V2.A00;
        C2H4 c2h4A0V3 = AbstractC165627oS.A0V(c41681s64);
        C41681s6 c41681s65 = c2h4A0V3.A00;
        C2H4 c2h4A0V4 = AbstractC165627oS.A0V(c41681s65);
        C9AF c9af5 = this.A01;
        String strA0q = ((HT4) c9af5.A02).A0q();
        C29T c29t = C29T.A0D;
        C29V c29v = C29V.A09;
        MigColorScheme migColorSchemeA004 = c9af5.A00();
        Layout.Alignment alignment = Layout.Alignment.ALIGN_CENTER;
        long jA05 = C18O.A05(enumC45451zD);
        Integer num3 = C0RG.A06;
        C29X c29xA002 = C61682qx.A00(null, num3, 0, jA05);
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        InterfaceC90634Ku interfaceC90634Ku = AbstractC43861wL.A03;
        EnumC49722Gy enumC49722Gy = EnumC49722Gy.A04;
        c2h4A0V4.A00(new C2H1(alignment, truncateAt, interfaceC90634Ku, null, c29xA002, null, enumC49722Gy, c29v, null, c29t, migColorSchemeA004, null, strA0q, null, strA0q, 1.0f, Float.MAX_VALUE, 2, true, false, true, false, false, false, false));
        C9AF c9af6 = this.A01;
        HT4 ht4 = (HT4) c9af6.A02;
        String strA0t = ht4.A0t(1752000145);
        if (strA0t == null) {
            strA0t = ht4.A0i();
            c2h1 = strA0t != null ? new C2H1(alignment, truncateAt, interfaceC90634Ku, null, AbstractC165637oT.A0O(null, num3, enumC45451zD.A00(), 0), null, enumC49722Gy, C29V.A0B, null, C29T.A02, c9af6.A00(), null, strA0t, null, strA0t, 1.0f, Float.MAX_VALUE, Integer.MAX_VALUE, true, false, true, false, false, false, false) : null;
        }
        AbstractC165627oS.A1G(c2h1, c41681s65, c2h4A0V4, c2h4A0V3);
        c2h4A0V2.A00(C2H5.A0S(c41681s64, c2h4A0V3));
        C9AF c9af7 = this.A01;
        c2h4A0V2.A00(AbstractC183168jf.A04((C183148jd) C1Y5.A00("com_facebook_messaging_xma_template_plugins_interfaces_bodyextra_GenericXmaBodyExtraSpec", "All", new Object[]{c9af7.A03, c9af7.A02, fbUserSession, c9af7.A00}), c41681s64, c9af7.A00()));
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
                C6GF c6gfA05 = C6GE.A05(c41681s64);
                c6gfA05.A2P(this.A00);
                c6gfA05.A29(AbstractC10760Rg.A0V("xc", i));
                EnumC34131dQ enumC34131dQ = anonymousClass8342.A01;
                C6GE c6ge = c6gfA05.A01;
                c6ge.A01 = enumC34131dQ;
                c6ge.A03 = anonymousClass8342.A03;
                c6gfA05.A2Q(this.A01.A00());
                CharSequence charSequence = anonymousClass8342.A05;
                if (charSequence == null) {
                    charSequence = "";
                }
                c6gfA05.A2R(charSequence);
                AbstractC165617oR.A1L(c6gfA05, new C22428AlS(5, anonymousClass8342, c2jgA00, c2h4A0V2, this));
                c6ge.A07 = anonymousClass8342.A07;
                c6gfA05.A0Y(1.0f);
                arrayListA1R2.add(c6gfA05.A2N());
                i = i2;
            }
            float fA02 = AbstractC165607oQ.A02(enumC45451zD);
            EnumC45451zD enumC45451zD2 = EnumC45451zD.A05;
            float fA022 = AbstractC165607oQ.A02(enumC45451zD2);
            float fA023 = AbstractC165607oQ.A02(enumC45451zD2);
            float fA024 = AbstractC165607oQ.A02(enumC45451zD);
            C118275hO c118275hOAzx = this.A01.A02.Azx();
            if (c118275hOAzx == null || (enumA0h = c118275hOAzx.A0h(EnumC1926096h.UNSET_OR_UNRECOGNIZED_ENUM_VALUE, -1889683925)) == null) {
                enumA0h = EnumC1926096h.HORIZONTAL_IF_POSSIBLE;
            }
            if (enumA0h == EnumC1926096h.ALWAYS_VERTICAL) {
                C22790Arh c22790ArhA05 = C22789Arg.A05(c41681s64);
                c22790ArhA05.A0q(100.0f);
                c22790ArhA05.A2O(fA023);
                c22790ArhA05.A10(fA02);
                Iterator it = arrayListA1R2.iterator();
                while (it.hasNext()) {
                    c22790ArhA05.A2Q(AbstractC165647oU.A0O((C1GB) it.next(), c41681s64, null, AbstractC165607oQ.A0q(num, 1.0f, 1)));
                }
                c22790ArhA05.A0s(fA024);
                c22790ArhA05.A0D();
                c1gbA2N = c22790ArhA05.A01;
                C24750yX.A0C(c1gbA2N);
            } else {
                C83P c83pA05 = C83O.A05(c41681s64);
                c83pA05.A2S(arrayListA1R2);
                c83pA05.A2Q(fA02);
                c83pA05.A2P(fA022);
                c83pA05.A2R(fA023);
                c83pA05.A0s(fA024);
                c1gbA2N = c83pA05.A2N();
            }
        }
        AbstractC165627oS.A1I(c1gbA2N, c41681s63, c2h4A0V2, c2h4A0V, c29xA00);
        return C2H5.A0F(c41681s6, c2h4A0V, c29xA01);
    }
}
