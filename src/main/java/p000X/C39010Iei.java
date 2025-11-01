package p000X;

import android.content.Context;
import android.content.Intent;
import kotlin.jvm.functions.Function0;

/* renamed from: X.Iei, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C39010Iei extends C0OQ {
    public Function0 A00;

    @Override // p000X.C0L5, p000X.AbstractC09270Ju, android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        int iA01 = C0DX.A01(951221706);
        C24750yX.A0I(context, intent);
        if (C24750yX.areEqual(intent.getAction(), AbstractC10760Rg.A0Z(context.getPackageName(), ".NME_SUB_SUCCESS"))) {
            this.A00.invoke();
        }
        C0DX.A0D(704350300, iA01, intent);
    }
}
