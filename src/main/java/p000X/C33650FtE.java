package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.google.common.collect.ImmutableList;
import redex.C$StoreFenceHelper;

/* renamed from: X.FtE, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C33650FtE {
    public final GJG A00;

    public C33650FtE(Context context, FbUserSession fbUserSession, C41681s6 c41681s6, C34116G7o c34116G7o, MigColorScheme migColorScheme, ImmutableList immutableList, String str, int i, boolean z) {
        if (!str.equals("IndexRail")) {
            throw C18P.A0h(str);
        }
        GJG gjg = new GJG();
        gjg.A03 = C1Y9.A02;
        gjg.A08 = C1YE.A01;
        gjg.A02 = fbUserSession;
        gjg.A01 = context;
        gjg.A04 = c41681s6;
        gjg.A09 = migColorScheme;
        gjg.A0A = immutableList;
        gjg.A00 = i;
        gjg.A0B = z;
        gjg.A05 = c34116G7o;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A00 = gjg;
    }
}
