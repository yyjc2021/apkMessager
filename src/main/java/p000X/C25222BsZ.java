package p000X;

import android.graphics.drawable.Drawable;
import android.net.Uri;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.messaging.highlightstab.model.HighlightsAttachmentContent;
import com.facebook.messaging.highlightstab.model.HighlightsFeedContent;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.orca.R;
import com.facebook.orca.R$dimen.C01882;
import kotlin.jvm.functions.Function1;
import redex.C$StoreFenceHelper;

/* renamed from: X.BsZ */
/* loaded from: classes6.dex */
public final class C25222BsZ extends C1H4 {
    public static final CallerContext A0C = CallerContext.A0B("HighlightsFeedSingleMediaAttachmentComponent");
    public final int A00;
    public final FbUserSession A01;
    public final C22485AmP A02;
    public final C22711AqC A03;
    public final HighlightsAttachmentContent A04;
    public final HighlightsFeedContent A05;
    public final MigColorScheme A06;
    public final Function1 A07;
    public final boolean A08;
    public final C29X A09;
    public final boolean A0A;
    public final boolean A0B;

    public C25222BsZ(FbUserSession fbUserSession, C29X c29x, C22485AmP c22485AmP, C22711AqC c22711AqC, HighlightsAttachmentContent highlightsAttachmentContent, HighlightsFeedContent highlightsFeedContent, MigColorScheme migColorScheme, Function1 function1, int i, boolean z, boolean z2, boolean z3) {
        C24750yX.A0G(fbUserSession, 1);
        AbstractC22363AkO.A1V(migColorScheme, highlightsAttachmentContent, highlightsFeedContent, c22485AmP, c22711AqC);
        C24750yX.A0G(function1, 7);
        this.A01 = fbUserSession;
        this.A06 = migColorScheme;
        this.A04 = highlightsAttachmentContent;
        this.A05 = highlightsFeedContent;
        this.A02 = c22485AmP;
        this.A03 = c22711AqC;
        this.A07 = function1;
        this.A09 = c29x;
        this.A08 = z;
        this.A00 = i;
        this.A0B = z2;
        this.A0A = z3;
    }

    private final C9ML A05(FbUserSession fbUserSession, BTS bts, InterfaceC881248q interfaceC881248q) {
        HighlightsAttachmentContent highlightsAttachmentContent = this.A04;
        String str = highlightsAttachmentContent.A0B;
        String str2 = highlightsAttachmentContent.A0E;
        if (str2 == null) {
            throw AnonymousClass001.A0O();
        }
        double dA00 = DB4.A00(highlightsAttachmentContent);
        String strA01 = DB4.A01(interfaceC881248q, highlightsAttachmentContent, this.A05, 0, false);
        C22496Ama c22496AmaA00 = C22496Ama.A00(bts, this, interfaceC881248q, 38);
        Function1 function1 = this.A07;
        boolean z = this.A0B;
        C18O.A1L(fbUserSession, 1, str);
        Uri uriA04 = null;
        try {
            uriA04 = C0C4.A04(str2);
        } catch (SecurityException | UnsupportedOperationException unused) {
        }
        C9ML c9ml = new C9ML();
        c9ml.A02 = fbUserSession;
        c9ml.A01 = uriA04;
        c9ml.A05 = str;
        c9ml.A00 = dA00;
        c9ml.A04 = strA01;
        c9ml.A08 = true;
        c9ml.A06 = c22496AmaA00;
        c9ml.A07 = function1;
        c9ml.A03 = bts;
        c9ml.A09 = z;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c9ml;
    }

    /* JADX WARN: Removed duplicated region for block: B:62:0x0054  */
    @Override // p000X.C1H4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C1GB render(C479229a c479229a) {
        C1GB c1gbA0E;
        int i;
        C1GB c1gbA0E2;
        C24750yX.A0G(c479229a, 0);
        BTS bts = new BTS(C5EN.A00(c479229a, C29324Dqn.A00), C2JB.A00(c479229a, C29325Dqo.A00));
        float fA01 = AbstractC480329m.A01(c479229a).A01(AbstractC22363AkO.A02(c479229a, R.integer._name_removed__res_0x7f0c0021));
        Drawable drawable = (Drawable) C2J4.A00(c479229a, new C29104DnD(this, fA01, 0), new Object[0]);
        HighlightsAttachmentContent highlightsAttachmentContent = this.A04;
        Integer num = highlightsAttachmentContent.A03;
        int i2 = CLM.A06.value;
        if (num != null) {
            if (num.intValue() == i2 && this.A0A) {
                String str = highlightsAttachmentContent.A0I;
                if (str != null) {
                    int length = str.length();
                    i = C01882._name_removed__res_0x7f190019;
                    if (length == 0) {
                        i = C01882._name_removed__res_0x7f19001b;
                    }
                }
                long jA05 = AbstractC480029j.A05(c479229a, i);
                C41681s6 c41681s6 = c479229a.A06;
                C2GO c2goA00 = C2GL.A00(c41681s6);
                c2goA00.A1Q(drawable);
                Integer num2 = highlightsAttachmentContent.A00;
                int i3 = CLM.A09.value;
                if (num2 == null || num2.intValue() != i3) {
                    C53E c53eA06 = C53C.A06(c41681s6);
                    C53G c53gA0P = AbstractC165627oS.A0P();
                    float fA012 = AbstractC480329m.A01(c479229a).A01(AbstractC22363AkO.A02(c479229a, R.integer._name_removed__res_0x7f0c0021));
                    AbstractC22358AkJ.A19(c53eA06, c53gA0P, C53U.A01(fA012, fA012, fA012, fA012));
                    c53eA06.A0T();
                    c53eA06.A0H();
                    String str2 = highlightsAttachmentContent.A0E;
                    if (str2 == null) {
                        throw AnonymousClass001.A0O();
                    }
                    Uri uriA04 = null;
                    try {
                        uriA04 = C0C4.A04(str2);
                    } catch (SecurityException | UnsupportedOperationException unused) {
                    }
                    c53eA06.A2P(uriA04);
                    c53eA06.A2O((float) DB4.A00(highlightsAttachmentContent));
                    c53eA06.A15(0);
                    AbstractC165617oR.A1L(c53eA06, C22383Akj.A0B(c479229a, this, 16));
                    c53eA06.A2L(DB4.A01(c479229a, highlightsAttachmentContent, this.A05, this.A00, this.A08));
                    c1gbA0E2 = AbstractC165617oR.A0E(c53eA06);
                } else {
                    c1gbA0E2 = A05(this.A01, bts, c479229a);
                }
                c2goA00.A2P(c1gbA0E2);
                C2GM c2gmA2N = c2goA00.A2N();
                C29Y c29y = C29X.A02;
                return C2H5.A0F(c41681s6, AbstractC22360AkL.A0O(c2gmA2N, c41681s6), C61682qx.A00(C61682qx.A00(AbstractC165637oT.A0K(AbstractC22360AkL.A0T(AbstractC165637oT.A0S(AbstractC165637oT.A0P(null, C0RG.A00, 0), C0RG.A0Y, C2GD.RELATIVE), 0, AbstractC480029j.A03(c479229a)), AbstractC22353AkE.A0l(0, AbstractC480029j.A04(c479229a)), 0, jA05), C0RG.A15, 0, AbstractC480029j.A05(c479229a, C01882._name_removed__res_0x7f19010f)), C0RG.A0u, 0, AbstractC480029j.A05(c479229a, C01882._name_removed__res_0x7f19009c)));
            }
            if (num.intValue() == i2) {
                num = highlightsAttachmentContent.A00;
            }
        }
        C41681s6 c41681s62 = c479229a.A06;
        C2GO c2goA002 = C2GL.A00(c41681s62);
        AbstractC49322Fi.A00(c2goA002, this.A09);
        c2goA002.A1Q(drawable);
        int i4 = CLM.A09.value;
        if (num == null || num.intValue() != i4) {
            C53G c53gA0E = AbstractC165607oQ.A0E();
            AbstractC165607oQ.A1J(c53gA0E, fA01);
            C53E c53eA062 = C53C.A06(c41681s62);
            String str3 = highlightsAttachmentContent.A0E;
            if (str3 == null) {
                throw AnonymousClass001.A0O();
            }
            Uri uriA042 = null;
            try {
                uriA042 = C0C4.A04(str3);
            } catch (SecurityException | UnsupportedOperationException unused2) {
            }
            c53eA062.A2P(uriA042);
            c53eA062.A0V((float) DB4.A00(highlightsAttachmentContent));
            c53eA062.A2T(A0C);
            AbstractC165617oR.A1L(c53eA062, C22383Akj.A0B(c479229a, this, 15));
            c53eA062.A1g(AbstractC165607oQ.A0b(new C22370AkW(this, 22)));
            AbstractC165617oR.A18(c53eA062, c53gA0E);
            c53eA062.A2L(DB4.A01(c479229a, highlightsAttachmentContent, this.A05, this.A00, this.A08));
            c1gbA0E = AbstractC165617oR.A0E(c53eA062);
        } else {
            c1gbA0E = A05(this.A01, bts, c479229a);
        }
        c2goA002.A2P(c1gbA0E);
        return c2goA002.A2N();
    }
}
