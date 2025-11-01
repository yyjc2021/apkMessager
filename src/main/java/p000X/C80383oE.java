package p000X;

import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.os.Bundle;
import android.os.Message;
import android.os.Messenger;
import android.os.PowerManager;
import android.os.RemoteException;
import com.facebook.analytics2.loggermodule.FbUploadJobInstrumentation;
import dalvik.annotation.optimization.NeverInline;
import java.util.ArrayDeque;
import java.util.concurrent.TimeUnit;

/* renamed from: X.3oE */
/* loaded from: classes3.dex */
public final class C80383oE {
    public static C80383oE A02;
    public static final long A03 = TimeUnit.SECONDS.toMillis(60);
    public final Context A00;
    public final C80393oF A01;

    @NeverInline
    public C80383oE(Context context) {
        this.A00 = context.getApplicationContext();
        this.A01 = new C80393oF(context.getApplicationContext());
    }

    public static synchronized C80383oE A00(Context context) {
        C80383oE c80383oE;
        c80383oE = A02;
        if (c80383oE == null) {
            c80383oE = new C80383oE(context);
            A02 = c80383oE;
        }
        return c80383oE;
    }

    private String A01(String str, int i) {
        try {
            return str.concat(this.A00.getResources().getResourceEntryName(i));
        } catch (Resources.NotFoundException e) {
            C18960nH.A0M("UploadServiceLogic", "Resource not found for id: %d", e, AnonymousClass001.A1Z(i));
            return Integer.toString(i);
        }
    }

    private void A02(final C99194kG c99194kG, final C157057Xu c157057Xu, final FbUploadJobInstrumentation fbUploadJobInstrumentation, String str, final String str2) {
        final C80393oF c80393oF;
        final AnonymousClass408 anonymousClass408;
        if ("com.facebook.analytics2.logger.UPLOAD_NOW".equals(str)) {
            c80393oF = this.A01;
            int i = c99194kG.A02;
            anonymousClass408 = new AnonymousClass408(c99194kG.A06, c99194kG.A08, i);
        } else {
            if (!AbstractC93724aA.A00(1028).equals(str)) {
                throw AbstractC10760Rg.A04("Unknown action=", str);
            }
            Bundle bundle = c99194kG.A04;
            C0OO.A00(bundle);
            bundle.getString("user_id");
            c80393oF = this.A01;
            C0OO.A00(c80393oF);
            int i2 = c99194kG.A02;
            AnonymousClass405 anonymousClass405 = c99194kG.A06;
            String str3 = c99194kG.A08;
            C0OO.A00(str3);
            anonymousClass408 = new AnonymousClass408(anonymousClass405, str3, i2);
        }
        final C4Z6 c4z6 = c99194kG.A01;
        if (c4z6 == null) {
            final AbstractC99064jz abstractC99064jzA00 = AbstractC99064jz.A00(c99194kG.A03);
            c4z6 = new C4Z6(abstractC99064jzA00, c99194kG) { // from class: X.4kM
                public final AbstractC99064jz A00;
                public final /* synthetic */ C99194kG A01;

                {
                    this.A01 = c99194kG;
                    this.A00 = abstractC99064jzA00;
                }

                @Override // p000X.C4Z6
                public void C3v() {
                    PowerManager.WakeLock wakeLock = this.A01.A00;
                    if (wakeLock != null) {
                        C0HT.A01(wakeLock);
                    }
                }

                @Override // p000X.C4Z6
                public void Ceb(boolean z) {
                    C99194kG c99194kG2;
                    C99184kF c99184kF;
                    if (!z || (c99184kF = (c99194kG2 = this.A01).A07) == null) {
                        return;
                    }
                    this.A00.A02(c99194kG2.A06, c99184kF.A02, c99194kG2.A02, c99184kF.A01, c99184kF.A00);
                }
            };
            c99194kG.A01 = c4z6;
        }
        final C4Z6 c4z62 = new C4Z6(c4z6, c157057Xu, fbUploadJobInstrumentation, str2) { // from class: X.4kN
            public final C4Z6 A00;
            public final C157057Xu A01;
            public final FbUploadJobInstrumentation A02;
            public final String A03;

            {
                this.A00 = c4z6;
                this.A01 = c157057Xu;
                this.A03 = str2;
                this.A02 = fbUploadJobInstrumentation;
            }

            @Override // p000X.C4Z6
            public void C3v() {
                if (this.A02 != null) {
                    String str4 = this.A03;
                    C0OO.A00(str4);
                    C5HG.A00.A06(str4);
                }
                this.A00.C3v();
                C157057Xu c157057Xu2 = this.A01;
                if (c157057Xu2 != null) {
                    c157057Xu2.A01.stopSelf(c157057Xu2.A00);
                }
            }

            @Override // p000X.C4Z6
            public void Ceb(boolean z) {
                this.A00.Ceb(z);
            }
        };
        synchronized (c80393oF) {
            C40A c40a = (C40A) c80393oF.A05.get(anonymousClass408.A00);
            synchronized (c80393oF) {
                if (c40a != null) {
                    if (c40a.A00 != null) {
                        Runnable runnable = new Runnable() { // from class: X.4Xv
                            public static final String __redex_internal_original_name = "UploadJobHandlerManager$1";

                            @Override // java.lang.Runnable
                            public void run() {
                                C80393oF.A01(anonymousClass408, c4z62, c80393oF);
                            }
                        };
                        ArrayDeque arrayDeque = c40a.A01;
                        if (arrayDeque == null) {
                            arrayDeque = new ArrayDeque();
                            c40a.A01 = arrayDeque;
                        }
                        arrayDeque.offer(runnable);
                    }
                }
                C80393oF.A01(anonymousClass408, c4z62, c80393oF);
            }
        }
    }

    public int A03(Intent intent, C157057Xu c157057Xu, int i) throws MLR, RemoteException {
        FbUploadJobInstrumentation fbUploadJobInstrumentation;
        String strA01 = null;
        try {
            try {
            } catch (MLR e) {
                C18960nH.A0I("UploadServiceLogic", "Misunderstood service intent: %s", e);
                c157057Xu.A01.stopSelf(c157057Xu.A00);
            }
        } catch (IllegalArgumentException e2) {
            e = e2;
            fbUploadJobInstrumentation = null;
        }
        if (intent == null) {
            throw new MLR("Received a null intent in runJobFromService, did you ever return START_STICKY?");
        }
        Bundle extras = intent.getExtras();
        Context context = this.A00;
        C99194kG c99194kGA00 = C99194kG.A00(context, extras);
        PowerManager powerManager = (PowerManager) c99194kGA00.A03.getApplicationContext().getSystemService("power");
        String shortClassName = intent.getComponent().getShortClassName();
        int i2 = c99194kGA00.A02;
        String strA0H = AbstractC10760Rg.A0H(i2, "UploadServiceLogic-", shortClassName, "-service-");
        PowerManager.WakeLock wakeLockNewWakeLock = powerManager.newWakeLock(1, strA0H);
        C0HQ.A02(wakeLockNewWakeLock, strA0H);
        c99194kGA00.A00 = wakeLockNewWakeLock;
        C0HT.A02(wakeLockNewWakeLock);
        PowerManager.WakeLock wakeLock = c99194kGA00.A00;
        long j = A03;
        wakeLock.acquire(j);
        C0HQ.A01(wakeLock, j);
        Messenger messenger = c99194kGA00.A05;
        if (messenger != null) {
            try {
                messenger.send(Message.obtain());
            } catch (RemoteException unused) {
                C18960nH.A0F("UploadServiceLogic", "The peer died unexpectedly, possible wakelock gap detected.");
            }
        }
        AnonymousClass405 anonymousClass405 = c99194kGA00.A06;
        String str = anonymousClass405.A0A;
        if (str == null) {
            fbUploadJobInstrumentation = null;
        } else {
            C30081Mc c30081McA00 = C30081Mc.A00(context);
            fbUploadJobInstrumentation = (FbUploadJobInstrumentation) C30081Mc.A02(c30081McA00, str, c30081McA00.A04);
        }
        if (fbUploadJobInstrumentation != null) {
            try {
                strA01 = A01("SERVICE-", i2);
                C0OO.A00(strA01);
                C5HG.A00.A05(i != 0 ? i != 1 ? C0RG.A0C : C0RG.A01 : C0RG.A00, strA01);
            } catch (IllegalArgumentException e3) {
                e = e3;
                C18960nH.A0I("UploadServiceLogic", "Failure in runJobNow", e);
                if (fbUploadJobInstrumentation != null) {
                    C0OO.A00(strA01);
                    C5HG.A00.A06(strA01);
                }
                c157057Xu.A01.stopSelf(c157057Xu.A00);
            }
        }
        A02(c99194kGA00, c157057Xu, fbUploadJobInstrumentation, intent.getAction(), strA01);
        return !anonymousClass405.A0C ? 3 : 2;
    }

    public void A04(int i) {
        C40C c40c;
        C80393oF c80393oF = this.A01;
        C0OO.A00(c80393oF);
        synchronized (c80393oF) {
            C40A c40a = (C40A) c80393oF.A05.get(i);
            if (c40a != null && (c40c = c40a.A00) != null) {
                c40c.sendMessageAtFrontOfQueue(c40c.obtainMessage(3));
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:61:0x004c A[Catch: all -> 0x0062, TRY_LEAVE, TryCatch #0 {, blocks: (B:58:0x0046, B:61:0x004c), top: B:74:0x0046, outer: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:76:0x003a A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void A05(AnonymousClass405 anonymousClass405, final InterfaceC93254Yl interfaceC93254Yl, String str, int i, int i2) {
        final FbUploadJobInstrumentation fbUploadJobInstrumentation;
        final String strA01;
        C80393oF c80393oF;
        boolean z;
        String str2 = anonymousClass405.A0A;
        if (str2 != null) {
            C30081Mc c30081McA00 = C30081Mc.A00(this.A00);
            fbUploadJobInstrumentation = (FbUploadJobInstrumentation) C30081Mc.A02(c30081McA00, str2, c30081McA00.A04);
            if (fbUploadJobInstrumentation != null) {
                strA01 = A01("JOB-", i);
                C0OO.A00(strA01);
                C5HG.A00.A05(i2 != 0 ? C0RG.A01 : C0RG.A00, strA01);
            }
            c80393oF = this.A01;
            AnonymousClass408 anonymousClass408 = new AnonymousClass408(anonymousClass405, str, i);
            C4Z6 c4z6 = new C4Z6(interfaceC93254Yl, fbUploadJobInstrumentation, strA01) { // from class: X.409
                public final InterfaceC93254Yl A00;
                public final FbUploadJobInstrumentation A01;
                public final String A02;

                {
                    this.A00 = interfaceC93254Yl;
                    this.A02 = strA01;
                    this.A01 = fbUploadJobInstrumentation;
                }

                @Override // p000X.C4Z6
                public void C3v() {
                    if (this.A01 != null) {
                        String str3 = this.A02;
                        C0OO.A00(str3);
                        C5HG.A00.A06(str3);
                    }
                }

                @Override // p000X.C4Z6
                public void Ceb(boolean z2) {
                    this.A00.Ceb(z2);
                }
            };
            synchronized (c80393oF) {
                C40A c40a = (C40A) c80393oF.A05.get(anonymousClass408.A00);
                if (c40a != null) {
                    if (c40a.A00 != null) {
                        z = false;
                    } else {
                        C80393oF.A01(anonymousClass408, c4z6, c80393oF);
                        z = true;
                    }
                }
            }
            if (z) {
                return;
            }
            interfaceC93254Yl.Ceb(true);
            if (fbUploadJobInstrumentation != null) {
                C0OO.A00(strA01);
                C5HG.A00.A06(strA01);
                return;
            }
            return;
        }
        fbUploadJobInstrumentation = null;
        strA01 = null;
        c80393oF = this.A01;
        AnonymousClass408 anonymousClass4082 = new AnonymousClass408(anonymousClass405, str, i);
        C4Z6 c4z62 = new C4Z6(interfaceC93254Yl, fbUploadJobInstrumentation, strA01) { // from class: X.409
            public final InterfaceC93254Yl A00;
            public final FbUploadJobInstrumentation A01;
            public final String A02;

            {
                this.A00 = interfaceC93254Yl;
                this.A02 = strA01;
                this.A01 = fbUploadJobInstrumentation;
            }

            @Override // p000X.C4Z6
            public void C3v() {
                if (this.A01 != null) {
                    String str3 = this.A02;
                    C0OO.A00(str3);
                    C5HG.A00.A06(str3);
                }
            }

            @Override // p000X.C4Z6
            public void Ceb(boolean z2) {
                this.A00.Ceb(z2);
            }
        };
        synchronized (c80393oF) {
        }
    }

    public void A06(C99194kG c99194kG, String str) {
        A02(c99194kG, null, null, str, null);
    }
}
