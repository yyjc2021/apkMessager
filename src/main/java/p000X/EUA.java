package p000X;

import java.util.List;

/* loaded from: classes7.dex */
public final class EUA extends AbstractC09640Lv {
    public static void A00(AnonymousClass088 anonymousClass088, C0Ma c0Ma, String str, List list) {
        c0Ma.A08(anonymousClass088, "button_type");
        EUA eua = new EUA();
        eua.A06("count", null);
        eua.A06("position", null);
        c0Ma.A09(eua, "user_selection");
        ESQ esq = new ESQ();
        esq.A07("id", str);
        c0Ma.A09(esq, "message_thread");
        ESR esr = new ESR();
        esr.A06("absolute_position", null);
        esr.A06("relative_position", null);
        c0Ma.A09(esr, "ranking");
        ESS ess = new ESS();
        ess.A08("user_ids", list);
        c0Ma.A09(ess, "recipients");
    }
}
