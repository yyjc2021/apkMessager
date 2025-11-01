package p000X;

import java.util.Iterator;

/* renamed from: X.0mb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C18650mb implements Iterator, C0SI {
    public int A00;
    public int A01;
    public int A02;
    public int A03;
    public CharSequence A04;

    @Override // java.util.Iterator
    public boolean hasNext() {
        int i = this.A02;
        if (i != 0) {
            return i == 1;
        }
        int i2 = 2;
        if (this.A00 < 0) {
            this.A02 = 2;
            return false;
        }
        CharSequence charSequence = this.A04;
        int length = charSequence.length();
        int length2 = charSequence.length();
        for (int i3 = this.A03; i3 < length2; i3++) {
            char cCharAt = charSequence.charAt(i3);
            if (cCharAt != '\n') {
                if (cCharAt == '\r') {
                    int i4 = i3 + 1;
                    if (i4 >= charSequence.length() || charSequence.charAt(i4) != '\n') {
                    }
                    length = i3;
                    break;
                }
            }
            i2 = 1;
            length = i3;
            break;
        }
        i2 = -1;
        this.A02 = 1;
        this.A00 = i2;
        this.A01 = length;
        return true;
    }

    @Override // java.util.Iterator
    public /* bridge */ /* synthetic */ Object next() {
        if (!hasNext()) {
            throw AnonymousClass001.A14();
        }
        this.A02 = 0;
        int i = this.A01;
        int i2 = this.A03;
        this.A03 = this.A00 + i;
        return this.A04.subSequence(i2, i).toString();
    }

    @Override // java.util.Iterator
    public void remove() {
        throw AnonymousClass002.A0B();
    }
}
