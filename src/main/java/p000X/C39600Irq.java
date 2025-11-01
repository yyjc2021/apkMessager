package p000X;

import com.facebook.secure.strictmodedi.StrictModeDI;

/* renamed from: X.Irq, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C39600Irq extends J1B {
    public Integer A00;

    public boolean equals(Object obj) {
        return this == obj || ((obj instanceof C39600Irq) && this.A00 == ((C39600Irq) obj).A00);
    }

    public int hashCode() {
        Integer num = this.A00;
        return C18Q.A03(num, JHK.A00(num));
    }

    public String toString() {
        Integer num = this.A00;
        return AbstractC93764aE.A0b("DeterministicThread(surface=", num != null ? JHK.A00(num) : StrictModeDI.empty);
    }
}
