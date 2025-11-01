package p000X;

import android.content.ContentValues;
import com.google.common.collect.ImmutableList;

/* loaded from: classes5.dex */
public final class AAL implements InterfaceC22163Agr {
    public long A00;
    public ImmutableList.Builder A01;

    @Override // p000X.InterfaceC22163Agr
    public void A5w(String str, float f) {
        ContentValues contentValues = new ContentValues(3);
        contentValues.put("type", str);
        contentValues.put("indexed_data", Float.valueOf(f));
        contentValues.put("contact_internal_id", Long.valueOf(this.A00));
        this.A01.add((Object) contentValues);
    }

    @Override // p000X.InterfaceC22163Agr
    public void A6Y(long j) {
        ContentValues contentValues = new ContentValues(3);
        contentValues.put("type", "added_time_ms");
        contentValues.put("indexed_data", Long.valueOf(j));
        contentValues.put("contact_internal_id", Long.valueOf(this.A00));
        this.A01.add((Object) contentValues);
    }

    @Override // p000X.InterfaceC22163Agr
    public void A7g(String str, String str2) {
        ContentValues contentValues = new ContentValues(3);
        contentValues.put("type", str);
        contentValues.put("indexed_data", str2);
        contentValues.put("contact_internal_id", Long.valueOf(this.A00));
        this.A01.add((Object) contentValues);
    }
}
