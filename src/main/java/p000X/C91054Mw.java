package p000X;

import android.system.ErrnoException;
import android.system.Os;
import com.facebook.memory.fbmemorymanager.FBMemoryManager;
import java.io.File;
import java.io.FileDescriptor;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.lang.reflect.InvocationTargetException;

/* renamed from: X.4Mw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C91054Mw implements InterfaceC12750aj {

    /* renamed from: $t */
    public final int f357$t;
    public final Object A00;
    public final Object A01;

    public C91054Mw(Object obj, Object obj2, int i) {
        this.f357$t = i;
        this.A00 = obj2;
        this.A01 = obj;
    }

    @Override // p000X.InterfaceC12750aj
    public final Object get() {
        if (this.f357$t != 0) {
            return C1C7.A03(null, C1BN.A08(this.A01), 32933);
        }
        final FBMemoryManager fBMemoryManager = (FBMemoryManager) this.A00;
        File file = new File(fBMemoryManager.A00.getDir("hprof", 0), "pref.bin");
        final boolean zA1X = C18N.A1X(C1CO.A09(fBMemoryManager.A07), 36313875475865491L);
        final String path = file.getPath();
        final C4ZS c4zs = new C4ZS(path) { // from class: X.3oT
            public int A00;
            public final C08570Fy A01;
            public final File A02;
            public final boolean A03;

            /* JADX WARN: Removed duplicated region for block: B:6:0x001c  */
            {
                boolean z;
                File file2 = new File(path);
                this.A02 = file2;
                if (file2.exists()) {
                    z = file2.length() > 0;
                }
                this.A03 = z;
                this.A01 = new C08570Fy(path, 4096, !z, false);
            }

            private int A00(byte[] bArr) {
                int i = this.A00;
                if (i > bArr.length - 4) {
                    throw new IllegalStateException();
                }
                int iA03 = C08570Fy.A03(bArr, i);
                this.A00 = i + 4;
                return iA03;
            }

            private long A01(byte[] bArr) {
                int i = this.A00;
                if (i > bArr.length - 8) {
                    throw new IllegalStateException();
                }
                long jA06 = C08570Fy.A06(bArr, i);
                this.A00 = i + 8;
                return jA06;
            }

            private String A02(byte[] bArr) {
                StringBuilder sbA0k = AnonymousClass001.A0k();
                this.A00 = C08570Fy.A02(sbA0k, bArr, this.A00);
                return sbA0k.toString();
            }

            @Override // p000X.C4ZS
            public void ANb() {
                this.A02.delete();
            }

            @Override // p000X.C4ZS
            public boolean BRc() {
                return this.A03;
            }

            @Override // p000X.C4ZS
            public C80563oY Cky() throws IllegalAccessException, IOException, IllegalArgumentException, InvocationTargetException {
                int length;
                int iA00;
                int iA002;
                long jA01;
                long jA012;
                long jA013;
                File file2 = this.A02;
                if (file2.exists() && file2.canRead() && (length = (int) file2.length()) > 0) {
                    byte[] bArr = new byte[length];
                    try {
                        FileInputStream fileInputStream = new FileInputStream(file2);
                        int i = 0;
                        while (true) {
                            try {
                                int i2 = fileInputStream.read(bArr, i, length);
                                if (i2 <= 0) {
                                    if (i2 == -1) {
                                        break;
                                    }
                                } else {
                                    i += i2;
                                    length -= i2;
                                    if (length <= 0) {
                                        break;
                                    }
                                }
                            } finally {
                            }
                        }
                        fileInputStream.close();
                        if (bArr[0] == 1) {
                            try {
                                this.A00 = 1;
                                String strA02 = A02(bArr);
                                String strA022 = A02(bArr);
                                long jA014 = A01(bArr);
                                String strA023 = A02(bArr);
                                int i3 = this.A00;
                                if (i3 <= length - 2) {
                                    int i4 = i3 + 1;
                                    this.A00 = i4;
                                    boolean zA1P = AnonymousClass001.A1P(bArr[i3], 1);
                                    this.A00 = i4 + 1;
                                    boolean zA1P2 = AnonymousClass001.A1P(bArr[i4], 1);
                                    String strA024 = A02(bArr);
                                    String strA025 = A02(bArr);
                                    String strA026 = A02(bArr);
                                    String strA027 = A02(bArr);
                                    String strA028 = A02(bArr);
                                    String strA029 = A02(bArr);
                                    int iA003 = A00(bArr);
                                    int iA004 = A00(bArr);
                                    String strA0210 = A02(bArr);
                                    String strA0211 = A02(bArr);
                                    if (this.A00 < length) {
                                        iA00 = A00(bArr);
                                        iA002 = A00(bArr);
                                    } else {
                                        iA00 = 1;
                                        iA002 = 0;
                                    }
                                    String strA0212 = this.A00 < length ? A02(bArr) : null;
                                    if (this.A00 < length) {
                                        jA01 = A01(bArr);
                                        jA012 = A01(bArr);
                                        jA013 = A01(bArr);
                                    } else {
                                        jA01 = 0;
                                        jA012 = 0;
                                        jA013 = 0;
                                    }
                                    C80563oY c80563oY = new C80563oY(iA004, strA0210, strA0212, this.A00 < length ? A02(bArr) : null);
                                    c80563oY.A0G = strA02;
                                    c80563oY.A09 = strA022;
                                    c80563oY.A05 = jA014;
                                    c80563oY.A0E = strA023;
                                    c80563oY.A0I = zA1P;
                                    c80563oY.A0H = zA1P2;
                                    c80563oY.A0C = strA024;
                                    c80563oY.A07 = strA025;
                                    c80563oY.A0B = strA026;
                                    c80563oY.A0D = strA027;
                                    c80563oY.A08 = strA0211;
                                    c80563oY.A0A = strA028;
                                    c80563oY.A0F = strA029;
                                    c80563oY.A00 = iA003;
                                    c80563oY.A02 = iA00;
                                    c80563oY.A01 = iA002;
                                    c80563oY.A03 = jA01;
                                    c80563oY.A04 = jA012;
                                    c80563oY.A06 = jA013;
                                    return c80563oY;
                                }
                            } catch (IllegalStateException unused) {
                                return null;
                            }
                        }
                    } catch (IOException | IllegalStateException unused2) {
                        return null;
                    }
                }
                return null;
            }

            @Override // p000X.C4ZS
            public void DDY(C80563oY c80563oY) throws ErrnoException, InterruptedIOException {
                C0OO.A00(c80563oY.A09);
                C0OO.A00(c80563oY.A07);
                C08570Fy c08570Fy = this.A01;
                FileDescriptor fileDescriptorA07 = c08570Fy.A00;
                if (fileDescriptorA07 == null) {
                    fileDescriptorA07 = C08570Fy.A07(c08570Fy);
                    c08570Fy.A00 = fileDescriptorA07;
                }
                String str = c80563oY.A0G;
                CharSequence charSequence = c80563oY.A09;
                long j = c80563oY.A05;
                String str2 = c80563oY.A0E;
                byte b = c80563oY.A0I;
                byte b2 = c80563oY.A0H;
                String str3 = c80563oY.A0C;
                CharSequence charSequence2 = c80563oY.A07;
                String str4 = c80563oY.A0B;
                String str5 = c80563oY.A0D;
                String str6 = c80563oY.A0A;
                String str7 = c80563oY.A0F;
                int i = c80563oY.A00;
                int i2 = c80563oY.A0J;
                String str8 = c80563oY.A0K;
                CharSequence charSequence3 = c80563oY.A08;
                int i3 = c80563oY.A02;
                int i4 = c80563oY.A01;
                String str9 = c80563oY.A0M;
                long j2 = c80563oY.A03;
                long j3 = c80563oY.A04;
                long j4 = c80563oY.A06;
                String str10 = c80563oY.A0L;
                if (fileDescriptorA07 != null) {
                    byte[] bArr = c08570Fy.A02;
                    bArr[0] = 1;
                    int iA01 = C08570Fy.A01(str2, bArr, C08570Fy.A05(bArr, C08570Fy.A01(charSequence, bArr, C08570Fy.A01(str, bArr, 1, -1), -1), j), -1);
                    int i5 = iA01 + 1;
                    bArr[iA01] = b;
                    bArr[i5] = b2;
                    try {
                        Os.write(c08570Fy.A00, bArr, 0, C08570Fy.A00(c08570Fy, C08570Fy.A01(str10, bArr, C08570Fy.A05(bArr, C08570Fy.A05(bArr, C08570Fy.A05(bArr, C08570Fy.A01(str9, bArr, C08570Fy.A04(bArr, i4, C08570Fy.A04(bArr, i3, C08570Fy.A01(charSequence3, bArr, C08570Fy.A01(str8, bArr, C08570Fy.A04(bArr, i2, C08570Fy.A04(bArr, i, C08570Fy.A01(str7, bArr, C08570Fy.A01(str6, bArr, C08570Fy.A01(str5, bArr, C08570Fy.A01(str4, bArr, C08570Fy.A01(charSequence2, bArr, C08570Fy.A01(str3, bArr, i5 + 1, -1), -1), -1), -1), -1), -1))), -1), -1))), -1), j2), j3), j4), -1)));
                    } catch (ErrnoException | InterruptedIOException unused) {
                    }
                }
                FileDescriptor fileDescriptor = c08570Fy.A00;
                if (fileDescriptor != null) {
                    try {
                        Os.close(fileDescriptor);
                    } catch (ErrnoException unused2) {
                    }
                    c08570Fy.A00 = null;
                }
            }
        };
        return new C4ZS() { // from class: X.3oU
            @Override // p000X.C4ZS
            public void ANb() {
                if (zA1X) {
                    c4zs.ANb();
                } else {
                    ((C117975gj) fBMemoryManager.A0C.get()).ANb();
                }
            }

            @Override // p000X.C4ZS
            public boolean BRc() {
                throw C0RU.createAndThrow();
            }

            @Override // p000X.C4ZS
            public C80563oY Cky() throws NumberFormatException {
                if (zA1X) {
                    C0M4 c0m4 = fBMemoryManager.A0C;
                    if (!((C117975gj) c0m4.get()).BRc()) {
                        return c4zs.Cky();
                    }
                    C80563oY c80563oYCky = ((C117975gj) c0m4.get()).Cky();
                    ((C117975gj) c0m4.get()).ANb();
                    return c80563oYCky;
                }
                C4ZS c4zs2 = c4zs;
                if (!c4zs2.BRc()) {
                    return ((C117975gj) fBMemoryManager.A0C.get()).Cky();
                }
                C80563oY c80563oYCky2 = c4zs2.Cky();
                c4zs2.ANb();
                return c80563oYCky2;
            }

            @Override // p000X.C4ZS
            public void DDY(C80563oY c80563oY) {
                if (zA1X) {
                    c4zs.DDY(c80563oY);
                } else {
                    ((C117975gj) fBMemoryManager.A0C.get()).DDY(c80563oY);
                }
            }
        };
    }
}
