package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.polling.datamodels.PollingPublishedOption;
import com.facebook.messaging.polling.plugins.interfaces.pollvoterslistdata.PollVotersListDataProviderInterfaceSpec$DataSourceOverride;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import redex.C$StoreFenceHelper;

/* renamed from: X.Cia, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C26727Cia {
    public final C27771D3g A00;

    public C26727Cia(Context context, C0X0 c0x0, FbUserSession fbUserSession, EnumC28011By enumC28011By, ThreadKey threadKey, PollingPublishedOption pollingPublishedOption, PollVotersListDataProviderInterfaceSpec$DataSourceOverride pollVotersListDataProviderInterfaceSpec$DataSourceOverride, C27463CvX c27463CvX, MigColorScheme migColorScheme, String str, String str2) {
        if (!AbstractC22352AkD.A1Z(str)) {
            throw C18P.A0h(str);
        }
        C27771D3g c27771D3g = new C27771D3g();
        c27771D3g.A03 = C1Y9.A02;
        c27771D3g.A07 = C1YE.A01;
        c27771D3g.A00 = context;
        c27771D3g.A02 = fbUserSession;
        c27771D3g.A0D = str2;
        c27771D3g.A0A = pollVotersListDataProviderInterfaceSpec$DataSourceOverride;
        c27771D3g.A0C = migColorScheme;
        c27771D3g.A08 = pollingPublishedOption;
        c27771D3g.A05 = enumC28011By;
        c27771D3g.A06 = threadKey;
        c27771D3g.A01 = c0x0;
        c27771D3g.A0B = c27463CvX;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A00 = c27771D3g;
    }
}
