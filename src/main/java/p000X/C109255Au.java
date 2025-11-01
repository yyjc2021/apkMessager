package p000X;

import android.content.Context;
import android.graphics.drawable.Drawable;
import com.google.common.base.Objects;
import redex.C$StoreFenceHelper;

/* renamed from: X.5Au, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C109255Au implements InterfaceC165347no {
    public int A00;
    public int A01;
    public int A02;
    public Drawable A03;
    public E8R A04;
    public CharSequence A05;

    public static C109255Au A00(Context context, E8R e8r, CharSequence charSequence, int i, int i2) {
        Drawable drawable = context.getDrawable(i);
        C109255Au c109255Au = new C109255Au();
        c109255Au.A03 = drawable;
        c109255Au.A00 = 32;
        c109255Au.A02 = 36;
        c109255Au.A01 = i2;
        c109255Au.A05 = charSequence;
        c109255Au.A04 = e8r;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c109255Au;
    }

    public static C109255Au A01(Drawable drawable, E8R e8r, CharSequence charSequence, int i) {
        C109255Au c109255Au = new C109255Au();
        c109255Au.A03 = drawable;
        c109255Au.A00 = 48;
        c109255Au.A02 = 0;
        c109255Au.A01 = i;
        c109255Au.A05 = charSequence;
        c109255Au.A04 = e8r;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c109255Au;
    }

    @Override // p000X.InterfaceC162277iT
    public boolean Bam(InterfaceC162277iT interfaceC162277iT) {
        if (interfaceC162277iT.getClass() != C109255Au.class) {
            return false;
        }
        C109255Au c109255Au = (C109255Au) interfaceC162277iT;
        return this.A03.equals(c109255Au.A03) && this.A01 == c109255Au.A01 && Objects.equal(this.A05, c109255Au.A05);
    }
}
