package p000X;

import android.graphics.BitmapFactory;
import android.graphics.ColorSpace;
import java.io.Closeable;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* renamed from: X.2CF */
/* loaded from: classes2.dex */
public final class C2CF implements Closeable, InterfaceC875545r {
    public static boolean A0E;
    public int A00;
    public int A01;
    public int A02;
    public int A03;
    public int A04;
    public int A05;
    public ColorSpace A06;
    public C2Da A07;
    public C3La A08;
    public String A09;
    public boolean A0A;
    public final InterfaceC90384Js A0B;
    public final C2D2 A0C;
    public final Map A0D;

    public C2CF(C2D2 c2d2) {
        this.A07 = C2Da.A02;
        this.A02 = -1;
        this.A00 = 0;
        this.A05 = -1;
        this.A01 = -1;
        this.A03 = 1;
        this.A04 = -1;
        this.A0D = new HashMap();
        C0CO.A01(Boolean.valueOf(C2D2.A06(c2d2)));
        this.A0C = c2d2.A07();
        this.A0B = null;
    }

    public static final int A00(InputStream inputStream, int i, boolean z) throws IOException {
        int i2;
        int i3 = 0;
        for (int i4 = 0; i4 < i; i4++) {
            int i5 = inputStream.read();
            if (i5 == -1) {
                throw AnonymousClass001.A0H("no more bytes");
            }
            if (z) {
                i2 = (i5 & 255) << (i4 * 8);
            } else {
                i3 <<= 8;
                i2 = i5 & 255;
            }
            i3 |= i2;
        }
        return i3;
    }

    public static C2CF A01(C2CF c2cf) throws IOException {
        C2CF c2cf2;
        InterfaceC90384Js interfaceC90384Js = c2cf.A0B;
        if (interfaceC90384Js == null) {
            C2D2 c2d2A02 = C2D2.A02(c2cf.A0C);
            if (c2d2A02 == null) {
                c2cf2 = null;
            } else {
                try {
                    c2cf2 = new C2CF(c2d2A02);
                } catch (Throwable th) {
                    c2d2A02.close();
                    throw th;
                }
            }
            C2D2.A04(c2d2A02);
            if (c2cf2 != null) {
            }
            return c2cf2;
        }
        c2cf2 = new C2CF(interfaceC90384Js, c2cf.A04);
        c2cf2.A08(c2cf);
        return c2cf2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:243:0x0183  */
    /* JADX WARN: Type inference failed for: r4v7, types: [java.io.InputStream] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void A02() throws IOException {
        int iA06;
        C03R c03r;
        int iA00;
        int iA002;
        Class<C93884aR> cls;
        String str;
        C03R c03r2;
        C2Da c2DaA00 = C2E4.A03.A00(A06());
        this.A07 = c2DaA00;
        if (C2E0.A00(c2DaA00)) {
            iA06 = A06();
            if (iA06 == 0) {
                c03r = null;
            } else {
                byte[] bArr = new byte[4];
                c03r = null;
                try {
                    try {
                        iA06.read(bArr);
                        if (A04("RIFF", bArr)) {
                            iA06.read();
                            iA06.read();
                            iA06.read();
                            iA06.read();
                            iA06.read(bArr);
                            if (A04("WEBP", bArr)) {
                                iA06.read(bArr);
                                StringBuilder sb = new StringBuilder();
                                int i = 0;
                                do {
                                    sb.append((char) (bArr[i] & 65535));
                                    i++;
                                } while (i < 4);
                                String string = sb.toString();
                                C24750yX.A0C(string);
                                int iHashCode = string.hashCode();
                                if (iHashCode != 2640674) {
                                    if (iHashCode != 2640718) {
                                        if (iHashCode == 2640730 && string.equals("VP8X")) {
                                            iA06.skip(8L);
                                            c03r2 = new C03R(Integer.valueOf((((iA06.read() & 255) << 16) | ((iA06.read() & 255) << 8) | (iA06.read() & 255)) + 1), Integer.valueOf((((iA06.read() & 255) << 16) | ((iA06.read() & 255) << 8) | (iA06.read() & 255)) + 1));
                                            c03r = c03r2;
                                        }
                                    } else if (string.equals("VP8L")) {
                                        iA06.read();
                                        iA06.read();
                                        iA06.read();
                                        iA06.read();
                                        if ((iA06.read() & 255) == 47) {
                                            int i2 = iA06.read() & 255;
                                            int i3 = iA06.read() & 255;
                                            c03r2 = C18O.A0y(Integer.valueOf((i2 | ((i3 & 63) << 8)) + 1), ((((iA06.read() & 255) & 15) << 10) | ((iA06.read() & 255) << 2) | ((i3 & 192) >> 6)) + 1);
                                        } else {
                                            c03r2 = null;
                                        }
                                        c03r = c03r2;
                                    }
                                } else if (string.equals("VP8 ")) {
                                    iA06.skip(7L);
                                    int i4 = iA06.read() & 255;
                                    int i5 = iA06.read() & 255;
                                    int i6 = iA06.read() & 255;
                                    if (i4 == 157 && i5 == 1 && i6 == 42) {
                                        c03r2 = new C03R(Integer.valueOf(((iA06.read() & 255) << 8) | (iA06.read() & 255)), Integer.valueOf(((iA06.read() & 255) << 8) | (iA06.read() & 255)));
                                    }
                                    c03r = c03r2;
                                }
                            }
                        }
                    } catch (IOException e) {
                        e.printStackTrace();
                    }
                    try {
                        iA06.close();
                    } catch (IOException e2) {
                        e2.printStackTrace();
                    }
                    if (c03r != null) {
                        this.A05 = ((Number) c03r.first).intValue();
                        this.A01 = ((Number) c03r.second).intValue();
                    }
                } catch (Throwable th) {
                    try {
                        iA06.close();
                        throw th;
                    } catch (IOException e3) {
                        e3.printStackTrace();
                        throw th;
                    }
                }
            }
        } else {
            try {
                iA06 = A06();
                try {
                    if (iA06 == 0) {
                        throw AnonymousClass001.A0O();
                    }
                    ByteBuffer byteBufferA03 = C2CG.A03();
                    BitmapFactory.Options options = new BitmapFactory.Options();
                    options.inJustDecodeBounds = true;
                    try {
                        options.inTempStorage = byteBufferA03.array();
                        if (C2CG.A00) {
                            try {
                                BitmapFactory.decodeStream(iA06, null, options);
                            } catch (IllegalArgumentException unused) {
                            }
                        } else {
                            BitmapFactory.decodeStream(iA06, null, options);
                        }
                        ColorSpace colorSpace = options.outColorSpace;
                        int i7 = options.outWidth;
                        int i8 = options.outHeight;
                        c03r = (i7 == -1 || i8 == -1) ? null : new C03R(Integer.valueOf(i7), Integer.valueOf(i8));
                        C2CG.A04(byteBufferA03);
                        this.A06 = colorSpace;
                        if (c03r != null) {
                            this.A05 = ((Integer) c03r.first).intValue();
                            this.A01 = ((Integer) c03r.second).intValue();
                        }
                        try {
                            iA06.close();
                        } catch (IOException unused2) {
                        }
                    } catch (Throwable th2) {
                        C2CG.A04(byteBufferA03);
                        throw th2;
                    }
                } finally {
                }
            } catch (Throwable th3) {
                throw th3;
            }
        }
        if (c2DaA00 == C2E0.A07 && this.A02 == -1) {
            if (c03r == null) {
                return;
            }
            InputStream inputStreamA06 = A06();
            boolean z = false;
            C24750yX.A0G(inputStreamA06, 0);
            iA06 = 0;
            iA06 = 0;
            iA06 = 0;
            iA06 = 0;
            iA06 = 0;
            iA06 = 0;
            iA06 = 0;
            while (true) {
                if (A00(inputStreamA06, 1, false) != 255) {
                    break;
                }
                do {
                    iA002 = A00(inputStreamA06, 1, false);
                } while (iA002 == 255);
                if (iA002 == 225) {
                    int iA003 = A00(inputStreamA06, 2, false) - 2;
                    if (iA003 > 6) {
                        int iA004 = A00(inputStreamA06, 4, false);
                        int i9 = iA003 - 4;
                        int iA005 = A00(inputStreamA06, 2, false);
                        int i10 = i9 - 2;
                        if (iA004 == 1165519206 && iA005 == 0 && i10 != 0) {
                            int iA006 = 0;
                            if (i10 > 8) {
                                int iA007 = A00(inputStreamA06, 4, false);
                                int i11 = i10 - 4;
                                if (iA007 != 1229531648) {
                                    if (iA007 != 1296891946) {
                                        cls = C93884aR.class;
                                        str = "Invalid TIFF header";
                                    }
                                    AbstractC17300kB.A00(cls, str);
                                } else {
                                    z = true;
                                }
                                int iA008 = A00(inputStreamA06, 4, z);
                                int i12 = i11 - 4;
                                if (iA008 < 8 || iA008 - 8 > i12) {
                                    cls = C93884aR.class;
                                    str = "Invalid offset";
                                    AbstractC17300kB.A00(cls, str);
                                } else {
                                    int i13 = iA008 - 8;
                                    if (i12 != 0 && i13 <= i12) {
                                        inputStreamA06.skip(i13);
                                        int i14 = i12 - i13;
                                        if (i14 >= 14) {
                                            int iA009 = A00(inputStreamA06, 2, z);
                                            int i15 = i14 - 2;
                                            while (true) {
                                                int i16 = iA009 - 1;
                                                if (iA009 <= 0 || i15 < 12) {
                                                    break;
                                                }
                                                int i17 = i15 - 2;
                                                if (A00(inputStreamA06, 2, z) != 274) {
                                                    inputStreamA06.skip(10L);
                                                    i15 = i17 - 10;
                                                    iA009 = i16;
                                                } else if (i17 >= 10 && A00(inputStreamA06, 2, z) == 3 && A00(inputStreamA06, 4, z) == 1) {
                                                    iA006 = A00(inputStreamA06, 2, z);
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                            iA06 = iA006;
                        }
                    }
                } else if (iA002 != 1 && iA002 != 216) {
                    if (iA002 == 217 || iA002 == 218) {
                        break;
                    } else {
                        inputStreamA06.skip(A00(inputStreamA06, 2, false) - 2);
                    }
                }
            }
        } else {
            if (c2DaA00 != C2E0.A05 || this.A02 != -1) {
                if (this.A02 == -1) {
                    iA00 = 0;
                    this.A02 = iA00;
                }
                return;
            }
            InputStream inputStreamA062 = A06();
            iA06 = 0;
            if (inputStreamA062 != null) {
                iA06 = new C54098Qox(inputStreamA062).A0V(AbstractC36434HSp.A00(2), 1);
            }
        }
        this.A00 = iA06;
        iA00 = C93884aR.A00(iA06);
        this.A02 = iA00;
    }

    public static void A03(C2CF c2cf) throws IOException {
        if (c2cf.A05 < 0 || c2cf.A01 < 0) {
            c2cf.A07();
        }
    }

    public static final boolean A04(String str, byte[] bArr) {
        if (4 != str.length()) {
            return false;
        }
        Iterable c066307b = new C066307b(0, 3);
        if (!(c066307b instanceof Collection) || !((Collection) c066307b).isEmpty()) {
            Iterator it = c066307b.iterator();
            while (it.hasNext()) {
                int iA00 = ((AbstractC09700Me) it).A00();
                if (((byte) str.charAt(iA00)) != bArr[iA00]) {
                    return false;
                }
            }
        }
        return true;
    }

    public int A05() {
        C2D2 c2d2 = this.A0C;
        if (c2d2 == null) {
            return this.A04;
        }
        c2d2.A09();
        return ((InterfaceC76753fy) c2d2.A09()).size();
    }

    public InputStream A06() {
        InterfaceC90384Js interfaceC90384Js = this.A0B;
        if (interfaceC90384Js != null) {
            return (InputStream) interfaceC90384Js.get();
        }
        C2D2 c2d2A02 = C2D2.A02(this.A0C);
        if (c2d2A02 == null) {
            return null;
        }
        try {
            return new C54342bY((InterfaceC76753fy) c2d2A02.A09());
        } finally {
            c2d2A02.close();
        }
    }

    public void A07() throws IOException {
        if (!A0E) {
            A02();
        } else {
            if (this.A0A) {
                return;
            }
            A02();
            this.A0A = true;
        }
    }

    public void A08(C2CF c2cf) throws IOException {
        A03(c2cf);
        this.A07 = c2cf.A07;
        A03(c2cf);
        this.A05 = c2cf.A05;
        A03(c2cf);
        this.A01 = c2cf.A01;
        A03(c2cf);
        this.A02 = c2cf.A02;
        A03(c2cf);
        this.A00 = c2cf.A00;
        this.A03 = c2cf.A03;
        this.A04 = c2cf.A05();
        this.A08 = c2cf.A08;
        A03(c2cf);
        this.A06 = c2cf.A06;
        this.A0A = c2cf.A0A;
        Ck5(c2cf.A0D);
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x000e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public synchronized boolean A09() {
        boolean z;
        if (!C2D2.A06(this.A0C)) {
            z = this.A0B != null;
        }
        return z;
    }

    public boolean A0A(int i) {
        C2Da c2Da = this.A07;
        if ((c2Da != C2E0.A07 && c2Da != C2E0.A03) || this.A0B != null) {
            return true;
        }
        C2D2 c2d2 = this.A0C;
        if (c2d2 != null) {
            InterfaceC76753fy interfaceC76753fy = (InterfaceC76753fy) c2d2.A09();
            return i >= 2 && interfaceC76753fy.read(i + (-2)) == -1 && interfaceC76753fy.read(i - 1) == -39;
        }
        C0CO.A02(c2d2);
        throw C0RU.createAndThrow();
    }

    @Override // p000X.InterfaceC875545r
    public Object AnW(Object obj, String str) {
        throw C0RU.createAndThrow();
    }

    @Override // p000X.InterfaceC875545r
    public Object AnX() {
        return this.A0D.get("cached_value_found");
    }

    @Override // p000X.InterfaceC875545r
    public Map Anh() {
        return this.A0D;
    }

    @Override // p000X.InterfaceC875545r
    public void Ck4(String str, Object obj) {
        this.A0D.put(str, obj);
    }

    @Override // p000X.InterfaceC875545r
    public void Ck5(Map map) {
        if (map != null) {
            this.A0D.putAll(map);
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        C2D2.A04(this.A0C);
    }

    public C2CF(InterfaceC90384Js interfaceC90384Js, int i) {
        this.A07 = C2Da.A02;
        this.A02 = -1;
        this.A00 = 0;
        this.A05 = -1;
        this.A01 = -1;
        this.A03 = 1;
        this.A04 = -1;
        this.A0D = AnonymousClass001.A0w();
        this.A0C = null;
        this.A0B = interfaceC90384Js;
        this.A04 = i;
    }
}
