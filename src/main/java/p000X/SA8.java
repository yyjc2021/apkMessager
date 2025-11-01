package p000X;

import android.database.Cursor;
import java.io.Closeable;

/* loaded from: classes11.dex */
public final class SA8 extends SA9 implements Closeable {
    public int A00;
    public int A01;
    public Cursor A02;

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.A02.close();
    }
}
