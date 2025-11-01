package p000X;

import android.net.Uri;
import com.google.common.base.Joiner;
import com.google.common.collect.ImmutableList;
import java.io.EOFException;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.util.Map;

/* renamed from: X.6Ny */
/* loaded from: classes4.dex */
public final class C133236Ny implements InterfaceC163397kO {
    public long A00;
    public C6OB A01;
    public final C133246Nz A03;
    public final Uri A05;
    public final C6JR A06;
    public final InterfaceC161227gm A07;
    public final C7B7 A08;
    public volatile boolean A09;
    public final /* synthetic */ C133126Nn A0A;
    public final C6O0 A04 = new C6O0();
    public boolean A02 = true;

    public C133236Ny(Uri uri, C6JR c6jr, InterfaceC56106Rw6 interfaceC56106Rw6, InterfaceC161227gm interfaceC161227gm, C133126Nn c133126Nn, C7B7 c7b7) {
        this.A0A = c133126Nn;
        this.A05 = uri;
        this.A03 = new C133246Nz(interfaceC56106Rw6);
        this.A07 = interfaceC161227gm;
        this.A08 = c7b7;
        this.A06 = c6jr;
        C6O1.A03.getAndIncrement();
    }

    @Override // p000X.InterfaceC163397kO
    public void AEA() {
        this.A09 = true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:179:0x010c, code lost:
    
        r0 = r9.A01;
     */
    /* JADX WARN: Code restructure failed: missing block: B:180:0x010e, code lost:
    
        if (r0 == null) goto L217;
     */
    /* JADX WARN: Code restructure failed: missing block: B:181:0x0110, code lost:
    
        r9 = ((p000X.C6OG) r0).A02;
     */
    /* JADX WARN: Code restructure failed: missing block: B:182:0x0118, code lost:
    
        if (r9 == (-1)) goto L217;
     */
    /* JADX WARN: Code restructure failed: missing block: B:183:0x011a, code lost:
    
        r8.A00 = r9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:184:0x011c, code lost:
    
        r0.close();
     */
    /* JADX WARN: Removed duplicated region for block: B:155:0x0098  */
    /* JADX WARN: Removed duplicated region for block: B:163:0x00d6 A[Catch: all -> 0x014c, TryCatch #4 {all -> 0x014c, blocks: (B:128:0x000b, B:130:0x0033, B:131:0x003f, B:133:0x0058, B:135:0x0063, B:136:0x0067, B:144:0x007d, B:157:0x00a1, B:151:0x008d, B:153:0x0091, B:156:0x0099, B:148:0x0088, B:192:0x0134, B:194:0x0138, B:197:0x0140, B:199:0x014b, B:158:0x00a3, B:160:0x00a7, B:137:0x006a, B:139:0x006e, B:141:0x0074, B:187:0x0123, B:163:0x00d6, B:165:0x00da, B:166:0x00df, B:168:0x00e3, B:170:0x00e7, B:172:0x00ef, B:173:0x00f3, B:175:0x00fa, B:188:0x0127, B:189:0x012b, B:198:0x0146, B:145:0x007f, B:147:0x0085), top: B:219:0x000b, inners: #0, #6 }] */
    /* JADX WARN: Removed duplicated region for block: B:235:0x0108 A[SYNTHETIC] */
    @Override // p000X.InterfaceC163397kO
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void Bds() throws C51418Osz {
        InterfaceC56107Rw7 interfaceC56107Rw7;
        long j;
        C6JR c6jr;
        InterfaceC164687mb interfaceC164687mb;
        boolean z;
        int iCkf = 0;
        loop0: while (!this.A09) {
            try {
                C6O0 c6o0 = this.A04;
                long j2 = c6o0.A00;
                C6OB c6ob = C6OB.$redex_init_class;
                Uri uri = this.A05;
                final C133126Nn c133126Nn = this.A0A;
                Map map = C133126Nn.A0e;
                C6OB c6ob2 = new C6OB(uri, c133126Nn.A0W, j2, -1L);
                this.A01 = c6ob2;
                C133246Nz c133246Nz = this.A03;
                long jCf9 = c133246Nz.Cf9(c6ob2);
                if (jCf9 != -1) {
                    jCf9 += j2;
                    c133126Nn.A0M.post(new Runnable() { // from class: X.Okz
                        public static final String __redex_internal_original_name = "ProgressiveMediaPeriod$$ExternalSyntheticLambda0";

                        @Override // java.lang.Runnable
                        public final void run() {
                            c133126Nn.A09 = true;
                        }
                    });
                }
                InterfaceC161227gm interfaceC161227gm = this.A07;
                c133246Nz.BAo();
                C7B7 c7b7 = this.A08;
                C133146Np c133146Np = (C133146Np) interfaceC161227gm;
                C6OG c6og = new C6OG(c133246Nz, j2, jCf9);
                c133146Np.A01 = c6og;
                if (c133146Np.A00 == null) {
                    InterfaceC164687mb[] interfaceC164687mbArrAKK = c133146Np.A02.AKK();
                    int length = interfaceC164687mbArrAKK.length;
                    if (length == 1) {
                        interfaceC164687mb = interfaceC164687mbArrAKK[0];
                        c133146Np.A00 = interfaceC164687mb;
                    } else {
                        int i = 0;
                        while (true) {
                            if (i >= length) {
                                break;
                            }
                            InterfaceC164687mb interfaceC164687mb2 = interfaceC164687mbArrAKK[i];
                            try {
                            } catch (EOFException unused) {
                                if (c133146Np.A00 == null) {
                                }
                            } catch (Throwable th) {
                                AbstractC116205dI.A06(c133146Np.A00 != null || c6og.A02 == j2);
                                c6og.A01 = 0;
                                throw th;
                            }
                            if (interfaceC164687mb2.DBE(c6og)) {
                                c133146Np.A00 = interfaceC164687mb2;
                                c6og.A01 = 0;
                                break;
                            }
                            if (c133146Np.A00 == null) {
                                z = false;
                                if (c6og.A02 == j2) {
                                    z = true;
                                }
                            }
                            AbstractC116205dI.A06(z);
                            c6og.A01 = 0;
                            i++;
                        }
                        interfaceC164687mb = c133146Np.A00;
                        if (interfaceC164687mb == null) {
                            String strA0k = AbstractC10760Rg.A0k("None of the available extractors (", new Joiner(", ").join(AbstractC29301Ir.A04(new C51024Oii(2), ImmutableList.copyOf(interfaceC164687mbArrAKK))), ") could read the stream.");
                            AbstractC116205dI.A01(uri);
                            throw new C51418Osz(strA0k, uri);
                        }
                    }
                    interfaceC164687mb.BTG(c7b7);
                }
                if (this.A02) {
                    long j3 = this.A00;
                    InterfaceC164687mb interfaceC164687mb3 = c133146Np.A00;
                    if (interfaceC164687mb3 != null) {
                        interfaceC164687mb3.CuT(j2, j3);
                        this.A02 = false;
                        while (true) {
                            j = j2;
                            do {
                                if (iCkf != 0) {
                                    if (this.A09) {
                                        break;
                                    }
                                    try {
                                        c6jr = this.A06;
                                        c6jr.A00();
                                        InterfaceC164687mb interfaceC164687mb4 = c133146Np.A00;
                                        if (interfaceC164687mb4 == null) {
                                            AbstractC116205dI.A01(interfaceC164687mb4);
                                            break loop0;
                                        }
                                        InterfaceC56107Rw7 interfaceC56107Rw72 = c133146Np.A01;
                                        if (interfaceC56107Rw72 == null) {
                                            AbstractC116205dI.A01(interfaceC56107Rw72);
                                            break loop0;
                                        } else {
                                            iCkf = interfaceC164687mb4.Ckf(interfaceC56107Rw72, c6o0);
                                            InterfaceC56107Rw7 interfaceC56107Rw73 = c133146Np.A01;
                                            j2 = interfaceC56107Rw73 != null ? ((C6OG) interfaceC56107Rw73).A02 : -1L;
                                        }
                                    } catch (InterruptedException unused2) {
                                        throw new InterruptedIOException();
                                    }
                                } else if (iCkf == 1) {
                                    iCkf = 0;
                                }
                            } while (j2 <= c133126Nn.A0L + j);
                            c6jr.A02();
                            c133126Nn.A0M.post(c133126Nn.A0V);
                        }
                    } else {
                        AbstractC116205dI.A01(interfaceC164687mb3);
                    }
                } else {
                    while (true) {
                        j = j2;
                        do {
                            if (iCkf != 0) {
                            }
                        } while (j2 <= c133126Nn.A0L + j);
                        c6jr.A02();
                        c133126Nn.A0M.post(c133126Nn.A0V);
                    }
                }
                throw C0RU.createAndThrow();
            } catch (Throwable th2) {
                if (iCkf != 1 && (interfaceC56107Rw7 = ((C133146Np) this.A07).A01) != null) {
                    long j4 = ((C6OG) interfaceC56107Rw7).A02;
                    if (j4 != -1) {
                        this.A04.A00 = j4;
                    }
                }
                try {
                    this.A03.close();
                } catch (IOException unused3) {
                }
                throw th2;
            }
        }
        return;
        if (iCkf != 0) {
        }
    }
}
