package p000X;

import android.content.ContentResolver;
import android.content.Context;
import android.content.res.AssetFileDescriptor;
import android.graphics.Bitmap;
import android.media.MediaMetadataRetriever;
import android.media.ThumbnailUtils;
import android.net.Uri;
import com.facebook.auth.usersession.FbUserSession;
import java.io.FileNotFoundException;
import java.io.IOException;

/* renamed from: X.Jr1, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C41881Jr1 {
    public final C273418w A00;
    public final C273418w A01 = C273318u.A00(65552);
    public final ContentResolver A02;
    public final Context A03;

    public C41881Jr1() {
        Context contextA0D = C18N.A0D();
        this.A03 = contextA0D;
        this.A02 = (ContentResolver) C28231Dh.A01(contextA0D, 131205);
        this.A00 = AbstractC93734aB.A0W();
    }

    /* JADX WARN: Not initialized variable reg: 8, insn: 0x0137: MOVE (r9 I:??[OBJECT, ARRAY]) = (r8 I:??[OBJECT, ARRAY]), block:B:45:0x0137 */
    /* JADX WARN: Removed duplicated region for block: B:38:0x010a A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:39:0x010b  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x013d A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:83:? A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Bitmap A00(Uri uri, C41881Jr1 c41881Jr1, int i) {
        AssetFileDescriptor assetFileDescriptorOpenAssetFileDescriptor;
        AssetFileDescriptor assetFileDescriptor;
        InterfaceC09250Jq interfaceC09250JqACl;
        Bitmap frameAtTime;
        MediaMetadataRetriever mediaMetadataRetriever = new MediaMetadataRetriever();
        FbUserSession fbUserSession = C19p.A07;
        AbstractC93754aD.A1E(c41881Jr1.A01);
        AssetFileDescriptor assetFileDescriptor2 = null;
        try {
            try {
                assetFileDescriptorOpenAssetFileDescriptor = c41881Jr1.A02.openAssetFileDescriptor(uri, "r");
            } catch (FileNotFoundException unused) {
                assetFileDescriptorOpenAssetFileDescriptor = null;
            } catch (IllegalArgumentException unused2) {
                assetFileDescriptorOpenAssetFileDescriptor = null;
            } catch (RuntimeException unused3) {
                assetFileDescriptorOpenAssetFileDescriptor = null;
            } catch (Throwable th) {
                th = th;
                try {
                    mediaMetadataRetriever.release();
                } catch (Exception unused4) {
                }
                if (assetFileDescriptor2 != null) {
                }
            }
            if (assetFileDescriptorOpenAssetFileDescriptor == null) {
                throw AnonymousClass001.A0O();
            }
            try {
                mediaMetadataRetriever.setDataSource(assetFileDescriptorOpenAssetFileDescriptor.getFileDescriptor());
                frameAtTime = i == 0 ? mediaMetadataRetriever.getFrameAtTime(0L) : mediaMetadataRetriever.getFrameAtTime(i, 3);
                try {
                    mediaMetadataRetriever.release();
                } catch (Exception unused5) {
                }
                try {
                    assetFileDescriptorOpenAssetFileDescriptor.close();
                } catch (IOException unused6) {
                    InterfaceC09250Jq interfaceC09250JqACl2 = C18P.A0X().ACl("video_transcode_exception", 817891108);
                    A01(interfaceC09250JqACl2, AnonymousClass001.A0Z(uri, "Couldn't close file descriptor for video uri: ", AnonymousClass001.A0k()));
                    interfaceC09250JqACl2.report();
                }
            } catch (FileNotFoundException unused7) {
                InterfaceC09250Jq interfaceC09250JqACl3 = ((C0NX) AbstractC272018e.A05(66216)).ACl("video_transcode_exception", 817891108);
                A01(interfaceC09250JqACl3, AnonymousClass001.A0Z(uri, "Couldn't open file descriptor for video uri: ", AnonymousClass001.A0k()));
                interfaceC09250JqACl3.report();
                try {
                    mediaMetadataRetriever.release();
                } catch (Exception unused8) {
                }
                if (assetFileDescriptorOpenAssetFileDescriptor != null) {
                    try {
                        assetFileDescriptorOpenAssetFileDescriptor.close();
                    } catch (IOException unused9) {
                        interfaceC09250JqACl = ((C0NX) AbstractC272018e.A05(66216)).ACl("video_transcode_exception", 817891108);
                        A01(interfaceC09250JqACl, AnonymousClass001.A0Z(uri, "Couldn't close file descriptor for video uri: ", AnonymousClass001.A0k()));
                        interfaceC09250JqACl.report();
                        frameAtTime = null;
                        if (frameAtTime == null) {
                        }
                    }
                }
                frameAtTime = null;
                if (frameAtTime == null) {
                }
            } catch (IllegalArgumentException unused10) {
                InterfaceC09250Jq interfaceC09250JqACl4 = C18P.A0X().ACl("video_transcode_exception", 817891108);
                A01(interfaceC09250JqACl4, AnonymousClass001.A0Z(uri, "Corrupt video file for video uri: ", AnonymousClass001.A0k()));
                interfaceC09250JqACl4.report();
                try {
                    mediaMetadataRetriever.release();
                } catch (Exception unused11) {
                }
                if (assetFileDescriptorOpenAssetFileDescriptor != null) {
                    try {
                        assetFileDescriptorOpenAssetFileDescriptor.close();
                    } catch (IOException unused12) {
                        interfaceC09250JqACl = C18P.A0X().ACl("video_transcode_exception", 817891108);
                        A01(interfaceC09250JqACl, AnonymousClass001.A0Z(uri, "Couldn't close file descriptor for video uri: ", AnonymousClass001.A0k()));
                        interfaceC09250JqACl.report();
                        frameAtTime = null;
                        if (frameAtTime == null) {
                        }
                    }
                }
                frameAtTime = null;
                if (frameAtTime == null) {
                }
            } catch (RuntimeException unused13) {
                InterfaceC09250Jq interfaceC09250JqACl5 = C18P.A0X().ACl("video_transcode_exception", 817891108);
                A01(interfaceC09250JqACl5, AnonymousClass001.A0Z(uri, "Corrupt video file for video uri: ", AnonymousClass001.A0k()));
                interfaceC09250JqACl5.report();
                try {
                    mediaMetadataRetriever.release();
                } catch (Exception unused14) {
                }
                if (assetFileDescriptorOpenAssetFileDescriptor != null) {
                    try {
                        assetFileDescriptorOpenAssetFileDescriptor.close();
                    } catch (IOException unused15) {
                        interfaceC09250JqACl = C18P.A0X().ACl("video_transcode_exception", 817891108);
                        A01(interfaceC09250JqACl, AnonymousClass001.A0Z(uri, "Couldn't close file descriptor for video uri: ", AnonymousClass001.A0k()));
                        interfaceC09250JqACl.report();
                        frameAtTime = null;
                        if (frameAtTime == null) {
                        }
                    }
                }
                frameAtTime = null;
                if (frameAtTime == null) {
                }
            }
            if (frameAtTime == null) {
                return null;
            }
            int width = frameAtTime.getWidth();
            int height = frameAtTime.getHeight();
            int iMax = (int) Math.max(width, height);
            if (iMax <= 512) {
                return frameAtTime;
            }
            float f = 512.0f / iMax;
            int iA0A = AbstractC36435HSq.A0A(width, f);
            int iA0A2 = AbstractC36435HSq.A0A(f, height);
            AbstractC11090Sv.A00(frameAtTime);
            return Bitmap.createScaledBitmap(frameAtTime, iA0A, iA0A2, true);
        } catch (Throwable th2) {
            th = th2;
            assetFileDescriptor2 = assetFileDescriptor;
            mediaMetadataRetriever.release();
            if (assetFileDescriptor2 != null) {
                throw th;
            }
            try {
                assetFileDescriptor2.close();
                throw th;
            } catch (IOException unused16) {
                InterfaceC09250Jq interfaceC09250JqACl6 = C18P.A0X().ACl("video_transcode_exception", 817891108);
                A01(interfaceC09250JqACl6, AnonymousClass001.A0Z(uri, "Couldn't close file descriptor for video uri: ", AnonymousClass001.A0k()));
                interfaceC09250JqACl6.report();
                throw th;
            }
        }
    }

    public static void A01(InterfaceC09250Jq interfaceC09250Jq, String str) {
        interfaceC09250Jq.CxF(new Throwable(str));
    }

    public final Bitmap A02(Uri uri) {
        C24750yX.A0G(uri, 0);
        C273418w.A07(this.A00).A00();
        String scheme = uri.getScheme();
        if (scheme != null) {
            if (scheme.equals("content")) {
                C1BN.A09();
                if (uri.getScheme() == null) {
                    throw AnonymousClass001.A0O();
                }
                if (C24750yX.areEqual(uri.getScheme(), "content")) {
                    return A00(uri, this, -1);
                }
                throw C18N.A0k();
            }
            if (scheme.equals("file") || scheme.equals("https")) {
                String path = uri.getPath();
                if (path != null) {
                    return ThumbnailUtils.createVideoThumbnail(path, 1);
                }
                throw AnonymousClass001.A0O();
            }
        }
        throw AbstractC10760Rg.A04("Video uri must have either \"file://\" or \"content://\" schema. Schema was ", scheme);
    }
}
