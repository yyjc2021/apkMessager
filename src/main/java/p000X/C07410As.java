package p000X;

import kotlin.jvm.functions.Function2;

/* renamed from: X.0As */
/* loaded from: classes.dex */
public final class C07410As implements C0KO {
    public final long A00;

    @Override // p000X.C0KO
    public InterfaceC17500kW AGv(C0WF c0wf) {
        return AbstractC07440Ax.A01(new AnonymousClass188((Function2) new C07430Aw(null), (InterfaceC17500kW) AbstractC07300Ae.A02(new C07420Av(null, this), c0wf), 0));
    }

    public String toString() {
        C09H c09h = new C09H(2);
        long j = this.A00;
        if (j > 0) {
            c09h.add(AbstractC10760Rg.A0X("stopTimeout=", j, "ms"));
        }
        return AbstractC10760Rg.A0a("SharingStarted.WhileSubscribed(", AbstractC12100Xa.A0b(", ", "", "", AbstractC16950jO.A1P(c09h), null, -1), ')');
    }

    public boolean equals(Object obj) {
        return (obj instanceof C07410As) && this.A00 == ((C07410As) obj).A00;
    }

    public int hashCode() {
        return AnonymousClass002.A02(Long.MAX_VALUE, AnonymousClass002.A00(this.A00));
    }

    public C07410As(long j) {
        this.A00 = j;
        if (j < 0) {
            throw AnonymousClass001.A0L(AbstractC10760Rg.A0X("stopTimeout(", j, " ms) cannot be negative"));
        }
    }
}
