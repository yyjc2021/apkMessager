package p000X;

import android.content.Intent;
import android.os.Bundle;
import com.facebook.messaging.threadsettings2.activity.ThreadSettingsActivity;

/* renamed from: X.Gu4 */
/* loaded from: classes7.dex */
public final class C35541Gu4 implements HPW {
    public final /* synthetic */ ThreadSettingsActivity A00;

    public C35541Gu4(ThreadSettingsActivity threadSettingsActivity) {
        this.A00 = threadSettingsActivity;
    }

    @Override // p000X.HPW
    public void CZY(int i, Bundle bundle) {
        Intent intentA03 = AbstractC76803hP.A03();
        if (bundle != null) {
            intentA03.putExtras(bundle);
        }
        ThreadSettingsActivity threadSettingsActivity = this.A00;
        threadSettingsActivity.setResult(i, intentA03);
        threadSettingsActivity.finish();
    }

    @Override // p000X.HPW
    public void CcD() {
        this.A00.finish();
    }
}
