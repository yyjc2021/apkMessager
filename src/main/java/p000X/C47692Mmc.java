package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.xapp.messaging.model.secondarydata.ParcelableSecondaryData;
import redex.C$StoreFenceHelper;

/* renamed from: X.Mmc, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C47692Mmc {
    public final MUp A00;

    public C47692Mmc(C0X0 c0x0, FbUserSession fbUserSession, ThreadKey threadKey, ParcelableSecondaryData parcelableSecondaryData, String str) {
        if (!AbstractC22352AkD.A1Z(str)) {
            throw C18P.A0h(str);
        }
        MUp mUp = new MUp();
        mUp.A02 = C1Y9.A02;
        mUp.A04 = C1YE.A01;
        mUp.A01 = fbUserSession;
        mUp.A00 = c0x0;
        mUp.A03 = threadKey;
        mUp.A05 = parcelableSecondaryData;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A00 = mUp;
    }
}
