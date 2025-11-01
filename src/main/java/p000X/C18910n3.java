package p000X;

import dalvik.annotation.optimization.NeverInline;
import java.util.Iterator;

/* renamed from: X.0n3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C18910n3 implements Iterator, C0SI {
    public int A00 = -1;
    public C066307b A01;
    public int A02;
    public int A03;
    public int A04;
    public final /* synthetic */ C18890n1 A05;

    @NeverInline
    public C18910n3(C18890n1 c18890n1) {
        this.A05 = c18890n1;
        int iA02 = AbstractC066207a.A02(0, 0, c18890n1.A01.length());
        this.A03 = iA02;
        this.A04 = iA02;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x001b  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0053  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final void A00() {
        C03R c03r;
        int i = this.A04;
        if (i < 0) {
            this.A00 = 0;
            this.A01 = null;
            return;
        }
        C18890n1 c18890n1 = this.A05;
        int i2 = c18890n1.A00;
        int i3 = -1;
        if (i2 > 0) {
            int i4 = this.A02 + 1;
            this.A02 = i4;
            if (i4 < i2) {
                CharSequence charSequence = c18890n1.A01;
                if (i > charSequence.length() || (c03r = (C03R) c18890n1.A02.invoke(charSequence, Integer.valueOf(this.A04))) == null) {
                    int i5 = this.A03;
                    C24750yX.A0G(c18890n1.A01, 0);
                    this.A01 = new C066307b(i5, r0.length() - 1);
                } else {
                    int iA01 = AnonymousClass001.A01(c03r.first);
                    int iA012 = AnonymousClass001.A01(c03r.second);
                    this.A01 = AbstractC066207a.A09(this.A03, iA01);
                    int i6 = iA01 + iA012;
                    this.A03 = i6;
                    i3 = i6 + (iA012 == 0 ? 1 : 0);
                }
            }
        }
        this.A04 = i3;
        this.A00 = 1;
    }

    @Override // java.util.Iterator
    @NeverInline
    public boolean hasNext() {
        if (this.A00 == -1) {
            A00();
        }
        return this.A00 == 1;
    }

    @Override // java.util.Iterator
    @NeverInline
    public /* bridge */ /* synthetic */ Object next() {
        if (this.A00 == -1) {
            A00();
        }
        if (this.A00 == 0) {
            throw AnonymousClass001.A14();
        }
        C066307b c066307b = this.A01;
        C24750yX.A0K(c066307b, "null cannot be cast to non-null type kotlin.ranges.IntRange");
        this.A01 = null;
        this.A00 = -1;
        return c066307b;
    }

    @Override // java.util.Iterator
    public void remove() {
        throw AnonymousClass002.A0B();
    }
}
