package p000X;

import android.content.ContentResolver;
import android.graphics.Bitmap;
import android.media.ThumbnailUtils;
import android.net.Uri;
import android.os.CancellationSignal;
import android.util.Size;
import androidx.core.view.inputmethod.EditorInfoCompat;
import java.io.File;
import java.io.IOException;
import java.util.Map;

/* loaded from: classes8.dex */
public final class HU4 extends C46w {
    public static final String __redex_internal_original_name = "LocalThumbnailBitmapSdk29Producer$1";
    public final /* synthetic */ CancellationSignal A00;
    public final /* synthetic */ HU2 A01;
    public final /* synthetic */ C4Hb A02;
    public final /* synthetic */ InterfaceC90394Jt A03;
    public final /* synthetic */ C2CD A04;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HU4(CancellationSignal cancellationSignal, InterfaceC877346o interfaceC877346o, HU2 hu2, C4Hb c4Hb, C4Hb c4Hb2, InterfaceC90394Jt interfaceC90394Jt, InterfaceC90394Jt interfaceC90394Jt2, C2CD c2cd) {
        super(interfaceC877346o, c4Hb, interfaceC90394Jt, "LocalThumbnailBitmapSdk29Producer");
        this.A01 = hu2;
        this.A03 = interfaceC90394Jt2;
        this.A02 = c4Hb2;
        this.A04 = c2cd;
        this.A00 = cancellationSignal;
    }

    @Override // p000X.C46w, p000X.C44O
    public void A02() {
        super.A02();
        this.A00.cancel();
    }

    @Override // p000X.C46w, p000X.C44O
    public void A03(Exception exc) {
        super.A03(exc);
        InterfaceC90394Jt interfaceC90394Jt = this.A03;
        C4Hb c4Hb = this.A02;
        interfaceC90394Jt.Cbu(c4Hb, "LocalThumbnailBitmapSdk29Producer", false);
        c4Hb.CkD("local", "thumbnail_bitmap");
    }

    @Override // p000X.C46w, p000X.C44O
    public /* bridge */ /* synthetic */ void A04(Object obj) {
        super.A04(obj);
        InterfaceC90394Jt interfaceC90394Jt = this.A03;
        C4Hb c4Hb = this.A02;
        interfaceC90394Jt.Cbu(c4Hb, "LocalThumbnailBitmapSdk29Producer", AnonymousClass001.A1S(obj));
        c4Hb.CkD("local", "thumbnail_bitmap");
    }

    /* JADX WARN: Code restructure failed: missing block: B:12:0x003a, code lost:
    
        if (r2 == null) goto L43;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x008c, code lost:
    
        if (r2 == null) goto L33;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x0098, code lost:
    
        if (r2 != null) goto L37;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x00a0, code lost:
    
        r3 = p000X.AbstractC54852cS.A00(r2, p000X.HXY.A01(), p000X.C54572by.A03);
        r2 = r8.A02;
        r2.Ck4("image_format", "thumbnail");
        r3.Ck5(r2.Anh());
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x00be, code lost:
    
        return p000X.C2D2.A03(r3);
     */
    @Override // p000X.C44O
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ Object A05() throws IOException {
        int i;
        int i2;
        Bitmap bitmapLoadThumbnail;
        Uri uri;
        C2CD c2cd = this.A04;
        C78303kQ c78303kQ = c2cd.A09;
        if (c78303kQ != null) {
            i = c78303kQ.A03;
            i2 = c78303kQ.A02;
        } else {
            i = EditorInfoCompat.MEMORY_EFFICIENT_TEXT_LENGTH;
            i2 = EditorInfoCompat.MEMORY_EFFICIENT_TEXT_LENGTH;
        }
        Size size = new Size(i, i2);
        HU2 hu2 = this.A01;
        if (hu2.A01.booleanValue()) {
            if (hu2.A02.booleanValue()) {
                uri = c2cd.A05;
                if ("content".equals(uri.getScheme())) {
                }
                try {
                    String strA01 = C0CP.A01(hu2.A00, uri);
                    if (strA01 != null) {
                        String strA00 = C53W.A00(strA01);
                        boolean zStartsWith = strA00 != null ? strA00.startsWith("video/") : false;
                        File fileA0G = AnonymousClass001.A0G(strA01);
                        CancellationSignal cancellationSignal = this.A00;
                        bitmapLoadThumbnail = zStartsWith ? ThumbnailUtils.createVideoThumbnail(fileA0G, size, cancellationSignal) : ThumbnailUtils.createImageThumbnail(fileA0G, size, cancellationSignal);
                    }
                } catch (IllegalArgumentException unused) {
                }
                return null;
            }
            ContentResolver contentResolver = hu2.A00;
            uri = c2cd.A05;
            bitmapLoadThumbnail = contentResolver.loadThumbnail(uri, size, this.A00);
        } else {
            try {
                String strA012 = C0CP.A01(hu2.A00, c2cd.A05);
                if (strA012 != null) {
                    String strA002 = C53W.A00(strA012);
                    boolean zStartsWith2 = strA002 != null ? strA002.startsWith("video/") : false;
                    File fileA0G2 = AnonymousClass001.A0G(strA012);
                    CancellationSignal cancellationSignal2 = this.A00;
                    bitmapLoadThumbnail = zStartsWith2 ? ThumbnailUtils.createVideoThumbnail(fileA0G2, size, cancellationSignal2) : ThumbnailUtils.createImageThumbnail(fileA0G2, size, cancellationSignal2);
                }
            } catch (IllegalArgumentException unused2) {
            }
            bitmapLoadThumbnail = hu2.A00.loadThumbnail(c2cd.A05, size, this.A00);
        }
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
