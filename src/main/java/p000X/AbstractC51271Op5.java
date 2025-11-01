package p000X;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import com.facebook.traffic.monitor.impl.SimpleTrafficTransportMonitor;
import java.util.ArrayList;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import redex.C$StoreFenceHelper;

/* renamed from: X.Op5 */
/* loaded from: classes10.dex */
public abstract class AbstractC51271Op5 {
    public static final AbstractC51275Op9 A00;
    public static final C0SS A01;

    static {
        A00 = Build.VERSION.SDK_INT >= 29 ? new C51276OpA() : new C51399OsV(0);
        A01 = new C0SS(16);
    }

    /* JADX WARN: Code restructure failed: missing block: B:118:0x0090, code lost:
    
        if (r3 == null) goto L98;
     */
    /* JADX WARN: Removed duplicated region for block: B:148:0x012d A[PHI: r3
      0x012d: PHI (r3v13 android.graphics.Typeface) = (r3v9 android.graphics.Typeface), (r3v15 android.graphics.Typeface) binds: [B:132:0x00dd, B:114:0x0082] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Typeface A00(Context context, Resources resources, InterfaceC55505RjW interfaceC55505RjW, C0TO c0to, String str, int i, int i2, int i3, boolean z) throws InterruptedException {
        Typeface typefaceA01;
        if (!(interfaceC55505RjW instanceof C54180Qxm)) {
            typefaceA01 = A00.A01(context, resources, (C54179Qxl) interfaceC55505RjW, i3);
            if (c0to != null) {
                if (typefaceA01 == null) {
                    c0to.A00(-3);
                    return typefaceA01;
                }
                c0to.A02(typefaceA01);
            }
            A01.A05(A04(resources, str, i, i2, i3), typefaceA01);
            return typefaceA01;
        }
        C54180Qxm c54180Qxm = (C54180Qxm) interfaceC55505RjW;
        String str2 = c54180Qxm.A03;
        typefaceA01 = null;
        if (str2 != null && !str2.isEmpty()) {
            Typeface typefaceCreate = Typeface.create(str2, 0);
            Typeface typefaceCreate2 = Typeface.create(Typeface.DEFAULT, 0);
            if (typefaceCreate != null && !typefaceCreate.equals(typefaceCreate2)) {
                typefaceA01 = typefaceCreate;
            }
        }
        if (typefaceA01 != null) {
            if (c0to != null) {
                c0to.A02(typefaceA01);
            }
            return typefaceA01;
        }
        boolean z2 = !z ? c0to != null : c54180Qxm.A00 != 0;
        int i4 = z ? c54180Qxm.A01 : -1;
        Handler handlerA09 = AnonymousClass001.A09();
        C53364QDy c53364QDy = new C53364QDy();
        c53364QDy.A00 = c0to;
        QOA qoa = c54180Qxm.A02;
        C52747Psh c52747Psh = new C52747Psh();
        c52747Psh.A01 = c53364QDy;
        c52747Psh.A00 = handlerA09;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        if (z2) {
            ExecutorService executorService = QVO.A03;
            String strA0h = AbstractC10760Rg.A0h(qoa.A00, "-", i3);
            typefaceA01 = (Typeface) QVO.A00.A03(strA0h);
            if (typefaceA01 != null) {
                QH3 qh3 = new QH3();
                qh3.A01 = typefaceA01;
                qh3.A00 = 0;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                c52747Psh.A00(qh3);
            } else if (i4 == -1) {
                QH3 qh3A00 = QVO.A00(context, qoa, strA0h, i3);
                c52747Psh.A00(qh3A00);
                typefaceA01 = qh3A00.A01;
            } else {
                try {
                    try {
                        try {
                            QH3 qh32 = (QH3) QVO.A03.submit(new CallableC55037RXz(context, qoa, strA0h, i3, 0)).get(i4, TimeUnit.MILLISECONDS);
                            c52747Psh.A00(qh32);
                            typefaceA01 = qh32.A01;
                        } catch (InterruptedException e) {
                            throw e;
                        } catch (TimeoutException unused) {
                            throw new InterruptedException("timeout");
                        }
                    } catch (ExecutionException e2) {
                        throw AnonymousClass001.A0U(e2);
                    }
                } catch (InterruptedException unused2) {
                    c52747Psh.A00(new QH3(-3));
                    typefaceA01 = null;
                }
            }
        } else {
            ExecutorService executorService2 = QVO.A03;
            String strA0h2 = AbstractC10760Rg.A0h(qoa.A00, "-", i3);
            typefaceA01 = (Typeface) QVO.A00.A03(strA0h2);
            if (typefaceA01 == null) {
                ELS els = new ELS(c52747Psh, 0);
                synchronized (QVO.A02) {
                    C0SJ c0sj = QVO.A01;
                    ArrayList arrayList = (ArrayList) c0sj.get(strA0h2);
                    if (arrayList != null) {
                        arrayList.add(els);
                    } else {
                        c0sj.put(strA0h2, ECG.A15(els));
                        CallableC55037RXz callableC55037RXz = new CallableC55037RXz(context, qoa, strA0h2, i3, 1);
                        ExecutorService executorService3 = QVO.A03;
                        C54181Qxn c54181Qxn = new C54181Qxn(strA0h2);
                        Handler handlerA092 = Looper.myLooper() == null ? AnonymousClass001.A09() : new Handler();
                        RunnableC54722RKf runnableC54722RKf = new RunnableC54722RKf();
                        runnableC54722RKf.A02 = callableC55037RXz;
                        runnableC54722RKf.A01 = c54181Qxn;
                        runnableC54722RKf.A00 = handlerA092;
                        executorService3.execute(runnableC54722RKf);
                    }
                }
                typefaceA01 = null;
            }
        }
    }

    public static Typeface A01(Context context, Resources resources, String str, int i, int i2, int i3) {
        Typeface typefaceA02 = A00.A02(context, resources, str, i, i3);
        if (typefaceA02 != null) {
            A01.A05(A04(resources, str, i, i2, i3), typefaceA02);
        }
        return typefaceA02;
    }

    public static Typeface A02(Resources resources, String str, int i, int i2, int i3) {
        return (Typeface) A01.A03(A04(resources, str, i, i2, i3));
    }

    public static Typeface A03(Typeface typeface, int i, boolean z) {
        C06D.A01(i, 1, SimpleTrafficTransportMonitor.INSTANCE_KEY_CACHE_SIZE, "weight");
        if (typeface == null) {
            typeface = Typeface.DEFAULT;
        }
        return Typeface.create(typeface, i, z);
    }

    public static String A04(Resources resources, String str, int i, int i2, int i3) {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append(resources.getResourcePackageName(i));
        sbA0k.append('-');
        sbA0k.append(str);
        sbA0k.append('-');
        sbA0k.append(i2);
        sbA0k.append('-');
        sbA0k.append(i);
        sbA0k.append('-');
        return AbstractC93734aB.A1A(sbA0k, i3);
    }
}
