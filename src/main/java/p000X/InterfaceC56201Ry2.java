package p000X;

import java.io.Closeable;
import java.io.Flushable;

/* renamed from: X.Ry2, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public interface InterfaceC56201Ry2 extends Closeable, Flushable {
    C5MT DEx();

    void DM8(C5MX c5mx, long j);

    @Override // java.io.Closeable, java.lang.AutoCloseable, java.nio.channels.Channel
    void close();

    @Override // java.io.Flushable
    void flush();
}
