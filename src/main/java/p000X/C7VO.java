package p000X;

import com.facebook.xapp.messaging.composer.permission.event.RequestPermissionsEvent;
import dalvik.annotation.optimization.NeverInline;
import redex.C$StoreFenceHelper;

/* renamed from: X.7VO, reason: invalid class name */
/* loaded from: classes4.dex */
public abstract class C7VO {
    @NeverInline
    public static final RequestPermissionsEvent A00(Class cls) {
        C24750yX.A0G(cls, 0);
        RequestPermissionsEvent requestPermissionsEvent = new RequestPermissionsEvent();
        requestPermissionsEvent.A00 = cls;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return requestPermissionsEvent;
    }
}
