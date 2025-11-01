package p000X;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import com.facebook.litho.ComponentsSystrace;

/* renamed from: X.2aF */
/* loaded from: classes2.dex */
public final class C53652aF {
    public float A00;
    public float A01;
    public int A02;
    public int A03;
    public int A04;
    public int A05;
    public Context A06;
    public Path A07;
    public Typeface A08;
    public Drawable A09;
    public C53512a1 A0A;
    public C53612aB A0B;
    public EnumC53562a6 A0C;
    public boolean A0D;
    public boolean A0E;
    public boolean A0F;
    public boolean A0G;
    public C53472Zx A0H;

    /* JADX WARN: Removed duplicated region for block: B:32:0x0079  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C53472Zx A00() {
        if (this.A0F) {
            ComponentsSystrace.A01("UserTileDrawableCachingBuilder#createDrawableController");
            C53872ab c53872ab = new C53872ab();
            EnumC53562a6 enumC53562a6 = this.A0C;
            if (enumC53562a6 == null) {
                enumC53562a6 = EnumC53562a6.ONE_LETTER;
            }
            c53872ab.A02 = enumC53562a6;
            int i = this.A05;
            Paint paint = c53872ab.A07;
            paint.setColor(i);
            paint.setTextSize(this.A01);
            C53872ab.A00(c53872ab);
            c53872ab.A01 = this.A07;
            c53872ab.invalidateSelf();
            paint.setTypeface(this.A08);
            C53872ab.A00(c53872ab);
            c53872ab.A06 = true;
            C53612aB c53612aB = this.A0B;
            if (c53612aB == null) {
                C1BN.A0E(this.A06);
                Context context = this.A06;
                TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(null, AbstractC43441vY.A07, 0, 0);
                C53622aC c53622aCA00 = AbstractC121705oC.A00(context, typedArrayObtainStyledAttributes);
                typedArrayObtainStyledAttributes.recycle();
                c53612aB = new C53612aB(c53622aCA00);
            }
            ComponentsSystrace.A01("injectDrawableController");
            C53472Zx c53472Zx = (C53472Zx) AbstractC272018e.A08(this.A06, null, 16802);
            ComponentsSystrace.A00();
            ComponentsSystrace.A01("initDrawableController");
            Context context2 = this.A06;
            if (!this.A0E) {
                boolean z = this.A0D;
                c53472Zx.A09(context2, this.A07, this.A09, c53612aB, c53872ab, this.A00, this.A04, this.A03, z, this.A0G);
                ComponentsSystrace.A00();
                c53472Zx.A0F = this.A0A;
                C53472Zx.A02(c53472Zx);
                c53472Zx.A06(this.A02);
                this.A0H = c53472Zx;
                this.A0F = false;
                ComponentsSystrace.A00();
            }
        }
        return this.A0H;
    }
}
