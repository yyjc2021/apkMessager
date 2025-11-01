package p000X;

import android.content.ContentResolver;
import android.graphics.Bitmap;
import android.media.MediaMetadataRetriever;
import android.media.ThumbnailUtils;
import android.net.Uri;
import android.os.ParcelFileDescriptor;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.Map;

/* loaded from: classes8.dex */
public final class IEF extends C46w {
    public static final String __redex_internal_original_name = "LocalVideoThumbnailProducer$1";
    public final /* synthetic */ K97 A00;
    public final /* synthetic */ C4Hb A01;
    public final /* synthetic */ InterfaceC90394Jt A02;
    public final /* synthetic */ C2CD A03;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public IEF(InterfaceC877346o interfaceC877346o, K97 k97, C4Hb c4Hb, C4Hb c4Hb2, InterfaceC90394Jt interfaceC90394Jt, InterfaceC90394Jt interfaceC90394Jt2, C2CD c2cd) {
        super(interfaceC877346o, c4Hb, interfaceC90394Jt, "VideoThumbnailProducer");
        this.A00 = k97;
        this.A02 = interfaceC90394Jt2;
        this.A01 = c4Hb2;
        this.A03 = c2cd;
    }

    @Override // p000X.C46w, p000X.C44O
    public void A03(Exception exc) {
        super.A03(exc);
        InterfaceC90394Jt interfaceC90394Jt = this.A02;
        C4Hb c4Hb = this.A01;
        interfaceC90394Jt.Cbu(c4Hb, "VideoThumbnailProducer", false);
        c4Hb.CkD("local", "video");
    }

    @Override // p000X.C46w, p000X.C44O
    public /* bridge */ /* synthetic */ void A04(Object obj) {
        super.A04(obj);
        InterfaceC90394Jt interfaceC90394Jt = this.A02;
        C4Hb c4Hb = this.A01;
        interfaceC90394Jt.Cbu(c4Hb, "VideoThumbnailProducer", AnonymousClass001.A1S(obj));
        c4Hb.CkD("local", "video");
    }

    /* JADX WARN: Code restructure failed: missing block: B:31:0x006a, code lost:
    
        if (r2 != null) goto L33;
     */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0026  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x002d  */
    @Override // p000X.C44O
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ Object A05() throws IOException {
        Bitmap frameAtTime;
        C2CD c2cd;
        String strA01;
        int i;
        try {
            K97 k97 = this.A00;
            c2cd = this.A03;
            strA01 = C0CP.A01(k97.A00, c2cd.A05);
        } catch (IllegalArgumentException unused) {
        }
        if (strA01 == null || c2cd.A0H.booleanValue()) {
            ContentResolver contentResolver = this.A00.A00;
            C2CD c2cd2 = this.A03;
            Uri uri = c2cd2.A05;
            Boolean bool = c2cd2.A0H;
            try {
                ParcelFileDescriptor parcelFileDescriptorOpenFileDescriptor = contentResolver.openFileDescriptor(uri, "r");
                C0CO.A02(parcelFileDescriptorOpenFileDescriptor);
                MediaMetadataRetriever mediaMetadataRetriever = new MediaMetadataRetriever();
                try {
                    mediaMetadataRetriever.setDataSource(parcelFileDescriptorOpenFileDescriptor.getFileDescriptor());
                    frameAtTime = mediaMetadataRetriever.getFrameAtTime(bool.booleanValue() ? 0L : -1L);
                    try {
                        mediaMetadataRetriever.release();
                    } catch (IOException unused2) {
                    }
                } catch (FileNotFoundException unused3) {
                    mediaMetadataRetriever.release();
                    return null;
                } catch (Throwable th) {
                    try {
                        mediaMetadataRetriever.release();
                        throw th;
                    } catch (IOException unused4) {
                        throw th;
                    }
                }
            } catch (FileNotFoundException | IOException unused5) {
            } catch (Throwable th2) {
                throw th2;
            }
        } else {
            C78303kQ c78303kQ = c2cd.A09;
            if (c78303kQ == null || c78303kQ.A03 > 96) {
                i = 1;
                frameAtTime = ThumbnailUtils.createVideoThumbnail(strA01, i);
                if (frameAtTime == null) {
                }
            } else {
                i = 3;
                if (c78303kQ.A02 > 96) {
                }
                frameAtTime = ThumbnailUtils.createVideoThumbnail(strA01, i);
                if (frameAtTime == null) {
                }
            }
        }
        C2D5 c2d5A00 = AbstractC54852cS.A00(frameAtTime, HXY.A01(), C54572by.A03);
        C4Hb c4Hb = this.A01;
        c4Hb.Ck4("image_format", "thumbnail");
        c2d5A00.Ck5(c4Hb.Anh());
        return C2D2.A03(c2d5A00);
        return null;
    }

    @Override // p000X.C44O
    public /* bridge */ /* synthetic */ void A06(Object obj) {
        C2D2.A04((C2D2) obj);
    }

    @Override // p000X.C46w
    public /* bridge */ /* synthetic */ Map A07(Object obj) {
        return C52792Wy.A00("createdThumbnail", String.valueOf(AnonymousClass001.A1S(obj)));
    }
}
