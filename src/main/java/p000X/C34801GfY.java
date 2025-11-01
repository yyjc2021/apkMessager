package p000X;

/* renamed from: X.GfY, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C34801GfY implements HMO {
    public final /* synthetic */ C32811FcW A00;
    public final /* synthetic */ C34800GfX A01;

    public C34801GfY(C32811FcW c32811FcW, C34800GfX c34800GfX) {
        this.A01 = c34800GfX;
        this.A00 = c32811FcW;
    }

    @Override // p000X.HMO
    public void ClI(C34381GKv c34381GKv, CharSequence charSequence) {
        C34800GfX c34800GfX = this.A01;
        CharSequence charSequence2 = c34800GfX.A02;
        if (charSequence == null) {
            if (charSequence2 != null) {
                return;
            }
        } else if (charSequence2 == null || !charSequence.toString().equals(charSequence2.toString())) {
            return;
        }
        this.A00.A02 = c34381GKv;
        C34800GfX.A01(c34800GfX);
    }
}
