package p000X;

import com.google.common.collect.ImmutableList;
import com.google.common.util.concurrent.SettableFuture;

/* renamed from: X.HBr, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class RunnableC36023HBr implements Runnable {
    public static final String __redex_internal_original_name = "CommunityMentionsQueryManager$loadGetCommunityMembersCallback$1$1";
    public final /* synthetic */ GKZ A00;
    public final /* synthetic */ ImmutableList A01;

    public RunnableC36023HBr(GKZ gkz, ImmutableList immutableList) {
        this.A00 = gkz;
        this.A01 = immutableList;
    }

    @Override // java.lang.Runnable
    public final void run() throws NumberFormatException {
        GKZ gkz = this.A00;
        gkz.A0E = false;
        ImmutableList immutableList = this.A01;
        C24750yX.A0F(immutableList);
        SettableFuture settableFuture = gkz.A09;
        if (settableFuture != null) {
            settableFuture.set(immutableList);
        }
        AbstractC45281yp.A01(gkz.A07, gkz.A08);
        gkz.A0D = false;
        gkz.A0B = null;
        gkz.A09 = null;
        GKZ.A00(gkz);
    }
}
