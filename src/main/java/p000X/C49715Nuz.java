package p000X;

/* renamed from: X.Nuz */
/* loaded from: classes9.dex */
public final class C49715Nuz implements OUD {
    public final /* synthetic */ C104754vS A00;
    public final /* synthetic */ InterfaceC162697jC A01;
    public final /* synthetic */ String A02;
    public final /* synthetic */ boolean A03;

    public C49715Nuz(C104754vS c104754vS, InterfaceC162697jC interfaceC162697jC, String str, boolean z) {
        this.A00 = c104754vS;
        this.A02 = str;
        this.A03 = z;
        this.A01 = interfaceC162697jC;
    }

    @Override // p000X.OUD
    public void Brk(InterfaceC50513OWf interfaceC50513OWf) {
        MGn mGnBAn = interfaceC50513OWf.BAn();
        if (mGnBAn != MGn.A0A) {
            this.A00.A07(N6C.A00(mGnBAn, MI9.A0D), this.A02);
            return;
        }
        C104754vS c104754vS = this.A00;
        NGU ngu = c104754vS.A00;
        if (ngu != null) {
            ngu.A03(null, this.A02);
        }
        if (((AbstractC22714AqG) c104754vS).A00.A08.AW6().A02() && !c104754vS.A05.A03() && (!C18N.A1X(C104494uz.A00(), 36314262023774425L) || !this.A03)) {
            c104754vS.A07.A07(this.A01);
        }
        c104754vS.A07(MI9.A0P, this.A02);
    }
}
