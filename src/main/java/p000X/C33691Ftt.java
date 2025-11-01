package p000X;

import android.content.Context;
import android.content.res.Resources;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.user.model.User;
import com.google.common.collect.ImmutableMap;
import redex.C$StoreFenceHelper;

/* renamed from: X.Ftt */
/* loaded from: classes7.dex */
public final class C33691Ftt {
    public final GT1 A00;

    public C33691Ftt(Context context, Resources resources, FbUserSession fbUserSession, ThreadSummary threadSummary, FNA fna, User user, ImmutableMap immutableMap, String str) {
        if (!str.equals("BlockView")) {
            throw C18P.A0h(str);
        }
        GT1 gt1 = new GT1();
        gt1.A04 = C1Y9.A02;
        gt1.A00 = -1;
        gt1.A06 = C1YE.A01;
        gt1.A03 = fbUserSession;
        gt1.A01 = context;
        gt1.A02 = resources;
        gt1.A0B = user;
        gt1.A05 = threadSummary;
        gt1.A07 = fna;
        gt1.A0C = immutableMap;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A00 = gt1;
    }
}
