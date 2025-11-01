package p000X;

import com.google.common.base.Function;

/* loaded from: classes9.dex */
public final class O49 implements Function {
    public static final O49 A00 = new O49();

    @Override // com.google.common.base.Function
    public /* bridge */ /* synthetic */ Object apply(Object obj) {
        String strA04;
        C79183m8 c79183m8 = (C79183m8) obj;
        if (c79183m8 == null || (strA04 = c79183m8.result.A04()) == null) {
            strA04 = "";
        }
        return new C40746JQq(new OKO(0, "", strA04), null);
    }
}
