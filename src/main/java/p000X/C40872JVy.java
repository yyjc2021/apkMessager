package p000X;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import com.google.common.base.Preconditions;
import java.io.FileDescriptor;
import java.util.WeakHashMap;
import java.util.concurrent.locks.Lock;

/* renamed from: X.JVy, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C40872JVy {
    public static C40872JVy A01;
    public final WeakHashMap A00 = new WeakHashMap();

    public Bitmap A00(BitmapFactory.Options options, FileDescriptor fileDescriptor) {
        WeakHashMap weakHashMap;
        Bitmap bitmapDecodeFileDescriptor;
        if (options.mCancel) {
            return null;
        }
        Thread threadCurrentThread = Thread.currentThread();
        synchronized (this) {
            weakHashMap = this.A00;
            weakHashMap.get(threadCurrentThread);
        }
        synchronized (this) {
            JVF jvf = (JVF) weakHashMap.get(threadCurrentThread);
            if (jvf == null) {
                jvf = new JVF();
                weakHashMap.put(threadCurrentThread, jvf);
            }
            jvf.A00 = options;
        }
        if (!options.inJustDecodeBounds) {
            options.inPurgeable = true;
            options.inInputShareable = true;
        }
        Lock lock = AbstractC40568JJj.A01;
        boolean z = true;
        if (!lock.tryLock()) {
            AbstractC40568JJj.A00++;
            z = false;
        }
        if (z) {
            try {
                options.inTempStorage = AbstractC40568JJj.A02;
                bitmapDecodeFileDescriptor = BitmapFactory.decodeFileDescriptor(fileDescriptor, null, options);
            } finally {
                lock.unlock();
            }
        } else {
            bitmapDecodeFileDescriptor = BitmapFactory.decodeFileDescriptor(fileDescriptor, null, options);
        }
        synchronized (this) {
            JVF jvf2 = (JVF) weakHashMap.get(threadCurrentThread);
            Preconditions.checkNotNull(jvf2);
            jvf2.A00 = null;
        }
        return bitmapDecodeFileDescriptor;
    }
}
