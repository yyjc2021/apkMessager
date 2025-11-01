package p000X;

import android.content.Context;
import android.content.Intent;

/* renamed from: X.09j, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C071009j extends AbstractC10790Rk {
    public final AbstractC10790Rk A00;
    public final C10C A01;

    @Override // p000X.AbstractC10790Rk
    public Intent A02(Context context, Object obj) {
        Intent intentA02 = this.A00.A02(context, obj);
        C10C c10c = this.A01;
        C15U c15uA03 = C10C.A03(context, intentA02, c10c);
        Intent intentA00 = C10C.A00(context, intentA02, c10c);
        if (intentA00 == null) {
            throw AnonymousClass001.A0V("Unable to launch intent in the selected scope");
        }
        if (C10E.A07(context, intentA02)) {
            c10c.A00.A01.CqO("Warning: launching intent with a non-Activity Context requires FLAG_ACTIVITY_NEW_TASK, or the Android Runtime will throw a AndroidRuntimeException. Adding the flag to prevent a crash. This might lead to unexpected behavior with the back button. Please pass in an Activity Context.");
        }
        C10C.A05(context, intentA02, intentA00, c10c, c15uA03);
        return intentA00;
    }

    @Override // p000X.AbstractC10790Rk
    public Object A03(Intent intent, int i) {
        return this.A00.A03(intent, i);
    }

    public C071009j(AbstractC10790Rk abstractC10790Rk, C10C c10c) {
        this.A01 = c10c;
        this.A00 = abstractC10790Rk;
    }
}
