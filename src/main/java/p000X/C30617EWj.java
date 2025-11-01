package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.media.loader.LocalMediaLoaderParams;
import com.facebook.quicklog.QuickPerformanceLogger;
import java.util.AbstractCollection;

/* renamed from: X.EWj, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C30617EWj extends C45I {
    public final FbUserSession A00;
    public final LocalMediaLoaderParams A01;
    public final /* synthetic */ C34698Gdq A02;

    public C30617EWj(FbUserSession fbUserSession, C34698Gdq c34698Gdq, LocalMediaLoaderParams localMediaLoaderParams) {
        this.A02 = c34698Gdq;
        this.A00 = fbUserSession;
        this.A01 = localMediaLoaderParams;
    }

    @Override // p000X.C45I
    public /* bridge */ /* synthetic */ void A02(Object obj) {
        AbstractCollection abstractCollection = (AbstractCollection) obj;
        C34698Gdq c34698Gdq = this.A02;
        LocalMediaLoaderParams localMediaLoaderParams = this.A01;
        G0Q g0q = (G0Q) c34698Gdq.A04.get();
        int size = abstractCollection.size();
        QuickPerformanceLogger quickPerformanceLogger = g0q.A01;
        quickPerformanceLogger.markerAnnotate(5505085, "final_count", String.valueOf(size));
        quickPerformanceLogger.markerEnd(5505085, (short) 2);
        C4G2 c4g2 = c34698Gdq.A00;
        if (c4g2 != null) {
            c4g2.CHR(localMediaLoaderParams, abstractCollection);
            c34698Gdq.A00.CCl(localMediaLoaderParams, abstractCollection);
        }
    }

    @Override // p000X.C45I
    public void A03(Throwable th) {
        C34698Gdq c34698Gdq = this.A02;
        LocalMediaLoaderParams localMediaLoaderParams = this.A01;
        ((G0Q) c34698Gdq.A04.get()).A01.markerDrop(5505085);
        C4G2 c4g2 = c34698Gdq.A00;
        if (c4g2 != null) {
            c4g2.CCM(localMediaLoaderParams, th);
        }
    }
}
