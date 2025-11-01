package p000X;

/* renamed from: X.RDr */
/* loaded from: classes10.dex */
public final class C54609RDr implements InterfaceC55832RqX {
    public static final C54609RDr A00 = new C54609RDr();

    public static C54609RDr A00() {
        return A00;
    }

    @Override // p000X.InterfaceC55832RqX
    public final InterfaceC55882Rrd DNj(Class cls) {
        if (!PNC.class.isAssignableFrom(cls)) {
            throw AnonymousClass001.A0L("Unsupported message type: ".concat(String.valueOf(cls.getName())));
        }
        try {
            return (InterfaceC55882Rrd) PNC.A0A(cls.asSubclass(PNC.class)).A0M(3);
        } catch (Exception e) {
            throw C18N.A0r("Unable to get message info for ".concat(String.valueOf(cls.getName())), e);
        }
    }

    @Override // p000X.InterfaceC55832RqX
    public final boolean DNx(Class cls) {
        return PNC.class.isAssignableFrom(cls);
    }
}
