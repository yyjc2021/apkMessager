package p000X;

import android.content.ContentResolver;
import android.content.Context;
import android.database.Cursor;
import android.os.Build;
import android.provider.MediaStore;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.stringformat.StringFormatUtil;
import com.google.common.collect.ImmutableList;

/* loaded from: classes7.dex */
public final class GQU {
    public static final String[] A03 = {"_id", "media_type", "mime_type"};
    public static final String[] A04 = {"_id", "media_type", "mime_type", "date_added"};
    public static final String[] A05 = {"_id", "media_type", "mime_type", "date_added", "datetaken"};
    public static final String[] A06 = {"_id", "media_type", "mime_type", "date_added", "bucket_display_name", "datetaken"};
    public static final String[] A07 = {"_id", "media_type", "mime_type", "date_added", "bucket_display_name", "datetaken", "generation_modified"};
    public final C273418w A00;
    public final C273418w A01 = C273318u.A00(65552);
    public final Context A02;

    public GQU() {
        Context contextA0D = C18N.A0D();
        this.A02 = contextA0D;
        this.A00 = C27791Ba.A00(contextA0D, 131205);
    }

    public static final String[] A00(boolean z, boolean z2, boolean z3) {
        return z ? Build.VERSION.SDK_INT >= 30 ? A07 : A06 : z3 ? A05 : z2 ? A04 : A03;
    }

    public final Cursor A01(FLB flb, ImmutableList immutableList, int i, boolean z, boolean z2, boolean z3) {
        C24750yX.A0G(flb, 0);
        String strA01 = GEM.A01(flb);
        if (!immutableList.isEmpty()) {
            String strA0Z = AbstractC10760Rg.A0Z(strA01, StringFormatUtil.formatStrLocaleSafe(" AND %s IN ('%s'", "bucket_id", immutableList.get(0)));
            int size = immutableList.size();
            for (int i2 = 1; i2 < size; i2++) {
                strA0Z = AbstractC10760Rg.A0Z(strA0Z, StringFormatUtil.formatStrLocaleSafe(", '%s'", immutableList.get(i2)));
            }
            strA01 = AbstractC10760Rg.A0Z(strA0Z, StringFormatUtil.formatStrLocaleSafe(")", new Object[0]));
        }
        FbUserSession fbUserSession = C19p.A07;
        return C09J.A01((ContentResolver) C273418w.A0D(this.A00), MediaStore.Files.getContentUri("external"), AbstractC33467Fq6.A00(C273418w.A04(this.A01), strA01, i), z3 ? "CASE WHEN datetaken IS NOT NULL AND datetaken > 0 THEN datetaken ELSE date_added * 1000 END DESC, _id DESC" : AbstractC10760Rg.A0Z("_id", " DESC"), A00(z, z2, z3), null, 1198117086);
    }

    public final Cursor A02(FLB flb, String str, String str2, int i, boolean z, boolean z2, boolean z3) {
        C24750yX.A0G(flb, 0);
        String strA01 = GEM.A01(flb);
        if (str != null && str.length() != 0 && flb != FLB.A07 && flb != FLB.A0B && flb != FLB.A0A && flb != FLB.A0E) {
            strA01 = AbstractC10760Rg.A0Z(strA01, StringFormatUtil.formatStrLocaleSafe(" AND %s = '%s'", "bucket_display_name", str));
        }
        if (str2 != null) {
            strA01 = AbstractC10760Rg.A0k(strA01, " AND ", str2);
        }
        FbUserSession fbUserSession = C19p.A07;
        return C09J.A01((ContentResolver) C273418w.A0D(this.A00), MediaStore.Files.getContentUri("external"), AbstractC33467Fq6.A00(C273418w.A04(this.A01), strA01, i), z3 ? "CASE WHEN datetaken IS NOT NULL AND datetaken > 0 THEN datetaken ELSE date_added * 1000 END DESC, _id DESC" : AbstractC10760Rg.A0Z("_id", " DESC"), A00(z, z2, z3), null, -1542367734);
    }
}
