package p000X;

import android.content.Intent;
import android.os.Bundle;
import com.facebook.platform.common.action.PlatformAppCall;

/* renamed from: X.NFv, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public abstract class AbstractC48668NFv {
    public Bundle A00;
    public PlatformAppCall A01;

    public static final void A01(AbstractC48668NFv abstractC48668NFv, Class cls, Object obj, String str) {
        C24750yX.A0G(cls, 1);
        abstractC48668NFv.A00 = C48611NCf.A01.A01(cls, obj, str).A00;
    }

    public static final void A02(AbstractC48668NFv abstractC48668NFv, Class cls, Object obj, String str) {
        abstractC48668NFv.A00 = NEH.A00("Expected '%s' ArrayList extra to contain items of type '%s', actual was type '%s'.", str, cls.getSimpleName(), AnonymousClass001.A0X(obj)).A00;
    }

    public abstract boolean A03(Intent intent);

    public abstract boolean A04(Bundle bundle);
}
