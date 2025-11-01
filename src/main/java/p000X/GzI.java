package p000X;

/* loaded from: classes7.dex */
public final class GzI implements InterfaceC44533KyF {
    public final /* synthetic */ C138126dU A00;

    public GzI(C138126dU c138126dU) {
        this.A00 = c138126dU;
    }

    @Override // p000X.InterfaceC44533KyF
    public void onPermissionsCheckCanceled() {
    }

    @Override // p000X.InterfaceC44533KyF
    public void onPermissionsGranted() {
        C138126dU.A06(this.A00);
    }

    @Override // p000X.InterfaceC44533KyF
    public void onPermissionsNotGranted(String[] strArr, String[] strArr2) {
    }
}
