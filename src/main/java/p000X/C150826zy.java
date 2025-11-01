package p000X;

import java.util.Map;

/* renamed from: X.6zy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C150826zy implements InterfaceC1518978u {
    public final Map A00;

    public C150826zy(Map map) {
        this.A00 = map;
    }

    @Override // p000X.InterfaceC1518978u
    public InterfaceC21900AcK AW9(Class cls) {
        C24750yX.A0G(cls, 0);
        InterfaceC21900AcK interfaceC21900AcKAWb = AWb(cls);
        if (interfaceC21900AcKAWb != null) {
            return interfaceC21900AcKAWb;
        }
        throw AnonymousClass001.A0O();
    }

    @Override // p000X.InterfaceC1518978u
    public InterfaceC21900AcK AWb(Class cls) {
        C24750yX.A0G(cls, 0);
        InterfaceC21900AcK interfaceC21900AcK = (InterfaceC21900AcK) this.A00.get(cls);
        if (interfaceC21900AcK == null) {
            return null;
        }
        return interfaceC21900AcK;
    }

    @Override // p000X.InterfaceC1518978u
    public InterfaceC1518978u BEV() {
        C06A c06a = new C06A(0);
        c06a.putAll(this.A00);
        return new C150826zy(c06a);
    }

    @Override // p000X.InterfaceC1518978u
    public InterfaceC21900AcK Cvj(InterfaceC21900AcK interfaceC21900AcK) {
        C24750yX.A0G(interfaceC21900AcK, 0);
        return (InterfaceC21900AcK) this.A00.put(interfaceC21900AcK.getClass(), interfaceC21900AcK);
    }

    @Override // p000X.InterfaceC1518978u
    public void Cw5(InterfaceC21900AcK... interfaceC21900AcKArr) {
        C24750yX.A0G(interfaceC21900AcKArr, 0);
        for (InterfaceC21900AcK interfaceC21900AcK : interfaceC21900AcKArr) {
            Cvj(interfaceC21900AcK);
        }
    }

    public C150826zy() {
        this(new C06A(0));
    }
}
