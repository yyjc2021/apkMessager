package p000X;

import android.graphics.drawable.Drawable;
import android.view.View;
import com.facebook.common.dextricks.Constants;
import java.util.List;

/* renamed from: X.8hm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C182218hm extends C0JW {
    public float A00;
    public float A01;
    public View.OnClickListener A02;
    public C29V A03;
    public C29V A04;
    public C29T A05;
    public C29T A06;
    public boolean A07;
    public boolean A08;
    public final Drawable A09;
    public final C23910BQn A0A;
    public final C23910BQn A0B;
    public final CharSequence A0C;
    public final CharSequence A0D;
    public final Integer A0E;
    public final List A0F;
    public final boolean A0G;
    public final boolean A0H;
    public final boolean A0I;

    public C182218hm(Drawable drawable, View.OnClickListener onClickListener, C29V c29v, C29V c29v2, C29T c29t, C29T c29t2, C23910BQn c23910BQn, C23910BQn c23910BQn2, CharSequence charSequence, CharSequence charSequence2, Integer num, List list, float f, float f2, boolean z, boolean z2, boolean z3, boolean z4, boolean z5) {
        AbstractC165637oT.A1O(c29t, c29v);
        C24750yX.A0G(c29t2, 11);
        this.A0D = charSequence;
        this.A0C = charSequence2;
        this.A0A = c23910BQn;
        this.A0B = c23910BQn2;
        this.A0E = num;
        this.A07 = z;
        this.A00 = f;
        this.A06 = c29t;
        this.A04 = c29v;
        this.A01 = f2;
        this.A05 = c29t2;
        this.A03 = c29v2;
        this.A0H = z2;
        this.A0I = z3;
        this.A0G = z4;
        this.A02 = onClickListener;
        this.A08 = z5;
        this.A09 = drawable;
        this.A0F = list;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ C182218hm(C29V c29v, C29T c29t, C29T c29t2, C23910BQn c23910BQn, C23910BQn c23910BQn2, CharSequence charSequence, CharSequence charSequence2, Integer num, List list, float f, float f2, int i, boolean z, boolean z2, boolean z3) {
        List list2 = list;
        CharSequence charSequence3 = charSequence2;
        C23910BQn c23910BQn3 = c23910BQn;
        C23910BQn c23910BQn4 = c23910BQn2;
        Integer num2 = num;
        boolean z4 = z;
        float fA02 = f;
        C29T c29t3 = c29t;
        boolean z5 = z3;
        C29V c29v2 = c29v;
        boolean z6 = z2;
        float f3 = f2;
        C29T c29t4 = c29t2;
        CharSequence charSequence4 = (i & 1) != 0 ? null : charSequence;
        charSequence3 = (i & 2) != 0 ? null : charSequence3;
        c23910BQn3 = (i & 4) != 0 ? null : c23910BQn3;
        c23910BQn4 = (i & 8) != 0 ? null : c23910BQn4;
        num2 = (i & 16) != 0 ? null : num2;
        z4 = (i & 32) != 0 ? true : z4;
        fA02 = (i & 64) != 0 ? AbstractC165607oQ.A02(EnumC45451zD.A03) : fA02;
        c29t3 = (i & 128) != 0 ? C29T.A03 : c29t3;
        c29v2 = (i & 256) != 0 ? C29V.A0B : c29v2;
        f3 = (i & 512) != 0 ? 0.0f : f3;
        c29t4 = (i & 1024) != 0 ? C29T.A02 : c29t4;
        C29V c29v3 = C29V.A0B;
        z6 = (i & 4096) != 0 ? false : z6;
        this(null, C94U.A00, c29v2, c29v3, c29t3, c29t4, c23910BQn3, c23910BQn4, charSequence4, charSequence3, num2, (i & Constants.LOAD_RESULT_WITH_VDEX_ODEX) != 0 ? null : list2, fA02, f3, z4, z6, false, false, (i & 131072) != 0 ? false : z5);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public C182218hm() {
        boolean z = false;
        float f = 0.0f;
        this(null, 0 == true ? 1 : 0, 0 == true ? 1 : 0, 0 == true ? 1 : 0, 0 == true ? 1 : 0, 0 == true ? 1 : 0, 0 == true ? 1 : 0, 0 == true ? 1 : 0, 0 == true ? 1 : 0, f, f, 1048575, z, z, z);
    }
}
