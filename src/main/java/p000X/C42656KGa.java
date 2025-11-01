package p000X;

/* renamed from: X.KGa */
/* loaded from: classes8.dex */
public final class C42656KGa implements InterfaceC44533KyF {
    public OWV A00;
    public C38770IYh A01;

    @Override // p000X.InterfaceC44533KyF
    public void onPermissionsCheckCanceled() {
        this.A00.CDD();
    }

    @Override // p000X.InterfaceC44533KyF
    public void onPermissionsGranted() {
        this.A01.A01(this.A00);
    }

    @Override // p000X.InterfaceC44533KyF
    public void onPermissionsNotGranted(String[] strArr, String[] strArr2) {
        if ((((AbstractC38772IYj) this.A01).A01.BRi(C38770IYh.A00) ? C0RG.A00 : C0RG.A0C) == C0RG.A0C) {
            this.A00.CDD();
        } else {
            onPermissionsGranted();
        }
    }
}
