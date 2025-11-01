package p000X;

import com.facebook.pages.app.commshub.suggestions.model.ContextualSuggestionActionExtraModel;
import com.facebook.pages.app.commshub.suggestions.model.ContextualSuggestionModel;
import com.google.common.base.Function;
import java.util.HashSet;
import redex.C$StoreFenceHelper;

/* loaded from: classes7.dex */
public final class H77 implements Function {
    public final /* synthetic */ String A00;
    public final /* synthetic */ String A01;
    public final /* synthetic */ String A02;

    public H77(String str, String str2, String str3) {
        this.A01 = str;
        this.A00 = str2;
        this.A02 = str3;
    }

    @Override // com.google.common.base.Function
    public /* bridge */ /* synthetic */ Object apply(Object obj) {
        HT4 ht4;
        HT4 ht4A0J;
        HT4 ht4A0O;
        HT4 ht4A0J2;
        HT4 ht4A0O2;
        HT4 ht42 = (HT4) obj;
        String strA0t = null;
        if (ht42 == null || (ht4 = (HT4) C18N.A0p(AbstractC165607oQ.A0x(ht42, C31462En1.class, 1197722116, 2062397372))) == null || (ht4A0J = C18N.A0J(ht4, C31461En0.class, -340323263, -308201074)) == null || (ht4A0O = AbstractC22353AkE.A0O(ht4A0J, C31460Emz.class, 645370618, -797562815, 1500786047)) == null) {
            return null;
        }
        HashSet hashSetA0x = AnonymousClass001.A0x();
        String strA0l = ht4A0O.A0l();
        String strA0t2 = ht4A0O.A0t(405650525);
        String strA0t3 = ht4A0O.A0t(1246912830);
        String strA0t4 = ht4A0O.A0t(-248991273);
        String strA0t5 = ht4A0O.A0t(-1524076916);
        String strA0t6 = ht4A0O.A0t(-877823864);
        MII mii = MII.UNSET_OR_UNRECOGNIZED_ENUM_VALUE;
        MII mii2 = (MII) ht4A0O.A0h(mii, 1583758243);
        if (mii2 == null) {
            mii2 = mii;
        }
        HashSet hashSetA0e = AbstractC93764aE.A0e("suggestionType", hashSetA0x, hashSetA0x);
        String strA0t7 = ht4A0O.A0t(1852205027);
        String str = this.A01;
        String str2 = this.A00;
        String str3 = this.A02;
        HT4 ht4A0J3 = C18N.A0J(ht4A0O, C31459Emy.class, 1143022732, -1678295687);
        if (ht4A0J3 != null && (ht4A0J2 = C18N.A0J(ht4A0J3, C31458Emx.class, -1289032093, 539676919)) != null && (ht4A0O2 = AbstractC22353AkE.A0O(ht4A0J2, C31457Emw.class, -763389537, -25853402, 391487127)) != null) {
            strA0t = ht4A0O2.A0t(-676226711);
        }
        ContextualSuggestionActionExtraModel contextualSuggestionActionExtraModel = new ContextualSuggestionActionExtraModel();
        contextualSuggestionActionExtraModel.A00 = strA0t;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return new ContextualSuggestionModel(mii2, contextualSuggestionActionExtraModel, strA0t7, strA0t6, strA0l, str2, strA0t3, strA0t4, strA0t5, strA0t2, str, str3, hashSetA0e);
    }
}
