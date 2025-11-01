package p000X;

import android.graphics.drawable.GradientDrawable;
import kotlin.jvm.functions.Function0;

/* renamed from: X.KeU */
/* loaded from: classes8.dex */
public final class C43382KeU extends C0RQ implements Function0 {

    /* renamed from: $t */
    public final int f2550$t;
    public final float A00;
    public final Object A01;
    public final Object A02;
    public final boolean A03;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C43382KeU(IL9 il9, InterfaceC44803L6i interfaceC44803L6i, float f, int i, boolean z) {
        super(0);
        this.f2550$t = i;
        this.A02 = il9;
        this.A00 = f;
        this.A01 = interfaceC44803L6i;
        this.A03 = z;
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        int i = this.f2550$t;
        float f = this.A00;
        int iAGo = ((InterfaceC44637Kzw) this.A01).AGo(i != 0 ? EnumC40033Iyx.A3J : EnumC40033Iyx.A2q, this.A03);
        float[] fArr = new float[8];
        int i2 = 0;
        do {
            fArr[i2] = f;
            i2++;
        } while (i2 < 8);
        GradientDrawable gradientDrawableA0c = AbstractC36435HSq.A0c();
        gradientDrawableA0c.setCornerRadii(fArr);
        gradientDrawableA0c.setShape(0);
        gradientDrawableA0c.setColor(iAGo);
        return gradientDrawableA0c;
    }
}
