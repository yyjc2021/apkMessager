package p000X;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.os.Handler;

/* renamed from: X.6MK, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C6MK extends BroadcastReceiver implements Runnable {
    public static final String __redex_internal_original_name = "AudioBecomingNoisyManager$AudioBecomingNoisyReceiver";
    public final Handler A00;
    public final InterfaceC161727ha A01;
    public final /* synthetic */ C6MJ A02;

    public C6MK(Handler handler, InterfaceC161727ha interfaceC161727ha, C6MJ c6mj) {
        this.A02 = c6mj;
        this.A00 = handler;
        this.A01 = interfaceC161727ha;
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        int iA01 = C0DX.A01(665039437);
        if ("android.media.AUDIO_BECOMING_NOISY".equals(intent.getAction())) {
            this.A00.post(this);
        }
        C0DX.A0D(905427922, iA01, intent);
    }

    @Override // java.lang.Runnable
    public void run() {
        if (this.A02.A00) {
            this.A01.Bpy();
        }
    }
}
