package p000X;

import android.content.Context;
import android.content.res.Resources;
import android.text.Spannable;
import android.text.style.StyleSpan;
import android.view.View;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.messaging.business.inboxads.common.InboxAdsData;
import com.facebook.messaging.business.inboxads.renderstate.InboxAdsPostclickRenderState;
import com.facebook.mig.scheme.interfaces.MigColorScheme;

/* loaded from: classes8.dex */
public final class IT7 extends AbstractC63432tz {

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public FbUserSession A00;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public InboxAdsData A01;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C40985JaF A02;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public MigColorScheme A03;

    public IT7() {
        super("InboxAdsPostClickTruncatingDescriptionComponent");
    }

    @Override // p000X.AbstractC63432tz
    public Object A0l(C89744Gn c89744Gn, Object obj) {
        C65K c65k;
        int i = c89744Gn.A01;
        if (i != -1351902487) {
            if (i == -1048037474) {
                C1GB.A04(c89744Gn, obj);
                return null;
            }
            if (i == 466811311) {
                C27632Cyy c27632Cyy = (C27632Cyy) obj;
                boolean zA1b = AbstractC165617oR.A1b(c89744Gn.A03, 0);
                View view = c27632Cyy.A00;
                AccessibilityNodeInfoCompat accessibilityNodeInfoCompat = c27632Cyy.A02;
                C0U5 c0u5 = c27632Cyy.A01;
                AbstractC93764aE.A0k(2, view, accessibilityNodeInfoCompat, c0u5);
                c0u5.A0Z(view, accessibilityNodeInfoCompat);
                if (zA1b) {
                    accessibilityNodeInfoCompat.A0L(true);
                    accessibilityNodeInfoCompat.A0A(C0QJ.A08);
                    return null;
                }
                AbstractC36437HSs.A1L(accessibilityNodeInfoCompat);
            }
            return null;
        }
        C1GF c1gf = c89744Gn.A00;
        C4AQ c4aq = c1gf.A01;
        C41681s6 c41681s6 = c1gf.A00;
        IX9 ix9 = (IX9) AbstractC165617oR.A0K(c41681s6);
        C40985JaF c40985JaF = ((IT7) c4aq).A02;
        boolean z = ix9.A01;
        boolean z2 = ix9.A00;
        C24750yX.A0G(c40985JaF, 1);
        if (z) {
            if (c41681s6.A02 != null) {
                c41681s6.A0S(AbstractC22359AkK.A0N(), "updateState:InboxAdsPostClickTruncatingDescriptionComponent.updateTruncation");
            }
            if (z2) {
                c65k = C65K.A08;
            } else {
                c40985JaF.A01();
                c65k = C65K.A06;
            }
        } else {
            c65k = C65K.A0N;
        }
        c40985JaF.A03(c65k, 0);
        return null;
    }

    @Override // p000X.AbstractC63432tz
    public C1GB A0m(C41681s6 c41681s6) throws Resources.NotFoundException {
        Spannable spannableA00;
        IX9 ix9 = (IX9) AbstractC165617oR.A0K(c41681s6);
        FbUserSession fbUserSession = this.A00;
        InboxAdsData inboxAdsData = this.A01;
        MigColorScheme migColorScheme = this.A03;
        InboxAdsPostclickRenderState inboxAdsPostclickRenderState = (InboxAdsPostclickRenderState) c41681s6.A0L(InboxAdsPostclickRenderState.class);
        boolean z = ix9.A01;
        boolean z2 = ix9.A00;
        AbstractC165637oT.A1P(fbUserSession, inboxAdsData, inboxAdsPostclickRenderState);
        C208579ve c208579ve = (C208579ve) AbstractC272018e.A05(69062);
        Context context = c41681s6.A0C;
        if (!z) {
            String str = inboxAdsData.A0G;
            C24750yX.A0F(migColorScheme);
            spannableA00 = c208579ve.A00(migColorScheme, str);
        } else if (z2) {
            String str2 = inboxAdsData.A0G;
            String string = context.getResources().getString(2132026178);
            C24750yX.A0F(migColorScheme);
            spannableA00 = AbstractC36439HSu.A0E(c208579ve, migColorScheme, str2, string);
        } else {
            String str3 = inboxAdsData.A0G;
            String string2 = context.getResources().getString(2132026179);
            C24750yX.A0F(migColorScheme);
            CharSequence charSequenceA04 = AbstractC42005Jtd.A04(new StyleSpan(1), JTW.A00(inboxAdsPostclickRenderState.A02, inboxAdsPostclickRenderState.A03), str3, string2);
            if (charSequenceA04 == null) {
                charSequenceA04 = AbstractC165607oQ.A0A(str3);
            }
            spannableA00 = c208579ve.A00(migColorScheme, charSequenceA04);
        }
        C24750yX.A0F(spannableA00);
        C2HE c2heA0h = AbstractC22359AkK.A0h(c41681s6, migColorScheme, spannableA00, 0);
        c2heA0h.A2L(spannableA00);
        c2heA0h.A2U();
        c2heA0h.A2c();
        c2heA0h.A2H(true);
        c2heA0h.A2v(true);
        c2heA0h.A2C("InboxAdsPostClickTruncatingDescriptionComponent");
        c2heA0h.A0S();
        AbstractC165607oQ.A1N(c2heA0h, c41681s6, IT7.class, "InboxAdsPostClickTruncatingDescriptionComponent");
        c2heA0h.A1h(c41681s6.A0G(IT7.class, "InboxAdsPostClickTruncatingDescriptionComponent", AbstractC93744aC.A1a(z), 466811311));
        return c2heA0h.A2N();
    }

    @Override // p000X.AbstractC63432tz
    public /* bridge */ /* synthetic */ AbstractC64162vT A0n() {
        return new IX9();
    }

    @Override // p000X.AbstractC63432tz
    public void A0w(C41681s6 c41681s6, AbstractC64162vT abstractC64162vT) throws Resources.NotFoundException {
        IX9 ix9 = (IX9) abstractC64162vT;
        C1287464t c1287464t = new C1287464t();
        InboxAdsData inboxAdsData = this.A01;
        InboxAdsPostclickRenderState inboxAdsPostclickRenderState = (InboxAdsPostclickRenderState) c41681s6.A0L(InboxAdsPostclickRenderState.class);
        C18P.A1K(inboxAdsData, inboxAdsPostclickRenderState);
        AbstractC272018e.A05(69062);
        boolean zA05 = AbstractC42005Jtd.A05(JTW.A00(inboxAdsPostclickRenderState.A02, inboxAdsPostclickRenderState.A03), inboxAdsData.A0G, AbstractC165607oQ.A09(c41681s6).getString(2132026179));
        Boolean boolValueOf = Boolean.valueOf(zA05);
        c1287464t.A00 = boolValueOf;
        if (boolValueOf != null) {
            ix9.A01 = zA05;
        }
        ix9.A00 = false;
    }

    @Override // p000X.AbstractC63432tz
    public boolean A0y() {
        return true;
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        return new Object[]{this.A02, this.A03, this.A01, this.A00};
    }

    @Override // p000X.C1GB
    public /* bridge */ /* synthetic */ C1GB makeShallowCopy() {
        return super.makeShallowCopy();
    }
}
