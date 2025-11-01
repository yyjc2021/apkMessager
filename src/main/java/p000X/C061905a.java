package p000X;

import java.nio.ByteBuffer;
import java.util.Locale;

/* renamed from: X.05a, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C061905a implements AnonymousClass100 {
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
        if (!(obj instanceof C061905a)) {
            return false;
        }
        C061905a c061905a = (C061905a) obj;
        return this.A01 == c061905a.A01 && this.A00 == c061905a.A00;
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
