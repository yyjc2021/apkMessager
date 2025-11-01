package p000X;

import android.content.ContentValues;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;
import android.net.Uri;
import com.facebook.xapp.messaging.threadview.theme.custom.model.ThreadThemeInfo;
import com.facebook.xapp.messaging.threadview.theme.custom.model.ThreadThemeReactionAssetInfo;
import com.google.common.collect.ImmutableList;

/* renamed from: X.3M3 */
/* loaded from: classes2.dex */
public final class C3M3 {
    public final C0M4 A00 = C271918d.A00(100692);

    public static String A00(C0M4 c0m4, ImmutableList.Builder builder) {
        return ((GDs) c0m4.get()).A03(builder.build());
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void A01(SQLiteDatabase sQLiteDatabase, C3M3 c3m3, ThreadThemeInfo threadThemeInfo) throws SQLException {
        ContentValues contentValues = new ContentValues();
        contentValues.put("id", Long.valueOf(threadThemeInfo.A0T));
        contentValues.put(AbstractC93724aA.A00(1425), Long.valueOf(threadThemeInfo.A0S));
        contentValues.put(AbstractC93724aA.A00(955), threadThemeInfo.AZN());
        Uri uri = threadThemeInfo.A0W;
        if (uri != null) {
            contentValues.put(AbstractC93724aA.A00(1272), uri.toString());
        }
        Uri uri2 = threadThemeInfo.A0Z;
        if (uri2 != null) {
            contentValues.put(AbstractC93724aA.A00(1602), uri2.toString());
        }
        Uri uri3 = threadThemeInfo.A0X;
        if (uri3 != null) {
            contentValues.put(AbstractC93724aA.A00(1273), uri3.toString());
        }
        ImmutableList immutableList = threadThemeInfo.A0e;
        if (!immutableList.isEmpty()) {
            ImmutableList.Builder builder = ImmutableList.builder();
            ImmutableList.Builder builder2 = ImmutableList.builder();
            ImmutableList.Builder builder3 = ImmutableList.builder();
            ImmutableList.Builder builder4 = ImmutableList.builder();
            ImmutableList.Builder builder5 = ImmutableList.builder();
            int size = immutableList.size();
            for (int i = 0; i < size; i++) {
                ThreadThemeReactionAssetInfo threadThemeReactionAssetInfo = (ThreadThemeReactionAssetInfo) immutableList.get(i);
                String string = "";
                String str = AbstractC29281Ij.A0A(threadThemeReactionAssetInfo.A03) ? "" : threadThemeReactionAssetInfo.A03;
                String str2 = AbstractC29281Ij.A0A(threadThemeReactionAssetInfo.A04) ? "" : threadThemeReactionAssetInfo.A04;
                String string2 = threadThemeReactionAssetInfo.A00 == null ? "" : threadThemeReactionAssetInfo.A00.toString();
                String string3 = threadThemeReactionAssetInfo.A02 == null ? "" : threadThemeReactionAssetInfo.A02.toString();
                if (threadThemeReactionAssetInfo.A01 != null) {
                    string = threadThemeReactionAssetInfo.A01.toString();
                }
                builder.add((Object) str);
                builder2.add((Object) str2);
                builder3.add((Object) string2);
                builder4.add((Object) string3);
                builder5.add((Object) string);
            }
            C0M4 c0m4 = c3m3.A00;
            contentValues.put(AbstractC93724aA.A00(1524), A00(c0m4, builder));
            contentValues.put(AbstractC93724aA.A00(1525), A00(c0m4, builder2));
            contentValues.put(AbstractC93724aA.A00(1526), A00(c0m4, builder3));
            String strA00 = A00(c0m4, builder4);
            String strA002 = AbstractC93724aA.A00(1603);
            contentValues.put(strA002, strA00);
            contentValues.put(strA002, A00(c0m4, builder5));
        }
        contentValues.put("view_mode", threadThemeInfo.BJH());
        C0M4 c0m42 = c3m3.A00;
        contentValues.put(AbstractC93724aA.A00(126), ((GDs) c0m42.get()).A02(threadThemeInfo.A0a));
        contentValues.put(AbstractC93724aA.A00(1652), Integer.valueOf(threadThemeInfo.A0O));
        contentValues.put(AbstractC93724aA.A00(1651), Integer.valueOf(threadThemeInfo.A0N));
        contentValues.put(AbstractC93724aA.A00(1060), Integer.valueOf(threadThemeInfo.A00));
        contentValues.put(AbstractC93724aA.A00(1208), ((GDs) c0m42.get()).A02(threadThemeInfo.A0d));
        contentValues.put(AbstractC93724aA.A00(1206), Integer.valueOf(threadThemeInfo.A0A));
        contentValues.put(AbstractC93724aA.A00(1207), Integer.valueOf(threadThemeInfo.A0B));
        contentValues.put(AbstractC93724aA.A00(1209), Integer.valueOf(threadThemeInfo.A0C));
        contentValues.put(AbstractC93724aA.A00(1210), Integer.valueOf(threadThemeInfo.A0D));
        contentValues.put(AbstractC93724aA.A00(1211), Integer.valueOf(threadThemeInfo.A0E));
        contentValues.put(AbstractC93724aA.A00(1323), Integer.valueOf(threadThemeInfo.A0F));
        contentValues.put(AbstractC93724aA.A00(1324), Integer.valueOf(threadThemeInfo.A0G));
        contentValues.put(AbstractC93724aA.A00(1326), Integer.valueOf(threadThemeInfo.A0H));
        contentValues.put(AbstractC93724aA.A00(1337), Integer.valueOf(threadThemeInfo.A0I));
        contentValues.put(AbstractC93724aA.A00(1339), Integer.valueOf(threadThemeInfo.A0J));
        contentValues.put(AbstractC93724aA.A00(1159), Integer.valueOf(threadThemeInfo.A08));
        contentValues.put(AbstractC93724aA.A00(153), ((GDs) c0m42.get()).A02(threadThemeInfo.A0b));
        contentValues.put(AbstractC93724aA.A00(924), threadThemeInfo.A0f);
        contentValues.put(AbstractC93724aA.A00(1655), Integer.valueOf(threadThemeInfo.A0Q));
        contentValues.put(AbstractC93724aA.A00(1653), Integer.valueOf(threadThemeInfo.A0P));
        contentValues.put(AbstractC93724aA.A00(1063), Integer.valueOf(threadThemeInfo.A01));
        contentValues.put(AbstractC93724aA.A00(1066), Integer.valueOf(threadThemeInfo.A04));
        contentValues.put(AbstractC93724aA.A00(1064), Integer.valueOf(threadThemeInfo.A02));
        contentValues.put(AbstractC93724aA.A00(1065), Integer.valueOf(threadThemeInfo.A03));
        contentValues.put(AbstractC93724aA.A00(1068), Integer.valueOf(threadThemeInfo.A05));
        contentValues.put(AbstractC93724aA.A00(1069), Integer.valueOf(threadThemeInfo.A06));
        contentValues.put(AbstractC93724aA.A00(1098), Integer.valueOf(threadThemeInfo.A07));
        contentValues.put(AbstractC93724aA.A00(1631), Integer.valueOf(threadThemeInfo.A0M));
        contentValues.put(AbstractC93724aA.A00(1194), Integer.valueOf(threadThemeInfo.A09));
        contentValues.put(AbstractC93724aA.A00(1499), Integer.valueOf(threadThemeInfo.A0K));
        contentValues.put(AbstractC93724aA.A00(1701), Integer.valueOf(threadThemeInfo.A0R));
        contentValues.put(AbstractC93724aA.A00(1528), Integer.valueOf(threadThemeInfo.A0L));
        contentValues.put(AbstractC93724aA.A00(1689), threadThemeInfo.A0l);
        GDs gDs = (GDs) c0m42.get();
        ImmutableList immutableList2 = threadThemeInfo.A0c;
        String strA0T = null;
        if (!C0DB.A01(immutableList2)) {
            try {
                strA0T = gDs.A00.A0T(immutableList2);
            } catch (AbstractC79203mA e) {
                C18N.A0I(gDs.A01).softReport(ECE.A00(40), AbstractC10760Rg.A0Z("Failed to serialize list ", immutableList2.toString()), e);
            }
        }
        contentValues.put(AbstractC93724aA.A00(1186), strA0T);
        contentValues.put(AbstractC93724aA.A00(991), threadThemeInfo.A0i);
        AbstractC058503g.A00(-909695443);
        sQLiteDatabase.replaceOrThrow(AbstractC76793hO.A00(677), null, contentValues);
        AbstractC058503g.A00(-1370536476);
        contentValues.clear();
    }
}
