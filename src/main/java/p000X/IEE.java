package p000X;

import android.content.ContentResolver;
import android.database.Cursor;
import android.graphics.Rect;
import android.media.ExifInterface;
import android.net.Uri;
import android.provider.MediaStore;
import java.io.FileInputStream;
import java.io.IOException;

/* loaded from: classes8.dex */
public final class IEE extends AbstractC64512w6 implements InterfaceC165327nm {
    public ContentResolver A00;
    public static final String[] A03 = {"_id", "_data"};
    public static final String[] A04 = {"_data"};
    public static final Rect A02 = new Rect(0, 0, 512, 384);
    public static final Rect A01 = new Rect(0, 0, 96, 96);

    @Override // p000X.AbstractC64512w6
    public C2CF A00(C2CD c2cd) {
        C78303kQ c78303kQ;
        Cursor cursorA01;
        int i;
        int columnIndex;
        Uri uri = c2cd.A05;
        Uri uri2 = C0CP.A00;
        String string = uri.toString();
        if ((!string.startsWith(MediaStore.Images.Media.EXTERNAL_CONTENT_URI.toString()) && !string.startsWith(MediaStore.Images.Media.INTERNAL_CONTENT_URI.toString())) || (c78303kQ = c2cd.A09) == null || (cursorA01 = C09J.A01(this.A00, uri, null, null, A03, null, -1348685376)) == null) {
            return null;
        }
        try {
            if (cursorA01.moveToFirst()) {
                long j = cursorA01.getLong(cursorA01.getColumnIndex("_id"));
                Rect rect = A01;
                if (!AbstractC1078754p.A00(c78303kQ, rect.width(), rect.height())) {
                    Rect rect2 = A02;
                    i = AbstractC1078754p.A00(c78303kQ, rect2.width(), rect2.height()) ? 1 : 3;
                }
                C2CF c2cfA01 = null;
                Cursor cursorQueryMiniThumbnail = MediaStore.Images.Thumbnails.queryMiniThumbnail(this.A00, j, i, A04);
                if (cursorQueryMiniThumbnail != null) {
                    try {
                        if (cursorQueryMiniThumbnail.moveToFirst() && (columnIndex = cursorQueryMiniThumbnail.getColumnIndex("_data")) >= 0) {
                            String string2 = cursorQueryMiniThumbnail.getString(columnIndex);
                            C0CO.A02(string2);
                            if (AnonymousClass001.A0G(string2).exists()) {
                                c2cfA01 = A01(new FileInputStream(string2), string2 == null ? -1 : (int) AnonymousClass001.A0G(string2).length());
                            }
                        }
                        if (c2cfA01 != null) {
                            int columnIndex2 = cursorA01.getColumnIndex("_data");
                            if (columnIndex2 >= 0) {
                                String string3 = cursorA01.getString(columnIndex2);
                                int iA00 = 0;
                                if (string3 != null) {
                                    try {
                                        iA00 = C93884aR.A00(new ExifInterface(string3).getAttributeInt("Orientation", 1));
                                    } catch (IOException e) {
                                        Object[] objArr = {string3};
                                        InterfaceC17310kC interfaceC17310kC = AbstractC17300kB.A00;
                                        if (interfaceC17310kC.BYv(6)) {
                                            interfaceC17310kC.mo2e(IEE.class.getSimpleName(), String.format(null, "Unable to retrieve thumbnail rotation for %s", objArr), e);
                                        }
                                    }
                                }
                                c2cfA01.A02 = iA00;
                            }
                            return c2cfA01;
                        }
                    } finally {
                        cursorQueryMiniThumbnail.close();
                    }
                }
            }
            return null;
        } finally {
            cursorA01.close();
        }
    }

    @Override // p000X.AbstractC64512w6
    public String A02() {
        return AbstractC93724aA.A00(760);
    }

    @Override // p000X.InterfaceC165327nm
    public boolean ADa(C78303kQ c78303kQ) {
        Rect rect = A02;
        return AbstractC1078754p.A00(c78303kQ, rect.width(), rect.height());
    }
}
