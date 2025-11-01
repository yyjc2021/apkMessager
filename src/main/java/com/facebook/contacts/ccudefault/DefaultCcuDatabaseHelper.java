package com.facebook.contacts.ccudefault;

import android.content.ContentValues;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;
import p000X.AbstractC058503g;
import p000X.AbstractC44809L6o;
import p000X.C0M4;
import p000X.C103974tc;
import p000X.ECF;
import p000X.SgB;
import p000X.UAW;

/* loaded from: classes11.dex */
public final class DefaultCcuDatabaseHelper implements UAW {
    public C103974tc A00;
    public C0M4 A01;

    @Override // p000X.UAW
    public void AFS() {
        ECF.A0M(this.A01).A00();
        this.A00.get().delete("contacts_upload_snapshot", null, null);
    }

    @Override // p000X.UAW
    public SQLiteDatabase AVx() {
        return this.A00.get();
    }

    @Override // p000X.UAW
    public void CpZ(SgB sgB) {
        this.A00.get().delete("contacts_upload_snapshot", AbstractC44809L6o.A00(457), new String[]{String.valueOf(sgB.A00)});
    }

    @Override // p000X.UAW
    public void DJF(SgB sgB) throws SQLException {
        ContentValues contentValues = new ContentValues();
        contentValues.put("local_contact_id", Long.valueOf(sgB.A00));
        contentValues.put("contact_hash", sgB.A02);
        SQLiteDatabase sQLiteDatabase = this.A00.get();
        AbstractC058503g.A00(-628525655);
        sQLiteDatabase.replaceOrThrow("contacts_upload_snapshot", null, contentValues);
        AbstractC058503g.A00(-510242297);
    }
}
