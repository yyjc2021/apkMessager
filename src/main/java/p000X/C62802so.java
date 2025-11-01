package p000X;

/* renamed from: X.2so, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C62802so implements InterfaceC90384Js {

    /* renamed from: $t */
    public final int f200$t;

    public C62802so(int i) {
        this.f200$t = i;
    }

    @Override // p000X.InterfaceC90384Js
    public /* bridge */ /* synthetic */ Object get() {
        boolean z;
        switch (this.f200$t) {
            case 0:
            case 3:
                z = true;
                break;
            case 1:
                z = false;
                break;
            case 2:
                return "";
            default:
                return null;
        }
        return Boolean.valueOf(z);
    }
}
