package p000X;

import android.media.DeniedByServerException;
import android.media.MediaCrypto;
import android.media.MediaCryptoException;
import android.media.MediaDrm;
import android.media.NotProvisionedException;
import android.media.UnsupportedSchemeException;
import android.text.TextUtils;
import androidx.media3.common.DrmInitData;
import androidx.media3.common.util.Util;
import com.google.common.base.Charsets;
import java.nio.charset.Charset;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import redex.C$StoreFenceHelper;

/* renamed from: X.QzQ, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C54270QzQ implements InterfaceC56012RuI {
    public static final InterfaceC55600RlN A03 = new InterfaceC55600RlN() { // from class: X.QzO
        @Override // p000X.InterfaceC55600RlN
        public final InterfaceC56012RuI A3r(UUID uuid) throws C52304PkI {
            int i;
            C52304PkI c52304PkI;
            try {
                try {
                    C54270QzQ c54270QzQ = new C54270QzQ();
                    AbstractC116205dI.A01(uuid);
                    AbstractC116205dI.A07(!AbstractC51151Ol2.A01.equals(uuid), "Use C.CLEARKEY_UUID instead");
                    c54270QzQ.A02 = uuid;
                    MediaDrm mediaDrm = new MediaDrm(uuid);
                    c54270QzQ.A01 = mediaDrm;
                    c54270QzQ.A00 = 1;
                    if (AbstractC51151Ol2.A04.equals(uuid) && "ASUS_Z00AD".equals(Util.A04)) {
                        mediaDrm.setPropertyString("securityLevel", "L3");
                    }
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    return c54270QzQ;
                } catch (UnsupportedSchemeException e) {
                    i = 1;
                    c52304PkI = new C52304PkI(e);
                    c52304PkI.reason = i;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    throw c52304PkI;
                } catch (Exception e2) {
                    i = 2;
                    c52304PkI = new C52304PkI(e2);
                    c52304PkI.reason = i;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    throw c52304PkI;
                }
            } catch (C52304PkI unused) {
                AbstractC116545dq.A03("FrameworkMediaDrm", AbstractC50865Og0.A0u(uuid, "Failed to instantiate a FrameworkMediaDrm for uuid: ", AnonymousClass001.A0k()));
                return new C54269QzP();
            }
        }
    };
    public int A00;
    public MediaDrm A01;
    public UUID A02;

    public static byte[] A00(UUID uuid, byte[] bArr) {
        C52577Ppk c52577PpkA00 = QSb.A00(bArr);
        if (c52577PpkA00 != null) {
            UUID uuid2 = c52577PpkA00.A01;
            if (uuid.equals(uuid2)) {
                return c52577PpkA00.A02;
            }
            StringBuilder sbA0k = AnonymousClass001.A0k();
            sbA0k.append("UUID mismatch. Expected: ");
            sbA0k.append(uuid);
            AbstractC116545dq.A04("PsshAtomUtil", AbstractC50865Og0.A0u(uuid2, ", got: ", sbA0k));
        }
        return null;
    }

    @Override // p000X.InterfaceC56012RuI
    public void AGe(byte[] bArr) {
        this.A01.closeSession(bArr);
    }

    @Override // p000X.InterfaceC56012RuI
    public /* bridge */ /* synthetic */ InterfaceC55509Rja AJu(byte[] bArr) {
        UUID uuid = this.A02;
        MediaCrypto mediaCrypto = new MediaCrypto(uuid, bArr);
        C54246Qyy c54246Qyy = new C54246Qyy();
        c54246Qyy.A00 = mediaCrypto;
        c54246Qyy.A01 = uuid;
        c54246Qyy.A02 = bArr;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c54246Qyy;
    }

    @Override // p000X.InterfaceC56012RuI
    public int Ah5() {
        return 2;
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x0074  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00b1  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x010c  */
    @Override // p000X.InterfaceC56012RuI
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C52356Plt Av6(HashMap map, List list, byte[] bArr, int i) throws NotProvisionedException {
        DrmInitData.SchemeData schemeData;
        byte[] bArrA01;
        String str;
        UUID uuid;
        String str2;
        byte[] bArrA00;
        int i2;
        if (list != null) {
            UUID uuid2 = this.A02;
            if (!AbstractC51151Ol2.A04.equals(uuid2)) {
                schemeData = (DrmInitData.SchemeData) list.get(0);
                bArrA01 = schemeData.A03;
                AbstractC116205dI.A01(bArrA01);
                uuid = AbstractC51151Ol2.A02;
                if (uuid.equals(uuid2)) {
                    byte[] bArrA002 = A00(uuid2, bArrA01);
                    if (bArrA002 != null) {
                        bArrA01 = bArrA002;
                    }
                    C6OJ c6ojA0P = AbstractC50865Og0.A0P(bArrA01);
                    int iA07 = c6ojA0P.A07();
                    short sA0S = c6ojA0P.A0S();
                    short sA0S2 = c6ojA0P.A0S();
                    if (sA0S == 1 && sA0S2 == 1) {
                        short sA0S3 = c6ojA0P.A0S();
                        Charset charset = Charsets.UTF_16LE;
                        String strA0Q = c6ojA0P.A0Q(charset, sA0S3);
                        if (!strA0Q.contains("<LA_URL>")) {
                            int iIndexOf = strA0Q.indexOf("</DATA>");
                            if (iIndexOf == -1) {
                                AbstractC116545dq.A04("FrameworkMediaDrm", "Could not find the </DATA> tag. Skipping LA_URL workaround.");
                            }
                            bArrA01 = AbstractC50867Og2.A1C(AbstractC10760Rg.A0k(strA0Q.substring(0, iIndexOf), "<LA_URL>https://x</LA_URL>", strA0Q.substring(iIndexOf)), charset, iA07);
                        }
                    } else {
                        AbstractC116545dq.A02("Unexpected record count or type. Skipping LA_URL workaround.");
                    }
                    bArrA01 = QSb.A01(uuid, bArrA01, null);
                }
                if (uuid.equals(uuid2) && "Amazon".equals(Util.A03)) {
                    str2 = Util.A04;
                    if ((!"AFTB".equals(str2) || "AFTS".equals(str2) || "AFTM".equals(str2) || "AFTT".equals(str2)) && (bArrA00 = A00(uuid2, bArrA01)) != null) {
                    }
                }
                str = schemeData.A01;
            } else if (list.size() > 1) {
                DrmInitData.SchemeData schemeData2 = (DrmInitData.SchemeData) list.get(0);
                int length = 0;
                for (int i3 = 0; i3 < list.size(); i3++) {
                    DrmInitData.SchemeData schemeData3 = (DrmInitData.SchemeData) list.get(i3);
                    byte[] bArr2 = schemeData3.A03;
                    AbstractC116205dI.A01(bArr2);
                    if (AbstractC57752iI.A00(schemeData3.A01, schemeData2.A01) && AbstractC57752iI.A00(schemeData3.A00, schemeData2.A00) && QSb.A00(bArr2) != null) {
                        length += bArr2.length;
                    } else {
                        for (i2 = 0; i2 < list.size(); i2++) {
                            schemeData = (DrmInitData.SchemeData) list.get(i2);
                            byte[] bArr3 = schemeData.A03;
                            AbstractC116205dI.A01(bArr3);
                            C52577Ppk c52577PpkA00 = QSb.A00(bArr3);
                            if (c52577PpkA00 != null && c52577PpkA00.A00 == 1) {
                                break;
                            }
                        }
                        schemeData = (DrmInitData.SchemeData) list.get(0);
                        bArrA01 = schemeData.A03;
                        AbstractC116205dI.A01(bArrA01);
                        uuid = AbstractC51151Ol2.A02;
                        if (uuid.equals(uuid2)) {
                        }
                        if (uuid.equals(uuid2)) {
                            str2 = Util.A04;
                            bArrA01 = !"AFTB".equals(str2) ? bArrA00 : bArrA00;
                        }
                        str = schemeData.A01;
                    }
                }
                byte[] bArr4 = new byte[length];
                int i4 = 0;
                for (int i5 = 0; i5 < list.size(); i5++) {
                    byte[] bArr5 = ((DrmInitData.SchemeData) list.get(i5)).A03;
                    AbstractC116205dI.A01(bArr5);
                    int length2 = bArr5.length;
                    System.arraycopy(bArr5, 0, bArr4, i4, length2);
                    i4 += length2;
                }
                schemeData = new DrmInitData.SchemeData(schemeData2.A00, schemeData2.A01, schemeData2.A02, bArr4);
                bArrA01 = schemeData.A03;
                AbstractC116205dI.A01(bArrA01);
                uuid = AbstractC51151Ol2.A02;
                if (uuid.equals(uuid2)) {
                }
                if (uuid.equals(uuid2)) {
                }
                str = schemeData.A01;
            } else {
                while (i2 < list.size()) {
                }
                schemeData = (DrmInitData.SchemeData) list.get(0);
                bArrA01 = schemeData.A03;
                AbstractC116205dI.A01(bArrA01);
                uuid = AbstractC51151Ol2.A02;
                if (uuid.equals(uuid2)) {
                }
                if (uuid.equals(uuid2)) {
                }
                str = schemeData.A01;
            }
        } else {
            schemeData = null;
            bArrA01 = null;
            str = null;
        }
        MediaDrm.KeyRequest keyRequest = this.A01.getKeyRequest(bArr, bArrA01, str, i, map);
        UUID uuid3 = this.A02;
        byte[] data = keyRequest.getData();
        AbstractC51151Ol2.A00.equals(uuid3);
        String defaultUrl = keyRequest.getDefaultUrl();
        String str3 = "";
        if (!"<LA_URL>https://x</LA_URL>".equals(defaultUrl) && (Util.A00 != 33 || !"https://default.url".equals(defaultUrl))) {
            str3 = defaultUrl;
        }
        if (TextUtils.isEmpty(str3) && schemeData != null) {
            TextUtils.isEmpty(schemeData.A00);
        }
        keyRequest.getRequestType();
        C52356Plt c52356Plt = new C52356Plt();
        c52356Plt.A00 = data;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c52356Plt;
    }

    @Override // p000X.InterfaceC56012RuI
    public C52428Pn9 B86() {
        MediaDrm.ProvisionRequest provisionRequest = this.A01.getProvisionRequest();
        byte[] data = provisionRequest.getData();
        String defaultUrl = provisionRequest.getDefaultUrl();
        C52428Pn9 c52428Pn9 = new C52428Pn9();
        c52428Pn9.A01 = data;
        c52428Pn9.A00 = defaultUrl;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c52428Pn9;
    }

    @Override // p000X.InterfaceC56012RuI
    public byte[] Cg1() {
        return this.A01.openSession();
    }

    @Override // p000X.InterfaceC56012RuI
    public byte[] Cjf(byte[] bArr, byte[] bArr2) {
        AbstractC51151Ol2.A00.equals(this.A02);
        return this.A01.provideKeyResponse(bArr, bArr2);
    }

    @Override // p000X.InterfaceC56012RuI
    public void Cjh(byte[] bArr) throws DeniedByServerException {
        this.A01.provideProvisionResponse(bArr);
    }

    @Override // p000X.InterfaceC56012RuI
    public Map CkO(byte[] bArr) {
        return this.A01.queryKeyStatus(bArr);
    }

    @Override // p000X.InterfaceC56012RuI
    public boolean Crl(String str, byte[] bArr) {
        if (Util.A00 >= 31) {
            return QSZ.A01(this.A01, str);
        }
        try {
            MediaCrypto mediaCrypto = new MediaCrypto(this.A02, bArr);
            try {
                return mediaCrypto.requiresSecureDecoderComponent(str);
            } finally {
                mediaCrypto.release();
            }
        } catch (MediaCryptoException unused) {
            return true;
        }
    }

    @Override // p000X.InterfaceC56012RuI
    public void CsV(byte[] bArr, byte[] bArr2) {
        this.A01.restoreKeys(bArr, bArr2);
    }

    @Override // p000X.InterfaceC56012RuI
    public void D1w(final InterfaceC55515Rjg interfaceC55515Rjg) {
        this.A01.setOnEventListener(new MediaDrm.OnEventListener() { // from class: X.Qpm
            @Override // android.media.MediaDrm.OnEventListener
            public final void onEvent(MediaDrm mediaDrm, byte[] bArr, int i, int i2, byte[] bArr2) {
                HandlerC51353OrW handlerC51353OrW = ((C54267QzM) interfaceC55515Rjg).A00.A0K;
                AbstractC116205dI.A01(handlerC51353OrW);
                AbstractC93734aB.A1I(handlerC51353OrW, bArr, i);
            }
        });
    }

    @Override // p000X.InterfaceC56012RuI
    public void D36(C6M5 c6m5, byte[] bArr) {
        if (Util.A00 >= 31) {
            try {
                QSZ.A00(this.A01, c6m5, bArr);
            } catch (UnsupportedOperationException unused) {
                AbstractC116545dq.A04("FrameworkMediaDrm", "setLogSessionId failed.");
            }
        }
    }

    @Override // p000X.InterfaceC56012RuI
    public void D3j(String str) {
        this.A01.setPropertyString("securityLevel", str);
    }

    @Override // p000X.InterfaceC56012RuI
    public synchronized void release() {
        int i = this.A00 - 1;
        this.A00 = i;
        if (i == 0) {
            this.A01.release();
        }
    }
}
