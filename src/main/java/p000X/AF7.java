package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.send.trigger.NavigationTrigger;
import com.facebook.msys.mca.MailboxCallback;
import com.facebook.msys.mca.MailboxNullable;
import com.google.common.collect.ImmutableList;
import com.google.common.util.concurrent.ListenableFuture;

/* loaded from: classes5.dex */
public final class AF7 implements MailboxCallback {
    public final /* synthetic */ Context A00;
    public final /* synthetic */ FbUserSession A01;
    public final /* synthetic */ ThreadKey A02;
    public final /* synthetic */ C125125um A03;
    public final /* synthetic */ NavigationTrigger A04;
    public final /* synthetic */ ImmutableList A05;
    public final /* synthetic */ ListenableFuture A06;
    public final /* synthetic */ boolean A07;
    public final /* synthetic */ boolean A08;

    public AF7(Context context, FbUserSession fbUserSession, ThreadKey threadKey, C125125um c125125um, NavigationTrigger navigationTrigger, ImmutableList immutableList, ListenableFuture listenableFuture, boolean z, boolean z2) {
        this.A03 = c125125um;
        this.A08 = z;
        this.A07 = z2;
        this.A02 = threadKey;
        this.A01 = fbUserSession;
        this.A06 = listenableFuture;
        this.A05 = immutableList;
        this.A04 = navigationTrigger;
        this.A00 = context;
    }

    @Override // com.facebook.msys.mca.MailboxCallback
    public /* bridge */ /* synthetic */ void onCompletion(Object obj) {
        ECS ecs = (ECS) ((MailboxNullable) obj).value;
        String string = ecs != null ? ecs.mResultSet.getString(0, 1) : null;
        C125125um c125125um = this.A03;
        boolean z = this.A08;
        boolean z2 = this.A07;
        ThreadKey threadKey = this.A02;
        FbUserSession fbUserSession = this.A01;
        String strA02 = c125125um.A02(fbUserSession, threadKey, string, z, z2);
        C273418w.A0J(c125125um.A09, new C35952H8q(fbUserSession, this.A05, threadKey, c125125um, this.A00, this.A04, strA02, string, 0, z), this.A06);
    }
}
