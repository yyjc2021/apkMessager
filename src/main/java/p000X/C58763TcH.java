package p000X;

import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleObserver;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import com.facebook.messaging.graph.plugins.sharecontact.privacycontrol.privacysettings.ContactSharePrivacyControlSettingsRow;

/* renamed from: X.TcH, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C58763TcH implements LifecycleObserver {
    public final /* synthetic */ ContactSharePrivacyControlSettingsRow A00;

    public C58763TcH(ContactSharePrivacyControlSettingsRow contactSharePrivacyControlSettingsRow) {
        this.A00 = contactSharePrivacyControlSettingsRow;
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_CREATE)
    public void onCreate(LifecycleOwner lifecycleOwner) {
        C273418w.A0G(this.A00.A04);
    }
}
