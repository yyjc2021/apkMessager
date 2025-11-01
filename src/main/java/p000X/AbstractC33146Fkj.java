package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.marketplace.plugins.threadsettings.threadsettingsrow.ThreadSettingsMarketplaceViewProfileRow;
import com.facebook.messaging.model.threads.ThreadSummary;
import redex.C$StoreFenceHelper;

/* renamed from: X.Fkj, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public abstract class AbstractC33146Fkj {
    public static ThreadSettingsMarketplaceViewProfileRow A00(Context context, FbUserSession fbUserSession, ThreadSummary threadSummary) {
        long j = ThreadSettingsMarketplaceViewProfileRow.A04;
        C18P.A1J(context, fbUserSession);
        ThreadSettingsMarketplaceViewProfileRow threadSettingsMarketplaceViewProfileRow = new ThreadSettingsMarketplaceViewProfileRow();
        threadSettingsMarketplaceViewProfileRow.A00 = context;
        threadSettingsMarketplaceViewProfileRow.A01 = fbUserSession;
        if (threadSummary == null) {
            throw AnonymousClass001.A0O();
        }
        threadSettingsMarketplaceViewProfileRow.A03 = threadSummary;
        threadSettingsMarketplaceViewProfileRow.A02 = C27791Ba.A00(context, 99832);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return threadSettingsMarketplaceViewProfileRow;
    }
}
