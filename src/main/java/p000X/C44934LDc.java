package p000X;

/* renamed from: X.LDc, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C44934LDc {
    public final Integer A00;

    public C44934LDc(Integer num) {
        this.A00 = num;
    }

    public boolean equals(Object obj) {
        return this == obj || ((obj instanceof C44934LDc) && this.A00 == ((C44934LDc) obj).A00);
    }

    public int hashCode() {
        Integer num = this.A00;
        return C18Q.A03(num, AbstractC48468N6i.A01(num));
    }

    public String toString() {
        return AbstractC10760Rg.A0a("KeyboardUpdate(keyboardMode=", AbstractC48468N6i.A01(this.A00), ')');
    }
}
