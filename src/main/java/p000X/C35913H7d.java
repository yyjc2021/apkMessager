package p000X;

import com.google.common.base.Function;

/* renamed from: X.H7d, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C35913H7d implements Function {
    public static final C35913H7d A00 = new C35913H7d();

    @Override // com.google.common.base.Function
    public /* bridge */ /* synthetic */ Object apply(Object obj) {
        C31670EqX c31670EqX;
        HT4 ht4 = (HT4) obj;
        if ((ht4 != null ? ht4.A0U(C31463En2.class, -821926710) : null) == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        HT4 ht4A0P = ECF.A0P(ht4, C31463En2.class, -821926710);
        if (ht4A0P != null && (c31670EqX = (C31670EqX) AbstractC165607oQ.A0H(ht4A0P, C31670EqX.class, -1526263371, 1084458792)) != null && c31670EqX.A0w() != null) {
            C31464En3 c31464En3A0w = c31670EqX.A0w();
            if (c31464En3A0w == null) {
                throw AnonymousClass001.A0P("Required value was null.");
            }
            C183288jr c183288jrA00 = AbstractC33461Fq0.A00(c31464En3A0w);
            if (c183288jrA00 != null) {
                return c183288jrA00;
            }
        }
        throw AnonymousClass001.A0P("Required value was null.");
    }
}
