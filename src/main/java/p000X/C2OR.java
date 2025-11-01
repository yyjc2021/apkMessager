package p000X;

import java.io.File;
import java.util.Map;

/* renamed from: X.2OR */
/* loaded from: classes2.dex */
public final class C2OR {
    public final C32471a2 A00;
    public final File A01;
    public final Map A02;
    public final Map A03;

    public C2OR(C2OQ c2oq) {
        this.A00 = c2oq.A00;
        this.A01 = c2oq.A01;
        Map map = c2oq.A02;
        this.A02 = map != null ? C05A.A0A(map) : C05A.A0E();
        Map map2 = c2oq.A03;
        this.A03 = map2 == null ? C05A.A0E() : map2;
    }

    public C2OR(File file) {
        this.A00 = null;
        this.A01 = file;
        C08540Fu c08540FuA0E = C05A.A0E();
        this.A02 = c08540FuA0E;
        this.A03 = c08540FuA0E;
    }
}
