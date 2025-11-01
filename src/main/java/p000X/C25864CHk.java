package p000X;

import com.facebook.secure.strictmodedi.StrictModeDI;

/* renamed from: X.CHk */
/* loaded from: classes6.dex */
public final class C25864CHk extends CQB {
    public Integer A00;

    public boolean equals(Object obj) {
        return this == obj || ((obj instanceof C25864CHk) && this.A00 == ((C25864CHk) obj).A00);
    }

    public int hashCode() {
        Integer num = this.A00;
        return C18Q.A03(num, AbstractC26614Cge.A00(num));
    }

    public String toString() {
        Integer num = this.A00;
        return AbstractC93764aE.A0b("FAILED(failureReason=", num != null ? AbstractC26614Cge.A00(num) : StrictModeDI.empty);
    }
}
