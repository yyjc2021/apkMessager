package p000X;

import com.facebook.msys.mca.MailboxCallback;
import com.facebook.msys.mca.MailboxObservable;
import java.util.concurrent.Executor;
import java.util.concurrent.Future;

/* renamed from: X.4AO, reason: invalid class name */
/* loaded from: classes3.dex */
public interface C4AO extends Future, MailboxObservable {
    C4AO A5X(MailboxCallback mailboxCallback, Executor executor);

    @Deprecated
    C4AO Cwv(Executor executor);

    @Deprecated
    C4AO D4A(MailboxCallback mailboxCallback);

    void cancel();
}
