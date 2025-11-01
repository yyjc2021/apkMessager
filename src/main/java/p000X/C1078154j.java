package p000X;

import android.content.ContentResolver;
import android.content.res.AssetFileDescriptor;
import android.graphics.BitmapFactory;
import android.media.ExifInterface;
import android.net.Uri;
import android.util.Pair;
import dalvik.annotation.optimization.NeverInline;
import java.io.File;
import java.io.FileDescriptor;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.Map;
import java.util.concurrent.Executor;

/* renamed from: X.54j, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C1078154j implements InterfaceC165327nm {
    public final ContentResolver A00;
    public final C2EG A01;
    public final Executor A02;

    @NeverInline
    public C1078154j(ContentResolver contentResolver, C2EG c2eg, Executor executor) {
        this.A02 = executor;
        this.A01 = c2eg;
        this.A00 = contentResolver;
    }

    @Override // p000X.InterfaceC165327nm
    public boolean ADa(C78303kQ c78303kQ) {
        return AbstractC1078754p.A00(c78303kQ, 512, 512);
    }

    @Override // p000X.InterfaceC88784By
    public void CjS(final InterfaceC877346o interfaceC877346o, final C4Hb c4Hb) {
        C46J c46j = (C46J) c4Hb;
        final InterfaceC90394Jt interfaceC90394Jt = c46j.A05;
        final C2CD c2cd = c46j.A07;
        c4Hb.CkD("local", "exif");
        C46w c46w = new C46w(interfaceC877346o, c4Hb, interfaceC90394Jt) { // from class: X.32a
            public static final String __redex_internal_original_name = "LocalExifThumbnailProducer$1";

            public static ExifInterface A00(FileDescriptor fileDescriptor) {
                return new ExifInterface(fileDescriptor);
            }

            @Override // p000X.C44O
            public /* bridge */ /* synthetic */ Object A05() throws IOException {
                ExifInterface exifInterfaceA00;
                int iA01;
                int i;
                Uri uri = c2cd.A05;
                C1078154j c1078154j = this;
                ContentResolver contentResolver = c1078154j.A00;
                String strA01 = C0CP.A01(contentResolver, uri);
                if (strA01 != null) {
                    try {
                        File fileA0G = AnonymousClass001.A0G(strA01);
                        if (fileA0G.exists() && fileA0G.canRead()) {
                            exifInterfaceA00 = new ExifInterface(strA01);
                        } else {
                            AssetFileDescriptor assetFileDescriptorOpenAssetFileDescriptor = null;
                            if (C0CP.A02(uri)) {
                                try {
                                    assetFileDescriptorOpenAssetFileDescriptor = contentResolver.openAssetFileDescriptor(uri, "r");
                                } catch (FileNotFoundException unused) {
                                }
                                if (assetFileDescriptorOpenAssetFileDescriptor != null) {
                                    exifInterfaceA00 = A00(assetFileDescriptorOpenAssetFileDescriptor.getFileDescriptor());
                                    assetFileDescriptorOpenAssetFileDescriptor.close();
                                    if (exifInterfaceA00 != null) {
                                    }
                                }
                            }
                        }
                        if (exifInterfaceA00.hasThumbnail()) {
                            byte[] thumbnail = exifInterfaceA00.getThumbnail();
                            C0CO.A02(thumbnail);
                            C54292bT c54292bTA01 = c1078154j.A01.A01(thumbnail);
                            C54342bY c54342bY = new C54342bY(c54292bTA01);
                            ByteBuffer byteBufferA03 = C2CG.A03();
                            BitmapFactory.Options options = new BitmapFactory.Options();
                            options.inJustDecodeBounds = true;
                            try {
                                options.inTempStorage = byteBufferA03.array();
                                Pair pairA09 = null;
                                if (C2CG.A00) {
                                    try {
                                        BitmapFactory.decodeStream(c54342bY, null, options);
                                    } catch (IllegalArgumentException unused2) {
                                    }
                                } else {
                                    BitmapFactory.decodeStream(c54342bY, null, options);
                                }
                                int i2 = options.outWidth;
                                if (i2 != -1 && (i = options.outHeight) != -1) {
                                    pairA09 = C18O.A09(Integer.valueOf(i2), i);
                                }
                                C2CG.A04(byteBufferA03);
                                String attribute = exifInterfaceA00.getAttribute(AbstractC36434HSp.A00(2));
                                C0CO.A02(attribute);
                                int iA00 = C93884aR.A00(Integer.parseInt(attribute));
                                int iA012 = -1;
                                if (pairA09 != null) {
                                    iA01 = AnonymousClass001.A01(pairA09.first);
                                    iA012 = AnonymousClass001.A01(pairA09.second);
                                } else {
                                    iA01 = -1;
                                }
                                C2D2 c2d2A03 = C2D2.A03(c54292bTA01);
                                try {
                                    C2CF c2cf = new C2CF(c2d2A03);
                                    C2D2.A04(c2d2A03);
                                    c2cf.A07 = C2E0.A07;
                                    c2cf.A02 = iA00;
                                    c2cf.A05 = iA01;
                                    c2cf.A01 = iA012;
                                    return c2cf;
                                } catch (Throwable th) {
                                    C2D2.A04(c2d2A03);
                                    throw th;
                                }
                            } catch (Throwable th2) {
                                C2CG.A04(byteBufferA03);
                                throw th2;
                            }
                        }
                    } catch (IOException unused3) {
                    } catch (StackOverflowError unused4) {
                        AbstractC17300kB.A00(C1078154j.class, "StackOverflowError in ExifInterface constructor");
                        return null;
                    }
                }
                return null;
            }

            @Override // p000X.C44O
            public /* bridge */ /* synthetic */ void A06(Object obj) {
                C2CF c2cf = (C2CF) obj;
                if (c2cf != null) {
                    c2cf.close();
                }
            }

            @Override // p000X.C46w
            public /* bridge */ /* synthetic */ Map A07(Object obj) {
                return C52792Wy.A00(AbstractC36434HSp.A00(297), Boolean.toString(AnonymousClass001.A1S(obj)));
            }
        };
        c4Hb.A5V(new C4QB(this, c46w, 0));
        this.A02.execute(c46w);
    }
}
