package p000X;

import java.io.ByteArrayInputStream;
import java.util.AbstractCollection;
import java.util.AbstractMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import redex.C$StoreFenceHelper;

/* renamed from: X.EFc */
/* loaded from: classes7.dex */
public abstract class AbstractC30253EFc {
    public C58972lH A00;

    public static int A06(AbstractC30253EFc abstractC30253EFc) {
        return abstractC30253EFc.A0j().A02;
    }

    public static int A07(AbstractC30253EFc abstractC30253EFc) {
        return abstractC30253EFc.A0i().A01;
    }

    public static C59112li A08(byte[] bArr) {
        ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(bArr);
        C5GC.A00(new C59112li(new C58972lH(byteArrayInputStream), -1L, -1L));
        int length = bArr.length;
        int iAvailable = length - byteArrayInputStream.available();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return new C59112li(new C58972lH(new ByteArrayInputStream(bArr, iAvailable, length - iAvailable)), -1L, -1L);
    }

    public static Boolean A09(AbstractC30253EFc abstractC30253EFc) {
        return Boolean.valueOf(abstractC30253EFc.A16());
    }

    public static Float A0A(AbstractC30253EFc abstractC30253EFc) {
        return Float.valueOf(abstractC30253EFc.A0e());
    }

    public static Integer A0B(AbstractC30253EFc abstractC30253EFc) {
        return Integer.valueOf(abstractC30253EFc.A0f());
    }

    public static Long A0C(AbstractC30253EFc abstractC30253EFc) {
        return Long.valueOf(abstractC30253EFc.A0g());
    }

    public static void A0D() {
        throw new C79233mE("Peeking into a list not supported, likely because it's sized");
    }

    public static void A0E() {
        throw new C79233mE("Peeking into a map not supported, likely because it's sized");
    }

    public static void A0F() {
        throw new C79233mE("Peeking into a set not supported, likely because it's sized");
    }

    public static void A0G(AbstractC30253EFc abstractC30253EFc, byte b, byte b2, int i) {
        abstractC30253EFc.A10(new C56341S1p(b, b2, i));
    }

    public static void A0H(AbstractC30253EFc abstractC30253EFc, Boolean bool) {
        abstractC30253EFc.A14(bool.booleanValue());
    }

    public static void A0I(AbstractC30253EFc abstractC30253EFc, Number number) {
        abstractC30253EFc.A0v(number.floatValue());
    }

    public static void A0J(AbstractC30253EFc abstractC30253EFc, Number number) {
        abstractC30253EFc.A0w(number.intValue());
    }

    public static void A0K(AbstractC30253EFc abstractC30253EFc, AbstractCollection abstractCollection) {
        abstractCollection.add(Long.valueOf(abstractC30253EFc.A0g()));
    }

    public static void A0L(AbstractC30253EFc abstractC30253EFc, AbstractCollection abstractCollection) {
        abstractCollection.add(abstractC30253EFc.A0l());
    }

    public static void A0M(AbstractC30253EFc abstractC30253EFc, AbstractMap abstractMap) {
        abstractMap.put(abstractC30253EFc.A0l(), abstractC30253EFc.A0l());
    }

    public static void A0N(AbstractC30253EFc abstractC30253EFc, AbstractMap abstractMap) {
        abstractMap.put(Integer.valueOf(abstractC30253EFc.A0f()), abstractC30253EFc.A0l());
    }

    public static void A0O(AbstractC30253EFc abstractC30253EFc, AbstractMap abstractMap) {
        abstractMap.put(abstractC30253EFc.A0l(), abstractC30253EFc.A17());
    }

    public static void A0P(AbstractC30253EFc abstractC30253EFc, Iterator it) {
        Map.Entry entry = (Map.Entry) it.next();
        abstractC30253EFc.A12((String) entry.getKey());
        abstractC30253EFc.A12((String) entry.getValue());
    }

    public static void A0Q(AbstractC30253EFc abstractC30253EFc, Iterator it) {
        abstractC30253EFc.A0x(((Number) it.next()).longValue());
    }

    public static void A0R(AbstractC30253EFc abstractC30253EFc, Iterator it) {
        Map.Entry entry = (Map.Entry) it.next();
        abstractC30253EFc.A12((String) entry.getKey());
        abstractC30253EFc.A15((byte[]) entry.getValue());
    }

    public static void A0S(AbstractC30253EFc abstractC30253EFc, Iterator it) {
        abstractC30253EFc.A12((String) it.next());
    }

    public static void A0T(AbstractC30253EFc abstractC30253EFc, Iterator it) {
        Map.Entry entry = (Map.Entry) it.next();
        abstractC30253EFc.A0w(((Number) entry.getKey()).intValue());
        abstractC30253EFc.A12((String) entry.getValue());
    }

    public static void A0U(AbstractC30253EFc abstractC30253EFc, List list) {
        abstractC30253EFc.A0z(new C83453u7(list.size(), (byte) 8));
    }

    public static void A0V(AbstractC30253EFc abstractC30253EFc, List list) {
        abstractC30253EFc.A0z(new C83453u7(list.size(), (byte) 10));
    }

    public static void A0W(AbstractC30253EFc abstractC30253EFc, List list) {
        abstractC30253EFc.A0z(new C83453u7(list.size(), (byte) 11));
    }

    public static void A0X(AbstractC30253EFc abstractC30253EFc, List list) {
        abstractC30253EFc.A0z(new C83453u7(list.size(), (byte) 12));
    }

    public static void A0Y(AbstractC30253EFc abstractC30253EFc, List list, byte b) {
        abstractC30253EFc.A0z(new C83453u7(list.size(), b));
    }

    public static void A0Z(AbstractC30253EFc abstractC30253EFc, Map map) {
        abstractC30253EFc.A10(new C56341S1p((byte) 11, (byte) 11, map.size()));
    }

    public static void A0a(AbstractC30253EFc abstractC30253EFc, Map map) {
        abstractC30253EFc.A10(new C56341S1p((byte) 8, (byte) 11, map.size()));
    }

    public static void A0b(AbstractC30253EFc abstractC30253EFc, Map map) {
        abstractC30253EFc.A10(new C56341S1p((byte) 11, (byte) 11, map.size()));
    }

    public abstract byte A0c();

    public abstract double A0d();

    public abstract float A0e();

    public abstract int A0f();

    public abstract long A0g();

    public abstract C58942lE A0h();

    public abstract C83453u7 A0i();

    public abstract C56341S1p A0j();

    public abstract C8NL A0k();

    public abstract String A0l();

    public abstract short A0m();

    public void A0n() {
        A0o();
    }

    public abstract void A0o();

    public abstract void A0p();

    public abstract void A0q();

    public abstract void A0r();

    public abstract void A0s();

    public abstract void A0t(byte b);

    public abstract void A0u(double d);

    public abstract void A0v(float f);

    public abstract void A0w(int i);

    public abstract void A0x(long j);

    public abstract void A0y(C58942lE c58942lE);

    public abstract void A0z(C83453u7 c83453u7);

    public abstract void A10(C56341S1p c56341S1p);

    public abstract void A11(C8NL c8nl);

    public abstract void A12(String str);

    public abstract void A13(short s);

    public abstract void A14(boolean z);

    public abstract void A15(byte[] bArr);

    public abstract boolean A16();

    public abstract byte[] A17();
}
