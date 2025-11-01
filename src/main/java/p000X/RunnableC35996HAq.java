package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.google.common.collect.ImmutableList;
import com.google.common.util.concurrent.ListenableFuture;

/* renamed from: X.HAq */
/* loaded from: classes7.dex */
public final class RunnableC35996HAq implements Runnable {
    public static final String __redex_internal_original_name = "MessagingSearchCapSectionFragment$onFragmentCreate$2";
    public final /* synthetic */ EVj A00;

    public RunnableC35996HAq(EVj eVj) {
        this.A00 = eVj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ListenableFuture listenableFutureA0o;
        ImmutableList immutableListA02;
        ImmutableList immutableListA00;
        EL0 el0;
        EVj eVj = this.A00;
        C34702Gdu c34702Gdu = eVj.A0C;
        String str = eVj.A0I;
        if (str == null || c34702Gdu == null) {
            return;
        }
        FN5 fn5 = eVj.A08;
        if (fn5 != null) {
            AbstractC33326Fng abstractC33326Fng = AbstractC33326Fng.$redex_init_class;
            int iOrdinal = fn5.ordinal();
            if (iOrdinal != 12) {
                if (iOrdinal != 21) {
                    if (iOrdinal == 37) {
                        GJ5 gj5 = c34702Gdu.A0A;
                        if (gj5.A00 == null) {
                            C30260EFn c30260EFn = new C30260EFn(gj5, 13);
                            gj5.A00 = c30260EFn;
                            ((C23K) gj5.A06.getValue()).A00(c30260EFn);
                        }
                        immutableListA00 = GJ5.A00(gj5);
                        el0 = EL0.A0f;
                    }
                    listenableFutureA0o = ECH.A0o();
                    C18960nH.A0G("CapSectionLoader", AnonymousClass001.A0Z(fn5, "Invalid section type: ", AnonymousClass001.A0k()));
                    C24750yX.A0C(listenableFutureA0o);
                } else {
                    G4C g4cA00 = ((C32961Fg5) C273418w.A0D(c34702Gdu.A07)).A00(null, "AiBotSectionDataSource");
                    if (g4cA00 != null) {
                        immutableListA00 = g4cA00.A01;
                    } else {
                        C273418w.A0G(c34702Gdu.A04);
                        immutableListA00 = EFS.A00(GFk.A00(c34702Gdu.A00, c34702Gdu.A01, C2B8.A0S), -1);
                        if (immutableListA00 == null) {
                            immutableListA00 = C18N.A0c();
                        }
                    }
                    el0 = EL0.A0k;
                }
                immutableListA02 = C34702Gdu.A00(el0, immutableListA00);
            } else {
                ImmutableList.Builder builder = ImmutableList.builder();
                C273418w.A0G(c34702Gdu.A05);
                C2B8 c2b8 = C2B8.A0S;
                Context context = c34702Gdu.A00;
                FbUserSession fbUserSession = c34702Gdu.A01;
                builder.addAll(C34702Gdu.A00(EL0.A0L, new F3V(context, fbUserSession, c2b8).BAs(null, str)));
                ImmutableList immutableListBAs = ((HTL) C273418w.A0D(c34702Gdu.A06)).A0y(fbUserSession).BAs(null, str);
                C24750yX.A0C(immutableListBAs);
                immutableListA02 = C1C4.A02(builder, C34702Gdu.A00(EL0.A0N, immutableListBAs));
            }
            listenableFutureA0o = C1E6.A09(immutableListA02);
            C24750yX.A0F(listenableFutureA0o);
        } else {
            listenableFutureA0o = ECH.A0o();
            C18960nH.A0G("CapSectionLoader", AnonymousClass001.A0Z(fn5, "Invalid section type: ", AnonymousClass001.A0k()));
            C24750yX.A0C(listenableFutureA0o);
        }
        C273418w.A0J(eVj.A0c, EDM.A00(eVj, 70), listenableFutureA0o);
    }
}
