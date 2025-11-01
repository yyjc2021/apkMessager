package p000X;

import com.facebook.messaging.locationpermission.launcher.LocationPermissionHeadlessActivity;

/* renamed from: X.KBr, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C42545KBr implements OWV {

    /* renamed from: $t */
    public final int f2388$t;
    public final Object A00;

    public C42545KBr(Object obj, int i) {
        this.f2388$t = i;
        this.A00 = obj;
    }

    @Override // p000X.OWV
    public void CDD() {
        if (2 - this.f2388$t != 0) {
            ((InterfaceC44620Kze) this.A00).D1e(false);
        } else {
            LocationPermissionHeadlessActivity.A1A((LocationPermissionHeadlessActivity) this.A00);
        }
    }

    @Override // p000X.OWV
    public void CDE() {
        if (2 - this.f2388$t != 0) {
            ((InterfaceC44620Kze) this.A00).D1e(true);
        } else {
            LocationPermissionHeadlessActivity.A1A((LocationPermissionHeadlessActivity) this.A00);
        }
    }
}
