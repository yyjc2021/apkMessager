package p000X;

import redex.C$StoreFenceHelper;

/* renamed from: X.TNz, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C58555TNz {
    public static final /* synthetic */ C58555TNz A00 = new C58555TNz();

    /* JADX WARN: Multi-variable type inference failed */
    public static final UBX A00(long j) {
        C58754Tc6 c58754Tc6;
        if (j != 16) {
            C58753Tc5 c58753Tc5 = new C58753Tc5();
            c58753Tc5.A00 = j;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            c58754Tc6 = c58753Tc5;
        } else {
            c58754Tc6 = C58754Tc6.A00;
        }
        return c58754Tc6;
    }
}
