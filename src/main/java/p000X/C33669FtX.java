package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.google.common.collect.ImmutableList;
import redex.C$StoreFenceHelper;

/* renamed from: X.FtX, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C33669FtX {
    public final GJK A00;

    public C33669FtX(Context context, FbUserSession fbUserSession, C62082rd c62082rd, ThreadKey threadKey, ImmutableList immutableList, Long l, Long l2, String str, String str2, String str3) {
        if (!AbstractC22352AkD.A1Z(str)) {
            throw C18P.A0h(str);
        }
        GJK gjk = new GJK();
        gjk.A03 = C1Y9.A02;
        gjk.A05 = C1YE.A01;
        gjk.A00 = context;
        gjk.A09 = immutableList;
        gjk.A04 = threadKey;
        gjk.A0D = str2;
        gjk.A0E = str3;
        gjk.A0B = l;
        gjk.A02 = c62082rd;
        gjk.A01 = fbUserSession;
        gjk.A0A = l2;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A00 = gjk;
    }
}
