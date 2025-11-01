package p000X;

import android.app.ResourcesManager;
import java.util.Map;

/* renamed from: X.5Qu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C112845Qu implements InterfaceC164107lb {
    @Override // p000X.InterfaceC164107lb
    public /* synthetic */ Map AGn() {
        return null;
    }

    @Override // p000X.InterfaceC164107lb
    public void BkW() {
        ResourcesManager resourcesManager = ResourcesManager.getInstance();
        if (resourcesManager != null) {
            synchronized (resourcesManager) {
            }
        }
    }

    @Override // p000X.InterfaceC164107lb
    public String getName() {
        return "ResourceManagerWatchdog";
    }
}
