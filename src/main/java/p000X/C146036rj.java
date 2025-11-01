package p000X;

import android.os.Parcelable;
import com.facebook.xapp.messaging.map.HeterogeneousMap;

/* renamed from: X.6rj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C146036rj extends C0JW implements InterfaceC161477hB {
    public static final C146036rj A02;
    public static final AnonymousClass289 A03;
    public final Integer A00;
    public final Long A01;

    static {
        Parcelable.Creator creator = HeterogeneousMap.CREATOR;
        A03 = new AnonymousClass289(C146036rj.class, null);
        A02 = new C146036rj(null, null);
    }

    public C146036rj(Integer num, Long l) {
        this.A00 = num;
        this.A01 = l;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C146036rj) {
                C146036rj c146036rj = (C146036rj) obj;
                if (!C24750yX.areEqual(this.A00, c146036rj.A00) || !C24750yX.areEqual(this.A01, c146036rj.A01)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        Integer num = this.A00;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        Long l = this.A01;
        return iHashCode + (l != null ? l.hashCode() : 0);
    }

    public C146036rj() {
        this(null, null);
    }
}
