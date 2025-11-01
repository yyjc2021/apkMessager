package p000X;

import android.text.BoringLayout;
import android.text.Layout;
import android.text.SpannableString;
import android.text.Spanned;
import android.text.TextPaint;
import android.text.style.CharacterStyle;
import android.text.style.MetricAffectingSpan;

/* loaded from: classes11.dex */
public final class TFH {
    public float A00;
    public float A01;
    public int A02;
    public BoringLayout.Metrics A03;
    public TextPaint A04;
    public CharSequence A05;
    public boolean A06;
    public CharSequence A07;

    public static final CharSequence A00(TFH tfh) {
        CharacterStyle[] characterStyleArr;
        CharSequence charSequence = tfh.A07;
        if (charSequence != null) {
            return charSequence;
        }
        CharSequence charSequence2 = tfh.A05;
        if (charSequence2 instanceof Spanned) {
            Spanned spanned = (Spanned) charSequence2;
            if (Sn2.A00(spanned, CharacterStyle.class) && (characterStyleArr = (CharacterStyle[]) spanned.getSpans(0, charSequence2.length(), CharacterStyle.class)) != null && characterStyleArr.length != 0) {
                C09U c09u = new C09U(characterStyleArr);
                SpannableString spannableString = null;
                while (c09u.hasNext()) {
                    Object next = c09u.next();
                    if (!(next instanceof MetricAffectingSpan)) {
                        if (spannableString == null) {
                            spannableString = new SpannableString(charSequence2);
                        }
                        spannableString.removeSpan(next);
                    }
                }
                if (spannableString != null) {
                    charSequence2 = spannableString;
                }
            }
        }
        tfh.A07 = charSequence2;
        return charSequence2;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x002c  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0064  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x006f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final float A01() {
        float fCeil;
        float f = this.A00;
        if (!Float.isNaN(f)) {
            return f;
        }
        if (!this.A06) {
            this.A03 = AbstractC57422Sn0.A00(AbstractC41547JjP.A00(this.A02), this.A04, this.A05);
            this.A06 = true;
        }
        BoringLayout.Metrics metrics = this.A03;
        if (metrics != null) {
            fCeil = metrics.width;
            if (fCeil < 0.0f) {
                fCeil = (float) Math.ceil(Layout.getDesiredWidth(A00(this), 0, A00(this).length(), this.A04));
            }
        }
        CharSequence charSequence = this.A05;
        TextPaint textPaint = this.A04;
        if (fCeil != 0.0f) {
            if (charSequence instanceof Spanned) {
                Spanned spanned = (Spanned) charSequence;
                if (Sn2.A00(spanned, S3I.class) || Sn2.A00(spanned, S3H.class)) {
                    fCeil += 0.5f;
                } else if (textPaint.getLetterSpacing() != 0.0f) {
                }
            }
        }
        this.A00 = fCeil;
        return fCeil;
    }
}
