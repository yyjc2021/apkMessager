package p000X;

import android.content.res.Resources;
import android.text.Spannable;
import android.text.TextUtils;
import android.text.style.StyleSpan;
import android.view.View;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.messaging.business.inboxads.common.InboxAdsData;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;

/* loaded from: classes8.dex */
public final class IT9 extends AbstractC63432tz {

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
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public JVD A03;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public MigColorScheme A04;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public boolean A05;

    public IT9() {
        super("InboxAdsWelcomeMessageComponent");
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // p000X.AbstractC63432tz
    public Object A0l(C89744Gn c89744Gn, Object obj) {
        C65K c65k;
        switch (c89744Gn.A01) {
            case -1823397085:
                C4AQ c4aq = c89744Gn.A00.A01;
                float f = ((C2KK) obj).A00;
                IT9 it9 = (IT9) c4aq;
                boolean z = it9.A05;
                JVD jvd = it9.A03;
                if (f >= 100.0f && jvd != null) {
                    String string = C65K.A0S.toString();
                    if (!z) {
                        jvd.A00.A05.add(string);
                    }
                    jvd.A00(string);
                    return null;
                }
                return null;
            case -1351902487:
                C1GF c1gf = c89744Gn.A00;
                C4AQ c4aq2 = c1gf.A01;
                C41681s6 c41681s6 = c1gf.A00;
                IX8 ix8 = (IX8) AbstractC165617oR.A0K(c41681s6);
                C40985JaF c40985JaF = ((IT9) c4aq2).A02;
                boolean z2 = ix8.A01;
                boolean z3 = ix8.A00;
                if (z2) {
                    if (c41681s6.A02 != null) {
                        c41681s6.A0S(AbstractC22359AkK.A0N(), "updateState:InboxAdsWelcomeMessageComponent.updateTruncation");
                    }
                    if (z3) {
                        c65k = C65K.A09;
                    } else {
                        c40985JaF.A01();
                        c65k = C65K.A07;
                    }
                } else {
                    c65k = C65K.A0S;
                }
                c40985JaF.A03(c65k, 0);
                return null;
            case -1048037474:
                C1GB.A04(c89744Gn, obj);
                return null;
            case 466811311:
                C27632Cyy c27632Cyy = (C27632Cyy) obj;
                boolean zA1b = AbstractC165617oR.A1b(c89744Gn.A03, 0);
                View view = c27632Cyy.A00;
                AccessibilityNodeInfoCompat accessibilityNodeInfoCompat = c27632Cyy.A02;
                c27632Cyy.A01.A0Z(view, accessibilityNodeInfoCompat);
                if (!zA1b) {
                    AbstractC36437HSs.A1L(accessibilityNodeInfoCompat);
                    return null;
                }
                accessibilityNodeInfoCompat.A0L(true);
                accessibilityNodeInfoCompat.A0A(C0QJ.A08);
                return null;
            default:
                return null;
        }
    }

    @Override // p000X.AbstractC63432tz
    public C1GB A0m(C41681s6 c41681s6) throws Resources.NotFoundException {
        Spannable spannableA00;
        IX8 ix8 = (IX8) AbstractC165617oR.A0K(c41681s6);
        InboxAdsData inboxAdsData = this.A01;
        MigColorScheme migColorScheme = this.A04;
        boolean z = ix8.A01;
        boolean z2 = ix8.A00;
        C208579ve c208579ve = (C208579ve) AbstractC272018e.A05(69062);
        String str = inboxAdsData.A0J;
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        if (z) {
            Resources resourcesA09 = AbstractC165607oQ.A09(c41681s6);
            if (z2) {
                spannableA00 = AbstractC36439HSu.A0E(c208579ve, migColorScheme, str, resourcesA09.getString(2132026178));
            } else {
                CharSequence charSequenceA04 = AbstractC42005Jtd.A04(new StyleSpan(1), JTW.A00(140, 3), str, resourcesA09.getString(2132026179));
                if (charSequenceA04 == null) {
                    charSequenceA04 = AbstractC165607oQ.A0A(str);
                }
                spannableA00 = c208579ve.A00(migColorScheme, charSequenceA04);
            }
        } else {
            spannableA00 = c208579ve.A00(migColorScheme, str);
        }
        C2HE c2heA0h = AbstractC22359AkK.A0h(c41681s6, migColorScheme, spannableA00, 0);
        c2heA0h.A2L(spannableA00);
        c2heA0h.A2U();
        c2heA0h.A2c();
        c2heA0h.A2H(true);
        c2heA0h.A2v(true);
        c2heA0h.A2C("InboxAdsWelcomeMessageComponent");
        c2heA0h.A0S();
        AbstractC165607oQ.A1N(c2heA0h, c41681s6, IT9.class, "InboxAdsWelcomeMessageComponent");
        c2heA0h.A1k(c41681s6.A0E(IT9.class, "InboxAdsWelcomeMessageComponent", -1823397085));
        c2heA0h.A1h(c41681s6.A0G(IT9.class, "InboxAdsWelcomeMessageComponent", AbstractC93744aC.A1a(z), 466811311));
        c2heA0h.A0P();
        c2heA0h.A0y(12.0f);
        return c2heA0h.A2N();
    }

    @Override // p000X.AbstractC63432tz
    public /* bridge */ /* synthetic */ AbstractC64162vT A0n() {
        return new IX8();
    }

    /* JADX WARN: Removed duplicated region for block: B:6:0x0044  */
    @Override // p000X.AbstractC63432tz
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void A0w(C41681s6 c41681s6, AbstractC64162vT abstractC64162vT) {
        boolean z;
        IX8 ix8 = (IX8) abstractC64162vT;
        C1287464t c1287464t = new C1287464t();
        FbUserSession fbUserSession = this.A00;
        InboxAdsData inboxAdsData = this.A01;
        AbstractC272018e.A05(69062);
        boolean zA05 = AbstractC42005Jtd.A05(JTW.A00(140, 3), inboxAdsData.A0J, AbstractC165607oQ.A09(c41681s6).getString(2132026179));
        AbstractC272018e.A05(147704);
        if (zA05) {
            z = ((MobileConfigUnsafeContext) C1CO.A0B(fbUserSession, 0)).Ac5(36310731572184351L, false);
        }
        Boolean boolValueOf = Boolean.valueOf(z);
        c1287464t.A00 = boolValueOf;
        if (boolValueOf != null) {
            ix8.A01 = boolValueOf.booleanValue();
        }
        ix8.A00 = false;
    }

    @Override // p000X.AbstractC63432tz
    public boolean A0y() {
        return true;
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        return new Object[]{this.A02, this.A04, this.A01, this.A00, this.A03, Boolean.valueOf(this.A05)};
    }

    @Override // p000X.C1GB
    public /* bridge */ /* synthetic */ C1GB makeShallowCopy() {
        return super.makeShallowCopy();
    }
}
