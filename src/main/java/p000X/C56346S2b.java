package p000X;

import android.database.Cursor;
import android.database.CursorWrapper;
import com.facebook.privacy.e2ee.genericimpl.store.DevicePkeKeypairStoreImplKt;

/* renamed from: X.S2b, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C56346S2b extends CursorWrapper implements InterfaceC60210UDp {
    public TsG A00;
    public Class A01;
    public String A02;
    public TDW A03;
    public final int A04;
    public final int A05;
    public final int A06;
    public final int A07;
    public final int A08;
    public final int A09;
    public final Cursor A0A;
    public final C57158ShC A0B;

    public C56346S2b(Cursor cursor, C57158ShC c57158ShC, TDW tdw) throws IllegalArgumentException {
        super(cursor);
        this.A0A = cursor;
        this.A0B = c57158ShC;
        this.A08 = cursor.getColumnIndexOrThrow("_id");
        cursor.getColumnIndexOrThrow("flags");
        this.A09 = cursor.getColumnIndexOrThrow(DevicePkeKeypairStoreImplKt.VERSION_JSON_KEY);
        cursor.getColumnIndexOrThrow("sort_key");
        cursor.getColumnIndexOrThrow("is_optimistic");
        cursor.getColumnIndexOrThrow("model_type");
        cursor.getColumnIndexOrThrow("offset");
        this.A04 = cursor.getColumnIndexOrThrow("file");
        this.A05 = cursor.getColumnIndexOrThrow("file_type");
        this.A06 = cursor.getColumnIndexOrThrow("model_class_name");
        this.A07 = cursor.getColumnIndexOrThrow("model_type_tag");
        cursor.getColumnIndexOrThrow("mutation_data");
        this.A03 = tdw;
    }

    @Override // p000X.InterfaceC60210UDp
    public TDW Asw() {
        TDW tdw = this.A03;
        if (tdw != null) {
            return tdw;
        }
        TDW tdw2 = new TDW();
        this.A03 = tdw2;
        return tdw2;
    }

    @Override // android.database.CursorWrapper, android.database.Cursor, java.io.Closeable, java.lang.AutoCloseable, p000X.InterfaceC60210UDp
    public void close() {
        super.close();
        TsG tsG = this.A00;
        if (tsG != null) {
            tsG.close();
        }
    }

    public void finalize() {
        int iA03 = C0DX.A03(-867256895);
        if (!isClosed()) {
            C18960nH.A0S("FinalizerDetectingCursor", null, "Failed to call close() on cursor");
        }
        C0DX.A09(-768212271, iA03);
    }
}
