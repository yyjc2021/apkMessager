package p000X;

import android.graphics.drawable.Drawable;
import android.net.Uri;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.presence.note.animatedemoji.NotesAnimatedEmoji;
import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.5s5 */
/* loaded from: classes4.dex */
public final class C123705s5 extends C1H4 {
    public final float A00;
    public final float A01;
    public final FbUserSession A02;
    public final C29X A03;
    public final C463322a A04;
    public final String A05;
    public final C29X A06;
    public final Long A07;
    public final boolean A08;

    @NeverInline
    public C123705s5(FbUserSession fbUserSession, C29X c29x, C29X c29x2, C463322a c463322a, Long l, String str, float f, float f2, boolean z) {
        C24750yX.A0G(fbUserSession, 1);
        C24750yX.A0G(str, 2);
        this.A02 = fbUserSession;
        this.A05 = str;
        this.A00 = f;
        this.A06 = c29x;
        this.A03 = c29x2;
        this.A01 = f2;
        this.A07 = l;
        this.A08 = z;
        this.A04 = c463322a;
    }

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C24750yX.A0G(c479229a, 0);
        NotesAnimatedEmoji notesAnimatedEmoji = (NotesAnimatedEmoji) C272118f.A01(68417);
        C2JG c2jgA00 = C2JB.A00(c479229a, new C186638qM(notesAnimatedEmoji, 18));
        C2JG c2jgA002 = C2JB.A00(c479229a, new C186688qS(48, notesAnimatedEmoji, this));
        C1075453g c1075453gA00 = C5EN.A00(c479229a, C123715s6.A00);
        Boolean bool = (Boolean) c2jgA00.A00();
        boolean zBooleanValue = bool.booleanValue();
        C2JI.A00(c479229a, new C186748qY(0, notesAnimatedEmoji, c1075453gA00, c2jgA00, zBooleanValue), new Object[]{bool});
        String str = this.A05;
        C2JI.A00(c479229a, new C186748qY(1, c2jgA002, this, notesAnimatedEmoji, zBooleanValue), new Object[]{str, bool});
        boolean zA02 = notesAnimatedEmoji.A02(this.A02, str);
        float f = this.A00;
        Drawable drawable = (Drawable) C2J4.A00(c479229a, new C186738qX(6, notesAnimatedEmoji, this, c479229a), new Object[]{str, Float.valueOf(f)});
        C29X c29x = C29X.A02;
        C29X c29xA00 = c29x.A00(this.A06);
        long jDoubleToRawLongBits = Double.doubleToRawLongBits(f);
        C61682qx c61682qx = new C61682qx(C0RG.A00, 0, jDoubleToRawLongBits);
        if (c29xA00 == c29x) {
            c29xA00 = null;
        }
        C29X c29x2 = new C29X(new C29X(c29xA00, c61682qx), new C61682qx(C0RG.A0C, 0, jDoubleToRawLongBits));
        Long l = this.A07;
        long jLongValue = l != null ? l.longValue() : 2500L;
        if (this.A08 && ((Boolean) c2jgA00.A00()).booleanValue()) {
            if (zA02) {
                return new C24958BoB(drawable, (Uri) c2jgA002.A00(), c29x2, jLongValue);
            }
            if (drawable != null) {
                return new AnonymousClass625(drawable, c29x2.A00(this.A03), this.A04, this.A01, jLongValue);
            }
        } else if (drawable != null) {
            C49312Fh c49312FhA05 = C49302Fg.A05(c479229a.A06, 0);
            c49312FhA05.A2S(drawable);
            c49312FhA05.A2Q();
            c49312FhA05.A2P();
            AbstractC49322Fi.A00(c49312FhA05, c29x2);
            return c49312FhA05.A2N();
        }
        return C2H5.A00(c479229a.A06);
    }
}
