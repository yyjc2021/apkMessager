package p000X;

import java.util.List;
import redex.C$StoreFenceHelper;

/* loaded from: classes6.dex */
public final class C05 extends CVD {
    public C05(EnumC25883CId enumC25883CId, Boolean bool, String str, String str2, String str3, List list) {
        C24750yX.A0G(str2, 2);
        this.A05 = str;
        this.A03 = str2;
        this.A04 = str3;
        this.A02 = null;
        this.A06 = list;
        this.A01 = bool;
        this.A00 = enumC25883CId;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        if (list.isEmpty() || list.size() > 4) {
            throw AnonymousClass001.A0P("Buttons list should not be empty and can have at most 4 items");
        }
    }
}
