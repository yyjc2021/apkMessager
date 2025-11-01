package p000X;

import android.media.MediaMetadataRetriever;
import com.facebook.smartcapture.capture.SelfieEvidence;
import com.google.common.collect.ImmutableList;
import redex.C$StoreFenceHelper;

/* loaded from: classes10.dex */
public final class R2S implements InterfaceC55902Rs4 {
    public final /* synthetic */ C52801Ptc A00;

    public R2S(C52801Ptc c52801Ptc) {
        this.A00 = c52801Ptc;
    }

    @Override // p000X.InterfaceC55902Rs4
    public void COM(C52828Pu7 c52828Pu7) throws IllegalArgumentException {
        String strExtractMetadata;
        String strExtractMetadata2;
        String strExtractMetadata3;
        String strExtractMetadata4;
        C52801Ptc c52801Ptc = this.A00;
        if (c52801Ptc.A07 != null) {
            String str = c52801Ptc.A0B;
            String str2 = c52801Ptc.A0C;
            ImmutableList immutableList = c52801Ptc.A08;
            Long l = null;
            if (str2 != null) {
                long jA0N = AbstractC50864Ofz.A0N(str2);
                Long lValueOf = Long.valueOf(jA0N);
                if (jA0N > 0) {
                    MediaMetadataRetriever mediaMetadataRetriever = new MediaMetadataRetriever();
                    mediaMetadataRetriever.setDataSource(str2);
                    strExtractMetadata = mediaMetadataRetriever.extractMetadata(18);
                    strExtractMetadata2 = mediaMetadataRetriever.extractMetadata(19);
                    strExtractMetadata4 = mediaMetadataRetriever.extractMetadata(20);
                    strExtractMetadata3 = mediaMetadataRetriever.extractMetadata(9);
                    l = lValueOf;
                } else {
                    strExtractMetadata = null;
                    strExtractMetadata2 = null;
                    strExtractMetadata4 = null;
                    l = lValueOf;
                    strExtractMetadata3 = null;
                }
            } else {
                strExtractMetadata = null;
                strExtractMetadata2 = null;
                strExtractMetadata3 = null;
                strExtractMetadata4 = null;
            }
            Integer numA0n = null;
            if (strExtractMetadata != null) {
                try {
                    numA0n = ECG.A0n(strExtractMetadata);
                } catch (NumberFormatException unused) {
                }
            }
            Integer numA0n2 = null;
            if (strExtractMetadata2 != null) {
                try {
                    numA0n2 = ECG.A0n(strExtractMetadata2);
                } catch (NumberFormatException unused2) {
                }
            }
            Integer numA0n3 = null;
            if (strExtractMetadata4 != null) {
                try {
                    numA0n3 = ECG.A0n(strExtractMetadata4);
                } catch (NumberFormatException unused3) {
                }
            }
            Float fValueOf = null;
            if (strExtractMetadata3 != null) {
                try {
                    fValueOf = Float.valueOf(Float.parseFloat(strExtractMetadata3) * 0.001f);
                } catch (NumberFormatException unused4) {
                }
            }
            SelfieEvidence selfieEvidence = new SelfieEvidence();
            selfieEvidence.A06 = str;
            selfieEvidence.A00 = immutableList;
            selfieEvidence.A02 = numA0n3;
            selfieEvidence.A01 = fValueOf;
            selfieEvidence.A03 = numA0n2;
            selfieEvidence.A07 = str2;
            selfieEvidence.A05 = l;
            selfieEvidence.A04 = numA0n;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            c52801Ptc.A05 = selfieEvidence;
            QPL qpl = c52801Ptc.A07;
            C24750yX.A0F(qpl);
            SelfieEvidence selfieEvidence2 = c52801Ptc.A05;
            C24750yX.A0F(selfieEvidence2);
            qpl.A00(selfieEvidence2);
        }
    }

    @Override // p000X.InterfaceC55902Rs4
    public void CON(Exception exc) {
        C24750yX.A0G(exc, 0);
        QPL qpl = this.A00.A07;
        if (qpl != null) {
            qpl.A01(exc);
        }
    }

    @Override // p000X.InterfaceC55902Rs4
    public void COR() {
    }

    @Override // p000X.InterfaceC55902Rs4
    public void COV() {
    }
}
