package p000X;

import java.util.HashMap;

/* loaded from: classes11.dex */
public final class SRN extends AbstractC58556TRv {
    public String A00;
    public String A01;
    public String A02;

    public final String toString() {
        HashMap mapA0w = AnonymousClass001.A0w();
        mapA0w.put("network", this.A00);
        mapA0w.put("action", this.A01);
        return AbstractC58556TRv.A01("target", this.A02, mapA0w);
    }
}
