package p000X;

import android.content.Context;
import android.graphics.Color;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.common.callercontext.CallerContextable;
import com.facebook.inject.FbInjector;
import com.facebook.messaging.montage.model.art.ArtPickerCategory;
import com.google.common.collect.ImmutableList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ExecutorService;
import redex.C$StoreFenceHelper;

/* renamed from: X.8Hd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C175498Hd extends AbstractC36548HYb implements CallerContextable {
    public static final String __redex_internal_original_name = "FullArtPickerLoader";
    public final FbUserSession A00;
    public final C273418w A01;
    public final C273418w A02;
    public final C273418w A03;
    public final C273418w A04;
    public final C273418w A05;
    public final Context A06;
    public final Context A07;

    /* JADX WARN: Illegal instructions before constructor call */
    public C175498Hd(FbUserSession fbUserSession, Context context) {
        C24750yX.A0G(context, 1);
        C24750yX.A0G(fbUserSession, 2);
        ExecutorService executorService = (ExecutorService) C272118f.A01(16414);
        ExecutorService executorService2 = (ExecutorService) C272118f.A01(16421);
        C175508He c175508He = (C175508He) AbstractC272018e.A05(98478);
        AbstractC272018e.A05(83179);
        C125375vG c125375vG = (C125375vG) AbstractC272018e.A07(context, 98415);
        C272118f.A01(98435);
        Context contextA00 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
        C24750yX.A0C(contextA00);
        super(context, contextA00, fbUserSession, (C175518Hf) C272118f.A01(98477), c175508He, c125375vG, executorService, executorService2);
        this.A07 = context;
        this.A00 = fbUserSession;
        Context contextA002 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
        C24750yX.A0C(contextA002);
        this.A06 = contextA002;
        this.A01 = C273318u.A00(100767);
        this.A02 = C273318u.A00(66745);
        this.A05 = C273318u.A00(100811);
        this.A03 = C273318u.A00(69391);
        this.A04 = C273518x.A00(132317);
    }

    @Override // p000X.AbstractC36548HYb
    public C84793wt A02(C201629hV c201629hV) {
        C64352vo c64352vo = new C64352vo(61);
        String str = c201629hV.A07;
        if (str != null) {
            c64352vo.A05(str, "artInterface");
        }
        c64352vo.A05(Integer.valueOf(c201629hV.A04), "sectionLimit");
        c64352vo.A05(Integer.valueOf(c201629hV.A03), "sectionItemLimit");
        List list = c201629hV.A0G;
        if (list != null) {
            c64352vo.A05(list, "supportedFeatures");
        }
        List list2 = c201629hV.A0H;
        if (list2 != null) {
            c64352vo.A05(list2, "supportedIntents");
        }
        AbstractC165647oU.A0o(this.A06, c64352vo);
        c64352vo.A05(Boolean.valueOf(c201629hV.A0M), "includeFeaturedSection");
        c64352vo.A05(Integer.valueOf(c201629hV.A00), "featuredIconHeight");
        c64352vo.A05(Integer.valueOf(c201629hV.A01), "featuredIconWidth");
        c64352vo.A0B("apply_removed_effects_filter", c201629hV.A0I);
        A09(c64352vo, c201629hV);
        long jIntValue = c201629hV.A06 != null ? r0.intValue() : AbstractC36548HYb.A0A;
        C84793wt c84793wtA00 = C84793wt.A00(c64352vo);
        c84793wtA00.A01 = CallerContext.A09(C175498Hd.class, str);
        if (c201629hV.A0N) {
            AbstractC93754aD.A1B(c84793wtA00, false);
        } else {
            c84793wtA00.A0C(jIntValue);
            if (c201629hV.A0O) {
                c84793wtA00.A0B(jIntValue);
            }
            if (c201629hV.A0L) {
                c84793wtA00.A0A(0);
                return c84793wtA00;
            }
        }
        return c84793wtA00;
    }

    @Override // p000X.AbstractC36548HYb
    public /* bridge */ /* synthetic */ C21065A0w A03(Object obj, Map map) throws NumberFormatException {
        HT4 ht4A0J;
        ImmutableList immutableListA0b;
        HT4 ht4A0J2;
        HT4 ht4A0J3;
        String strA0n;
        ImmutableList immutableListA1K;
        HT4 ht4 = (HT4) obj;
        C24750yX.A0G(ht4, 0);
        LinkedHashMap linkedHashMapA10 = C18N.A10();
        HT4 ht4A0F = AbstractC165607oQ.A0F(ht4, C58462jc.class, 1135860104);
        if (ht4A0F == null || (ht4A0J = C18N.A0J(ht4A0F, C58462jc.class, -1050972529, 48867518)) == null || (immutableListA0b = ht4A0J.A0b(-693297033, C58462jc.class)) == null) {
            return new C21065A0w(linkedHashMapA10);
        }
        C4GG c4ggA0e = C18N.A0e(immutableListA0b);
        while (c4ggA0e.hasNext()) {
            C58462jc c58462jc = (C58462jc) AbstractC93734aB.A0V(c4ggA0e).A0T(C58462jc.class, -1479939821);
            C24750yX.A0K(c58462jc, "null cannot be cast to non-null type com.facebook.messaging.montage.graphql.FetchMontageArtPickerQueryInterfaces.MessengerMontageArtPickerSection");
            C208659vn c208659vn = (C208659vn) C273418w.A0D(this.A02);
            FbUserSession fbUserSession = this.A00;
            ArtPickerCategory artPickerCategoryA00 = c208659vn.A00(c58462jc);
            ImmutableList.Builder builder = ImmutableList.builder();
            C58462jc c58462jcA0K = C18N.A0K(c58462jc, -1307788907, 2027240176);
            if (c58462jcA0K != null && (immutableListA1K = c58462jcA0K.A1K(96356950, 888407518)) != null) {
                C4GG c4ggA0e2 = C18N.A0e(immutableListA1K);
                while (c4ggA0e2.hasNext()) {
                    HT4 ht4A0V = AbstractC93734aB.A0V(c4ggA0e2);
                    C24750yX.A0F(ht4A0V);
                    C31690Eqr c31690EqrA0b = AbstractC165627oS.A0b(ht4A0V);
                    if (c31690EqrA0b != null) {
                        Object objA01 = ((GJR) C273418w.A0D(this.A01)).A01(c31690EqrA0b, artPickerCategoryA00, map);
                        if (objA01 == null) {
                            C273418w.A0G(this.A03);
                            objA01 = N60.A01(c31690EqrA0b, artPickerCategoryA00, (QXL) C273418w.A0D(this.A04), C123985sb.A00(fbUserSession));
                            if (objA01 != null) {
                            }
                        }
                        builder.add(objA01);
                    }
                }
            }
            ImmutableList immutableListBuild = builder.build();
            if (!immutableListBuild.isEmpty()) {
                linkedHashMapA10.put(artPickerCategoryA00, immutableListBuild);
            }
        }
        HT4 ht42 = (HT4) ht4A0J.A0S(C58462jc.class, 947175252);
        ht4A0J.A0t(37109963);
        HT4 ht4A0J4 = C18N.A0J(ht4A0F, C58462jc.class, -1134871128, -2041698585);
        C198709aA c198709aA = null;
        if (ht4A0J4 != null && ht4A0J4.A0m() != null && (ht4A0J2 = C18N.A0J(ht4A0J4, C58462jc.class, -30774186, 1686569394)) != null && (ht4A0J3 = C18N.A0J(ht4A0J2, C58462jc.class, -163755499, -845589036)) != null && (strA0n = ht4A0J3.A0n()) != null && strA0n.length() != 0) {
            c198709aA = new C198709aA();
            HT4 ht4A0J5 = C18N.A0J(ht4A0J4, C58462jc.class, -30774186, 1686569394);
            if (ht4A0J5 != null) {
                String strA0m = ht4A0J4.A0m();
                if (strA0m == null) {
                    throw AnonymousClass001.A0O();
                }
                Long.parseLong(strA0m);
                ht4A0J5.A0L(-163755499, C58462jc.class, -845589036);
                String strA0t = ht4A0J5.A0t(1277430806);
                if (strA0t != null) {
                    try {
                        Color.parseColor(AbstractC10760Rg.A0N(strA0t, '#'));
                    } catch (IllegalArgumentException unused) {
                    }
                }
                String strA0t2 = ht4A0J5.A0t(-1637477337);
                if (strA0t2 != null) {
                    try {
                        Color.parseColor(AbstractC10760Rg.A0N(strA0t2, '#'));
                    } catch (IllegalArgumentException unused2) {
                    }
                }
            }
        }
        if (ht42 != null) {
            String strA0t3 = ht42.A0t(-77796550);
            if (strA0t3 == null) {
                strA0t3 = "";
            }
            ht42.getBooleanValue(-1575811850);
            C24750yX.A0G(strA0t3, 4);
        }
        C21065A0w c21065A0w = new C21065A0w();
        c21065A0w.A03 = linkedHashMapA10;
        c21065A0w.A01 = c198709aA;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c21065A0w;
    }

    @Override // p000X.AbstractC36548HYb
    public /* bridge */ /* synthetic */ C156977Xi A04(Object obj) {
        HT4 ht4A0J;
        ImmutableList immutableListA0b;
        C58462jc c58462jcA0K;
        ImmutableList immutableListA1K;
        HT4 ht4 = (HT4) obj;
        C24750yX.A0G(ht4, 0);
        ImmutableList.Builder builderA0x = AbstractC93734aB.A0x();
        HT4 ht4A0F = AbstractC165607oQ.A0F(ht4, C58462jc.class, 1135860104);
        if (ht4A0F != null && (ht4A0J = C18N.A0J(ht4A0F, C58462jc.class, -1050972529, 48867518)) != null && (immutableListA0b = ht4A0J.A0b(-693297033, C58462jc.class)) != null) {
            C4GG c4ggA0e = C18N.A0e(immutableListA0b);
            while (c4ggA0e.hasNext()) {
                C58462jc c58462jc = (C58462jc) AbstractC93734aB.A0V(c4ggA0e).A0T(C58462jc.class, -1479939821);
                if (C58462jc.A07(-1479939821, c58462jc) && c58462jc != null && (c58462jcA0K = C18N.A0K(c58462jc, -1307788907, 2027240176)) != null && (immutableListA1K = c58462jcA0K.A1K(96356950, 888407518)) != null) {
                    C4GG c4ggA0e2 = C18N.A0e(immutableListA1K);
                    while (c4ggA0e2.hasNext()) {
                        C31690Eqr c31690EqrA0b = AbstractC165627oS.A0b(AbstractC93734aB.A0V(c4ggA0e2));
                        C24750yX.A0K(c31690EqrA0b, "null cannot be cast to non-null type com.facebook.messaging.montage.graphql.FetchMontageArtPickerQueryInterfaces.MessengerMontageArtPickerSectionUnit");
                        if (AbstractC36548HYb.A01(c31690EqrA0b)) {
                            String strA0m = c31690EqrA0b.A0m();
                            if (strA0m != null) {
                                builderA0x.add((Object) strA0m);
                            }
                            C4GG c4ggA0e3 = C18N.A0e(c31690EqrA0b.A0w());
                            while (c4ggA0e3.hasNext()) {
                                AbstractC165647oU.A1F(builderA0x, c4ggA0e3);
                            }
                        }
                    }
                }
            }
        }
        return new C156977Xi(AbstractC12100Xa.A0j(C1C4.A01(builderA0x)));
    }

    @Override // p000X.AbstractC36548HYb
    public void A05() {
        AbstractC186918qp.A00(this.A05).markerEnd(5505088, (short) 4);
    }

    @Override // p000X.AbstractC36548HYb
    public void A06() {
        AbstractC186918qp.A00(this.A05).markerPoint(5505088, "SUCCESS_NETWORK");
    }

    @Override // p000X.AbstractC36548HYb
    public void A07() {
        AbstractC186918qp.A00(this.A05).markerEnd(5505088, (short) 4);
    }

    @Override // p000X.AbstractC36548HYb
    public void A08() {
        AbstractC186918qp.A00(this.A05).markerPoint(5505088, "SERVER_FETCH");
    }

    @Override // p000X.AbstractC36548HYb
    public void A0B(C201629hV c201629hV) {
        AbstractC186918qp.A00(this.A05).markerEnd(5505088, (short) 4);
    }

    @Override // p000X.AbstractC36548HYb
    public void A0C(C201629hV c201629hV) {
        AbstractC186918qp.A00(this.A05).markerEnd(5505088, (short) 2);
    }

    @Override // p000X.AbstractC36548HYb
    public void A0D(C201629hV c201629hV) {
        AbstractC186918qp.A02((AbstractC186918qp) C273418w.A0D(this.A05), 5505088);
    }
}
