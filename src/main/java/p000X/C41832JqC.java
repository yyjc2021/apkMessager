package p000X;

import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.Intent;
import android.os.Handler;
import java.util.List;
import redex.C$StoreFenceHelper;

/* renamed from: X.JqC, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C41832JqC {
    public static final C09a A00;

    static {
        Integer num = C0RG.A0C;
        C40174J3o c40174J3o = new C40174J3o();
        c40174J3o.A01 = "IgSecureContext";
        C92884Wz c92884Wz = new C92884Wz(c40174J3o, 2);
        c40174J3o.A00 = c92884Wz;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        C09a c09aA01 = C09a.A01(c92884Wz, num);
        C24750yX.A0C(c09aA01);
        A00 = c09aA01;
    }

    public static final boolean A00(Context context, Intent intent) {
        JPL jpl = JPL.A01;
        C40198J4m c40198J4m = new C40198J4m();
        Integer num = C0RG.A0C;
        c40198J4m.A02 = AnonymousClass016.A00(num, new C50368OOe(intent, 28));
        c40198J4m.A00 = AnonymousClass016.A00(num, new C50368OOe(intent, 26));
        c40198J4m.A01 = AnonymousClass016.A00(num, new C50368OOe(intent, 27));
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        C40229J5s c40229J5s = jpl.A00;
        List list = c40229J5s.A02;
        synchronized (list) {
            list.add(c40198J4m);
            Handler handler = c40229J5s.A00;
            if (!handler.hasMessages(1)) {
                handler.sendEmptyMessage(1);
            }
        }
        try {
            return A00.A06().A0B(context, intent);
        } catch (ActivityNotFoundException e) {
            C18960nH.A08(C41832JqC.class, "Caught ActivityNotFoundException", e, new Object[0]);
            return false;
        }
    }
}
