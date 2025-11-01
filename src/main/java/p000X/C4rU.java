package p000X;

import java.io.File;
import java.nio.channels.FileChannel;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

/* renamed from: X.4rU, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C4rU {
    public static final Map A03 = new HashMap();
    public FileChannel A00;
    public final File A01;
    public final Lock A02;

    public C4rU(File file, String str) {
        Lock lock;
        this.A01 = file != null ? new File(file, AbstractC10760Rg.A0Z(str, ".lck")) : null;
        Map map = A03;
        synchronized (map) {
            Object reentrantLock = map.get(str);
            if (reentrantLock == null) {
                reentrantLock = new ReentrantLock();
                map.put(str, reentrantLock);
            }
            lock = (Lock) reentrantLock;
        }
        this.A02 = lock;
    }
}
