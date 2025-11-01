package p000X;

import android.net.Uri;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleObserver;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.ComponentTree;
import com.facebook.litho.LithoView;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.mig.scheme.schemes.LightColorScheme;
import com.facebook.resources.p103ui.FbFrameLayout;
import com.facebook.resources.p103ui.FbImageButton;
import com.facebook.stickers.keyboardls.recenttab.plugins.core.tabs.RecentTabImplementation;
import com.facebook.stickers.keyboardls.stickergrid.StickerGridView;
import com.facebook.stickers.keyboardls.stickerpacktab.plugins.core.tabs.StickerPackTabsImplementation;
import com.facebook.systrace.Systrace;
import com.facebook.widget.CustomViewPager;
import com.facebook.xapp.messaging.capability.vector.Capabilities;
import com.google.common.base.Objects;
import com.google.common.collect.ImmutableList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;
import redex.C$StoreFenceHelper;

/* loaded from: classes11.dex */
public final class SIQ extends AbstractC39182Ii6 implements LifecycleObserver {
    public int A00;
    public C0X0 A01;
    public LifecycleOwner A02;
    public InterfaceC12370Yv A03;
    public C4EB A04;
    public C4EB A05;
    public C49Y A06;
    public C0M4 A07;
    public C0M4 A08;
    public C0M4 A09;
    public C0M4 A0A;
    public C0M4 A0B;
    public C0M4 A0C;
    public C0M4 A0D;
    public C0M4 A0E;
    public C0M4 A0F;
    public C57162hE A0G;
    public LithoView A0H;
    public LithoView A0I;
    public ThreadKey A0J;
    public MigColorScheme A0K;
    public FbFrameLayout A0L;
    public FbImageButton A0M;
    public InterfaceC165107nL A0N;
    public InterfaceC44465Kx7 A0O;
    public U8M A0P;
    public C58979Tg7 A0Q;
    public C57239SjR A0R;
    public InterfaceC44608KzS A0S;
    public CustomViewPager A0T;
    public Capabilities A0U;
    public ImmutableList A0V;
    public String A0W;
    public List A0X;
    public List A0Y;
    public Map A0Z;

    /* JADX WARN: Multi-variable type inference failed */
    public static AbstractC57340Slf A00(SIQ siq, int i) {
        ImmutableList immutableList = siq.A0V;
        if (immutableList == null || i >= immutableList.size() || i < 0) {
            return null;
        }
        return (AbstractC57340Slf) siq.A0V.get(i);
    }

    public static Integer A01(String str) {
        return "avatar_tab_id".equals(str) ? C0RG.A02 : "recent_tab_id".equals(str) ? C0RG.A0u : "search_tab_id".equals(str) ? C0RG.A15 : "selfie_tab_id".equals(str) ? C0RG.A1G : C0RG.A1O;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static String A05(SIQ siq) {
        int iA0A;
        Map map = siq.A0Z;
        if (!map.containsKey("search_tab_id") || (iA0A = AbstractC50866Og1.A0A("search_tab_id", map)) < 0 || iA0A >= siq.A0V.size()) {
            return null;
        }
        return ((AbstractC57340Slf) siq.A0V.get(iA0A)).A02();
    }

    public static void A08(FbUserSession fbUserSession, SIQ siq) {
        if (siq.A0X.isEmpty()) {
            return;
        }
        BZY bzyA05 = C25498Bxa.A05(siq.A0I.A0A);
        bzyA05.A2Q(siq.A0X);
        int i = siq.A00;
        C25498Bxa c25498Bxa = bzyA05.A01;
        c25498Bxa.A00 = i;
        bzyA05.A2P(siq.A0K);
        bzyA05.A0M();
        c25498Bxa.A04 = EnumC120715ma.A03;
        c25498Bxa.A05 = new DSV(fbUserSession, siq, 3);
        bzyA05.A1m(siq.A0G);
        C25498Bxa c25498BxaA2N = bzyA05.A2N();
        LithoView lithoView = siq.A0I;
        AnonymousClass209 anonymousClass209A01 = ComponentTree.A01(c25498BxaA2N, lithoView.A0A);
        C07550Bi c07550BiA00 = AnonymousClass051.A00(AnonymousClass050.defaultInstance);
        c07550BiA00.A0F = false;
        anonymousClass209A01.A08 = c07550BiA00.A00();
        lithoView.A12(anonymousClass209A01.A00());
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void A09(FbUserSession fbUserSession, SIQ siq) {
        ThreadKey threadKey;
        ImmutableList.Builder builder = new ImmutableList.Builder();
        Iterator it = siq.A0Y.iterator();
        while (it.hasNext()) {
            C4GG it2 = ((C58434TFg) it.next()).A01.iterator();
            while (it2.hasNext()) {
                AbstractC57340Slf abstractC57340Slf = (AbstractC57340Slf) it2.next();
                Capabilities capabilities = siq.A0U;
                if (capabilities != null && (threadKey = siq.A0J) != null && abstractC57340Slf.A0A(fbUserSession, threadKey, capabilities) && siq.A0P.C5e(abstractC57340Slf.A0E())) {
                    builder.add((Object) abstractC57340Slf);
                }
            }
        }
        ImmutableList immutableListBuild = builder.build();
        if (immutableListBuild.size() == siq.A0V.size()) {
            for (int i = 0; i < immutableListBuild.size(); i++) {
                if (((AbstractC57340Slf) immutableListBuild.get(i)).A0E().equals(((AbstractC57340Slf) siq.A0V.get(i)).A0E())) {
                }
            }
            return;
        }
        siq.A0V = immutableListBuild;
        ((C37628Hu1) ECG.A0t(siq.A0F)).A0J(siq.A0V);
        ImmutableList.Builder builder2 = ImmutableList.builder();
        ImmutableList immutableList = siq.A0V;
        if (immutableList != null) {
            C4GG it3 = immutableList.iterator();
            while (it3.hasNext()) {
                AbstractC57340Slf abstractC57340Slf2 = (AbstractC57340Slf) it3.next();
                Uri uriA01 = abstractC57340Slf2.A01();
                if (uriA01 != null) {
                    String string = uriA01.toString();
                    String strA0F = abstractC57340Slf2.A0F();
                    C24750yX.A0I(string, strA0F);
                    CYB cyb = new CYB();
                    cyb.A00 = strA0F;
                    cyb.A01 = string;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    DSY dsy = new DSY();
                    dsy.A00 = cyb;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    builder2.add((Object) dsy);
                } else {
                    AbstractC26538CfM.A00(abstractC57340Slf2.A0D() != null ? abstractC57340Slf2.A0D() : EnumC34131dQ.A34, builder2, abstractC57340Slf2.A0F());
                }
            }
        }
        siq.A0X = C1C4.A01(builder2);
        A08(fbUserSession, siq);
        A0C(fbUserSession, siq, siq.A00, true, true);
        C4GG it4 = siq.A0V.iterator();
        while (it4.hasNext()) {
            ((AbstractC57340Slf) it4.next()).A0K(fbUserSession, siq.A0K);
        }
        Map map = siq.A0Z;
        map.clear();
        for (int i2 = 0; i2 < siq.A0V.size(); i2++) {
            C18N.A1N(((AbstractC57340Slf) siq.A0V.get(i2)).A0E(), map, i2);
        }
        C4GG it5 = siq.A0V.iterator();
        while (it5.hasNext()) {
            AbstractC57340Slf abstractC57340Slf3 = (AbstractC57340Slf) it5.next();
            abstractC57340Slf3.A07(siq.A0J);
            abstractC57340Slf3.A08(siq.A0U);
            LifecycleOwner lifecycleOwner = siq.A02;
            if (lifecycleOwner != null) {
                abstractC57340Slf3.A0I(lifecycleOwner);
            }
            C0X0 c0x0 = siq.A01;
            if (c0x0 != null) {
                abstractC57340Slf3.A0H(c0x0);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x001a  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0040  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void A0A(FbUserSession fbUserSession, SIQ siq) {
        boolean z;
        StickerGridView stickerGridView = (StickerGridView) siq.A0T.findViewWithTag("recent_tab_id");
        if (stickerGridView != null) {
            Capabilities capabilities = siq.A0U;
            if (capabilities != null) {
                z = capabilities.A00(149) ? false : true;
            }
            ImmutableList immutableListA06 = ((C139266fc) C1C7.A04(fbUserSession, 66663)).A06(z, true);
            if (immutableListA06 != null) {
                if (siq.A0U != null) {
                    if (((C146606sq) siq.A09.get()).A05(siq.A0J, siq.A0U)) {
                        if (C18N.A1X(C146606sq.A00((C146606sq) siq.A09.get()), 36319566308064708L)) {
                            stickerGridView.A0h(immutableListA06, C0RG.A01);
                            return;
                        }
                    }
                }
                C37489Hrk c37489Hrk = stickerGridView.A05;
                if (c37489Hrk == null) {
                    throw AnonymousClass001.A0O();
                }
                ImmutableList immutableListA00 = StickerGridView.A00(immutableListA06, (Integer) null);
                KT5 kt5 = new KT5(stickerGridView);
                c37489Hrk.A0I = null;
                ((AbstractC56454S8e) c37489Hrk).A00.A00(kt5, immutableListA00);
            }
        }
    }

    public static void A0B(FbUserSession fbUserSession, SIQ siq, int i) {
        C58434TFg c58434TFgA00;
        long j;
        for (int i2 = 0; i2 < siq.A0Y.size(); i2++) {
            if (((C58434TFg) siq.A0Y.get(i2)).A00 == i) {
                C58573TUz c58573TUz = siq.A0R.A00.A00;
                AtomicInteger atomicIntegerA15 = C18N.A15();
                C1YE c1ye = c58573TUz.A04;
                c1ye.A05("stickers.keyboardls.tabs.StickerTabsInterfaceSpec", "updateStickerTabSectionInfo");
                if (i == 3) {
                    try {
                        if (C58573TUz.A04(c58573TUz)) {
                            atomicIntegerA15.getAndIncrement();
                            c1ye.A04("stickers.keyboardls.recenttab.core.tabs.RecentTabImplementation", "updateStickerTabSectionInfo");
                            try {
                                try {
                                    RecentTabImplementation recentTabImplementation = c58573TUz.A09;
                                    InterfaceC44608KzS interfaceC44608KzS = c58573TUz.A08;
                                    c58434TFgA00 = RecentTabImplementation.A00(c58573TUz.A01, c58573TUz.A02, interfaceC44608KzS, recentTabImplementation);
                                    j = c1ye.A00;
                                    if (Systrace.A0F(j)) {
                                        C0CT.A00(j, 820237276);
                                    }
                                    c1ye.A00();
                                    siq.A0Y.set(i2, c58434TFgA00);
                                } catch (Exception e) {
                                    throw e;
                                }
                            } finally {
                            }
                        }
                    } finally {
                        c1ye.A00();
                    }
                } else if (C58573TUz.A06(c58573TUz)) {
                    atomicIntegerA15.getAndIncrement();
                    c1ye.A04("stickers.keyboardls.stickerpacktab.core.tabs.StickerPackTabsImplementation", "updateStickerTabSectionInfo");
                    StickerPackTabsImplementation stickerPackTabsImplementation = c58573TUz.A0A;
                    c58434TFgA00 = StickerPackTabsImplementation.A00(c58573TUz.A01, c58573TUz.A02, c58573TUz.A08, stickerPackTabsImplementation);
                    j = c1ye.A00;
                    if (Systrace.A0F(j)) {
                        C0CT.A00(j, 820237276);
                    }
                    c1ye.A00();
                    siq.A0Y.set(i2, c58434TFgA00);
                }
            }
        }
        A09(fbUserSession, siq);
    }

    public static void A0C(FbUserSession fbUserSession, SIQ siq, int i, boolean z, boolean z2) {
        AbstractC57340Slf abstractC57340SlfA00;
        ComponentTree componentTree;
        if ((z2 || i != siq.A00) && (abstractC57340SlfA00 = A00(siq, i)) != null) {
            AbstractC57340Slf abstractC57340SlfA002 = A00(siq, siq.A00);
            if (abstractC57340SlfA002 != null) {
                abstractC57340SlfA002.A0G();
            }
            C209329xN c209329xN = (C209329xN) siq.A07.get();
            Integer numA01 = A01(abstractC57340SlfA00.A0E());
            C24750yX.A0G(numA01, 0);
            Integer num = c209329xN.A00;
            if (num != numA01) {
                c209329xN.A01 = num;
                c209329xN.A00 = numA01;
            }
            siq.A00 = i;
            siq.A0T.A0S(i, false);
            abstractC57340SlfA00.A0J(fbUserSession);
            if (!z || (componentTree = siq.A0I.A00) == null) {
                return;
            }
            C25498Bxa.A06(componentTree.A0V, siq.A0G, i);
        }
    }

    public static void A0D(FbUserSession fbUserSession, SIQ siq, String str) {
        Map map = siq.A0Z;
        A0C(fbUserSession, siq, map.containsKey(str) ? AbstractC50866Og1.A0A(str, map) : 0, true, false);
    }

    public static void A0E(SIQ siq) {
        LithoView lithoView = siq.A0H;
        C93934aX c93934aXA05 = C93914aV.A05(lithoView.A0A);
        c93934aXA05.A2c(false);
        c93934aXA05.A2T(siq.A0K);
        c93934aXA05.A2X(siq.getContext().getResources().getString(2132033525));
        c93934aXA05.A2Q();
        c93934aXA05.A2V(new C58986TgH(siq, 2));
        lithoView.A10(c93934aXA05.A2N());
    }

    public static void A0F(SIQ siq) {
        siq.A0M.setImageDrawable(((C45761zk) ECG.A0t(siq.A0A)).A0A(EnumC34131dQ.A4v, siq.A0K.B7P()));
        siq.A0M.setBackgroundColor(siq.A0K.BHB());
    }

    public static void A0G(SIQ siq) {
        if (A0H(siq)) {
            return;
        }
        C4EB c4eb = siq.A04;
        if (c4eb != null && !c4eb.BaV()) {
            c4eb.Cm1();
        }
        C4EB c4eb2 = siq.A05;
        if (c4eb2 == null || c4eb2.BaV()) {
            return;
        }
        c4eb2.Cm1();
    }

    public static boolean A0H(SIQ siq) {
        if (C18N.A1X(C1CO.A08(), 36317483247350356L)) {
            return siq.A0P.C5e("avatar_tab_id");
        }
        return false;
    }

    @Override // p000X.AbstractC39182Ii6
    public void A0c(MigColorScheme migColorScheme) {
        super.A0c(migColorScheme);
        if (Objects.equal(this.A0K, migColorScheme)) {
            return;
        }
        if (migColorScheme == null) {
            migColorScheme = LightColorScheme.A00();
        }
        this.A0K = migColorScheme;
        FbUserSession fbUserSessionA0I = AbstractC36439HSu.A0I(this);
        A08(fbUserSessionA0I, this);
        C4GG it = this.A0V.iterator();
        while (it.hasNext()) {
            ((AbstractC57340Slf) it.next()).A0K(fbUserSessionA0I, this.A0K);
        }
        A0F(this);
        A0E(this);
    }

    @Override // p000X.AbstractC39182Ii6
    public void A0d(boolean z) {
        AbstractC57340Slf abstractC57340SlfA00 = A00(this, this.A00);
        if (abstractC57340SlfA00 != null) {
            abstractC57340SlfA00.A06(AbstractC36439HSu.A0I(this), z);
        }
    }

    @Override // p000X.AbstractC39182Ii6
    public void A0e(boolean z) {
        super.A0e(z);
        A00(this, this.A00);
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
    public void onDestory() {
        LifecycleOwner lifecycleOwner = this.A02;
        if (lifecycleOwner != null) {
            lifecycleOwner.getLifecycle().removeObserver(this);
        }
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_START)
    public void onStart() {
        AbstractC36439HSu.A1A(this);
        A0G(this);
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_STOP)
    public void onStop() {
        C4EB c4eb = this.A04;
        if (c4eb != null && c4eb.BaV()) {
            c4eb.DGl();
        }
        C4EB c4eb2 = this.A05;
        if (c4eb2 == null || !c4eb2.BaV()) {
            return;
        }
        c4eb2.DGl();
    }
}
