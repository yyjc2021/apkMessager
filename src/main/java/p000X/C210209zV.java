package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import redex.C$StoreFenceHelper;

/* renamed from: X.9zV */
/* loaded from: classes5.dex */
public final class C210209zV {
    public static C21450ANe A00(Context context, FbUserSession fbUserSession, C146096ru c146096ru, ThreadKey threadKey, C205799pX c205799pX, boolean z, boolean z2) {
        C21450ANe c21450ANe = new C21450ANe();
        c21450ANe.A01 = fbUserSession;
        c21450ANe.A00 = context;
        c21450ANe.A03 = threadKey;
        c21450ANe.A04 = c205799pX;
        c21450ANe.A02 = c146096ru;
        c21450ANe.A05 = new C146136ry(context, c146096ru, (InterfaceC77103i2) C271818c.A00(66287).get(), new C187728sQ(c21450ANe, 17), z, z2);
        C0VW c0vwA00 = AbstractC07270Ab.A00(C146146rz.A0L);
        c21450ANe.A06 = c0vwA00;
        c21450ANe.A07 = c0vwA00;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c21450ANe;
    }
}
