package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.msys.mca.MailboxCallback;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: classes6.dex */
public final class DTL implements MailboxCallback {
    public final /* synthetic */ long A00;
    public final /* synthetic */ long A01;
    public final /* synthetic */ Context A02;
    public final /* synthetic */ FbUserSession A03;
    public final /* synthetic */ E7T A04;
    public final /* synthetic */ DB8 A05;
    public final /* synthetic */ Executor A06;
    public final /* synthetic */ AtomicBoolean A07;

    public DTL(Context context, FbUserSession fbUserSession, E7T e7t, DB8 db8, Executor executor, AtomicBoolean atomicBoolean, long j, long j2) {
        this.A07 = atomicBoolean;
        this.A05 = db8;
        this.A03 = fbUserSession;
        this.A02 = context;
        this.A01 = j;
        this.A00 = j2;
        this.A06 = executor;
        this.A04 = e7t;
    }

    @Override // com.facebook.msys.mca.MailboxCallback
    public /* bridge */ /* synthetic */ void onCompletion(Object obj) {
        C5RU c5ru = (C5RU) obj;
        if (this.A07.compareAndSet(false, true)) {
            int i = c5ru.A00;
            if (i != 0) {
                if (i == 1) {
                    this.A04.CQG(null);
                    return;
                } else if (i != 2) {
                    return;
                }
            }
            DB8 db8 = this.A05;
            FbUserSession fbUserSession = this.A03;
            Context context = this.A02;
            long j = this.A01;
            long j2 = this.A00;
            DB8.A05(context, fbUserSession, this.A04, db8, this.A06, j, j2, false);
        }
    }
}
