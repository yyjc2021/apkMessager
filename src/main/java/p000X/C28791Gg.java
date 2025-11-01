package p000X;

import com.google.common.base.Preconditions;

/* renamed from: X.1Gg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C28791Gg {
    public static final C28791Gg A01 = new C28791Gg(new Throwable() { // from class: X.3iA
        @Override // java.lang.Throwable
        public synchronized Throwable fillInStackTrace() {
            return this;
        }
    });
    public final Throwable A00;

    public C28791Gg(Throwable exception) {
        if (exception != null) {
            this.A00 = exception;
        } else {
            Preconditions.checkNotNull(exception);
            throw C0RU.createAndThrow();
        }
    }
}
