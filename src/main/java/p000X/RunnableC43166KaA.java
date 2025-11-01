package p000X;

import android.graphics.drawable.Drawable;

/* renamed from: X.KaA, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class RunnableC43166KaA implements Runnable {
    public static final String __redex_internal_original_name = "FDSProfilePhoto$AbstractBuilder$Companion$maybeAddRing$$inlined$tracePoint$1";
    public final /* synthetic */ float A00;
    public final /* synthetic */ int A01;
    public final /* synthetic */ int A02;
    public final /* synthetic */ C41797Jnk A03;
    public final /* synthetic */ C41797Jnk A04;
    public final /* synthetic */ EnumC39932IxF A05;
    public final /* synthetic */ AbstractC88894Cm A06;
    public final /* synthetic */ C41681s6 A07;
    public final /* synthetic */ C03G A08;

    public RunnableC43166KaA(C41797Jnk c41797Jnk, C41797Jnk c41797Jnk2, EnumC39932IxF enumC39932IxF, AbstractC88894Cm abstractC88894Cm, C41681s6 c41681s6, C03G c03g, float f, int i, int i2) {
        this.A04 = c41797Jnk;
        this.A08 = c03g;
        this.A05 = enumC39932IxF;
        this.A06 = abstractC88894Cm;
        this.A02 = i;
        this.A01 = i2;
        this.A03 = c41797Jnk2;
        this.A07 = c41681s6;
        this.A00 = f;
    }

    @Override // java.lang.Runnable
    public final void run() {
        AbstractC88894Cm abstractC88894Cm;
        try {
            C41797Jnk c41797Jnk = this.A04;
            AbstractC36438HSt.A1M(c41797Jnk, "profile_photo_maybe_add_ring");
            C03G c03g = this.A08;
            if (this.A05 == EnumC39932IxF.A03) {
                abstractC88894Cm = this.A06;
            } else {
                int i = this.A02;
                int i2 = i >= EnumC39909Iws.A0E.sizeDip ? this.A01 : 0;
                C41797Jnk c41797Jnk2 = this.A03;
                C03G c03gA0x = AbstractC22352AkD.A0x();
                C41681s6 c41681s6 = this.A07;
                Drawable drawable = (Drawable) AbstractC36435HSq.A1H(new RunnableC43137KZh(c41797Jnk2, c41797Jnk2, c41681s6, c03gA0x, this.A00, i, i2), "profile_photo_ring_drawable_creation", c03gA0x);
                if (drawable == null) {
                    abstractC88894Cm = this.A06;
                } else {
                    C03G c03gA0x2 = AbstractC22352AkD.A0x();
                    Object objA1H = AbstractC36435HSq.A1H(new KZG(drawable, c41797Jnk2, this.A06, c41681s6, c03gA0x2, i), "profile_photo_ring_column_creation", c03gA0x2);
                    C24750yX.A0B(objA1H);
                    abstractC88894Cm = (AbstractC88894Cm) objA1H;
                }
            }
            AbstractC36438HSt.A1K(c41797Jnk, abstractC88894Cm, "profile_photo_maybe_add_ring", c03g);
        } catch (Throwable th) {
            AbstractC36438HSt.A1L(this.A04, "profile_photo_maybe_add_ring");
            throw th;
        }
    }
}
