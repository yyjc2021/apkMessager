package p000X;

import android.R;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.graphservice.tree.TreeJNI;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.messaging.model.messages.Message;
import com.facebook.messaging.threadview.scheme.interfaces.ThreadViewColorScheme;
import java.util.BitSet;
import redex.C$StoreFenceHelper;

/* renamed from: X.9QA */
/* loaded from: classes5.dex */
public final class C9QA extends AbstractC63432tz {
    public static final CallerContext A06 = CallerContext.A0B("ShareAttachmentComponentSpec");

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public FbUserSession A00;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public InterfaceC22305AjS A01;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public Message A02;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public InterfaceC21979Adc A03;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public ThreadViewColorScheme A04;

    @Comparable(type = 3)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public boolean A05;

    public C9QA() {
        super("ShareAttachmentComponent");
    }

    public static C195219Iu A05(C41681s6 c41681s6) {
        C9QA c9qa = new C9QA();
        C195219Iu c195219Iu = new C195219Iu(c9qa, c41681s6, 0, 0);
        c195219Iu.A03 = new String[]{"actionHandler", "colorScheme", "fbUserSession", "message", "showingVideo", "storyAttachment"};
        BitSet bitSetA1D = AbstractC93734aB.A1D(6);
        c195219Iu.A02 = bitSetA1D;
        c195219Iu.A01 = c9qa;
        c195219Iu.A00 = c41681s6;
        bitSetA1D.clear();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c195219Iu;
    }

    public static C197009Pt A06(FbUserSession fbUserSession, C183048jR c183048jR, C41681s6 c41681s6, ThreadViewColorScheme threadViewColorScheme, boolean z, boolean z2) {
        if (z || c183048jR == null) {
            return null;
        }
        String strA0k = c183048jR.A0k();
        if (AbstractC29281Ij.A0A(strA0k)) {
            return null;
        }
        C195359Ji c195359JiA05 = C197009Pt.A05(c41681s6);
        c195359JiA05.A2O(fbUserSession);
        c195359JiA05.A2Q(C29T.A04);
        c195359JiA05.A2P(C29V.A0B);
        C197009Pt c197009Pt = c195359JiA05.A01;
        c197009Pt.A01 = 6;
        c197009Pt.A00 = ((AbstractC88894Cm) c195359JiA05).A02.A01(2.0f);
        c195359JiA05.A2S(strA0k);
        c195359JiA05.A0g(14.0f);
        c195359JiA05.A0s(3.0f);
        c195359JiA05.A2R(threadViewColorScheme.A0E);
        if (z2) {
            AbstractC93744aC.A1D(c195359JiA05, EnumC45451zD.A03);
        }
        return C195359Ji.A06(c195359JiA05);
    }

    public static C197009Pt A07(FbUserSession fbUserSession, C41681s6 c41681s6, ThreadViewColorScheme threadViewColorScheme, String str, boolean z) {
        if (AbstractC29281Ij.A0A(str)) {
            return null;
        }
        C195359Ji c195359JiA05 = C197009Pt.A05(c41681s6);
        c195359JiA05.A2O(fbUserSession);
        c195359JiA05.A2Q(C29T.A04);
        c195359JiA05.A2P(C29V.A0B);
        c195359JiA05.A01.A01 = 1;
        c195359JiA05.A2S(str);
        c195359JiA05.A0y(3.0f);
        c195359JiA05.A2R(threadViewColorScheme.A0E);
        if (z) {
            AbstractC93744aC.A1D(c195359JiA05, EnumC45451zD.A03);
        }
        return C195359Ji.A06(c195359JiA05);
    }

    public static C197009Pt A08(FbUserSession fbUserSession, C41681s6 c41681s6, ThreadViewColorScheme threadViewColorScheme, String str, boolean z) {
        if (AbstractC29281Ij.A0A(str)) {
            return null;
        }
        C195359Ji c195359JiA05 = C197009Pt.A05(c41681s6);
        c195359JiA05.A2O(fbUserSession);
        c195359JiA05.A2S(str);
        c195359JiA05.A2Q(C29T.A0E);
        c195359JiA05.A2P(C29V.A09);
        c195359JiA05.A01.A00 = ((AbstractC88894Cm) c195359JiA05).A02.A01(2.0f);
        c195359JiA05.A0g(16.0f);
        AbstractC165617oR.A1D(c195359JiA05, EnumC45451zD.A04);
        c195359JiA05.A2R(threadViewColorScheme.A0E);
        if (z) {
            AbstractC93744aC.A1D(c195359JiA05, EnumC45451zD.A03);
        }
        return C195359Ji.A06(c195359JiA05);
    }

    @Override // p000X.AbstractC63432tz
    public Object A0l(C89744Gn c89744Gn, Object obj) {
        int i = c89744Gn.A01;
        if (i != -1351902487) {
            if (i == -1048037474) {
                C1GB.A04(c89744Gn, obj);
            }
            return null;
        }
        C4AQ c4aq = c89744Gn.A00.A01;
        View view = ((C4b5) obj).A00;
        Message message = (Message) c89744Gn.A03[0];
        C9QA c9qa = (C9QA) c4aq;
        c9qa.A03.BQx(view, c9qa.A00, c9qa.A01, message);
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000X.AbstractC63432tz
    public C1GB A0m(C41681s6 c41681s6) {
        String strA0q;
        String strA0k;
        boolean z;
        String str;
        Uri uriA04;
        C26u c26uA01;
        AnonymousClass273 anonymousClass273A01;
        C119085j7 c119085j7A0y;
        String strA15;
        TreeJNI treeJNIA0L;
        FbUserSession fbUserSession = this.A00;
        InterfaceC22305AjS interfaceC22305AjS = this.A01;
        boolean z2 = this.A05;
        Message message = this.A02;
        ThreadViewColorScheme threadViewColorScheme = this.A04;
        AbstractC272018e.A05(66794);
        C272118f.A01(115031);
        K4Z k4z = (K4Z) C272118f.A01(115091);
        C138736ef c138736efAyI = interfaceC22305AjS.AyI();
        if (c138736efAyI == null || !"Video".equals(c138736efAyI.getTypeName()) || (treeJNIA0L = c138736efAyI.A0L(106164915, C58462jc.class, 1307891402)) == null || !treeJNIA0L.getBooleanValue(-103505974)) {
            strA0q = ((HT4) interfaceC22305AjS).A0q();
            C138726ee c138726eeBEp = interfaceC22305AjS.BEp();
            strA0k = c138726eeBEp == null ? null : c138726eeBEp.A0k();
            z = false;
            str = null;
        } else {
            HT4 ht4 = (HT4) c138736efAyI.A0Q(C58462jc.class, 918849899);
            strA0q = ht4 == null ? null : ht4.A0k();
            HT4 ht4A0J = C18N.A0J(c138736efAyI, C58462jc.class, 106164915, 1307891402);
            strA0k = ht4A0J == null ? null : ht4A0J.A0l();
            str = "facebook.com/watch";
            z = true;
        }
        C183048jR c183048jRAje = interfaceC22305AjS.Aje();
        if (c138736efAyI == null || (c119085j7A0y = c138736efAyI.A0y()) == null || (strA15 = AbstractC165607oQ.A15(c119085j7A0y)) == null) {
            uriA04 = null;
        } else {
            try {
                uriA04 = C0C4.A04(strA15);
            } catch (SecurityException | UnsupportedOperationException unused) {
                uriA04 = null;
            }
        }
        C26u c26uA012 = C26D.A01(c41681s6, null, 0);
        c26uA012.A0x(12.0f);
        if (z2 || uriA04 == null) {
            c26uA01 = null;
        } else {
            c26uA01 = C26D.A01(c41681s6, null, 0);
            C53E c53eA06 = C53C.A06(c41681s6);
            AbstractC165617oR.A18(c53eA06, AbstractC165627oS.A0P());
            c53eA06.A2P(uriA04);
            c53eA06.A2T(A06);
            c53eA06.A2O(1.9f);
            c53eA06.A0D();
            c26uA01.A2P(c53eA06.A00);
        }
        c26uA012.A2O(c26uA01);
        c26uA012.A1a(c41681s6.A0F(C9QA.class, "ShareAttachmentComponent", new Object[]{message}));
        if (!z || k4z == null) {
            anonymousClass273A01 = null;
        } else {
            Drawable drawableA05 = k4z.A05(c41681s6.A0C, AbstractC40402JCt.A00(SY2.ALC), EnumC40079Izt.SIZE_20, EnumC40081Izv.FILLED);
            C2GG c2ggA05 = C2GF.A05(c41681s6);
            c2ggA05.A2T(drawableA05);
            c2ggA05.A2R(R.color.white);
            c2ggA05.A1t(AnonymousClass277.ALL, 8.0f);
            C64X c64x = new C64X(threadViewColorScheme.A0E.AjM());
            c64x.CxJ(true);
            anonymousClass273A01 = AbstractC474926y.A01(c41681s6, null);
            anonymousClass273A01.A2U();
            anonymousClass273A01.A2V();
            C49312Fh c49312FhA0g = AbstractC165607oQ.A0g(c64x, c41681s6, 0);
            c49312FhA0g.A0h(36.0f);
            c49312FhA0g.A0g(36.0f);
            anonymousClass273A01.A2O(c49312FhA0g);
            c2ggA05.A0R();
            anonymousClass273A01.A2O(c2ggA05);
            AbstractC93744aC.A1E(anonymousClass273A01, EnumC45451zD.A04);
            AbstractC165617oR.A1J(anonymousClass273A01, EnumC45451zD.A03, AnonymousClass277.RIGHT);
        }
        c26uA012.A15(threadViewColorScheme.A0D);
        if (anonymousClass273A01 == null) {
            c26uA012.A2P(A08(fbUserSession, c41681s6, threadViewColorScheme, strA0q, true));
            c26uA012.A2P(A06(fbUserSession, c183048jRAje, c41681s6, threadViewColorScheme, z2, true));
            c26uA012.A2P(A07(fbUserSession, c41681s6, threadViewColorScheme, strA0k, true));
            c26uA012.A2P(A07(fbUserSession, c41681s6, threadViewColorScheme, str, true));
        } else {
            AnonymousClass273 anonymousClass273A012 = AbstractC474926y.A01(c41681s6, null);
            anonymousClass273A012.A2R(C28u.FLEX_START);
            anonymousClass273A012.A2O(anonymousClass273A01);
            C26u c26uA013 = C26D.A01(c41681s6, null, 0);
            c26uA013.A2P(A08(fbUserSession, c41681s6, threadViewColorScheme, strA0q, false));
            c26uA013.A2P(A06(fbUserSession, c183048jRAje, c41681s6, threadViewColorScheme, z2, false));
            c26uA013.A2P(A07(fbUserSession, c41681s6, threadViewColorScheme, strA0k, false));
            c26uA013.A2P(A07(fbUserSession, c41681s6, threadViewColorScheme, str, false));
            anonymousClass273A012.A2O(c26uA013);
            AbstractC93744aC.A1D(anonymousClass273A012, EnumC45451zD.A03);
            c26uA012.A2O(anonymousClass273A012);
        }
        return c26uA012.A00;
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        return new Object[]{this.A03, this.A04, this.A00, this.A02, Boolean.valueOf(this.A05), this.A01};
    }
}
