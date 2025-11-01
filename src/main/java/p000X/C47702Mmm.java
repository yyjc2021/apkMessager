package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.xapp.messaging.model.secondarydata.ParcelableSecondaryData;
import redex.C$StoreFenceHelper;

/* renamed from: X.Mmm, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C47702Mmm {
    public final LG9 A00;

    public C47702Mmm(Context context, FbUserSession fbUserSession, ThreadKey threadKey, C34131G8i c34131G8i, ParcelableSecondaryData parcelableSecondaryData, String str) {
        if (!AbstractC22352AkD.A1Z(str)) {
            throw C18P.A0h(str);
        }
        LG9 lg9 = new LG9();
        lg9.A02 = C1Y9.A02;
        lg9.A0I = C1YE.A01;
        lg9.A00 = context;
        lg9.A0F = threadKey;
        lg9.A0M = c34131G8i;
        lg9.A0Q = parcelableSecondaryData;
        lg9.A01 = fbUserSession;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A00 = lg9;
    }
}
