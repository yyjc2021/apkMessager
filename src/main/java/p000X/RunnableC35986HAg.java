package p000X;

import android.content.ContentProviderClient;
import android.content.Context;
import android.database.sqlite.SQLiteException;
import android.net.Uri;
import android.os.DeadObjectException;
import com.facebook.messaging.push.dedup.appjob.cleanup.MuteStatusCleanUpAppJob;

/* renamed from: X.HAg, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class RunnableC35986HAg implements Runnable {
    public static final String __redex_internal_original_name = "MuteStatusCleanUpAppJob$cleanUpMuteStatusRows$1";
    public final /* synthetic */ MuteStatusCleanUpAppJob A00;

    public RunnableC35986HAg(MuteStatusCleanUpAppJob muteStatusCleanUpAppJob) {
        this.A00 = muteStatusCleanUpAppJob;
    }

    @Override // java.lang.Runnable
    public final void run() throws Throwable {
        MuteStatusCleanUpAppJob muteStatusCleanUpAppJob = this.A00;
        Context context = muteStatusCleanUpAppJob.A00;
        context.getPackageName();
        Uri uri = AbstractC105644xk.A03;
        ContentProviderClient contentProviderClient = null;
        try {
            try {
                if (!muteStatusCleanUpAppJob.A03) {
                    context.getContentResolver().delete(uri, null, null);
                    return;
                }
                ContentProviderClient contentProviderClientA00 = C09J.A00(context.getContentResolver(), uri, 234483162);
                if (contentProviderClientA00 == null) {
                    throw AnonymousClass002.A05(uri, AbstractC93724aA.A00(682), AnonymousClass001.A0k());
                }
                try {
                    contentProviderClientA00.delete(uri, null, null);
                    contentProviderClientA00.release();
                } catch (SQLiteException | DeadObjectException | IllegalArgumentException e) {
                    e = e;
                    contentProviderClient = contentProviderClientA00;
                    C18960nH.A0Q("MuteStatusCleanUpAppJob", e, "queryCleanUpMuteStatus failed");
                    if (contentProviderClient != null) {
                        contentProviderClient.release();
                    }
                } catch (Throwable th) {
                    th = th;
                    contentProviderClient = contentProviderClientA00;
                    contentProviderClient.release();
                    throw th;
                }
            } catch (SQLiteException e2) {
                e = e2;
            } catch (DeadObjectException e3) {
                e = e3;
            } catch (IllegalArgumentException e4) {
                e = e4;
            }
        } catch (Throwable th2) {
            th = th2;
            if (0 == 0) {
                throw th;
            }
        }
    }
}
