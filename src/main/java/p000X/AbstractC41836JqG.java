package p000X;

import android.graphics.Typeface;
import com.facebook.systrace.Systrace;

/* renamed from: X.JqG, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public abstract class AbstractC41836JqG {
    public static final C0K4 A00 = AnonymousClass016.A01(C43435KfQ.A00);
    public static final C0K4 A01 = AnonymousClass016.A01(C43436KfR.A00);

    public static final void A00(Typeface typeface, AbstractC88894Cm abstractC88894Cm, int i, int i2, int i3) {
        AbstractC22360AkL.A1N(typeface, abstractC88894Cm);
        Systrace.A07(new RunnableC43142KZm(typeface, new C41797Jnk(), abstractC88894Cm, AbstractC22352AkD.A0x(), i, i2, i3), "fds_text_apply_cap_height_baseline_spacing");
    }

    public static final int[] A01(Typeface typeface, C41797Jnk c41797Jnk, int i) {
        int iA07 = C18N.A07(typeface, i * 31);
        C03G c03gA0x = AbstractC22352AkD.A0x();
        return (int[]) AbstractC36435HSq.A1H(new KZJ(typeface, c41797Jnk, c41797Jnk, c03gA0x, i, iA07), "fds_text_cache_cap_height_lookup", c03gA0x);
    }
}
