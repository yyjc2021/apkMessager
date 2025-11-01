package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.xapp.messaging.capability.vector.Capabilities;
import redex.C$StoreFenceHelper;

/* loaded from: classes11.dex */
public final class TA0 {
    public final TRt A00;

    public TA0(Context context, C0X0 c0x0, FbUserSession fbUserSession, ThreadSummary threadSummary, InterfaceC141096ir interfaceC141096ir, InterfaceC36401HRb interfaceC36401HRb, Capabilities capabilities, String str) {
        if (!AbstractC22352AkD.A1Z(str)) {
            throw C18P.A0h(str);
        }
        TRt tRt = new TRt();
        tRt.A04 = C1Y9.A02;
        tRt.A00 = -1;
        tRt.A09 = C1YE.A01;
        tRt.A01 = context;
        tRt.A08 = threadSummary;
        tRt.A02 = c0x0;
        tRt.A0C = capabilities;
        tRt.A0A = interfaceC141096ir;
        tRt.A0B = interfaceC36401HRb;
        tRt.A03 = fbUserSession;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A00 = tRt;
    }
}
