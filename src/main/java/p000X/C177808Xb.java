package p000X;

/* renamed from: X.8Xb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C177808Xb implements C4LW {
    public C41681s6 A00;

    @Override // p000X.C4LW
    public void onFailure(Throwable th) {
    }

    @Override // p000X.C4LW
    public /* bridge */ /* synthetic */ void onSuccess(Object obj) {
        if (obj != null) {
            C41681s6 c41681s6 = this.A00;
            if (c41681s6.A02 != null) {
                c41681s6.A0T(new C52122Sr(new Object[]{obj}, 2), "updateState:PhotoComponent.onUpdateOverlay");
            }
        }
    }
}
