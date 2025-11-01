package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.data.communitymessaging.memberlist.model.CommunityMemberListSource;
import com.facebook.xapp.messaging.model.secondarydata.ParcelableSecondaryData;
import redex.C$StoreFenceHelper;

/* renamed from: X.CiR, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C26718CiR {
    public final CW9 A00;

    public C26718CiR(Context context, C0X0 c0x0, FbUserSession fbUserSession, CommunityMemberListSource communityMemberListSource, ParcelableSecondaryData parcelableSecondaryData, String str) {
        if (!AbstractC22352AkD.A1Z(str)) {
            throw C18P.A0h(str);
        }
        CW9 cw9 = new CW9();
        cw9.A03 = C1Y9.A02;
        cw9.A07 = C1YE.A01;
        cw9.A00 = context;
        cw9.A02 = fbUserSession;
        cw9.A06 = communityMemberListSource;
        cw9.A08 = parcelableSecondaryData;
        cw9.A01 = c0x0;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A00 = cw9;
    }
}
