package p000X;

import android.database.Cursor;
import android.database.sqlite.SQLiteQueryBuilder;
import android.net.Uri;
import com.facebook.contacts.data.FbContactsContentProvider;

/* renamed from: X.0mt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C18830mt extends AbstractC34183GBg {
    public final /* synthetic */ FbContactsContentProvider.Impl A00;

    @Override // p000X.AbstractC34183GBg
    public Cursor A04(Uri uri, String[] strArr, String str, String[] strArr2, String str2) {
        SQLiteQueryBuilder sQLiteQueryBuilder = new SQLiteQueryBuilder();
        sQLiteQueryBuilder.setTables("favorite_sms_contacts");
        FbContactsContentProvider.Impl impl = this.A00;
        sQLiteQueryBuilder.setProjectionMap(impl.A03());
        return sQLiteQueryBuilder.query(((AbstractC90724Lf) impl.A06.get()).get(), strArr, str, strArr2, null, null, str2, null);
    }

    public C18830mt(FbContactsContentProvider.Impl impl) {
        this.A00 = impl;
    }
}
