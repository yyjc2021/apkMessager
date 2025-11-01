package p000X;

/* renamed from: X.Pv8 */
/* loaded from: classes10.dex */
public final class C52886Pv8 {
    public InterfaceC56153Rws A00;

    public InterfaceC56159Rwy A00(P39 p39) {
        R7K r7k = (R7K) this.A00;
        R7K.A02(r7k);
        return (InterfaceC56159Rwy) r7k.A02.A00(p39);
    }

    public InterfaceC56169Rx8 A01(P3B p3b) {
        R7K r7k = (R7K) this.A00;
        R7K.A02(r7k);
        return (InterfaceC56169Rx8) r7k.A02.A00(p3b);
    }

    public void A02() {
        if (!A04()) {
            throw AnonymousClass001.A0P("Cannot pause in a disconnected state");
        }
        R7K r7k = (R7K) this.A00;
        synchronized (r7k) {
            if (r7k.A07 == 3) {
                r7k.A07 = 4;
                r7k.A01.pause();
            }
        }
    }

    public void A03() {
        if (!A04()) {
            throw AnonymousClass001.A0P("Cannot resume in a disconnected state");
        }
        if (((R7K) this.A00).A07 == 4) {
            R7K r7k = (R7K) this.A00;
            synchronized (r7k) {
                if (r7k.A07 == 4) {
                    r7k.A01.resume();
                    r7k.A07 = 3;
                }
            }
        }
    }

    public boolean A04() {
        R7K r7k = (R7K) this.A00;
        return r7k.A07 == 3 || r7k.A07 == 4;
    }
}
