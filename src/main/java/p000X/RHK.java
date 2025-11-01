package p000X;

import android.media.DeniedByServerException;
import android.media.MediaDrm;
import android.media.NotProvisionedException;
import android.os.Build;
import android.text.TextUtils;
import androidx.media3.common.DrmInitData;
import com.facebook.privacy.e2ee.genericimpl.store.DevicePkeKeypairStoreImplKt;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import redex.C$StoreFenceHelper;

/* loaded from: classes10.dex */
public final class RHK implements InterfaceC56010RuE {
    public static final C53279QAg A03 = new Object() { // from class: X.QAg
    };
    public int A00;
    public MediaDrm A01;
    public UUID A02;

    public static byte[] A00(UUID uuid, byte[] bArr) {
        C52623PqU c52623PqUA00 = AbstractC53286QAn.A00(bArr);
        if (c52623PqUA00 != null) {
            UUID uuid2 = c52623PqUA00.A01;
            if (uuid.equals(uuid2)) {
                return c52623PqUA00.A02;
            }
            StringBuilder sbA0k = AnonymousClass001.A0k();
            sbA0k.append("UUID mismatch. Expected: ");
            sbA0k.append(uuid);
            AbstractC116545dq.A04("PsshAtomUtil", AbstractC50865Og0.A0u(uuid2, ", got: ", sbA0k));
        }
        return null;
    }

    @Override // p000X.InterfaceC56010RuE
    public void AGe(byte[] bArr) {
        this.A01.closeSession(bArr);
    }

    @Override // p000X.InterfaceC56010RuE
    public /* bridge */ /* synthetic */ QIP AJv(byte[] bArr) {
        UUID uuid = this.A02;
        QIP qip = new QIP();
        qip.A00 = uuid;
        qip.A01 = bArr;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return qip;
    }

    @Override // p000X.InterfaceC56010RuE
    public int Ah5() {
        return 2;
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x0074  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00b1  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x012e  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x01cb  */
    @Override // p000X.InterfaceC56010RuE
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C52496PoO Av7(HashMap map, List list, byte[] bArr, int i) throws NotProvisionedException {
        DrmInitData.SchemeData schemeData;
        byte[] bArrArray;
        String str;
        UUID uuid;
        String str2;
        byte[] bArrA00;
        int length;
        int i2;
        if (list != null) {
            UUID uuid2 = this.A02;
            if (!AbstractC51151Ol2.A04.equals(uuid2)) {
                schemeData = (DrmInitData.SchemeData) list.get(0);
                bArrArray = schemeData.A03;
                AbstractC116205dI.A01(bArrArray);
                uuid = AbstractC51151Ol2.A02;
                if (uuid.equals(uuid2)) {
                    byte[] bArrA002 = A00(uuid2, bArrArray);
                    if (bArrA002 != null) {
                        bArrArray = bArrA002;
                    }
                    C6OJ c6ojA0P = AbstractC50865Og0.A0P(bArrArray);
                    int iA07 = c6ojA0P.A07();
                    short sA0S = c6ojA0P.A0S();
                    short sA0S2 = c6ojA0P.A0S();
                    if (sA0S == 1 && sA0S2 == 1) {
                        short sA0S3 = c6ojA0P.A0S();
                        Charset charset = StandardCharsets.UTF_16LE;
                        String strA0Q = c6ojA0P.A0Q(charset, sA0S3);
                        if (!strA0Q.contains("<LA_URL>")) {
                            int iIndexOf = strA0Q.indexOf("</DATA>");
                            if (iIndexOf == -1) {
                                AbstractC116545dq.A04("FrameworkMediaDrm", "Could not find the </DATA> tag. Skipping LA_URL workaround.");
                            }
                            bArrArray = AbstractC50867Og2.A1C(AbstractC10760Rg.A0k(strA0Q.substring(0, iIndexOf), "<LA_URL>https://x</LA_URL>", strA0Q.substring(iIndexOf)), charset, iA07);
                        }
                    } else {
                        AbstractC116545dq.A02("Unexpected record count or type. Skipping LA_URL workaround.");
                    }
                    int length2 = (bArrArray != null ? bArrArray.length : 0) + 32;
                    ByteBuffer byteBufferAllocate = ByteBuffer.allocate(length2);
                    byteBufferAllocate.putInt(length2);
                    byteBufferAllocate.putInt(1886614376);
                    byteBufferAllocate.putInt(0);
                    AbstractC50866Og1.A1U(byteBufferAllocate, uuid);
                    if (bArrArray == null || (length = bArrArray.length) == 0) {
                        byteBufferAllocate.putInt(0);
                    } else {
                        byteBufferAllocate.putInt(length);
                        byteBufferAllocate.put(bArrArray);
                    }
                    bArrArray = byteBufferAllocate.array();
                }
                if (uuid.equals(uuid2) && "Amazon".equals(Build.MANUFACTURER)) {
                    str2 = Build.MODEL;
                    if ((!"AFTB".equals(str2) || "AFTS".equals(str2) || "AFTM".equals(str2) || "AFTT".equals(str2)) && (bArrA00 = A00(uuid2, bArrArray)) != null) {
                    }
                }
                str = schemeData.A01;
            } else if (list.size() > 1) {
                DrmInitData.SchemeData schemeData2 = (DrmInitData.SchemeData) list.get(0);
                int length3 = 0;
                for (int i3 = 0; i3 < list.size(); i3++) {
                    DrmInitData.SchemeData schemeData3 = (DrmInitData.SchemeData) list.get(i3);
                    byte[] bArr2 = schemeData3.A03;
                    AbstractC116205dI.A01(bArr2);
                    if (AbstractC57752iI.A00(schemeData3.A01, schemeData2.A01) && AbstractC57752iI.A00(schemeData3.A00, schemeData2.A00) && AbstractC53286QAn.A00(bArr2) != null) {
                        length3 += bArr2.length;
                    } else {
                        for (i2 = 0; i2 < list.size(); i2++) {
                            schemeData = (DrmInitData.SchemeData) list.get(i2);
                            byte[] bArr3 = schemeData.A03;
                            AbstractC116205dI.A01(bArr3);
                            C52623PqU c52623PqUA00 = AbstractC53286QAn.A00(bArr3);
                            if (c52623PqUA00 != null && c52623PqUA00.A00 == 1) {
                                break;
                            }
                        }
                        schemeData = (DrmInitData.SchemeData) list.get(0);
                        bArrArray = schemeData.A03;
                        AbstractC116205dI.A01(bArrArray);
                        uuid = AbstractC51151Ol2.A02;
                        if (uuid.equals(uuid2)) {
                        }
                        if (uuid.equals(uuid2)) {
                            str2 = Build.MODEL;
                            bArrArray = !"AFTB".equals(str2) ? bArrA00 : bArrA00;
                        }
                        str = schemeData.A01;
                    }
                }
                byte[] bArr4 = new byte[length3];
                int i4 = 0;
                for (int i5 = 0; i5 < list.size(); i5++) {
                    byte[] bArr5 = ((DrmInitData.SchemeData) list.get(i5)).A03;
                    AbstractC116205dI.A01(bArr5);
                    int length4 = bArr5.length;
                    System.arraycopy(bArr5, 0, bArr4, i4, length4);
                    i4 += length4;
                }
                schemeData = new DrmInitData.SchemeData(schemeData2.A00, schemeData2.A01, schemeData2.A02, bArr4);
                bArrArray = schemeData.A03;
                AbstractC116205dI.A01(bArrArray);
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
                bArrArray = schemeData.A03;
                AbstractC116205dI.A01(bArrArray);
                uuid = AbstractC51151Ol2.A02;
                if (uuid.equals(uuid2)) {
                }
                if (uuid.equals(uuid2)) {
                }
                str = schemeData.A01;
            }
        } else {
            schemeData = null;
            bArrArray = null;
            str = null;
        }
        MediaDrm.KeyRequest keyRequest = this.A01.getKeyRequest(bArr, bArrArray, str, i, map);
        byte[] data = keyRequest.getData();
        UUID uuid3 = AbstractC51151Ol2.A04;
        String defaultUrl = keyRequest.getDefaultUrl();
        String str3 = "";
        if (!"<LA_URL>https://x</LA_URL>".equals(defaultUrl)) {
            if (Build.VERSION.SDK_INT < 33 || !"https://default.url".equals(defaultUrl)) {
                str3 = defaultUrl;
            } else {
                String propertyString = this.A01.getPropertyString(DevicePkeKeypairStoreImplKt.VERSION_JSON_KEY);
                if (!AbstractC57752iI.A00(propertyString, "1.2") && !AbstractC57752iI.A00(propertyString, "aidl-1")) {
                }
            }
        }
        if (TextUtils.isEmpty(str3) && schemeData != null) {
            String str4 = schemeData.A00;
            if (!TextUtils.isEmpty(str4)) {
                str3 = str4;
            }
        }
        keyRequest.getRequestType();
        C52496PoO c52496PoO = new C52496PoO();
        c52496PoO.A01 = data;
        c52496PoO.A00 = str3;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c52496PoO;
    }

    @Override // p000X.InterfaceC56010RuE
    public C52497PoP B87() {
        MediaDrm.ProvisionRequest provisionRequest = this.A01.getProvisionRequest();
        byte[] data = provisionRequest.getData();
        String defaultUrl = provisionRequest.getDefaultUrl();
        C52497PoP c52497PoP = new C52497PoP();
        c52497PoP.A01 = data;
        c52497PoP.A00 = defaultUrl;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c52497PoP;
    }

    @Override // p000X.InterfaceC56010RuE
    public byte[] Cg1() {
        return this.A01.openSession();
    }

    @Override // p000X.InterfaceC56010RuE
    public byte[] Cjf(byte[] bArr, byte[] bArr2) {
        UUID uuid = AbstractC51151Ol2.A04;
        return this.A01.provideKeyResponse(bArr, bArr2);
    }

    @Override // p000X.InterfaceC56010RuE
    public void Cjh(byte[] bArr) throws DeniedByServerException {
        this.A01.provideProvisionResponse(bArr);
    }

    @Override // p000X.InterfaceC56010RuE
    public Map CkO(byte[] bArr) {
        return this.A01.queryKeyStatus(bArr);
    }

    @Override // p000X.InterfaceC56010RuE
    public void CsV(byte[] bArr, byte[] bArr2) {
        this.A01.restoreKeys(bArr, bArr2);
    }

    @Override // p000X.InterfaceC56010RuE
    public void D1x(final C53412QGd c53412QGd) {
        this.A01.setOnEventListener(new MediaDrm.OnEventListener() { // from class: X.Qpn
            @Override // android.media.MediaDrm.OnEventListener
            public final void onEvent(MediaDrm mediaDrm, byte[] bArr, int i, int i2, byte[] bArr2) {
                HandlerC51356Ora handlerC51356Ora = c53412QGd.A00.A0M;
                AbstractC116205dI.A01(handlerC51356Ora);
                AbstractC93734aB.A1I(handlerC51356Ora, bArr, i);
            }
        });
    }

    @Override // p000X.InterfaceC56010RuE
    public void D37(QQp qQp, byte[] bArr) {
        if (Build.VERSION.SDK_INT >= 31) {
            try {
                AbstractC53280QAh.A00(this.A01, qQp, bArr);
            } catch (UnsupportedOperationException unused) {
                AbstractC116545dq.A04("FrameworkMediaDrm", "setLogSessionId failed.");
            }
        }
    }

    @Override // p000X.InterfaceC56010RuE
    public synchronized void release() {
        int i = this.A00 - 1;
        this.A00 = i;
        if (i == 0) {
            this.A01.release();
        }
    }
}
