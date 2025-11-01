package p000X;

import com.facebook.messaging.notify.type.MessagingNotification;
import com.facebook.push.constants.PushProperty;

/* renamed from: X.5Kv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C111535Kv {
    /* JADX WARN: Multi-variable type inference failed */
    public final EnumC111555Kx A00(MessagingNotification messagingNotification, boolean z) {
        PushProperty pushProperty = messagingNotification.A03;
        return ((pushProperty != null ? pushProperty.A04 : null) == EnumC110885Ia.A0M || ((messagingNotification instanceof InterfaceC163677kq) && ((InterfaceC163677kq) messagingNotification).Bbi())) ? z ? EnumC111555Kx.IN_APP_SYNC : EnumC111555Kx.SYNC : z ? EnumC111555Kx.IN_APP_PUSH : EnumC111555Kx.PUSH;
    }
}
