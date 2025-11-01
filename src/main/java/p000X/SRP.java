package p000X;

import java.util.HashMap;

/* loaded from: classes11.dex */
public final class SRP extends AbstractC58556TRv {
    public long A00;
    public String A01;
    public String A02;
    public String A03;

    public final String toString() {
        HashMap mapA0w = AnonymousClass001.A0w();
        mapA0w.put("variableName", this.A02);
        mapA0w.put("timeInMillis", Long.valueOf(this.A00));
        mapA0w.put("category", this.A01);
        return AbstractC58556TRv.A01("label", this.A03, mapA0w);
    }
}
