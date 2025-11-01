package p000X;

import com.facebook.secure.strictmodedi.StrictModeDI;

/* renamed from: X.Irs, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C39602Irs extends J1B {
    public Integer A00;

    public boolean equals(Object obj) {
        return this == obj || ((obj instanceof C39602Irs) && this.A00 == ((C39602Irs) obj).A00);
    }

    public int hashCode() {
        Integer num = this.A00;
        return C18Q.A03(num, AbstractC41152Jd1.A01(num));
    }

    public String toString() {
        Integer num = this.A00;
        return AbstractC93764aE.A0b("WriteFeedbackSurface(writeWithAISurface=", num != null ? AbstractC41152Jd1.A01(num) : StrictModeDI.empty);
    }
}
