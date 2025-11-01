package p000X;

/* renamed from: X.Tfy, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C58971Tfy implements UAF {
    public final /* synthetic */ UAG A00;

    public C58971Tfy(UAG uag) {
        this.A00 = uag;
    }

    @Override // p000X.UAF
    public void Bz7(String str, String str2) {
        this.A00.Bz7(str, str2);
    }

    @Override // p000X.UAF
    public /* bridge */ /* synthetic */ void CYN() {
        this.A00.onSuccess();
    }

    @Override // p000X.UAF
    public void onFailure(Throwable th) {
        this.A00.onFailure(th);
    }
}
