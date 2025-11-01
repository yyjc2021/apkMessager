package p000X;

import android.content.Intent;
import com.facebook.messaging.sharing.broadcastflow.model.BroadcastFlowConfigModel;

/* loaded from: classes7.dex */
public final class HD1 implements Runnable {
    public static final String __redex_internal_original_name = "BroadcastFlowIntentModelParser$parseIntent$2";
    public final /* synthetic */ Intent A00;
    public final /* synthetic */ G53 A01;

    public HD1(Intent intent, G53 g53) {
        this.A00 = intent;
        this.A01 = g53;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Intent intent = this.A00;
        intent.setExtrasClassLoader(BroadcastFlowConfigModel.class.getClassLoader());
        this.A01.A03.set(intent.getParcelableExtra("extra_config_model"));
    }
}
