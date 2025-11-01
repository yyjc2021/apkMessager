package p000X;

import com.facebook.msys.mca.MailboxNullable;
import com.google.common.collect.ImmutableList;
import com.google.common.util.concurrent.SettableFuture;

/* renamed from: X.HBt, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class RunnableC36025HBt implements Runnable {
    public static final String __redex_internal_original_name = "CommunityMentionsQueryManager$retrieveCommunityMembersFromDatabase$1$1";
    public final /* synthetic */ GKZ A00;
    public final /* synthetic */ MailboxNullable A01;

    public RunnableC36025HBt(GKZ gkz, MailboxNullable mailboxNullable) {
        this.A00 = gkz;
        this.A01 = mailboxNullable;
    }

    @Override // java.lang.Runnable
    public final void run() throws NumberFormatException {
        GKZ gkz = this.A00;
        MailboxNullable mailboxNullable = this.A01;
        C24750yX.A0F(mailboxNullable);
        ECI.A1M(gkz.A02);
        C32253F8e c32253F8e = (C32253F8e) mailboxNullable.value;
        if (c32253F8e != null) {
            C273418w.A0E(gkz.A04).execute(new RunnableC36024HBs(gkz, c32253F8e));
            return;
        }
        ImmutableList immutableListA0c = C18N.A0c();
        SettableFuture settableFuture = gkz.A09;
        if (settableFuture != null) {
            settableFuture.set(immutableListA0c);
        }
        AbstractC45281yp.A01(gkz.A07, gkz.A08);
        gkz.A0D = false;
        gkz.A0B = null;
        gkz.A09 = null;
        GKZ.A00(gkz);
    }
}
