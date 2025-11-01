package p000X;

import android.net.Uri;
import android.util.LruCache;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.exoplayer.formatevaluator.configuration.AbrContextAwareConfiguration;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.privacy.acs.falco.FalcoACSProvider;
import com.facebook.proxygen.TraceFieldType;
import com.facebook.video.common.playerorigin.PlayerOrigin;
import com.facebook.video.engine.api.VideoDataSource;
import com.facebook.video.engine.api.VideoPlayerParams;
import java.util.Collections;

/* renamed from: X.Oh7, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public abstract class AbstractC50925Oh7 {
    /* JADX WARN: Removed duplicated region for block: B:111:0x01f0  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0093  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0112  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0118  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0136 A[PHI: r15 r16
      0x0136: PHI (r15v2 android.net.Uri) = (r15v1 android.net.Uri), (r15v4 android.net.Uri) binds: [B:6:0x0019, B:65:0x014f] A[DONT_GENERATE, DONT_INLINE]
      0x0136: PHI (r16v1 java.lang.String) = (r16v0 java.lang.String), (r16v4 java.lang.String) binds: [B:6:0x0019, B:65:0x014f] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final C131986Jb A00(FbUserSession fbUserSession, PlayerOrigin playerOrigin, EnumC51004OiO enumC51004OiO, VideoPlayerParams videoPlayerParams, boolean z) {
        Uri uriA0S;
        Uri uri;
        Uri uri2;
        boolean z2;
        String queryParameter;
        String string;
        Uri uri3;
        String query;
        String path;
        Integer numA0e;
        Integer num;
        String queryParameter2;
        String queryParameter3;
        Integer numA0e2;
        C24750yX.A0G(fbUserSession, 0);
        C4A5 c4a5A03 = C1CO.A03();
        VideoDataSource videoDataSource = videoPlayerParams.A0a;
        if (videoDataSource != null) {
            uriA0S = videoDataSource.A06;
            uri = videoDataSource.A07;
        } else {
            uriA0S = null;
            uri = null;
        }
        String str = "SD";
        if (uriA0S == null) {
            uriA0S = uri;
        } else {
            if (C18N.A1X(C1CO.A08(), 36312947766925496L)) {
                MobileConfigUnsafeContext mobileConfigUnsafeContext = (MobileConfigUnsafeContext) C1CO.A03();
                double dAkJ = mobileConfigUnsafeContext.AkJ(73188368732651850L);
                long jAxI = mobileConfigUnsafeContext.AxI(72625418779297555L);
                long jAxI2 = mobileConfigUnsafeContext.AxI(72625418779363092L);
                long jAxI3 = mobileConfigUnsafeContext.AxI(72625418779428629L);
                C115675cI c115675cI = new C115675cI();
                AbrContextAwareConfiguration abrContextAwareConfiguration = new AbrContextAwareConfiguration(new C115315be(new C115305bd()), null, new C115935cn(), new C116015cw(), false, false);
                C116035cz c116035cz = new C116035cz(c115675cI, abrContextAwareConfiguration);
                String queryParameter4 = null;
                if (uri != null) {
                    try {
                        queryParameter4 = uri.getQueryParameter(TraceFieldType.Bitrate);
                    } catch (UnsupportedOperationException unused) {
                    }
                    int iIntValue = (queryParameter4 == null || (numA0e = AbstractC18180ln.A0e(queryParameter4)) == null) ? 0 : numA0e.intValue();
                    String queryParameter5 = null;
                    try {
                        queryParameter5 = uriA0S.getQueryParameter(TraceFieldType.Bitrate);
                    } catch (UnsupportedOperationException unused2) {
                    }
                    int iIntValue2 = (queryParameter5 == null || (numA0e2 = AbstractC18180ln.A0e(queryParameter5)) == null) ? 0 : numA0e2.intValue();
                    if (iIntValue <= 0 || iIntValue2 <= 0) {
                        num = C0RG.A00;
                        if (num == C0RG.A01) {
                            if (videoDataSource != null) {
                                try {
                                    queryParameter3 = uriA0S.getQueryParameter(TraceFieldType.Bitrate);
                                } catch (UnsupportedOperationException unused3) {
                                }
                                Integer numA0n = queryParameter3 != null ? ECG.A0n(queryParameter3) : null;
                                videoDataSource.A00 = numA0n;
                                if (uri != null) {
                                    try {
                                        queryParameter2 = uri.getQueryParameter(TraceFieldType.Bitrate);
                                    } catch (UnsupportedOperationException unused4) {
                                    }
                                    Integer numA0n2 = queryParameter2 != null ? ECG.A0n(queryParameter2) : null;
                                    videoDataSource.A01 = numA0n2;
                                }
                            }
                            str = "HD";
                            uri = uriA0S;
                        }
                    } else {
                        double d = iIntValue2 * dAkJ;
                        long j = (long) ((jAxI * d) / 8000.0d);
                        C7QU c7qu = new C7QU();
                        c7qu.A02 = -1L;
                        c7qu.A01 = -1L;
                        c7qu.A00 = -1;
                        if (jAxI2 <= jAxI3) {
                            while (true) {
                                c7qu = C6PJ.A01(null, c116035cz, abrContextAwareConfiguration, null, (int) jAxI3, j);
                                if (c7qu.A02 <= 0 || c7qu.A02 >= d || jAxI3 == jAxI2) {
                                    break;
                                }
                                jAxI3--;
                            }
                        }
                        long j2 = c7qu.A02;
                        if (d > 0.0d && j2 > 0 && j2 >= d) {
                            num = C0RG.A01;
                        }
                        if (num == C0RG.A01) {
                        }
                    }
                }
            }
            if (!C18N.A1X(C1CO.A08(), 36312947766859959L) && !videoPlayerParams.A1W) {
            }
        }
        if (videoDataSource != null) {
            videoDataSource.A02 = str;
        }
        if (C6L4.A00(uriA0S)) {
            if (videoDataSource != null && (uri3 = videoDataSource.A07) != null && (query = uri3.getQuery()) != null && query.length() != 0 && (path = uri3.getPath()) != null) {
                uriA0S = AbstractC50864Ofz.A0S(path);
            }
            if (C18N.A1X(c4a5A03, 72340026795233300L)) {
                uriA0S = Uri.parse((uriA0S == null || (string = uriA0S.toString()) == null) ? null : AbstractC18140lj.A0Y(string, " ", "%20"));
            }
        }
        String str2 = videoDataSource != null ? videoDataSource.A0B : null;
        if (C18N.A1X(C1CO.A08(), 36312995033782614L)) {
            String str3 = videoPlayerParams.A0u;
            LruCache lruCache = AbstractC53311QBs.A00;
            C24750yX.A0G(str3, 0);
            BTR btr = (BTR) AbstractC53311QBs.A00.get(str3);
            if (btr != null) {
                uriA0S = (Uri) btr.A00;
                str2 = btr.A01;
            }
        }
        if (videoDataSource != null) {
            if (uriA0S != null) {
                try {
                    queryParameter = uriA0S.getQueryParameter(FalcoACSProvider.TAG);
                } catch (UnsupportedOperationException unused5) {
                    queryParameter = null;
                }
                videoDataSource.A03 = queryParameter;
            }
            uri2 = videoDataSource.A05;
        } else {
            uri2 = null;
        }
        if (!videoPlayerParams.A1a || z) {
            z2 = C131986Jb.A02(videoDataSource != null ? videoDataSource.A07 : null);
        }
        long j3 = videoPlayerParams.A0S;
        long j4 = videoPlayerParams.A0T;
        int i = videoPlayerParams.A0E;
        boolean z3 = videoPlayerParams.A1Y;
        boolean z4 = videoPlayerParams.A1k;
        String str4 = videoPlayerParams.A0u;
        String str5 = playerOrigin.A00;
        String str6 = playerOrigin.A01;
        String strValueOf = String.valueOf(enumC51004OiO);
        boolean zA1S = AnonymousClass001.A1S(videoPlayerParams.A0Z);
        boolean z5 = videoPlayerParams.A1i;
        boolean z6 = videoPlayerParams.A1c;
        return C131986Jb.A00(uriA0S, uri2, str2, str4, str5, str6, strValueOf, videoPlayerParams.A0l, videoDataSource != null ? videoDataSource.A0C : null, Collections.emptyMap(), i, videoPlayerParams.A0C, videoPlayerParams.A0O, j3, j4, z2, z3, z4, zA1S, z5, z6, videoPlayerParams.A1M, videoPlayerParams.A1U, videoPlayerParams.A1T, videoPlayerParams.A1O);
    }

    public static final C131986Jb A01(PlayerOrigin playerOrigin, VideoPlayerParams videoPlayerParams, boolean z) {
        C24750yX.A0G(playerOrigin, 1);
        C02M.A05("VideoConversionHelper.createVideoSource", -1358583094);
        try {
            C131986Jb c131986JbA00 = A00(AbstractC165637oT.A0G(C18P.A0H()), playerOrigin, EnumC51004OiO.A0R, videoPlayerParams, z);
            C02M.A00(172613657);
            return c131986JbA00;
        } catch (Throwable th) {
            C02M.A00(-525186922);
            throw th;
        }
    }
}
