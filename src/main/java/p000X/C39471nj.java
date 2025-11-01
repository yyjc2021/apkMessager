package p000X;

import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.locks.ReentrantLock;

/* renamed from: X.1nj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C39471nj extends ConcurrentHashMap<String, String> {
    public static final C39471nj A00 = new C39471nj();
    public static final long serialVersionUID = 1;
    public final ReentrantLock lock;

    public C39471nj() {
        super(280, 0.8f, 4);
        this.lock = new ReentrantLock();
    }

    public String A00(String str) {
        String str2 = get(str);
        if (str2 != null) {
            return str2;
        }
        if (size() >= 280 && this.lock.tryLock()) {
            try {
                if (size() >= 280) {
                    clear();
                }
            } finally {
                this.lock.unlock();
            }
        }
        String strIntern = str.intern();
        put(strIntern, strIntern);
        return strIntern;
    }
}
