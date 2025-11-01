package p000X;

import android.graphics.BitmapFactory;
import android.media.ExifInterface;
import android.net.Uri;
import java.io.File;
import java.io.IOException;
import java.net.URL;

/* renamed from: X.RAk */
/* loaded from: classes10.dex */
public final class C54549RAk implements InterfaceC56077RvR {
    @Override // p000X.InterfaceC56077RvR
    public C53733QZw AT2(Uri uri) throws IOException {
        int i;
        String attribute;
        String attribute2;
        C24750yX.A0G(uri, 0);
        AbstractC53794QbQ.A01("ImageMetadataExtractor.extract");
        String path = uri.getPath();
        if (path == null) {
            AbstractC53794QbQ.A00();
            throw AnonymousClass001.A0H("uri.getPath() is null");
        }
        File fileA0G = AnonymousClass001.A0G(path);
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inJustDecodeBounds = true;
        BitmapFactory.decodeFile(fileA0G.getPath(), options);
        int i2 = options.outHeight;
        int i3 = options.outWidth;
        try {
            i = 0;
            int attributeInt = new ExifInterface(AbstractC50863Ofy.A0s(fileA0G)).getAttributeInt("Orientation", 0);
            if (attributeInt == 3) {
                i = 180;
            } else if (attributeInt == 6) {
                i = 90;
            } else if (attributeInt == 8) {
                i = 270;
            }
        } catch (IOException | RuntimeException unused) {
            i = 0;
        }
        try {
            attribute = new ExifInterface(AbstractC50863Ofy.A0s(fileA0G)).getAttribute("Copyright");
        } catch (IOException | RuntimeException e) {
            C18960nH.A0H("ImageMetadataExtractor", AbstractC10760Rg.A1C("Failed to fetch ExifInterface.TAG_COPYRIGHT: ", e), e);
            attribute = null;
        }
        try {
            attribute2 = new ExifInterface(AbstractC50863Ofy.A0s(fileA0G)).getAttribute("Model");
        } catch (IOException | RuntimeException e2) {
            C18960nH.A0N("ImageMetadataExtractor", "Failed to fetch ExifInterface.TAG_MODEL: %s", e2.getMessage(), e2);
            attribute2 = null;
        }
        C53733QZw c53733QZw = new C53733QZw(null, attribute, attribute2, null, null, null, null, null, null, null, "PHOTO", null, C18170lm.A00, i3, i2, i, 3, 1, -1, -1L, -1L, fileA0G.length(), false);
        AbstractC53794QbQ.A00();
        return c53733QZw;
    }

    @Override // p000X.InterfaceC56077RvR
    public C53733QZw AT3(URL url) {
        throw AnonymousClass001.A0L("do not call extractMediaMetadata on url for image");
    }
}
