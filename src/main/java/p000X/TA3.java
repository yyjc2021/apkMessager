package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.LithoView;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.xapp.messaging.model.secondarydata.ParcelableSecondaryData;
import redex.C$StoreFenceHelper;

/* loaded from: classes11.dex */
public final class TA3 {
    public final C57209Sir A00;

    public TA3(Context context, C0X0 c0x0, FbUserSession fbUserSession, LithoView lithoView, C3GY c3gy, ThreadKey threadKey, C4CP c4cp, ParcelableSecondaryData parcelableSecondaryData, String str) {
        if (!AbstractC22352AkD.A1Z(str)) {
            throw C18P.A0h(str);
        }
        C57209Sir c57209Sir = new C57209Sir();
        c57209Sir.A03 = C1Y9.A02;
        c57209Sir.A08 = C1YE.A01;
        c57209Sir.A00 = context;
        c57209Sir.A01 = c0x0;
        c57209Sir.A05 = c3gy;
        c57209Sir.A02 = fbUserSession;
        c57209Sir.A04 = lithoView;
        c57209Sir.A06 = threadKey;
        c57209Sir.A09 = parcelableSecondaryData;
        c57209Sir.A07 = c4cp;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A00 = c57209Sir;
    }
}
