package p000X;

import android.hardware.Camera;
import java.util.List;
import java.util.concurrent.locks.ReadWriteLock;

/* renamed from: X.0R8 */
/* loaded from: classes.dex */
public abstract class C0R8 {
    public static final C0R8 $redex_init_class = null;

    static {
        AbstractC09080Ik.A03 = true;
    }

    public static void A00(Camera camera) {
        camera.release();
        if (AbstractC09080Ik.A03()) {
            AbstractC09080Ik.A00(camera);
        }
    }

    public static void A01(Camera camera) {
        camera.startPreview();
        if (AbstractC09080Ik.A03()) {
            try {
                ReadWriteLock readWriteLock = AbstractC09080Ik.A02;
                readWriteLock.readLock().lock();
                List list = AbstractC09080Ik.A01;
                int size = list.size();
                for (int i = 0; i < size; i++) {
                    ((C0In) list.get(i)).A00(camera);
                }
                AnonymousClass001.A1K(readWriteLock);
            } catch (Throwable th) {
                AnonymousClass001.A1K(AbstractC09080Ik.A02);
                throw th;
            }
        }
    }

    public static void A02(Camera camera) {
        camera.stopPreview();
        if (AbstractC09080Ik.A03()) {
            try {
                ReadWriteLock readWriteLock = AbstractC09080Ik.A02;
                readWriteLock.readLock().lock();
                List list = AbstractC09080Ik.A01;
                int size = list.size();
                for (int i = 0; i < size; i++) {
                    ((C0In) list.get(i)).A01(camera);
                }
                AnonymousClass001.A1K(readWriteLock);
            } catch (Throwable th) {
                AnonymousClass001.A1K(AbstractC09080Ik.A02);
                throw th;
            }
        }
    }
}
