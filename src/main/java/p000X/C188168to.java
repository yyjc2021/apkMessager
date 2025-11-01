package p000X;

import android.net.Uri;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.distribgw.client.regionhint.DGWRegionHintManager;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.p116ui.media.attachments.model.MediaResource;
import com.facebook.privacy.zone.policy.ZonePolicy;
import com.facebook.proxygen.TraceFieldType;
import com.facebook.video.engine.api.VideoDataSource;
import com.facebook.video.engine.api.VideoPlayerParams;
import com.facebook.xapp.messaging.threadview.model.video.VideoAttachment;
import com.google.common.collect.ImmutableMap;
import java.util.Map;

/* renamed from: X.8to */
/* loaded from: classes5.dex */
public final class C188168to {
    public static final C188168to A00 = new C188168to();

    public static final VideoPlayerParams A00(C6BA c6ba, EnumC132026Jf enumC132026Jf, VideoAttachment videoAttachment, C140766iF c140766iF, Boolean bool, Boolean bool2, boolean z, boolean z2) {
        String strA01;
        Uri uri;
        String str;
        Float f;
        Uri uri2;
        C24750yX.A0G(videoAttachment, 1);
        VideoDataSource videoDataSourceA00 = C188178tp.A00(c6ba, videoAttachment);
        InterfaceC90164Io interfaceC90164IoA08 = C1CO.A08();
        C272118f.A01(131140);
        C18N.A1X(interfaceC90164IoA08, 36322997983858351L);
        InterfaceC90164Io interfaceC90164IoA082 = C1CO.A08();
        C272118f.A01(131140);
        if (!C18N.A1X(interfaceC90164IoA082, 36322997983858351L) && videoDataSourceA00 != null && (uri2 = videoDataSourceA00.A07) != null && String.valueOf(uri2).length() > 0) {
            String scheme = uri2.getScheme();
            if (scheme == null) {
                scheme = "";
            }
            if (scheme.equals(DGWRegionHintManager.SERVICE_KEY_MSYS)) {
                String strA0Y = AbstractC18140lj.A0Y(String.valueOf(uri2), AbstractC10760Rg.A0Z(scheme, "://"), "content://");
                Uri uriA04 = null;
                try {
                    uriA04 = C0C4.A04(strA0Y);
                } catch (SecurityException | UnsupportedOperationException unused) {
                }
                C45V c45vA00 = C4NU.A00(videoDataSourceA00);
                c45vA00.A03 = uriA04;
                videoDataSourceA00 = new VideoDataSource(c45vA00);
            }
        }
        String str2 = videoAttachment.A0G;
        if (str2 == null || str2.length() == 0) {
            strA01 = A01(videoDataSourceA00 != null ? videoDataSourceA00.A07 : null, c6ba);
        } else {
            strA01 = str2;
        }
        C6J1 c6j1 = new C6J1();
        c6j1.A03(strA01);
        c6j1.A0Z = videoDataSourceA00;
        c6j1.A0N = (int) videoAttachment.A07;
        c6j1.A0L = (int) videoAttachment.A0A;
        c6j1.A04 = (int) videoAttachment.A08;
        c6j1.A27 = videoAttachment.A0N;
        c6j1.A0C = videoAttachment.A04;
        int i = videoAttachment.A01;
        int i2 = videoAttachment.A02;
        c6j1.A0K = i;
        c6j1.A0A = i2;
        c6j1.A05 = videoAttachment.A00;
        c6j1.A2C = z;
        c6j1.A23 = videoAttachment.A0M;
        c6j1.A0n = str2;
        c6j1.A02(enumC132026Jf, TraceFieldType.TransportType);
        c6j1.A1h = z2;
        if (c140766iF != null && (f = c140766iF.A00) != null) {
            c6j1.A02(String.valueOf(f.floatValue()), "unified_upload_mos_client_side");
        }
        if (bool != null) {
            c6j1.A02(bool, "is_msg_self_sent");
        }
        if (bool2 != null) {
            c6j1.A02(bool2, "is_msg_sent_by_device");
        }
        if (c140766iF != null && (str = c140766iF.A01) != null) {
            c6j1.A02(str, "thread_id");
        }
        boolean z3 = false;
        if (videoDataSourceA00 != null && (uri = videoDataSourceA00.A07) != null && C24750yX.A03(uri).length() > 0 && C24750yX.areEqual(uri.getScheme(), DGWRegionHintManager.SERVICE_KEY_MSYS)) {
            z3 = true;
        }
        if (enumC132026Jf != null && enumC132026Jf == EnumC132026Jf.A02) {
            InterfaceC90164Io interfaceC90164IoA083 = C1CO.A08();
            C272118f.A01(131140);
            if (C18N.A1X(interfaceC90164IoA083, 36322997983858351L) && z3) {
                ((MobileConfigUnsafeContext) C1CO.A08()).Ac4(2342166007199780538L);
                c6j1.A1O = true;
            }
        }
        if (z) {
            c6j1.A1N = true;
        }
        c6j1.A10 = C18N.A1X(C1CO.A08(), 36322997987856071L);
        c6j1.A14 = C18N.A1X(C1CO.A08(), 36322997988052681L);
        c6j1.A0T = C18N.A0B(C1CO.A08(), 36604472964619480L);
        return new VideoPlayerParams(c6j1);
    }

    public static final String A01(Uri uri, C6BA c6ba) {
        if (uri != null) {
            return (String) AbstractC165627oS.A13(new C21280AFj(uri, c6ba, 0), ZonePolicy.A0F);
        }
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("VideoMessagePlayerParamsFactory_client_generated_");
        return AnonymousClass001.A0b(AbstractC066106z.A00(), sbA0k);
    }

    public final C6J9 A02(FbUserSession fbUserSession, CallerContext callerContext, C2CD c2cd, C4ZN c4zn, C6BA c6ba, EnumC132026Jf enumC132026Jf, InterfaceC22177Ah5 interfaceC22177Ah5, VideoAttachment videoAttachment, C140766iF c140766iF, ImmutableMap.Builder builder, Boolean bool, Boolean bool2, Map map, boolean z, boolean z2) {
        Uri uri;
        AbstractC165617oR.A1U(c6ba, 2, fbUserSession);
        VideoPlayerParams videoPlayerParamsA00 = A00(c6ba, enumC132026Jf, videoAttachment, c140766iF, bool, bool2, true, z2);
        String strA0s = AbstractC93754aD.A0s(videoAttachment.A0C);
        VideoDataSource videoDataSource = videoPlayerParamsA00.A0a;
        if (videoDataSource == null) {
            throw AnonymousClass001.A0O();
        }
        builder.put("CoverImageParamsKey", AbstractC165627oS.A13(new C188208tt(c2cd, c6ba, interfaceC22177Ah5, strA0s, String.valueOf(videoDataSource.A07)), ZonePolicy.A0F));
        if (c4zn != null) {
            builder.put("VideoPreviewPostprocessor", c4zn);
        }
        MediaResource mediaResource = videoAttachment.A0E;
        if (mediaResource != null && (uri = mediaResource.A0E) != null && C188178tp.A03(c6ba, videoAttachment)) {
            C2F8 c2f8A01 = C2F8.A01(uri);
            c2f8A01.A0C = IEK.A00(mediaResource);
            builder.put("OverlayImageParamsKey", c2f8A01.A04());
        }
        C6J8 c6j8 = new C6J8(fbUserSession);
        c6j8.A02 = videoPlayerParamsA00;
        c6j8.A00 = interfaceC22177Ah5.getAspectRatio();
        ImmutableMap immutableMapBuild = builder.build();
        Map map2 = c6j8.A08;
        map2.clear();
        map2.putAll(immutableMapBuild);
        c6j8.A01 = callerContext;
        c6j8.A03 = map;
        c6j8.A06 = z;
        return c6j8.A01();
    }
}
