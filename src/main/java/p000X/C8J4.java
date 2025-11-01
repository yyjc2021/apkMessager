package p000X;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.view.Display;
import android.view.OrientationEventListener;
import android.view.WindowManager;
import dalvik.annotation.optimization.NeverInline;
import java.util.concurrent.TimeUnit;

/* renamed from: X.8J4, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C8J4 extends OrientationEventListener implements InterfaceC22200AhY {
    public Handler A00;
    public InterfaceC21969AdS A01;
    public long A02;
    public final Context A03;
    public final C273418w A04;
    public final C273418w A05;
    public final C8J5 A06;
    public final Runnable A07;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v3, types: [X.8J5] */
    public C8J4(Context context, final Looper looper, final boolean z) {
        super(context);
        C24750yX.A0G(context, 1);
        C24750yX.A0G(looper, 2);
        Context applicationContext = context.getApplicationContext();
        C24750yX.A0C(applicationContext);
        this.A03 = applicationContext;
        this.A06 = new Handler(looper, this, z) { // from class: X.8J5
            public int A00;
            public final /* synthetic */ C8J4 A01;

            /* JADX WARN: Removed duplicated region for block: B:8:0x001d  */
            {
                int rotation;
                if (z) {
                    Object systemService = this.A01.A03.getSystemService("window");
                    if (systemService == null) {
                        C24750yX.A0K(systemService, "null cannot be cast to non-null type android.view.WindowManager");
                        throw C0RU.createAndThrow();
                    }
                    Display defaultDisplay = ((WindowManager) systemService).getDefaultDisplay();
                    if (defaultDisplay != null) {
                        rotation = defaultDisplay.getRotation();
                    }
                } else {
                    rotation = -1;
                }
                this.A00 = rotation;
            }

            @Override // android.os.Handler
            public void handleMessage(Message message) {
                C24750yX.A0G(message, 0);
                int i = message.what;
                if (i != 1) {
                    throw AbstractC10760Rg.A03("Unexpected message=", i);
                }
                C8J4 c8j4 = this.A01;
                Object systemService = c8j4.A03.getSystemService("window");
                if (systemService == null) {
                    C24750yX.A0K(systemService, "null cannot be cast to non-null type android.view.WindowManager");
                    throw C0RU.createAndThrow();
                }
                Display defaultDisplay = ((WindowManager) systemService).getDefaultDisplay();
                int rotation = defaultDisplay != null ? defaultDisplay.getRotation() : -1;
                if (this.A00 != rotation) {
                    this.A00 = rotation;
                    Handler handler = c8j4.A00;
                    if (handler != null) {
                        handler.post(new ASD(c8j4, rotation));
                    }
                }
            }
        };
        this.A04 = C273518x.A00(65750);
        this.A07 = new Runnable() { // from class: X.8J6
            public static final String __redex_internal_original_name = "DedupedOrientationEventListener$orientationChangedMessageSender$1";

            @Override // java.lang.Runnable
            public final void run() {
                obtainMessage(1).sendToTarget();
            }
        };
        this.A05 = C273518x.A00(16426);
    }

    @Override // p000X.InterfaceC22200AhY
    @NeverInline
    public void D0s(Handler handler, InterfaceC21969AdS interfaceC21969AdS) {
        C24750yX.A0G(interfaceC21969AdS, 0);
        this.A01 = interfaceC21969AdS;
        this.A00 = handler;
    }

    @Override // p000X.InterfaceC22200AhY
    public void DHC() {
        this.A01 = null;
        this.A00 = null;
    }

    @Override // android.view.OrientationEventListener
    public void onOrientationChanged(int i) {
        long jA01 = C273418w.A01(this.A04);
        if (jA01 - this.A02 >= 100) {
            AbstractC93754aD.A0z(this.A05).schedule(this.A07, 100L, TimeUnit.MILLISECONDS);
            this.A02 = jA01;
        }
    }
}
