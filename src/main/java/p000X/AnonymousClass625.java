package p000X;

import android.animation.Animator;
import android.graphics.drawable.Drawable;
import android.os.Handler;
import android.widget.ImageView;

/* renamed from: X.625, reason: invalid class name */
/* loaded from: classes4.dex */
public final class AnonymousClass625 extends C1H4 {
    public final float A00;
    public final long A01;
    public final C463322a A02;
    public final Drawable A03;
    public final C29X A04;

    public AnonymousClass625(Drawable drawable, C29X c29x, C463322a c463322a, float f, long j) {
        this.A03 = drawable;
        this.A01 = j;
        this.A00 = f;
        this.A04 = c29x;
        this.A02 = c463322a;
    }

    public static final void A05(Handler handler, C1075453g c1075453g, C1075453g c1075453g2, C1075453g c1075453g3, C1075453g c1075453g4) {
        AbstractC42311tU.A00();
        handler.removeCallbacks((Runnable) c1075453g.A00);
        AbstractC42311tU.A00();
        handler.removeCallbacks((Runnable) c1075453g2.A00);
        AbstractC42311tU.A00();
        Animator animator = (Animator) c1075453g3.A00;
        if (animator != null) {
            animator.cancel();
        }
        AbstractC42311tU.A00();
        C62D c62d = (C62D) c1075453g4.A00;
        if (c62d != null) {
            c62d.A02();
        }
        c1075453g3.A01(null);
        c1075453g4.A01(null);
    }

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C24750yX.A0G(c479229a, 0);
        Handler handler = (Handler) AbstractC272018e.A05(16396);
        C45441zC c45441zCA01 = AbstractC120625mK.A01(c479229a, Float.valueOf(1.0f));
        C1075453g c1075453gA00 = C5EN.A00(c479229a, AnonymousClass626.A00);
        C1075453g c1075453gA002 = C5EN.A00(c479229a, AnonymousClass627.A00);
        C1075453g c1075453gA003 = C5EN.A00(c479229a, new C186638qM(c1075453gA00, 19));
        C1075453g c1075453gA004 = C5EN.A00(c479229a, new C186788qc(5, c45441zCA01, c1075453gA002, this, c1075453gA00, handler, c1075453gA003));
        C2JI.A00(c479229a, new C186788qc(3, c1075453gA002, c1075453gA004, this, c1075453gA00, handler, c1075453gA003), new Object[]{c1075453gA004, c1075453gA00, c1075453gA002});
        C2JI.A00(c479229a, new C186788qc(4, c1075453gA002, c1075453gA004, this, c1075453gA00, handler, c1075453gA003), new Object[]{this.A02});
        Drawable drawable = this.A03;
        C29X c29x = C29X.A02;
        C29X c29xA00 = c29x.A00(this.A04);
        C120675mV c120675mV = new C120675mV(c45441zCA01, C0RG.A1G);
        if (c29xA00 == c29x) {
            c29xA00 = null;
        }
        C29X c29x2 = new C29X(new C29X(new C29X(new C29X(c29xA00, c120675mV), new C120675mV(c45441zCA01, C0RG.A1O)), new C50192Ix(C0RG.A00, new C186728qW(7, this, handler, c1075453gA004))), new C50192Ix(C0RG.A01, new C62A(handler, c1075453gA004, c1075453gA003, c1075453gA00, c1075453gA002, this)));
        ImageView.ScaleType scaleType = ImageView.ScaleType.FIT_CENTER;
        C49312Fh c49312FhA05 = C49302Fg.A05(c479229a.A06, 0);
        c49312FhA05.A2S(drawable);
        c49312FhA05.A2T(scaleType);
        c49312FhA05.A2P();
        AbstractC49322Fi.A00(c49312FhA05, c29x2);
        return c49312FhA05.A2N();
    }
}
