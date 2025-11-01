package p000X;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.text.method.MovementMethod;
import java.util.List;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* renamed from: X.Koy, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C44003Koy extends C0RQ implements Function2 {

    /* renamed from: $t */
    public final int f2616$t;
    public final int A00;
    public final Object A01;
    public final Object A02;
    public final Object A03;
    public final Object A04;
    public final Object A05;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C44003Koy(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, int i, int i2) {
        super(2);
        this.f2616$t = i2;
        this.A01 = obj;
        this.A05 = obj2;
        this.A00 = i;
        this.A02 = obj3;
        this.A04 = obj4;
        this.A03 = obj5;
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x007d, code lost:
    
        if (r0 != null) goto L12;
     */
    @Override // kotlin.jvm.functions.Function2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) throws IllegalAccessException, NoSuchFieldException, SecurityException, IllegalArgumentException {
        if (this.f2616$t != 0) {
            C479229a c479229a = (C479229a) obj;
            C24750yX.A0G(c479229a, 0);
            C9OY c9oy = (C9OY) this.A05;
            C6G4 c6g4A06 = C9OY.A06((Drawable) this.A01, c479229a, c9oy);
            C9HX c9hx = (C9HX) this.A04;
            int i = this.A00;
            Function1 function1 = (Function1) this.A03;
            c6g4A06.A2d(C9OY.A05(c479229a, c9oy, c9hx, null, function1, i));
            C194919Hg c194919Hg = c9oy.A02;
            Float f = c194919Hg.A0E;
            if (i > 1) {
                if (f == null) {
                    C41681s6 c41681s6 = c479229a.A06;
                    C44301x5 c44301x5 = new C44301x5();
                    C9OY.A05(c479229a, c9oy, c9hx, null, function1, 1).measure(c41681s6, 0, 0, c44301x5, false);
                    int i2 = c44301x5.A01 / i;
                    c6g4A06.A1J(AbstractC22356AkH.A02(c479229a, AbstractC165617oR.A07(i2)) + AbstractC22360AkL.A05(c479229a, 50.0d));
                }
                c6g4A06.A0a(c194919Hg.A01);
                c6g4A06.A0s(c194919Hg.A02);
                c6g4A06.A0h(c194919Hg.A06);
                return c6g4A06.A2N();
            }
            c6g4A06.A0q(f.floatValue());
            c6g4A06.A0a(c194919Hg.A01);
            c6g4A06.A0s(c194919Hg.A02);
            c6g4A06.A0h(c194919Hg.A06);
            return c6g4A06.A2N();
        }
        C49442Fu c49442Fu = (C49442Fu) obj;
        C37291Hmd c37291Hmd = (C37291Hmd) obj2;
        boolean zA0U = C24750yX.A0U(c49442Fu, c37291Hmd);
        C2JG c2jg = (C2JG) this.A01;
        ((AtomicReference) c2jg.A00()).set(c37291Hmd);
        C38596IRn c38596IRn = (C38596IRn) this.A05;
        CharSequence charSequence = c38596IRn.A0K;
        Context contextA00 = c49442Fu.A00();
        Drawable drawable = c38596IRn.A0E;
        if (drawable == A0F.A00) {
            TypedArray typedArrayA0I = AbstractC36436HSr.A0I(contextA00, null, new int[]{R.attr.background}, R.attr.editTextStyle, zA0U ? 1 : 0);
            drawable = typedArrayA0I.getDrawable(zA0U ? 1 : 0);
            typedArrayA0I.recycle();
        }
        int i3 = c38596IRn.A08;
        ColorStateList colorStateList = c38596IRn.A0C;
        ColorStateList colorStateList2 = c38596IRn.A0B;
        Integer numValueOf = Integer.valueOf(this.A00);
        int i4 = c38596IRn.A0A;
        Typeface typeface = c38596IRn.A0D;
        int i5 = c38596IRn.A09;
        int i6 = c38596IRn.A01;
        boolean z = c38596IRn.A0X;
        boolean z2 = c38596IRn.A0V;
        int i7 = c38596IRn.A04;
        int i8 = c38596IRn.A07;
        int i9 = c38596IRn.A02;
        String str = c38596IRn.A0M;
        List list = c38596IRn.A0N;
        boolean z3 = c38596IRn.A0Z;
        TextUtils.TruncateAt truncateAt = c38596IRn.A0F;
        int i10 = c38596IRn.A06;
        int i11 = c38596IRn.A05;
        int i12 = c38596IRn.A00;
        MovementMethod movementMethod = c38596IRn.A0G;
        C2JG c2jg2 = (C2JG) this.A02;
        Drawable drawable2 = drawable;
        A0F.A00(colorStateList, colorStateList2, typeface, drawable2, truncateAt, movementMethod, c37291Hmd, charSequence, (CharSequence) ((AtomicReference) c2jg2.A00()).get(), numValueOf, str, list, c38596IRn.A0a, i3, i4, i5, i6, i7, i8, i9, i10, i11, i12, c38596IRn.A03, z, z2, z3, zA0U);
        c37291Hmd.A0E = c38596IRn.A0W;
        c37291Hmd.A05 = (AtomicReference) c2jg2.A00();
        c37291Hmd.A07 = (AtomicReference) AbstractC22352AkD.A0n(this.A04);
        c37291Hmd.A06 = (AtomicReference) AbstractC22352AkD.A0n(this.A03);
        return new C2K7(new L8D(15, c37291Hmd, c2jg, c38596IRn));
    }
}
