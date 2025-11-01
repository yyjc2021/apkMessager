package p000X;

import java.util.Arrays;
import java.util.Locale;
import java.util.Map;
import org.json.JSONObject;

/* loaded from: classes10.dex */
public final class R4Y implements InterfaceC56120RwL {
    public long A00;
    public final C53769Qah A01;
    public final AbstractC52795PtV A02;
    public final /* synthetic */ C54066QnY A03;

    public R4Y(C53769Qah c53769Qah, C54066QnY c54066QnY) {
        this.A03 = c54066QnY;
        this.A01 = c53769Qah;
        this.A02 = new P6B(this, c54066QnY);
    }

    public static final String A00(R4Y r4y) {
        Locale locale = Locale.ROOT;
        C53769Qah c53769Qah = r4y.A01;
        return C18N.A0x(locale, "%s/%s", Arrays.copyOf(new Object[]{Integer.valueOf(c53769Qah.A00), c53769Qah.A04}, 2));
    }

    private final void A01(float f) {
        int iOrdinal = this.A01.A04.ordinal();
        PfR pfR = iOrdinal != 0 ? iOrdinal != 1 ? PfR.A04 : PfR.A05 : PfR.A02;
        AbstractC52795PtV abstractC52795PtV = this.A02;
        if (f < 0.0f) {
            f = 0.0f;
        } else if (f > 1.0f) {
            f = 1.0f;
        }
        abstractC52795PtV.A00(pfR, null, f);
    }

    public static final void A02(R4Y r4y, Exception exc, String str, Object... objArr) {
        NF4.A03.A00(r4y.A03.A0D, "transfer", "UploadProtocol", str, exc, Arrays.copyOf(objArr, objArr.length));
    }

    @Override // p000X.InterfaceC56120RwL
    public void BsM(long j) {
        this.A00 = j;
    }

    @Override // p000X.InterfaceC55930Rsg
    public void BtI() {
        A02(this, null, "onCancellation segment=%s", A00(this));
    }

    @Override // p000X.InterfaceC55930Rsg
    public void Bwf(C53928Qj7 c53928Qj7) {
        C24750yX.A0G(c53928Qj7, 0);
        A01(1.0f);
        A02(this, null, "onCompletion segment=%s", A00(this));
        C54066QnY c54066QnY = this.A03;
        QKM qkm = c54066QnY.A0A.A03;
        qkm.A01 = qkm.A03.now();
        Q8G.A00(qkm.A03, null, C18M.A00(1544), qkm.A04, -1L);
        c54066QnY.A0K.execute(new RUF(c53928Qj7, this, c54066QnY));
    }

    @Override // p000X.InterfaceC56120RwL
    public void C4J(Exception exc, String str, String str2, Map map, int i, long j, boolean z) {
        AbstractC22360AkL.A1N(str, str2);
        A02(this, null, "onFailRequest segment=%s, backoff=%s, failureReason=%s, isRetriable=%s, methodName=%s, statusCode=%d", A00(this), Long.valueOf(j), str, Boolean.valueOf(z), str2, Integer.valueOf(i));
    }

    @Override // p000X.InterfaceC55930Rsg
    public void C4V(C52312PkR c52312PkR) {
        C24750yX.A0G(c52312PkR, 0);
        A02(this, c52312PkR, "onFailure segment=%s", A00(this));
        C54066QnY c54066QnY = this.A03;
        C54066QnY.A06(this.A01, c54066QnY, c52312PkR, c52312PkR.responseHeaders, c52312PkR.statusCode);
    }

    @Override // p000X.InterfaceC56120RwL
    public void C5t(String str, Map map) {
        A02(this, null, "onFinishFetchOffsetGetRequest segment=%s, response=%s", A00(this), str);
    }

    @Override // p000X.InterfaceC56120RwL
    public void C5u(String str, Map map, boolean z) {
        A02(this, null, "onFinishPostRequest segment=%s, wasDuplicate=%s", A00(this), Boolean.valueOf(z));
    }

    @Override // p000X.InterfaceC55930Rsg
    public void CMr(float f) {
        A01(f);
    }

    @Override // p000X.InterfaceC56120RwL
    public void CTI(long j, boolean z) {
        A02(this, null, "onSendBytesUsingPostRequest segment=%s, offset=%s, isDuplicate=%s", A00(this), Long.valueOf(j), Boolean.valueOf(z));
    }

    @Override // p000X.InterfaceC56120RwL
    public void CTN(String str, Map map) {
        A02(this, null, "onSendFetchOffsetGetRequest segment=%s, uri=%s", A00(this), str);
    }

    @Override // p000X.InterfaceC56120RwL
    public void CbM(QPH qph) {
    }

    @Override // p000X.InterfaceC55930Rsg
    public void onStart() {
        C53769Qah c53769Qah = this.A01;
        A02(this, null, "onStart segment=%s", c53769Qah);
        C54066QnY c54066QnY = this.A03;
        synchronized (c54066QnY) {
            C52652Pr0 c52652Pr0 = c54066QnY.A0A;
            JSONObject jSONObjectA01 = C54066QnY.A01(c54066QnY);
            C53678QWk c53678QWk = c52652Pr0.A02;
            synchronized (c53678QWk) {
                c53678QWk.A01.put(c53769Qah, Long.valueOf(c53678QWk.A00.now()));
                C53678QWk.A00(c53769Qah, c53678QWk, null, C18M.A00(1546), jSONObjectA01, -1L);
            }
        }
    }
}
