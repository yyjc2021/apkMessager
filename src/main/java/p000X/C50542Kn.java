package p000X;

/* renamed from: X.2Kn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public class C50542Kn implements InterfaceC88784By {
    public final InterfaceC88864Cj A00;
    public final C4KP A01;
    public final InterfaceC88784By A02;

    public C50542Kn(C4KP c4kp, InterfaceC88864Cj interfaceC88864Cj, InterfaceC88784By interfaceC88784By) {
        this.A00 = interfaceC88864Cj;
        this.A01 = c4kp;
        this.A02 = interfaceC88784By;
    }

    public InterfaceC877346o A00(final InterfaceC90034Hy interfaceC90034Hy, final InterfaceC877346o interfaceC877346o, final boolean z) {
        return new C4L0(interfaceC877346o) { // from class: X.2LJ
            /* JADX WARN: Removed duplicated region for block: B:32:0x007b A[Catch: all -> 0x00b2, TryCatch #0 {all -> 0x00b2, blocks: (B:3:0x0002, B:5:0x000c, B:6:0x0011, B:12:0x001c, B:13:0x0023, B:15:0x002f, B:18:0x0037, B:29:0x0074, B:26:0x006b, B:28:0x0070, B:42:0x009e, B:30:0x0077, B:32:0x007b, B:39:0x0096, B:41:0x009b, B:43:0x009f, B:34:0x0087, B:35:0x008e, B:38:0x0093, B:20:0x0043, B:22:0x005d, B:25:0x0066), top: B:51:0x0002, inners: #1, #2 }] */
            /* JADX WARN: Removed duplicated region for block: B:37:0x0092  */
            /* JADX WARN: Removed duplicated region for block: B:52:0x0087 A[EXC_TOP_SPLITTER, SYNTHETIC] */
            @Override // p000X.C4EF
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public /* bridge */ /* synthetic */ void A05(Object obj, int i) {
                C2D2 c2d2ACv;
                C2D2 c2d2AW5;
                C2D2 c2d2 = (C2D2) obj;
                try {
                    if (C2B6.A00().Bc3()) {
                        C2B6.A03("BitmapMemoryCacheProducer#onNewResultImpl");
                    }
                    boolean z2 = (i & 1) == 1;
                    if (c2d2 == null) {
                        if (z2) {
                            ((C4L0) this).A00.CHQ(null, i);
                        }
                    } else if (((C4LQ) c2d2.A09()).BbS() || (i & 8) == 8) {
                        ((C4L0) this).A00.CHQ(c2d2, i);
                    } else if (z2 || (c2d2AW5 = this.A00.AW5(interfaceC90034Hy)) == null) {
                        c2d2ACv = z ? this.A00.ACv(c2d2, interfaceC90034Hy) : null;
                        if (z2) {
                            try {
                                ((C4L0) this).A00.CMz(1.0f);
                            } catch (Throwable th) {
                                C2D2.A04(c2d2ACv);
                                throw th;
                            }
                        }
                        InterfaceC877346o interfaceC877346o2 = ((C4L0) this).A00;
                        if (c2d2ACv != null) {
                            c2d2 = c2d2ACv;
                        }
                        interfaceC877346o2.CHQ(c2d2, i);
                        C2D2.A04(c2d2ACv);
                    } else {
                        try {
                            InterfaceC75343ct interfaceC75343ctB8L = ((C4LQ) c2d2.A09()).B8L();
                            C54572by c54572by = (C54572by) ((C4LQ) c2d2AW5.A09()).B8L();
                            if (c54572by.A01 || c54572by.A00 >= ((C54572by) interfaceC75343ctB8L).A00) {
                                ((C4L0) this).A00.CHQ(c2d2AW5, i);
                            } else {
                                c2d2AW5.close();
                                if (z) {
                                }
                                if (z2) {
                                }
                                InterfaceC877346o interfaceC877346o22 = ((C4L0) this).A00;
                                if (c2d2ACv != null) {
                                }
                                interfaceC877346o22.CHQ(c2d2, i);
                                C2D2.A04(c2d2ACv);
                            }
                        } finally {
                            c2d2AW5.close();
                        }
                    }
                    if (C2B6.A00().Bc3()) {
                        C2B6.A02();
                    }
                } catch (Throwable th2) {
                    C2B6.A01();
                    throw th2;
                }
            }
        };
    }

    public String A01() {
        return "BitmapMemoryCacheProducer";
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0088 A[Catch: all -> 0x0100, TRY_LEAVE, TryCatch #0 {all -> 0x0100, blocks: (B:2:0x0000, B:4:0x000a, B:5:0x000f, B:10:0x0031, B:14:0x003f, B:16:0x005c, B:18:0x0062, B:19:0x0068, B:22:0x0074, B:23:0x007c, B:26:0x0088, B:29:0x0094, B:31:0x009a, B:32:0x009e, B:35:0x00ab, B:38:0x00b7, B:41:0x00bd, B:43:0x00c7, B:44:0x00cb, B:46:0x00d8, B:47:0x00dd, B:49:0x00ec), top: B:58:0x0000 }] */
    @Override // p000X.InterfaceC88784By
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void CjS(InterfaceC877346o interfaceC877346o, C4Hb c4Hb) {
        try {
            if (C2B6.A00().Bc3()) {
                C2B6.A03("BitmapMemoryCacheProducer#produceResults");
            }
            C46J c46j = (C46J) c4Hb;
            InterfaceC90394Jt interfaceC90394Jt = c46j.A05;
            String strA01 = A01();
            interfaceC90394Jt.CMi(c4Hb, strA01);
            C2CD c2cd = c46j.A07;
            InterfaceC90034Hy interfaceC90034HyAbV = this.A01.AbV(c2cd, c46j.A08);
            int i = c2cd.A00;
            C2D2 c2d2AW5 = (i & 1) == 0 ? this.A00.AW5(interfaceC90034HyAbV) : null;
            if (c2d2AW5 != null) {
                c4Hb.Ck5(((InterfaceC90584Kp) c2d2AW5.A09()).Anh());
                boolean z = ((C54572by) ((C4LQ) c2d2AW5.A09()).B8L()).A01;
                if (z) {
                    interfaceC90394Jt.CMg(c4Hb, strA01, interfaceC90394Jt.Crj(c4Hb, strA01) ? C52792Wy.A00("cached_value_found", "true") : null);
                    interfaceC90394Jt.Cbu(c4Hb, strA01, true);
                    c4Hb.CkD("memory_bitmap", this instanceof C50582Ks ? "pipe_ui" : "pipe_bg");
                    interfaceC877346o.CMz(1.0f);
                }
                interfaceC877346o.CHQ(c2d2AW5, z ? 1 : 0);
                c2d2AW5.close();
                if (!z) {
                    if (c46j.A06.mValue >= EnumC49242Fa.BITMAP_MEMORY_CACHE.mValue) {
                        interfaceC90394Jt.CMg(c4Hb, strA01, interfaceC90394Jt.Crj(c4Hb, strA01) ? C52792Wy.A00("cached_value_found", "false") : null);
                        interfaceC90394Jt.Cbu(c4Hb, strA01, false);
                        c4Hb.CkD("memory_bitmap", this instanceof C50582Ks ? "pipe_ui" : "pipe_bg");
                        interfaceC877346o.CHQ(null, 1);
                    } else {
                        InterfaceC877346o interfaceC877346oA00 = A00(interfaceC90034HyAbV, interfaceC877346o, (i & 2) == 0);
                        interfaceC90394Jt.CMg(c4Hb, strA01, interfaceC90394Jt.Crj(c4Hb, strA01) ? C52792Wy.A00("cached_value_found", "false") : null);
                        if (C2B6.A00().Bc3()) {
                            C2B6.A03("mInputProducer.produceResult");
                        }
                        this.A02.CjS(interfaceC877346oA00, c4Hb);
                        if (C2B6.A00().Bc3()) {
                            C2B6.A02();
                        }
                    }
                }
            }
            if (C2B6.A00().Bc3()) {
                C2B6.A02();
            }
        } catch (Throwable th) {
            C2B6.A01();
            throw th;
        }
    }
}
