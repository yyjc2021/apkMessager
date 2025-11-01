package p000X;

import android.util.SparseArray;
import com.facebook.battery.bridge.camera.CameraBridge;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.locks.ReadWriteLock;
import java.util.concurrent.locks.ReentrantReadWriteLock;

/* renamed from: X.0Ik, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC09080Ik {
    public static volatile boolean A03;
    public static final ReadWriteLock A02 = new ReentrantReadWriteLock();
    public static final C09090Il A00 = new C09090Il();
    public static final List A01 = new ArrayList<CameraBridge.Listener>() { // from class: X.0Im
        {
            add(new C0In(this));
        }
    };

    public static void A00(Object obj) {
        boolean zA1S;
        try {
            ReadWriteLock readWriteLock = A02;
            readWriteLock.readLock().lock();
            List list = A01;
            int size = list.size();
            for (int i = 0; i < size; i++) {
                list.get(i);
                C09090Il c09090Il = A00;
                synchronized (c09090Il) {
                    if (c09090Il.A02) {
                        C09090Il.A02(obj);
                        int iIdentityHashCode = System.identityHashCode(obj);
                        SparseArray sparseArray = c09090Il.A03;
                        synchronized (C09090Il.class) {
                            zA1S = AnonymousClass001.A1S((Long) sparseArray.get(iIdentityHashCode));
                        }
                        if (zA1S) {
                            c09090Il.A00 += C09090Il.A00(sparseArray, iIdentityHashCode);
                        }
                    }
                }
            }
            AnonymousClass001.A1K(readWriteLock);
        } catch (Throwable th) {
            AnonymousClass001.A1K(A02);
            throw th;
        }
    }

    public static void A01(Object obj) {
        try {
            ReadWriteLock readWriteLock = A02;
            readWriteLock.readLock().lock();
            List list = A01;
            int size = list.size();
            for (int i = 0; i < size; i++) {
                list.get(i);
                C09090Il c09090Il = A00;
                synchronized (c09090Il) {
                    if (c09090Il.A02) {
                        C09090Il.A02(obj);
                        int iIdentityHashCode = System.identityHashCode(obj);
                        c09090Il.A03.delete(iIdentityHashCode);
                        c09090Il.A04.delete(iIdentityHashCode);
                    }
                }
            }
            AnonymousClass001.A1K(readWriteLock);
        } catch (Throwable th) {
            AnonymousClass001.A1K(A02);
            throw th;
        }
    }

    public static void A02(Object obj) {
        try {
            ReadWriteLock readWriteLock = A02;
            readWriteLock.readLock().lock();
            List list = A01;
            int size = list.size();
            for (int i = 0; i < size; i++) {
                list.get(i);
                C09090Il c09090Il = A00;
                synchronized (c09090Il) {
                    if (c09090Il.A02) {
                        C09090Il.A02(obj);
                        C09090Il.A01(c09090Il.A03, System.identityHashCode(obj));
                    }
                }
            }
            AnonymousClass001.A1K(readWriteLock);
        } catch (Throwable th) {
            AnonymousClass001.A1K(A02);
            throw th;
        }
    }

    public static boolean A03() {
        return A03 && !A01.isEmpty();
    }
}
