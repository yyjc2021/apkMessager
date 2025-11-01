package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.common.callercontext.CallerContextable;
import com.facebook.inject.FbInjector;
import com.facebook.messaging.montage.model.art.ArtPickerCategory;
import com.facebook.orca.R$dimen.C01882;
import com.google.common.collect.ImmutableList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ExecutorService;

/* renamed from: X.9Qs, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C197199Qs extends AbstractC36548HYb implements CallerContextable {
    public static final String __redex_internal_original_name = "FeaturedArtPickerLoader";
    public final FbUserSession A00;
    public final C273418w A01;
    public final C273418w A02;
    public final C273418w A03;
    public final C273418w A04;
    public final Context A05;
    public final Context A06;

    /* JADX WARN: Illegal instructions before constructor call */
    public C197199Qs(FbUserSession fbUserSession, Context context) {
        C18P.A1I(context, fbUserSession);
        ExecutorService executorService = (ExecutorService) C272118f.A01(16414);
        ExecutorService executorService2 = (ExecutorService) C272118f.A01(16421);
        C175508He c175508He = (C175508He) AbstractC272018e.A05(98478);
        AbstractC272018e.A05(83179);
        C125375vG c125375vG = (C125375vG) AbstractC272018e.A07(context, 98415);
        C272118f.A01(98435);
        super(context, C18N.A0D(), fbUserSession, (C175518Hf) C272118f.A01(98477), c175508He, c125375vG, executorService, executorService2);
        this.A06 = context;
        this.A00 = fbUserSession;
        this.A01 = C273318u.A00(100767);
        this.A02 = C273318u.A00(66745);
        this.A05 = FbInjector.A00();
        this.A04 = C273318u.A00(100811);
        this.A03 = C273518x.A00(132317);
    }

    @Override // p000X.AbstractC36548HYb
    public C84793wt A02(C201629hV c201629hV) {
        C64352vo c64352vo = new C64352vo(63);
        String str = c201629hV.A07;
        if (str != null) {
            c64352vo.A05(str, "artInterface");
        }
        c64352vo.A08("orderToken", c201629hV.A09);
        c64352vo.A08("searchTerm", null);
        c64352vo.A08("sectionUnitsAfterCursor", null);
        c64352vo.A09("sectionItemLimit", c201629hV.A03);
        c64352vo.A08("requiredArtId", c201629hV.A0A);
        c64352vo.A04(c201629hV.A0G, "supportedFeatures");
        List list = c201629hV.A0H;
        if (list != null) {
            c64352vo.A05(list, "supportedIntents");
        }
        c64352vo.A04(c201629hV.A0F, "supportedArtCategoryFeatures");
        c64352vo.A09("circularThumbnailDiameter", (int) this.A05.getResources().getDimension(C01882._name_removed__res_0x7f190043));
        c64352vo.A0B("includeTitleAndSubtitle", true);
        c64352vo.A0B("apply_removed_effects_filter", c201629hV.A0I);
        A09(c64352vo, c201629hV);
        C84793wt c84793wtA00 = C84793wt.A00(c64352vo);
        long j = AbstractC36548HYb.A0A;
        c84793wtA00.A0C(j);
        c84793wtA00.A0B(j);
        c84793wtA00.A01 = CallerContext.A09(C197199Qs.class, str);
        return c84793wtA00;
    }

    @Override // p000X.AbstractC36548HYb
    public /* bridge */ /* synthetic */ C21065A0w A03(Object obj, Map map) {
        C58462jc c58462jcA0K;
        ImmutableList immutableListA1K;
        Object objA01;
        HT4 ht4 = (HT4) obj;
        C24750yX.A0G(ht4, 0);
        LinkedHashMap linkedHashMapA10 = C18N.A10();
        HT4 ht4A0F = AbstractC165607oQ.A0F(ht4, C58462jc.class, 485448948);
        if (ht4A0F != null && (c58462jcA0K = C18N.A0K(ht4A0F, -1134871128, -1479939821)) != null) {
            ArtPickerCategory artPickerCategoryA00 = ((C208659vn) C273418w.A0D(this.A02)).A00(c58462jcA0K);
            ImmutableList.Builder builder = ImmutableList.builder();
            C58462jc c58462jcA0K2 = C18N.A0K(c58462jcA0K, -1307788907, 2027240176);
            if (c58462jcA0K2 != null && (immutableListA1K = c58462jcA0K2.A1K(96356950, 888407518)) != null) {
                C4GG c4ggA0e = C18N.A0e(immutableListA1K);
                while (c4ggA0e.hasNext()) {
                    HT4 ht4A0V = AbstractC93734aB.A0V(c4ggA0e);
                    C24750yX.A0F(ht4A0V);
                    C31690Eqr c31690EqrA0b = AbstractC165627oS.A0b(ht4A0V);
                    if (c31690EqrA0b != null && ((objA01 = ((GJR) C273418w.A0D(this.A01)).A01(c31690EqrA0b, artPickerCategoryA00, map)) != null || (objA01 = N60.A01(c31690EqrA0b, artPickerCategoryA00, (QXL) C273418w.A0D(this.A03), false)) != null)) {
                        builder.add(objA01);
                    }
                }
            }
            ImmutableList immutableListBuild = builder.build();
            if (immutableListBuild == null) {
                immutableListBuild = ImmutableList.m410of();
            }
            linkedHashMapA10.put(artPickerCategoryA00, immutableListBuild);
        }
        return new C21065A0w(linkedHashMapA10);
    }

    @Override // p000X.AbstractC36548HYb
    public /* bridge */ /* synthetic */ C156977Xi A04(Object obj) {
        C58462jc c58462jcA0K;
        C58462jc c58462jcA0K2;
        ImmutableList immutableListA1K;
        HT4 ht4 = (HT4) obj;
        C24750yX.A0G(ht4, 0);
        ImmutableList.Builder builderA0x = AbstractC93734aB.A0x();
        HT4 ht4A0F = AbstractC165607oQ.A0F(ht4, C58462jc.class, 485448948);
        if (ht4A0F != null && (c58462jcA0K = C18N.A0K(ht4A0F, -1134871128, -1479939821)) != null && (c58462jcA0K2 = C18N.A0K(c58462jcA0K, -1307788907, 2027240176)) != null && (immutableListA1K = c58462jcA0K2.A1K(96356950, 888407518)) != null) {
            C4GG c4ggA0e = C18N.A0e(immutableListA1K);
            while (c4ggA0e.hasNext()) {
                C31690Eqr c31690EqrA0b = AbstractC165627oS.A0b(AbstractC93734aB.A0V(c4ggA0e));
                if (c31690EqrA0b != null && AbstractC36548HYb.A01(c31690EqrA0b)) {
                    String strA0m = c31690EqrA0b.A0m();
                    if (strA0m != null) {
                        builderA0x.add((Object) strA0m);
                    }
                    C4GG c4ggA0e2 = C18N.A0e(c31690EqrA0b.A0w());
                    while (c4ggA0e2.hasNext()) {
                        AbstractC165647oU.A1F(builderA0x, c4ggA0e2);
                    }
                }
            }
        }
        return new C156977Xi(AbstractC12100Xa.A0j(C1C4.A01(builderA0x)));
    }

    @Override // p000X.AbstractC36548HYb
    public void A05() {
        AbstractC186918qp.A00(this.A04).markerEnd(5505094, (short) 4);
    }

    @Override // p000X.AbstractC36548HYb
    public void A06() {
        AbstractC186918qp.A00(this.A04).markerPoint(5505094, "SUCCESS_NETWORK");
    }

    @Override // p000X.AbstractC36548HYb
    public void A07() {
        AbstractC186918qp.A00(this.A04).markerEnd(5505094, (short) 4);
    }

    @Override // p000X.AbstractC36548HYb
    public void A08() {
        AbstractC186918qp.A00(this.A04).markerPoint(5505094, "SERVER_FETCH");
    }

    @Override // p000X.AbstractC36548HYb
    public void A0B(C201629hV c201629hV) {
        AbstractC186918qp.A00(this.A04).markerEnd(5505094, (short) 4);
    }

    @Override // p000X.AbstractC36548HYb
    public void A0C(C201629hV c201629hV) {
        AbstractC186918qp.A00(this.A04).markerEnd(5505094, (short) 2);
    }

    @Override // p000X.AbstractC36548HYb
    public void A0D(C201629hV c201629hV) {
        AbstractC186918qp.A02((AbstractC186918qp) C273418w.A0D(this.A04), 5505094);
    }
}
