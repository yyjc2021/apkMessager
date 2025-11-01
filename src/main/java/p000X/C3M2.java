package p000X;

import redex.C$StoreFenceHelper;

/* renamed from: X.3M2, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C3M2 {
    public static final /* synthetic */ C3M2 A00 = new C3M2();

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:16:0x002f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final InterfaceC76593fb A00(String str) {
        C3VX c3vx;
        C24750yX.A0G(str, 0);
        if (str.length() == 0) {
            return null;
        }
        char cCharAt = str.charAt(0);
        if (cCharAt == 'p') {
            C3VX c3vx2 = new C3VX();
            c3vx2.A00 = str;
            c3vx = c3vx2;
        } else if (cCharAt == 'q') {
            C3VZ c3vz = new C3VZ();
            c3vz.A00 = str;
            c3vx = c3vz;
        } else if (cCharAt != 's') {
            C3VY c3vy = new C3VY();
            c3vy.A00 = str;
            c3vx = c3vy;
        }
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c3vx;
    }
}
