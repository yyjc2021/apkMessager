package p000X;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import java.util.Collections;
import java.util.List;

/* renamed from: X.0Cd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C07760Cd extends C0V8 {
    @Override // p000X.C0V8
    public Intent A0B(Context context, Intent intent, String str) {
        this.A01.CqP("AnyIntentScope", AbstractC10760Rg.A0Z("Any_UNSAFE scope used for launching activity: ", C0V8.A04(intent)), null);
        return intent;
    }

    @Override // p000X.C0V8
    public Intent A0C(Context context, Intent intent, String str) {
        this.A01.CqP("AnyIntentScope", AbstractC10760Rg.A0Z("Any_UNSAFE scope used for launching service: ", C0V8.A04(intent)), null);
        return intent;
    }

    @Override // p000X.C0V8
    public C0QS A0D() {
        return C0QS.ANY;
    }

    @Override // p000X.C0V8
    public List A0G(Context context, Intent intent, String str) {
        this.A01.CqP("AnyIntentScope", AbstractC10760Rg.A0Z("Any_UNSAFE scope used for sending a broadcast: ", C0V8.A04(intent)), null);
        return Collections.singletonList(intent);
    }

    @Override // p000X.C0V8
    public boolean A0K() {
        return false;
    }

    @Override // p000X.C0V8
    public Intent A0A(BroadcastReceiver broadcastReceiver, Context context, Intent intent) {
        return intent;
    }

    @Override // p000X.C0V8
    public boolean A0L(Context context, C07740Cb c07740Cb) {
        throw AnonymousClass001.A0p();
    }
}
