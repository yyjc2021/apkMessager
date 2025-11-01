package p000X;

import android.content.Context;
import com.facebook.messaging.rtc.incall.plugins.notification.feature.effect.interactive.InteractiveEffectNotificationFeature;
import com.facebook.user.model.User;

/* renamed from: X.ABy, reason: case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C21194ABy implements InterfaceC75793dd {
    public final /* synthetic */ InteractiveEffectNotificationFeature A00;
    public final /* synthetic */ String A01;

    public C21194ABy(InteractiveEffectNotificationFeature interactiveEffectNotificationFeature, String str) {
        this.A00 = interactiveEffectNotificationFeature;
        this.A01 = str;
    }

    @Override // p000X.InterfaceC75793dd
    public final void CQL(User user) {
        if (user != null) {
            InteractiveEffectNotificationFeature interactiveEffectNotificationFeature = this.A00;
            C8KB c8kb = ((AbstractC199529br) interactiveEffectNotificationFeature).A00;
            if (c8kb != null) {
                C9Z8 c9z8 = C9Z8.A0t;
                Context context = interactiveEffectNotificationFeature.A00;
                String str = user.A0a.firstName;
                if (str == null) {
                    str = "";
                }
                String str2 = this.A01;
                String strA0s = AbstractC165617oR.A0s(context, str, str2 != null ? str2 : "", 2132032111);
                C24750yX.A0C(strA0s);
                C8KB.A00(c8kb, c9z8, strA0s);
            }
        }
    }
}
