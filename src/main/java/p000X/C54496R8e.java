package p000X;

/* renamed from: X.R8e, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C54496R8e implements C4ZH {
    public final /* synthetic */ int A00;
    public final /* synthetic */ QMe A01;
    public final /* synthetic */ C53506QKr A02;

    public C54496R8e(QMe qMe, C53506QKr c53506QKr, int i) {
        this.A02 = c53506QKr;
        this.A00 = i;
        this.A01 = qMe;
    }

    @Override // p000X.C4ZH
    public void C4R() {
        QMe qMe = this.A01;
        if (qMe != null) {
            C18N.A14(this.A02.A02).execute(new ROA(qMe));
        }
    }

    @Override // p000X.C4ZH
    public void CXd(long j) {
        C53506QKr c53506QKr = this.A02;
        C18N.A14(c53506QKr.A02).execute(new RV0(this.A01, c53506QKr, this.A00, j));
    }
}
