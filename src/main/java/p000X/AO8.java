package p000X;

import com.google.common.base.Function;

/* loaded from: classes5.dex */
public final class AO8 implements Function {
    public static final AO8 A00 = new AO8();

    @Override // com.google.common.base.Function
    public /* bridge */ /* synthetic */ Object apply(Object obj) {
        C4GG c4ggA0e = C18N.A0e(((C2C1) obj).A02);
        int i = 0;
        while (c4ggA0e.hasNext()) {
            if (C18N.A0Z(c4ggA0e).A1h) {
                i++;
            }
        }
        return Integer.valueOf(i);
    }
}
