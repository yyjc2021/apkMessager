package p000X;

import android.content.Context;
import android.net.Uri;
import com.facebook.common.callercontext.CallerContext;
import java.util.concurrent.TimeUnit;

/* loaded from: classes8.dex */
public final class KHN implements InterfaceC55819RqF {
    public static C2D2 A00(Context context, CallerContext callerContext, C2CD c2cd) {
        if (context != null && !C2CI.A04()) {
            C2CI.A02(context);
        }
        C4AG c4agA09 = C2CI.A00().A0A().A09(c2cd, callerContext);
        try {
            C2D2 c2d2 = (C2D2) AbstractC40378JBv.A00(c4agA09, TimeUnit.MILLISECONDS, -1L);
            c4agA09.AGF();
            C2D2 c2d2A00 = (c2d2 == null || !(c2d2.A09() instanceof C2D5)) ? null : ((C2D5) c2d2.A09()).A00();
            c2d2.close();
            return c2d2A00;
        } catch (Throwable th) {
            throw C18N.A0r("Failed to fetch the bitmap", th);
        }
    }

    @Override // p000X.InterfaceC55819RqF
    public C2D2 Be6(Context context, Uri uri) {
        return A00(context, null, AbstractC36440HSv.A0M(C0C4.A04(uri.toString())));
    }

    @Override // p000X.InterfaceC55819RqF
    public C2D2 Be7(Context context, Uri uri, CallerContext callerContext) {
        return A00(context, callerContext, AbstractC36440HSv.A0M(C0C4.A04(uri.toString())));
    }
}
