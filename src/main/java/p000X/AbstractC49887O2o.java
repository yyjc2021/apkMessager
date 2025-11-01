package p000X;

import com.google.android.gms.common.data.DataHolder;
import java.util.Iterator;
import redex.C$StoreFenceHelper;

/* renamed from: X.O2o */
/* loaded from: classes9.dex */
public abstract class AbstractC49887O2o implements InterfaceC50860OfW {
    public DataHolder A00;

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        DataHolder dataHolder = this.A00;
        if (dataHolder != null) {
            dataHolder.close();
        }
    }

    @Override // java.lang.Iterable
    public Iterator iterator() {
        C50199OGh c50199OGh = new C50199OGh();
        c50199OGh.A01 = this;
        c50199OGh.A00 = -1;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c50199OGh;
    }
}
