package p000X;

import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.L7o */
/* loaded from: classes9.dex */
public interface InterfaceC44831L7o extends AutoCloseable {
    @NeverInline
    static int A00(InterfaceC44831L7o interfaceC44831L7o, int i) {
        return (int) interfaceC44831L7o.getLong(i);
    }

    static C31767EsJ A01(InterfaceC44831L7o interfaceC44831L7o, int i, int i2, int i3, int i4) {
        return new C31767EsJ(interfaceC44831L7o.getDouble(i2), interfaceC44831L7o.getDouble(i3), (int) interfaceC44831L7o.getLong(i4), 0, interfaceC44831L7o.getLong(i));
    }

    void ABk(int i, byte[] bArr);

    void ABm(int i, double d);

    void ABr(int i, long j);

    void ABs(int i);

    void ABy(int i, String str);

    boolean Ac8();

    String BIV(int i);

    boolean DD4();

    @Override // java.lang.AutoCloseable
    void close();

    byte[] getBlob(int i);

    int getColumnCount();

    String getColumnName(int i);

    double getDouble(int i);

    long getLong(int i);

    boolean isNull(int i);

    void reset();
}
