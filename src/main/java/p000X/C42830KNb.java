package p000X;

/* renamed from: X.KNb, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C42830KNb implements InterfaceC44177KsL {
    public final InterfaceC44179KsN A00;

    public C42830KNb(InterfaceC44179KsN interfaceC44179KsN) {
        C24750yX.A0G(interfaceC44179KsN, 1);
        this.A00 = interfaceC44179KsN;
    }

    public boolean equals(Object obj) {
        return this == obj || ((obj instanceof C42830KNb) && C24750yX.areEqual(this.A00, ((C42830KNb) obj).A00));
    }

    public int hashCode() {
        return this.A00.hashCode();
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("Uploading(uploadingState=");
        return AnonymousClass001.A0a(this.A00, sbA0k);
    }

    public C42830KNb() {
        this(C42844KNp.A00);
    }
}
