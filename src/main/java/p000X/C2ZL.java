package p000X;

import android.text.Layout;
import android.text.TextUtils;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;

/* renamed from: X.2ZL, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C2ZL extends C1H4 {
    public final FbUserSession A00;
    public final C29X A01;
    public final C29V A02;
    public final C29T A03;
    public final MigColorScheme A04;
    public final CharSequence A05;
    public final boolean A06;

    public C2ZL(FbUserSession fbUserSession, C29X c29x, C29V c29v, C29T c29t, MigColorScheme migColorScheme, CharSequence charSequence, boolean z) {
        C24750yX.A0G(fbUserSession, 1);
        C24750yX.A0G(migColorScheme, 2);
        C24750yX.A0G(c29t, 4);
        C24750yX.A0G(c29v, 5);
        this.A00 = fbUserSession;
        this.A04 = migColorScheme;
        this.A05 = charSequence;
        this.A03 = c29t;
        this.A02 = c29v;
        this.A06 = z;
        this.A01 = c29x;
    }

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C24750yX.A0G(c479229a, 0);
        CharSequence charSequenceConcat = TextUtils.concat(this.A06 ? "" : " \u00b7 ", this.A05);
        C29T c29t = this.A03;
        C29V c29v = this.A02;
        MigColorScheme migColorScheme = this.A04;
        return new C2H1(Layout.Alignment.ALIGN_NORMAL, TextUtils.TruncateAt.END, AbstractC43861wL.A03, null, this.A01, null, EnumC49722Gy.A04, c29v, null, c29t, migColorScheme, null, charSequenceConcat, null, null, 1.0f, Float.MAX_VALUE, Integer.MAX_VALUE, false, false, true, false, false, false, false);
    }
}
