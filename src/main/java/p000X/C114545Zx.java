package p000X;

import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.5Zx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C114545Zx implements C0JR, C0KZ {
    public C04O A00;
    public C04O A01;

    @NeverInline
    public C114545Zx() {
        C04O c04o = C04O.GREEN;
        this.A00 = c04o;
        this.A01 = c04o;
    }

    @Override // p000X.C0JR
    public void CAh(C04O c04o) {
        C24750yX.A0G(c04o, 0);
        this.A00 = c04o;
        C04O c04o2 = C04O.GREEN;
        AbstractC53952aj.A00 = (c04o == c04o2 && this.A01 == c04o2) ? false : true;
    }

    /* JADX WARN: Removed duplicated region for block: B:6:0x000f  */
    @Override // p000X.C0KZ
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void CZ6(C04O c04o) {
        boolean z;
        C24750yX.A0G(c04o, 0);
        this.A01 = c04o;
        C04O c04o2 = this.A00;
        C04O c04o3 = C04O.GREEN;
        if (c04o2 == c04o3) {
            z = c04o != c04o3;
        }
        AbstractC53952aj.A00 = z;
    }
}
