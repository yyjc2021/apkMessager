package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.media.loader.LocalMediaLoaderParams;
import com.google.common.collect.ImmutableList;

/* renamed from: X.HEb, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class RunnableC36085HEb implements Runnable {
    public static final String __redex_internal_original_name = "DirectLocalMediaLoader$IntermediateResultNotification";
    public final FbUserSession A00;
    public final LocalMediaLoaderParams A01;
    public final ImmutableList A02;
    public final /* synthetic */ C34698Gdq A03;

    public RunnableC36085HEb(FbUserSession fbUserSession, C34698Gdq c34698Gdq, LocalMediaLoaderParams localMediaLoaderParams, ImmutableList immutableList) {
        this.A03 = c34698Gdq;
        this.A00 = fbUserSession;
        this.A01 = localMediaLoaderParams;
        this.A02 = immutableList;
    }

    @Override // java.lang.Runnable
    public void run() {
        C34698Gdq c34698Gdq = this.A03;
        LocalMediaLoaderParams localMediaLoaderParams = this.A01;
        ImmutableList immutableList = this.A02;
        G0Q g0q = (G0Q) c34698Gdq.A04.get();
        int size = immutableList.size();
        if (!g0q.A00) {
            g0q.A00 = true;
            g0q.A01.markerAnnotate(5505085, "intermediate_count", String.valueOf(size));
        }
        C4G2 c4g2 = c34698Gdq.A00;
        if (c4g2 != null) {
            c4g2.CHR(localMediaLoaderParams, immutableList);
        }
    }
}
