package p000X;

import android.util.SparseArray;
import com.facebook.secure.strictmodedi.StrictModeDI;
import java.nio.ByteBuffer;
import java.nio.IntBuffer;
import java.util.Map;

/* renamed from: X.05l, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C062905l implements InterfaceC09760Mm {
    public final SparseArray A00 = new SparseArray();
    public final C05P A01;
    public final IntBuffer A02;
    public final InterfaceC12750aj A03;
    public final C062705j A04;

    @Override // p000X.InterfaceC09760Mm
    public synchronized void Cn7(int i, int i2, String str, int i3) {
        C0KS c0ks;
        if (A00(str, Integer.valueOf(i3))) {
            C062705j c062705j = this.A04;
            if (str == null) {
                str = "";
            }
            Map map = c062705j.A03.A04;
            if (map != null && (c0ks = (C0KS) map.get(str)) != null) {
                ByteBuffer byteBuffer = c062705j.A05;
                byteBuffer.putInt(0, i3);
                byte[] bArrArray = byteBuffer.array();
                C24750yX.A0C(bArrArray);
                C062705j.A00(c062705j, c0ks, bArrArray, i2);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0, types: [java.lang.StringBuilder] */
    /* JADX WARN: Type inference failed for: r1v3, types: [java.lang.CharSequence] */
    @Override // p000X.InterfaceC09760Mm
    public synchronized void Cn8(int i, int i2, String str, String str2) {
        C0KS c0ks;
        Object sb;
        InterfaceC25060zl interfaceC25060zl;
        if (A00(str, str2)) {
            C062705j c062705j = this.A04;
            if (str == null) {
                str = "";
            }
            InterfaceC12750aj interfaceC12750aj = this.A03;
            C05P c05p = c062705j.A03;
            Map map = c05p.A04;
            if (map != null && (c0ks = (C0KS) map.get(str)) != null && (c0ks instanceof C05J)) {
                C05J c05j = (C05J) c0ks;
                if (str2 == null) {
                    str2 = StrictModeDI.empty;
                }
                int i3 = c05j.A00;
                if (str2.length() > i3) {
                    C066307b c066307bA09 = AbstractC066207a.A09(0, i3);
                    str2 = str2.substring(c066307bA09.A00, c066307bA09.A01 + 1);
                    C24750yX.A0C(str2);
                    if (interfaceC12750aj != null && (interfaceC25060zl = (InterfaceC25060zl) interfaceC12750aj.get()) != null) {
                        interfaceC25060zl.CqZ(c05p.A01, c05j.A03, str2);
                    }
                }
                int length = str2.length();
                if (i3 <= length) {
                    sb = str2.subSequence(0, length);
                } else {
                    sb = new StringBuilder(i3);
                    sb.append(str2);
                    int i4 = i3 - length;
                    int i5 = 1;
                    if (1 <= i4) {
                        while (true) {
                            sb.append(' ');
                            if (i5 == i4) {
                                break;
                            } else {
                                i5++;
                            }
                        }
                    }
                }
                byte[] bytes = sb.toString().getBytes(AnonymousClass062.A05);
                C24750yX.A0C(bytes);
                C062705j.A00(c062705j, c0ks, bytes, i2);
            }
        }
    }

    @Override // p000X.InterfaceC09760Mm
    public synchronized void Cn9(int i, int i2) {
        CnA(i, i2);
    }

    @Override // p000X.InterfaceC09760Mm
    public synchronized void CnA(int i, int i2) {
        this.A04.A01(i2);
        SparseArray sparseArray = this.A00;
        boolean z = sparseArray.get(i2) != null;
        sparseArray.remove(i2);
        if (z) {
            IntBuffer intBuffer = this.A02;
            intBuffer.put(0, intBuffer.get(0) - 1);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0045 A[Catch: all -> 0x0059, TryCatch #0 {, blocks: (B:4:0x0003, B:6:0x0009, B:8:0x0010, B:10:0x0018, B:11:0x001a, B:13:0x0022, B:15:0x002a, B:17:0x0032, B:19:0x0045, B:21:0x0049, B:23:0x0051), top: B:29:0x0003 }] */
    @Override // p000X.InterfaceC09760Mm
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public synchronized void CnB(int i, int i2, String str, long j) {
        InterfaceC25060zl interfaceC25060zl;
        C0KS c0ks;
        if (str != null) {
            C05P c05p = this.A01;
            Map map = c05p.A04;
            if (map == null || !map.containsKey(str)) {
                InterfaceC12750aj interfaceC12750aj = this.A03;
                if (interfaceC12750aj != null && (interfaceC25060zl = (InterfaceC25060zl) interfaceC12750aj.get()) != null) {
                    interfaceC25060zl.CqW(c05p.A01, str, "pointName is not in schema definition");
                }
            } else {
                C0KS c0ks2 = (C0KS) map.get(str);
                if (C24750yX.areEqual(c0ks2 != null ? c0ks2.A02 : null, Long.class)) {
                    C062705j c062705j = this.A04;
                    Map map2 = c062705j.A03.A04;
                    if (map2 != null && (c0ks = (C0KS) map2.get(str)) != null) {
                        ByteBuffer byteBuffer = c062705j.A06;
                        byteBuffer.putLong(0, j);
                        byte[] bArrArray = byteBuffer.array();
                        C24750yX.A0C(bArrArray);
                        C062705j.A00(c062705j, c0ks, bArrArray, i2);
                    }
                }
            }
        }
    }

    @Override // p000X.InterfaceC09760Mm
    public synchronized void CnC(int i, int i2, boolean z) {
        InterfaceC25060zl interfaceC25060zl;
        SparseArray sparseArray = this.A00;
        if (sparseArray.get(i2) == null) {
            C062705j c062705j = this.A04;
            int i3 = c062705j.A01;
            while (true) {
                ByteBuffer byteBuffer = c062705j.A04;
                if (byteBuffer.limit() <= i3) {
                    int iLimit = byteBuffer.limit();
                    c062705j.A01 = iLimit;
                    byteBuffer.position(iLimit);
                    InterfaceC12750aj interfaceC12750aj = this.A03;
                    if (interfaceC12750aj != null && (interfaceC25060zl = (InterfaceC25060zl) interfaceC12750aj.get()) != null) {
                        C05P c05p = this.A01;
                        interfaceC25060zl.CqY(c05p.A01, c05p.A03, c05p.A02);
                    }
                } else if (byteBuffer.get(i3) == 1) {
                    i3 += c062705j.A02;
                    byteBuffer.position(i3);
                } else {
                    c062705j.A01 = i3;
                    byteBuffer.position(i3);
                    int iPosition = byteBuffer.position();
                    byteBuffer.putInt(iPosition + 1, i2);
                    byteBuffer.put(iPosition, (byte) 1);
                    if (c062705j.A00 < iPosition) {
                        c062705j.A00 = iPosition;
                    }
                }
            }
            sparseArray.put(i2, Boolean.valueOf(z));
            int size = sparseArray.size();
            IntBuffer intBuffer = this.A02;
            intBuffer.put(0, size);
            if (intBuffer.get(1) < size) {
                intBuffer.put(1, size);
            }
        }
    }

    @Override // p000X.InterfaceC09760Mm
    public synchronized void CnD() {
        SparseArray sparseArray = new SparseArray();
        SparseArray sparseArray2 = this.A00;
        int size = sparseArray2.size();
        for (int i = 0; i < size; i++) {
            if (AnonymousClass001.A1U(sparseArray2.valueAt(i))) {
                sparseArray.put(sparseArray2.keyAt(i), sparseArray2.valueAt(i));
            }
        }
        int size2 = sparseArray.size();
        if (size2 == this.A01.A02) {
            C062705j c062705j = this.A04;
            c062705j.A04.clear();
            c062705j.A00 = -1;
            c062705j.A01 = 0;
            sparseArray2.clear();
        } else {
            int size3 = sparseArray.size();
            for (int i2 = 0; i2 < size3; i2++) {
                int iKeyAt = sparseArray.keyAt(i2);
                this.A04.A01(iKeyAt);
                sparseArray2.remove(iKeyAt);
            }
        }
        IntBuffer intBuffer = this.A02;
        intBuffer.put(0, intBuffer.get(0) - size2);
    }

    @Override // p000X.InterfaceC09760Mm
    public synchronized void CnE(int i, int i2, boolean z) {
        SparseArray sparseArray = this.A00;
        if (sparseArray.get(i2) != null) {
            sparseArray.put(i2, Boolean.valueOf(z));
        }
    }

    private final boolean A00(String str, Object obj) {
        InterfaceC25060zl interfaceC25060zl;
        Map map;
        C0KS c0ks;
        if (str != null && (map = this.A01.A04) != null && map.containsKey(str) && (c0ks = (C0KS) map.get(str)) != null) {
            Class cls = c0ks.A02;
            if (obj == null ? cls.equals(String.class) : C24750yX.areEqual(obj.getClass(), cls)) {
                return true;
            }
        }
        InterfaceC12750aj interfaceC12750aj = this.A03;
        if (interfaceC12750aj != null && (interfaceC25060zl = (InterfaceC25060zl) interfaceC12750aj.get()) != null) {
            interfaceC25060zl.CqW(this.A01.A01, str, "annotation key not matches schema definition");
        }
        return false;
    }

    public C062905l(C062705j c062705j, C05P c05p, IntBuffer intBuffer, InterfaceC12750aj interfaceC12750aj) {
        this.A01 = c05p;
        this.A02 = intBuffer;
        this.A04 = c062705j;
        this.A03 = interfaceC12750aj;
    }

    @Override // p000X.InterfaceC09760Mm
    public void D3k(C0N2 c0n2) {
    }
}
