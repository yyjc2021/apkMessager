package p000X;

import android.content.ContentResolver;
import android.database.Cursor;
import android.net.Uri;
import android.os.Build;
import android.provider.MediaStore;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.stringformat.StringFormatUtil;
import com.facebook.ipc.media.data.MimeType;
import com.facebook.messaging.media.folder.Folder;
import com.facebook.messaging.media.folder.LoadFolderParams;
import com.google.common.collect.ImmutableList;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* renamed from: X.Fe1 */
/* loaded from: classes7.dex */
public final class C32887Fe1 {
    public C1Ae A00;
    public C273418w A01;
    public C273418w A02;

    /* JADX WARN: Multi-variable type inference failed */
    public final ImmutableList A00(FbUserSession fbUserSession, LoadFolderParams loadFolderParams) {
        Object[] objArr;
        String str;
        Folder folder;
        Collection collectionValues;
        Object[] objArr2;
        String str2;
        Folder folder2;
        String strLocaleSafe;
        String[] strArr;
        String strLocaleSafe2;
        String[] strArr2;
        boolean zA0Q = C24750yX.A0Q(0, fbUserSession, loadFolderParams);
        try {
            if (Build.VERSION.SDK_INT >= 29) {
                FXB fxb = (FXB) C273418w.A0D(this.A02);
                C02M.A05("getGalleryFoldersApi29", 1428036639);
                C06A c06aA0E = ECF.A0E(0);
                ContentResolver contentResolver = (ContentResolver) C273418w.A0D(fxb.A02);
                Uri uri = MediaStore.Images.Media.EXTERNAL_CONTENT_URI;
                C24750yX.A0D(uri);
                String[] strArr3 = {"bucket_display_name", "bucket_id", "date_modified", "_id", "mime_type"};
                if (loadFolderParams.A00) {
                    strLocaleSafe = StringFormatUtil.formatStrLocaleSafe("%s !=?", "mime_type", "bucket_id");
                    strArr = new String[]{MimeType.A03.toString()};
                } else {
                    strLocaleSafe = null;
                    strArr = null;
                }
                String strLocaleSafe3 = StringFormatUtil.formatStrLocaleSafe("%s DESC", "date_modified");
                C24750yX.A0C(strLocaleSafe3);
                Cursor cursorA01 = C09J.A01(contentResolver, uri, strLocaleSafe, strLocaleSafe3, strArr3, strArr, 681652133);
                if (cursorA01 != null) {
                    while (cursorA01.moveToNext()) {
                        String string = cursorA01.getString(cursorA01.getColumnIndex("bucket_id"));
                        if (string != null) {
                            long j = cursorA01.getLong(cursorA01.getColumnIndex("date_modified"));
                            Folder folder3 = (Folder) c06aA0E.get(string);
                            if (folder3 == null) {
                                String string2 = cursorA01.getString(cursorA01.getColumnIndex("bucket_display_name"));
                                Uri uriA04 = null;
                                try {
                                    uriA04 = C0C4.A04(ECJ.A0g(cursorA01, uri, cursorA01.getColumnIndex("_id")));
                                } catch (SecurityException | UnsupportedOperationException unused) {
                                }
                                if (string2 != null && uriA04 != null) {
                                    c06aA0E.put(string, new Folder(uriA04, string2, string, zA0Q ? 1 : 0, j));
                                }
                            } else {
                                folder3.A00++;
                            }
                        }
                    }
                    cursorA01.close();
                }
                if (!loadFolderParams.A01) {
                    C06A c06aA0E2 = ECF.A0E(0);
                    ContentResolver contentResolver2 = (ContentResolver) C273418w.A0D(fxb.A02);
                    Uri uri2 = MediaStore.Video.Media.EXTERNAL_CONTENT_URI;
                    C24750yX.A0D(uri2);
                    String[] strArr4 = {"bucket_display_name", "bucket_id", "date_modified", "_data", "mime_type"};
                    if (loadFolderParams.A00) {
                        strLocaleSafe2 = StringFormatUtil.formatStrLocaleSafe("%s !=?", "mime_type", "bucket_id");
                        strArr2 = new String[]{MimeType.A03.toString()};
                    } else {
                        strLocaleSafe2 = null;
                        strArr2 = null;
                    }
                    String strLocaleSafe4 = StringFormatUtil.formatStrLocaleSafe("%s DESC", "date_modified");
                    C24750yX.A0C(strLocaleSafe4);
                    Cursor cursorA012 = C09J.A01(contentResolver2, uri2, strLocaleSafe2, strLocaleSafe4, strArr4, strArr2, 681652133);
                    if (cursorA012 != null) {
                        while (cursorA012.moveToNext()) {
                            String string3 = cursorA012.getString(cursorA012.getColumnIndex("bucket_id"));
                            if (string3 != null) {
                                long j2 = cursorA012.getLong(cursorA012.getColumnIndex("date_modified"));
                                Folder folder4 = (Folder) c06aA0E2.get(string3);
                                if (folder4 == null) {
                                    String string4 = cursorA012.getString(cursorA012.getColumnIndex("bucket_display_name"));
                                    String string5 = cursorA012.getString(cursorA012.getColumnIndex("_data"));
                                    Uri uriFromFile = string5 != null ? Uri.fromFile(AnonymousClass001.A0G(string5)) : null;
                                    if (string4 != null && uriFromFile != null) {
                                        c06aA0E2.put(string3, new Folder(uriFromFile, string4, string3, zA0Q ? 1 : 0, j2));
                                    }
                                } else {
                                    folder4.A00++;
                                }
                            }
                        }
                        cursorA012.close();
                    }
                    Iterator it = c06aA0E2.entrySet().iterator();
                    while (it.hasNext()) {
                        Map.Entry entryA13 = AnonymousClass001.A13(it);
                        Object key = entryA13.getKey();
                        Folder folder5 = (Folder) entryA13.getValue();
                        Folder folder6 = (Folder) c06aA0E.get(key);
                        if (folder6 != null) {
                            int i = folder6.A00 + folder5.A00;
                            long j3 = folder5.A01;
                            long j4 = folder6.A01;
                            if (j3 > j4) {
                                c06aA0E.put(key, new Folder(folder5.A02, folder5.A03, folder5.A04, i, j3));
                            } else {
                                folder5 = new Folder(folder6.A02, folder6.A03, folder6.A04, i, j4);
                            }
                        }
                        c06aA0E.put(key, folder5);
                    }
                }
                C02M.A00(-1624540611);
                collectionValues = c06aA0E.values();
            } else {
                FZF fzf = (FZF) C273418w.A0D(this.A01);
                C02M.A05("getGalleryFoldersApi16", 369069389);
                ContentResolver contentResolver3 = (ContentResolver) C273418w.A0D(fzf.A02);
                Uri uri3 = MediaStore.Images.Media.EXTERNAL_CONTENT_URI;
                C24750yX.A0D(uri3);
                String[] strArr5 = {"bucket_display_name", "bucket_id", "date_modified", "_id", "mime_type", "COUNT(bucket_id)"};
                if (loadFolderParams.A00) {
                    objArr = new Object[]{"mime_type", "bucket_id"};
                    str = "%s !=?) GROUP BY (%s";
                } else {
                    objArr = new Object[]{"bucket_id"};
                    str = "1) GROUP BY (%s";
                }
                String strLocaleSafe5 = StringFormatUtil.formatStrLocaleSafe(str, objArr);
                C24750yX.A0C(strLocaleSafe5);
                String[] strArr6 = loadFolderParams.A00 ? new String[]{MimeType.A03.toString()} : null;
                String strLocaleSafe6 = StringFormatUtil.formatStrLocaleSafe("MAX(%s) DESC", "date_modified");
                C24750yX.A0C(strLocaleSafe6);
                Cursor cursorA013 = C09J.A01(contentResolver3, uri3, strLocaleSafe5, strLocaleSafe6, strArr5, strArr6, -1359064231);
                if (cursorA013 != null) {
                    int columnIndex = cursorA013.getColumnIndex("bucket_id");
                    while (cursorA013.moveToNext()) {
                        String string6 = cursorA013.getString(columnIndex);
                        if (string6 != null) {
                            HashMap map = fzf.A03;
                            if (map.containsKey(string6)) {
                                Folder folder7 = (Folder) map.get(string6);
                                long j5 = cursorA013.getLong(cursorA013.getColumnIndex("date_modified"));
                                Uri uriA042 = null;
                                try {
                                    uriA042 = C0C4.A04(ECJ.A0g(cursorA013, uri3, cursorA013.getColumnIndex("_id")));
                                } catch (SecurityException | UnsupportedOperationException unused2) {
                                }
                                if (folder7 != null && uriA042 != null) {
                                    long j6 = folder7.A01;
                                    if (j5 > j6) {
                                        map.put(string6, new Folder(uriA042, folder7.A03, folder7.A04, folder7.A00, j6));
                                    }
                                }
                                Folder folder8 = (Folder) map.get(string6);
                                if (folder8 != null) {
                                    folder = new Folder(folder8.A02, folder8.A03, folder8.A04, folder8.A00 + cursorA013.getInt(cursorA013.getColumnIndex("COUNT(bucket_id)")), folder8.A01);
                                    map.put(string6, folder);
                                }
                            } else {
                                int columnIndex2 = cursorA013.getColumnIndex("bucket_display_name");
                                long j7 = cursorA013.getLong(cursorA013.getColumnIndex("date_modified"));
                                String string7 = cursorA013.getString(columnIndex2);
                                Uri uriA043 = null;
                                try {
                                    uriA043 = C0C4.A04(ECJ.A0g(cursorA013, uri3, cursorA013.getColumnIndex("_id")));
                                } catch (SecurityException | UnsupportedOperationException unused3) {
                                }
                                if (string7 != null && uriA043 != null) {
                                    folder = new Folder(uriA043, string7, string6, cursorA013.getInt(cursorA013.getColumnIndex("COUNT(bucket_id)")), j7);
                                    map.put(string6, folder);
                                }
                            }
                        }
                    }
                    cursorA013.close();
                }
                if (!loadFolderParams.A01) {
                    ContentResolver contentResolver4 = (ContentResolver) C273418w.A0D(fzf.A02);
                    Uri uri4 = MediaStore.Video.Media.EXTERNAL_CONTENT_URI;
                    C24750yX.A0D(uri4);
                    String[] strArr7 = {"bucket_display_name", "bucket_id", "date_modified", "_data", "mime_type", "COUNT(bucket_id)"};
                    if (loadFolderParams.A00) {
                        objArr2 = new Object[]{"mime_type", "bucket_id"};
                        str2 = "%s !=?) GROUP BY (%s";
                    } else {
                        objArr2 = new Object[]{"bucket_id"};
                        str2 = "1) GROUP BY (%s";
                    }
                    String strLocaleSafe7 = StringFormatUtil.formatStrLocaleSafe(str2, objArr2);
                    C24750yX.A0C(strLocaleSafe7);
                    String[] strArr8 = loadFolderParams.A00 ? new String[]{MimeType.A03.toString()} : null;
                    String strLocaleSafe8 = StringFormatUtil.formatStrLocaleSafe("MAX(%s) DESC", "date_modified");
                    C24750yX.A0C(strLocaleSafe8);
                    Cursor cursorA014 = C09J.A01(contentResolver4, uri4, strLocaleSafe7, strLocaleSafe8, strArr7, strArr8, -1359064231);
                    if (cursorA014 != null) {
                        int columnIndex3 = cursorA014.getColumnIndex("bucket_id");
                        while (cursorA014.moveToNext()) {
                            String string8 = cursorA014.getString(columnIndex3);
                            if (string8 != null) {
                                HashMap map2 = fzf.A03;
                                if (map2.containsKey(string8)) {
                                    Folder folder9 = (Folder) map2.get(string8);
                                    long j8 = cursorA014.getLong(cursorA014.getColumnIndex("date_modified"));
                                    String string9 = cursorA014.getString(cursorA014.getColumnIndex("_data"));
                                    Uri uriFromFile2 = string9 != null ? Uri.fromFile(AnonymousClass001.A0G(string9)) : null;
                                    if (folder9 != null && uriFromFile2 != null) {
                                        long j9 = folder9.A01;
                                        if (j8 > j9) {
                                            map2.put(string8, new Folder(uriFromFile2, folder9.A03, folder9.A04, folder9.A00, j9));
                                        }
                                    }
                                    Folder folder10 = (Folder) map2.get(string8);
                                    if (folder10 != null) {
                                        folder2 = new Folder(folder10.A02, folder10.A03, folder10.A04, folder10.A00 + cursorA014.getInt(cursorA014.getColumnIndex("COUNT(bucket_id)")), folder10.A01);
                                        map2.put(string8, folder2);
                                    }
                                } else {
                                    int columnIndex4 = cursorA014.getColumnIndex("bucket_display_name");
                                    long j10 = cursorA014.getLong(cursorA014.getColumnIndex("date_modified"));
                                    String string10 = cursorA014.getString(columnIndex4);
                                    String string11 = cursorA014.getString(cursorA014.getColumnIndex("_data"));
                                    Uri uriFromFile3 = string11 != null ? Uri.fromFile(AnonymousClass001.A0G(string11)) : null;
                                    if (string10 != null && uriFromFile3 != null) {
                                        folder2 = new Folder(uriFromFile3, string10, string8, cursorA014.getInt(cursorA014.getColumnIndex("COUNT(bucket_id)")), j10);
                                        map2.put(string8, folder2);
                                    }
                                }
                            }
                        }
                        cursorA014.close();
                    }
                }
                C02M.A00(-444914599);
                collectionValues = fzf.A03.values();
            }
            ArrayList arrayListA0v = AnonymousClass001.A0v(collectionValues);
            Collections.sort(arrayListA0v, new C36124HFo());
            return C18N.A0d(arrayListA0v);
        } catch (Throwable th) {
            close();
            throw th;
        }
    }
}
