package p000X;

import java.io.IOException;
import java.util.HashMap;

/* renamed from: X.Ote */
/* loaded from: classes10.dex */
public class C51457Ote extends AbstractC51458Otf {
    public int A00;
    public long A01;
    public long A02;
    public InterfaceC56106Rw6 A03;
    public InterfaceC55607RlU A04;
    public InterfaceC55707Rn8 A05;
    public boolean A06;
    public volatile boolean A07;
    public volatile boolean A08;

    @Override // p000X.InterfaceC163397kO
    public final void AEA() {
        this.A08 = true;
    }

    @Override // p000X.InterfaceC163397kO
    public void Bds() {
        int iCkf;
        if (this instanceof C51456Otd) {
            C51456Otd c51456Otd = (C51456Otd) this;
            HashMap mapA0w = AnonymousClass001.A0w();
            C6OB c6ob = ((R0D) c51456Otd).A05;
            long j = c6ob.A04;
            C133246Nz c133246Nz = ((R0D) c51456Otd).A06;
            AbstractC93734aB.A1T("bytes_loaded", mapA0w, j + c133246Nz.A00);
            InterfaceC55707Rn8 interfaceC55707Rn8 = c51456Otd.A01;
            interfaceC55707Rn8.BfW("load_container_media_chunk", "ContainerMediaChunkExtension", mapA0w);
            try {
                if (((C51457Ote) c51456Otd).A01 == 0) {
                    C54302Qzw c54302Qzw = ((AbstractC51458Otf) c51456Otd).A02;
                    AbstractC116205dI.A02(c54302Qzw);
                    long j2 = ((C51457Ote) c51456Otd).A02;
                    c54302Qzw.A00(j2);
                    InterfaceC55607RlU interfaceC55607RlU = ((C51457Ote) c51456Otd).A04;
                    long j3 = ((AbstractC51458Otf) c51456Otd).A01;
                    long j4 = j3 == -9223372036854775807L ? -9223372036854775807L : j3 - j2;
                    long j5 = ((AbstractC51458Otf) c51456Otd).A00;
                    interfaceC55607RlU.BTF(c54302Qzw, j4, j5 != -9223372036854775807L ? j5 - j2 : -9223372036854775807L);
                }
                try {
                    long j6 = ((C51457Ote) c51456Otd).A01;
                    long j7 = c6ob.A03;
                    C6OB c6obA00 = c6ob.A00(j6, j7 != -1 ? j7 - j6 : -1L);
                    C6OG c6og = C6OG.$redex_init_class;
                    C6OG c6og2 = new C6OG(c133246Nz, c6obA00.A04, c133246Nz.Cf9(c6obA00));
                    do {
                        try {
                            if (c51456Otd.A08) {
                                break;
                            }
                            iCkf = ((R0T) ((C51457Ote) c51456Otd).A04).A03.Ckf(c6og2, R0T.A09);
                            AbstractC116205dI.A06(AbstractC93754aD.A1U(iCkf, 1));
                        } finally {
                            ((C51457Ote) c51456Otd).A01 = c6og2.A02 - j;
                        }
                    } while (iCkf == 0);
                    try {
                        c133246Nz.close();
                    } catch (IOException unused) {
                    }
                    ((C51457Ote) c51456Otd).A06 = !c51456Otd.A08;
                    return;
                } finally {
                    c51456Otd.A01();
                    try {
                        c133246Nz.close();
                    } catch (IOException unused2) {
                    }
                }
            } catch (IOException e) {
                mapA0w.put("exception", e.getLocalizedMessage());
                mapA0w.put("stream_position", Long.valueOf(j + c133246Nz.A00));
                mapA0w.put(C18M.A00(152), Long.valueOf(j));
                interfaceC55707Rn8.BfW("load_container_media_chunk_error", "ContainerMediaChunkExtension", mapA0w);
                ((C51457Ote) c51456Otd).A07 = true;
                return;
            }
        }
        if (this.A01 == 0) {
            C54302Qzw c54302Qzw2 = ((AbstractC51458Otf) this).A02;
            AbstractC116205dI.A02(c54302Qzw2);
            long j8 = this.A02;
            c54302Qzw2.A00(j8);
            InterfaceC55607RlU interfaceC55607RlU2 = this.A04;
            long j9 = ((AbstractC51458Otf) this).A01;
            long j10 = j9 == -9223372036854775807L ? -9223372036854775807L : j9 - j8;
            long j11 = ((AbstractC51458Otf) this).A00;
            interfaceC55607RlU2.BTF(c54302Qzw2, j10, j11 != -9223372036854775807L ? j11 - j8 : -9223372036854775807L);
        }
        try {
            HashMap mapA0w2 = AnonymousClass001.A0w();
            AbstractC93734aB.A1T("bytes_loaded", mapA0w2, this.A01);
            InterfaceC55707Rn8 interfaceC55707Rn82 = this.A05;
            interfaceC55707Rn82.BfW("load_container_media_chunk", "ContainerMediaChunk", mapA0w2);
            C6OB c6ob2 = super.A05;
            long j12 = this.A01;
            long j13 = c6ob2.A03;
            C6OB c6obA002 = c6ob2.A00(j12, j13 != -1 ? j13 - j12 : -1L);
            C6OG c6og3 = C6OG.$redex_init_class;
            C133246Nz c133246Nz2 = super.A06;
            C6OG c6og4 = new C6OG(c133246Nz2, c6obA002.A04, c133246Nz2.Cf9(c6obA002));
            this.A07 = false;
            while (!this.A08) {
                try {
                    int iCkf2 = ((R0T) this.A04).A03.Ckf(c6og4, R0T.A09);
                    AbstractC116205dI.A06(AbstractC93754aD.A1U(iCkf2, 1));
                    if (iCkf2 != 0) {
                        break;
                    }
                } catch (IOException e2) {
                    mapA0w2.put("exception", e2.getLocalizedMessage());
                    AbstractC93734aB.A1T("stream_position", mapA0w2, c6og4.A02);
                    AbstractC93734aB.A1T(C18M.A00(152), mapA0w2, c6ob2.A02);
                    interfaceC55707Rn82.BfW("load_container_media_chunk_error", "ContainerMediaChunk", mapA0w2);
                    this.A07 = true;
                }
            }
            this.A01 = c6og4.A02 - c6ob2.A04;
            InterfaceC56106Rw6 interfaceC56106Rw6 = this.A03;
            AbstractC116205dI.A01(interfaceC56106Rw6);
            if (this.A08 && (interfaceC56106Rw6 instanceof C133116Nm)) {
                InterfaceC56106Rw6 interfaceC56106Rw62 = ((C133116Nm) interfaceC56106Rw6).A02;
                if (interfaceC56106Rw62 instanceof InterfaceC165167nT) {
                    ((InterfaceC165167nT) interfaceC56106Rw62).cancel();
                }
            }
            try {
                c133246Nz2.close();
            } catch (IOException unused3) {
            }
            this.A06 = true;
        } catch (Throwable th) {
            InterfaceC56106Rw6 interfaceC56106Rw63 = this.A03;
            AbstractC116205dI.A01(interfaceC56106Rw63);
            if (this.A08 && (interfaceC56106Rw63 instanceof C133116Nm)) {
                InterfaceC56106Rw6 interfaceC56106Rw64 = ((C133116Nm) interfaceC56106Rw63).A02;
                if (interfaceC56106Rw64 instanceof InterfaceC165167nT) {
                    ((InterfaceC165167nT) interfaceC56106Rw64).cancel();
                }
            }
            try {
                super.A06.close();
            } catch (IOException unused4) {
            }
            throw th;
        }
    }
}
