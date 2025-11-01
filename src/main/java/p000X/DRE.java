package p000X;

import android.view.View;
import kotlin.jvm.functions.Function1;

/* loaded from: classes6.dex */
public final class DRE implements UBW {

    /* renamed from: $t */
    public final int f1281$t;
    public final Object A00;
    public final boolean A01;

    public DRE(int i, Object obj, boolean z) {
        this.f1281$t = i;
        this.A00 = obj;
        this.A01 = z;
    }

    @Override // p000X.UBW
    public final void onClick(View view) {
        String str;
        Function1 function1;
        boolean z;
        switch (this.f1281$t) {
            case 0:
                C27089Cog c27089Cog = (C27089Cog) this.A00;
                boolean z2 = !this.A01;
                C40295J8q c40295J8q = c27089Cog.A01.A01;
                if (c40295J8q != null) {
                    c40295J8q.A01(z2, true);
                    return;
                } else {
                    str = "flmEffectConsentController";
                    break;
                }
            case 1:
                function1 = ((C24461BgA) this.A00).A03;
                z = !this.A01;
                AbstractC165617oR.A1Z(function1, z);
                return;
            case 2:
                C27437Cv5 c27437Cv5 = (C27437Cv5) this.A00;
                boolean z3 = !this.A01;
                DAX dax = (DAX) C272118f.A01(83060);
                C23337B4h c23337B4h = c27437Cv5.A00;
                int i = C23337B4h.A0i;
                if (c23337B4h.A00 == null) {
                    str = "fbUserSession";
                    break;
                } else {
                    String strValueOf = String.valueOf(c23337B4h.A0A);
                    String str2 = c23337B4h.A0G;
                    String str3 = c23337B4h.A0K;
                    String str4 = c23337B4h.A0E;
                    if (str4 != null) {
                        dax.A0B(strValueOf, str2, str3, str4.equals("CHAT_SUGGESTION") ? "chat_suggestion_bottom_sheet" : "chat_creation_sheet", z3);
                        c23337B4h.A0O = z3;
                        C23337B4h.A08(c23337B4h);
                        return;
                    }
                    str = "channelEditingVersion";
                    break;
                }
            case 3:
                C26794Cjf c26794Cjf = (C26794Cjf) this.A00;
                Boolean boolA0q = AbstractC22353AkE.A0q(this.A01);
                C23334B4e c23334B4e = c26794Cjf.A00;
                c23334B4e.A05 = boolA0q;
                C23334B4e.A01(c23334B4e.A00, c23334B4e);
                return;
            default:
                function1 = (Function1) this.A00;
                z = this.A01;
                AbstractC165617oR.A1Z(function1, z);
                return;
        }
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }
}
