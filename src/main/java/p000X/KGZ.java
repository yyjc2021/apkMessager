package p000X;

import kotlin.jvm.functions.Function0;

/* loaded from: classes8.dex */
public final class KGZ implements InterfaceC44533KyF {
    public Function0 A00;

    @Override // p000X.InterfaceC44533KyF
    public void onPermissionsCheckCanceled() {
    }

    @Override // p000X.InterfaceC44533KyF
    public void onPermissionsGranted() {
        this.A00.invoke();
    }

    @Override // p000X.InterfaceC44533KyF
    public void onPermissionsNotGranted(String[] strArr, String[] strArr2) {
    }
}
