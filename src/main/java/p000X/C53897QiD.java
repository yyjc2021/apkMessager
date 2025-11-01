package p000X;

import java.io.File;
import java.net.URL;
import java.util.concurrent.TimeUnit;
import redex.C$StoreFenceHelper;

/* renamed from: X.QiD */
/* loaded from: classes10.dex */
public final class C53897QiD {
    public int A00;
    public long A01;
    public long A02;
    public C51764P1g A03;
    public final C52857Pud A04;

    public C53897QiD(File file) {
        PeT peT = PeT.A05;
        C52857Pud c52857Pud = new C52857Pud();
        c52857Pud.A01 = null;
        c52857Pud.A02 = null;
        c52857Pud.A00 = peT;
        this.A04 = c52857Pud;
        this.A02 = -1L;
        this.A01 = -1L;
        this.A00 = -1;
        c52857Pud.A01 = file;
    }

    public final C52891PvD A00() {
        C52857Pud c52857Pud = this.A04;
        c52857Pud.A00();
        C51764P1g c51764P1g = this.A03;
        if (c51764P1g == null) {
            c51764P1g = new C51764P1g(TimeUnit.MILLISECONDS, -1L, -1L);
            this.A03 = c51764P1g;
        }
        C52891PvD c52891PvD = new C52891PvD();
        if (c51764P1g == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        c52891PvD.A03 = c51764P1g;
        c52891PvD.A02 = this.A02;
        c52891PvD.A01 = this.A01;
        c52891PvD.A00 = this.A00;
        c52891PvD.A04 = c52857Pud;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c52891PvD;
    }

    public C53897QiD(URL url) {
        PeT peT = PeT.A05;
        C52857Pud c52857Pud = new C52857Pud();
        c52857Pud.A01 = null;
        c52857Pud.A02 = null;
        c52857Pud.A00 = peT;
        this.A04 = c52857Pud;
        this.A02 = -1L;
        this.A01 = -1L;
        this.A00 = -1;
        c52857Pud.A02 = url;
    }

    public C53897QiD() {
        PeT peT = PeT.A05;
        C52857Pud c52857Pud = new C52857Pud();
        c52857Pud.A01 = null;
        c52857Pud.A02 = null;
        c52857Pud.A00 = peT;
        this.A04 = c52857Pud;
        this.A02 = -1L;
        this.A01 = -1L;
        this.A00 = -1;
    }
}
