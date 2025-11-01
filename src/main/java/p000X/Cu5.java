package p000X;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.text.SpannableString;
import android.text.style.URLSpan;
import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.orca.R$drawable.C01903;
import redex.C$StoreFenceHelper;

/* loaded from: classes6.dex */
public final class Cu5 {
    /* JADX WARN: Removed duplicated region for block: B:64:0x00f4  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0134  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x0136  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final C25205BsH A00(Context context, View.OnClickListener onClickListener, View.OnClickListener onClickListener2, FbUserSession fbUserSession) {
        int i;
        int i2;
        int i3;
        int i4;
        C18O.A1K(fbUserSession, 0, context);
        C24750yX.A0G(onClickListener, 3);
        AbstractC272018e.A05(67833);
        C45761zk c45761zkA0O = AbstractC93754aD.A0O();
        MigColorScheme migColorSchemeA0Y = AbstractC93754aD.A0Y(context);
        boolean zA01 = C120015lE.A01();
        String strA0t = C18N.A0t(context, 2132019571);
        SpannableString spannableString = new SpannableString(AbstractC165617oR.A0s(context, strA0t, AbstractC22360AkL.A0q(context), 2132019570));
        spannableString.setSpan(new URLSpan("https://www.facebook.com/help/messenger-app/131243219188670?ref=learn_more"), 0, strA0t.length(), 17);
        String strA0t2 = C18N.A0t(context, 2132019578);
        String strA0t3 = C18N.A0t(context, 2132019576);
        String strA0t4 = C18N.A0t(context, 2132019575);
        if (C120015lE.A00()) {
            strA0t2 = context.getString(2132032229);
            strA0t3 = context.getString(2132032224);
            strA0t4 = context.getString(2132032223);
        }
        C33291be c33291beA0Z = AbstractC22352AkD.A0Z();
        AbstractC22353AkE.A1O(c33291beA0Z, C01903.business_rtc_nux);
        int iA03 = AbstractC22362AkN.A03(c33291beA0Z, migColorSchemeA0Y, C01903.business_rtc_nux_dark);
        if (C120015lE.A00()) {
            i = 2132032226;
        } else {
            i = 2132019567;
            if (zA01) {
                i = 2132019568;
            }
        }
        String strA0v = AbstractC22353AkE.A0v(context, i);
        if (C120015lE.A00()) {
            i2 = 2132032228;
        } else {
            i2 = 2132019572;
            if (zA01) {
                i2 = 2132019573;
            }
        }
        String strA0v2 = AbstractC22353AkE.A0v(context, i2);
        if (C120015lE.A00()) {
            i3 = 2132032225;
        } else {
            i3 = 2132019565;
            if (zA01) {
                i3 = 2132019566;
            }
        }
        String strA0v3 = AbstractC22353AkE.A0v(context, i3);
        CharSequence charSequenceA0t = spannableString;
        if (!C120015lE.A00()) {
            i4 = zA01 ? 2132032227 : 2132019569;
            CharSequence charSequence = charSequenceA0t;
            Drawable drawableA0A = c45761zkA0O.A0A(EnumC34131dQ.A5X, migColorSchemeA0Y.B2r());
            Drawable drawableA0A2 = c45761zkA0O.A0A((C120015lE.A00() && zA01) ? EnumC34131dQ.A22 : EnumC34131dQ.A1U, migColorSchemeA0Y.B2r());
            Drawable drawableA0A3 = c45761zkA0O.A0A(EnumC34131dQ.A6h, migColorSchemeA0Y.B2r());
            String strA0t5 = C18N.A0t(context, 2132019577);
            String string = onClickListener2 == null ? context.getString(2132019574) : null;
            int i5 = C25205BsH.A0H;
            AbstractC22363AkO.A0u(2, strA0t2, strA0t3, strA0v, strA0v2);
            AbstractC22362AkN.A1U(strA0t4, strA0v3, charSequence);
            C25205BsH c25205BsH = new C25205BsH();
            c25205BsH.A06 = fbUserSession;
            c25205BsH.A0G = strA0t2;
            c25205BsH.A00 = iA03;
            c25205BsH.A0E = strA0t3;
            c25205BsH.A09 = strA0v;
            c25205BsH.A0B = strA0v2;
            c25205BsH.A0D = strA0t4;
            c25205BsH.A08 = strA0v3;
            c25205BsH.A0A = charSequence;
            c25205BsH.A01 = drawableA0A;
            c25205BsH.A03 = drawableA0A2;
            c25205BsH.A02 = drawableA0A3;
            c25205BsH.A0F = strA0t5;
            c25205BsH.A0C = string;
            c25205BsH.A07 = migColorSchemeA0Y;
            c25205BsH.A05 = onClickListener;
            c25205BsH.A04 = onClickListener2;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            return c25205BsH;
        }
        charSequenceA0t = C18N.A0t(context, i4);
        CharSequence charSequence2 = charSequenceA0t;
        Drawable drawableA0A4 = c45761zkA0O.A0A(EnumC34131dQ.A5X, migColorSchemeA0Y.B2r());
        Drawable drawableA0A22 = c45761zkA0O.A0A((C120015lE.A00() && zA01) ? EnumC34131dQ.A22 : EnumC34131dQ.A1U, migColorSchemeA0Y.B2r());
        Drawable drawableA0A32 = c45761zkA0O.A0A(EnumC34131dQ.A6h, migColorSchemeA0Y.B2r());
        String strA0t52 = C18N.A0t(context, 2132019577);
        if (onClickListener2 == null) {
        }
        int i52 = C25205BsH.A0H;
        AbstractC22363AkO.A0u(2, strA0t2, strA0t3, strA0v, strA0v2);
        AbstractC22362AkN.A1U(strA0t4, strA0v3, charSequence2);
        C25205BsH c25205BsH2 = new C25205BsH();
        c25205BsH2.A06 = fbUserSession;
        c25205BsH2.A0G = strA0t2;
        c25205BsH2.A00 = iA03;
        c25205BsH2.A0E = strA0t3;
        c25205BsH2.A09 = strA0v;
        c25205BsH2.A0B = strA0v2;
        c25205BsH2.A0D = strA0t4;
        c25205BsH2.A08 = strA0v3;
        c25205BsH2.A0A = charSequence2;
        c25205BsH2.A01 = drawableA0A4;
        c25205BsH2.A03 = drawableA0A22;
        c25205BsH2.A02 = drawableA0A32;
        c25205BsH2.A0F = strA0t52;
        c25205BsH2.A0C = string;
        c25205BsH2.A07 = migColorSchemeA0Y;
        c25205BsH2.A05 = onClickListener;
        c25205BsH2.A04 = onClickListener2;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c25205BsH2;
    }
}
