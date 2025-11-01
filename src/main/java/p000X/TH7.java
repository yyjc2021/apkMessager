package p000X;

/* loaded from: classes11.dex */
public abstract class TH7 {
    public final int A00;
    public final long A01;
    public final String A02;

    public TH7(String str, long j, int i) {
        this.A02 = str;
        this.A01 = j;
        this.A00 = i;
        if (str.length() == 0) {
            throw AnonymousClass001.A0L("The name of a color space cannot be null and must contain at least 1 character");
        }
    }

    public float A01(int i) {
        if (this instanceof S6X) {
            return 2.0f;
        }
        return this instanceof S6Z ? ((S6Z) this).A00 : this instanceof S6Y ? i == 0 ? 1.0f : 0.5f : i == 0 ? 100.0f : 128.0f;
    }

    public float A02(int i) {
        if (this instanceof S6X) {
            return -2.0f;
        }
        if (this instanceof S6Z) {
            return ((S6Z) this).A01;
        }
        float f = this instanceof S6Y ? -0.5f : -128.0f;
        if (i == 0) {
            return 0.0f;
        }
        return f;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj == null || getClass() != obj.getClass()) {
                return false;
            }
            TH7 th7 = (TH7) obj;
            if (this.A00 != th7.A00 || !C24750yX.areEqual(this.A02, th7.A02) || this.A01 != th7.A01) {
                return false;
            }
        }
        return true;
    }

    public int hashCode() {
        return AbstractC22364AkP.A00(this.A01, AbstractC93734aB.A03(this.A02)) + this.A00;
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append(this.A02);
        sbA0k.append(" (id=");
        sbA0k.append(this.A00);
        sbA0k.append(", model=");
        return AnonymousClass001.A0a(AbstractC58507TKb.A00(this.A01), sbA0k);
    }
}
