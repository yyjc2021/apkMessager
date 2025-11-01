package p000X;

import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.ViewAnimator;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.orca.R;
import com.facebook.orca.R$layout.C01932;
import com.facebook.payments.p093ui.DollarIconEditText;
import com.facebook.payments.p2p.messenger.core.thread.PaymentBubbleMediaView;
import com.facebook.payments.p2p.messenger.core.thread.PaymentBubbleThemeView;
import com.google.common.base.Platform;

/* renamed from: X.IUr, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C38676IUr extends AbstractC63432tz {
    public static final CallerContext A07 = CallerContext.A06(K4N.class);

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public Uri A00;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public FbUserSession A01;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C1D3 A02;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public MigColorScheme A03;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public String A04;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public String A05;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public String A06;

    public C38676IUr() {
        super("P2pPaymentXmaMediaRendererPlugin");
    }

    @Override // p000X.AbstractC63432tz
    public void A0r(C41681s6 c41681s6, InterfaceC49842Hl interfaceC49842Hl, C44301x5 c44301x5, C49852Hm c49852Hm, int i, int i2) {
        AbstractC53732aN.A03(c44301x5, this.A00 != null ? 1.0f : 1.7777778f, i, i2);
    }

    @Override // p000X.AbstractC63432tz
    public void A0t(C41681s6 c41681s6, InterfaceC49842Hl interfaceC49842Hl, Object obj) {
        View view = (View) obj;
        Uri uri = this.A00;
        String str = this.A06;
        String str2 = this.A04;
        String str3 = this.A05;
        MigColorScheme migColorScheme = this.A03;
        ViewAnimator viewAnimator = (ViewAnimator) AbstractC07540Bh.A02(view, R.id._name_removed__res_0x7f0b105e);
        AbstractC165617oR.A11(view, migColorScheme.CsG(new C2O6(migColorScheme.BHB(), -14408668)));
        if (uri != null) {
            viewAnimator.setDisplayedChild(0);
            ImageView imageView = (ImageView) AbstractC07540Bh.A02(viewAnimator, R.id._name_removed__res_0x7f0b10c4);
            imageView.setVisibility(0);
            AbstractC40456JEz.A00(uri, imageView, CallerContext.A06(C38993IeA.class), 0.0f, 0.0f, 0, 0);
        } else {
            ImageView imageViewA0P = AbstractC36436HSr.A0P(viewAnimator, R.id._name_removed__res_0x7f0b10c4);
            imageViewA0P.setVisibility(0);
            int iCsG = migColorScheme.CsG(new C2O6(migColorScheme.Az7(), migColorScheme.Az7()));
            AbstractC40456JEz.A00(null, imageViewA0P, A07, 1.0f, 2.0f, iCsG, iCsG);
        }
        DollarIconEditText dollarIconEditText = (DollarIconEditText) AbstractC07540Bh.A02(view, R.id._name_removed__res_0x7f0b177c);
        AbstractC22355AkG.A16(dollarIconEditText, migColorScheme);
        boolean zStringIsNullOrEmpty = Platform.stringIsNullOrEmpty(str3);
        if (zStringIsNullOrEmpty && Platform.stringIsNullOrEmpty(str2)) {
            dollarIconEditText.setVisibility(8);
        }
        if (!zStringIsNullOrEmpty) {
            dollarIconEditText.A03 = str3;
            DollarIconEditText.A01(dollarIconEditText);
        }
        if (!Platform.stringIsNullOrEmpty(str2)) {
            dollarIconEditText.A03(str2);
        }
        TextView textViewA0l = AbstractC36435HSq.A0l(view, R.id._name_removed__res_0x7f0b0dbf);
        if (TextUtils.isEmpty(str)) {
            textViewA0l.setVisibility(8);
            return;
        }
        textViewA0l.setVisibility(0);
        AbstractC22355AkG.A16(textViewA0l, migColorScheme);
        textViewA0l.setText(str);
    }

    @Override // p000X.AbstractC63432tz
    public void A0v(C41681s6 c41681s6, InterfaceC49842Hl interfaceC49842Hl, Object obj) {
        View view = (View) obj;
        AbstractC1286864n.A02(AbstractC07540Bh.A02(view, R.id._name_removed__res_0x7f0b10c4));
        ((PaymentBubbleThemeView) AbstractC07540Bh.A02(view, R.id._name_removed__res_0x7f0b10c7)).A00.A08(null, PaymentBubbleThemeView.A01);
        ((PaymentBubbleMediaView) AbstractC07540Bh.A02(view, R.id._name_removed__res_0x7f0b10c5)).A00.A08(null, PaymentBubbleMediaView.A01);
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x001c, code lost:
    
        if (r1.equals(r0) == false) goto L12;
     */
    @Override // p000X.AbstractC63432tz
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean A0z(C1GB c1gb, boolean z) {
        if (this != c1gb) {
            if (c1gb != null && getClass() == c1gb.getClass()) {
                C38676IUr c38676IUr = (C38676IUr) c1gb;
                String str = this.A04;
                String str2 = c38676IUr.A04;
                if (str == null) {
                    if (str2 != null) {
                        return false;
                    }
                }
                MigColorScheme migColorScheme = this.A03;
                MigColorScheme migColorScheme2 = c38676IUr.A03;
                if (migColorScheme != null) {
                    if (!migColorScheme.equals(migColorScheme2)) {
                        return false;
                    }
                } else if (migColorScheme2 != null) {
                    return false;
                }
                String str3 = this.A05;
                String str4 = c38676IUr.A05;
                if (str3 != null) {
                    if (!str3.equals(str4)) {
                        return false;
                    }
                } else if (str4 != null) {
                    return false;
                }
                FbUserSession fbUserSession = this.A01;
                FbUserSession fbUserSession2 = c38676IUr.A01;
                if (fbUserSession != null) {
                    if (!fbUserSession.equals(fbUserSession2)) {
                        return false;
                    }
                } else if (fbUserSession2 != null) {
                    return false;
                }
                C1D3 c1d3 = this.A02;
                C1D3 c1d32 = c38676IUr.A02;
                if (c1d3 != null) {
                    if (!c1d3.equals(c1d32)) {
                        return false;
                    }
                } else if (c1d32 != null) {
                    return false;
                }
                String str5 = this.A06;
                String str6 = c38676IUr.A06;
                if (str5 != null) {
                    if (!str5.equals(str6)) {
                        return false;
                    }
                } else if (str6 != null) {
                    return false;
                }
                Uri uri = this.A00;
                Uri uri2 = c38676IUr.A00;
                if (uri != null) {
                    if (!uri.equals(uri2)) {
                        return false;
                    }
                } else if (uri2 != null) {
                    return false;
                }
            }
            return false;
        }
        return true;
    }

    @Override // p000X.C1GB
    public boolean canMeasure() {
        return true;
    }

    @Override // p000X.C1GB
    public EnumC472725y getMountType() {
        return EnumC472725y.VIEW;
    }

    @Override // p000X.C1GB
    public boolean isPureRender() {
        return true;
    }

    @Override // p000X.C1GB
    public Object onCreateMountContent(Context context) {
        return LayoutInflater.from(context).inflate(C01932._name_removed__res_0x7f1e05dc, (ViewGroup) null);
    }
}
