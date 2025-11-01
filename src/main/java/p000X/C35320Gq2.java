package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.graphql.calls.GraphQlCallInput;
import com.facebook.graphql.query.GraphQlQueryParamSet;
import com.facebook.messaging.search.constants.ClientDataSourceIdentifier;
import com.facebook.messaging.search.constants.DataSourceIdentifier;
import com.facebook.privacy.e2ee.genericimpl.store.DevicePkeKeypairStoreImplKt;
import com.google.common.collect.ImmutableList;
import com.google.common.util.concurrent.SettableFuture;
import kotlin.enums.EnumEntries;

/* renamed from: X.Gq2, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C35320Gq2 implements InterfaceC36393HQs {
    public Context A00;
    public FbUserSession A01;
    public C273418w A02;
    public C31768EsK A03;
    public G65 A04;
    public C30239EEm A05;
    public C34222GDf A06;
    public C0K4 A07;
    public boolean A08;

    public static final void A00(C35320Gq2 c35320Gq2, ImmutableList immutableList) {
        EMV emvA0V = immutableList.isEmpty() ? EMV.A04 : ECI.A0V(new G4C(EL0.A0i, immutableList, null, c35320Gq2.A00.getResources().getString(2132032691), false));
        C24750yX.A0F(emvA0V);
        c35320Gq2.A05.BzG(emvA0V, c35320Gq2, c35320Gq2.A04, c35320Gq2.A06);
    }

    @Override // p000X.InterfaceC36393HQs
    public void A5S(HNX hnx) {
        C24750yX.A0G(hnx, 0);
        this.A05.A00(hnx);
    }

    @Override // p000X.InterfaceC36393HQs
    public DataSourceIdentifier Aie() {
        return null;
    }

    @Override // p000X.InterfaceC36393HQs
    public void CoM(HNX hnx) {
        C24750yX.A0G(hnx, 0);
        this.A05.A01(hnx);
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0014  */
    @Override // p000X.InterfaceC36393HQs
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ EMV D02(G65 g65, Object obj) {
        C34222GDf c34222GDf = (C34222GDf) obj;
        if (c34222GDf != null) {
            FN5 fn5 = c34222GDf.A02;
            EnumEntries enumEntries = FN5.A01;
            if (AbstractC30235EEh.A01(fn5) || fn5 == FN5.A04) {
                FbUserSession fbUserSession = this.A01;
                Context context = this.A00;
                C5TV c5tv = (C5TV) AbstractC29061Hl.A04(context, fbUserSession, 49281);
                this.A06 = c34222GDf;
                this.A04 = g65;
                Long l = c5tv.A0G.A02;
                if (l != null && g65 != null) {
                    String strValueOf = String.valueOf(l);
                    String str = g65.A04;
                    C24750yX.A0C(str);
                    this.A03 = C31768EsK.A00(ClientDataSourceIdentifier.A0W, strValueOf, str, AbstractC34258GFc.A00(g65.A00));
                }
                if (!this.A08) {
                    this.A08 = true;
                    StringBuilder sbA0k = AnonymousClass001.A0k();
                    sbA0k.append(System.nanoTime());
                    sbA0k.append('_');
                    String strA1A = AbstractC93734aB.A1A(sbA0k, hashCode());
                    C273418w.A0G(this.A02);
                    int iA08 = C18N.A08(AbstractC93734aB.A0o(fbUserSession, 0), 72624783125251797L);
                    C06T c06tA0Q = AbstractC93734aB.A0Q(GraphQlCallInput.A02, Integer.valueOf(iA08), "count");
                    C1OB c1obA02 = C1O9.A02(fbUserSession);
                    GraphQlQueryParamSet graphQlQueryParamSetA0U = AbstractC93734aB.A0U();
                    GraphQlQueryParamSet.A00(c06tA0Q, graphQlQueryParamSetA0U, "input");
                    SettableFuture settableFutureA06 = c1obA02.A06(C18O.A0F(graphQlQueryParamSetA0U, new C84783ws(C31341El0.class, null, "MessagingSearchReelsSuggestions", null, "fbandroid", null, 1656978811, 0, 3106774452L, 3106774452L, false, true)));
                    C32875Fdn c32875Fdn = (C32875Fdn) this.A07.getValue();
                    C24750yX.A0G(strA1A, 0);
                    c32875Fdn.A02 = strA1A.hashCode();
                    C273418w.A0C(c32875Fdn.A01).markerStart(628360761, c32875Fdn.A02, true);
                    C273418w.A0C(c32875Fdn.A01).markerAnnotate(628360761, c32875Fdn.A02, DevicePkeKeypairStoreImplKt.VERSION_JSON_KEY, 1);
                    C273418w.A0C(c32875Fdn.A01).markerAnnotate(628360761, c32875Fdn.A02, "num_reels_requested", iA08);
                    C273418w.A0C(c32875Fdn.A01).markerPoint(628360761, c32875Fdn.A02, "reels_fetch_start");
                    ImmutableList.Builder builderA0x = AbstractC93734aB.A0x();
                    C1E6.A0E(new EJ7(builderA0x, this, strA1A, 6), settableFutureA06, AbstractC29461Jl.A01());
                    return ECI.A0V(new G4C(EL0.A0i, C1C4.A01(builderA0x), null, context.getResources().getString(2132032691), false));
                }
            }
        }
        return EMV.A04;
    }

    @Override // p000X.InterfaceC36393HQs
    public String getFriendlyName() {
        return "RecentlyViewedReelsDataSource";
    }
}
