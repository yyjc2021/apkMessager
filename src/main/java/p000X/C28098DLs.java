package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.communitymessaging.model.Community;
import java.util.concurrent.Executor;

/* renamed from: X.DLs, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C28098DLs implements InterfaceC36285HMl {
    public final /* synthetic */ long A00;
    public final /* synthetic */ long A01;
    public final /* synthetic */ Context A02;
    public final /* synthetic */ FbUserSession A03;
    public final /* synthetic */ E7T A04;
    public final /* synthetic */ DB8 A05;
    public final /* synthetic */ Executor A06;
    public final /* synthetic */ boolean A07;

    public C28098DLs(Context context, FbUserSession fbUserSession, E7T e7t, DB8 db8, Executor executor, long j, long j2, boolean z) {
        this.A07 = z;
        this.A05 = db8;
        this.A03 = fbUserSession;
        this.A02 = context;
        this.A01 = j;
        this.A00 = j2;
        this.A06 = executor;
        this.A04 = e7t;
    }

    @Override // p000X.InterfaceC36285HMl
    public final void CQG(Community community) {
        if (community != null || !this.A07) {
            this.A04.CQG(community);
            return;
        }
        DB8 db8 = this.A05;
        FbUserSession fbUserSession = this.A03;
        Context context = this.A02;
        long j = this.A01;
        long j2 = this.A00;
        DB8.A04(context, fbUserSession, this.A04, db8, this.A06, j, j2);
    }
}
