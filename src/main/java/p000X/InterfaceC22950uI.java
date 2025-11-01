package p000X;

import dalvik.annotation.optimization.NeverInline;
import java.util.Map;

/* renamed from: X.0uI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public interface InterfaceC22950uI {
    void BuH(String str, Map map);

    void BuI(InterfaceC12750aj interfaceC12750aj);

    void C3q(String str, Throwable th, Map map);

    void CJe(int i, Map map);

    int CJf(String str);

    int CJg(String str, int i);

    void CJh(int i, String str);

    void CaA(String str);

    void Cvv(String str);

    void D3Y(long j);

    @NeverInline
    static void A00(InterfaceC22950uI interfaceC22950uI, Object obj, Throwable th) {
        interfaceC22950uI.C3q(obj.toString(), th, null);
    }

    @NeverInline
    static void A01(String str, Throwable th) {
        AbstractC23000uN.A00().C3q(str, th, null);
    }
}
