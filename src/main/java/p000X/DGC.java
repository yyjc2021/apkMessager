package p000X;

import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleObserver;
import androidx.lifecycle.OnLifecycleEvent;
import com.facebook.messaging.encryptedbackups.setting.viewdata.EncryptedBackupsSettingFragmentViewData;

/* loaded from: classes6.dex */
public final class DGC implements LifecycleObserver {
    public final /* synthetic */ EncryptedBackupsSettingFragmentViewData A00;

    public DGC(EncryptedBackupsSettingFragmentViewData encryptedBackupsSettingFragmentViewData) {
        this.A00 = encryptedBackupsSettingFragmentViewData;
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
    public final void onDestroy() {
        EncryptedBackupsSettingFragmentViewData encryptedBackupsSettingFragmentViewData = this.A00;
        if (C24750yX.areEqual(encryptedBackupsSettingFragmentViewData.A0S.getValue(), C44.A00)) {
            C273418w.A0C(encryptedBackupsSettingFragmentViewData.A0F).markerEnd(679423802, (short) 467);
        }
    }
}
