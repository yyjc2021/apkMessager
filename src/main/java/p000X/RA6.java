package p000X;

import android.graphics.RectF;
import android.net.Uri;
import com.facebook.inspiration.model.movableoverlay.timedelements.InspirationTimedElementParams;
import com.facebook.photos.creativeediting.model.RelativeImageOverlayParams;
import java.nio.FloatBuffer;
import java.util.concurrent.TimeUnit;
import kotlin.Deprecated;

/* loaded from: classes10.dex */
public class RA6 implements InterfaceC22245AiP, InterfaceC55821RqH, InterfaceC55714RnF, InterfaceC55715RnG {
    public RelativeImageOverlayParams A00;
    public final RA7 A01;

    public RA6(RelativeImageOverlayParams relativeImageOverlayParams) {
        boolean z;
        if (relativeImageOverlayParams != null) {
            String str = relativeImageOverlayParams.A0A;
            uriA04 = str != null ? C0C4.A04(str) : null;
            z = relativeImageOverlayParams.A0B;
        } else {
            z = false;
        }
        this.A01 = ((HTL) AbstractC272018e.A05(115479)).A1U(new C53908QiQ(uriA04, C53908QiQ.A01), z);
        A00(relativeImageOverlayParams);
    }

    public final void A00(RelativeImageOverlayParams relativeImageOverlayParams) {
        if (relativeImageOverlayParams == null) {
            RA7 ra7 = this.A01;
            C53908QiQ c53908QiQ = ra7.A0H;
            Uri uri = c53908QiQ.overlayUri;
            if (uri == null || !uri.equals(null)) {
                RA7.A03(ra7, true);
                c53908QiQ.overlayUri = null;
                c53908QiQ.A00 = null;
                return;
            }
            return;
        }
        this.A00 = relativeImageOverlayParams;
        float fA01 = ((1.0f - 1.0f) * AbstractC165607oQ.A01(1.0f, -1.0f)) - 1.0f;
        float f = relativeImageOverlayParams.A01 + relativeImageOverlayParams.A04;
        float f2 = relativeImageOverlayParams.A03;
        float f3 = f2 + relativeImageOverlayParams.A00;
        float f4 = ((r4 * r9) - 1.0f) + 0.0f;
        float f5 = 1.0f - f2;
        float fA012 = AbstractC165607oQ.A01(1.0f, fA01);
        float f6 = (f5 * fA012) + fA01;
        float f7 = ((f * r9) - 1.0f) + 0.0f;
        float f8 = ((1.0f - f3) * fA012) + fA01;
        String str = relativeImageOverlayParams.A0A;
        RA7 ra72 = this.A01;
        Uri uriA04 = str != null ? C0C4.A04(str) : null;
        C53908QiQ c53908QiQ2 = ra72.A0H;
        Uri uri2 = c53908QiQ2.overlayUri;
        if (uri2 == null || !uri2.equals(uriA04)) {
            RA7.A03(ra72, AnonymousClass001.A1T(uriA04));
            if (uriA04 != null) {
                c53908QiQ2.A00 = null;
                if (c53908QiQ2.overlayUri != uriA04) {
                    c53908QiQ2.overlayUri = uriA04;
                }
            } else {
                c53908QiQ2.overlayUri = null;
                c53908QiQ2.A00 = null;
            }
        }
        float[] fArr = AbstractC53300QBf.A00;
        fArr[0] = f4;
        fArr[1] = f8;
        fArr[2] = f7;
        fArr[3] = f8;
        fArr[4] = f4;
        fArr[5] = f6;
        fArr[6] = f7;
        fArr[7] = f6;
        ra72.A0H.positionData = fArr;
        FloatBuffer floatBuffer = ra72.A0D.A01;
        floatBuffer.put(fArr);
        floatBuffer.position(0);
        float[] fArr2 = ra72.A0H.positionData;
        float f9 = fArr2[0];
        float f10 = fArr2[1];
        float f11 = fArr2[2];
        float f12 = fArr2[3];
        float f13 = fArr2[4];
        float f14 = fArr2[5] - f10;
        float f15 = f11 - f9;
        float f16 = fArr2[6] - f13;
        if (f14 == fArr2[7] - f12 && f15 == f16) {
            ra72.A00 = Math.abs(f14);
            ra72.A01 = Math.abs(f15);
        }
        ra72.A04 = relativeImageOverlayParams.A02;
        ra72.A02 = (f4 + f7) / 2.0f;
        ra72.A03 = (f6 + f8) / 2.0f;
        RA7.A02(ra72);
        ra72.A0J = relativeImageOverlayParams.A09;
    }

    @Override // p000X.InterfaceC22245AiP
    public Integer AtQ() {
        return C0RG.A0N;
    }

    @Override // p000X.InterfaceC22245AiP
    public String B9p() {
        return this instanceof C51811P3t ? "LyricsOverlayRenderer" : this instanceof C51810P3s ? "CaptionOverlay" : "RelativeImageOverlayRenderer";
    }

    @Override // p000X.InterfaceC55715RnG
    public boolean BY5() {
        return true;
    }

    @Override // p000X.InterfaceC55714RnF
    public boolean BaZ() {
        if ((this instanceof C51811P3t) || (this instanceof C51810P3s)) {
            return true;
        }
        return this.A01.A0Q;
    }

    @Override // p000X.InterfaceC22245AiP
    public boolean C24(C8DF c8df, long j) {
        InspirationTimedElementParams inspirationTimedElementParams;
        C24750yX.A0G(c8df, 0);
        RelativeImageOverlayParams relativeImageOverlayParams = this.A00;
        if (relativeImageOverlayParams != null && (inspirationTimedElementParams = relativeImageOverlayParams.A07) != null) {
            TimeUnit timeUnit = TimeUnit.MILLISECONDS;
            if (timeUnit.toMicros(inspirationTimedElementParams.A01) > j || timeUnit.toMicros(inspirationTimedElementParams.A00) < j) {
                return true;
            }
        }
        return this.A01.C24(c8df, j);
    }

    @Override // p000X.InterfaceC55821RqH
    public void CPH(InterfaceC55820RqG interfaceC55820RqG) {
        C24750yX.A0G(interfaceC55820RqG, 0);
        C8F8 c8f8BLR = interfaceC55820RqG.BLR();
        AbstractC203539ky abstractC203539ky = AbstractC203539ky.$redex_init_class;
        int iOrdinal = c8f8BLR.ordinal();
        if (iOrdinal == 35) {
            this.A01.A0M = true;
        } else if (iOrdinal != 36) {
            C18960nH.A0N("RelativeImageOverlayRenderer", "We did not register for ", interfaceC55820RqG.BLR());
        } else {
            this.A01.A0L = true;
        }
    }

    @Override // p000X.InterfaceC22245AiP
    public void CYY(int i, int i2) {
        this.A01.CYY(i, i2);
    }

    @Override // p000X.InterfaceC22245AiP
    public void CYc(InterfaceC55907Rs9 interfaceC55907Rs9) {
        C24750yX.A0G(interfaceC55907Rs9, 0);
        this.A01.CYc(interfaceC55907Rs9);
    }

    @Override // p000X.InterfaceC22245AiP
    public void CYd(RectF rectF) {
        C24750yX.A0G(rectF, 0);
        this.A01.CYd(rectF);
    }

    @Override // p000X.InterfaceC22245AiP
    public void CYe() {
        this.A01.CYe();
    }

    @Override // p000X.InterfaceC22245AiP
    public void CwE(InterfaceC55818RqE interfaceC55818RqE) {
        this.A01.A0a = interfaceC55818RqE;
    }

    @Override // p000X.InterfaceC55821RqH
    public void D42(InterfaceC22205Ahf interfaceC22205Ahf) {
        if (interfaceC22205Ahf != null) {
            interfaceC22205Ahf.CmM(this, C8F8.A04);
            interfaceC22205Ahf.CmM(this, C8F8.A03);
        }
    }

    @Override // p000X.InterfaceC22245AiP
    @Deprecated(message = "")
    public boolean D8y() {
        return false;
    }

    @Override // p000X.InterfaceC22245AiP
    public boolean isEnabled() {
        return this.A01.isEnabled();
    }
}
