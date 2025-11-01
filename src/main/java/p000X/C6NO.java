package p000X;

import android.content.Context;
import android.content.IntentFilter;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.os.Build;
import dalvik.annotation.optimization.NeverInline;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.Executor;

/* renamed from: X.6NO, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C6NO {
    public static C6NO A05;
    public boolean A00;
    public int A01;
    public final Object A02;
    public final CopyOnWriteArrayList A03;
    public final Executor A04;

    public C6NO(final Context context) {
        Executor executorA00 = C6N6.A00();
        this.A04 = executorA00;
        this.A03 = new CopyOnWriteArrayList();
        this.A02 = new Object();
        this.A01 = 0;
        executorA00.execute(new Runnable() { // from class: X.6NP
            public static final String __redex_internal_original_name = "NetworkTypeObserver$$ExternalSyntheticLambda0";

            @Override // java.lang.Runnable
            public final void run() {
                C6NO c6no = this;
                Context context2 = context;
                IntentFilter intentFilter = new IntentFilter();
                intentFilter.addAction("android.net.conn.CONNECTIVITY_CHANGE");
                context2.registerReceiver(new C6NQ(c6no), intentFilter);
            }
        });
    }

    public static synchronized C6NO A00(Context context) {
        C6NO c6no;
        c6no = A05;
        if (c6no == null) {
            c6no = new C6NO(context);
            A05 = c6no;
        }
        return c6no;
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x003e  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x004d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void A01(Context context, C6NO c6no) {
        ConnectivityManager connectivityManager = (ConnectivityManager) context.getSystemService("connectivity");
        int i = 0;
        if (connectivityManager != null) {
            try {
                NetworkInfo activeNetworkInfo = connectivityManager.getActiveNetworkInfo();
                i = 1;
                if (activeNetworkInfo != null && activeNetworkInfo.isConnected()) {
                    int type = activeNetworkInfo.getType();
                    if (type == 0) {
                        switch (activeNetworkInfo.getSubtype()) {
                            case 1:
                            case 2:
                                i = 3;
                                break;
                            case 3:
                            case 4:
                            case 5:
                            case 6:
                            case 7:
                            case 8:
                            case 9:
                            case 10:
                            case 11:
                            case 12:
                            case 14:
                            case 15:
                            case 17:
                                i = 4;
                                break;
                            case 13:
                                i = 5;
                                break;
                            case 16:
                            case 19:
                            default:
                                i = 6;
                                break;
                            case 18:
                                i = 2;
                                break;
                            case 20:
                                i = 0;
                                if (Build.VERSION.SDK_INT >= 29) {
                                    i = 9;
                                    break;
                                }
                                break;
                        }
                    } else if (type != 1) {
                        if (type != 4) {
                            i = 5;
                            if (type != 5) {
                                if (type != 6) {
                                    i = 7;
                                    if (type != 9) {
                                        i = 8;
                                    }
                                }
                            }
                        }
                    }
                }
            } catch (SecurityException unused) {
            }
        }
        if (Build.VERSION.SDK_INT < 31 || i != 5) {
            A03(c6no, i);
        } else {
            C7BB.A00(context, c6no);
        }
    }

    @NeverInline
    public static void A02(C6NO c6no) {
        CopyOnWriteArrayList copyOnWriteArrayList = c6no.A03;
        Iterator it = copyOnWriteArrayList.iterator();
        while (it.hasNext()) {
            TCU tcu = (TCU) it.next();
            if (tcu.A00.get() == null) {
                copyOnWriteArrayList.remove(tcu);
            }
        }
    }

    public static void A03(C6NO c6no, int i) {
        A02(c6no);
        synchronized (c6no.A02) {
            if (c6no.A00 && c6no.A01 == i) {
                return;
            }
            c6no.A00 = true;
            c6no.A01 = i;
            Iterator it = c6no.A03.iterator();
            while (it.hasNext()) {
                TCU tcu = (TCU) it.next();
                tcu.A01.execute(new RunnableC59592Tsz(tcu));
            }
        }
    }

    public int A04() {
        int i;
        synchronized (this.A02) {
            i = this.A01;
        }
        return i;
    }
}
