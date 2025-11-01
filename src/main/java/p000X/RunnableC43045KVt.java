package p000X;

import android.content.ContentResolver;
import android.content.ContentUris;
import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.provider.MediaStore;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.Map;

/* renamed from: X.KVt, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class RunnableC43045KVt implements Runnable {
    public static final String __redex_internal_original_name = "MediaStoreDataModule$loadAlbums$1";
    public final /* synthetic */ C36595Ha6 A00;
    public final /* synthetic */ C118825ig A01;
    public final /* synthetic */ String A02;

    public RunnableC43045KVt(C36595Ha6 c36595Ha6, C118825ig c118825ig, String str) {
        this.A00 = c36595Ha6;
        this.A01 = c118825ig;
        this.A02 = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C36595Ha6 c36595Ha6 = this.A00;
        Context context = this.A01.A00;
        C24750yX.A0C(context);
        C22481AmL c22481AmL = new C22481AmL(this.A02, c36595Ha6, 0);
        if (JBV.A00()) {
            ContentResolver contentResolver = context.getApplicationContext().getContentResolver();
            Uri contentUri = MediaStore.Files.getContentUri("external");
            String strA00 = C18M.A00(164);
            String strA002 = ECE.A00(26);
            String[] strArr = {strA00, strA002, "_id"};
            String strA003 = JBW.A00(C0RG.A0C);
            StringBuilder sbA0k = AnonymousClass001.A0k();
            sbA0k.append("Querying albums:\n        |uri = ");
            sbA0k.append(contentUri);
            sbA0k.append(",\n        |projection = ");
            String string = Arrays.toString(strArr);
            C24750yX.A0C(string);
            sbA0k.append(string);
            AbstractC18280lx.A0n(AnonymousClass001.A0e("\n      ", sbA0k));
            Cursor cursorA01 = C09J.A01(contentResolver, contentUri, strA003, AbstractC93724aA.A00(1093), strArr, null, 732311764);
            if (cursorA01 != null) {
                try {
                    if (cursorA01.getCount() != 0) {
                        int columnIndex = cursorA01.getColumnIndex(strA00);
                        int columnIndex2 = cursorA01.getColumnIndex(strA002);
                        int columnIndex3 = cursorA01.getColumnIndex("_id");
                        LinkedHashMap linkedHashMapA10 = C18N.A10();
                        while (cursorA01.moveToNext()) {
                            int i = cursorA01.getInt(columnIndex);
                            String string2 = cursorA01.getString(columnIndex2);
                            if (string2 != null && !AbstractC18130li.A0Q(string2)) {
                                Integer numValueOf = Integer.valueOf(i);
                                Object objA07 = linkedHashMapA10.get(numValueOf);
                                String strA004 = AbstractC93724aA.A00(167);
                                if (objA07 == null) {
                                    objA07 = C05A.A07(C18N.A17("id", String.valueOf(i)), C18N.A17("name", string2), C18O.A0y(strA004, 0), C18N.A17("first_media_url", ""));
                                    linkedHashMapA10.put(numValueOf, objA07);
                                }
                                Map map = (Map) objA07;
                                Object obj = map.get(strA004);
                                C24750yX.A0K(obj, "null cannot be cast to non-null type kotlin.Int");
                                C18N.A1N(strA004, map, ((Integer) obj).intValue() + 1);
                                if (C24750yX.areEqual(map.get("first_media_url"), "")) {
                                    long j = cursorA01.getLong(columnIndex3);
                                    C44899LBa c44899LBa = C44899LBa.A01;
                                    Uri uriWithAppendedId = ContentUris.withAppendedId(contentUri, j);
                                    C24750yX.A0C(uriWithAppendedId);
                                    map.put("first_media_url", C24750yX.A03(AbstractC44900LBb.A00(uriWithAppendedId)));
                                }
                            }
                        }
                        if (!linkedHashMapA10.isEmpty()) {
                            c22481AmL.invoke(AbstractC12100Xa.A0m(linkedHashMapA10.values()));
                        }
                    }
                    cursorA01.close();
                } catch (Throwable th) {
                    try {
                        throw th;
                    } catch (Throwable th2) {
                        C0GM.A00(cursorA01, th);
                        throw th2;
                    }
                }
            }
        }
    }
}
