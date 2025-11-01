package p000X;

import java.util.Collections;
import java.util.Map;
import redex.C$StoreFenceHelper;

/* loaded from: classes10.dex */
public final class QQY {
    public static final QQY A01;
    public Map A00;

    static {
        Map mapUnmodifiableMap = Collections.unmodifiableMap(AnonymousClass001.A0w());
        QQY qqy = new QQY();
        qqy.A00 = mapUnmodifiableMap;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        A01 = qqy;
    }

    public boolean equals(Object obj) {
        if (obj instanceof QQY) {
            return this.A00.equals(((QQY) obj).A00);
        }
        return false;
    }

    public int hashCode() {
        return this.A00.hashCode();
    }

    public String toString() {
        return this.A00.toString();
    }
}
