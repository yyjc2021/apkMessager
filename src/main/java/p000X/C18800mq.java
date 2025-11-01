package p000X;

import android.database.Cursor;
import android.database.sqlite.SQLiteQueryBuilder;
import android.net.Uri;
import com.facebook.contacts.data.FbContactsContentProvider;

/* renamed from: X.0mq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C18800mq extends AbstractC34183GBg {
    public final /* synthetic */ FbContactsContentProvider.Impl A00;

    @Override // p000X.AbstractC34183GBg
    public Cursor A04(Uri uri, String[] strArr, String str, String[] strArr2, String str2) {
        SQLiteQueryBuilder sQLiteQueryBuilder = new SQLiteQueryBuilder();
        FbContactsContentProvider.Impl impl = this.A00;
        String strA07 = FbContactsContentProvider.Impl.A07(impl, str2);
        String strA08 = FbContactsContentProvider.Impl.A08(str, strA07);
        sQLiteQueryBuilder.setTables(impl.A0h("contacts", strA08, strA07, strArr));
        sQLiteQueryBuilder.setProjectionMap(impl.A01());
        return sQLiteQueryBuilder.query(((AbstractC90724Lf) impl.A06.get()).get(), strArr, strA08, strArr2, null, null, str2, null);
    }

    public C18800mq(FbContactsContentProvider.Impl impl) {
        this.A00 = impl;
    }
}
