package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import redex.C$StoreFenceHelper;

/* renamed from: X.MhR, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public abstract class AbstractC47396MhR {
    /* JADX WARN: Multi-variable type inference failed */
    public static final ND6 A00(Context context) {
        O16 o16;
        C24750yX.A0G(context, 0);
        try {
            NFV nfv = new NFV();
            NFV.A01(context, nfv);
            C02P c02p = ((C02S) C273418w.A0D(nfv.A01)).A02;
            C02P c02p2 = C02P.A0Q;
            FbUserSession fbUserSession = (FbUserSession) nfv.A0D.getValue();
            if (c02p == c02p2) {
                C24750yX.A0G(fbUserSession, 1);
                O17 o17 = new O17();
                o17.A00 = fbUserSession;
                o16 = o17;
            } else {
                C24750yX.A0G(fbUserSession, 1);
                O16 o162 = new O16();
                o162.A00 = fbUserSession;
                o16 = o162;
            }
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            nfv.A02 = o16;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            ND6 nd6 = new ND6();
            nd6.A00 = nfv;
            nd6.A01 = (OZX) nfv.A0B.getValue();
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            return nd6;
        } catch (Exception e) {
            C18960nH.A0R("XCCU", e, "Failed to create DeviceContactsUpdater");
            return null;
        }
    }
}
