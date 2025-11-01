package p000X;

import com.facebook.messaging.analytics.ttrc.surface.inbox.event.OnInboxFrameDrawn;
import java.util.Collections;
import java.util.Set;

/* renamed from: X.3i8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C77163i8 implements C48v {
    public static final C77163i8 A00 = new C77163i8();
    public static final Set A01;

    static {
        Set setSingleton = Collections.singleton(new OnInboxFrameDrawn().A01);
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
        return "InboxOffline";
    }
}
