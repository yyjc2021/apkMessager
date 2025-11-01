package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.graphql.query.GraphQlQueryParamSet;
import com.facebook.messaging.search.constants.DataSourceIdentifier;
import com.facebook.privacy.e2ee.genericimpl.store.DevicePkeKeypairStoreImplKt;
import com.google.common.collect.ImmutableList;
import com.google.common.util.concurrent.SettableFuture;
import kotlin.enums.EnumEntries;

/* renamed from: X.Gpx */
/* loaded from: classes7.dex */
public final class C35315Gpx implements InterfaceC36393HQs {
    public Context A00;
    public FbUserSession A01;
    public G65 A02;
    public C30239EEm A03;
    public C34222GDf A04;
    public C0K4 A05;
    public boolean A06;

    @Override // p000X.InterfaceC36393HQs
    public void A5S(HNX hnx) {
        C24750yX.A0G(hnx, 0);
        this.A03.A00(hnx);
    }

    @Override // p000X.InterfaceC36393HQs
    public DataSourceIdentifier Aie() {
        return null;
    }

    @Override // p000X.InterfaceC36393HQs
    public void CoM(HNX hnx) {
        C24750yX.A0G(hnx, 0);
        this.A03.A01(hnx);
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0014  */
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
                this.A04 = c34222GDf;
                this.A02 = g65;
                if (!this.A06) {
                    this.A06 = true;
                    FbUserSession fbUserSession = this.A01;
                    Context context = this.A00;
                    C1OB c1obA02 = C1O9.A02(fbUserSession);
                    GraphQlQueryParamSet graphQlQueryParamSetA0U = AbstractC93734aB.A0U();
                    graphQlQueryParamSetA0U.A06("locale", "en_US");
                    SettableFuture settableFutureA06 = c1obA02.A06(C18O.A0F(graphQlQueryParamSetA0U, new C84783ws(C31344El3.class, null, "MessengerJewelNotifications", null, "fbandroid", null, 552074047, 0, 448015055L, 448015055L, false, true)));
                    StringBuilder sbA0k = AnonymousClass001.A0k();
                    sbA0k.append(System.nanoTime());
                    sbA0k.append('_');
                    String strA1A = AbstractC93734aB.A1A(sbA0k, hashCode());
                    G9F g9f = (G9F) this.A05.getValue();
                    C24750yX.A0G(strA1A, 0);
                    g9f.A01 = strA1A.hashCode();
                    C0M4 c0m4 = g9f.A00.A00;
                    C18N.A0W(c0m4).markerStart(628370368, g9f.A01, true);
                    C18N.A0W(c0m4).markerAnnotate(628370368, g9f.A01, DevicePkeKeypairStoreImplKt.VERSION_JSON_KEY, 1);
                    C18N.A0W(c0m4).markerPoint(628370368, g9f.A01, "notifications_fetch_start");
                    ImmutableList.Builder builderA0x = AbstractC93734aB.A0x();
                    C1E6.A0E(new H8G(strA1A, this, 4), settableFutureA06, AbstractC29461Jl.A01());
                    return ECI.A0V(new G4C(EL0.A0e, C1C4.A01(builderA0x), null, context.getResources().getString(2132029373), false));
                }
            }
        }
        return EMV.A04;
    }

    @Override // p000X.InterfaceC36393HQs
    public String getFriendlyName() {
        return "NotificationDataSource";
    }
}
