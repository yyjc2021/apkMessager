package p000X;

import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.text.SpannableString;
import android.text.style.ImageSpan;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.orca.R$drawable.C01892;
import com.mapbox.mapboxsdk.constants.MapboxConstants;

/* renamed from: X.Bkz, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C24760Bkz extends C1H4 {
    public int A00;
    public int A01;
    public int A02;
    public FbUserSession A03;
    public MigColorScheme A04;
    public Integer A05;
    public String A06;
    public boolean A07;
    public boolean A08;

    /* JADX WARN: Removed duplicated region for block: B:33:0x0103  */
    @Override // p000X.C1H4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C1GB render(C479229a c479229a) {
        SpannableString spannableString;
        int i;
        Object[] objArrA1Z;
        String strA0Q;
        int iIntValue;
        boolean zA1b = AbstractC93734aB.A1b(c479229a);
        C29X c29xA0Y = AbstractC22362AkN.A0Y(AbstractC22361AkM.A0Q(C0RG.A0G, zA1b ? 1 : 0, AbstractC165617oR.A06()), AbstractC22353AkE.A0m(zA1b ? 1 : 0, AbstractC165627oS.A0C()), zA1b ? 1 : 0, AbstractC22352AkD.A05(this.A00));
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        C41681s6 c41681s62 = c2h4A0V.A00;
        C2HE c2heA05 = C2H9.A05(c41681s62, zA1b ? 1 : 0);
        boolean z = this.A07;
        c2heA05.A1o(z ? C28u.CENTER : C28u.FLEX_START);
        MigColorScheme migColorScheme = this.A04;
        c2heA05.A2p(migColorScheme);
        if (this.A08) {
            String str = this.A06;
            C0DK c0dkA0H = AbstractC165637oT.A0H(c41681s62.A0C);
            c0dkA0H.A03(AbstractC165617oR.A0u(c41681s62, str, 2132020992));
            Drawable drawable = AbstractC480329m.A00(c2h4A0V).getDrawable(C01892.fb_ic_bolt_circle_filled_16);
            if (drawable != null) {
                drawable.setBounds(zA1b ? 1 : 0, zA1b ? 1 : 0, drawable.getIntrinsicWidth(), drawable.getIntrinsicHeight());
                drawable.setColorFilter(EnumC41571rt.A1O.lightModeFallBackColorInt, PorterDuff.Mode.SRC_IN);
                c0dkA0H.A04(" ", "[icon]", new Object[]{Build.VERSION.SDK_INT >= 29 ? new ImageSpan(drawable, 2) : new ImageSpan(drawable)}, 33);
                spannableString = c0dkA0H.A00();
            } else {
                spannableString = new SpannableString(this.A06);
            }
        }
        c2heA05.A2q(spannableString);
        c2heA05.A2T();
        c2heA05.A2X();
        C2HE c2heA0e = AbstractC22360AkL.A0e(c41681s62, c2h4A0V, c2heA05, zA1b ? 1 : 0);
        c2heA0e.A0s(4.0f);
        c2heA0e.A1o(z ? C28u.CENTER : C28u.FLEX_START);
        int i2 = this.A02;
        int i3 = this.A01;
        if (i2 == i3) {
            strA0Q = String.valueOf(i2);
        } else {
            if (i3 < 10) {
                i = 2132021040;
                objArrA1Z = AnonymousClass001.A1a(Integer.valueOf(i2), i3);
            } else {
                i = 2132021039;
                objArrA1Z = AnonymousClass001.A1Z(i2);
            }
            strA0Q = c41681s62.A0Q(i, objArrA1Z);
        }
        Integer num = this.A05;
        if (num == null || (iIntValue = num.intValue()) <= 0) {
            iIntValue = MapboxConstants.ANIMATION_DURATION;
        }
        c2heA0e.A2q(AbstractC480029j.A0A(c2h4A0V, AnonymousClass001.A1a(strA0Q, iIntValue / 60), 2132020987));
        c2heA0e.A2p(migColorScheme);
        c2heA0e.A2V();
        c2heA0e.A2b();
        AbstractC93744aC.A1H(c2h4A0V, c2heA0e);
        return C2H5.A0F(c41681s6, c2h4A0V, c29xA0Y);
    }
}
