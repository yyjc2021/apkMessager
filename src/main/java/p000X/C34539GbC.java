package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableSet;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.concurrent.ExecutorService;
import redex.C$StoreFenceHelper;

/* renamed from: X.GbC, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C34539GbC implements InterfaceC44411KwF {

    /* renamed from: $t */
    public final int f1806$t;
    public final Object A00;

    public C34539GbC(Object obj, int i) {
        this.f1806$t = i;
        this.A00 = obj;
    }

    /* JADX WARN: Finally extract failed */
    @Override // p000X.InterfaceC44411KwF
    public void CNa(String str) {
        String str2;
        switch (this.f1806$t) {
            case 0:
                C24750yX.A0G(str, 0);
                C8L0 c8l0 = ((C33871FxL) this.A00).A00.A00;
                if (c8l0 != null) {
                    c8l0.A0E = str;
                    for (AbstractC35280GpN abstractC35280GpN : c8l0.A0G) {
                        if (!C24750yX.areEqual(abstractC35280GpN.A06, str)) {
                            abstractC35280GpN.A06 = str;
                            if (abstractC35280GpN.A05.isEmpty()) {
                                C4GG c4ggA0e = C18N.A0e(abstractC35280GpN.A05);
                                while (c4ggA0e.hasNext()) {
                                    ((GJ4) c4ggA0e.next()).A03 = null;
                                }
                                F37 f37 = (F37) abstractC35280GpN;
                                Context context = f37.A00;
                                C4MP c4mp = (C4MP) C273318u.A05(context, 732);
                                ImmutableList.Builder builderA0x = AbstractC93734aB.A0x();
                                C273318u.A05(context, 164279);
                                ImmutableList.m410of();
                                ImmutableList immutableListM411of = ImmutableList.m411of((Object) ECH.A0i(f37.A03).A17);
                                C2N6.A07(immutableListM411of, "excludedUserIds");
                                C32983Fgg c32983Fgg = new C32983Fgg();
                                c32983Fgg.A02 = true;
                                c32983Fgg.A03 = true;
                                c32983Fgg.A04 = true;
                                c32983Fgg.A05 = true;
                                C2N6.A07(immutableListM411of, "excludedUserIds");
                                c32983Fgg.A01 = immutableListM411of;
                                c32983Fgg.A00 = 45;
                                c32983Fgg.A06 = true;
                                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                FbUserSession fbUserSession = f37.A01;
                                C35318Gq0 c35318Gq0 = new C35318Gq0();
                                c35318Gq0.A05 = new C30239EEm();
                                c35318Gq0.A00 = fbUserSession;
                                c35318Gq0.A04 = c32983Fgg;
                                c35318Gq0.A07 = (ExecutorService) AbstractC272018e.A07(context, 16419);
                                AbstractC272018e.A07(context, 99280);
                                c35318Gq0.A02 = new GB3(fbUserSession, context);
                                C1F6 c1f6A17 = ECF.A17();
                                c1f6A17.A08(C51b.A07);
                                if (!c32983Fgg.A02) {
                                    c1f6A17.A08(C51b.A0F);
                                }
                                if (!c32983Fgg.A04) {
                                    c1f6A17.A08(C51b.A0R);
                                }
                                if (!c32983Fgg.A05) {
                                    c1f6A17.A08(C51b.A0U);
                                }
                                boolean z = c32983Fgg.A06;
                                ImmutableSet immutableSetBuild = c1f6A17.build();
                                ImmutableSet immutableSet = GK7.A03;
                                if (z) {
                                    C24750yX.A0G(immutableSetBuild, 0);
                                    str2 = "DOUBLE_SERVER_QUERY_PRIMARY";
                                } else {
                                    C24750yX.A0G(immutableSetBuild, 0);
                                    str2 = "SINGLE_SERVER_QUERY";
                                }
                                GK7 gk7 = new GK7(immutableSetBuild, str2);
                                c35318Gq0.A03 = gk7;
                                c35318Gq0.A01 = C271818c.A00(99218);
                                StringBuilder sbA0k = AnonymousClass001.A0k();
                                sbA0k.append("SearchBlendedServerDataSource(");
                                c35318Gq0.A06 = AnonymousClass001.A0a(gk7, sbA0k);
                                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                C24750yX.A0G(fbUserSession, 0);
                                C35319Gq1 c35319Gq1 = new C35319Gq1(c35318Gq0, new F3S(fbUserSession, 0));
                                AbstractC272018e.A0F(c4mp);
                                try {
                                    GJ4 gj4 = new GJ4();
                                    gj4.A00 = fbUserSession;
                                    gj4.A04 = c35319Gq1;
                                    gj4.A02 = AbstractC165607oQ.A0J();
                                    gj4.A01 = ECF.A0X();
                                    gj4.A05 = C18N.A0c();
                                    c35319Gq1.A5S(new C35311Gpt(gj4, 2));
                                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                    AbstractC272018e.A0D();
                                    ImmutableList immutableListA0r = AbstractC22358AkJ.A0r(builderA0x, gj4);
                                    abstractC35280GpN.A05 = immutableListA0r;
                                    C4GG c4ggA0e2 = C18N.A0e(immutableListA0r);
                                    while (c4ggA0e2.hasNext()) {
                                        GJ4 gj42 = (GJ4) c4ggA0e2.next();
                                        gj42.A03 = new C34028G0v(abstractC35280GpN, gj42);
                                    }
                                } catch (Throwable th) {
                                    AbstractC272018e.A0D();
                                    throw th;
                                }
                            }
                            C4GG c4ggA0e3 = C18N.A0e(abstractC35280GpN.A05);
                            while (c4ggA0e3.hasNext()) {
                                GJ4 gj43 = (GJ4) c4ggA0e3.next();
                                ListenableFuture listenableFuture = gj43.A06;
                                if (listenableFuture != null) {
                                    listenableFuture.cancel(true);
                                }
                                GJ4.A01(gj43, false);
                                GJ4.A01(gj43, true);
                                ListenableFuture listenableFutureA0k = ECG.A0k(ECH.A0p(gj43.A01), new HGF(str, gj43, 1));
                                gj43.A06 = listenableFutureA0k;
                                C273418w.A0J(gj43.A02, new EDM(gj43), listenableFutureA0k);
                            }
                            abstractC35280GpN.ClA();
                            AbstractC35280GpN.A00(abstractC35280GpN);
                        }
                    }
                    C8L0.A01(c8l0);
                    return;
                }
                return;
            case 1:
                ((EW4) this.A00).A1Y(str);
                return;
            default:
                C45150LTe c45150LTe = (C45150LTe) this.A00;
                c45150LTe.A0F = str;
                C45150LTe.A02(c45150LTe);
                C45150LTe.A05(c45150LTe);
                return;
        }
    }

    @Override // p000X.InterfaceC44411KwF
    public boolean onQueryTextSubmit(String str) {
        switch (this.f1806$t) {
            case 0:
                C31984Ewo.A05(((C33871FxL) this.A00).A00);
                return false;
            case 1:
                return ((EW4) this.A00).A1Y(str);
            default:
                return true;
        }
    }
}
