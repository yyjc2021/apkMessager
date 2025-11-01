package p000X;

import android.database.sqlite.SQLiteDatabase;
import android.os.Bundle;
import android.os.Parcel;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.proxygen.TraceFieldType;

/* renamed from: X.1P3 */
/* loaded from: classes2.dex */
public final class C1P3 {
    public static final ClassLoader A06 = C1P3.class.getClassLoader();
    public final C0M4 A00 = new C271818c(16424);
    public final C0M4 A03 = new C271818c(65727);
    public final C0M4 A05 = new C271818c(65723);
    public final C0M4 A04 = new C271818c(98421);
    public final C0M4 A02 = new C271818c(131160);
    public final C0M4 A01 = new C271818c(65933);

    /* JADX WARN: In static synchronized method top region not synchronized by class const: (r4v0 X.1P3) */
    public static synchronized SQLiteDatabase A00(FbUserSession fbUserSession, C1P3 c1p3) {
        SQLiteDatabase sQLiteDatabase;
        synchronized (c1p3) {
            sQLiteDatabase = C18N.A1X(C1CO.A08(), 36325291496331512L) ? ((AnonymousClass561) C1C7.A04(fbUserSession, 49619)).get() : ((C5P5) C272118f.A01(49651)).get();
        }
        return sQLiteDatabase;
    }

    public static Bundle A01(byte[] bArr) {
        Parcel parcelObtain = Parcel.obtain();
        try {
            parcelObtain.unmarshall(bArr, 0, bArr.length);
            parcelObtain.setDataPosition(0);
            return parcelObtain.readBundle(A06);
        } finally {
            parcelObtain.recycle();
        }
    }

    public static void A02(C1P3 c1p3, String str) {
        C18O.A12(c1p3.A00);
        C38171l0 c38171l0 = new C38171l0(TraceFieldType.RequestID, str);
        SQLiteDatabase sQLiteDatabaseA00 = A00(C1BN.A01(), c1p3);
        try {
            sQLiteDatabaseA00.delete("pending_request", c38171l0.A01(), c38171l0.A02());
        } catch (IllegalStateException e) {
            if (sQLiteDatabaseA00.isOpen()) {
                throw e;
            }
        }
    }
}
