package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.common.callercontext.CallerContextable;
import com.facebook.messaging.montage.model.art.ArtPickerCategory;
import com.google.common.collect.ImmutableList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* renamed from: X.9Qq */
/* loaded from: classes5.dex */
public final class C197179Qq extends AbstractC36548HYb implements CallerContextable {
    public static final String __redex_internal_original_name = "MontageArtItemsLoader";
    public Context A00;
    public Context A01;
    public FbUserSession A02;
    public C273418w A03;
    public C273418w A04;
    public C273418w A05;

    @Override // p000X.AbstractC36548HYb
    public C84793wt A02(C201629hV c201629hV) {
        C64352vo c64352vo = new C64352vo(58);
        List list = c201629hV.A0D;
        if (list != null) {
            c64352vo.A05(list, "artIds");
        }
        List list2 = c201629hV.A0G;
        if (list2 != null) {
            c64352vo.A05(list2, "supportedFeatures");
        }
        AbstractC165647oU.A0o(this.A00, c64352vo);
        A09(c64352vo, c201629hV);
        C84793wt c84793wtA00 = C84793wt.A00(c64352vo);
        long j = AbstractC36548HYb.A0A;
        c84793wtA00.A0C(j);
        c84793wtA00.A0B(j);
        c84793wtA00.A01 = CallerContext.A09(C197179Qq.class, c201629hV.A07);
        if (c201629hV.A0N) {
            c84793wtA00.A04 = 0L;
            ((AbstractC91064Mx) c84793wtA00).A03 = 0L;
        }
        return c84793wtA00;
    }

    @Override // p000X.AbstractC36548HYb
    public /* bridge */ /* synthetic */ C21065A0w A03(Object obj, Map map) {
        Object objA01;
        HT4 ht4 = (HT4) obj;
        LinkedHashMap linkedHashMapA10 = C18N.A10();
        ArtPickerCategory artPickerCategory = new ArtPickerCategory(C8I3.EFFECT, "art_items_result_section_id", "", "", "", false, false);
        ImmutableList.Builder builder = ImmutableList.builder();
        if (ht4 != null) {
            ImmutableList immutableListA0Z = ht4.A0Z(2115710295);
            C24750yX.A0C(immutableListA0Z);
            if (!immutableListA0Z.isEmpty()) {
                C18960nH.A0B(C197179Qq.class, "Montage art items not found: %s", immutableListA0Z);
            }
            ImmutableList immutableListA0c = ht4.A0c(-397471165, C31690Eqr.class, -817923101);
            if (immutableListA0c != null) {
                C4GG c4ggA0e = C18N.A0e(immutableListA0c);
                while (c4ggA0e.hasNext()) {
                    C31690Eqr c31690Eqr = (C31690Eqr) c4ggA0e.next();
                    if (c31690Eqr != null && ((objA01 = ((GJR) C273418w.A0D(this.A03)).A01(c31690Eqr, artPickerCategory, map)) != null || (objA01 = N60.A01(c31690Eqr, artPickerCategory, (QXL) C273418w.A0D(this.A04), false)) != null)) {
                        builder.add(objA01);
                    }
                }
            }
        }
        linkedHashMapA10.put(artPickerCategory, builder.build());
        return new C21065A0w(linkedHashMapA10);
    }

    @Override // p000X.AbstractC36548HYb
    public /* bridge */ /* synthetic */ C156977Xi A04(Object obj) {
        ImmutableList immutableListA0c;
        HT4 ht4 = (HT4) obj;
        ImmutableList.Builder builderA0x = AbstractC93734aB.A0x();
        if (ht4 != null && (immutableListA0c = ht4.A0c(-397471165, C31690Eqr.class, -817923101)) != null) {
            C4GG c4ggA0e = C18N.A0e(immutableListA0c);
            while (c4ggA0e.hasNext()) {
                C31690Eqr c31690Eqr = (C31690Eqr) c4ggA0e.next();
                if (c31690Eqr != null && AbstractC36548HYb.A01(c31690Eqr)) {
                    String strA0m = c31690Eqr.A0m();
                    if (strA0m != null) {
                        builderA0x.add((Object) strA0m);
                    }
                    ImmutableList immutableListA0w = c31690Eqr.A0w();
                    C24750yX.A0C(immutableListA0w);
                    C4GG c4ggA0e2 = C18N.A0e(immutableListA0w);
                    while (c4ggA0e2.hasNext()) {
                        C58462jc c58462jc = (C58462jc) c4ggA0e2.next();
                        C194519Fr c194519Fr = c58462jc != null ? (C194519Fr) c58462jc.A0L(-1890252483, C194519Fr.class, -1095075201) : null;
                        C24750yX.A0K(c194519Fr, "null cannot be cast to non-null type com.facebook.messaging.montage.graphql.FetchMontageArtPickerQueryInterfaces.MessengerMontageArtPickerSticker");
                        String strA0m2 = c194519Fr.A0m();
                        if (strA0m2 != null) {
                            builderA0x.add((Object) strA0m2);
                        }
                    }
                }
            }
        }
        return new C156977Xi(C1C4.A01(builderA0x));
    }

    @Override // p000X.AbstractC36548HYb
    public void A05() {
        AbstractC186918qp.A01(this.A05);
    }

    @Override // p000X.AbstractC36548HYb
    public void A06() {
        AbstractC186918qp.A00(this.A05).markerPoint(5505089, "SUCCESS_NETWORK");
    }

    @Override // p000X.AbstractC36548HYb
    public void A07() {
        AbstractC186918qp.A01(this.A05);
    }

    @Override // p000X.AbstractC36548HYb
    public void A08() {
        AbstractC186918qp.A00(this.A05).markerPoint(5505089, "SERVER_FETCH");
    }

    @Override // p000X.AbstractC36548HYb
    public void A0B(C201629hV c201629hV) {
        AbstractC186918qp.A01(this.A05);
    }

    @Override // p000X.AbstractC36548HYb
    public void A0C(C201629hV c201629hV) {
        AbstractC186918qp.A00(this.A05).markerEnd(5505089, (short) 2);
    }

    @Override // p000X.AbstractC36548HYb
    public void A0D(C201629hV c201629hV) {
        AbstractC186918qp.A02((AbstractC186918qp) C273418w.A0D(this.A05), 5505089);
    }
}
