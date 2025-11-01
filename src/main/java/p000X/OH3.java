package p000X;

import android.content.Context;
import java.util.concurrent.Callable;

/* loaded from: classes9.dex */
public final class OH3 implements Callable {
    public final /* synthetic */ Context A00;

    public OH3(Context context) {
        this.A00 = context;
    }

    @Override // java.util.concurrent.Callable
    public final /* synthetic */ Object call() {
        return this.A00.getSharedPreferences("google_sdk_flags", 0);
    }
}
