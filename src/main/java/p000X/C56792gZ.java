package p000X;

import com.facebook.messaging.analytics.ttrc.surface.inbox.event.OnInboxTrayFrameDrawn;
import java.util.Collections;
import java.util.Set;

/* renamed from: X.2gZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C56792gZ implements C48v {
    public static final C56792gZ A00 = new C56792gZ();
    public static final Set A01;

    static {
        Set setSingleton = Collections.singleton(new OnInboxTrayFrameDrawn(0).A01);
        C24750yX.A0C(setSingleton);
        A01 = setSingleton;
    }

    @Override // p000X.C48v
    public Set B6U() {
        return A01;
    }

    @Override // p000X.C48v
    public /* synthetic */ Set B8N() {
        return C18170lm.A00;
    }

    @Override // p000X.C48v
    public /* synthetic */ Set BKn() {
        return C18170lm.A00;
    }

    @Override // p000X.C48v
    public /* synthetic */ Set BKo() {
        return C18170lm.A00;
    }

    @Override // p000X.C48v
    public String getTag() {
        return "InboxTray";
    }
}
