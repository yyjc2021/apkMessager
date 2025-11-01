package p000X;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import java.util.Map;

/* renamed from: X.Giw */
/* loaded from: classes7.dex */
public final class C35004Giw implements OWS {
    public Context A00;
    public C49Y A01;
    public C48336MzW A02;
    public InterfaceC76673fl A03;

    @Override // p000X.OWS
    public String Az0() {
        return "MESSENGER_SPONSORED_MESSAGES_REPORT";
    }

    @Override // p000X.OWS
    public void BQS(Context context, Bundle bundle, Map map) {
        String string = bundle != null ? bundle.getString(AbstractC44809L6o.A00(71)) : null;
        Intent intentA08 = AnonymousClass001.A08("messenger_sponsored_messages_report_finished");
        intentA08.putExtra("messenger_sponsored_messages_ad_token", string);
        this.A01.Cur(intentA08);
        this.A02.A00(context);
    }
}
