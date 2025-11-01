package p000X;

import android.content.Context;
import android.os.SystemClock;
import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.proxygen.TraceFieldType;
import com.facebook.video.heroplayer.common.MosScoreCalculation;
import java.util.HashMap;
import java.util.List;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes5.dex */
public final class AH2 implements InterfaceC56032Rue {
    public float A00;
    public long A01;
    public long A02;
    public Context A03;
    public C273418w A04;
    public C21L A05;
    public C103434sb A06;
    public String A07;
    public AtomicReference A08;
    public boolean A09;
    public boolean A0A;
    public boolean A0B;
    public long A0C;
    public C6PD A0D;

    private final void A00() {
        long j = this.A01;
        if (j <= 0 || SystemClock.elapsedRealtime() - j <= 10000) {
            return;
        }
        if (this.A09) {
            A02("1172177639809085");
        }
        if (this.A0A) {
            A02("610482086571139");
        }
        if (this.A00 / this.A02 < 30.0f) {
            A02("297784868106475");
        }
        A02("173533133359282");
        if (this.A0B) {
            A02("");
        }
        this.A02 = 0L;
        this.A00 = 0.0f;
        this.A0A = false;
        this.A09 = false;
    }

    private final void A01(long j) throws NumberFormatException {
        String str;
        InterfaceC22337Ajy interfaceC22337AjyA0v;
        View viewB6O;
        if (this.A0D != null) {
            boolean zA1X = C18N.A1X(C103434sb.A01(this.A06), 36310791713719728L);
            C6PD c6pd = this.A0D;
            if (zA1X) {
                if (c6pd == null) {
                    return;
                } else {
                    str = c6pd.fbPlaybackResolutionCsvqm;
                }
            } else if (c6pd == null) {
                return;
            } else {
                str = c6pd.fbPlaybackResolutionMos;
            }
            if (str == null || str.length() == 0 || (interfaceC22337AjyA0v = AbstractC165607oQ.A0v(this.A08)) == null || (viewB6O = interfaceC22337AjyA0v.B6O()) == null) {
                return;
            }
            float fA01 = MosScoreCalculation.A01(str, viewB6O.getWidth(), viewB6O.getHeight());
            if (fA01 != -1.0f) {
                float f = this.A00;
                long j2 = j - this.A0C;
                this.A00 = f + (fA01 * j2);
                this.A02 += j2;
                this.A0C = j;
            }
        }
    }

    private final void A02(String str) {
        if (str.length() != 0) {
            HashMap mapA0w = AnonymousClass001.A0w();
            mapA0w.put(TraceFieldType.VideoId, this.A07);
            C32650FTk c32650FTk = new C32650FTk();
            c32650FTk.A00 = mapA0w;
            this.A05.A03(this.A03, c32650FTk, str);
        }
    }

    @Override // p000X.InterfaceC56032Rue
    public void Bq5(int i) {
    }

    @Override // p000X.InterfaceC56032Rue
    public /* synthetic */ void BqF(C6PD c6pd) {
    }

    @Override // p000X.InterfaceC56032Rue
    public /* synthetic */ void Bw5(String str, boolean z) {
    }

    @Override // p000X.InterfaceC56032Rue
    public void Bz2(List list) {
    }

    @Override // p000X.InterfaceC56032Rue
    public void Bzc(long j, String str, boolean z) {
    }

    @Override // p000X.InterfaceC56032Rue
    public void C1s(C6PD c6pd, String str, List list, long j, boolean z) throws NumberFormatException {
        C24750yX.A0G(c6pd, 0);
        if (this.A0D != c6pd) {
            A01(j);
            this.A0D = c6pd;
            this.A0C = j;
        }
    }

    @Override // p000X.InterfaceC56032Rue
    public void C29() {
    }

    @Override // p000X.InterfaceC56032Rue
    public void C3Z(C53860QhX c53860QhX, String str, String str2, String str3, long j) {
    }

    @Override // p000X.InterfaceC56032Rue
    public /* synthetic */ void C6f() {
    }

    @Override // p000X.InterfaceC56032Rue
    public /* synthetic */ void C6v(String str, long j) {
    }

    @Override // p000X.InterfaceC56032Rue
    public /* synthetic */ void C93(String str, byte[] bArr, long j) {
    }

    @Override // p000X.InterfaceC56032Rue
    public /* synthetic */ void C99(C53407QFy c53407QFy) {
    }

    @Override // p000X.InterfaceC56032Rue
    public /* synthetic */ void CAC(boolean z) {
    }

    @Override // p000X.InterfaceC56032Rue
    public void CBO(String str, long j, long j2, long j3, long j4) {
    }

    @Override // p000X.InterfaceC56032Rue
    public void CBn(boolean z) {
    }

    @Override // p000X.InterfaceC56032Rue
    public void CBo(String str, byte[] bArr, long j, long j2) {
    }

    @Override // p000X.InterfaceC56032Rue
    public /* synthetic */ void CBt(C52648Pqw c52648Pqw) {
    }

    @Override // p000X.InterfaceC56032Rue
    public /* synthetic */ void CFU(Object obj) {
    }

    @Override // p000X.InterfaceC56032Rue
    public void CHB(byte[] bArr, long j) {
    }

    @Override // p000X.InterfaceC56032Rue
    public /* synthetic */ void CHI(byte[] bArr) {
    }

    @Override // p000X.InterfaceC56032Rue
    public /* synthetic */ void CJb(String str, String str2) {
    }

    @Override // p000X.InterfaceC56032Rue
    public /* synthetic */ void CKU() {
    }

    @Override // p000X.InterfaceC56032Rue
    public void CKY(QXJ qxj, C53860QhX c53860QhX, C6JQ c6jq, C6JP c6jp, String str) {
    }

    @Override // p000X.InterfaceC56032Rue
    public /* synthetic */ void CKg(EnumC116725e8 enumC116725e8) {
    }

    @Override // p000X.InterfaceC56032Rue
    public void CKn(C6JP c6jp, float f, long j) {
    }

    @Override // p000X.InterfaceC56032Rue
    public void CLy(long j, String str) {
    }

    @Override // p000X.InterfaceC56032Rue
    public void CM7() {
    }

    @Override // p000X.InterfaceC56032Rue
    public void CSj(long j, String str) {
    }

    @Override // p000X.InterfaceC56032Rue
    public void CVq(C6JQ c6jq, C6JP c6jp, String str, long j, boolean z, boolean z2) {
    }

    @Override // p000X.InterfaceC56032Rue
    public void CWy(C6JP c6jp, long j, long j2, boolean z, boolean z2, boolean z3) {
        if (j2 > 200) {
            this.A09 = true;
        }
    }

    @Override // p000X.InterfaceC56032Rue
    public /* synthetic */ void CX8(QXJ qxj) {
    }

    @Override // p000X.InterfaceC56032Rue
    public void CXM(boolean z) {
    }

    @Override // p000X.InterfaceC56032Rue
    public void CaF(List list) {
    }

    @Override // p000X.InterfaceC56032Rue
    public void Cb2(C53860QhX c53860QhX, C6PD c6pd, C6PD c6pd2, String str, String str2, List list, long j) {
    }

    @Override // p000X.InterfaceC56032Rue
    public void CdM(C6JQ c6jq, C6JP c6jp, String str, String str2, String str3, String str4, long j, boolean z) {
        FbUserSession fbUserSession = C19p.A07;
        AbstractC93754aD.A1E(this.A04);
        A00();
    }

    @Override // p000X.InterfaceC56032Rue
    public void CdT(QXJ qxj, C6JQ c6jq, C6JP c6jp, Integer num, String str, String str2, String str3, boolean z, boolean z2) throws NumberFormatException {
        C24750yX.A0G(c6jp, 0);
        A01(c6jp.A00());
        FbUserSession fbUserSession = C19p.A07;
        AbstractC93754aD.A1E(this.A04);
        A00();
    }

    @Override // p000X.InterfaceC56032Rue
    public void CdY(String str, String str2) {
    }

    @Override // p000X.InterfaceC56032Rue
    public void Cdf(QXJ qxj, C6JQ c6jq, C6JP c6jp, Integer num, String str, String str2, String str3, String str4, String str5, long j, long j2, boolean z) throws NumberFormatException {
        A01(j);
        FbUserSession fbUserSession = C19p.A07;
        AbstractC93754aD.A1E(this.A04);
        A00();
    }

    @Override // p000X.InterfaceC56032Rue
    public void Cdm(C6JP c6jp) {
        this.A01 = SystemClock.elapsedRealtime();
    }

    @Override // p000X.InterfaceC56032Rue
    public void Cdn() {
    }

    @Override // p000X.InterfaceC56032Rue
    public void Cdo(int i, int i2, float f) {
    }

    @Override // p000X.InterfaceC56032Rue
    public void Cdw(C6JQ c6jq, C6JP c6jp, String str, String str2, String str3, String str4, String str5, String str6, String str7, long j, boolean z, boolean z2) {
        C24750yX.A0G(c6jp, 0);
        if (SystemClock.elapsedRealtime() - this.A01 > 1000) {
            this.A0A = true;
        }
        this.A0C = c6jp.A00();
    }

    @Override // p000X.InterfaceC56032Rue
    public /* synthetic */ void Cdy(C6JP c6jp) {
    }

    @Override // p000X.InterfaceC56032Rue
    public void CeX(boolean z, boolean z2) {
    }

    @Override // p000X.InterfaceC56032Rue
    public void Cei(C53860QhX c53860QhX) {
    }
}
