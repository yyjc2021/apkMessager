package p000X;

import java.io.Closeable;
import java.io.IOException;

/* loaded from: classes10.dex */
public abstract class RJM implements Closeable {
    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        AbstractC54088QoN.A08(this instanceof C55465RiL ? ((C55465RiL) this).A01 : ((C55466RiM) this).A00);
    }
}
