package p000X;

import com.facebook.auth.usersession.FbUserSession;

/* renamed from: X.8ux */
/* loaded from: classes5.dex */
public final class C188728ux {
    public final C273418w A00 = AbstractC165607oQ.A0L();

    public final void A00(int i, boolean z) {
        if (C18N.A1X(C1CO.A08(), 36322997986217659L)) {
            C273418w c273418w = this.A00;
            C273418w.A0C(c273418w).markerStart(595469632, i);
            C273418w.A0C(c273418w).markerAnnotate(595469632, i, "player_type", z ? "groot" : "rvp");
        }
    }

    public final void A01(FbUserSession fbUserSession, int i) {
        if (C18N.A1X(C1CO.A0A(fbUserSession), 36322997986217659L)) {
            C273418w.A0C(this.A00).markerEnd(595461397, i, (short) 3);
        }
    }

    public final void A02(FbUserSession fbUserSession, int i) {
        if (C18N.A1X(C1CO.A0A(fbUserSession), 36322997986217659L)) {
            C273418w.A0C(this.A00).markerEnd(595461397, i, (short) 2);
        }
    }

    public final void A03(FbUserSession fbUserSession, C6IX c6ix, int i, boolean z) {
        C24750yX.A0G(fbUserSession, 0);
        if (C18N.A1X(C1CO.A08(), 36322997986217659L)) {
            if (c6ix == C6IX.A03) {
                C273418w.A0C(this.A00).markerStart(595463252, i, "player_type", z ? "groot" : "rvp");
            }
            C273418w c273418w = this.A00;
            C273418w.A0C(c273418w).markerPoint(595463252, i, "status", c6ix.value);
            int iOrdinal = c6ix.ordinal();
            if (iOrdinal == 9 || iOrdinal == 7 || iOrdinal == 8) {
                C273418w.A0C(c273418w).markerEnd(595463252, i, (short) 2);
            } else if (iOrdinal == 10) {
                C273418w.A0C(c273418w).markerEnd(595463252, i, (short) 3);
            }
        }
    }
}
