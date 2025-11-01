package p000X;

import com.facebook.auth.usersession.FbUserSession;

/* loaded from: classes7.dex */
public final class GQR {
    public final C273418w A00 = AbstractC93734aB.A0X();
    public final C273418w A01 = ECG.A0K();

    public static C62112rg A00(GQR gqr) {
        return C1NF.A00((C1NF) ((InterfaceC12540aG) gqr.A00.A00.get()), C1OD.A02, "messaging_notifications_routing_settings");
    }

    public static boolean A01(FbUserSession fbUserSession, GQR gqr) {
        return ((C40351pV) gqr.A01.A00.get()).A06(fbUserSession);
    }

    public final void A02(FbUserSession fbUserSession, long j) {
        if (A01(fbUserSession, this)) {
            C62112rg c62112rgA00 = A00(this);
            if (c62112rgA00.isSampled()) {
                AbstractC22352AkD.A1D(c62112rgA00, "dnd_toggle_updated");
                c62112rgA00.A6X("dnd_end_time", Long.valueOf(j));
                c62112rgA00.Beo();
            }
        }
    }

    public final void A03(FbUserSession fbUserSession, long j) {
        if (A01(fbUserSession, this)) {
            C62112rg c62112rgA00 = A00(this);
            if (c62112rgA00.isSampled()) {
                AbstractC22352AkD.A1D(c62112rgA00, "dnd_client_synced");
                c62112rgA00.A6X("dnd_end_time", Long.valueOf(j));
                c62112rgA00.Beo();
            }
        }
    }
}
