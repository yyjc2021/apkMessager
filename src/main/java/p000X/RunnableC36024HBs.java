package p000X;

import com.facebook.user.model.Name;
import com.google.common.collect.ImmutableList;

/* renamed from: X.HBs, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class RunnableC36024HBs implements Runnable {
    public static final String __redex_internal_original_name = "CommunityMentionsQueryManager$loadGetCommunityMembersCallback$1";
    public final /* synthetic */ GKZ A00;
    public final /* synthetic */ C32253F8e A01;

    public RunnableC36024HBs(GKZ gkz, C32253F8e c32253F8e) {
        this.A01 = c32253F8e;
        this.A00 = gkz;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ImmutableList.Builder builder = ImmutableList.builder();
        C32253F8e c32253F8e = this.A01;
        int iA04 = C18N.A04(c32253F8e) - 1;
        if (iA04 >= 0) {
            int i = 0;
            while (true) {
                long jA0A = AbstractC22358AkJ.A0A(c32253F8e, i);
                C1CP c1cpA0g = AbstractC22352AkD.A0g();
                c1cpA0g.A04(String.valueOf(jA0A));
                c1cpA0g.A0S = new Name(AbstractC22357AkI.A0o(c32253F8e, i));
                c1cpA0g.A1U = AbstractC22357AkI.A0p(c32253F8e, i);
                c1cpA0g.A1X = c32253F8e.mResultSet.getString(i, 23);
                ECH.A1U(c1cpA0g, builder);
                if (i == iA04) {
                    break;
                } else {
                    i++;
                }
            }
        }
        ImmutableList immutableListBuild = builder.build();
        GKZ gkz = this.A00;
        C273418w.A0E(gkz.A06).execute(new RunnableC36023HBr(gkz, immutableListBuild));
    }
}
