package p000X;

import android.net.Uri;
import java.io.File;
import java.nio.file.Files;
import java.nio.file.LinkOption;
import java.nio.file.attribute.BasicFileAttributes;
import java.util.concurrent.ConcurrentHashMap;

/* renamed from: X.NNy */
/* loaded from: classes9.dex */
public final class C48729NNy {
    public static final C48729NNy A00 = new C48729NNy();
    public static final ConcurrentHashMap A01 = new ConcurrentHashMap();
    public static final ConcurrentHashMap A02 = new ConcurrentHashMap();

    public static final IFH A00(Uri uri) {
        String path = uri.getPath();
        if (path == null) {
            throw AnonymousClass001.A0O();
        }
        File fileA0G = AnonymousClass001.A0G(path);
        return new IFH(Long.valueOf(Files.readAttributes(fileA0G.toPath(), BasicFileAttributes.class, new LinkOption[0]).creationTime().toMillis()), fileA0G.lastModified(), fileA0G.length());
    }

    public static final C53733QZw A01(Uri uri, ConcurrentHashMap concurrentHashMap) {
        IFH ifhA00 = A00(uri);
        if (concurrentHashMap.containsKey(uri)) {
            Object obj = concurrentHashMap.get(uri);
            if (obj == null) {
                throw AnonymousClass001.A0O();
            }
            if (C24750yX.areEqual(((C03R) obj).first, ifhA00)) {
                Object obj2 = concurrentHashMap.get(uri);
                if (obj2 != null) {
                    return (C53733QZw) ((C03R) obj2).second;
                }
                throw AnonymousClass001.A0O();
            }
        }
        concurrentHashMap.remove(uri);
        return null;
    }

    /* JADX WARN: In static synchronized method top region not synchronized by class const: (r5v0 X.NNy) */
    public static final synchronized void A02(Uri uri, C53733QZw c53733QZw, C48729NNy c48729NNy, ConcurrentHashMap concurrentHashMap) {
        synchronized (c48729NNy) {
            IFH ifhA00 = A00(uri);
            if (concurrentHashMap.size() == 1000) {
                concurrentHashMap.clear();
            }
            concurrentHashMap.put(uri, C18N.A17(ifhA00, c53733QZw));
        }
    }
}
