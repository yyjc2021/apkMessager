package p000X;

/* loaded from: classes8.dex */
public final class J7B {
    public HTZ A00;
    public HTZ A01;

    public final void A00(int i, Object obj) {
        if (obj != null) {
            HTZ htzA07 = this.A01;
            if (htzA07 == null) {
                htzA07 = this.A00.A07();
                this.A01 = htzA07;
            }
            htzA07.A06.put(i, obj);
        }
    }
}
