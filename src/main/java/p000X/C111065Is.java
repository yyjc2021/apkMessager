package p000X;

import java.util.Arrays;

/* renamed from: X.5Is, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C111065Is extends C0JW implements InterfaceC163817l6 {
    public byte[] A00;

    @Override // p000X.InterfaceC163817l6
    public byte[] BMf() {
        return this.A00;
    }

    @Override // p000X.InterfaceC163817l6
    public String BMg() {
        return new String(this.A00, AnonymousClass062.A05);
    }

    public boolean equals(Object obj) {
        return this == obj || ((obj instanceof C111065Is) && C24750yX.areEqual(this.A00, ((C111065Is) obj).A00));
    }

    public int hashCode() {
        return Arrays.hashCode(this.A00);
    }

    public String toString() {
        return AbstractC93764aE.A0b("ByteArray(value=", Arrays.toString(this.A00));
    }
}
