package p000X;

import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes7.dex */
public final class G8Y {
    public final AtomicReference A00 = new AtomicReference();

    public boolean A00(String str) {
        Object obj;
        if (str == null || (obj = this.A00.get()) == null) {
            return false;
        }
        return !str.equals(obj);
    }
}
