package p000X;

import java.util.List;

/* renamed from: X.HLh */
/* loaded from: classes7.dex */
public final class C36257HLh extends C79363mS {
    public final List missingFields;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C36257HLh(String str, Throwable th, List list) {
        super(str, th);
        C24750yX.A0G(list, 1);
        this.missingFields = list;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public C36257HLh(String str, List list) {
        String str2;
        boolean zA1Z = AbstractC22357AkI.A1Z(str);
        int size = list.size();
        StringBuilder sbA0k = AnonymousClass001.A0k();
        if (size == zA1Z) {
            sbA0k.append("Field '");
            sbA0k.append((String) C18N.A0p(list));
            sbA0k.append("' is required for type with serial name '");
            sbA0k.append(str);
            str2 = "', but it was missing";
        } else {
            sbA0k.append("Fields ");
            sbA0k.append(list);
            sbA0k.append(" are required for type with serial name '");
            sbA0k.append(str);
            str2 = "', but they were missing";
        }
        super(AnonymousClass001.A0e(str2, sbA0k), null);
        this.missingFields = list;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C36257HLh(String str, String str2) {
        super(AbstractC10760Rg.A12("Field '", str, "' is required for type with serial name '", str2, "', but it was missing"), null);
        C24750yX.A0G(str2, 2);
        List listA07 = C24750yX.A07(str);
        this.missingFields = listA07;
    }
}
