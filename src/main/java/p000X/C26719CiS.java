package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.xapp.messaging.model.secondarydata.ParcelableSecondaryData;
import redex.C$StoreFenceHelper;

/* renamed from: X.CiS, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C26719CiS {
    public final CW2 A00;

    public C26719CiS(FbUserSession fbUserSession, C41681s6 c41681s6, InterfaceC30040E6d interfaceC30040E6d, MigColorScheme migColorScheme, ParcelableSecondaryData parcelableSecondaryData, String str) {
        if (!AbstractC22352AkD.A1Z(str)) {
            throw C18P.A0h(str);
        }
        CW2 cw2 = new CW2();
        cw2.A01 = C1Y9.A02;
        cw2.A06 = C1YE.A01;
        cw2.A00 = fbUserSession;
        cw2.A02 = c41681s6;
        cw2.A07 = migColorScheme;
        cw2.A04 = interfaceC30040E6d;
        cw2.A08 = parcelableSecondaryData;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A00 = cw2;
    }
}
