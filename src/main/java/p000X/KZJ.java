package p000X;

import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.Typeface;
import android.util.SparseArray;

/* loaded from: classes8.dex */
public final class KZJ implements Runnable {
    public static final String __redex_internal_original_name = "FDSTextCache$getCapHeightBaselineSpacing$$inlined$tracePoint$1";
    public final /* synthetic */ int A00;
    public final /* synthetic */ int A01;
    public final /* synthetic */ Typeface A02;
    public final /* synthetic */ C41797Jnk A03;
    public final /* synthetic */ C41797Jnk A04;
    public final /* synthetic */ C03G A05;

    public KZJ(Typeface typeface, C41797Jnk c41797Jnk, C41797Jnk c41797Jnk2, C03G c03g, int i, int i2) {
        this.A04 = c41797Jnk;
        this.A05 = c03g;
        this.A03 = c41797Jnk2;
        this.A01 = i;
        this.A02 = typeface;
        this.A00 = i2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i;
        int[] iArr;
        try {
            C41797Jnk c41797Jnk = this.A04;
            AbstractC36438HSt.A1M(c41797Jnk, "fds_text_cache_cap_height_lookup");
            C03G c03g = this.A05;
            C0K4 c0k4 = AbstractC41836JqG.A00;
            synchronized (((SparseArray) c0k4.getValue())) {
                SparseArray sparseArray = (SparseArray) c0k4.getValue();
                i = this.A00;
                iArr = (int[]) sparseArray.get(i);
            }
            if (iArr != null) {
                C41797Jnk c41797Jnk2 = this.A03;
                c41797Jnk2.A05("cache_result", "hit");
                AbstractC36436HSr.A1M(c41797Jnk2, "cache_size", ((SparseArray) c0k4.getValue()).size());
            } else {
                C41797Jnk c41797Jnk3 = this.A03;
                c41797Jnk3.A05("cache_result", "miss");
                AbstractC36436HSr.A1M(c41797Jnk3, "cache_size", ((SparseArray) c0k4.getValue()).size());
                int i2 = this.A01;
                AbstractC36436HSr.A1M(c41797Jnk3, "text_size_px", i2);
                Typeface typeface = this.A02;
                AbstractC36436HSr.A1L(c41797Jnk3, typeface, "typeface_family");
                AbstractC36436HSr.A1M(c41797Jnk3, "typeface_style", typeface.getStyle());
                c41797Jnk3.A05("typeface_is_bold", String.valueOf(typeface.isBold()));
                C0K4 c0k42 = AbstractC41836JqG.A01;
                JRO jro = (JRO) ((AnonymousClass065) c0k42.getValue()).A3k();
                if (jro == null) {
                    jro = new JRO();
                    c41797Jnk3.A05("pool_result", "miss");
                } else {
                    c41797Jnk3.A05("pool_result", "hit");
                }
                Paint paint = jro.A01;
                Rect rect = jro.A02;
                Paint.FontMetricsInt fontMetricsInt = jro.A00;
                paint.setTextSize(i2);
                paint.setTypeface(typeface);
                paint.getFontMetricsInt(fontMetricsInt);
                paint.getTextBounds("T", 0, "T".length(), rect);
                int iHeight = rect.height();
                iArr = new int[]{iHeight, (-fontMetricsInt.ascent) - iHeight, fontMetricsInt.descent};
                ((AnonymousClass065) c0k42.getValue()).Cmm(jro);
                synchronized (((SparseArray) c0k4.getValue())) {
                    ((SparseArray) c0k4.getValue()).put(i, iArr);
                }
            }
            AbstractC36438HSt.A1K(c41797Jnk, iArr, "fds_text_cache_cap_height_lookup", c03g);
        } catch (Throwable th) {
            AbstractC36438HSt.A1L(this.A04, "fds_text_cache_cap_height_lookup");
            throw th;
        }
    }
}
