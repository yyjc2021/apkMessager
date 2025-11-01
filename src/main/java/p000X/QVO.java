package p000X;

import android.content.Context;
import android.content.pm.PackageManager;
import android.graphics.Typeface;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.LinkedBlockingDeque;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import redex.C$StoreFenceHelper;

/* loaded from: classes10.dex */
public abstract class QVO {
    public static final C0SS A00 = new C0SS(16);
    public static final C0SJ A01;
    public static final Object A02;
    public static final ExecutorService A03;

    static {
        RYI ryi = new RYI();
        ryi.A01 = "fonts-androidx";
        ryi.A00 = 10;
        ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(0, 1, 10000L, TimeUnit.MILLISECONDS, new LinkedBlockingDeque(), ryi);
        threadPoolExecutor.allowCoreThreadTimeOut(true);
        A03 = threadPoolExecutor;
        A02 = AnonymousClass001.A0S();
        A01 = new C0SJ(0);
    }

    public static QH3 A00(Context context, QOA qoa, String str, int i) {
        int length;
        C0SS c0ss = A00;
        Typeface typefaceA03 = (Typeface) c0ss.A03(str);
        if (typefaceA03 == null) {
            try {
                C52420Pn1 c52420Pn1A00 = AbstractC53622QTs.A00(context, qoa);
                int i2 = -3;
                if (c52420Pn1A00.A00 != 0) {
                    i2 = -2;
                } else {
                    C52630Pqc[] c52630PqcArr = c52420Pn1A00.A01;
                    if (c52630PqcArr == null || (length = c52630PqcArr.length) == 0) {
                        i2 = 1;
                    } else {
                        int i3 = 0;
                        while (true) {
                            int i4 = c52630PqcArr[i3].A00;
                            if (i4 == 0) {
                                i3++;
                                if (i3 >= length) {
                                    typefaceA03 = AbstractC51271Op5.A00.A03(context, c52630PqcArr, i);
                                    if (typefaceA03 != null) {
                                        c0ss.A05(str, typefaceA03);
                                    }
                                }
                            } else if (i4 >= 0) {
                                i2 = i4;
                            }
                        }
                    }
                }
                return new QH3(i2);
            } catch (PackageManager.NameNotFoundException unused) {
                return new QH3(-1);
            }
        }
        QH3 qh3 = new QH3();
        qh3.A01 = typefaceA03;
        qh3.A00 = 0;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return qh3;
    }
}
