package p000X;

import android.content.Context;
import android.graphics.Bitmap;
import android.net.Uri;
import android.text.TextUtils;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.cameracore.ardelivery.xplat.models.XplatRemoteAsset;
import com.facebook.inject.FbInjector;
import com.facebook.messaging.attachments.ImageAttachmentData;
import com.facebook.messaging.attachments.ImageAttachmentUris;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.p116ui.media.attachments.model.MediaResource;
import com.facebook.wearable.common.comms.hera.shared.engine.consts.ConstantsKt;
import com.google.common.collect.ImmutableList;
import com.google.common.util.concurrent.ListenableFuture;
import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.8XU */
/* loaded from: classes5.dex */
public final class C8XU implements InterfaceC21995Ads {
    public final Context A00;

    public C8XU() {
        this.A00 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
    }

    private C78303kQ A00(float f, float f2) {
        Context context = this.A00;
        float f3 = context.getResources().getDisplayMetrics().widthPixels;
        float f4 = context.getResources().getDisplayMetrics().heightPixels;
        if (f <= 0.0f || f2 <= 0.0f) {
            if (f4 <= 0.0f) {
                f4 = 320.0f;
            }
            if (f3 <= 0.0f) {
                f3 = 320.0f;
            }
            return C8AF.A01((int) f3, (int) (f4 * 1.5f));
        }
        float f5 = f / f2;
        if (f5 < 0.2f) {
            f2 = f / 0.2f;
        } else if (f5 > 5.0f) {
            f = f2 * 5.0f;
        }
        if (f > f3) {
            f2 *= f3 / f;
        } else {
            f3 = f;
        }
        float f6 = f4 * 1.5f;
        if (f2 > f6) {
            f3 *= f6 / f2;
            f2 = f6;
        }
        return new C78303kQ((int) f3, (int) f2);
    }

    public static C2F8 A01(Uri uri, C177838Xe c177838Xe, String str) {
        C2F8 c2f8A01 = C2F8.A01(uri);
        C105094wT c105094wT = (C105094wT) AbstractC272018e.A05(66038);
        if (c177838Xe.A04 || uri.getScheme() == null || uri.getScheme().equals("file")) {
            TextUtils.isEmpty(str);
            String str2 = c177838Xe.A02.A02;
            if (str2 == null) {
                str2 = XplatRemoteAsset.UNKNOWN;
            }
            if (c105094wT == null) {
                throw new AWQ("Logger must be set!");
            }
            if (TextUtils.isEmpty(str2)) {
                throw new AWQ(C18M.A00(848));
            }
            c2f8A01.A09 = new C66K(c105094wT);
        } else {
            c2f8A01.A0B = EnumC49242Fa.DISK_CACHE;
        }
        C2CA c2ca = new C2CA();
        c2ca.A01(c2f8A01.A04);
        Bitmap.Config config = c177838Xe.A01;
        if (config != null && (config != Bitmap.Config.RGB_565 || !C2C8.A0D)) {
            c2ca.A00(config);
        }
        Bitmap.Config config2 = c177838Xe.A00;
        if (config2 != null) {
            c2ca.A02 = config2;
        }
        c2f8A01.A04 = new C2C8(c2ca);
        if (c177838Xe.A03 != null) {
            c2f8A01.A0F = true;
        }
        if (((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36310688615105775L)) {
            c2f8A01.A0J = true;
        }
        return c2f8A01;
    }

    @NeverInline
    public static void A02(C2F8 c2f8) {
        C2CA c2ca = new C2CA();
        c2ca.A01(c2f8.A04);
        c2ca.A08 = true;
        c2f8.A04 = new C2C8(c2ca);
    }

    /* JADX WARN: Removed duplicated region for block: B:121:0x00bf  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x00f9  */
    @Override // p000X.InterfaceC21995Ads
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public ListenableFuture B5T(FbUserSession fbUserSession, ImageAttachmentData imageAttachmentData, C177838Xe c177838Xe) {
        Uri uri;
        Uri uriBuild;
        C78303kQ c78303kQA00;
        C2CD c2cdA04;
        Uri uri2;
        C2F8 c2f8A01;
        Uri uri3;
        ImageAttachmentUris imageAttachmentUris;
        Uri uri4;
        C2F8 c2f8A012;
        ImmutableList.Builder builder = ImmutableList.builder();
        C78303kQ c78303kQ = c177838Xe.A03;
        int i = imageAttachmentData.A03;
        float f = i;
        int i2 = imageAttachmentData.A02;
        float f2 = i2;
        C78303kQ c78303kQA002 = A00(f, f2);
        C78303kQ c78303kQ2 = c78303kQ;
        if (c78303kQ != null) {
            if (c78303kQA002 != null && c78303kQ.A03 * c78303kQ.A02 >= c78303kQA002.A03 * c78303kQA002.A02) {
                c78303kQ2 = c78303kQA002;
            }
            c78303kQA002 = c78303kQ2;
        }
        MediaResource mediaResource = imageAttachmentData.A09;
        InterfaceC90164Io interfaceC90164IoA08 = C1CO.A08();
        if (mediaResource != null) {
            if (mediaResource.A0R != C5VO.A03) {
                if (!((MobileConfigUnsafeContext) interfaceC90164IoA08).Ac4(36319987211976569L)) {
                    Uri uri5 = mediaResource.A0G;
                    String str = imageAttachmentData.A0D;
                    C2F8 c2f8A013 = A01(uri5, c177838Xe, str);
                    c2f8A013.A06 = c78303kQA002;
                    builder.add((Object) c2f8A013.A04());
                    MediaResource mediaResource2 = mediaResource.A0S;
                    if (mediaResource2 != null) {
                        c2f8A012 = A01(mediaResource2.A0G, c177838Xe, str);
                        c2f8A012.A06 = c78303kQA002;
                        builder.add((Object) c2f8A012.A04());
                    }
                }
            } else if (imageAttachmentData.A08 == C8VT.GIF && (imageAttachmentUris = imageAttachmentData.A06) != null && (uri4 = imageAttachmentUris.A04) != null) {
                c2f8A012 = A01(uri4, c177838Xe, imageAttachmentData.A0D);
                A02(c2f8A012);
                builder.add((Object) c2f8A012.A04());
            }
        }
        ImageAttachmentUris imageAttachmentUris2 = imageAttachmentData.A05;
        ImageAttachmentUris imageAttachmentUris3 = imageAttachmentData.A06;
        if ((imageAttachmentUris3 != null && imageAttachmentData.A08 == C8VT.GIF && (uri = imageAttachmentUris3.A04) != null && (i2 > 320 || i > 320)) || (imageAttachmentUris2 != null && imageAttachmentData.A07 != C8VT.MP4 && (uri = imageAttachmentUris2.A01) != null)) {
            C2F8 c2f8A014 = A01(uri, c177838Xe, imageAttachmentData.A0D);
            c2f8A014.A06 = c78303kQA002;
            A02(c2f8A014);
            builder.add((Object) c2f8A014.A04());
        }
        if (!((MobileConfigUnsafeContext) interfaceC90164IoA08).Ac4(36310688615171312L)) {
            if (imageAttachmentUris3 != null) {
                Uri uri6 = imageAttachmentUris3.A01;
                if (uri6 != null) {
                    C2F8 c2f8A015 = A01(uri6, c177838Xe, imageAttachmentData.A0D);
                    c2f8A015.A06 = c78303kQA002;
                    builder.add((Object) c2f8A015.A04());
                }
                Uri uri7 = imageAttachmentUris3.A05;
                if (uri7 != null) {
                    Uri.Builder builderBuildUpon = uri7.buildUpon();
                    builderBuildUpon.appendQueryParameter("preview", ConstantsKt.CAMERA_ID_BACK);
                    if (c78303kQA002 != null) {
                        builderBuildUpon.appendQueryParameter("max_width", String.valueOf(c78303kQA002.A03));
                        builderBuildUpon.appendQueryParameter("max_height", String.valueOf(c78303kQA002.A02));
                    }
                    uriBuild = builderBuildUpon.build();
                } else {
                    uriBuild = imageAttachmentUris3.A02;
                    if (uriBuild != null) {
                    }
                }
            }
            ImmutableList immutableListBuild = builder.build();
            C2CD[] c2cdArr = (C2CD[]) immutableListBuild.toArray(new C2CD[immutableListBuild.size()]);
            c78303kQA00 = A00(f, f2);
            if (c78303kQ != null) {
                if (c78303kQA00 != null && c78303kQ.A03 * c78303kQ.A02 >= c78303kQA00.A03 * c78303kQA00.A02) {
                    c78303kQ = c78303kQA00;
                }
                c78303kQA00 = c78303kQ;
            }
            if (imageAttachmentUris3 != null || imageAttachmentData.A08 != C8VT.GIF || (uri3 = imageAttachmentUris3.A04) == null || (i2 <= 320 && i <= 320)) {
                c2cdA04 = null;
                if (imageAttachmentUris2 != null && imageAttachmentUris2.A01 != null && imageAttachmentUris3 != null && (uri2 = imageAttachmentUris3.A01) != null) {
                    c2f8A01 = A01(uri2, c177838Xe, imageAttachmentData.A0D);
                    c2f8A01.A06 = c78303kQA00;
                }
                return new C1FJ(new C177848Xf(c2cdA04, c2cdArr));
            }
            c2f8A01 = A01(uri3, c177838Xe, imageAttachmentData.A0D);
            A02(c2f8A01);
            c2cdA04 = c2f8A01.A04();
            return new C1FJ(new C177848Xf(c2cdA04, c2cdArr));
        }
        uriBuild = imageAttachmentUris3.A02;
        C2F8 c2f8A016 = A01(uriBuild, c177838Xe, imageAttachmentData.A0D);
        c2f8A016.A06 = c78303kQA002;
        builder.add((Object) c2f8A016.A04());
        ImmutableList immutableListBuild2 = builder.build();
        C2CD[] c2cdArr2 = (C2CD[]) immutableListBuild2.toArray(new C2CD[immutableListBuild2.size()]);
        c78303kQA00 = A00(f, f2);
        if (c78303kQ != null) {
        }
        if (imageAttachmentUris3 != null) {
            c2cdA04 = null;
            if (imageAttachmentUris2 != null) {
                c2f8A01 = A01(uri2, c177838Xe, imageAttachmentData.A0D);
                c2f8A01.A06 = c78303kQA00;
                c2cdA04 = c2f8A01.A04();
            }
        }
        return new C1FJ(new C177848Xf(c2cdA04, c2cdArr2));
    }
}
