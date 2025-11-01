package p000X;

import android.graphics.Typeface;
import android.graphics.drawable.ColorDrawable;
import android.net.Uri;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.xapp.messaging.threadview.theme.custom.model.ThreadThemeInfo;

/* renamed from: X.Bv3, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C25341Bv3 extends AbstractC63432tz {

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public FbUserSession A00;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C27772D3i A01;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public ThreadKey A02;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public CXl A03;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public ThreadThemeInfo A04;

    @Comparable(type = 3)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public boolean A05;

    public C25341Bv3() {
        super("ThemeCustomizationPickerRichListItemComponent");
    }

    @Override // p000X.AbstractC63432tz
    public C45111yW A0k(C41681s6 c41681s6, C45111yW c45111yW) {
        return AbstractC165637oT.A0W(c45111yW);
    }

    @Override // p000X.AbstractC63432tz
    public Object A0l(C89744Gn c89744Gn, Object obj) {
        int i = c89744Gn.A01;
        if (i == -1048037474) {
            C1GB.A04(c89744Gn, obj);
            return null;
        }
        if (i == -235350043) {
            C25341Bv3 c25341Bv3 = (C25341Bv3) c89744Gn.A00.A01;
            FbUserSession fbUserSession = c25341Bv3.A00;
            ThreadThemeInfo threadThemeInfo = c25341Bv3.A04;
            CXl cXl = c25341Bv3.A03;
            ThreadKey threadKey = c25341Bv3.A02;
            C18Q.A0W(fbUserSession, threadThemeInfo, cXl);
            cXl.A00(fbUserSession, threadKey, threadThemeInfo);
        }
        return null;
    }

    @Override // p000X.AbstractC63432tz
    public C1GB A0m(C41681s6 c41681s6) {
        C1GB c25030BpL;
        C1GB c1gbA0S;
        C1GB c1gbA0S2;
        C1GB c1gbA2N;
        ThreadThemeInfo threadThemeInfo = this.A04;
        C27772D3i c27772D3i = this.A01;
        boolean z = this.A05;
        boolean zA0Q = C24750yX.A0Q(0, c41681s6, threadThemeInfo);
        C24750yX.A0G(c27772D3i, 2);
        AnonymousClass273 anonymousClass273A01 = AbstractC474926y.A01(c41681s6, null);
        anonymousClass273A01.A1a(!z ? c41681s6.A0E(C25341Bv3.class, "ThemeCustomizationPickerRichListItemComponent", -235350043) : null);
        anonymousClass273A01.A0T();
        anonymousClass273A01.A0g(72.0f);
        anonymousClass273A01.A10(c27772D3i.A01);
        ColorDrawable colorDrawableA06 = AbstractC22352AkD.A06(0);
        ColorDrawable colorDrawableA062 = AbstractC22352AkD.A06(0);
        C53G c53gA0F = AbstractC22364AkP.A0F();
        InterfaceC84623wX interfaceC84623wX = InterfaceC84623wX.A05;
        c53gA0F.A01(interfaceC84623wX);
        c53gA0F.A07(AbstractC22352AkD.A06(threadThemeInfo.A08));
        c53gA0F.A0M = zA0Q;
        c53gA0F.A0E = interfaceC84623wX;
        C53F c53fA0G = AbstractC22352AkD.A0G(c53gA0F);
        AnonymousClass273 anonymousClass273A012 = AbstractC474926y.A01(c41681s6, null);
        anonymousClass273A012.A0L();
        anonymousClass273A012.A0a(72.0f);
        anonymousClass273A012.A1t(AnonymousClass277.END, c27772D3i.A00);
        C28u c28u = C28u.CENTER;
        anonymousClass273A012.A2R(c28u);
        Uri uri = threadThemeInfo.A0X;
        if (uri != null) {
            C53E c53eA06 = AbstractC22354AkF.A06(uri, c41681s6);
            c53eA06.A0a(50.0f);
            c53eA06.A0p(50.0f);
            c53eA06.A2R(c53fA0G);
            c25030BpL = AbstractC22352AkD.A0F(c53eA06);
            C24750yX.A0C(c25030BpL);
        } else {
            c25030BpL = new C25030BpL(D4D.A01.A00(AbstractC69073Ef.A00(threadThemeInfo), AbstractC81593qX.A04(AbstractC22358AkJ.A0E(c41681s6), 50.0f)), colorDrawableA06, colorDrawableA062, C29X.A02, c41681s6.A0E.A01(50.0f), false);
        }
        anonymousClass273A012.A2P(c25030BpL);
        AbstractC22352AkD.A1K(anonymousClass273A012, anonymousClass273A01);
        AnonymousClass273 anonymousClass273A013 = AbstractC474926y.A01(c41681s6, null);
        anonymousClass273A013.A2R(c28u);
        anonymousClass273A013.A0g(72.0f);
        C26u c26uA01 = C26D.A01(c41681s6, null, 0);
        String str = threadThemeInfo.A0f;
        C24750yX.A0C(str);
        int i = c27772D3i.A0E;
        float f = c27772D3i.A06;
        Typeface typeface = c27772D3i.A0O;
        if (str.equals("")) {
            c1gbA0S = null;
        } else {
            AnonymousClass273 anonymousClass273A00 = AbstractC474926y.A00(c41681s6);
            C2IM c2imA0h = AbstractC165607oQ.A0h(c41681s6, str, 0);
            c2imA0h.A2l(zA0Q ? 1 : 0);
            c2imA0h.A2o(i);
            c2imA0h.A2j(f);
            c2imA0h.A2v(typeface);
            c2imA0h.A2y(AbstractC43861wL.A03);
            c2imA0h.A30(C29W.A04);
            c1gbA0S = AbstractC22352AkD.A0S(c2imA0h.A2N(), anonymousClass273A00);
        }
        c26uA01.A2P(c1gbA0S);
        String str2 = threadThemeInfo.A0h;
        if (str2 == null) {
            str2 = "";
        }
        int i2 = c27772D3i.A0C;
        float f2 = c27772D3i.A05;
        Typeface typeface2 = c27772D3i.A0N;
        if (str2.equals("")) {
            c1gbA0S2 = null;
        } else {
            AnonymousClass273 anonymousClass273A002 = AbstractC474926y.A00(c41681s6);
            C2IM c2imA0h2 = AbstractC165607oQ.A0h(c41681s6, str2, 0);
            c2imA0h2.A2l(2);
            c2imA0h2.A2o(i2);
            c2imA0h2.A2j(f2);
            c2imA0h2.A2v(typeface2);
            c2imA0h2.A2y(AbstractC43861wL.A03);
            c2imA0h2.A30(C29W.A04);
            c1gbA0S2 = AbstractC22352AkD.A0S(c2imA0h2.A2N(), anonymousClass273A002);
        }
        c26uA01.A2P(c1gbA0S2);
        c26uA01.A0Y(1.0f);
        AbstractC22352AkD.A1H(c26uA01, anonymousClass273A013);
        if (z) {
            C49312Fh c49312FhA0g = AbstractC165607oQ.A0g(c27772D3i.A0R, c41681s6, 0);
            c49312FhA0g.A2L(AbstractC165617oR.A0u(c41681s6, str, 2132021274));
            c49312FhA0g.A0L();
            c49312FhA0g.A1o(c28u);
            c49312FhA0g.A0w(16.0f);
            c1gbA2N = c49312FhA0g.A2N();
        } else {
            c1gbA2N = null;
        }
        anonymousClass273A013.A2P(c1gbA2N);
        anonymousClass273A013.A0Y(1.0f);
        anonymousClass273A013.A0Z(1.0f);
        AbstractC22352AkD.A1K(anonymousClass273A013, anonymousClass273A01);
        return anonymousClass273A01.A00;
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        return new Object[]{this.A00, Boolean.valueOf(this.A05), this.A01, this.A03, this.A02, this.A04};
    }
}
