package p000X;

import android.text.TextPaint;
import android.text.style.CharacterStyle;
import redex.C$StoreFenceHelper;

/* renamed from: X.Hjl, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C37167Hjl extends CharacterStyle {
    public float A00;
    public float A01;
    public float A02;
    public int A03;

    public C37167Hjl(float f, float f2, float f3, int i) {
        this.A02 = f;
        this.A00 = f2;
        this.A01 = f3;
        this.A03 = i;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    @Override // android.text.style.CharacterStyle
    public void updateDrawState(TextPaint textPaint) {
        C24750yX.A0G(textPaint, 0);
        textPaint.setShadowLayer(this.A02, this.A00, this.A01, this.A03);
    }
}
