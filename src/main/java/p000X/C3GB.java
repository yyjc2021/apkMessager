package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.xapp.messaging.model.secondarydata.ParcelableSecondaryData;
import redex.C$StoreFenceHelper;

/* renamed from: X.3GB, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C3GB {
    public final C3CD A00;

    public C3GB(C0X0 c0x0, FbUserSession fbUserSession, ThreadKey threadKey, EnumC680738j enumC680738j, C4CP c4cp, EnumC35341fo enumC35341fo, ParcelableSecondaryData parcelableSecondaryData, String str) {
        if (!str.equals("All")) {
            throw C18P.A0h(str);
        }
        C3CD c3cd = new C3CD();
        c3cd.A02 = C1Y9.A02;
        c3cd.A07 = C1YE.A01;
        c3cd.A01 = fbUserSession;
        c3cd.A08 = enumC35341fo;
        c3cd.A00 = c0x0;
        c3cd.A05 = enumC680738j;
        c3cd.A04 = threadKey;
        c3cd.A09 = parcelableSecondaryData;
        c3cd.A06 = c4cp;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A00 = c3cd;
    }
}
