package p000X;

import android.net.Uri;
import com.facebook.tigon.tigonhuc.HucClient;
import java.util.Collections;
import java.util.Map;
import redex.C$StoreFenceHelper;

/* renamed from: X.Qyv */
/* loaded from: classes10.dex */
public final class C54243Qyv implements InterfaceC56106Rw6, InterfaceC165167nT {
    public static final C52864Puk A0B;
    public int A00;
    public int A01;
    public C115915ck A02;
    public AbstractC152207Ac A03;
    public InterfaceC165187nV A04;
    public InterfaceC161377h1 A05;
    public C139526g2 A06;
    public String A07;
    public boolean A08;
    public C51725OzN A09;
    public volatile InterfaceC56106Rw6 A0A;

    static {
        C52864Puk c52864Puk = new C52864Puk();
        c52864Puk.A01 = HucClient.BODY_UPLOAD_TIMEOUT_SECONDS;
        c52864Puk.A00 = 12;
        c52864Puk.A02 = new C51370Orq(c52864Puk, HucClient.BODY_UPLOAD_TIMEOUT_SECONDS, 0);
        c52864Puk.A03 = AnonymousClass001.A0w();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        A0B = c52864Puk;
    }

    public static final C6OB A00(C6OB c6ob, C54243Qyv c54243Qyv, String str, String str2, boolean z) {
        C6OE c6oe = new C6OE(c54243Qyv.A06.A08, str, str2, z);
        Map mapEmptyMap = Collections.emptyMap();
        Uri uri = c6ob.A06;
        if (uri == null) {
            uri = Uri.EMPTY;
        }
        byte[] bArr = c6ob.A0A;
        long j = c6ob.A02;
        long j2 = c6ob.A04;
        long j3 = j - j2;
        long j4 = c6ob.A03;
        if (j4 <= 0) {
            j4 = -1;
        }
        int i = c6ob.A00;
        C6OD c6odA00 = C6OD.A00(c6ob);
        int i2 = c54243Qyv.A00;
        if (i2 < 0) {
            i2 = C6OD.A00(c6ob).A04;
        }
        C6OD c6od = new C6OD(C6OF.A02, c6oe, c6odA00, C6OD.A00(c6ob).A0N, i2, C6OD.A00(c6ob).A02, C6OD.A00(c6ob).A0Q);
        String str3 = c6ob.A08;
        String str4 = str3 != null ? str3 : null;
        AbstractC116205dI.A04(uri, "The uri must be set.");
        return new C6OB(uri, c6od, str4, mapEmptyMap, bArr, 1, i, j3, j2, j4);
    }

    @Override // p000X.InterfaceC56106Rw6
    public void A7p(InterfaceC55897Rrz interfaceC55897Rrz) {
        this.A04 = (InterfaceC165187nV) AbstractC50867Og2.A0P(interfaceC55897Rrz);
    }

    @Override // p000X.InterfaceC56106Rw6, p000X.InterfaceC165177nU
    public /* synthetic */ Map BAo() {
        return Collections.emptyMap();
    }

    @Override // p000X.InterfaceC56106Rw6
    public Uri BME() {
        InterfaceC56106Rw6 interfaceC56106Rw6;
        if (this.A0A == null || (interfaceC56106Rw6 = this.A0A) == null) {
            return null;
        }
        return interfaceC56106Rw6.BME();
    }

    /* JADX WARN: Removed duplicated region for block: B:106:0x0048  */
    @Override // p000X.InterfaceC56106Rw6, p000X.InterfaceC165177nU
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public synchronized long Cf9(C6OB c6ob) {
        String str;
        boolean z;
        boolean z2;
        String str2;
        C6OB c6obA00;
        InterfaceC56106Rw6 interfaceC56106Rw6;
        C24750yX.A0G(c6ob, 0);
        C139526g2 c139526g2 = this.A06;
        String str3 = null;
        if (c139526g2 == null || (str = c139526g2.A08) == null) {
            str = "";
        }
        Uri uri = c6ob.A06;
        C24750yX.A0B(uri);
        int i = (int) C6OD.A00(c6ob).A0C;
        int i2 = C6OD.A00(c6ob).A08;
        C51725OzN c51725OzN = new C51725OzN(uri);
        c51725OzN.A00 = i;
        c51725OzN.A01 = i2;
        c51725OzN.A02 = str;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A09 = c51725OzN;
        C52864Puk c52864Puk = A0B;
        synchronized (c52864Puk) {
            C51725OzN c51725OzN2 = this.A09;
            InterfaceC56106Rw6 interfaceC56106Rw6A00 = c51725OzN2 != null ? c52864Puk.A00(c51725OzN2) : null;
            if (c139526g2 != null) {
                z = c139526g2.A00 == EnumC115975cr.PREVIEW;
            }
            if (interfaceC56106Rw6A00 == null || z) {
                byte[] bArrA01 = this.A02.A01(uri, c139526g2 != null ? c139526g2.A08 : null);
                if (bArrA01 == null || z) {
                    AbstractC152207Ac abstractC152207Ac = this.A03;
                    String str4 = this.A07;
                    boolean z3 = C6OD.A00(c6ob).A0U;
                    C6OD.A00(c6ob);
                    int i3 = z3 ? 8500 : 8000;
                    boolean z4 = C6OD.A00(c6ob).A0U;
                    C6OD.A00(c6ob);
                    int i4 = z4 ? this.A01 : 8000;
                    InterfaceC165187nV interfaceC165187nV = this.A04;
                    InterfaceC161377h1 interfaceC161377h1 = this.A05;
                    boolean z5 = this.A08;
                    AbstractC93764aE.A0j(1, c139526g2, abstractC152207Ac, str4);
                    C51726OzO c51726OzO = new C51726OzO();
                    String str5 = c139526g2.A08;
                    C24750yX.A0C(str5);
                    c51726OzO.A02 = str5;
                    InterfaceC165157nS interfaceC165157nSA01 = abstractC152207Ac.A01(interfaceC165187nV, interfaceC161377h1, c139526g2, str4, i3, i4);
                    ((AbstractC54242Qyu) c51726OzO).A02 = interfaceC165157nSA01;
                    c51726OzO.A01 = interfaceC165187nV;
                    if (interfaceC165157nSA01 instanceof C139556g5) {
                        C24750yX.A0K(interfaceC165157nSA01, "null cannot be cast to non-null type com.facebook.video.heroplayer.exocustom.WithTransactionId");
                        C139556g5 c139556g5 = (C139556g5) interfaceC165157nSA01;
                        InterfaceC165187nV interfaceC165187nV2 = c51726OzO.A01;
                        if (interfaceC165187nV2 != null) {
                            interfaceC165187nV2.D5W(c139556g5.A0F);
                        }
                    }
                    ((AbstractC54242Qyu) c51726OzO).A03 = null;
                    c51726OzO.A00 = null;
                    c51726OzO.A03 = z5;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    this.A0A = c51726OzO;
                } else {
                    this.A0A = new C54239Qyr(this.A04, bArrA01, bArrA01.length, false);
                    C51725OzN c51725OzN3 = this.A09;
                    if (c51725OzN3 != null) {
                        c52864Puk.A01(this.A0A, c51725OzN3);
                    }
                }
                z2 = false;
            } else if (interfaceC56106Rw6A00 instanceof C54239Qyr) {
                C54239Qyr c54239Qyr = (C54239Qyr) interfaceC56106Rw6A00;
                z2 = c54239Qyr.A04;
                this.A0A = new C54239Qyr(this.A04, c54239Qyr.A05, c54239Qyr.A03, z2);
            } else {
                C51727OzP c51727OzP = (C51727OzP) interfaceC56106Rw6A00;
                if (c51727OzP.A03()) {
                    this.A0A = new C54239Qyr(this.A04, ((AbstractC54242Qyu) c51727OzP).A03, ((AbstractC54242Qyu) c51727OzP).A01, true);
                    C51725OzN c51725OzN4 = this.A09;
                    if (c51725OzN4 != null) {
                        c52864Puk.A01(this.A0A, c51725OzN4);
                    }
                } else {
                    C51725OzN c51725OzN5 = this.A09;
                    if (c51725OzN5 != null) {
                        c52864Puk.A02(c51725OzN5);
                    }
                    InterfaceC165187nV interfaceC165187nV3 = this.A04;
                    if (interfaceC165187nV3 != null) {
                        c51727OzP.A06 = interfaceC165187nV3;
                    }
                    this.A0A = c51727OzP;
                }
                z2 = true;
            }
        }
        if (c139526g2 != null) {
            str2 = c139526g2.A04;
            str3 = c139526g2.A05;
        } else {
            str2 = null;
        }
        c6obA00 = A00(c6ob, this, str2, str3, z2);
        interfaceC56106Rw6 = this.A0A;
        return interfaceC56106Rw6 != null ? interfaceC56106Rw6.Cf9(c6obA00) : -1L;
    }

    @Override // p000X.InterfaceC165167nT
    public void D68() {
    }

    @Override // p000X.InterfaceC165167nT
    public void D69() {
    }

    @Override // p000X.InterfaceC165167nT
    public void cancel() {
        InterfaceC165167nT interfaceC165167nT;
        InterfaceC56106Rw6 interfaceC56106Rw6 = this.A0A;
        if (!(interfaceC56106Rw6 instanceof InterfaceC165167nT) || (interfaceC165167nT = (InterfaceC165167nT) interfaceC56106Rw6) == null) {
            return;
        }
        interfaceC165167nT.cancel();
    }

    @Override // p000X.InterfaceC56106Rw6, p000X.InterfaceC165177nU
    public synchronized void close() {
        byte[] bArr;
        if (this.A0A != null) {
            InterfaceC56106Rw6 interfaceC56106Rw6 = this.A0A;
            if (interfaceC56106Rw6 != null) {
                interfaceC56106Rw6.close();
            }
            if (this.A0A instanceof AbstractC54242Qyu) {
                AbstractC54242Qyu abstractC54242Qyu = (AbstractC54242Qyu) this.A0A;
                if (this.A09 != null && abstractC54242Qyu != null && abstractC54242Qyu.A03() && (bArr = abstractC54242Qyu.A03) != null) {
                    int length = bArr.length;
                    int i = abstractC54242Qyu.A01;
                    if (length >= i) {
                        if (i <= 0) {
                            i = abstractC54242Qyu.A00;
                        }
                        C52864Puk c52864Puk = A0B;
                        synchronized (c52864Puk) {
                            C51725OzN c51725OzN = this.A09;
                            if (c51725OzN != null) {
                                c52864Puk.A01(new C54239Qyr(this.A04, abstractC54242Qyu.A03, i, true), c51725OzN);
                            }
                        }
                        C51725OzN c51725OzN2 = this.A09;
                        if (c51725OzN2 != null) {
                            this.A02.A00(((C53743Qa9) c51725OzN2).A01, c51725OzN2.A02, abstractC54242Qyu.A03, i);
                        }
                    }
                }
            }
        }
        this.A0A = null;
    }

    @Override // p000X.InterfaceC55595RlI, p000X.InterfaceC165177nU
    public synchronized int read(byte[] bArr, int i, int i2) {
        InterfaceC56106Rw6 interfaceC56106Rw6;
        C24750yX.A0G(bArr, 0);
        interfaceC56106Rw6 = this.A0A;
        return interfaceC56106Rw6 != null ? interfaceC56106Rw6.read(bArr, i, i2) : -1;
    }
}
