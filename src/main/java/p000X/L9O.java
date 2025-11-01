package p000X;

import android.content.ContentResolver;
import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.os.ParcelFileDescriptor;
import android.provider.DocumentsContract;
import android.provider.MediaStore;
import com.google.common.base.Preconditions;
import com.google.common.base.Splitter;
import com.google.common.collect.RegularImmutableSet;
import com.google.common.p123io.FileWriteMode;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.net.URL;

@Deprecated
/* loaded from: classes9.dex */
public final class L9O {
    public final ContentResolver A00;
    public final Context A01;
    public final C1CI A02;
    public final L9S A03;

    public L9O() {
        Context contextA0H = C18P.A0H();
        ContentResolver contentResolver = (ContentResolver) C28231Dh.A01(C18P.A0H(), 131205);
        L9S l9s = (L9S) C272118f.A01(131280);
        C1CI c1ci = (C1CI) C272118f.A01(16424);
        this.A01 = contextA0H;
        this.A00 = contentResolver;
        this.A03 = l9s;
        this.A02 = c1ci;
    }

    private File A00(Uri uri, String str, String[] strArr) {
        Cursor cursorA01 = C09J.A01(this.A00, uri, str, null, new String[]{"_data"}, strArr, 52758996);
        if (cursorA01 == null) {
            return null;
        }
        try {
            int columnIndex = cursorA01.getColumnIndex("_data");
            if (columnIndex < 0 || !cursorA01.moveToNext()) {
                return null;
            }
            String string = cursorA01.getString(columnIndex);
            if (string == null) {
                return null;
            }
            File fileA0G = AnonymousClass001.A0G(string);
            if (!string.startsWith("http")) {
                if (fileA0G.exists()) {
                    return fileA0G;
                }
            }
            return null;
        } finally {
            cursorA01.close();
        }
    }

    public long A01(Uri uri) {
        this.A02.A00();
        try {
            File fileA03 = A03(uri);
            if (fileA03 != null) {
                return fileA03.length();
            }
            ParcelFileDescriptor parcelFileDescriptorOpenFileDescriptor = this.A00.openFileDescriptor(uri, "r");
            if (parcelFileDescriptorOpenFileDescriptor == null) {
                return 0L;
            }
            try {
                return parcelFileDescriptorOpenFileDescriptor.getStatSize();
            } finally {
                parcelFileDescriptorOpenFileDescriptor.close();
            }
        } catch (IOException e) {
            AbstractC19000nL.A05("BackingFileResolver", e, AnonymousClass001.A0Z(uri, "Failed to get size of URI: ", AnonymousClass001.A0k()));
            return 0L;
        }
    }

    public L9Q A02(Uri uri, Integer num) {
        File fileA03 = A03(uri);
        if (fileA03 != null) {
            return new L9Q(fileA03, false);
        }
        File fileA08 = this.A03.A08(num, AbstractC36434HSp.A00(99), ".tmp");
        if (fileA08 == null) {
            throw AnonymousClass001.A0H("Failed to create temp file");
        }
        RegularImmutableSet regularImmutableSet = RegularImmutableSet.A05;
        C101574oZ c101574oZ = new C101574oZ(C101574oZ.A03);
        try {
            String scheme = uri.getScheme();
            InputStream inputStreamOpenInputStream = (scheme == null || !scheme.equals("https")) ? this.A00.openInputStream(uri) : new URL(uri.toString()).openStream();
            c101574oZ.A00(inputStreamOpenInputStream);
            FileOutputStream fileOutputStream = new FileOutputStream(fileA08, regularImmutableSet.contains(FileWriteMode.A01));
            c101574oZ.A00(fileOutputStream);
            AbstractC112445Ot.A00(inputStreamOpenInputStream, fileOutputStream);
            c101574oZ.close();
            return new L9Q(fileA08, true);
        } finally {
        }
    }

    public File A03(Uri uri) {
        this.A02.A00();
        if (uri != null) {
            if (AnonymousClass001.A1Q(uri, "file")) {
                return AnonymousClass001.A0G(uri.getPath());
            }
            if (DocumentsContract.isDocumentUri(this.A01, uri)) {
                String documentId = DocumentsContract.getDocumentId(uri);
                Splitter splitterM409on = Splitter.m409on(":");
                Splitter splitter = new Splitter(splitterM409on.strategy, false, splitterM409on.trimmer, 2);
                if (documentId == null) {
                    Preconditions.checkNotNull(documentId);
                    throw C0RU.createAndThrow();
                }
                String[] strArr = (String[]) AbstractC53412Zr.A0E(new Splitter.C04045(splitter, documentId));
                if (strArr.length == 2) {
                    String[] strArr2 = {strArr[1]};
                    File fileA00 = A00(MediaStore.Images.Media.EXTERNAL_CONTENT_URI, "_id=?", strArr2);
                    return fileA00 == null ? A00(MediaStore.Images.Media.INTERNAL_CONTENT_URI, "_id=?", strArr2) : fileA00;
                }
            } else if ("media".equals(uri.getAuthority())) {
                return A00(uri, null, null);
            }
        }
        return null;
    }
}
