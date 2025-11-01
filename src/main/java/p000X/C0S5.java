package p000X;

import android.content.Context;
import android.content.Intent;
import androidx.activity.result.ActivityResult;
import androidx.activity.result.IntentSenderRequest;

/* renamed from: X.0S5, reason: invalid class name */
/* loaded from: classes.dex */
public final class C0S5 extends AbstractC10790Rk {
    @Override // p000X.AbstractC10790Rk
    public /* bridge */ /* synthetic */ Intent A02(Context context, Object obj) {
        IntentSenderRequest intentSenderRequest = (IntentSenderRequest) obj;
        C24750yX.A0G(intentSenderRequest, 1);
        Intent intentPutExtra = AnonymousClass001.A08("androidx.activity.result.contract.action.INTENT_SENDER_REQUEST").putExtra("androidx.activity.result.contract.extra.INTENT_SENDER_REQUEST", intentSenderRequest);
        C24750yX.A0C(intentPutExtra);
        return intentPutExtra;
    }

    @Override // p000X.AbstractC10790Rk
    public /* bridge */ /* synthetic */ Object A03(Intent intent, int i) {
        return new ActivityResult(i, intent);
    }
}
