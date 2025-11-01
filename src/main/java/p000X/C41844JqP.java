package p000X;

import com.facebook.locationsharing.core.models.LocationSharingPresenterState;
import redex.C$StoreFenceHelper;

/* renamed from: X.JqP, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C41844JqP {
    public static final C37740Hvs A01 = new C37740Hvs();
    public String A00;

    public static JAP A00(LocationSharingPresenterState locationSharingPresenterState, Throwable th, boolean z) {
        C37740Hvs c37740Hvs = A01;
        JAP jap = new JAP();
        jap.A04 = z;
        jap.A03 = th;
        if (th != null) {
            iA05 = th.getMessage() != null ? AbstractC93734aB.A05(th.getMessage(), 0) : 0;
            if (th.getLocalizedMessage() != null) {
                iA05 = AbstractC93734aB.A05(th.getLocalizedMessage(), iA05);
            }
        }
        jap.A00 = iA05;
        jap.A02 = locationSharingPresenterState;
        jap.A01 = c37740Hvs;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return jap;
    }

    public static C41638Jku A01(JAP jap) {
        return new C41638Jku((InterfaceC44624Kzi) jap.A01.A00(jap.A02));
    }
}
