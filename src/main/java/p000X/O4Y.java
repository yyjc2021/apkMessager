package p000X;

/* loaded from: classes9.dex */
public final class O4Y implements C4LW {

    /* renamed from: $t */
    public final int f2994$t;

    public O4Y(int i) {
        this.f2994$t = i;
    }

    @Override // p000X.C4LW
    public void onFailure(Throwable th) {
    }

    @Override // p000X.C4LW
    public /* bridge */ /* synthetic */ void onSuccess(Object obj) {
        if (7 - this.f2994$t == 0) {
            AbstractC1519679d abstractC1519679d = (AbstractC1519679d) obj;
            if (abstractC1519679d == null || abstractC1519679d.A03 == null) {
                AbstractC44810L6p.A1P("Empty result received");
            }
        }
    }
}
