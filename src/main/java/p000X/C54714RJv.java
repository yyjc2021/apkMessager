package p000X;

import dalvik.annotation.optimization.NeverInline;
import java.util.List;
import redex.C$StoreFenceHelper;

/* renamed from: X.RJv */
/* loaded from: classes10.dex */
public final class C54714RJv implements Appendable {
    public int A00;
    public int A01;
    public List A02;

    @NeverInline
    public C54714RJv(int i) {
        this.A02 = AnonymousClass001.A0u(i);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    public final RK4 A00() {
        List list = this.A02;
        int i = this.A01;
        int size = list.size();
        int i2 = this.A00;
        RK4 rk4 = new RK4();
        rk4.A03 = list;
        rk4.A02 = i;
        rk4.A00 = size;
        rk4.A01 = i2;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A01 = this.A02.size();
        this.A00 = 0;
        return rk4;
    }

    @Override // java.lang.Appendable
    public Appendable append(CharSequence charSequence) {
        C24750yX.A0G(charSequence, 0);
        this.A02.add(charSequence);
        this.A00 += charSequence.length();
        return this;
    }

    public String toString() {
        List list = this.A02;
        int i = this.A01;
        int size = list.size();
        int i2 = this.A00;
        RK4 rk4 = new RK4();
        rk4.A03 = list;
        rk4.A02 = i;
        rk4.A00 = size;
        rk4.A01 = i2;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return rk4.toString();
    }

    @Override // java.lang.Appendable
    public Appendable append(CharSequence charSequence, int i, int i2) {
        C24750yX.A0G(charSequence, 0);
        append(charSequence.subSequence(i, i2));
        return this;
    }

    @Override // java.lang.Appendable
    public Appendable append(char c) {
        RK2 rk2 = new RK2();
        rk2.A00 = c;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        append(rk2);
        return this;
    }
}
