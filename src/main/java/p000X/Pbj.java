package p000X;

import android.net.Uri;
import android.util.Base64;
import com.facebook.traffic.knob.InbandTelemetryBweEstimate;
import java.net.URLDecoder;
import java.nio.charset.StandardCharsets;
import redex.C$StoreFenceHelper;

/* loaded from: classes10.dex */
public final class Pbj extends RH9 {
    public int A00;
    public int A01;
    public C53717QYy A02;
    public byte[] A03;

    @Override // p000X.InterfaceC56105Rw5
    public Uri BME() {
        C53717QYy c53717QYy = this.A02;
        if (c53717QYy != null) {
            return c53717QYy.A05;
        }
        return null;
    }

    @Override // p000X.InterfaceC56105Rw5
    public long CfB(C53717QYy c53717QYy) throws C152217Ae, Pd1 {
        byte[] bArrDecode;
        this.A02 = c53717QYy;
        Uri uriNormalizeScheme = c53717QYy.A05.normalizeScheme();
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
        long j = c53717QYy.A03;
        int length = bArrDecode.length;
        if (j > length) {
            this.A03 = null;
            Pd1 pd1 = new Pd1();
            pd1.reason = 2008;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            throw pd1;
        }
        int i = (int) j;
        this.A01 = i;
        int iA09 = length - i;
        this.A00 = iA09;
        long j2 = c53717QYy.A02;
        if (j2 != -1) {
            iA09 = AbstractC50863Ofy.A09(iA09, j2);
            this.A00 = iA09;
        }
        super.A00 = c53717QYy;
        return j2 == -1 ? iA09 : j2;
    }

    @Override // p000X.InterfaceC56105Rw5
    public void close() {
        if (this.A03 != null) {
            this.A03 = null;
            super.A00 = null;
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
        return iMin;
    }
}
