package p000X;

/* renamed from: X.KGb */
/* loaded from: classes8.dex */
public final class C42657KGb implements InterfaceC44533KyF {
    public OWV A00;
    public C38771IYi A01;
    public boolean A02;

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
        InterfaceC165107nL interfaceC165107nL = ((AbstractC38772IYj) this.A01).A01;
        Integer num = interfaceC165107nL.BRi(C38771IYi.A00) ? C0RG.A00 : interfaceC165107nL.BRi(C38771IYi.A01) ? C0RG.A01 : C0RG.A0C;
        if (num == C0RG.A0C || (this.A02 && num == C0RG.A01)) {
            this.A00.CDD();
        } else {
            onPermissionsGranted();
        }
    }
}
