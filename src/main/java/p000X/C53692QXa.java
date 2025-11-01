package p000X;

import android.graphics.RectF;
import java.io.File;
import java.util.HashSet;
import java.util.Map;
import redex.C$StoreFenceHelper;

/* renamed from: X.QXa */
/* loaded from: classes10.dex */
public final class C53692QXa {
    public long A00;
    public long A01;
    public long A02;
    public long A03;
    public long A04;
    public RectF A05;
    public InterfaceC55723RnO A06;
    public QSS A07;
    public C53734QZx A08;
    public InterfaceC55970RtT A09;
    public C54044Qmv A0A;
    public Pf9 A0B;
    public C52400Pmg A0C;
    public QSX A0D;
    public C53862QhZ A0E;
    public File A0F;
    public String A0G;
    public String A0H;
    public HashSet A0I;
    public Map A0J;
    public boolean A0K;
    public boolean A0L;
    public boolean A0M;
    public boolean A0N;
    public boolean A0O;
    public boolean A0P;
    public boolean A0Q;
    public boolean A0R;
    public boolean A0S;
    public boolean A0T;
    public boolean A0U;

    public C53692QXa(QZ6 qz6) {
        this.A05 = AbstractC50864Ofz.A0R();
        this.A04 = -1L;
        this.A00 = -1L;
        this.A0K = false;
        this.A0L = false;
        this.A02 = -1L;
        this.A0I = AnonymousClass001.A0x();
        try {
            C52400Pmg c52400Pmg = new C52400Pmg();
            c52400Pmg.A00 = 1;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            this.A0C = c52400Pmg;
            this.A0F = qz6.A0G;
            String str = qz6.A0H;
            if (str != null) {
                this.A0H = str;
            }
            this.A0A = qz6.A0C;
            this.A05 = qz6.A08;
            this.A04 = qz6.A06;
            this.A00 = qz6.A03;
            this.A0K = qz6.A0K;
            this.A0L = qz6.A0L;
            this.A09 = qz6.A0B;
            this.A08 = qz6.A0A;
            this.A0E = qz6.A0F;
            this.A0O = qz6.A0O;
            this.A0N = qz6.A0N;
            this.A0M = qz6.A0M;
            this.A0D = qz6.A0E;
            this.A07 = qz6.A09;
            this.A0S = qz6.A0Q;
            this.A0U = qz6.A0T;
            this.A0P = qz6.A0P;
            this.A02 = qz6.A05;
            this.A0C = qz6.A0D;
            this.A0Q = qz6.A0S;
            this.A0R = qz6.A0U;
            this.A0I = qz6.A0J;
            this.A0G = qz6.A0I;
            this.A0T = qz6.A0R;
            this.A0B = qz6.A01;
            this.A0J = qz6.A02;
            this.A06 = qz6.A00;
        } catch (C52313PkT e) {
            throw AnonymousClass001.A0U(e);
        }
    }

    public C53692QXa() {
        this.A05 = AbstractC50864Ofz.A0R();
        this.A04 = -1L;
        this.A00 = -1L;
        this.A0K = false;
        this.A0L = false;
        this.A02 = -1L;
        this.A0I = AnonymousClass001.A0x();
        try {
            C52400Pmg c52400Pmg = new C52400Pmg();
            c52400Pmg.A00 = 1;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            this.A0C = c52400Pmg;
        } catch (C52313PkT e) {
            throw AnonymousClass001.A0U(e);
        }
    }
}
