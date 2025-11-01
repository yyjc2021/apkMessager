package p000X;

import com.google.common.base.Enums;
import com.google.common.base.Optional;
import java.util.List;

/* loaded from: classes8.dex */
public interface L02 {
    static int A00(L02 l02, float f, int i) {
        return AbstractC41182JdW.A00(l02.Ap7(i, f));
    }

    static Optional A01(L02 l02, Class cls, String str, int i) {
        return Enums.getIfPresent(cls, l02.BGC(i, str));
    }

    static L02 A02(L02 l02) {
        return l02.B0l(32);
    }

    static String A03(L02 l02) {
        return l02.getString(33);
    }

    static String A04(L02 l02) {
        return l02.getString(35);
    }

    static String A05(L02 l02) {
        return l02.getString(36);
    }

    static String A06(L02 l02) {
        return l02.getString(38);
    }

    static String A07(L02 l02) {
        return l02.getString(40);
    }

    static String A08(L02 l02, String str, int i) {
        String strBGC = l02.BGC(i, str);
        C24750yX.A0C(strBGC);
        return strBGC;
    }

    static List A09(L02 l02) {
        return l02.AeZ(32);
    }

    InterfaceC44369KvX ACq();

    List AeZ(int i);

    int Aeo();

    int Af3(InterfaceC44388Kvr interfaceC44388Kvr, int i, int i2, int i3);

    InterfaceC44543KyP AnO(int i);

    float Ap7(int i, float f);

    List Av5();

    List AwH(int i);

    L02 B0l(int i);

    InterfaceC44570Kyq BEt();

    String BGC(int i, String str);

    int BGX();

    Object BLy(int i);

    boolean DFs(InterfaceC44368KvW interfaceC44368KvW);

    boolean getBoolean(int i, boolean z);

    String getId();

    int getInt(int i, int i2);

    long getLong(int i, long j);

    String getString(int i);
}
