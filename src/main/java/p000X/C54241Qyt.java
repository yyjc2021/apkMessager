package p000X;

import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import redex.C$StoreFenceHelper;

/* renamed from: X.Qyt */
/* loaded from: classes10.dex */
public final class C54241Qyt implements InterfaceC56106Rw6 {
    public Context A00;
    public InterfaceC56106Rw6 A01;
    public InterfaceC56106Rw6 A02;
    public InterfaceC56106Rw6 A03;
    public InterfaceC56106Rw6 A04;
    public InterfaceC56106Rw6 A05;
    public InterfaceC56106Rw6 A06;
    public InterfaceC56106Rw6 A07;
    public InterfaceC56106Rw6 A08;
    public List A09;
    public InterfaceC56106Rw6 A0A;

    public C54241Qyt(Context context, String str) {
        C133106Nl c133106Nl = new C133106Nl(new C133096Nk(), str, 8000, 8000);
        this.A00 = context.getApplicationContext();
        this.A02 = c133106Nl;
        this.A09 = AnonymousClass001.A0t();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    private void A00(InterfaceC56106Rw6 interfaceC56106Rw6) {
        int i = 0;
        while (true) {
            List list = this.A09;
            if (i >= list.size()) {
                return;
            }
            interfaceC56106Rw6.A7p((InterfaceC55897Rrz) list.get(i));
            i++;
        }
    }

    @Override // p000X.InterfaceC56106Rw6
    public void A7p(InterfaceC55897Rrz interfaceC55897Rrz) {
        AbstractC116205dI.A01(interfaceC55897Rrz);
        this.A02.A7p(interfaceC55897Rrz);
        this.A09.add(interfaceC55897Rrz);
        InterfaceC56106Rw6 interfaceC56106Rw6 = this.A05;
        if (interfaceC56106Rw6 != null) {
            interfaceC56106Rw6.A7p(interfaceC55897Rrz);
        }
        InterfaceC56106Rw6 interfaceC56106Rw62 = this.A01;
        if (interfaceC56106Rw62 != null) {
            interfaceC56106Rw62.A7p(interfaceC55897Rrz);
        }
        InterfaceC56106Rw6 interfaceC56106Rw63 = this.A03;
        if (interfaceC56106Rw63 != null) {
            interfaceC56106Rw63.A7p(interfaceC55897Rrz);
        }
        InterfaceC56106Rw6 interfaceC56106Rw64 = this.A07;
        if (interfaceC56106Rw64 != null) {
            interfaceC56106Rw64.A7p(interfaceC55897Rrz);
        }
        InterfaceC56106Rw6 interfaceC56106Rw65 = this.A08;
        if (interfaceC56106Rw65 != null) {
            interfaceC56106Rw65.A7p(interfaceC55897Rrz);
        }
        InterfaceC56106Rw6 interfaceC56106Rw66 = this.A04;
        if (interfaceC56106Rw66 != null) {
            interfaceC56106Rw66.A7p(interfaceC55897Rrz);
        }
        InterfaceC56106Rw6 interfaceC56106Rw67 = this.A06;
        if (interfaceC56106Rw67 != null) {
            interfaceC56106Rw67.A7p(interfaceC55897Rrz);
        }
    }

    @Override // p000X.InterfaceC56106Rw6, p000X.InterfaceC165177nU
    public Map BAo() {
        InterfaceC56106Rw6 interfaceC56106Rw6 = this.A0A;
        return interfaceC56106Rw6 == null ? Collections.emptyMap() : interfaceC56106Rw6.BAo();
    }

    @Override // p000X.InterfaceC56106Rw6
    public Uri BME() {
        InterfaceC56106Rw6 interfaceC56106Rw6 = this.A0A;
        if (interfaceC56106Rw6 == null) {
            return null;
        }
        return interfaceC56106Rw6.BME();
    }

    /* JADX WARN: Removed duplicated region for block: B:113:0x00f5  */
    @Override // p000X.InterfaceC56106Rw6, p000X.InterfaceC165177nU
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public long Cf9(C6OB c6ob) {
        InterfaceC56106Rw6 interfaceC56106Rw6;
        AbstractC116205dI.A06(AnonymousClass001.A1T(this.A0A));
        Uri uri = c6ob.A06;
        String scheme = uri.getScheme();
        String scheme2 = uri.getScheme();
        if (TextUtils.isEmpty(scheme2) || AbstractC57752iI.A00(scheme2, "file")) {
            String path = uri.getPath();
            if (path == null || !path.startsWith("/android_asset/")) {
                if (this.A05 == null) {
                    InterfaceC56106Rw6 c6oc = new C6OC(false);
                    this.A05 = c6oc;
                    A00(c6oc);
                }
                interfaceC56106Rw6 = this.A05;
            } else {
                if (this.A01 == null) {
                    Context context = this.A00;
                    C51422Ot4 c51422Ot4 = new C51422Ot4(false);
                    c51422Ot4.A00 = context.getAssets();
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    this.A01 = c51422Ot4;
                    A00(c51422Ot4);
                }
                interfaceC56106Rw6 = this.A01;
            }
        } else if (!"asset".equals(scheme)) {
            if ("content".equals(scheme)) {
                if (this.A03 == null) {
                    Context context2 = this.A00;
                    Ot5 ot5 = new Ot5(false);
                    ot5.A00 = context2.getContentResolver();
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    this.A03 = ot5;
                    A00(ot5);
                }
                interfaceC56106Rw6 = this.A03;
            } else if ("rtmp".equals(scheme)) {
                interfaceC56106Rw6 = this.A07;
                if (interfaceC56106Rw6 == null) {
                    try {
                        InterfaceC56106Rw6 interfaceC56106Rw62 = (InterfaceC56106Rw6) AbstractC50864Ofz.A0u(Class.forName("androidx.media3.datasource.rtmp.RtmpDataSource"));
                        this.A07 = interfaceC56106Rw62;
                        A00(interfaceC56106Rw62);
                    } catch (ClassNotFoundException unused) {
                        AbstractC116545dq.A04("DefaultDataSource", "Attempting to play RTMP stream without depending on the RTMP extension");
                    } catch (Exception e) {
                        throw C18N.A0r("Error instantiating RTMP extension", e);
                    }
                    interfaceC56106Rw6 = this.A07;
                    if (interfaceC56106Rw6 == null) {
                        interfaceC56106Rw6 = this.A02;
                        this.A07 = interfaceC56106Rw6;
                    }
                }
            } else if ("udp".equals(scheme)) {
                if (this.A08 == null) {
                    InterfaceC56106Rw6 c51427OtA = new C51427OtA();
                    this.A08 = c51427OtA;
                    A00(c51427OtA);
                }
                interfaceC56106Rw6 = this.A08;
            } else if ("data".equals(scheme)) {
                if (this.A04 == null) {
                    InterfaceC56106Rw6 c51424Ot7 = new C51424Ot7(false);
                    this.A04 = c51424Ot7;
                    A00(c51424Ot7);
                }
                interfaceC56106Rw6 = this.A04;
            } else if ("rawresource".equals(scheme) || "android.resource".equals(scheme)) {
                if (this.A06 == null) {
                    Context context3 = this.A00;
                    C51423Ot6 c51423Ot6 = new C51423Ot6(false);
                    c51423Ot6.A00 = context3.getApplicationContext();
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    this.A06 = c51423Ot6;
                    A00(c51423Ot6);
                }
                interfaceC56106Rw6 = this.A06;
            } else {
                interfaceC56106Rw6 = this.A02;
            }
        }
        this.A0A = interfaceC56106Rw6;
        return interfaceC56106Rw6.Cf9(c6ob);
    }

    @Override // p000X.InterfaceC56106Rw6, p000X.InterfaceC165177nU
    public void close() {
        InterfaceC56106Rw6 interfaceC56106Rw6 = this.A0A;
        if (interfaceC56106Rw6 != null) {
            try {
                interfaceC56106Rw6.close();
            } finally {
                this.A0A = null;
            }
        }
    }

    @Override // p000X.InterfaceC55595RlI, p000X.InterfaceC165177nU
    public int read(byte[] bArr, int i, int i2) {
        InterfaceC56106Rw6 interfaceC56106Rw6 = this.A0A;
        AbstractC116205dI.A01(interfaceC56106Rw6);
        return interfaceC56106Rw6.read(bArr, i, i2);
    }
}
