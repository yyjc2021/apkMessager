package p000X;

/* renamed from: X.Gi7 */
/* loaded from: classes7.dex */
public final class C34954Gi7 implements HMU {
    public final /* synthetic */ EVj A00;

    public C34954Gi7(EVj eVj) {
        this.A00 = eVj;
    }

    @Override // p000X.HMU
    public void CRx(Object obj) {
        EVj eVj = this.A00;
        String str = eVj.A0I;
        if (str == null) {
            throw AnonymousClass001.A0O();
        }
        if (str.length() == 0) {
            if (eVj.A0M || !eVj.A0f.get()) {
                eVj.A0f.set(true);
                if (eVj.A0N) {
                    return;
                }
                eVj.A0N = true;
                eVj.A1X();
            }
        }
    }
}
