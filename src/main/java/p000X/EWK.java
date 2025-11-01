package p000X;

import android.content.Context;
import android.content.res.Resources;
import android.os.Bundle;
import android.os.Looper;
import android.view.View;
import androidx.lifecycle.Lifecycle;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.ComponentTree;
import com.facebook.litho.LithoView;
import com.facebook.messaging.contactstab.intf.FriendsSubTabTag;
import com.facebook.messaging.highlightstab.loader.HighlightsTabFeedLoaderState;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.google.common.collect.ImmutableList;
import java.util.BitSet;
import java.util.Map;

/* loaded from: classes7.dex */
public abstract class EWK extends C62082rd implements InterfaceC89534Fq {
    public static final String __redex_internal_original_name = "AbstractFriendsSubTabFragment";

    public FriendsSubTabTag A1X() {
        if (!(this instanceof EE4)) {
            return ((F0B) this).A0a;
        }
        Bundle bundle = this.mArguments;
        if (bundle != null) {
            return (FriendsSubTabTag) bundle.getSerializable("friends_sub_tab_tag");
        }
        AnonymousClass066.A00(bundle);
        throw C0RU.createAndThrow();
    }

    public void A1Y() {
        Resources resourcesA09;
        if (this instanceof F0B) {
            F0B f0b = (F0B) this;
            C43961wV c43961wV = f0b.A0H;
            if (c43961wV != null) {
                View viewA01 = c43961wV.A01();
                C24750yX.A0C(viewA01);
                LithoView lithoView = (LithoView) viewA01;
                C41681s6 c41681s6 = lithoView.A0A;
                C93934aX c93934aXA0X = AbstractC22355AkG.A0X(c41681s6, false);
                c93934aXA0X.A2S(2132030046);
                c93934aXA0X.A2P();
                c93934aXA0X.A2T(f0b.A0E);
                GwU.A01(c41681s6, lithoView, c93934aXA0X, f0b, 11);
            }
            F0B.A02(f0b);
            C43961wV c43961wV2 = f0b.A0G;
            if (c43961wV2 == null || !f0b.A0Q) {
                return;
            }
            String string = null;
            LithoView lithoView2 = (LithoView) c43961wV2.A01();
            f0b.A06 = lithoView2;
            C41681s6 c41681s62 = lithoView2 != null ? lithoView2.A0A : null;
            C480129k c480129kA05 = C29h.A05(c41681s62);
            FbUserSession fbUserSession = f0b.A01;
            if (fbUserSession == null) {
                C18N.A1A();
                throw C0RU.createAndThrow();
            }
            c480129kA05.A2P(fbUserSession);
            AbstractC22353AkE.A1G(c480129kA05, f0b.A0E);
            MigColorScheme migColorScheme = f0b.A0E;
            C24750yX.A0G(migColorScheme, 0);
            AbstractC22356AkH.A1I(c480129kA05, migColorScheme);
            if (c41681s62 != null && (resourcesA09 = AbstractC165607oQ.A09(c41681s62)) != null) {
                string = resourcesA09.getString(2132032672);
            }
            c480129kA05.A01.A0A = string;
            c480129kA05.A0s(f0b.A0H == null ? 0.0f : AbstractC22353AkE.A00());
            c480129kA05.A2Q(new C35287GpU(f0b, 2));
            C29h c29hA2N = c480129kA05.A2N();
            LithoView lithoView3 = f0b.A06;
            if (lithoView3 != null) {
                ComponentTree componentTree = lithoView3.A00;
                if (componentTree == null) {
                    ECI.A1N(c29hA2N, c41681s62, lithoView3);
                } else {
                    componentTree.A0L(c29hA2N);
                }
            }
        }
    }

    public void A1Z(int i) {
        if (this instanceof EE4) {
            ((EE4) this).A00 = i;
        }
    }

    public void A1a(final C0X0 c0x0, final FbUserSession fbUserSession, final C61632qs c61632qs, final EJ3 ej3, final C50932Nd c50932Nd, final C44811xz c44811xz, final C22485AmP c22485AmP, final EDp eDp, final EnumC32435FKc enumC32435FKc, final EDW edw, final BRW brw, final HighlightsTabFeedLoaderState highlightsTabFeedLoaderState, final C22487AmR c22487AmR, final EAE eae, final EAG eag, final C23916BQt c23916BQt, final InterfaceC36406HRg interfaceC36406HRg, final EE0 ee0, final C31766EsG c31766EsG, final MigColorScheme migColorScheme, final InterfaceC36356HPh interfaceC36356HPh, final InterfaceC36356HPh interfaceC36356HPh2, final ImmutableList immutableList, final ImmutableList immutableList2, final Map map, final int i, final int i2) {
        if (this instanceof EE4) {
            final EE4 ee4 = (EE4) this;
            if (ee4.A02 == null) {
                ee4.A08 = true;
                return;
            }
            ee4.A08 = false;
            Runnable runnable = new Runnable() { // from class: X.EJ4
                public static final String __redex_internal_original_name = "FriendsSubTabFragment$$ExternalSyntheticLambda0";

                @Override // java.lang.Runnable
                public final void run() {
                    EE4 ee42 = ee4;
                    C22487AmR c22487AmR2 = c22487AmR;
                    EAE eae2 = eae;
                    int i3 = i;
                    C31766EsG c31766EsG2 = c31766EsG;
                    InterfaceC36406HRg interfaceC36406HRg2 = interfaceC36406HRg;
                    ImmutableList immutableList3 = immutableList;
                    EE0 ee02 = ee0;
                    EnumC32435FKc enumC32435FKc2 = enumC32435FKc;
                    EDW edw2 = edw;
                    HighlightsTabFeedLoaderState highlightsTabFeedLoaderState2 = highlightsTabFeedLoaderState;
                    C61632qs c61632qs2 = c61632qs;
                    EDp eDp2 = eDp;
                    C44811xz c44811xz2 = c44811xz;
                    MigColorScheme migColorScheme2 = migColorScheme;
                    int i4 = i2;
                    Map map2 = map;
                    EJ3 ej32 = ej3;
                    BRW brw2 = brw;
                    C22485AmP c22485AmP2 = c22485AmP;
                    InterfaceC36356HPh interfaceC36356HPh3 = interfaceC36356HPh;
                    InterfaceC36356HPh interfaceC36356HPh4 = interfaceC36356HPh2;
                    C23916BQt c23916BQt2 = c23916BQt;
                    EAG eag2 = eag;
                    FbUserSession fbUserSession2 = fbUserSession;
                    C0X0 c0x02 = c0x0;
                    ImmutableList immutableList4 = immutableList2;
                    C50932Nd c50932Nd2 = c50932Nd;
                    if (ee42.getLifecycle().getCurrentState() != Lifecycle.State.DESTROYED) {
                        EEC eec = ee42.A02;
                        if (eec == null) {
                            ee42.A08 = true;
                            return;
                        }
                        int iA01 = (eec.A05.get(eec.A00) == FriendsSubTabTag.A06 && edw2 == EDW.A02) ? ((C22489AmT) eec.A09.get()).A01(i3) : 1;
                        C44101wk c44101wk = eec.A03;
                        EJ6 ej6 = new EJ6(c44101wk, new EJ5());
                        ImmutableList immutableList5 = eec.A05;
                        EJ5 ej5 = ej6.A01;
                        ej5.A0Y = immutableList5;
                        BitSet bitSet = ej6.A02;
                        bitSet.set(30);
                        AbstractC22353AkE.A1G(ej6, migColorScheme2);
                        ej5.A0M = c22487AmR2;
                        bitSet.set(17);
                        ej5.A0S = c31766EsG2;
                        bitSet.set(15);
                        ej5.A0Q = interfaceC36406HRg2;
                        bitSet.set(13);
                        ej5.A0V = interfaceC36356HPh4;
                        ej5.A0W = immutableList3;
                        bitSet.set(0);
                        ej5.A0R = ee02;
                        bitSet.set(14);
                        ej5.A0I = enumC32435FKc2;
                        bitSet.set(2);
                        ej5.A0J = edw2;
                        bitSet.set(19);
                        ej5.A0L = highlightsTabFeedLoaderState2;
                        bitSet.set(11);
                        ej5.A09 = c61632qs2;
                        bitSet.set(4);
                        ej5.A08 = fbUserSession2;
                        bitSet.set(5);
                        C0M4 c0m4 = eec.A09;
                        c0m4.get();
                        Context context = c44101wk.A0C;
                        C24750yX.A0G(context, 0);
                        context.getResources();
                        ej5.A03 = 6;
                        bitSet.set(31);
                        ej5.A01 = i3;
                        bitSet.set(28);
                        ej5.A00 = i4;
                        bitSet.set(6);
                        ej5.A0Z = map2;
                        bitSet.set(21);
                        ej5.A0N = eae2;
                        bitSet.set(18);
                        ej5.A0E = c44811xz2;
                        bitSet.set(12);
                        ej5.A0T = migColorScheme2;
                        bitSet.set(3);
                        ej5.A02 = 0;
                        bitSet.set(29);
                        C52082Sn c52082Sn = eec.A0A;
                        ej5.A0A = c52082Sn;
                        bitSet.set(24);
                        c0m4.get();
                        C59F c59f = new C59F();
                        c59f.A01 = iA01;
                        c59f.A02 = 1;
                        c59f.A08 = new C2SY(new C44241wy(null, null, null, EnumC44251wz.A03, null, null, 2.0f, 0, 0, 0, false, false, false, false, false), null, null, false, false);
                        ej5.A0B = c59f.ACS();
                        bitSet.set(25);
                        ej5.A07 = eec.A02;
                        bitSet.set(20);
                        ej5.A0H = eDp2;
                        bitSet.set(1);
                        ej5.A0F = new C22648ApA(eec);
                        bitSet.set(26);
                        ej5.A0C = ej32;
                        bitSet.set(32);
                        ej5.A0K = brw2;
                        bitSet.set(9);
                        ej5.A0G = c22485AmP2;
                        bitSet.set(8);
                        ej5.A0U = interfaceC36356HPh3;
                        ej5.A0P = c23916BQt2;
                        bitSet.set(23);
                        ej5.A0O = eag2;
                        bitSet.set(22);
                        ej5.A06 = eec.A06;
                        bitSet.set(27);
                        ej5.A04 = c0x02;
                        bitSet.set(7);
                        ej5.A0X = immutableList4;
                        bitSet.set(10);
                        ej5.A0D = c50932Nd2;
                        ej5.A05 = eec.A01;
                        bitSet.set(16);
                        int i5 = eec.A00;
                        if (i5 >= 0) {
                            ej5.A02 = i5;
                            bitSet.set(29);
                        }
                        if (Looper.getMainLooper().getThread() != Thread.currentThread()) {
                            C18N.A0I(eec.A07).softReport("FriendsTabContentLithoView", new IllegalAccessException("View is accessed by non-main thread"));
                        }
                        AbstractC165627oS.A1F(ej6, bitSet, ej6.A03, 33);
                        eec.A11(ej5);
                        C45251ym c45251ym = ((C873844v) c52082Sn).A01;
                        if (c45251ym == null || !c45251ym.A0E) {
                            return;
                        }
                        c52082Sn.A03();
                    }
                }
            };
            if (AbstractC42311tU.A01()) {
                runnable.run();
                return;
            } else {
                ee4.A02.post(runnable);
                return;
            }
        }
        AbstractC93764aE.A0k(1, eae, c31766EsG, interfaceC36406HRg);
        C24750yX.A0G(ee0, 6);
        AbstractC22362AkN.A1U(enumC32435FKc, edw, highlightsTabFeedLoaderState);
        C24750yX.A0G(c61632qs, 10);
        AbstractC22357AkI.A1Q(c44811xz, 12, migColorScheme);
        C24750yX.A0G(map, 15);
        C24750yX.A0G(brw, 17);
        C24750yX.A0G(c22485AmP, 18);
        C24750yX.A0G(c23916BQt, 21);
        C24750yX.A0G(eag, 22);
        C24750yX.A0G(fbUserSession, 23);
        C24750yX.A0G(immutableList2, 25);
        C24750yX.A0G(c50932Nd, 26);
        A1Y();
    }

    public void A1b(C30209EDd c30209EDd) {
        if (this instanceof EE4) {
            ((EE4) this).A03 = c30209EDd;
        }
    }

    public void A1c(InterfaceC36282HMi interfaceC36282HMi) {
        if (this instanceof EE4) {
            ((EE4) this).A04 = interfaceC36282HMi;
        } else {
            ((F0B) this).A09 = interfaceC36282HMi;
        }
    }

    public void A1d(ImmutableList immutableList) {
        if (this instanceof EE4) {
            ((EE4) this).A05 = immutableList;
        }
    }

    public boolean A1e() {
        if (this instanceof EE4) {
            return ((EE4) this).A06;
        }
        return false;
    }

    @Override // p000X.InterfaceC89534Fq
    public void CuF() {
        if (this instanceof EE4) {
            EEC eec = ((EE4) this).A02;
            AnonymousClass066.A00(eec);
            if (eec.A05.size() <= 0 || C18N.A0p(eec.A05) != FriendsSubTabTag.A04) {
                eec.A0A.A05(0, true);
            } else {
                ((C22G) eec.A08.get()).A00(eec.A06, true);
            }
        }
    }
}
