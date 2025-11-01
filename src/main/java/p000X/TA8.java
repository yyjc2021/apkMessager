package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.dialog.MenuDialogParams;
import com.facebook.messaging.model.threads.ThreadSummary;
import redex.C$StoreFenceHelper;

/* loaded from: classes11.dex */
public final class TA8 {
    public final TLP A00;

    public TA8(Context context, FbUserSession fbUserSession, MenuDialogParams menuDialogParams, ThreadSummary threadSummary, C205909pl c205909pl, String str, int i, boolean z) {
        if (!str.equals("Active")) {
            throw C18P.A0h(str);
        }
        TLP tlp = new TLP();
        tlp.A03 = C1Y9.A02;
        tlp.A06 = C1YE.A01;
        tlp.A01 = context;
        tlp.A02 = fbUserSession;
        tlp.A04 = menuDialogParams;
        tlp.A05 = threadSummary;
        tlp.A0A = z;
        tlp.A00 = i;
        tlp.A07 = c205909pl;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A00 = tlp;
    }
}
