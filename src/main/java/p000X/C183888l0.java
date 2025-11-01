package p000X;

import android.content.ContentResolver;
import android.content.Context;
import android.net.Uri;
import com.facebook.inject.FbInjector;
import com.facebook.p116ui.media.attachments.model.MediaResource;
import com.google.common.base.Preconditions;
import com.google.common.p123io.Closeables;
import dalvik.annotation.optimization.NeverInline;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.InputStream;

/* renamed from: X.8l0 */
/* loaded from: classes5.dex */
public final class C183888l0 {
    public Context A00;
    public final ContentResolver A01;

    public C183888l0() {
        Context contextA00 = FbInjector.A00();
        this.A00 = contextA00;
        this.A01 = (ContentResolver) C28231Dh.A01(contextA00, 131205);
    }

    @NeverInline
    public static boolean A00(MediaResource mediaResource) {
        Uri uri;
        if (mediaResource == null || (uri = mediaResource.A0G) == null) {
            return false;
        }
        try {
            GGQ.A00(uri);
            return true;
        } catch (IllegalArgumentException unused) {
            return false;
        }
    }

    public static boolean A01(MediaResource mediaResource) {
        C5VO c5vo = mediaResource.A0R;
        return c5vo == C5VO.A06 || c5vo == C5VO.A07 || c5vo == C5VO.A05;
    }

    @NeverInline
    public static boolean A02(MediaResource mediaResource) {
        C5VO c5vo = mediaResource.A0R;
        return c5vo == C5VO.A0G || c5vo == C5VO.A06 || c5vo == C5VO.A08 || c5vo == C5VO.A03 || c5vo == C5VO.A0B || c5vo == C5VO.A0H;
    }

    public static boolean A03(MediaResource mediaResource) {
        C5VO c5vo = mediaResource.A0R;
        return c5vo == C5VO.A0I || c5vo == C5VO.A09 || c5vo == C5VO.A07 || c5vo == C5VO.A0C;
    }

    public byte[] A04(Uri uri) throws FileNotFoundException {
        InputStream fileInputStream;
        if (GGQ.A00(uri).intValue() == 1) {
            String path = uri.getPath();
            Preconditions.checkNotNull(path);
            return C101564oY.A00(new File(path));
        }
        int iIntValue = GGQ.A00(uri).intValue();
        if (iIntValue == 1) {
            String path2 = uri.getPath();
            Preconditions.checkNotNull(path2);
            fileInputStream = new FileInputStream(path2);
        } else {
            if (iIntValue != 0) {
                throw AnonymousClass002.A05(uri, "Unsupported scheme, uri: ", AnonymousClass001.A0k());
            }
            fileInputStream = this.A01.openInputStream(uri);
            Preconditions.checkNotNull(fileInputStream);
        }
        try {
            C18310m0 c18310m0 = new C18310m0(fileInputStream.available());
            C0DY.A00(fileInputStream, c18310m0);
            return c18310m0.toByteArray();
        } finally {
            Closeables.A01(fileInputStream);
        }
    }
}
