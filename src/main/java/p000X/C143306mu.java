package p000X;

import com.facebook.stickers.model.StickerSuggestionRule;
import com.google.common.collect.ImmutableList;
import dalvik.annotation.optimization.NeverInline;
import java.util.Iterator;
import java.util.List;

/* renamed from: X.6mu */
/* loaded from: classes4.dex */
public final class C143306mu {
    public final C47P A00 = (C47P) C272118f.A01(98421);

    @NeverInline
    public C143306mu() {
    }

    public static final String A00(List list) {
        C38941mF c38941mF = C38941mF.A00;
        C77173i9 c77173i9 = new C77173i9(c38941mF);
        Iterator it = list.iterator();
        while (it.hasNext()) {
            StickerSuggestionRule stickerSuggestionRule = (StickerSuggestionRule) it.next();
            C2L6 c2l6A0w = AbstractC93734aB.A0w(c38941mF);
            c2l6A0w.A0r("rule", stickerSuggestionRule.A01);
            c2l6A0w.A0r("category", stickerSuggestionRule.A00);
            c77173i9.A0h(c2l6A0w);
        }
        return c77173i9.toString();
    }

    public final ImmutableList A01(String str) throws AbstractC79203mA {
        if (str.length() == 0) {
            return null;
        }
        AbstractC38141kx abstractC38141kxA0F = this.A00.A0F(str);
        C24750yX.A0F(abstractC38141kxA0F);
        ImmutableList.Builder builder = ImmutableList.builder();
        int iA08 = abstractC38141kxA0F.A08();
        for (int i = 0; i < iA08; i++) {
            AbstractC38141kx abstractC38141kxA0E = abstractC38141kxA0F.A0E(i);
            if (abstractC38141kxA0E != null) {
                builder.add((Object) new StickerSuggestionRule(AbstractC93744aC.A0q(abstractC38141kxA0E, "category", null), C0FA.A0J(abstractC38141kxA0E.A0G("rule"), null)));
            }
        }
        return C1C4.A01(builder);
    }
}
