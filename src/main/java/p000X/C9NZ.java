package p000X;

import android.text.Layout;
import android.text.TextUtils;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.9NZ, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C9NZ extends C1H4 {
    public final int A00;
    public final C29X A01;
    public final C29W A02;
    public final CharSequence A03;
    public final Integer A04;
    public final Integer A05;
    public final boolean A06;

    @NeverInline
    public C9NZ(C29X c29x, C29W c29w, CharSequence charSequence, Integer num, Integer num2, int i, boolean z) {
        C18Q.A0W(charSequence, num, num2);
        this.A03 = charSequence;
        this.A05 = num;
        this.A04 = num2;
        this.A00 = i;
        this.A06 = z;
        this.A02 = c29w;
        this.A01 = c29x;
    }

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C24750yX.A0G(c479229a, 0);
        C41681s6 c41681s6 = c479229a.A06;
        CharSequence charSequence = this.A03;
        Integer num = this.A05;
        Integer num2 = this.A04;
        int i = this.A00;
        boolean z = this.A06;
        C29W c29w = this.A02;
        C29X c29x = this.A01;
        AbstractC93764aE.A0j(1, charSequence, num, num2);
        C24750yX.A0G(c29w, 6);
        MigColorScheme migColorSchemeA00 = AbstractC78693lA.A00(c41681s6);
        C29T c29tA00 = AbstractC204019mM.A00(num);
        U9Q u9qA00 = AbstractC78703lB.A00(num2);
        return new C2H1(Layout.Alignment.ALIGN_NORMAL, TextUtils.TruncateAt.END, AbstractC43861wL.A03, null, c29x, c29w, EnumC49722Gy.A04, u9qA00, null, c29tA00, migColorSchemeA00, null, charSequence, null, null, 1.0f, Float.MAX_VALUE, i, z, false, true, false, false, false, false);
    }
}
