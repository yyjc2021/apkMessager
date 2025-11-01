package p000X;

import android.content.Context;
import com.facebook.messaging.rtc.incall.plugins.notification.feature.effect.EffectImplementation;
import com.facebook.user.model.User;

/* renamed from: X.9fq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public abstract class AbstractC200779fq {
    public void A00(Integer num, String str, String str2) {
        C9Z8 c9z8;
        String string;
        Context context;
        int i;
        Object[] objArr;
        if (this instanceof AnonymousClass932) {
            AnonymousClass932 anonymousClass932 = (AnonymousClass932) this;
            if (1 - anonymousClass932.f634$t == 0) {
                EffectImplementation effectImplementation = (EffectImplementation) anonymousClass932.A00;
                User userA00 = EffectImplementation.A00(effectImplementation, str);
                int iIntValue = num.intValue();
                C8KB c8kb = ((AbstractC199529br) effectImplementation).A00;
                if (iIntValue != 1) {
                    if (c8kb == null) {
                        return;
                    }
                    c9z8 = C9Z8.A0S;
                    context = effectImplementation.A01;
                    if (userA00 != null) {
                        i = 2132032103;
                        String str3 = userA00.A0a.firstName;
                        if (str2 == null) {
                            throw AnonymousClass001.A0P("Required value was null.");
                        }
                        objArr = new Object[]{str3, str2};
                        string = context.getString(i, objArr);
                        C24750yX.A0F(string);
                        C8KB.A00(c8kb, c9z8, string);
                    }
                    i = 2132032102;
                    objArr = new Object[1];
                    if (str2 == null) {
                        throw AnonymousClass001.A0P("Required value was null.");
                    }
                } else {
                    if (c8kb == null) {
                        return;
                    }
                    c9z8 = C9Z8.A0j;
                    if (userA00 == null) {
                        string = effectImplementation.A01.getString(2132032115);
                        C24750yX.A0F(string);
                        C8KB.A00(c8kb, c9z8, string);
                    } else {
                        context = effectImplementation.A01;
                        i = 2132032116;
                        objArr = new Object[1];
                        str2 = userA00.A0a.firstName;
                    }
                }
                objArr[0] = str2;
                string = context.getString(i, objArr);
                C24750yX.A0F(string);
                C8KB.A00(c8kb, c9z8, string);
            }
        }
    }
}
