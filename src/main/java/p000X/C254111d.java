package p000X;

import kotlin.jvm.functions.Function1;

/* renamed from: X.11d, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C254111d implements C0RO, Function1 {

    /* renamed from: $t */
    public final int f22$t;

    public C254111d(int i) {
        this.f22$t = i;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        Object obj2;
        String str;
        String str2;
        switch (this.f22$t) {
            case 0:
                str = "    ";
                String str3 = (String) obj;
                C24750yX.A0G(str3, 1);
                boolean zA0Q = AbstractC18130li.A0Q(str3);
                str2 = str3;
                if (zA0Q) {
                    int length = str3.length();
                    obj2 = str3;
                    return length < "    ".length() ? "    " : obj2;
                }
                return AbstractC10760Rg.A0Z(str, str2);
            case 1:
                C24750yX.A0G(obj, 0);
                obj2 = obj;
            default:
                str = "";
                String str4 = (String) obj;
                C24750yX.A0G(str4, 1);
                str2 = str4;
                return AbstractC10760Rg.A0Z(str, str2);
        }
    }
}
