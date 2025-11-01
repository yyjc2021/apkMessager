package p000X;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import java.util.Locale;
import java.util.TimeZone;

/* renamed from: X.HhP */
/* loaded from: classes8.dex */
public final class C37030HhP extends BroadcastReceiver {
    public final /* synthetic */ C41705Jm8 A00;
    public final /* synthetic */ Locale A01;
    public final /* synthetic */ InterfaceC12750aj A02;

    public C37030HhP(C41705Jm8 c41705Jm8, Locale locale, InterfaceC12750aj interfaceC12750aj) {
        this.A00 = c41705Jm8;
        this.A01 = locale;
        this.A02 = interfaceC12750aj;
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        int iA01 = C0DX.A01(809528294);
        C24750yX.A0I(context, intent);
        C41705Jm8 c41705Jm8 = this.A00;
        Locale locale = this.A01;
        TimeZone timeZone = (TimeZone) this.A02.get();
        C24750yX.A0G(locale, 0);
        c41705Jm8.A01(locale, timeZone, timeZone);
        C0DX.A0D(1389309157, iA01, intent);
    }
}
