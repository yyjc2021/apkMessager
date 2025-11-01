package p000X;

import android.content.res.Resources;
import com.facebook.messaging.suggestedkeyboard.plugins.core.composer.rows.stickerhint.StickerHintSuggestedRow;
import com.meta.common.monad.railway.Result;
import dalvik.annotation.optimization.NeverInline;
import java.util.List;

/* renamed from: X.TzB, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C59879TzB implements InterfaceC17470kT {

    /* renamed from: $t */
    public final int f3457$t;
    public final Object A00;

    @NeverInline
    public C59879TzB(Object obj, int i) {
        this.f3457$t = i;
        this.A00 = obj;
    }

    public static Result A00(Result result, Object obj, int i) {
        return result.A01(new C59931U0m(obj, i));
    }

    @Override // p000X.InterfaceC17470kT
    public /* bridge */ /* synthetic */ Object emit(Object obj, InterfaceC09350Kg interfaceC09350Kg) throws Resources.NotFoundException {
        Result resultA01;
        BTQ btq;
        if (this.f3457$t != 0) {
            C23947BRy c23947BRy = (C23947BRy) obj;
            C39705ItX c39705ItX = C39705ItX.A00;
            C42892KPr c42892KPr = (C42892KPr) this.A00;
            String str = c42892KPr.A06;
            c39705ItX.mo0d(str, AnonymousClass001.A0Z(c23947BRy, AbstractC36434HSp.A00(217), AnonymousClass001.A0k()));
            BTQ btq2 = (BTQ) c23947BRy.A01;
            if (btq2 != null && (btq = (BTQ) c23947BRy.A00) != null && AbstractC36435HSq.A1G(btq2) == EnumC52261PjT.MAIN && AbstractC36435HSq.A1G(btq) == EnumC52261PjT.READY && c23947BRy.A03) {
                EnumC39827IvY enumC39827IvY = EnumC39827IvY.A05;
                C0WC c0wc = c42892KPr.A0I;
                C42892KPr.A00(btq2, btq, enumC39827IvY, EnumC39827IvY.A04, c42892KPr, c42892KPr.A0D, c42892KPr.A0C, c0wc, c42892KPr.A0H, c42892KPr.A0L);
                resultA01 = AbstractC42006Jte.A02(C0Es.A00);
            } else {
                resultA01 = AbstractC42006Jte.A01(c23947BRy);
            }
            A00(A00(A00(A00(A00(A00(A00(A00(A00(A00(resultA01, c42892KPr, 8), c42892KPr, 9), c42892KPr, 10), c42892KPr, 11), c42892KPr, 12), c42892KPr, 13), c42892KPr, 14), c42892KPr, 15), c42892KPr, 16), c42892KPr, 6).A01(new C59931U0m(c42892KPr, 7));
            c39705ItX.mo0d(str, AbstractC36434HSp.A00(216));
        } else {
            List list = (List) obj;
            StickerHintSuggestedRow stickerHintSuggestedRow = (StickerHintSuggestedRow) this.A00;
            if (stickerHintSuggestedRow.A0C) {
                C42018Jtu c42018Jtu = stickerHintSuggestedRow.A09;
                c42018Jtu.A0O = list;
                c42018Jtu.A07();
            }
        }
        return C0Es.A00;
    }
}
