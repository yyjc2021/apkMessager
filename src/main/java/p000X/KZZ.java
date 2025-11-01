package p000X;

import android.content.ContentResolver;
import android.content.ContentUris;
import android.content.Context;
import android.database.Cursor;
import android.media.MediaMetadataRetriever;
import android.net.Uri;
import android.os.Bundle;
import android.provider.MediaStore;
import com.facebook.proxygen.TraceFieldType;
import com.facebook.wearable.common.comms.hera.shared.engine.consts.ConstantsKt;
import com.mapbox.mapboxsdk.style.layers.Property;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* loaded from: classes8.dex */
public final class KZZ implements Runnable {
    public static final String __redex_internal_original_name = "MediaStoreDataModule$loadMedia$1";
    public final /* synthetic */ Context A00;
    public final /* synthetic */ C36595Ha6 A01;
    public final /* synthetic */ Integer A02;
    public final /* synthetic */ String A03;
    public final /* synthetic */ String A04;
    public final /* synthetic */ String A05;
    public final /* synthetic */ List A06;

    public KZZ(Context context, C36595Ha6 c36595Ha6, Integer num, String str, String str2, String str3, List list) {
        this.A01 = c36595Ha6;
        this.A00 = context;
        this.A06 = list;
        this.A04 = str;
        this.A02 = num;
        this.A03 = str2;
        this.A05 = str3;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:111:0x01a8 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:134:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:31:0x009f  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00b1  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00c6  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00ec  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x012b  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x0163  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0194  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x01a6  */
    /* JADX WARN: Type inference failed for: r3v0, types: [X.0kr] */
    /* JADX WARN: Type inference failed for: r3v1, types: [java.lang.Object, java.util.List] */
    /* JADX WARN: Type inference failed for: r3v6, types: [java.util.AbstractCollection, java.util.ArrayList] */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        ?? A0t;
        Integer num;
        boolean z;
        String strA00;
        Cursor cursorQuery;
        Object obj;
        Long lA0g;
        String str;
        C36595Ha6 c36595Ha6 = this.A01;
        C36594Ha5 c36594Ha5 = c36595Ha6.A00;
        Context context = this.A00;
        List list = this.A06;
        if (list != null) {
            A0t = AnonymousClass001.A0t();
            Iterator it = list.iterator();
            while (it.hasNext()) {
                Integer numA0e = AbstractC18180ln.A0e(AnonymousClass001.A0h(it));
                if (numA0e != null) {
                    A0t.add(numA0e);
                }
            }
        } else {
            A0t = C17700kr.A00;
        }
        String str2 = this.A04;
        Integer[] numArrA00 = C0RG.A00(3);
        int length = numArrA00.length;
        int i = 0;
        while (true) {
            if (i < length) {
                num = numArrA00[i];
                switch (num.intValue()) {
                    case 1:
                        str = "video";
                        break;
                    case 2:
                        str = null;
                        break;
                    default:
                        str = "image";
                        break;
                }
                if (!C24750yX.areEqual(str, str2)) {
                    i++;
                }
            } else {
                num = C0RG.A0C;
            }
        }
        Integer num2 = this.A02;
        String str3 = this.A03;
        C22481AmL c22481AmL = new C22481AmL(this.A05, c36595Ha6, 1);
        C24750yX.A0G(A0t, 1);
        ContentResolver contentResolver = context.getApplicationContext().getContentResolver();
        Uri contentUri = MediaStore.Files.getContentUri("external");
        if (C24750yX.areEqual(c36594Ha5.A01, A0t) && c36594Ha5.A00 == num) {
            z = false;
            if (str3 == null) {
            }
            c36594Ha5.A01 = A0t;
            c36594Ha5.A00 = num;
            C24750yX.A0F(contentResolver);
            C24750yX.A0F(contentUri);
            if (z) {
                str3 = null;
            }
            String[] strArr = {"_id", "media_type", Property.ICON_TEXT_FIT_WIDTH, Property.ICON_TEXT_FIT_HEIGHT, "date_added"};
            if (JBV.A00()) {
                Object[] objArrCopyOf = Arrays.copyOf(strArr, 6);
                objArrCopyOf[5] = TraceFieldType.Duration;
                strArr = (String[]) objArrCopyOf;
            }
            strA00 = JBW.A00(num);
            ArrayList arrayListA0t = AnonymousClass001.A0t();
            if (str3 != null) {
                strA00 = AbstractC10760Rg.A0k(strA00, " AND ", "_id < ?");
                arrayListA0t.add(str3);
            }
            if (JBV.A00() && !A0t.isEmpty()) {
                StringBuilder sbA0k = AnonymousClass001.A0k();
                int i2 = 0;
                for (Object obj2 : A0t) {
                    int i3 = i2 + 1;
                    if (i2 < 0) {
                        AbstractC16250gj.A1L();
                        throw C0RU.createAndThrow();
                    }
                    int iA01 = AnonymousClass001.A01(obj2);
                    if (i2 > 0) {
                        sbA0k.append(" OR ");
                    }
                    sbA0k.append("bucket_id = ?");
                    arrayListA0t.add(String.valueOf(iA01));
                    i2 = i3;
                }
                StringBuilder sbA0n = AnonymousClass001.A0n(strA00);
                sbA0n.append(" AND (");
                strA00 = AnonymousClass001.A0a(sbA0k, sbA0n);
            }
            if (JBV.A00()) {
                strA00 = AbstractC10760Rg.A0Z(strA00, " AND is_pending = ?");
                arrayListA0t.add(ConstantsKt.CAMERA_ID_FRONT);
            }
            String[] strArr2 = (String[]) arrayListA0t.toArray(new String[0]);
            Bundle bundleA0G = C18N.A0G();
            bundleA0G.putString(AbstractC93724aA.A00(296), strA00);
            bundleA0G.putStringArray(AbstractC93724aA.A00(297), strArr2);
            bundleA0G.putString("android:query-arg-sql-sort-order", "date_added DESC, _id DESC");
            if (num2 != null) {
                bundleA0G.putInt(AbstractC93724aA.A00(295), num2.intValue());
            }
            StringBuilder sbA0k2 = AnonymousClass001.A0k();
            AbstractC93744aC.A1N(contentUri, "Querying media:\n        |uri = ", ",\n        |projection = ", sbA0k2);
            String string = Arrays.toString(strArr);
            C24750yX.A0C(string);
            sbA0k2.append(string);
            AbstractC93744aC.A1N(bundleA0G, "\n        |queryArgs = ", "\n      ", sbA0k2);
            AbstractC18280lx.A0n(sbA0k2.toString());
            C09K.A00(C0RG.A01, contentUri == null ? contentUri.getAuthority() : null, -138324669);
            cursorQuery = contentResolver.query(contentUri, strArr, bundleA0G, null);
            if (cursorQuery != null) {
                return;
            }
            try {
                int columnIndex = cursorQuery.getColumnIndex("_id");
                int columnIndex2 = cursorQuery.getColumnIndex("media_type");
                int columnIndex3 = cursorQuery.getColumnIndex(Property.ICON_TEXT_FIT_WIDTH);
                int columnIndex4 = cursorQuery.getColumnIndex(Property.ICON_TEXT_FIT_HEIGHT);
                int columnIndex5 = cursorQuery.getColumnIndex("date_added");
                int columnIndex6 = JBV.A00() ? cursorQuery.getColumnIndex(TraceFieldType.Duration) : -1;
                while (true) {
                    String str4 = "";
                    if (!cursorQuery.moveToNext()) {
                        List listA0m = AbstractC12100Xa.A0m(c36594Ha5.A02);
                        Map map = (Map) AbstractC12100Xa.A0X(listA0m);
                        if (map == null || (obj = map.get("id")) == null) {
                            obj = "";
                        }
                        c22481AmL.invoke(C05A.A0D(AbstractC22356AkH.A1b("last_id", obj, C18N.A17("media_items", listA0m))));
                        cursorQuery.close();
                        return;
                    }
                    long j = cursorQuery.getLong(columnIndex);
                    int i4 = cursorQuery.getInt(columnIndex2);
                    int i5 = cursorQuery.getInt(columnIndex3);
                    int i6 = cursorQuery.getInt(columnIndex4);
                    long j2 = cursorQuery.getLong(columnIndex5);
                    C44899LBa c44899LBa = C44899LBa.A01;
                    Uri uriWithAppendedId = ContentUris.withAppendedId(contentUri, j);
                    C24750yX.A0C(uriWithAppendedId);
                    String strA03 = C24750yX.A03(AbstractC44900LBb.A00(uriWithAppendedId));
                    if (i4 != 3) {
                        lA0g = null;
                        if (i4 == 1) {
                            str4 = "image";
                        }
                    } else {
                        if (JBV.A00()) {
                            lA0g = Long.valueOf(cursorQuery.getLong(columnIndex6));
                        } else {
                            MediaMetadataRetriever mediaMetadataRetriever = new MediaMetadataRetriever();
                            lA0g = null;
                            try {
                                mediaMetadataRetriever.setDataSource(context, C0C4.A04(strA03));
                                String strExtractMetadata = mediaMetadataRetriever.extractMetadata(9);
                                if (strExtractMetadata != null) {
                                    lA0g = AbstractC18180ln.A0g(strExtractMetadata);
                                }
                            } catch (Throwable unused) {
                            }
                            try {
                                mediaMetadataRetriever.release();
                            } catch (Throwable unused2) {
                            }
                        }
                        str4 = "video";
                    }
                    LinkedHashMap linkedHashMapA07 = C05A.A07(C18N.A17("id", String.valueOf(j)), C18N.A17("url", strA03), C18N.A17("type", str4), C18O.A0y(Property.ICON_TEXT_FIT_WIDTH, i5), C18O.A0y(Property.ICON_TEXT_FIT_HEIGHT, i6), C18N.A17("creation_datetime", Long.valueOf(j2)));
                    if (lA0g != null) {
                        AnonymousClass001.A1B(TraceFieldType.Duration, lA0g.longValue(), linkedHashMapA07);
                    }
                    c36594Ha5.A02.add(linkedHashMapA07);
                }
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    C0GM.A00(cursorQuery, th);
                    throw th2;
                }
            }
        } else {
            z = true;
        }
        c36594Ha5.A02.clear();
        c36594Ha5.A01 = A0t;
        c36594Ha5.A00 = num;
        C24750yX.A0F(contentResolver);
        C24750yX.A0F(contentUri);
        if (z) {
        }
        String[] strArr3 = {"_id", "media_type", Property.ICON_TEXT_FIT_WIDTH, Property.ICON_TEXT_FIT_HEIGHT, "date_added"};
        if (JBV.A00()) {
        }
        strA00 = JBW.A00(num);
        ArrayList arrayListA0t2 = AnonymousClass001.A0t();
        if (str3 != null) {
        }
        if (JBV.A00()) {
            StringBuilder sbA0k3 = AnonymousClass001.A0k();
            int i22 = 0;
            while (r16.hasNext()) {
            }
            StringBuilder sbA0n2 = AnonymousClass001.A0n(strA00);
            sbA0n2.append(" AND (");
            strA00 = AnonymousClass001.A0a(sbA0k3, sbA0n2);
        }
        if (JBV.A00()) {
        }
        String[] strArr22 = (String[]) arrayListA0t2.toArray(new String[0]);
        Bundle bundleA0G2 = C18N.A0G();
        bundleA0G2.putString(AbstractC93724aA.A00(296), strA00);
        bundleA0G2.putStringArray(AbstractC93724aA.A00(297), strArr22);
        bundleA0G2.putString("android:query-arg-sql-sort-order", "date_added DESC, _id DESC");
        if (num2 != null) {
        }
        StringBuilder sbA0k22 = AnonymousClass001.A0k();
        AbstractC93744aC.A1N(contentUri, "Querying media:\n        |uri = ", ",\n        |projection = ", sbA0k22);
        String string2 = Arrays.toString(strArr3);
        C24750yX.A0C(string2);
        sbA0k22.append(string2);
        AbstractC93744aC.A1N(bundleA0G2, "\n        |queryArgs = ", "\n      ", sbA0k22);
        AbstractC18280lx.A0n(sbA0k22.toString());
        C09K.A00(C0RG.A01, contentUri == null ? contentUri.getAuthority() : null, -138324669);
        cursorQuery = contentResolver.query(contentUri, strArr3, bundleA0G2, null);
        if (cursorQuery != null) {
        }
    }
}
