package p000X;

import android.content.Context;
import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxFutureImpl;

/* loaded from: classes7.dex */
public final class G6k {
    public final void A00(Context context, View view, FbUserSession fbUserSession, EnumC28011By enumC28011By, MigColorScheme migColorScheme, long j) {
        boolean zA1a = AbstractC22357AkI.A1a(migColorScheme);
        if (view != null) {
            AbstractC22359AkK.A0g(context).A00(null, view, null, migColorScheme, null, C18N.A0t(context, 2132027043), null, -1, zA1a ? 1 : 0, false);
        }
        C29931Lm c29931LmA0L = AbstractC93734aB.A0L(fbUserSession, 82297);
        Integer numA02 = enumC28011By.A02();
        if (numA02 != null) {
            int iIntValue = numA02.intValue();
            MailboxFeature mailboxFeature = (MailboxFeature) c29931LmA0L.get();
            long j2 = iIntValue;
            InterfaceExecutorC879147r interfaceExecutorC879147rARm = mailboxFeature.mMailboxApiHandleMetaProvider.ARm(0);
            MailboxFutureImpl mailboxFutureImplA04 = AbstractC62092re.A04(interfaceExecutorC879147rARm);
            if (interfaceExecutorC879147rARm.CtE(new C35682Gyf(0, j, j2, mailboxFeature, mailboxFutureImplA04))) {
                return;
            }
            mailboxFutureImplA04.cancel(false);
        }
    }
}
