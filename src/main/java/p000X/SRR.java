package p000X;

import java.util.HashMap;

/* loaded from: classes11.dex */
public final class SRR extends AbstractC58556TRv {
    public int A00;
    public int A01;
    public int A02;
    public int A03;
    public int A04;
    public String A05;

    public final String toString() {
        HashMap mapA0w = AnonymousClass001.A0w();
        mapA0w.put("language", this.A05);
        mapA0w.put("screenColors", Integer.valueOf(this.A00));
        mapA0w.put("screenWidth", Integer.valueOf(this.A01));
        mapA0w.put(C18M.A00(2099), Integer.valueOf(this.A02));
        mapA0w.put("viewportWidth", Integer.valueOf(this.A03));
        return AbstractC58556TRv.A01("viewportHeight", Integer.valueOf(this.A04), mapA0w);
    }
}
