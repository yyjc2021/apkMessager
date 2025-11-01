package p000X;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.os.Handler;
import android.os.HandlerThread;
import kotlin.jvm.functions.Function1;

/* renamed from: X.HhL, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C37026HhL extends BroadcastReceiver {
    public Context A00;
    public Handler A01;
    public HandlerThread A02;
    public C40989JaJ A03;
    public Object A04;
    public Function1 A05;

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        C40989JaJ c40989JaJ;
        EnumC39786Iut enumC39786Iut;
        int i;
        int iA01 = C0DX.A01(-612629176);
        if (intent == null) {
            i = 990630121;
        } else {
            int intExtra = intent.getIntExtra("android.bluetooth.adapter.extra.STATE", Integer.MIN_VALUE);
            if (intExtra != 10) {
                if (intExtra == 12) {
                    c40989JaJ = this.A03;
                    enumC39786Iut = EnumC39786Iut.A03;
                }
                i = 895886673;
            } else {
                c40989JaJ = this.A03;
                enumC39786Iut = EnumC39786Iut.A02;
            }
            c40989JaJ.A04(enumC39786Iut);
            i = 895886673;
        }
        C0DX.A0D(i, iA01, intent);
    }
}
