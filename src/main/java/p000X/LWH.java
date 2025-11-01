package p000X;

import android.app.Activity;
import android.content.Intent;
import com.facebook.base.activity.FbFragmentActivity;
import kotlin.jvm.functions.Function0;

/* loaded from: classes9.dex */
public final class LWH extends LWM {
    public final /* synthetic */ FbFragmentActivity A00;
    public final /* synthetic */ Function0 A01;
    public final /* synthetic */ Function0 A02;

    public LWH(FbFragmentActivity fbFragmentActivity, Function0 function0, Function0 function02) {
        this.A00 = fbFragmentActivity;
        this.A02 = function0;
        this.A01 = function02;
    }

    @Override // p000X.C46G
    public void Bo2(Activity activity, Intent intent, int i, int i2) {
        if (i == 212) {
            this.A00.Co8(this);
            (i2 == -1 ? this.A02 : this.A01).invoke();
        }
    }
}
