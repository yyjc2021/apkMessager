package p000X;

import com.facebook.messaging.blocking.GroupCreateAskToUnblockDialog;
import com.google.common.base.Preconditions;

/* renamed from: X.HBk, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class RunnableC36016HBk implements Runnable {
    public static final String __redex_internal_original_name = "GroupCreateAskToUnblockDialog$4";
    public final /* synthetic */ C34820Gfu A00;
    public final /* synthetic */ GroupCreateAskToUnblockDialog A01;

    public RunnableC36016HBk(C34820Gfu c34820Gfu, GroupCreateAskToUnblockDialog groupCreateAskToUnblockDialog) {
        this.A01 = groupCreateAskToUnblockDialog;
        this.A00 = c34820Gfu;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.A00.DDQ();
        GroupCreateAskToUnblockDialog groupCreateAskToUnblockDialog = this.A01;
        Preconditions.checkNotNull(groupCreateAskToUnblockDialog.A01);
        ((C125865w9) groupCreateAskToUnblockDialog.A01.get()).A02(((C125865w9) groupCreateAskToUnblockDialog.A01.get()).A03(2132023213));
    }
}
