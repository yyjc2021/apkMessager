package p000X;

import com.facebook.graphql.query.GraphQlQueryParamSet;
import com.google.common.util.concurrent.SettableFuture;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import java.util.concurrent.ScheduledExecutorService;
import redex.C$StoreFenceHelper;

/* loaded from: classes7.dex */
public final class GKK {
    public final GIO A00;
    public final GPZ A01;
    public final HML A02;
    public final C19870op A03;
    public final C19050nQ A04;
    public final ScheduledExecutorService A05;
    public final boolean A06;

    public /* synthetic */ GKK(GIO gio, GPZ gpz, HML hml, C19870op c19870op, C19050nQ c19050nQ, ScheduledExecutorService scheduledExecutorService, int i) {
        if ((i & 16) != 0) {
            gio = new GIO();
            gio.A00 = 250;
            gio.A01 = 5;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        }
        if ((i & 32) != 0) {
            Set set = GPZ.A02;
            boolean zA1Z = AbstractC22357AkI.A1Z(set);
            gpz = new GPZ();
            gpz.A01 = zA1Z;
            gpz.A00 = set;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        }
        boolean zA1N = AnonymousClass001.A1N(i & 128);
        C24750yX.A0G(scheduledExecutorService, 1);
        AbstractC22363AkO.A1V(c19870op, hml, c19050nQ, gio, gpz);
        this.A05 = scheduledExecutorService;
        this.A03 = c19870op;
        this.A02 = hml;
        this.A04 = c19050nQ;
        this.A00 = gio;
        this.A01 = gpz;
        this.A06 = zA1N;
    }

    public static final void A00(InterfaceC36332HOh interfaceC36332HOh, GKK gkk, String str, List list) {
        AnonymousClass416 anonymousClass416BKB = gkk.A02.BKB(str);
        ScheduledExecutorService scheduledExecutorService = gkk.A05;
        anonymousClass416BKB.A03(new C49906O3o(new HK9(interfaceC36332HOh, gkk, list, str, 1), 1), scheduledExecutorService).A0B(new H73(interfaceC36332HOh, gkk, str, list), scheduledExecutorService);
    }

    public final void A01(InterfaceC36332HOh interfaceC36332HOh) {
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        C19870op c19870op = this.A03;
        EZI ezi = new EZI(73);
        ezi.A0A("app_scoped_device_id", c19870op.A01);
        GraphQlQueryParamSet graphQlQueryParamSetA0U = AbstractC93734aB.A0U();
        graphQlQueryParamSetA0U.A01(ezi, "input");
        C99824lL c99824lLA02 = C99824lL.A02(graphQlQueryParamSetA0U, new C84803wu(C261313x.class, "AppAttestationAndroidGooglePlayIntegrityAttestationChallengeCreate", null, "input", "fbandroid", 1914762815, 384, 3306521706L, 3306521706L, false, true));
        C24750yX.A0F(c99824lLA02);
        final SettableFuture settableFutureA0f = C18N.A0f();
        c19870op.A00.ASb(new C271417x(settableFutureA0f, 0), new InterfaceC162207iM() { // from class: X.0ou
            @Override // p000X.InterfaceC162207iM
            public final void BUf(InterfaceC50532OXf interfaceC50532OXf) {
                InterfaceC17030jW interfaceC17030jW;
                InterfaceC17050jY interfaceC17050jYBPF;
                InterfaceC23560vM interfaceC23560vMA9Z;
                String strAeK;
                if (interfaceC50532OXf == null || (interfaceC17030jW = (InterfaceC17030jW) interfaceC50532OXf.BAr()) == null || (interfaceC17050jYBPF = interfaceC17030jW.BPF()) == null || (interfaceC23560vMA9Z = interfaceC17050jYBPF.A9Z()) == null || (strAeK = interfaceC23560vMA9Z.AeK()) == null) {
                    settableFutureA0f.setException(AnonymousClass001.A0P("Server returned null challenge nonce"));
                } else {
                    settableFutureA0f.set(strAeK);
                }
            }
        }, c99824lLA02);
        C1E6.A0E(new EGA(0, arrayListA0t, this, interfaceC36332HOh), settableFutureA0f, this.A05);
    }
}
