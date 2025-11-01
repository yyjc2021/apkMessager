package p000X;

import android.os.Parcelable;
import com.facebook.xapp.messaging.map.HeterogeneousMap;

/* renamed from: X.AuM, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C22949AuM extends C0JW implements C4BY {
    public static final AnonymousClass289 A01;
    public final EnumC28201Db A00;

    static {
        Parcelable.Creator creator = HeterogeneousMap.CREATOR;
        A01 = new AnonymousClass289(C22949AuM.class, null);
    }

    public C22949AuM(EnumC28201Db enumC28201Db) {
        this.A00 = enumC28201Db;
    }

    public boolean equals(Object obj) {
        return this == obj || ((obj instanceof C22949AuM) && this.A00 == ((C22949AuM) obj).A00);
    }

    public int hashCode() {
        return this.A00.hashCode();
    }
}
