package p000X;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.common.callercontext.ContextChain;
import com.facebook.litho.ComponentsSystrace;
import com.google.common.base.Objects;
import com.google.common.base.Preconditions;

/* renamed from: X.3Jn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C70153Jn {
    public float A00;
    public float A01;
    public int A02;
    public int A03;
    public int A04;
    public int A05;
    public Context A06 = null;
    public Path A07;
    public Typeface A08;
    public Drawable A09;
    public CallerContext A0A;
    public ContextChain A0B;
    public C40983JaD A0C;
    public C53512a1 A0D;
    public C53612aB A0E;
    public EnumC53562a6 A0F;
    public boolean A0G;
    public boolean A0H;
    public boolean A0I;

    /* JADX WARN: Removed duplicated region for block: B:14:0x0078  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C40983JaD A00() {
        if (this.A0I) {
            C53872ab c53872ab = new C53872ab();
            EnumC53562a6 enumC53562a6 = this.A0F;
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
            C53612aB c53612aB = this.A0E;
            if (c53612aB == null) {
                C1BN.A0G(AbstractC272018e.A08(this.A06, null, 65552));
                Context context = this.A06;
                Preconditions.checkNotNull(context);
                TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(null, AbstractC43441vY.A07, 0, 0);
                C53622aC c53622aCA00 = AbstractC121705oC.A00(context, typedArrayObtainStyledAttributes);
                typedArrayObtainStyledAttributes.recycle();
                c53612aB = new C53612aB(c53622aCA00);
            }
            ComponentsSystrace.A01("injectDrawableController");
            HTL htl = (HTL) AbstractC272018e.A05(402);
            Context context2 = this.A06;
            Preconditions.checkNotNull(context2);
            C53512a1 c53512a1 = this.A0D;
            if (!this.A0H) {
                boolean z = this.A0G;
                C40983JaD c40983JaDA1S = htl.A1S(context2, this.A07, this.A09, this.A0A, this.A0B, c53512a1, c53612aB, c53872ab, this.A00, this.A04, this.A03, this.A02, z);
                ComponentsSystrace.A00();
                ComponentsSystrace.A01("initDrawableController");
                c40983JaDA1S.A03();
                ComponentsSystrace.A00();
                this.A0C = c40983JaDA1S;
                this.A0I = false;
                ComponentsSystrace.A00();
            }
        }
        return this.A0C;
    }

    public void A01(Path path, Typeface typeface, Drawable drawable, CallerContext callerContext, ContextChain contextChain, C41681s6 c41681s6, C53512a1 c53512a1, C53612aB c53612aB, EnumC53562a6 enumC53562a6, float f, float f2, int i, int i2, int i3, int i4, boolean z, boolean z2) {
        this.A06 = c41681s6.A0C;
        if (z == this.A0H && z2 == this.A0G && i == this.A04 && i2 == this.A03 && Objects.equal(drawable, this.A09) && Objects.equal(enumC53562a6, this.A0F) && Objects.equal(Integer.valueOf(i3), Integer.valueOf(this.A05)) && Float.compare(f, this.A01) == 0 && Objects.equal(typeface, this.A08) && Float.compare(f2, this.A00) == 0 && Objects.equal(c53612aB, this.A0E) && Objects.equal(path, this.A07) && Objects.equal(c53512a1, this.A0D) && i4 == this.A02 && Objects.equal(callerContext, this.A0A) && Objects.equal(contextChain, this.A0B)) {
            return;
        }
        this.A0H = z;
        this.A0G = z2;
        this.A04 = i;
        this.A03 = i2;
        this.A09 = drawable;
        this.A0F = enumC53562a6;
        this.A05 = i3;
        this.A01 = f;
        this.A08 = typeface;
        this.A00 = f2;
        this.A0E = c53612aB;
        this.A07 = path;
        this.A0D = c53512a1;
        this.A02 = i4;
        this.A0A = callerContext;
        this.A0B = contextChain;
        this.A0I = true;
    }
}
