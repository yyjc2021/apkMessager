package p000X;

import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import redex.C$StoreFenceHelper;

/* loaded from: classes10.dex */
public final class RHA implements InterfaceC56105Rw5 {
    public Context A00;
    public InterfaceC56105Rw5 A01;
    public InterfaceC56105Rw5 A02;
    public InterfaceC56105Rw5 A03;
    public InterfaceC56105Rw5 A04;
    public InterfaceC56105Rw5 A05;
    public InterfaceC56105Rw5 A06;
    public InterfaceC56105Rw5 A07;
    public InterfaceC56105Rw5 A08;
    public List A09;
    public InterfaceC56105Rw5 A0A;

    private void A00() {
        List list = this.A09;
        if (0 < list.size()) {
            list.get(0);
            AbstractC116205dI.A01(null);
            throw C0RU.createAndThrow();
        }
    }

    @Override // p000X.InterfaceC56105Rw5
    public Map BAo() {
        InterfaceC56105Rw5 interfaceC56105Rw5 = this.A0A;
        return interfaceC56105Rw5 == null ? Collections.emptyMap() : interfaceC56105Rw5.BAo();
    }

    @Override // p000X.InterfaceC56105Rw5
    public Uri BME() {
        InterfaceC56105Rw5 interfaceC56105Rw5 = this.A0A;
        if (interfaceC56105Rw5 == null) {
            return null;
        }
        return interfaceC56105Rw5.BME();
    }

    /* JADX WARN: Removed duplicated region for block: B:50:0x00f2  */
    @Override // p000X.InterfaceC56105Rw5
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public long CfB(C53717QYy c53717QYy) {
        InterfaceC56105Rw5 interfaceC56105Rw5;
        AbstractC116205dI.A06(AnonymousClass001.A1T(this.A0A));
        Uri uri = c53717QYy.A05;
        String scheme = uri.getScheme();
        String scheme2 = uri.getScheme();
        if (TextUtils.isEmpty(scheme2) || AbstractC57752iI.A00(scheme2, "file")) {
            String path = uri.getPath();
            if (path == null || !path.startsWith("/android_asset/")) {
                if (this.A05 == null) {
                    this.A05 = new Pbk();
                    A00();
                }
                interfaceC56105Rw5 = this.A05;
            } else {
                if (this.A01 == null) {
                    Context context = this.A00;
                    Pbg pbg = new Pbg();
                    pbg.A00 = context.getAssets();
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    this.A01 = pbg;
                    A00();
                }
                interfaceC56105Rw5 = this.A01;
            }
        } else if (!"asset".equals(scheme)) {
            if ("content".equals(scheme)) {
                if (this.A03 == null) {
                    Context context2 = this.A00;
                    C52123Pbh c52123Pbh = new C52123Pbh();
                    c52123Pbh.A00 = context2.getContentResolver();
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    this.A03 = c52123Pbh;
                    A00();
                }
                interfaceC56105Rw5 = this.A03;
            } else if ("rtmp".equals(scheme)) {
                interfaceC56105Rw5 = this.A07;
                if (interfaceC56105Rw5 == null) {
                    try {
                        this.A07 = (InterfaceC56105Rw5) AbstractC50864Ofz.A0u(Class.forName("fb.androidx.media3.datasource.rtmp.RtmpDataSource"));
                        A00();
                    } catch (ClassNotFoundException unused) {
                        AbstractC116545dq.A04("DefaultDataSource", "Attempting to play RTMP stream without depending on the RTMP extension");
                    } catch (Exception e) {
                        throw C18N.A0r("Error instantiating RTMP extension", e);
                    }
                    interfaceC56105Rw5 = this.A07;
                    if (interfaceC56105Rw5 == null) {
                        interfaceC56105Rw5 = this.A02;
                        this.A07 = interfaceC56105Rw5;
                    }
                }
            } else if ("udp".equals(scheme)) {
                if (this.A08 == null) {
                    this.A08 = new Pbl();
                    A00();
                }
                interfaceC56105Rw5 = this.A08;
            } else if ("data".equals(scheme)) {
                if (this.A04 == null) {
                    this.A04 = new Pbj();
                    A00();
                }
                interfaceC56105Rw5 = this.A04;
            } else if ("rawresource".equals(scheme) || "android.resource".equals(scheme)) {
                if (this.A06 == null) {
                    Context context3 = this.A00;
                    Pbi pbi = new Pbi();
                    pbi.A00 = context3.getApplicationContext();
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    this.A06 = pbi;
                    A00();
                }
                interfaceC56105Rw5 = this.A06;
            } else {
                interfaceC56105Rw5 = this.A02;
            }
        }
        this.A0A = interfaceC56105Rw5;
        return interfaceC56105Rw5.CfB(c53717QYy);
    }

    @Override // p000X.InterfaceC56105Rw5
    public void close() {
        InterfaceC56105Rw5 interfaceC56105Rw5 = this.A0A;
        if (interfaceC56105Rw5 != null) {
            try {
                interfaceC56105Rw5.close();
            } finally {
                this.A0A = null;
            }
        }
    }

    @Override // p000X.InterfaceC55595RlI, p000X.InterfaceC165177nU
    public int read(byte[] bArr, int i, int i2) {
        InterfaceC56105Rw5 interfaceC56105Rw5 = this.A0A;
        AbstractC116205dI.A01(interfaceC56105Rw5);
        return interfaceC56105Rw5.read(bArr, i, i2);
    }
}
