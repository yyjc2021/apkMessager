package p000X;

import android.net.Uri;
import android.util.Base64;
import com.facebook.traffic.knob.InbandTelemetryBweEstimate;
import java.net.URLDecoder;
import java.nio.charset.StandardCharsets;

/* renamed from: X.Ot7, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C51424Ot7 extends AbstractC50940OhM {
    public int A00;
    public int A01;
    public C6OB A02;
    public byte[] A03;

    public C51424Ot7() {
        super(false);
    }

    @Override // p000X.InterfaceC56106Rw6
    public Uri BME() {
        C6OB c6ob = this.A02;
        if (c6ob != null) {
            return c6ob.A06;
        }
        return null;
    }

    @Override // p000X.InterfaceC56106Rw6, p000X.InterfaceC165177nU
    public long Cf9(C6OB c6ob) throws OlK, C152217Ae {
        byte[] bArrDecode;
        A04(c6ob);
        this.A02 = c6ob;
        Uri uriNormalizeScheme = c6ob.A06.normalizeScheme();
        String scheme = uriNormalizeScheme.getScheme();
        AbstractC116205dI.A07("data".equals(scheme), AbstractC10760Rg.A0Z("Unsupported scheme: ", scheme));
        String[] strArrA1b = AbstractC50863Ofy.A1b(uriNormalizeScheme.getSchemeSpecificPart(), InbandTelemetryBweEstimate.COMPACT_DEBUG_STR_DELIMITER_LEVEL_1);
        if (strArrA1b.length != 2) {
            throw new C152217Ae(AnonymousClass001.A0Z(uriNormalizeScheme, "Unexpected URI format: ", AnonymousClass001.A0k()), null, 0, true);
        }
        String str = strArrA1b[1];
        if (strArrA1b[0].contains(";base64")) {
            try {
                bArrDecode = Base64.decode(str, 0);
                this.A03 = bArrDecode;
            } catch (IllegalArgumentException e) {
                throw new C152217Ae(AbstractC10760Rg.A0Z("Error while parsing Base64 encoded string: ", str), e, 0, true);
            }
        } else {
            bArrDecode = AbstractC50863Ofy.A1W(URLDecoder.decode(str, StandardCharsets.US_ASCII.name()));
            this.A03 = bArrDecode;
        }
        long j = c6ob.A04;
        int length = bArrDecode.length;
        if (j > length) {
            this.A03 = null;
            throw new OlK();
        }
        int i = (int) j;
        this.A01 = i;
        int i2 = length - i;
        this.A00 = i2;
        long j2 = c6ob.A03;
        if (j2 != -1) {
            this.A00 = AbstractC50863Ofy.A09(i2, j2);
        }
        A05(c6ob);
        return j2 == -1 ? this.A00 : j2;
    }

    @Override // p000X.InterfaceC56106Rw6, p000X.InterfaceC165177nU
    public void close() {
        if (this.A03 != null) {
            this.A03 = null;
            A02();
        }
        this.A02 = null;
    }

    @Override // p000X.InterfaceC55595RlI, p000X.InterfaceC165177nU
    public int read(byte[] bArr, int i, int i2) {
        if (i2 == 0) {
            return 0;
        }
        int i3 = this.A00;
        if (i3 == 0) {
            return -1;
        }
        int iMin = Math.min(i2, i3);
        System.arraycopy(this.A03, this.A01, bArr, i, iMin);
        this.A01 += iMin;
        this.A00 -= iMin;
        A03(iMin);
        return iMin;
    }
}
