package p000X;

import com.google.common.base.Throwables;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.logging.Handler;
import java.util.logging.Level;
import java.util.logging.LogRecord;

/* renamed from: X.1AT, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C1AT {
    public static final AtomicBoolean A00 = new AtomicBoolean(false);
    public static final Handler A01 = new Handler() { // from class: X.1AU
        @Override // java.util.logging.Handler
        public void close() {
        }

        @Override // java.util.logging.Handler
        public void flush() {
        }

        @Override // java.util.logging.Handler
        public void publish(LogRecord logRecord) {
            String message;
            if (logRecord.getLevel() != Level.SEVERE || logRecord.getThrown() == null || (message = logRecord.getMessage()) == null || !message.startsWith(AnonymousClass000.A00(36))) {
                return;
            }
            Throwables.propagate(logRecord.getThrown());
            throw C0RU.createAndThrow();
        }
    };
}
