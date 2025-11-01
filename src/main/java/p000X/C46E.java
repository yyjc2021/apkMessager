package p000X;

import android.graphics.Bitmap;
import androidx.core.view.inputmethod.EditorInfoCompat;
import com.facebook.cameracore.ardelivery.xplat.models.XplatRemoteAsset;
import java.io.IOException;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

/* renamed from: X.46E, reason: invalid class name */
/* loaded from: classes3.dex */
public abstract class C46E extends C4L0 {
    public int A00;
    public boolean A01;
    public final C2C8 A02;
    public final C2LN A03;
    public final C4Hb A04;
    public final InterfaceC90394Jt A05;
    public final /* synthetic */ C50532Km A06;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C46E(InterfaceC877346o interfaceC877346o, final C50532Km c50532Km, C4Hb c4Hb, final boolean z) {
        super(interfaceC877346o);
        this.A06 = c50532Km;
        this.A04 = c4Hb;
        C46J c46j = (C46J) c4Hb;
        this.A05 = c46j.A05;
        C2C8 c2c8 = c46j.A07.A07;
        C24750yX.A0C(c2c8);
        this.A02 = c2c8;
        this.A03 = new C2LN(new C4Jw() { // from class: X.2LM
            /* JADX WARN: Can't wrap try/catch for region: R(8:151|57|15e|62|(6:(9:66|(1:72)|154|73|146|74|(19:76|(1:78)|152|79|144|83|(1:85)|86|(1:88)|(1:90)|91|(1:93)|94|(1:96)|149|97|(3:101|(4:104|(3:157|106|160)(1:159)|158|102)|156)|107|108)(0)|131|132)(2:65|70)|146|74|(0)(0)|131|132)|71|154|73) */
            /* JADX WARN: Code restructure failed: missing block: B:128:0x02e2, code lost:
            
                r1 = e;
             */
            /* JADX WARN: Code restructure failed: missing block: B:129:0x02e3, code lost:
            
                r3 = null;
             */
            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Removed duplicated region for block: B:50:0x0148  */
            /* JADX WARN: Removed duplicated region for block: B:76:0x0196 A[Catch: 3mb -> 0x026f, Exception -> 0x02e2, all -> 0x030c, TryCatch #2 {3mb -> 0x026f, blocks: (B:74:0x018d, B:76:0x0196, B:79:0x01a8, B:82:0x01b4, B:111:0x026e), top: B:146:0x018d }] */
            /* JADX WARN: Removed duplicated region for block: B:78:0x01a6  */
            /* JADX WARN: Type inference failed for: r11v0, types: [android.net.Uri, java.lang.Object] */
            /* JADX WARN: Type inference failed for: r11v1, types: [X.4Jt] */
            /* JADX WARN: Type inference failed for: r11v2, types: [X.4Jt] */
            /* JADX WARN: Type inference failed for: r13v4, types: [X.3dT] */
            /* JADX WARN: Type inference failed for: r13v5, types: [X.3dT] */
            /* JADX WARN: Type inference failed for: r3v13, types: [int] */
            /* JADX WARN: Type inference failed for: r3v19, types: [X.4LQ] */
            /* JADX WARN: Type inference failed for: r3v24 */
            /* JADX WARN: Type inference failed for: r3v25 */
            /* JADX WARN: Type inference failed for: r3v5, types: [int] */
            @Override // p000X.C4Jw
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public final void Ct0(C2CF c2cf, int i) throws IOException {
                boolean z2;
                long j;
                InterfaceC75343ct interfaceC75343ctA08;
                ?? AMc;
                C4LQ c4lqAMc;
                Runnable runnable;
                Set set;
                int iA07;
                int i2 = i;
                if (c2cf == null) {
                    return;
                }
                C46E c46e = this.A00;
                C4Hb c4Hb2 = c46e.A04;
                C46J c46j2 = (C46J) c4Hb2;
                C2CD c2cd = c46j2.A07;
                C2CF.A03(c2cf);
                c4Hb2.Ck4("image_format", c2cf.A07.A01);
                ?? r11 = c2cd.A05;
                c2cf.A09 = r11.toString();
                EnumC48592Cb enumC48592Cb = c2cd.A0B;
                if (enumC48592Cb == null) {
                    enumC48592Cb = c50532Km.A02;
                }
                boolean z3 = (i & 16) == 16;
                if ((enumC48592Cb == EnumC48592Cb.A02 || (enumC48592Cb == EnumC48592Cb.A03 && !z3)) && (c50532Km.A07 || !C0CP.A04(r11))) {
                    C49272Fd c49272Fd = c2cd.A0A;
                    C24750yX.A0C(c49272Fd);
                    c2cf.A03 = AbstractC54562bx.A00(c2cd.A09, c49272Fd, c2cf, EditorInfoCompat.MEMORY_EFFICIENT_TEXT_LENGTH);
                }
                if (c46j2.A04.AnL().A09) {
                    C2CF.A03(c2cf);
                    if (c2cf.A07 == C2E0.A07) {
                        int iA00 = C2CG.A00(c46e.A02.A03);
                        int i3 = c2cf.A03;
                        C2CF.A03(c2cf);
                        int i4 = c2cf.A05;
                        C2CF.A03(c2cf);
                        while ((((i4 * c2cf.A01) * iA00) / i3) / i3 > 104857600) {
                            i3 *= 2;
                        }
                        c2cf.A03 = i3;
                    }
                }
                int i5 = c46e.A00;
                C2CF.A03(c2cf);
                if ((c2cf.A07 != C2E0.A07 && (i & 1) != 1) || c46e.A01 || !c2cf.A09()) {
                    return;
                }
                C2CF.A03(c2cf);
                if (C24750yX.areEqual(c2cf.A07, C2E0.A04)) {
                    C2C8 c2c82 = c46e.A02;
                    C2CF.A03(c2cf);
                    long j2 = c2cf.A05;
                    C2CF.A03(c2cf);
                    long j3 = c2cf.A01;
                    Bitmap.Config config = c2c82.A03;
                    if (j2 * j3 * C2CG.A00(config) > 104857600) {
                        StringBuilder sbA0k = AnonymousClass001.A0k();
                        sbA0k.append("Image is too big to attempt decoding: w = ");
                        C2CF.A03(c2cf);
                        sbA0k.append(c2cf.A05);
                        sbA0k.append(", h = ");
                        C2CF.A03(c2cf);
                        sbA0k.append(c2cf.A01);
                        sbA0k.append(", pixel config = ");
                        sbA0k.append(config);
                        IllegalStateException illegalStateExceptionA0Q = AnonymousClass001.A0Q(", max bitmap size = 104857600", sbA0k);
                        c46e.A05.CMe(c4Hb2, "DecodeProducer", illegalStateExceptionA0Q, null);
                        C46E.A01(c46e, true);
                        ((C4L0) c46e).A00.onFailure(illegalStateExceptionA0Q);
                        return;
                    }
                }
                C2CF.A03(c2cf);
                C2Da c2Da = c2cf.A07;
                C24750yX.A0C(c2Da);
                String str = c2Da.A01;
                String strA0A = XplatRemoteAsset.UNKNOWN;
                C2CF.A03(c2cf);
                int i6 = c2cf.A05;
                C2CF.A03(c2cf);
                String strA0A2 = AbstractC10760Rg.A0A('x', i6, c2cf.A01);
                String strValueOf = String.valueOf(c2cf.A03);
                boolean z4 = (i & 1) == 1;
                if (z4) {
                    z2 = (i & 8) != 8;
                }
                boolean z5 = (i & 4) == 4;
                C78303kQ c78303kQ = c2cd.A09;
                if (c78303kQ != null) {
                    strA0A = AbstractC10760Rg.A0A('x', c78303kQ.A03, c78303kQ.A02);
                }
                try {
                    C2LN c2ln = c46e.A03;
                    synchronized (c2ln) {
                        try {
                            j = c2ln.A01 - c2ln.A02;
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                    String string = r11.toString();
                    C24750yX.A0C(string);
                    try {
                        if (z2 || z5) {
                            int iA05 = c2cf.A05();
                            iA07 = iA05;
                            if (z2 || z5) {
                                interfaceC75343ctA08 = C54572by.A03;
                                AMc = iA05;
                            }
                            r11 = c46e.A05;
                            r11.CMi(c4Hb2, "DecodeProducer");
                            C24750yX.A0F(interfaceC75343ctA08);
                            C50532Km c50532Km2 = c46e.A06;
                            runnable = c50532Km2.A04;
                            if (runnable == null) {
                                boolean z6 = ((Boolean) c50532Km2.A00.get()).booleanValue();
                                try {
                                    AMc = c50532Km2.A03.AMc(c46e.A02, c2cf, interfaceC75343ctA08, AMc);
                                    c4lqAMc = AMc;
                                } catch (OutOfMemoryError e) {
                                    if (!z6) {
                                        throw e;
                                    }
                                    runnable.run();
                                    System.gc();
                                    c4lqAMc = c50532Km2.A03.AMc(c46e.A02, c2cf, interfaceC75343ctA08, AMc);
                                }
                                try {
                                    if (c2cf.A03 != 1) {
                                        i2 = i | 16;
                                    }
                                    r11.CMg(c4Hb2, "DecodeProducer", C46E.A00(c4lqAMc, interfaceC75343ctA08, c46e, str, strA0A2, strA0A, strValueOf, j, z4));
                                    C2CF.A03(c2cf);
                                    c4Hb2.Ck4("encoded_width", Integer.valueOf(c2cf.A05));
                                    C2CF.A03(c2cf);
                                    c4Hb2.Ck4("encoded_height", Integer.valueOf(c2cf.A01));
                                    c4Hb2.Ck4("encoded_size", Integer.valueOf(c2cf.A05()));
                                    C2CF.A03(c2cf);
                                    c4Hb2.Ck4("image_color_space", c2cf.A06);
                                    if (c4lqAMc instanceof C2D5) {
                                        c4Hb2.Ck4("bitmap_config", String.valueOf(((C2D5) c4lqAMc).A04.getConfig()));
                                    }
                                    if (c4lqAMc != null) {
                                        c4lqAMc.Ck5(c4Hb2.Anh());
                                    }
                                    c4Hb2.Ck4("last_scan_num", Integer.valueOf(i5));
                                    C2D2 c2d2A01 = c4lqAMc != null ? C2D2.A01(c50532Km2.A01.A00, C2D2.A06, c4lqAMc) : null;
                                    boolean z7 = (i2 & 1) == 1;
                                    try {
                                        C46E.A01(c46e, z7);
                                        if (z7 && (set = c50532Km2.A05) != null) {
                                            Iterator it = set.iterator();
                                            while (it.hasNext()) {
                                                it.next();
                                                if (c2d2A01 != null) {
                                                    C54862cU.A00(c2d2A01, c2cd);
                                                }
                                            }
                                        }
                                        ((C4L0) c46e).A00.CHQ(c2d2A01, i2);
                                        C2D2.A04(c2d2A01);
                                    } catch (Throwable th2) {
                                        C2D2.A04(c2d2A01);
                                        throw th2;
                                    }
                                } catch (Exception e2) {
                                    e = e2;
                                    C24750yX.A0F(interfaceC75343ctA08);
                                    r11.CMe(c4Hb2, "DecodeProducer", e, C46E.A00(c4lqAMc, interfaceC75343ctA08, c46e, str, strA0A2, strA0A, strValueOf, j, z4));
                                    C46E.A01(c46e, true);
                                    ((C4L0) c46e).A00.onFailure(e);
                                    return;
                                }
                            }
                            return;
                        }
                        iA07 = c46e.A07(c2cf);
                        C24750yX.A0F(interfaceC75343ctA08);
                        C50532Km c50532Km22 = c46e.A06;
                        runnable = c50532Km22.A04;
                        if (runnable == null) {
                        }
                        return;
                    } catch (C79453mb e3) {
                        C2CF c2cf2 = e3.encodedImage;
                        String message = e3.getMessage();
                        C2D2 c2d2A02 = C2D2.A02(c2cf2.A0C);
                        String string2 = "";
                        if (c2d2A02 != null) {
                            int iMin = Math.min(c2cf2.A05(), 10);
                            byte[] bArr = new byte[iMin];
                            try {
                                InterfaceC76753fy interfaceC76753fy = (InterfaceC76753fy) c2d2A02.A09();
                                if (interfaceC76753fy != null) {
                                    interfaceC76753fy.read(0, bArr, 0, iMin);
                                    c2d2A02.close();
                                    StringBuilder sbA0l = AnonymousClass001.A0l(iMin * 2);
                                    for (int i7 = 0; i7 < iMin; i7++) {
                                        sbA0l.append(String.format("%02X", Byte.valueOf(bArr[i7])));
                                    }
                                    string2 = sbA0l.toString();
                                }
                            } finally {
                                c2d2A02.close();
                            }
                        }
                        AbstractC17300kB.A0B("ProgressiveDecoder", "%s, {uri: %s, firstEncodedBytes: %s, length: %d}", message, string, string2, Integer.valueOf(c2cf2.A05()));
                        throw e3;
                    }
                    interfaceC75343ctA08 = c46e.A08();
                    AMc = iA07;
                    r11 = c46e.A05;
                    r11.CMi(c4Hb2, "DecodeProducer");
                } finally {
                    c2cf.close();
                }
            }
        }, c50532Km.A06, c2c8.A01);
        c4Hb.A5V(new AbstractC88564Au() { // from class: X.2LQ
            @Override // p000X.AbstractC88564Au
            public void A00() {
                if (z) {
                    C46E c46e = this.A00;
                    C46E.A01(c46e, true);
                    ((C4L0) c46e).A00.BtI();
                }
            }

            @Override // p000X.AbstractC88564Au
            public void A01() {
                C46E c46e = this.A00;
                if (c46e.A04.BYd()) {
                    c46e.A03.A03();
                }
            }
        });
    }

    public static final C52792Wy A00(C4LQ c4lq, InterfaceC75343ct interfaceC75343ct, C46E c46e, String str, String str2, String str3, String str4, long j, boolean z) {
        HashMap map;
        Map mapAnh;
        Object obj;
        String string = null;
        if (!c46e.A05.Crj(c46e.A04, "DecodeProducer")) {
            return null;
        }
        String strValueOf = String.valueOf(j);
        String strValueOf2 = String.valueOf(((C54572by) interfaceC75343ct).A02);
        String strValueOf3 = String.valueOf(z);
        if (c4lq != null && (mapAnh = c4lq.Anh()) != null && (obj = mapAnh.get("non_fatal_decode_error")) != null) {
            string = obj.toString();
        }
        boolean z2 = c4lq instanceof C2D5;
        String strA00 = C18M.A00(1251);
        String strA002 = AnonymousClass000.A00(258);
        if (z2) {
            Bitmap bitmap = ((C2D5) c4lq).A04;
            C24750yX.A0C(bitmap);
            String strA0A = AbstractC10760Rg.A0A('x', bitmap.getWidth(), bitmap.getHeight());
            map = new HashMap(8);
            map.put("bitmapSize", strA0A);
            map.put(strA002, strValueOf);
            map.put("hasGoodQuality", strValueOf2);
            map.put("isFinal", strValueOf3);
            map.put(strA00, str2);
            map.put("imageFormat", str);
            map.put("requestedImageSize", str3);
            map.put("sampleSize", str4);
            map.put("byteCount", AbstractC10760Rg.A0D(bitmap.getByteCount(), ""));
        } else {
            map = new HashMap(7);
            map.put(strA002, strValueOf);
            map.put("hasGoodQuality", strValueOf2);
            map.put("isFinal", strValueOf3);
            map.put(strA00, str2);
            map.put("imageFormat", str);
            map.put("requestedImageSize", str3);
            map.put("sampleSize", str4);
        }
        if (string != null) {
            map.put("non_fatal_decode_error", string);
        }
        return new C52792Wy(map);
    }

    public static final void A01(C46E c46e, boolean z) {
        synchronized (c46e) {
            if (z) {
                if (!c46e.A01) {
                    ((C4L0) c46e).A00.CMz(1.0f);
                    c46e.A01 = true;
                    c46e.A03.A02();
                }
            }
        }
    }

    @Override // p000X.C4L0, p000X.C4EF
    public void A04(float f) {
        super.A04(f * 0.99f);
    }

    @Override // p000X.C4EF
    public /* bridge */ /* synthetic */ void A05(Object obj, int i) {
        C18050lX c18050lX;
        C18050lX c18050lX2;
        C2CF c2cf = (C2CF) obj;
        if (!C2B6.A00().Bc3()) {
            boolean z = true;
            if ((i & 1) == 1) {
                if (c2cf == null) {
                    C4Hb c4Hb = this.A04;
                    boolean zAreEqual = C24750yX.areEqual(c4Hb.AnX(), true);
                    C46J c46j = (C46J) c4Hb;
                    c18050lX2 = (c46j.A06 == EnumC49242Fa.FULL_FETCH || zAreEqual || !c46j.A04.AnL().A0Q) ? new C18050lX("Encoded image is null.") : new C91564Ph("Image not found in cache");
                    c46j.A04.AnL();
                } else if (!c2cf.A09()) {
                    c18050lX2 = new C18050lX("Encoded image is not valid.");
                }
                A01(this, true);
                ((C4L0) this).A00.onFailure(c18050lX2);
                return;
            }
            z = false;
            if (A09(c2cf, i)) {
                boolean z2 = (i & 4) == 4;
                if (z || z2 || this.A04.BYd()) {
                    this.A03.A03();
                    return;
                }
                return;
            }
            return;
        }
        C2B6.A03("DecodeProducer#onNewResultImpl");
        boolean z3 = true;
        try {
            if ((i & 1) == 1) {
                if (c2cf == null) {
                    C4Hb c4Hb2 = this.A04;
                    boolean zAreEqual2 = C24750yX.areEqual(c4Hb2.AnX(), true);
                    C46J c46j2 = (C46J) c4Hb2;
                    c18050lX = (c46j2.A06 == EnumC49242Fa.FULL_FETCH || zAreEqual2 || !c46j2.A04.AnL().A0Q) ? new C18050lX("Encoded image is null.") : new C91564Ph("Image not found in cache");
                    c46j2.A04.AnL();
                } else if (!c2cf.A09()) {
                    c18050lX = new C18050lX("Encoded image is not valid.");
                }
                A01(this, true);
                ((C4L0) this).A00.onFailure(c18050lX);
            }
            z3 = false;
            if (A09(c2cf, i)) {
                boolean z4 = (i & 4) == 4;
                if (z3 || z4 || this.A04.BYd()) {
                    this.A03.A03();
                }
            }
        } finally {
            C2B6.A02();
        }
    }

    public abstract int A07(C2CF c2cf);

    public abstract C54572by A08();

    public boolean A09(C2CF c2cf, int i) {
        return this.A03.A04(c2cf, i);
    }
}
