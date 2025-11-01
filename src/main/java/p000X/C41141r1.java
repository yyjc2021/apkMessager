package p000X;

import android.content.Context;
import com.facebook.inject.FbInjector;

/* renamed from: X.1r1 */
/* loaded from: classes2.dex */
public final class C41141r1 implements C4L8 {
    public final Context A00;
    public final C0K4 A01;
    public final C0K4 A02;

    public C41141r1() {
        Context contextA00 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
        C24750yX.A0C(contextA00);
        this.A00 = contextA00;
        this.A01 = AnonymousClass016.A01(new C61812rB(this, 11));
        this.A02 = AnonymousClass016.A00(C0RG.A01, C1r2.A00);
    }

    @Override // p000X.C4L8
    public boolean AQP() {
        return ((Boolean) this.A02.getValue()).booleanValue() && ((C16390h0) this.A01.getValue()).A45;
    }

    @Override // p000X.C4L8
    public boolean AQU() {
        return ((Boolean) this.A02.getValue()).booleanValue() && ((C16390h0) this.A01.getValue()).A4K;
    }

    @Override // p000X.C4L8
    public boolean Bkd() {
        return C18P.A1Z(this.A02) && ((C16390h0) this.A01.getValue()).A8P;
    }

    @Override // p000X.C4L8
    public boolean Bkf() {
        return ((Boolean) this.A02.getValue()).booleanValue() && ((C16390h0) this.A01.getValue()).A8R;
    }

    @Override // p000X.C4L8
    public boolean Bkg() {
        return ((Boolean) this.A02.getValue()).booleanValue() && ((C16390h0) this.A01.getValue()).A8T;
    }

    @Override // p000X.C4L8
    public boolean D7s() {
        return C18P.A1Z(this.A02) && ((C16390h0) this.A01.getValue()).AA2;
    }

    @Override // p000X.C4L8
    public boolean D8l() {
        return ((Boolean) this.A02.getValue()).booleanValue() && ((C16390h0) this.A01.getValue()).AAf;
    }
}
