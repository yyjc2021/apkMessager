package p000X;

/* renamed from: X.RDq, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C54608RDq implements InterfaceC55832RqX {
    public final InterfaceC55832RqX[] A00;

    public C54608RDq(InterfaceC55832RqX... interfaceC55832RqXArr) {
        this.A00 = interfaceC55832RqXArr;
    }

    @Override // p000X.InterfaceC55832RqX
    public final InterfaceC55882Rrd DNj(Class cls) {
        int i = 0;
        do {
            InterfaceC55832RqX interfaceC55832RqX = this.A00[i];
            if (interfaceC55832RqX.DNx(cls)) {
                return interfaceC55832RqX.DNj(cls);
            }
            i++;
        } while (i < 2);
        throw AnonymousClass001.A0q("No factory is available for message type: ".concat(String.valueOf(cls.getName())));
    }

    @Override // p000X.InterfaceC55832RqX
    public final boolean DNx(Class cls) {
        int i = 0;
        while (!this.A00[i].DNx(cls)) {
            i++;
            if (i >= 2) {
                return false;
            }
        }
        return true;
    }
}
