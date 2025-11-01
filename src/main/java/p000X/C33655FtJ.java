package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.xapp.messaging.model.secondarydata.ParcelableSecondaryData;
import kotlin.jvm.functions.Function0;
import redex.C$StoreFenceHelper;

/* renamed from: X.FtJ, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C33655FtJ {
    public final C32833Fd0 A00;

    public C33655FtJ(Context context, FbUserSession fbUserSession, C4CP c4cp, ParcelableSecondaryData parcelableSecondaryData, Runnable runnable, String str, Function0 function0, boolean z, boolean z2) {
        if (!AbstractC22352AkD.A1Z(str)) {
            throw C18P.A0h(str);
        }
        C32833Fd0 c32833Fd0 = new C32833Fd0();
        c32833Fd0.A02 = C1Y9.A02;
        c32833Fd0.A09 = C1YE.A01;
        c32833Fd0.A00 = context;
        c32833Fd0.A0B = parcelableSecondaryData;
        c32833Fd0.A05 = c4cp;
        c32833Fd0.A01 = fbUserSession;
        c32833Fd0.A0L = z;
        c32833Fd0.A0K = z2;
        c32833Fd0.A0I = runnable;
        c32833Fd0.A0J = function0;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A00 = c32833Fd0;
    }
}
