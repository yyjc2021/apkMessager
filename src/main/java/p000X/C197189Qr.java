package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.common.callercontext.CallerContextable;
import com.facebook.messaging.montage.model.art.ArtPickerCategory;
import com.facebook.quicklog.QuickPerformanceLogger;
import com.google.common.collect.ImmutableList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* renamed from: X.9Qr */
/* loaded from: classes5.dex */
public final class C197189Qr extends AbstractC36548HYb implements CallerContextable {
    public static final String __redex_internal_original_name = "SectionArtPickerLoader";
    public Context A00;
    public Context A01;
    public FbUserSession A02;
    public C273418w A03;
    public C273418w A04;
    public C273418w A05;
    public C273418w A06;
    public C273418w A07;

    @Override // p000X.AbstractC36548HYb
    public C84793wt A02(C201629hV c201629hV) {
        C64352vo c64352vo = new C64352vo(62);
        String str = c201629hV.A07;
        if (str != null) {
            c64352vo.A05(str, "artInterface");
        }
        String str2 = c201629hV.A09;
        if (str2 != null) {
            c64352vo.A05(str2, "orderToken");
        }
        String str3 = c201629hV.A0C;
        if (str3 != null) {
            c64352vo.A05(str3, "sectionId");
        }
        c64352vo.A05(Integer.valueOf(c201629hV.A03), "sectionItemLimit");
        String str4 = c201629hV.A0A;
        if (str4 != null) {
            c64352vo.A05(str4, "requiredArtId");
        }
        List list = c201629hV.A0G;
        if (list != null) {
            c64352vo.A05(list, "supportedFeatures");
        }
        List list2 = c201629hV.A0H;
        if (list2 != null) {
            c64352vo.A05(list2, "supportedIntents");
        }
        AbstractC165647oU.A0o(this.A00, c64352vo);
        c64352vo.A0B("apply_removed_effects_filter", c201629hV.A0I);
        String str5 = c201629hV.A08;
        if (str5 != null && str5.length() != 0) {
            c64352vo.A08("entry_point", str5);
        }
        A09(c64352vo, c201629hV);
        C84793wt c84793wtA00 = C84793wt.A00(c64352vo);
        long j = AbstractC36548HYb.A0A;
        c84793wtA00.A0C(j);
        c84793wtA00.A0B(j);
        c84793wtA00.A01 = CallerContext.A09(C197189Qr.class, str);
        return c84793wtA00;
    }

    @Override // p000X.AbstractC36548HYb
    public /* bridge */ /* synthetic */ C21065A0w A03(Object obj, Map map) {
        ImmutableList immutableListA1K;
        Object objA01;
        C58462jc c58462jc = (C58462jc) obj;
        C24750yX.A0G(c58462jc, 0);
        LinkedHashMap linkedHashMapA10 = C18N.A10();
        ArtPickerCategory artPickerCategoryA00 = ((C208659vn) C273418w.A0D(this.A04)).A00(c58462jc);
        ImmutableList.Builder builder = ImmutableList.builder();
        C58462jc c58462jcA0K = C18N.A0K(c58462jc, -1307788907, 2027240176);
        if (c58462jcA0K != null && (immutableListA1K = c58462jcA0K.A1K(96356950, 888407518)) != null) {
            C4GG c4ggA0e = C18N.A0e(immutableListA1K);
            while (c4ggA0e.hasNext()) {
                HT4 ht4A0V = AbstractC93734aB.A0V(c4ggA0e);
                C24750yX.A0F(ht4A0V);
                C31690Eqr c31690EqrA0b = AbstractC165627oS.A0b(ht4A0V);
                if (c31690EqrA0b != null && ((objA01 = ((GJR) C273418w.A0D(this.A03)).A01(c31690EqrA0b, artPickerCategoryA00, map)) != null || (objA01 = N60.A01(c31690EqrA0b, artPickerCategoryA00, (QXL) C273418w.A0D(this.A05), false)) != null)) {
                    builder.add(objA01);
                }
            }
        }
        linkedHashMapA10.put(artPickerCategoryA00, builder.build());
        return new C21065A0w(linkedHashMapA10);
    }

    @Override // p000X.AbstractC36548HYb
    public /* bridge */ /* synthetic */ C156977Xi A04(Object obj) {
        ImmutableList immutableListA1K;
        C58462jc c58462jc = (C58462jc) obj;
        C24750yX.A0G(c58462jc, 0);
        ImmutableList.Builder builderA0x = AbstractC93734aB.A0x();
        C58462jc c58462jcA0K = C18N.A0K(c58462jc, -1307788907, 2027240176);
        if (c58462jcA0K != null && (immutableListA1K = c58462jcA0K.A1K(96356950, 888407518)) != null) {
            C4GG c4ggA0e = C18N.A0e(immutableListA1K);
            while (c4ggA0e.hasNext()) {
                C31690Eqr c31690EqrA0b = AbstractC165627oS.A0b(AbstractC93734aB.A0V(c4ggA0e));
                C24750yX.A0K(c31690EqrA0b, "null cannot be cast to non-null type com.facebook.messaging.montage.graphql.FetchMontageArtPickerQueryInterfaces.MessengerMontageArtPickerSectionUnit");
                if (AbstractC36548HYb.A01(c31690EqrA0b)) {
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
        C41572Jjo c41572Jjo = (C41572Jjo) C273418w.A0D(this.A07);
        C41572Jjo.A00(c41572Jjo).markerPoint(481237037, "art_load_failure");
        C41572Jjo.A00(c41572Jjo).markerEnd(481237037, (short) 3);
    }

    @Override // p000X.AbstractC36548HYb
    public void A06() {
        C41572Jjo c41572Jjo = (C41572Jjo) C273418w.A0D(this.A07);
        C41572Jjo.A00(c41572Jjo).markerPoint(481237037, "art_load_success");
        C41572Jjo.A00(c41572Jjo).markerEnd(481237037, (short) 2);
    }

    @Override // p000X.AbstractC36548HYb
    public void A07() {
        C41572Jjo c41572Jjo = (C41572Jjo) C273418w.A0D(this.A07);
        C41572Jjo.A00(c41572Jjo).markerPoint(481237037, "art_load_cancellation");
        C41572Jjo.A00(c41572Jjo).markerEnd(481237037, (short) 4);
    }

    @Override // p000X.AbstractC36548HYb
    public void A08() {
        C41572Jjo c41572Jjo = (C41572Jjo) C273418w.A0D(this.A07);
        C41572Jjo.A00(c41572Jjo).markerStart(481237037);
        C41572Jjo.A00(c41572Jjo).markerPoint(481237037, "art_load_start");
    }

    @Override // p000X.AbstractC36548HYb
    public void A0B(C201629hV c201629hV) {
        C24750yX.A0G(c201629hV, 0);
        String str = c201629hV.A0C;
        if (str != null) {
            AbstractC186918qp.A00(this.A06).markerEnd(5505095, str.hashCode(), (short) 4);
        }
    }

    @Override // p000X.AbstractC36548HYb
    public void A0C(C201629hV c201629hV) {
        C24750yX.A0G(c201629hV, 0);
        String str = c201629hV.A0C;
        if (str != null) {
            AbstractC186918qp.A00(this.A06).markerEnd(5505095, str.hashCode(), (short) 2);
        }
    }

    @Override // p000X.AbstractC36548HYb
    public void A0D(C201629hV c201629hV) {
        String str = c201629hV.A0C;
        if (str != null) {
            AbstractC186918qp abstractC186918qp = (AbstractC186918qp) C273418w.A0D(this.A06);
            int iHashCode = str.hashCode();
            QuickPerformanceLogger quickPerformanceLogger = abstractC186918qp.A00;
            quickPerformanceLogger.markerStart(5505095, iHashCode);
            quickPerformanceLogger.markerTag(5505095, iHashCode, AbstractC10760Rg.A0Z("product_name:", abstractC186918qp.A01));
        }
    }
}
