package p000X;

import kotlin.jvm.functions.Function0;

/* renamed from: X.Nzc, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C49799Nzc implements InterfaceC44533KyF {

    /* renamed from: $t */
    public final int f2960$t;
    public final Object A00;
    public final Object A01;

    public C49799Nzc(Object obj, Object obj2, int i) {
        this.f2960$t = i;
        this.A00 = obj2;
        this.A01 = obj;
    }

    @Override // p000X.InterfaceC44533KyF
    public void onPermissionsCheckCanceled() {
        switch (this.f2960$t) {
            case 0:
                break;
            case 1:
                ((InterfaceC44533KyF) this.A00).onPermissionsCheckCanceled();
                Function0 function0 = ((CEU) this.A01).A07;
                if (function0 != null) {
                    function0.invoke();
                    break;
                }
                break;
            default:
                ((InterfaceC44533KyF) this.A00).onPermissionsCheckCanceled();
                ((C26199CYf) this.A01).A05.BxJ();
                break;
        }
    }

    @Override // p000X.InterfaceC44533KyF
    public void onPermissionsGranted() {
        switch (this.f2960$t) {
            case 0:
                C48993Nee c48993Nee = ((C47648Mls) this.A01).A00;
                boolean z = c48993Nee.A06;
                InterfaceC50502OVt interfaceC50502OVt = c48993Nee.A03;
                if (!z) {
                    interfaceC50502OVt.deactivate();
                    break;
                } else {
                    interfaceC50502OVt.A3x(c48993Nee);
                    break;
                }
            case 1:
                ((InterfaceC44533KyF) this.A00).onPermissionsGranted();
                Function0 function0 = ((CEU) this.A01).A07;
                if (function0 != null) {
                    function0.invoke();
                    break;
                }
                break;
            default:
                ((InterfaceC44533KyF) this.A00).onPermissionsGranted();
                ((C26199CYf) this.A01).A05.BxJ();
                break;
        }
    }

    @Override // p000X.InterfaceC44533KyF
    public void onPermissionsNotGranted(String[] strArr, String[] strArr2) {
        switch (this.f2960$t) {
            case 0:
                break;
            case 1:
                ((InterfaceC44533KyF) this.A00).onPermissionsNotGranted(strArr, strArr2);
                Function0 function0 = ((CEU) this.A01).A07;
                if (function0 != null) {
                    function0.invoke();
                    break;
                }
                break;
            default:
                ((InterfaceC44533KyF) this.A00).onPermissionsNotGranted(strArr, strArr2);
                ((C26199CYf) this.A01).A05.BxJ();
                break;
        }
    }
}
