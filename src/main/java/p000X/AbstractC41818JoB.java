package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.photos.service.MediaMessageItem;

/* renamed from: X.JoB, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public abstract class AbstractC41818JoB {
    public static final boolean A00(FbUserSession fbUserSession, MediaMessageItem mediaMessageItem) {
        boolean zA0Q = C24750yX.A0Q(0, mediaMessageItem, fbUserSession);
        C271918d c271918dA00 = C271918d.A00(68355);
        if (mediaMessageItem.AuJ() == zA0Q) {
            c271918dA00.get();
            if (C149516xq.A00(fbUserSession)) {
                return zA0Q;
            }
        }
        return false;
    }

    public static final boolean A01(FbUserSession fbUserSession, MediaMessageItem mediaMessageItem) {
        boolean zA0Q = C24750yX.A0Q(0, mediaMessageItem, fbUserSession);
        C271918d c271918dA00 = C271918d.A00(68355);
        int iAuJ = mediaMessageItem.AuJ();
        if (iAuJ == 2 || iAuJ == zA0Q) {
            c271918dA00.get();
            if (C149516xq.A00(fbUserSession)) {
                return zA0Q;
            }
        }
        return false;
    }

    public static final boolean A02(FbUserSession fbUserSession, MediaMessageItem mediaMessageItem) {
        C24750yX.A0G(fbUserSession, 1);
        C271918d c271918dA00 = C271918d.A00(68355);
        if (mediaMessageItem.AuJ() != 2) {
            return false;
        }
        c271918dA00.get();
        return C149516xq.A00(fbUserSession);
    }
}
