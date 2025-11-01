package p000X;

import android.graphics.drawable.Drawable;
import android.text.SpannableStringBuilder;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;

/* renamed from: X.Ban, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C24128Ban extends C1H4 {
    public FbUserSession A00;
    public MigColorScheme A01;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        boolean zA1b = AbstractC93734aB.A1b(c479229a);
        C29X c29xA0S = AbstractC93754aD.A0S(C0RG.A01, 1.0f, 1);
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        C45761zk c45761zkA0O = AbstractC93754aD.A0O();
        EnumC34131dQ enumC34131dQ = EnumC34131dQ.A4n;
        EnumC45771zl enumC45771zl = EnumC45771zl.SIZE_16;
        MigColorScheme migColorScheme = this.A01;
        Drawable drawableA0B = c45761zkA0O.A0B(enumC34131dQ, enumC45771zl, migColorScheme.BCT());
        String strA08 = AbstractC480029j.A08(c2h4A0V, 2132032168);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        spannableStringBuilder.append((CharSequence) " ");
        spannableStringBuilder.append((CharSequence) " ");
        spannableStringBuilder.append((CharSequence) strA08);
        C41681s6 c41681s62 = c2h4A0V.A00;
        int iA03 = C0CS.A03(AbstractC22358AkJ.A0E(c41681s62), 10.0f);
        drawableA0B.setBounds(zA1b ? 1 : 0, zA1b ? 1 : 0, iA03, iA03);
        spannableStringBuilder.setSpan(new C36587HZx(drawableA0B, 2), zA1b ? 1 : 0, 1, 33);
        C2HE c2heA0f = AbstractC22353AkE.A0f(c41681s62, spannableStringBuilder, zA1b ? 1 : 0);
        AbstractC22352AkD.A1O(c2heA0f);
        c2heA0f.A2V();
        AbstractC22358AkJ.A1H(c2h4A0V, migColorScheme, c2heA0f);
        return C2H5.A0Z(c41681s6, c2h4A0V, c29xA0S);
    }
}
