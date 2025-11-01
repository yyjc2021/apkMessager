package p000X;

import java.util.HashMap;

/* loaded from: classes11.dex */
public final class SRQ extends AbstractC58556TRv {
    public long A00;
    public String A01;
    public String A02;
    public String A03;

    public final String toString() {
        HashMap mapA0w = AnonymousClass001.A0w();
        mapA0w.put("category", this.A01);
        mapA0w.put("action", this.A03);
        mapA0w.put("label", this.A02);
        return AbstractC58556TRv.A01("value", Long.valueOf(this.A00), mapA0w);
    }
}
