package p000X;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import com.facebook.messaging.business.share.model.MessengerPlatformExtensibleShareContentFields;
import com.google.common.base.Platform;
import com.google.common.base.Preconditions;
import java.util.Map;

/* renamed from: X.Giv */
/* loaded from: classes7.dex */
public final class C35003Giv implements OWS {
    public Context A00;
    public InterfaceC76673fl A01;
    public C27687Czw A02;

    @Override // p000X.OWS
    public String Az0() {
        return "SHARE_LINK_IN_MESSENGER";
    }

    @Override // p000X.OWS
    public void BQS(Context context, Bundle bundle, Map map) {
        Object obj = map.get("url");
        Preconditions.checkNotNull(obj);
        String str = (String) obj;
        String string = bundle != null ? bundle.getString("BrowserLiteIntent.MessengerExtras.EXTRA_PAGE_ID") : null;
        Intent intentA08 = AnonymousClass001.A08("com.facebook.orca.notify.SECURE_VIEW");
        AbstractC93734aB.A1H(intentA08, "fb-messenger-sametask://share");
        if (Platform.stringIsNullOrEmpty(string)) {
            intentA08.putExtra("share_link_url", str);
        } else {
            MessengerPlatformExtensibleShareContentFields messengerPlatformExtensibleShareContentFields = new MessengerPlatformExtensibleShareContentFields(C0RG.A00, C0RG.A0C, null, null, null, null, null, null, null, str, null, null, null, null, string, null, null, null, null);
            intentA08.putExtra("ShareType", "ShareType.platformLinkShare");
            intentA08.putExtra("share_platform_extensible", messengerPlatformExtensibleShareContentFields);
            AbstractC93744aC.A17(context);
            C27687Czw.A00(messengerPlatformExtensibleShareContentFields);
        }
        intentA08.putExtra(AbstractC76793hO.A00(17), "browser_share_menu");
        intentA08.addFlags(268435456);
        AbstractC10200Or.A09(this.A00, intentA08);
    }
}
