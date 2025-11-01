package p000X;

import android.content.ContentValues;
import android.content.Context;
import android.net.Uri;
import android.os.Build;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;

/* renamed from: X.KGx, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C42679KGx implements C4CW {
    public ContentValues A00;
    public Context A01;
    public Uri A02;

    @Override // p000X.C4CW
    public void AH3() throws IOException {
        Uri uri = this.A02;
        if (uri == null) {
            throw AnonymousClass001.A0H("Content Resolver resource is not available");
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        ContentValues contentValues = this.A00;
        Long lValueOf = Long.valueOf(jCurrentTimeMillis);
        contentValues.put("date_added", lValueOf);
        contentValues.put("date_modified", lValueOf);
        if (Build.VERSION.SDK_INT >= 29) {
            contentValues.put("datetaken", lValueOf);
            contentValues.put("is_pending", AbstractC93734aB.A10());
        }
        this.A01.getContentResolver().update(uri, contentValues, null, null);
    }

    @Override // p000X.C4CW
    public OutputStream BP7() throws IOException {
        Uri uri = this.A02;
        if (uri == null) {
            throw AnonymousClass001.A0H("Content Resolver resource is not available");
        }
        OutputStream outputStreamOpenOutputStream = this.A01.getContentResolver().openOutputStream(uri);
        if (outputStreamOpenOutputStream != null) {
            return outputStreamOpenOutputStream;
        }
        throw AnonymousClass001.A0H("CRWritableResource returned a null output stream");
    }

    @Override // p000X.C4CW
    public void DMJ(InputStream inputStream) throws IOException {
        AbstractC38271lA.A00(inputStream, BP7());
    }
}
