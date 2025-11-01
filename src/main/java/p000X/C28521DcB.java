package p000X;

import com.facebook.msys.mca.MailboxCallback;
import com.google.common.util.concurrent.SettableFuture;

/* renamed from: X.DcB, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C28521DcB implements C4LW {
    public final /* synthetic */ int A00;
    public final /* synthetic */ long A01;
    public final /* synthetic */ C5Q4 A02;
    public final /* synthetic */ MailboxCallback A03;
    public final /* synthetic */ SettableFuture A04;

    public C28521DcB(C5Q4 c5q4, MailboxCallback mailboxCallback, SettableFuture settableFuture, int i, long j) {
        this.A02 = c5q4;
        this.A01 = j;
        this.A00 = i;
        this.A03 = mailboxCallback;
        this.A04 = settableFuture;
    }

    @Override // p000X.C4LW
    public void onFailure(Throwable th) {
        C24750yX.A0G(th, 0);
        C18960nH.A0H(ECE.A00(24), "Error executing TamClientAttachmentRangeLoadMoreBefore for loading more from echo", th);
    }

    @Override // p000X.C4LW
    public /* bridge */ /* synthetic */ void onSuccess(Object obj) {
        ECS ecs = (ECS) obj;
        C24750yX.A0G(ecs, 0);
        boolean zA1Y = C18O.A1Y(ecs.mResultSet.getNullableBoolean(0, 4), false);
        boolean z = !zA1Y;
        if (!zA1Y) {
            C5Q4.A01(this.A02).A01(this.A00, this.A01).addResultCallback(this.A03);
        }
        this.A04.set(Boolean.valueOf(z));
    }
}
