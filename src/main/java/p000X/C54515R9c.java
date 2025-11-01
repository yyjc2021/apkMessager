package p000X;

import java.io.IOException;

/* renamed from: X.R9c */
/* loaded from: classes10.dex */
public final class C54515R9c implements InterfaceC55814RqA {
    public final C132016Je A00;
    public final C7QL A01;
    public final C51450OtX A02;
    public final boolean A03;
    public final C132916Ms A04;
    public final /* synthetic */ C54513R9a A05;

    public C54515R9c(C132016Je c132016Je, C132916Ms c132916Ms, C7QL c7ql, C54513R9a c54513R9a, C51450OtX c51450OtX, boolean z) {
        this.A05 = c54513R9a;
        this.A02 = c51450OtX;
        this.A04 = c132916Ms;
        this.A00 = c132016Je;
        this.A03 = z;
        this.A01 = c7ql;
    }

    @Override // p000X.InterfaceC55814RqA
    public /* bridge */ /* synthetic */ void CUb(Object obj) throws C52138Pcm {
        C6NL c6nl = (C6NL) obj;
        C54513R9a c54513R9a = this.A05;
        R4E r4e = c54513R9a.A05;
        if (r4e != null) {
            r4e.A02(this.A00.A0R.A0K, c6nl.A0N, c6nl.A00);
        }
        if (this.A03) {
            long jA00 = C54513R9a.A00(this.A00, this.A01, c54513R9a);
            AbstractC103564sq.A02("HeroExo2LiveInitHelper", "Inline manifest was null, setting live edge latency now to: %d", C18N.A1a(jA00));
            this.A02.A04 = jA00;
        }
        C51450OtX c51450OtX = this.A02;
        c51450OtX.A0F = c6nl;
        if (c51450OtX.A08 != null) {
            if (c51450OtX.A0T.A10) {
                C51450OtX.A08(c51450OtX, false);
            } else {
                C51450OtX.A07(c51450OtX, false);
            }
        }
        c54513R9a.A0J.CUb(c6nl);
    }

    @Override // p000X.InterfaceC55814RqA
    public void CUc(IOException iOException) {
        this.A04.A00(iOException);
        this.A05.A0J.CUc(iOException);
    }
}
