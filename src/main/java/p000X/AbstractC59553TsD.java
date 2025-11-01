package p000X;

import android.database.Cursor;
import java.io.Closeable;

/* renamed from: X.TsD, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public abstract class AbstractC59553TsD implements Closeable {
    public Exception A00;
    public final Cursor A01;

    public AbstractC59553TsD(Cursor cursor) {
        if (cursor == null) {
            throw AnonymousClass001.A0L("cursor is null");
        }
        this.A01 = cursor;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.A01.close();
        this.A00 = new Exception();
    }
}
