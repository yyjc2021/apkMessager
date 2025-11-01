package p000X;

import com.google.common.cache.LocalCache$Segment;

/* renamed from: X.1Ws */
/* loaded from: classes2.dex */
public abstract class C1Ws extends Enum {
    public static final C1Ws[] A00 = {new C62382s8(0), new C62382s8(1), new C62382s8(2), new C62382s8(3), new C62382s8(4), new C62382s8(5), new C62382s8(6), new C62382s8(7)};
    C1Ws EF3;

    public C1Ws(String $enum$name, int $enum$ordinal) {
        super($enum$name, $enum$ordinal);
    }

    public static void A00(AnonymousClass441 original, AnonymousClass441 newEntry) {
        newEntry.Cvw(original.AWv());
        AnonymousClass441 anonymousClass441B7F = original.B7F();
        anonymousClass441B7F.D1m(newEntry);
        newEntry.D3V(anonymousClass441B7F);
        AnonymousClass441 anonymousClass441B1y = original.B1y();
        newEntry.D1m(anonymousClass441B1y);
        anonymousClass441B1y.D3V(newEntry);
        EnumC54762cJ enumC54762cJ = EnumC54762cJ.A01;
        original.D1m(enumC54762cJ);
        original.D3V(enumC54762cJ);
    }

    public abstract AnonymousClass441 A01(LocalCache$Segment segment, AnonymousClass441 key, Object hash, int next);
}
