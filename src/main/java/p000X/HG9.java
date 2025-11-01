package p000X;

import android.content.ContentResolver;
import android.database.Cursor;
import android.net.Uri;
import android.os.Build;
import android.provider.MediaStore;
import com.google.common.collect.ImmutableList;
import java.io.File;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.concurrent.Callable;

/* loaded from: classes7.dex */
public final class HG9 implements Callable {
    public final /* synthetic */ J6T A00;

    public HG9(J6T j6t) {
        this.A00 = j6t;
    }

    @Override // java.util.concurrent.Callable
    public /* bridge */ /* synthetic */ Object call() {
        String name;
        GDY gdy;
        J6T j6t = this.A00;
        ContentResolver contentResolver = (ContentResolver) C273418w.A0D(j6t.A02);
        Uri contentUri = MediaStore.Files.getContentUri("external");
        int i = Build.VERSION.SDK_INT;
        Cursor cursorA01 = C09J.A01(contentResolver, contentUri, j6t.A06.BCs(), "date_modified DESC, date_added DESC ", i >= 29 ? new String[]{"parent", "_data", "date_added", "bucket_id"} : new String[]{"parent", "_data", "date_added"}, null, -107657655);
        try {
            if (cursorA01 == null) {
                return C18N.A0c();
            }
            LinkedHashMap linkedHashMap = new LinkedHashMap(cursorA01.getCount());
            int columnIndexOrThrow = cursorA01.getColumnIndexOrThrow("parent");
            int columnIndexOrThrow2 = cursorA01.getColumnIndexOrThrow("_data");
            if (i >= 29) {
                columnIndexOrThrow = cursorA01.getColumnIndexOrThrow("bucket_id");
            }
            Uri uriA00 = Uri.EMPTY;
            while (cursorA01.moveToNext()) {
                String string = cursorA01.getString(columnIndexOrThrow2);
                int i2 = cursorA01.getInt(columnIndexOrThrow);
                if (string != null) {
                    File fileA0G = AnonymousClass001.A0G(string);
                    File parentFile = fileA0G.getParentFile();
                    if (parentFile == null || (name = parentFile.getName()) == null) {
                        name = "";
                    }
                    GDY gdy2 = (GDY) linkedHashMap.get(name);
                    if (gdy2 == null) {
                        HashSet hashSetA0x = AnonymousClass001.A0x();
                        ImmutableList.m410of();
                        Uri uriFromFile = Uri.fromFile(fileA0G);
                        HashSet hashSetA0m = ECJ.A0m(uriFromFile, "albumThumbnail", hashSetA0x, hashSetA0x);
                        ImmutableList immutableListM411of = ImmutableList.m411of((Object) Integer.valueOf(i2));
                        C2N6.A07(immutableListM411of, "parentFolderIndices");
                        gdy = new GDY(uriFromFile, immutableListM411of, name, hashSetA0m, 1);
                    } else {
                        ImmutableList.Builder builder = ImmutableList.builder();
                        builder.addAll(gdy2.A02);
                        builder.add((Object) Integer.valueOf(i2));
                        String str = gdy2.A03;
                        int i3 = gdy2.A00;
                        Uri uri = gdy2.A01;
                        HashSet hashSetA0y = C18N.A0y(gdy2.A04);
                        int i4 = i3 + 1;
                        ImmutableList immutableListBuild = builder.build();
                        C2N6.A07(immutableListBuild, "parentFolderIndices");
                        gdy = new GDY(uri, immutableListBuild, str, hashSetA0y, i4);
                    }
                    if (uriA00 == Uri.EMPTY) {
                        uriA00 = gdy.A00();
                    }
                    linkedHashMap.put(name, gdy);
                }
            }
            ImmutableList.Builder builder2 = ImmutableList.builder();
            HashSet hashSetA0x2 = AnonymousClass001.A0x();
            ImmutableList immutableListM410of = ImmutableList.m410of();
            String str2 = j6t.A08;
            C2N6.A07(str2, "albumName");
            builder2.add((Object) new GDY(uriA00, immutableListM410of, str2, ECJ.A0m(uriA00, "albumThumbnail", hashSetA0x2, hashSetA0x2), cursorA01.getCount()));
            ImmutableList immutableListA0k = ECI.A0k(builder2, linkedHashMap.values());
            cursorA01.close();
            return immutableListA0k;
        } finally {
        }
    }
}
