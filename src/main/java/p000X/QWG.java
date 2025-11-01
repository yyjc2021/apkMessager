package p000X;

import java.io.Closeable;
import java.io.Serializable;
import java.util.HashSet;
import java.util.Set;

/* loaded from: classes10.dex */
public final class QWG {
    public static final QWG A01 = new QWG();
    public final Set A00;

    public QWG() {
        HashSet hashSetA0x = AnonymousClass001.A0x();
        this.A00 = hashSetA0x;
        hashSetA0x.add(Object.class.getName());
        hashSetA0x.add(Closeable.class.getName());
        hashSetA0x.add(Serializable.class.getName());
        hashSetA0x.add(AutoCloseable.class.getName());
        hashSetA0x.add(Cloneable.class.getName());
        hashSetA0x.add("java.util.logging.Handler");
        hashSetA0x.add("javax.naming.Referenceable");
        hashSetA0x.add("javax.sql.DataSource");
    }
}
