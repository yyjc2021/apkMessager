package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.communitymessaging.model.Community;
import com.facebook.msys.mca.MailboxCallback;
import com.facebook.msys.mca.MailboxNullable;
import java.util.HashSet;
import java.util.concurrent.Executor;

/* loaded from: classes6.dex */
public final class DTK implements MailboxCallback {
    public final /* synthetic */ long A00;
    public final /* synthetic */ long A01;
    public final /* synthetic */ Context A02;
    public final /* synthetic */ FbUserSession A03;
    public final /* synthetic */ E7T A04;
    public final /* synthetic */ DB8 A05;
    public final /* synthetic */ Executor A06;
    public final /* synthetic */ boolean A07;

    public DTK(Context context, FbUserSession fbUserSession, E7T e7t, DB8 db8, Executor executor, long j, long j2, boolean z) {
        this.A07 = z;
        this.A05 = db8;
        this.A03 = fbUserSession;
        this.A02 = context;
        this.A01 = j;
        this.A00 = j2;
        this.A06 = executor;
        this.A04 = e7t;
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x00c0  */
    @Override // com.facebook.msys.mca.MailboxCallback
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ void onCompletion(Object obj) {
        ECS ecsA0n = AbstractC22354AkF.A0n((MailboxNullable) obj);
        Community community = null;
        if (ecsA0n != null) {
            long j = this.A01;
            long j2 = this.A00;
            if (C18N.A04(ecsA0n) > 0) {
                long jA0A = AbstractC22358AkJ.A0A(ecsA0n, 0);
                long jA06 = AbstractC22353AkE.A06(ecsA0n);
                if (jA0A == j && (j2 == 0 || jA06 == j2)) {
                    HashSet hashSetA0x = AnonymousClass001.A0x();
                    String strValueOf = String.valueOf(jA06);
                    if (strValueOf != null) {
                        String strValueOf2 = String.valueOf(jA0A);
                        if (strValueOf2 != null) {
                            String strA0o = AbstractC22357AkI.A0o(ecsA0n, 0);
                            if (strA0o != null) {
                                boolean zA1Y = AbstractC22361AkM.A1Y(ecsA0n.mResultSet, 0, 14);
                                community = new Community(null, AbstractC22717AqK.A00(ecsA0n.mResultSet.getNullableInteger(0, 41)), null, null, null, null, null, null, null, null, null, null, null, null, "", null, strValueOf2, strValueOf, null, strA0o, "", null, hashSetA0x, 0, 0, 0, 0, 0, ecsA0n.mResultSet.getInteger(0, 30), 0, 0, 0, 0, 0, 0, 0, 0L, 0L, -1L, 0L, 0L, zA1Y, AbstractC22361AkM.A1Y(ecsA0n.mResultSet, 0, 52));
                            } else {
                                C2N6.A07(strA0o, "name");
                            }
                        } else {
                            C2N6.A07(strValueOf2, "groupId");
                        }
                    } else {
                        C2N6.A07(strValueOf, "id");
                    }
                    throw C0RU.createAndThrow();
                }
                if (this.A07) {
                    DB8 db8 = this.A05;
                    FbUserSession fbUserSession = this.A03;
                    Context context = this.A02;
                    long j3 = this.A01;
                    long j4 = this.A00;
                    DB8.A04(context, fbUserSession, this.A04, db8, this.A06, j3, j4);
                    return;
                }
            }
        }
        this.A04.CQG(community);
    }
}
