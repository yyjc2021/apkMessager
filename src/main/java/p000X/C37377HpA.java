package p000X;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.widget.SeekBar;

/* renamed from: X.HpA, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C37377HpA extends C41669JlS {
    public ColorStateList A00;
    public PorterDuff.Mode A01;
    public Drawable A02;
    public SeekBar A03;
    public boolean A04;
    public boolean A05;

    private void A00() {
        Drawable drawable = this.A02;
        if (drawable != null) {
            if (this.A04 || this.A05) {
                Drawable drawableMutate = drawable.mutate();
                this.A02 = drawableMutate;
                if (this.A04) {
                    drawableMutate.setTintList(this.A00);
                }
                if (this.A05) {
                    this.A02.setTintMode(this.A01);
                }
                if (this.A02.isStateful()) {
                    AbstractC36436HSr.A16(this.A02, this.A03);
                }
            }
        }
    }

    @Override // p000X.C41669JlS
    public void A02(AttributeSet attributeSet, int i) {
        super.A02(attributeSet, i);
        SeekBar seekBar = this.A03;
        Context context = seekBar.getContext();
        int[] iArr = AbstractC1072351x.A06;
        C1072451y c1072451yA0b = AbstractC36437HSs.A0b(context, attributeSet, iArr, i, 0);
        TypedArray typedArray = c1072451yA0b.A02;
        C0AH.A07(context, typedArray, attributeSet, seekBar, iArr, i, 0);
        Drawable drawableA02 = c1072451yA0b.A02(0);
        if (drawableA02 != null) {
            seekBar.setThumb(drawableA02);
        }
        Drawable drawableA01 = c1072451yA0b.A01(1);
        AbstractC36437HSs.A1G(this.A02);
        this.A02 = drawableA01;
        if (drawableA01 != null) {
            SeekBar seekBar2 = this.A03;
            drawableA01.setCallback(seekBar2);
            drawableA01.setLayoutDirection(seekBar2.getLayoutDirection());
            AbstractC36438HSt.A16(drawableA01, seekBar2);
            A00();
        }
        this.A03.invalidate();
        if (typedArray.hasValue(3)) {
            this.A01 = AnonymousClass521.A00(this.A01, typedArray.getInt(3, -1));
            this.A05 = true;
        }
        if (typedArray.hasValue(2)) {
            this.A00 = c1072451yA0b.A00(2);
            this.A04 = true;
        }
        typedArray.recycle();
        A00();
    }
}
