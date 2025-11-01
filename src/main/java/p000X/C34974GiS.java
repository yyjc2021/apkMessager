package p000X;

import android.content.Context;
import com.facebook.messaging.accountsettings.plugins.settings.mesetting.AccountSettingsSetting;

/* renamed from: X.GiS, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C34974GiS implements U9R {
    public final /* synthetic */ Context A00;
    public final /* synthetic */ AccountSettingsSetting A01;

    public C34974GiS(Context context, AccountSettingsSetting accountSettingsSetting) {
        this.A01 = accountSettingsSetting;
        this.A00 = context;
    }

    @Override // p000X.U9R
    public void onFailure(Throwable th) {
        AccountSettingsSetting accountSettingsSetting = this.A01;
        C273418w.A06(accountSettingsSetting.A05).softReport("Failed to re-fetch user cookies for web view", th);
        AccountSettingsSetting.A00(this.A00, accountSettingsSetting);
    }

    @Override // p000X.U9R
    public void onSuccess() {
        AccountSettingsSetting.A00(this.A00, this.A01);
    }
}
