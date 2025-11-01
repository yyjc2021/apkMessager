package p000X;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.net.Uri;
import com.facebook.proxygen.TraceFieldType;
import java.util.ArrayList;
import kotlin.enums.EnumEntries;

/* renamed from: X.OkN, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C51117OkN {
    public static final ArrayList A00(SQLiteDatabase sQLiteDatabase, String str, String[] strArr, int i) {
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        Cursor cursorQuery = sQLiteDatabase.query("saved_videos", null, str, strArr, null, null, null, i == -1 ? null : String.valueOf(i));
        C24750yX.A0C(cursorQuery);
        try {
            if (cursorQuery.moveToFirst()) {
                int count = i == -1 ? cursorQuery.getCount() : Math.min(i, cursorQuery.getCount());
                for (int i2 = 0; i2 < count; i2++) {
                    EnumEntries enumEntries = EnumC52194Pfb.A01;
                    EnumEntries enumEntries2 = Pf8.A01;
                    String strA0T = AbstractC44811L6q.A0T(cursorQuery, TraceFieldType.VideoId);
                    C24750yX.A0C(strA0T);
                    String strA0T2 = AbstractC44811L6q.A0T(cursorQuery, "video_url");
                    Uri uri = null;
                    Uri uri2 = (strA0T2 == null || strA0T2.length() == 0) ? null : Uri.parse(strA0T2);
                    String strA0T3 = AbstractC44811L6q.A0T(cursorQuery, "audio_url");
                    if (strA0T3 != null && strA0T3.length() != 0) {
                        uri = Uri.parse(strA0T3);
                    }
                    long j = cursorQuery.getLong(cursorQuery.getColumnIndex("video_size"));
                    long j2 = cursorQuery.getLong(cursorQuery.getColumnIndex("audio_size"));
                    long j3 = cursorQuery.getLong(cursorQuery.getColumnIndex("video_downloaded_size"));
                    long j4 = cursorQuery.getLong(cursorQuery.getColumnIndex("audio_downloaded_size"));
                    EnumC52194Pfb enumC52194Pfb = (EnumC52194Pfb) AbstractC93744aC.A0h(EnumC52194Pfb.A00, cursorQuery.getInt(cursorQuery.getColumnIndex("download_status")));
                    if (enumC52194Pfb == null) {
                        throw AnonymousClass001.A0L("Invalid DownloadStatus value");
                    }
                    String strA0T4 = AbstractC44811L6q.A0T(cursorQuery, "video_file");
                    String strA0T5 = AbstractC44811L6q.A0T(cursorQuery, "audio_file");
                    long j5 = cursorQuery.getLong(cursorQuery.getColumnIndex("last_check_time"));
                    long j6 = cursorQuery.getLong(cursorQuery.getColumnIndex("last_update_time"));
                    long j7 = cursorQuery.getLong(cursorQuery.getColumnIndex("offline_lifespan"));
                    Pf8 pf8 = (Pf8) AbstractC93744aC.A0h(Pf8.A00, cursorQuery.getInt(cursorQuery.getColumnIndex("owner")));
                    if (pf8 == null) {
                        throw AnonymousClass001.A0L("Invalid videoOwner value");
                    }
                    arrayListA0t.add(new QL0(uri2, uri, enumC52194Pfb, pf8, strA0T, strA0T4, strA0T5, j, j2, j3, j4, j5, j6, j7, false));
                    if (!cursorQuery.moveToNext()) {
                        break;
                    }
                }
            }
            return arrayListA0t;
        } finally {
            if (!cursorQuery.isClosed()) {
                cursorQuery.close();
            }
        }
    }

    public final QL0 A01(SQLiteDatabase sQLiteDatabase, EnumC52194Pfb enumC52194Pfb, String str, long j) {
        ArrayList arrayListA00 = A00(sQLiteDatabase, C51107OkD.A02, new String[]{str}, 1);
        if (!arrayListA00.isEmpty()) {
            if (arrayListA00.size() != 1) {
                throw C18N.A0k();
            }
            QL0 ql0 = (QL0) arrayListA00.get(0);
            if (ql0 != null) {
                EnumEntries enumEntries = EnumC52194Pfb.A01;
                EnumEntries enumEntries2 = Pf8.A01;
                String str2 = ql0.A0D;
                Uri uri = ql0.A08;
                Uri uri2 = ql0.A07;
                long j2 = ql0.A06;
                long j3 = ql0.A01;
                long j4 = ql0.A05;
                long j5 = ql0.A00;
                String str3 = ql0.A0C;
                String str4 = ql0.A0B;
                EnumC52194Pfb enumC52194Pfb2 = ql0.A09;
                long j6 = ql0.A02;
                long j7 = ql0.A03;
                long j8 = ql0.A04;
                Pf8 pf8 = ql0.A0A;
                boolean z = ql0.A0E;
                AbstractC53218Q7r abstractC53218Q7r = AbstractC53218Q7r.$redex_init_class;
                if (enumC52194Pfb.ordinal() == 3 ? enumC52194Pfb2 == EnumC52194Pfb.A04 : !(enumC52194Pfb2 == EnumC52194Pfb.A07 || enumC52194Pfb2 == EnumC52194Pfb.A05)) {
                    C18960nH.A0K(C51107OkD.A03, "Invalid status update for video %s from %s to %s", new Throwable(), str, String.valueOf(enumC52194Pfb2), enumC52194Pfb.toString());
                } else {
                    enumC52194Pfb2 = enumC52194Pfb;
                    j7 = j;
                    QL0 ql02 = new QL0(uri, uri2, enumC52194Pfb, pf8, str2, str3, str4, j2, j3, j4, j5, j6, j, j8, z);
                    String str5 = ql02.A0D;
                    if (str5 == null || str5.length() == 0) {
                        throw AnonymousClass001.A0L("Video id cannot be empty or null");
                    }
                    if (ql02.A08 == null) {
                        throw AnonymousClass001.A0L("Video URL cannot be empty.");
                    }
                    long j9 = ql02.A05;
                    long j10 = ql02.A06;
                    if (j9 > j10) {
                        throw AnonymousClass001.A0L(AbstractC10760Rg.A0j("Invalid stream sizes. Video size: ", " Downloaded: ", j10, j9));
                    }
                    ContentValues contentValues = new ContentValues();
                    AbstractC93744aC.A15(contentValues, "video_size", j10);
                    AbstractC93744aC.A15(contentValues, "audio_size", ql02.A01);
                    AbstractC93744aC.A15(contentValues, "audio_downloaded_size", ql02.A00);
                    AbstractC93744aC.A15(contentValues, "video_downloaded_size", j9);
                    EnumC52194Pfb enumC52194Pfb3 = ql02.A09;
                    C24750yX.A0F(enumC52194Pfb3);
                    contentValues.put("download_status", Integer.valueOf(enumC52194Pfb3.value));
                    AbstractC93744aC.A15(contentValues, "last_check_time", ql02.A02);
                    AbstractC93744aC.A15(contentValues, "last_update_time", ql02.A03);
                    AbstractC93744aC.A15(contentValues, "offline_lifespan", ql02.A04);
                    sQLiteDatabase.update("saved_videos", contentValues, AbstractC10760Rg.A0Z(TraceFieldType.VideoId, "= ?"), new String[]{str5});
                }
                return new QL0(uri, uri2, enumC52194Pfb2, pf8, str2, str3, str4, j2, j3, j4, j5, j6, j7, j8, z);
            }
        }
        throw AnonymousClass001.A0O();
    }
}
