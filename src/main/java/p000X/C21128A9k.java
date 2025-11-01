package p000X;

import com.facebook.cameracore.mediapipeline.dataproviders.slam.interfaces.SlamLibraryProvider;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.concurrent.locks.ReentrantReadWriteLock;

/* renamed from: X.A9k, reason: case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C21128A9k implements SlamLibraryProvider {
    @Override // com.facebook.cameracore.mediapipeline.dataproviders.slam.interfaces.SlamLibraryProvider
    public String getLibraryPath() throws FileNotFoundException {
        C20050pB.loadLibrary("slam-native");
        try {
            if (!C20050pB.A09()) {
                throw AnonymousClass001.A0P("SoLoader.init() not called yet");
            }
            try {
                String strMapLibraryName = System.mapLibraryName("slam-native");
                ReentrantReadWriteLock reentrantReadWriteLock = C20050pB.A0A;
                reentrantReadWriteLock.readLock().lock();
                try {
                    for (C15G c15g : C20050pB.A0E) {
                        File fileA05 = c15g.A05(strMapLibraryName);
                        if (fileA05 != null) {
                            reentrantReadWriteLock.readLock().unlock();
                            fileA05.getAbsolutePath();
                            String absolutePath = fileA05.getAbsolutePath();
                            C24750yX.A0F(absolutePath);
                            return absolutePath;
                        }
                    }
                    reentrantReadWriteLock.readLock().unlock();
                    throw new FileNotFoundException(strMapLibraryName);
                } catch (Throwable th) {
                    reentrantReadWriteLock.readLock().unlock();
                    throw th;
                }
            } catch (IOException e) {
                throw new RuntimeException(e);
            }
        } catch (Exception e2) {
            C18960nH.A0H("SLAMManager", "Fail to unpack SLAM library", e2);
            return "";
        }
    }
}
