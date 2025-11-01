package p000X;

import android.content.res.ColorStateList;
import android.text.Layout;
import android.text.TextPaint;
import android.text.TextUtils;
import java.util.Arrays;

/* renamed from: X.2Ir */
/* loaded from: classes2.dex */
public final class C50132Ir {
    public float A01;
    public float A02;
    public float A03;
    public int A09;
    public int A0B;
    public int A0C;
    public ColorStateList A0D;
    public CharSequence A0I;
    public TextPaint A0F = new TextPaint(1);
    public float A05 = 1.0f;
    public float A04 = 0.0f;
    public float A00 = Float.MAX_VALUE;
    public boolean A0J = true;
    public boolean A0L = false;
    public TextUtils.TruncateAt A0G = null;
    public boolean A0M = false;
    public int A0A = Integer.MAX_VALUE;
    public Layout.Alignment A0E = Layout.Alignment.ALIGN_NORMAL;
    public InterfaceC90634Ku A0H = AbstractC43861wL.A01;
    public int A06 = 0;
    public int A07 = 0;
    public int A08 = 0;
    public boolean A0K = false;

    public void A00() {
        if (this.A0K) {
            TextPaint textPaint = new TextPaint(this.A0F);
            textPaint.set(this.A0F);
            this.A0F = textPaint;
            this.A0K = false;
        }
    }

    public int hashCode() {
        int iA01 = (C18N.A01(C18N.A01(C18N.A01((C18N.A01((this.A0F.getColor() + 31) * 31, this.A0F.getTextSize()) + (this.A0F.getTypeface() != null ? this.A0F.getTypeface().hashCode() : 0)) * 31, this.A01), this.A02), this.A03) + this.A09) * 31;
        TextPaint textPaint = this.A0F;
        int iA012 = (((((((((((((((((((((C18N.A01(C18N.A01(C18N.A01((((((C18N.A01((iA01 + textPaint.linkColor) * 31, textPaint.density) + Arrays.hashCode(textPaint.drawableState)) * 31) + this.A0C) * 31) + this.A0B) * 31, this.A05), this.A04), this.A00) + (this.A0J ? 1 : 0)) * 31) + 1) * 31) + AnonymousClass001.A03(this.A0G)) * 31) + (this.A0M ? 1 : 0)) * 31) + this.A0A) * 31) + AnonymousClass001.A03(this.A0E)) * 31) + AnonymousClass001.A03(this.A0H)) * 31) + this.A06) * 31) + this.A07) * 31) + Arrays.hashCode((int[]) null)) * 31) + Arrays.hashCode((int[]) null)) * 31;
        CharSequence charSequence = this.A0I;
        return iA012 + (charSequence != null ? charSequence.hashCode() : 0);
    }
}
