package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.polling.plugins.interfaces.polldetailsdata.PollDetailsDataInterfaceSpec$DataSourceOverride;
import com.facebook.xapp.messaging.capability.vector.Capabilities;
import com.google.common.collect.ImmutableList;
import redex.C$StoreFenceHelper;

/* loaded from: classes11.dex */
public final class TA5 {
    public final C57217Sj1 A00;

    public TA5(Context context, FbUserSession fbUserSession, ThreadKey threadKey, PollDetailsDataInterfaceSpec$DataSourceOverride pollDetailsDataInterfaceSpec$DataSourceOverride, Capabilities capabilities, ImmutableList immutableList, String str) {
        if (!AbstractC22352AkD.A1Z(str)) {
            throw C18P.A0h(str);
        }
        C57217Sj1 c57217Sj1 = new C57217Sj1();
        c57217Sj1.A02 = C1Y9.A02;
        c57217Sj1.A05 = C1YE.A01;
        c57217Sj1.A00 = context;
        c57217Sj1.A01 = fbUserSession;
        c57217Sj1.A07 = pollDetailsDataInterfaceSpec$DataSourceOverride;
        c57217Sj1.A08 = capabilities;
        c57217Sj1.A09 = immutableList;
        c57217Sj1.A04 = threadKey;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A00 = c57217Sj1;
    }
}
