package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadCustomization;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.xapp.messaging.capability.vector.Capabilities;
import redex.C$StoreFenceHelper;

/* loaded from: classes11.dex */
public final class TA7 {
    public final TLQ A00;

    public TA7(Context context, FbUserSession fbUserSession, ThreadKey threadKey, ThreadCustomization threadCustomization, ThreadSummary threadSummary, C58397TCz c58397TCz, InterfaceC60072U6i interfaceC60072U6i, Capabilities capabilities, C4LH c4lh, String str, String str2, boolean z) {
        if (!AbstractC22352AkD.A1Z(str)) {
            throw C18P.A0h(str);
        }
        TLQ tlq = new TLQ();
        tlq.A02 = C1Y9.A02;
        tlq.A06 = C1YE.A01;
        tlq.A00 = context;
        tlq.A01 = fbUserSession;
        tlq.A03 = threadKey;
        tlq.A05 = threadSummary;
        tlq.A0B = capabilities;
        tlq.A07 = c58397TCz;
        tlq.A04 = threadCustomization;
        tlq.A0C = c4lh;
        tlq.A0D = str2;
        tlq.A0E = z;
        tlq.A08 = interfaceC60072U6i;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A00 = tlq;
    }
}
