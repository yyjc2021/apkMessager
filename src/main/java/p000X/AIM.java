package p000X;

import android.content.Context;
import android.content.Intent;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.messengerprefs.OrcaNotificationPreferenceActivity;

/* loaded from: classes5.dex */
public final class AIM implements InterfaceC22036AeY {
    public FbUserSession A00;

    @Override // p000X.InterfaceC22036AeY
    public void BPl(Context context, InterfaceC1519178w interfaceC1519178w) {
        C24750yX.A0I(context, interfaceC1519178w);
        if (interfaceC1519178w instanceof C159297dP) {
            AbstractC10200Or.A09(context, new Intent(context, (Class<?>) OrcaNotificationPreferenceActivity.class));
        }
    }
}
