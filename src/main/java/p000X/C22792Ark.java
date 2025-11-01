package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.communitymessaging.plugins.channellist.communityprofileimage.CommunityProfileImageClickHandlerImplementation;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.xapp.messaging.model.secondarydata.ParcelableSecondaryData;
import java.util.concurrent.atomic.AtomicInteger;

/* renamed from: X.Ark, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C22792Ark {
    public CommunityProfileImageClickHandlerImplementation A00;
    public Object A01;
    public final Context A03;
    public final FbUserSession A04;
    public final InterfaceC875145m A06;
    public final ThreadKey A07;
    public final ParcelableSecondaryData A08;
    public final C4H2 A05 = C1Y9.A02;
    public final C1YE A02 = C1YE.A01;

    public C22792Ark(Context context, FbUserSession fbUserSession, InterfaceC875145m interfaceC875145m, ThreadKey threadKey, ParcelableSecondaryData parcelableSecondaryData) {
        this.A03 = context;
        this.A08 = parcelableSecondaryData;
        this.A06 = interfaceC875145m;
        this.A07 = threadKey;
        this.A04 = fbUserSession;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0030 A[Catch: Exception -> 0x0033, all -> 0x0039, TRY_LEAVE, TryCatch #1 {Exception -> 0x0033, blocks: (B:5:0x0010, B:7:0x0018, B:9:0x001e, B:10:0x002d, B:11:0x0030), top: B:23:0x0010, outer: #0 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean A00(C22792Ark c22792Ark) {
        Object obj;
        if (c22792Ark.A01 == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = c22792Ark.A02;
            c1ye.A02("messaging.communitymessaging.channellist.communityprofileimage.CommunityProfileImageClickHandlerImplementation");
            try {
                try {
                    if (C18Q.A0e(c22792Ark.A05, c1ye, atomicIntegerA15)) {
                        ThreadKey threadKey = c22792Ark.A07;
                        FbUserSession fbUserSession = c22792Ark.A04;
                        if (threadKey != null) {
                            c22792Ark.A00 = new CommunityProfileImageClickHandlerImplementation(c22792Ark.A03, fbUserSession, c22792Ark.A06, threadKey, c22792Ark.A08);
                            obj = C1Y5.A02;
                        } else {
                            obj = C1Y5.A03;
                        }
                        c22792Ark.A01 = obj;
                    }
                } catch (Exception e) {
                    c22792Ark.A01 = C1Y5.A03;
                    throw e;
                }
            } finally {
                C18P.A17(c1ye);
            }
        }
        return c22792Ark.A01 != C1Y5.A03;
    }
}
