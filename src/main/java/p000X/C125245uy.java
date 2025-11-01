package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.cameracore.ardelivery.xplat.models.XplatRemoteAsset;
import com.facebook.graphql.executor.GraphQLResult;
import com.facebook.graphservice.interfaces.Summary;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.privacy.e2ee.KeyPairVersion;
import com.facebook.quicklog.LightweightQuickPerformanceLogger;
import com.facebook.traffic.nts.TasosInterface;
import com.facebook.traffic.nts.tasos.bwemanager.BWEManagerV2;
import com.facebook.traffic.nts.tasos.bwemanager.FbImageEstimateSnapshot;
import com.facebook.wearable.common.comms.hera.shared.engine.consts.ConstantsKt;
import com.google.common.base.Optional;
import java.util.List;
import java.util.concurrent.TimeUnit;

/* renamed from: X.5uy */
/* loaded from: classes4.dex */
public final class C125245uy extends C140016gu implements InterfaceC140006gt {
    public final C125235ux A00;
    public final InterfaceC17960lN A01;
    public final C273418w A02;
    public final C2TX A03;
    public final C125275v1 A04;
    public final FbUserSession A05;
    public final String A06;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C125245uy(C2TX c2tx, final C110185Ej c110185Ej, C125235ux c125235ux, OT2 ot2, InterfaceC163457kU interfaceC163457kU, C94794cD c94794cD, final FbUserSession fbUserSession, InterfaceC17960lN interfaceC17960lN, LightweightQuickPerformanceLogger lightweightQuickPerformanceLogger, String str, String str2, final int i, int i2, long j, long j2, long j3, boolean z) {
        super(ot2, interfaceC163457kU, c94794cD, lightweightQuickPerformanceLogger, str, str2, i, i2, j, C4KQ.A01(j, j2, j3), z);
        C24750yX.A0G(fbUserSession, 1);
        C24750yX.A0G(lightweightQuickPerformanceLogger, 2);
        C24750yX.A0G(c94794cD, 3);
        C24750yX.A0G(ot2, 4);
        C24750yX.A0G(interfaceC163457kU, 5);
        C24750yX.A0G(interfaceC17960lN, 6);
        C24750yX.A0G(c110185Ej, 7);
        C24750yX.A0G(c125235ux, 8);
        C24750yX.A0G(c2tx, 9);
        this.A05 = fbUserSession;
        this.A01 = interfaceC17960lN;
        this.A00 = c125235ux;
        this.A03 = c2tx;
        this.A04 = new C125275v1();
        this.A02 = C273518x.A00(66011);
        final int i3 = super.A05;
        c125235ux.onMarkerStart(i, i3, j);
        if (lightweightQuickPerformanceLogger.isMarkerOn(i, i3, true) && ((C81033pY) c110185Ej.A06.A00.get()).A05 != -1) {
            ((C1CI) c110185Ej.A03.A00.get()).A06(new Runnable() { // from class: X.6lh
                public static final String __redex_internal_original_name = "TTSTHelper$addTTST$1";

                @Override // java.lang.Runnable
                public final void run() {
                    C110185Ej c110185Ej2 = c110185Ej;
                    int i4 = i;
                    int i5 = i3;
                    if (C110185Ej.A01(c110185Ej2, i4, i5)) {
                        return;
                    }
                    c110185Ej2.A07.add(Long.valueOf((i5 & KeyPairVersion.UINT32MAX) | (i4 << 32)));
                }
            });
        }
        this.A06 = ((FbUserSessionImpl) ((C19p) this.A02.A00.get()).A02()).A02;
    }

    private final void A00() {
        BWEManagerV2 bWEManager;
        FbImageEstimateSnapshot fbImageEstimateSnapshot;
        Long bandwidthEstimate;
        TasosInterface tasosInterface = TasosInterface.Companion._instance;
        if (tasosInterface == null || (bWEManager = tasosInterface.getBWEManager()) == null || (fbImageEstimateSnapshot = bWEManager.getFbImageEstimateSnapshot()) == null || (bandwidthEstimate = fbImageEstimateSnapshot.getBandwidthEstimate()) == null) {
            return;
        }
        BiZ("tasos_video_transport_bwe_bits_per_sec", bandwidthEstimate.longValue());
    }

    private final void A01() {
        C2TX c2tx = this.A03;
        Bia("navigation_module", c2tx.A02());
        Optional optionalA00 = c2tx.A00();
        Bia("navigation_endpoint", optionalA00.isPresent() ? optionalA00.get().toString() : XplatRemoteAsset.UNKNOWN);
    }

    private final void A02(Summary summary, String str, long j, long j2, long j3, boolean z, boolean z2) {
        if (A0K(C0RG.A0C)) {
            if (summary != null) {
                LDN.A01(summary, this.A08, AbstractC10760Rg.A0Z(str, "_cached_content"), super.A06, super.A05);
            }
            A0G(str, j, j2, j3, z2, z);
        }
    }

    private final void A03(Summary summary, String str, long j, boolean z) {
        if (A0K(C0RG.A0C)) {
            if (summary != null) {
                LDN.A00(summary, this.A08, AbstractC10760Rg.A0Z(str, "_network_content"), super.A06, super.A05);
            }
            A0E(j, str, z);
        }
    }

    @Override // p000X.C140016gu
    public void A0D() {
        List list = this.A04.A00;
        if (!list.isEmpty()) {
            C0VB.A01(list);
            A0I("ttrc_graphql_query_name", C18N.A1b(list, 0));
            list.clear();
        }
        A01();
        if (!this.A06.equals(ConstantsKt.CAMERA_ID_FRONT)) {
            Bib("processed_user_profile_switch", !r1.equals(((FbUserSessionImpl) C273418w.A05(this.A02)).A02));
        }
        MobileConfigUnsafeContext mobileConfigUnsafeContext = (MobileConfigUnsafeContext) C1CO.A03();
        if (mobileConfigUnsafeContext.Ac4(72341993887703150L)) {
            NEP.A00.A00(super.A06);
        }
        if (mobileConfigUnsafeContext.Ac4(72341993887768687L)) {
            A00();
        }
        int i = super.A06;
        super.A0D();
        this.A00.onMarkerEnd(i, super.A05, super.A01, super.A00, (short) 2);
    }

    @Override // p000X.C140016gu
    public synchronized void A0F(String str, long j) {
        if (A0J() && !AbstractC07660Bt.A03) {
            super.A0F(str, j);
        }
    }

    @Override // p000X.C140016gu
    public void A0H(String str, short s) {
        List list = this.A04.A00;
        if (!list.isEmpty()) {
            C0VB.A01(list);
            A0I("ttrc_graphql_query_name", (String[]) list.toArray(new String[0]));
            list.clear();
        }
        A01();
        if (!this.A06.equals(ConstantsKt.CAMERA_ID_FRONT)) {
            Bib("processed_user_profile_switch", !r1.equals(((FbUserSessionImpl) ((C19p) this.A02.A00.get()).A02()).A02));
        }
        MobileConfigUnsafeContext mobileConfigUnsafeContext = (MobileConfigUnsafeContext) C1CO.A03();
        if (mobileConfigUnsafeContext.Ac4(72341993887703150L)) {
            NEP.A00.A00(super.A06);
        }
        if (mobileConfigUnsafeContext.Ac4(72341993887768687L)) {
            A00();
        }
        int i = super.A06;
        super.A0H(str, s);
        this.A00.onMarkerEnd(i, super.A05, super.A01, super.A00, s);
    }

    @Override // p000X.C140016gu
    public void A0I(String str, String[] strArr) {
        super.A0I(str, strArr);
        if (strArr != null) {
            this.A00.onMarkerAnnotate(super.A06, super.A05, str, (String[]) AbstractC061004r.A0C(strArr).toArray(new String[0]));
        }
    }

    @Override // p000X.InterfaceC140006gt
    public synchronized void A7Q(String str, String str2, TimeUnit timeUnit, long j) {
        C24750yX.A0G(timeUnit, 2);
        A7P(str, timeUnit, j);
        C125275v1 c125275v1 = this.A04;
        if (str2 != null && str2.length() != 0) {
            c125275v1.A00.add(str2);
        }
    }

    @Override // p000X.InterfaceC140006gt
    public void AD2(GraphQLResult graphQLResult, String str) {
        C24750yX.A0G(str, 0);
        A02(((AbstractC1519679d) graphQLResult).A02, str, this.A01.now() - ((AbstractC1519679d) graphQLResult).A00, this.A07.now(), -1L, false, false);
    }

    @Override // p000X.InterfaceC140006gt
    public void AD3(Summary summary, String str) {
        C24750yX.A0G(str, 0);
        AD4(summary, str, this.A07.now(), false);
    }

    @Override // p000X.InterfaceC140006gt
    public void AD4(Summary summary, String str, long j, boolean z) {
        C24750yX.A0G(str, 0);
        A02(summary, str, summary.cachedResponseAge, j, -1L, false, z);
    }

    @Override // p000X.C140016gu, p000X.C4D5
    public void BiX(String str, double d) {
        super.BiX(str, d);
        this.A00.onMarkerAnnotate(super.A06, super.A05, str, d);
    }

    @Override // p000X.C140016gu, p000X.C4D5
    public void BiY(String str, int i) {
        super.BiY(str, i);
        if (str != null) {
            this.A00.onMarkerAnnotate(super.A06, super.A05, str, i);
        }
    }

    @Override // p000X.C140016gu, p000X.C4D5
    public void BiZ(String str, long j) {
        super.BiZ(str, j);
        if (str != null) {
            this.A00.onMarkerAnnotate(super.A06, super.A05, str, j);
        }
    }

    @Override // p000X.C140016gu, p000X.C4D5
    public void Bia(String str, String str2) {
        super.Bia(str, str2);
        if (str == null || str2 == null) {
            return;
        }
        this.A00.onMarkerAnnotate(super.A06, super.A05, str, str2);
    }

    @Override // p000X.C140016gu, p000X.C4D5
    public void Bib(String str, boolean z) {
        super.Bib(str, z);
        if (str != null) {
            this.A00.onMarkerAnnotate(super.A06, super.A05, str, z);
        }
    }

    @Override // p000X.C140016gu, p000X.C4D5
    public void Bim(String str, long j) {
        super.Bim(str, j);
        if (str != null) {
            this.A00.onMarkerPoint(super.A06, super.A05, str, null, j);
        }
    }

    @Override // p000X.C140016gu, p000X.C4D5
    public void Bin(String str, String str2) {
        super.Bin(str, str2);
        this.A00.onMarkerPoint(super.A06, super.A05, str, str2, this.A07.now());
    }

    @Override // p000X.InterfaceC140006gt
    public void BlD(GraphQLResult graphQLResult, String str) {
        C24750yX.A0G(str, 0);
        A03(((AbstractC1519679d) graphQLResult).A02, str, this.A07.now(), true);
    }

    @Override // p000X.InterfaceC140006gt
    public void BlE(Summary summary, String str, boolean z) {
        C24750yX.A0G(str, 0);
        A03(summary, str, this.A07.now(), z);
    }

    @Override // p000X.InterfaceC140006gt
    public void CiN(Summary summary, String str, long j, long j2, boolean z, boolean z2) {
        C24750yX.A0G(str, 0);
        if (z2 && summary != null) {
            LDN.A00(summary, this.A08, AbstractC10760Rg.A0Z(str, "_prefetched_content"), super.A06, super.A05);
        }
        A02(summary, str, j, this.A07.now(), j2, true, z);
    }

    @Override // p000X.C140016gu, p000X.C4D5
    public void markerPoint(String str) {
        super.markerPoint(str);
        if (str != null) {
            this.A00.onMarkerPoint(super.A06, super.A05, str, null, this.A07.now());
        }
    }
}
