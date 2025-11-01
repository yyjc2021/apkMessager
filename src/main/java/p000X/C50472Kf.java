package p000X;

/* renamed from: X.2Kf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C50472Kf implements InterfaceC88784By {
    public final C4KP A00;
    public final InterfaceC88864Cj A01;
    public final InterfaceC88784By A02;

    public C50472Kf(C4KP c4kp, InterfaceC88864Cj interfaceC88864Cj, InterfaceC88784By interfaceC88784By) {
        this.A01 = interfaceC88864Cj;
        this.A00 = c4kp;
        this.A02 = interfaceC88784By;
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x00a2 A[Catch: all -> 0x010a, TRY_LEAVE, TryCatch #0 {all -> 0x010a, blocks: (B:13:0x003a, B:18:0x004b, B:24:0x0099, B:26:0x009e, B:27:0x00a1, B:28:0x00a2, B:31:0x00ae, B:33:0x00b4, B:34:0x00b8, B:36:0x00ca, B:39:0x00d4, B:41:0x00ed, B:42:0x00f1, B:20:0x0051, B:22:0x0057, B:23:0x005d), top: B:54:0x003a, outer: #2, inners: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00ae A[Catch: all -> 0x010a, TRY_ENTER, TryCatch #0 {all -> 0x010a, blocks: (B:13:0x003a, B:18:0x004b, B:24:0x0099, B:26:0x009e, B:27:0x00a1, B:28:0x00a2, B:31:0x00ae, B:33:0x00b4, B:34:0x00b8, B:36:0x00ca, B:39:0x00d4, B:41:0x00ed, B:42:0x00f1, B:20:0x0051, B:22:0x0057, B:23:0x005d), top: B:54:0x003a, outer: #2, inners: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00ca A[Catch: all -> 0x010a, TryCatch #0 {all -> 0x010a, blocks: (B:13:0x003a, B:18:0x004b, B:24:0x0099, B:26:0x009e, B:27:0x00a1, B:28:0x00a2, B:31:0x00ae, B:33:0x00b4, B:34:0x00b8, B:36:0x00ca, B:39:0x00d4, B:41:0x00ed, B:42:0x00f1, B:20:0x0051, B:22:0x0057, B:23:0x005d), top: B:54:0x003a, outer: #2, inners: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0106  */
    /* JADX WARN: Removed duplicated region for block: B:58:? A[RETURN, SYNTHETIC] */
    @Override // p000X.InterfaceC88784By
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void CjS(final InterfaceC877346o interfaceC877346o, C4Hb c4Hb) {
        C2D2 c2d2AW5;
        C2CF c2cf;
        try {
            if (C2B6.A00().Bc3()) {
                C2B6.A03("EncodedMemoryCacheProducer#produceResults");
            }
            C46J c46j = (C46J) c4Hb;
            InterfaceC90394Jt interfaceC90394Jt = c46j.A05;
            interfaceC90394Jt.CMi(c4Hb, "EncodedMemoryCacheProducer");
            C2CD c2cd = c46j.A07;
            final InterfaceC90034Hy interfaceC90034HyAm0 = this.A00.Am0(c2cd, c46j.A08);
            int i = c2cd.A00;
            if ((i & 4) == 0) {
                c2d2AW5 = this.A01.AW5(interfaceC90034HyAm0);
                if (c2d2AW5 != null) {
                    try {
                        c2cf = new C2CF(c2d2AW5);
                    } finally {
                        C2D2.A04(c2d2AW5);
                    }
                }
                if (c2cf == null && !C50462Ke.A00(c2cf, c2cd)) {
                    try {
                        interfaceC90394Jt.CMg(c4Hb, "EncodedMemoryCacheProducer", interfaceC90394Jt.Crj(c4Hb, "EncodedMemoryCacheProducer") ? C52792Wy.A00("cached_value_found", "true") : null);
                        interfaceC90394Jt.Cbu(c4Hb, "EncodedMemoryCacheProducer", true);
                        c46j.CkD("memory_encoded", "default");
                        c4Hb.Ck4("encoded_size", Integer.valueOf(c2cf.A05()));
                        C2CF.A03(c2cf);
                        c4Hb.Ck4("encoded_width", Integer.valueOf(c2cf.A05));
                        C2CF.A03(c2cf);
                        c4Hb.Ck4("encoded_height", Integer.valueOf(c2cf.A01));
                        interfaceC877346o.CMz(1.0f);
                        interfaceC877346o.CHQ(c2cf, 1);
                        c2cf.close();
                    } catch (Throwable th) {
                        c2cf.close();
                        throw th;
                    }
                } else if (c46j.A06.mValue < EnumC49242Fa.ENCODED_MEMORY_CACHE.mValue) {
                    interfaceC90394Jt.CMg(c4Hb, "EncodedMemoryCacheProducer", interfaceC90394Jt.Crj(c4Hb, "EncodedMemoryCacheProducer") ? C52792Wy.A00("cached_value_found", "false") : null);
                    interfaceC90394Jt.Cbu(c4Hb, "EncodedMemoryCacheProducer", false);
                    c4Hb.CkD("memory_encoded", "nil-result");
                    interfaceC877346o.CHQ(null, 1);
                } else {
                    final InterfaceC88864Cj interfaceC88864Cj = this.A01;
                    final boolean z = (i & 8) == 0;
                    final boolean z2 = c46j.A04.AnL().A0E;
                    C4L0 c4l0 = new C4L0(interfaceC90034HyAm0, interfaceC88864Cj, interfaceC877346o, z, z2) { // from class: X.2LW
                        public final InterfaceC90034Hy A00;
                        public final InterfaceC88864Cj A01;
                        public final boolean A02;
                        public final boolean A03;

                        {
                            super(interfaceC877346o);
                            this.A01 = interfaceC88864Cj;
                            this.A00 = interfaceC90034HyAm0;
                            this.A03 = z;
                            this.A02 = z2;
                        }

                        /* JADX WARN: Removed duplicated region for block: B:35:0x006d A[Catch: all -> 0x0086, TryCatch #1 {all -> 0x0086, blocks: (B:3:0x0002, B:5:0x000c, B:6:0x0011, B:9:0x0018, B:11:0x001c, B:13:0x0025, B:21:0x003f, B:24:0x004c, B:26:0x0059, B:33:0x0069, B:34:0x006c, B:30:0x0060, B:35:0x006d, B:32:0x0065, B:36:0x0073, B:15:0x002d, B:17:0x0031, B:19:0x0035, B:25:0x004f, B:23:0x0044), top: B:46:0x0002, inners: #0, #2, #3 }] */
                        @Override // p000X.C4EF
                        /*
                            Code decompiled incorrectly, please refer to instructions dump.
                        */
                        public /* bridge */ /* synthetic */ void A05(Object obj, int i2) {
                            C2D2 c2d2A02;
                            C2CF c2cf2 = (C2CF) obj;
                            try {
                                if (C2B6.A00().Bc3()) {
                                    C2B6.A03("EncodedMemoryCacheProducer#onNewResultImpl");
                                }
                                if ((i2 & 1) == 1 && c2cf2 != null && (i2 & 10) == 0) {
                                    C2CF.A03(c2cf2);
                                    if (c2cf2.A07 == C2Da.A02 || (c2d2A02 = C2D2.A02(c2cf2.A0C)) == null) {
                                        ((C4L0) this).A00.CHQ(c2cf2, i2);
                                    } else {
                                        try {
                                            C2D2 c2d2ACv = (this.A02 && this.A03) ? this.A01.ACv(c2d2A02, this.A00) : null;
                                            c2d2A02.close();
                                            if (c2d2ACv != null) {
                                                try {
                                                    C2CF c2cf3 = new C2CF(c2d2ACv);
                                                    c2cf3.A08(c2cf2);
                                                    c2d2ACv.close();
                                                    try {
                                                        InterfaceC877346o interfaceC877346o2 = ((C4L0) this).A00;
                                                        interfaceC877346o2.CMz(1.0f);
                                                        interfaceC877346o2.CHQ(c2cf3, i2);
                                                        c2cf3.close();
                                                    } catch (Throwable th2) {
                                                        c2cf3.close();
                                                        throw th2;
                                                    }
                                                } catch (Throwable th3) {
                                                    c2d2ACv.close();
                                                    throw th3;
                                                }
                                            }
                                        } catch (Throwable th4) {
                                            c2d2A02.close();
                                            throw th4;
                                        }
                                    }
                                } else {
                                    ((C4L0) this).A00.CHQ(c2cf2, i2);
                                }
                                if (C2B6.A00().Bc3()) {
                                    C2B6.A02();
                                }
                            } catch (Throwable th5) {
                                C2B6.A01();
                                throw th5;
                            }
                        }
                    };
                    interfaceC90394Jt.CMg(c4Hb, "EncodedMemoryCacheProducer", interfaceC90394Jt.Crj(c4Hb, "EncodedMemoryCacheProducer") ? C52792Wy.A00("cached_value_found", "false") : null);
                    this.A02.CjS(c4l0, c4Hb);
                }
                if (C2B6.A00().Bc3()) {
                    return;
                }
                C2B6.A02();
                return;
            }
            c2d2AW5 = null;
            c2cf = null;
            if (c2cf == null) {
                if (c46j.A06.mValue < EnumC49242Fa.ENCODED_MEMORY_CACHE.mValue) {
                }
            }
            if (C2B6.A00().Bc3()) {
            }
        } catch (Throwable th2) {
            C2B6.A01();
            throw th2;
        }
    }
}
