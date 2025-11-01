package p000X;

import com.facebook.common.dextricks.Constants;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;

/* renamed from: X.32V, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C32V extends C4L0 {
    public InterfaceC90034Hy A00;
    public InterfaceC90384Js A01;
    public C2CF A02;
    public C2DU A03;
    public C2EG A04;
    public C2CD A05;
    public boolean A06;

    private void A00(InputStream inputStream, OutputStream outputStream, int i) throws IOException {
        C2DU c2du = this.A03;
        byte[] bArr = (byte[]) c2du.get(Constants.LOAD_RESULT_DEX2OAT_CLASSPATH_SET);
        int i2 = i;
        while (i2 > 0) {
            try {
                int i3 = inputStream.read(bArr, 0, Math.min(Constants.LOAD_RESULT_DEX2OAT_CLASSPATH_SET, i2));
                if (i3 < 0) {
                    break;
                } else if (i3 > 0) {
                    outputStream.write(bArr, 0, i3);
                    i2 -= i3;
                }
            } finally {
                c2du.Cml(bArr);
            }
        }
        if (i2 > 0) {
            throw AnonymousClass001.A0H(String.format(null, "Failed to read %d bytes - finished %d short", AnonymousClass001.A1a(Integer.valueOf(i), i2)));
        }
    }

    @Override // p000X.C4EF
    public /* bridge */ /* synthetic */ void A05(Object obj, int i) throws IOException {
        int i2;
        C54172bG c54172bG;
        InputStream inputStreamA06;
        C2CF c2cf;
        C2CF c2cf2 = (C2CF) obj;
        if ((i & 1) == 1) {
            InterfaceC90384Js interfaceC90384Js = this.A01;
            C2CD c2cd = this.A05;
            C4K8 c4k8 = (C4K8) interfaceC90384Js.get();
            C52292Tj c52292TjA00 = AbstractC53002Ya.A00(c4k8.BEQ(), c4k8.Axj(), c2cd, c4k8.Akw());
            if (c52292TjA00 == null) {
                ((C4L0) this).A00.onFailure(C62182ro.A00(c2cd));
                return;
            }
            C2CF c2cf3 = this.A02;
            if (c2cf3 != null && c2cf2 != null) {
                C3La c3La = c2cf2.A08;
                try {
                    if (c3La != null) {
                        try {
                            i2 = c3La.A00;
                            c54172bG = new C54172bG(this.A04.A01, c2cf2.A05() + i2);
                            inputStreamA06 = c2cf3.A06();
                        } catch (IOException e) {
                            AbstractC17300kB.A08("PartialDiskCacheProducer", "Error while merging image data", e);
                            ((C4L0) this).A00.onFailure(e);
                        }
                        if (inputStreamA06 != null) {
                            A00(inputStreamA06, c54172bG, i2);
                            InputStream inputStreamA062 = c2cf2.A06();
                            if (inputStreamA062 != null) {
                                A00(inputStreamA062, c54172bG, c2cf2.A05());
                                C2D2 c2d2A03 = C2D2.A03(c54172bG.A00());
                                try {
                                    c2cf = new C2CF(c2d2A03);
                                } catch (Throwable th) {
                                    th = th;
                                }
                                try {
                                    c2cf.A07();
                                    ((C4L0) this).A00.CHQ(c2cf, 1);
                                    c2cf.close();
                                    C2D2.A04(c2d2A03);
                                    c2cf2.close();
                                    c2cf3.close();
                                    c52292TjA00.A07(this.A00);
                                    return;
                                } catch (Throwable th2) {
                                    th = th2;
                                    c2cf.close();
                                    C2D2.A04(c2d2A03);
                                    throw th;
                                }
                            }
                            C0CO.A02(inputStreamA062);
                        } else {
                            C0CO.A02(inputStreamA06);
                        }
                        throw C0RU.createAndThrow();
                    }
                } catch (Throwable th3) {
                    c2cf2.close();
                    c2cf3.close();
                    throw th3;
                }
            }
            if (this.A06 && (i & 8) == 8 && c2cf2 != null) {
                C2CF.A03(c2cf2);
                if (c2cf2.A07 != C2Da.A02) {
                    c52292TjA00.A08(this.A00, c2cf2);
                }
            }
            ((C4L0) this).A00.CHQ(c2cf2, i);
        }
    }
}
