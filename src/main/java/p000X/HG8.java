package p000X;

import android.graphics.RectF;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.p116ui.media.attachments.model.MediaResource;
import com.facebook.xapp.messaging.threadview.model.wearablesattribution.WearablesAttributionMessageMetadata;
import java.util.concurrent.Callable;

/* loaded from: classes7.dex */
public final class HG8 implements Callable {
    public C273418w A00;
    public C273418w A01;
    public C273418w A02;
    public C273418w A03;
    public MediaResource A04;
    public String A05;

    @Override // java.util.concurrent.Callable
    public /* bridge */ /* synthetic */ Object call() throws Throwable {
        int i;
        String str;
        FbUserSession fbUserSessionA02 = C1BN.A02();
        MediaResource mediaResource = this.A04;
        if (mediaResource.A0R == C5VO.A0I) {
            C02M.A05("VideoMetadataExtractor.extractVideoMetadata", 1544899051);
            EFY efyAT6 = ((InterfaceC55713RnE) C273418w.A0D(this.A02)).AT6(mediaResource.A0G);
            C02M.A00(331377258);
            C34314GHu c34314GHu = (C34314GHu) C273418w.A0D(this.A03);
            int i2 = mediaResource.A02;
            int i3 = mediaResource.A01;
            AbstractC50878OgF abstractC50878OgF = c34314GHu.A00;
            RectF rectF = C34314GHu.A01;
            Op0 op0 = Op0.A03;
            abstractC50878OgF.A02(rectF, efyAT6, op0, C18N.A0c(), 0.0f, 0, false);
            long j = AbstractC30251EFa.A00(efyAT6, abstractC50878OgF.A02(rectF, efyAT6, op0, C18N.A0c(), 0.0f, 0, false).A00(), i2, i3).A00;
            C273418w.A0G(this.A00);
            if (j > EFZ.A00()) {
                String str2 = this.A05;
                Long lValueOf = Long.valueOf(j);
                CP3 cp3 = new CP3("Video is too large to send");
                cp3.offlineThreadingId = str2;
                cp3.videoEstimateBytes = lValueOf;
                cp3.errorCode = 1;
                throw cp3;
            }
            C02M.A05("VideoMetadataExtractor.maybeAddThumbnailToVideo", -1184278923);
            C5VS c5vsA01 = C5VS.A01(mediaResource);
            try {
                try {
                    ((C5VN) C273418w.A0D(this.A01)).A0D(fbUserSessionA02, c5vsA01);
                    C02M.A00(-760990999);
                    C02M.A05("VideoMetadataExtractor.maybeAddVideoMetaDataFromMediaExtractor", 1266274234);
                    try {
                        try {
                            ((C5VN) C273418w.A0D(this.A01)).A0E(c5vsA01, false, true);
                            C02M.A00(1693035619);
                            String str3 = efyAT6.A02;
                            if (str3 != null) {
                                c5vsA01.A0p = str3;
                            }
                            Integer numA00 = AbstractC50895OgZ.A00(C1CO.A03(), str3);
                            if (numA00 == null) {
                                numA00 = 0;
                            }
                            String str4 = efyAT6.A06;
                            str = str4 != null ? str4 : "";
                            if (str.length() > 0 || numA00.intValue() > 0) {
                                c5vsA01.A0c = new WearablesAttributionMessageMetadata(numA00.intValue(), str, false);
                            }
                            return AbstractC93734aB.A0p(c5vsA01);
                        } catch (CP3 e) {
                            String message = e.getMessage();
                            str = message != null ? message : "";
                            String str5 = this.A05;
                            CP3 cp32 = new CP3(str);
                            cp32.offlineThreadingId = str5;
                            throw cp32;
                        }
                    } catch (Throwable th) {
                        th = th;
                        i = 1934626677;
                    }
                } catch (CP3 e2) {
                    String message2 = e2.getMessage();
                    str = message2 != null ? message2 : "";
                    String str6 = this.A05;
                    int i4 = e2.errorCode;
                    CP3 cp33 = new CP3(str);
                    cp33.offlineThreadingId = str6;
                    cp33.errorCode = i4;
                    throw cp33;
                }
            } catch (Throwable th2) {
                th = th2;
                i = -947872866;
            }
        } else {
            try {
                C02M.A05("MediaResourceHelper.maybeAddMetaData", -1002879797);
                MediaResource mediaResourceA09 = ((C5VN) C273418w.A0D(this.A01)).A09(fbUserSessionA02, mediaResource);
                C02M.A00(-1558047016);
                return mediaResourceA09;
            } catch (Throwable th3) {
                th = th3;
                i = 1868851870;
            }
        }
        C02M.A00(i);
        throw th;
    }
}
