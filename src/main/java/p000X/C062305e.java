package p000X;

import java.nio.ByteBuffer;
import java.util.Locale;

/* renamed from: X.05e, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C062305e implements AnonymousClass100 {
    public int A00;
    public int A01;

    @Override // p000X.AnonymousClass100
    public int BS5(int i) {
        int i2;
        int i3;
        if (i == 2) {
            i2 = this.A00;
            i3 = this.A01;
        } else {
            i2 = this.A01;
            i3 = this.A00;
        }
        return i2 + (i3 * 31);
    }

    @Override // p000X.AnonymousClass100
    public void DM7(ByteBuffer byteBuffer) {
        byteBuffer.putInt(this.A01);
        byteBuffer.putInt(this.A00);
    }

    @Override // p000X.AnonymousClass100
    public boolean equals(Object obj) {
        if (!(obj instanceof C062305e)) {
            return false;
        }
        C062305e c062305e = (C062305e) obj;
        return this.A01 == c062305e.A01 && this.A00 == c062305e.A00;
    }

    @Override // p000X.AnonymousClass100
    public boolean isEmpty() {
        return this.A01 == 0 && this.A00 == 0;
    }

    public String toString() {
        return String.format(Locale.ENGLISH, "%d,%d", AnonymousClass001.A1a(Integer.valueOf(this.A01), this.A00));
    }

    @Override // p000X.AnonymousClass100
    public void Cko(ByteBuffer byteBuffer) {
        this.A01 = byteBuffer.getInt();
        this.A00 = byteBuffer.getInt();
    }
}
