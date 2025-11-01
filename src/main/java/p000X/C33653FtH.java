package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.xapp.messaging.model.secondarydata.ParcelableSecondaryData;
import redex.C$StoreFenceHelper;

/* renamed from: X.FtH, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C33653FtH {
    public final EM6 A00;

    public C33653FtH(Context context, FbUserSession fbUserSession, ParcelableSecondaryData parcelableSecondaryData, String str) {
        if (!AbstractC22352AkD.A1Z(str)) {
            throw C18P.A0h(str);
        }
        EM6 em6 = new EM6();
        em6.A02 = C1Y9.A02;
        em6.A05 = C1YE.A01;
        em6.A00 = context;
        em6.A06 = parcelableSecondaryData;
        em6.A01 = fbUserSession;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A00 = em6;
    }
}
