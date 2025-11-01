package p000X;

/* renamed from: X.1wA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C43771wA {
    public final C0SN A00 = new C0SN(0);

    public void A00() {
        C0SN c0sn = this.A00;
        synchronized (c0sn) {
            int size = c0sn.size();
            while (true) {
                size--;
                if (size >= 0) {
                    if (((InterfaceC876045x) c0sn.A02[size]).BoX()) {
                        c0sn.A01(size);
                    }
                }
            }
        }
    }
}
