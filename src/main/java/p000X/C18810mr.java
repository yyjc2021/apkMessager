package p000X;

import android.database.Cursor;
import android.database.sqlite.SQLiteQueryBuilder;
import android.net.Uri;
import com.facebook.contacts.data.FbContactsContentProvider;

/* renamed from: X.0mr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C18810mr extends AbstractC34183GBg {
    public final /* synthetic */ FbContactsContentProvider.Impl A00;

    @Override // p000X.AbstractC34183GBg
    public Cursor A04(Uri uri, String[] strArr, String str, String[] strArr2, String str2) {
        SQLiteQueryBuilder sQLiteQueryBuilder = new SQLiteQueryBuilder();
        sQLiteQueryBuilder.setTables("(SELECT idx.type as index_type, idx.indexed_data as index_data, c.fbid as contact_user_id  FROM contacts_indexed_data as idx INNER JOIN contacts as c ON (idx.contact_internal_id = c.internal_id))");
        return sQLiteQueryBuilder.query(((AbstractC90724Lf) this.A00.A06.get()).get(), strArr, str, strArr2, null, null, str2, null);
    }

    public C18810mr(FbContactsContentProvider.Impl impl) {
        this.A00 = impl;
    }
}
