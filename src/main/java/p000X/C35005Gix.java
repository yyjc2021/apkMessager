package p000X;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import com.facebook.messaging.send.trigger.NavigationTrigger;
import com.google.common.base.Platform;
import java.util.Map;

/* renamed from: X.Gix */
/* loaded from: classes7.dex */
public final class C35005Gix implements OWS {
    public Context A00;
    public C0M4 A01;
    public C0M4 A02;
    public C0M4 A03;
    public InterfaceC76673fl A04;

    @Override // p000X.OWS
    public String Az0() {
        return "ACTION_MESSENGER_OPEN_THREAD";
    }

    @Override // p000X.OWS
    public void BQS(Context context, Bundle bundle, Map map) {
        if (bundle == null || Platform.stringIsNullOrEmpty(bundle.getString("BrowserLiteIntent.MessengerExtras.EXTRA_PAGE_ID"))) {
            return;
        }
        Intent intentA05 = ((C122035or) this.A02.get()).A05(((C51S) this.A03.get()).A02(Long.parseLong(bundle.getString("BrowserLiteIntent.MessengerExtras.EXTRA_PAGE_ID"))), EnumC28021Bz.A0S);
        intentA05.putExtra("modify_backstack_override", false);
        intentA05.addFlags(268435456);
        intentA05.putExtra("trigger", "messenger_browser_profile_icon");
        intentA05.putExtra("entrypoint", NavigationTrigger.A01(null, "messenger_browser_profile_icon", "browser_profile_icon"));
        AbstractC10200Or.A09((Context) this.A01.get(), intentA05);
    }
}
