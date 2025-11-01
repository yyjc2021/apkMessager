package p000X;

/* loaded from: classes9.dex */
public final class Nil implements InterfaceC50531OXc {
    public C48619NCr A00;

    @Override // p000X.InterfaceC50531OXc
    public String B0v() {
        C48619NCr c48619NCr = this.A00;
        String str = c48619NCr.A01;
        if (str != null) {
            return str;
        }
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("Invalid configuration key: ");
        sbA0k.append(c48619NCr);
        throw AnonymousClass001.A0M(" Please set moduleClassName in ServiceTypeKey constructor, or use a valid ServiceTypeKey.", sbA0k);
    }

    @Override // p000X.InterfaceC50531OXc
    public EnumC52240Phk BDL() {
        return this.A00.A00;
    }

    @Override // p000X.InterfaceC50531OXc
    public boolean BYA(C53710QYr c53710QYr) {
        if (c53710QYr != null) {
            return c53710QYr.A08.containsKey(this.A00);
        }
        return false;
    }
}
