package p000X;

import android.content.Intent;
import android.webkit.JavascriptInterface;
import com.facebook.privacyflowtrigger.messenger.MessengerPrivacyFlowActivity;

/* renamed from: X.MyZ */
/* loaded from: classes9.dex */
public final class C48282MyZ {
    public final /* synthetic */ MessengerPrivacyFlowActivity A00;

    public C48282MyZ(MessengerPrivacyFlowActivity messengerPrivacyFlowActivity) {
        this.A00 = messengerPrivacyFlowActivity;
    }

    @JavascriptInterface
    public final void onSharesheetOpen(String str) {
        Intent intentA03 = AbstractC76803hP.A03();
        intentA03.setAction("android.intent.action.SEND");
        intentA03.putExtra("android.intent.extra.TEXT", str);
        intentA03.setType("text/plain");
        Intent intentCreateChooser = Intent.createChooser(intentA03, null);
        C24750yX.A0C(intentCreateChooser);
        AbstractC44811L6q.A0M().A0B(this.A00, intentCreateChooser);
    }
}
