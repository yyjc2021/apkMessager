package p000X;

import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.Iqp, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C39548Iqp extends J14 {
    public final InterfaceC44176KsK A00;

    @NeverInline
    public C39548Iqp(InterfaceC44176KsK interfaceC44176KsK) {
        C24750yX.A0G(interfaceC44176KsK, 1);
        this.A00 = interfaceC44176KsK;
    }

    public boolean equals(Object obj) {
        return this == obj || ((obj instanceof C39548Iqp) && C24750yX.areEqual(this.A00, ((C39548Iqp) obj).A00));
    }

    public int hashCode() {
        return this.A00.hashCode();
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("LogOnboardingEvent(event=");
        return AnonymousClass001.A0a(this.A00, sbA0k);
    }
}
