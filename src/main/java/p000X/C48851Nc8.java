package p000X;

import android.content.Intent;
import android.os.ResultReceiver;
import androidx.activity.result.ActivityResult;
import com.android.billingclient.api.ProxyBillingActivityV2;

/* renamed from: X.Nc8 */
/* loaded from: classes9.dex */
public final /* synthetic */ class C48851Nc8 implements C0NP {
    public /* synthetic */ ProxyBillingActivityV2 A00;

    @Override // p000X.C0NP
    public final void Bnz(Object obj) {
        ProxyBillingActivityV2 proxyBillingActivityV2 = this.A00;
        ActivityResult activityResult = (ActivityResult) obj;
        Intent intent = activityResult.A01;
        int i = NQ8.A04(intent, "ProxyBillingActivityV2").A00;
        ResultReceiver resultReceiver = proxyBillingActivityV2.A01;
        if (resultReceiver != null) {
            resultReceiver.send(i, intent == null ? null : intent.getExtras());
        }
        int i2 = activityResult.A00;
        if (i2 != -1 || i != 0) {
            NQ8.A0A("ProxyBillingActivityV2", String.format("External offer dialog finished with resultCode: %s and billing's responseCode: %s", AbstractC44813L6s.A1b(i2, i)));
        }
        proxyBillingActivityV2.finish();
    }
}
