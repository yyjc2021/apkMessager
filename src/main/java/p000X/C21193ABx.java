package p000X;

import android.content.res.Resources;
import com.facebook.messaging.rtc.incall.plugins.notification.feature.effect.interactive.InteractiveEffectNotificationFeature;
import com.facebook.user.model.User;

/* renamed from: X.ABx, reason: case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C21193ABx implements InterfaceC75793dd {
    public final /* synthetic */ InteractiveEffectNotificationFeature A00;
    public final /* synthetic */ String A01;

    public C21193ABx(InteractiveEffectNotificationFeature interactiveEffectNotificationFeature, String str) {
        this.A00 = interactiveEffectNotificationFeature;
        this.A01 = str;
    }

    @Override // p000X.InterfaceC75793dd
    public final void CQL(User user) throws Resources.NotFoundException {
        int i;
        Object[] objArr;
        InteractiveEffectNotificationFeature interactiveEffectNotificationFeature = this.A00;
        Resources resources = interactiveEffectNotificationFeature.A00.getResources();
        if (user != null) {
            i = 2132032118;
            objArr = new Object[]{user.A0a.firstName, this.A01};
        } else {
            i = 2132032117;
            objArr = new Object[]{this.A01};
        }
        String string = resources.getString(i, objArr);
        C24750yX.A0F(string);
        C8KB c8kb = ((AbstractC199529br) interactiveEffectNotificationFeature).A00;
        if (c8kb != null) {
            C8KB.A00(c8kb, C9Z8.A0v, string);
        }
    }
}
