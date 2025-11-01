package p000X;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;

/* loaded from: classes9.dex */
public abstract class LLV extends AbstractC11930Wj {
    public final Context A00;

    public LLV(Context context) {
        super(context, new Handler(context.getMainLooper()));
        this.A00 = context;
    }

    @Override // p000X.AbstractC11930Wj
    public void A06(Intent intent, int i, Bundle bundle) {
        this.A00.startActivity(intent);
    }
}
