package p000X;

import android.R;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.text.method.MovementMethod;
import java.util.List;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes8.dex */
public final class KGJ implements C4FA {
    public int A00;
    public int A01;
    public int A02;
    public int A03;
    public int A04;
    public int A05;
    public int A06;
    public int A07;
    public int A08;
    public int A09;
    public int A0A;
    public ColorStateList A0B;
    public ColorStateList A0C;
    public Typeface A0D;
    public Drawable A0E;
    public TextUtils.TruncateAt A0F;
    public MovementMethod A0G;
    public CharSequence A0H;
    public Integer A0I;
    public String A0J;
    public List A0K;
    public AtomicReference A0L;
    public AtomicReference A0M;
    public AtomicReference A0N;
    public boolean A0O;
    public boolean A0P;
    public boolean A0Q;
    public boolean A0R;
    public boolean A0S;
    public String[] A0T;

    @Override // p000X.C4FA
    public boolean BX5(C4FA c4fa) {
        return AbstractC114055Wq.A00(this, c4fa);
    }

    @Override // p000X.C4FA
    public C2HS Bdb(C2HH c2hh, long j) {
        C24750yX.A0G(c2hh, 0);
        int i = this.A04;
        if ((524288 & i) > 0) {
            i &= -524289;
        }
        int i2 = this.A07;
        C37032HhR c37032HhR = new C37032HhR(c2hh.A00.A04);
        CharSequence charSequence = this.A0H;
        Drawable drawable = this.A0E;
        int i3 = this.A08;
        ColorStateList colorStateList = this.A0C;
        ColorStateList colorStateList2 = this.A0B;
        Integer num = this.A0I;
        int i4 = this.A0A;
        Typeface typeface = this.A0D;
        int i5 = this.A09;
        int i6 = this.A01;
        boolean z = this.A0Q;
        boolean z2 = this.A0O;
        int i7 = this.A02;
        String str = this.A0J;
        List list = this.A0K;
        boolean z3 = this.A0R;
        TextUtils.TruncateAt truncateAt = this.A0F;
        int i8 = this.A06;
        int i9 = this.A05;
        int i10 = this.A00;
        int i11 = this.A03;
        String[] strArr = this.A0T;
        boolean z4 = this.A0P;
        AtomicReference atomicReference = this.A0N;
        CharSequence charSequence2 = atomicReference != null ? (CharSequence) atomicReference.get() : null;
        AtomicReference atomicReference2 = this.A0M;
        CharSequence charSequence3 = atomicReference2 != null ? (CharSequence) atomicReference2.get() : null;
        if (this.A0S) {
            charSequence2 = charSequence3;
        }
        C37289Hmb c37289Hmb = new C37289Hmb(c37032HhR);
        try {
            c37032HhR.A00 = true;
            Drawable drawable2 = A0F.A00;
            if (drawable == drawable2) {
                drawable = c37289Hmb.getBackground();
            }
            if (drawable == drawable2) {
                TypedArray typedArrayA0I = AbstractC36436HSr.A0I(c37032HhR, null, new int[]{R.attr.background}, R.attr.editTextStyle, 0);
                drawable = typedArrayA0I.getDrawable(0);
                typedArrayA0I.recycle();
            }
            A0F.A00(colorStateList, colorStateList2, typeface, drawable, truncateAt, c37289Hmb.getMovementMethod(), c37289Hmb, charSequence, charSequence2, num, str, list, strArr, i3, i4, i5, i6, i, i2, i7, i8, i9, i10, i11, z, z2, z3, true);
            c37032HhR.A00 = false;
            c37289Hmb.A00 = z4;
            c37289Hmb.measure(AbstractC49512Gc.A03(j), AbstractC49512Gc.A02(j));
            return new C2HS(!C49502Gb.A06(j) ? 0 : Math.min(C49502Gb.A01(j), c37289Hmb.getMeasuredWidth()), c37289Hmb.getMeasuredHeight(), null);
        } catch (Throwable th) {
            c37032HhR.A00 = false;
            throw th;
        }
    }

    @Override // p000X.C4BZ
    public /* bridge */ /* synthetic */ boolean isEquivalentTo(Object obj) {
        return AbstractC114055Wq.A00(this, (C4FA) obj);
    }
}
