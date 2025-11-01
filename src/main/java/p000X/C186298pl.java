package p000X;

import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.user.model.UserKey;
import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.8pl */
/* loaded from: classes5.dex */
public final class C186298pl extends C0JW {

    /* renamed from: $t */
    public final int f409$t;
    public final long A00;
    public final Object A01;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C186298pl(int i) {
        this(250L, AbstractC204759nd.A00, 2);
        this.f409$t = i;
        this.f409$t = 2;
    }

    /* JADX WARN: Removed duplicated region for block: B:64:0x0019  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x003d  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x0055 A[ORIG_RETURN, RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:89:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean equals(Object obj) {
        int i;
        int i2;
        switch (this.f409$t) {
            case 0:
                if (this == obj) {
                    return true;
                }
                i = 0;
                if (!(obj instanceof C186298pl)) {
                    return false;
                }
                C186298pl c186298pl = (C186298pl) obj;
                return c186298pl.f409$t == i && C24750yX.areEqual(this.A01, c186298pl.A01) && this.A00 == c186298pl.A00;
            case 1:
                if (this == obj) {
                    return true;
                }
                i = 1;
                if (!(obj instanceof C186298pl)) {
                }
                break;
            case 2:
                if (this == obj) {
                    return true;
                }
                i2 = 2;
                if (obj instanceof C186298pl) {
                    return false;
                }
                C186298pl c186298pl2 = (C186298pl) obj;
                return c186298pl2.f409$t == i2 && this.A00 == c186298pl2.A00 && C24750yX.areEqual(this.A01, c186298pl2.A01);
            case 3:
                if (this == obj) {
                    return true;
                }
                i = 3;
                if (!(obj instanceof C186298pl)) {
                }
                break;
            case 4:
                if (this == obj) {
                    return true;
                }
                i2 = 4;
                if (obj instanceof C186298pl) {
                }
                break;
            default:
                return super.equals(obj);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0030  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0033  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public int hashCode() {
        int iA00;
        int iHashCode;
        int iHashCode2;
        switch (this.f409$t) {
            case 0:
            case 1:
            case 3:
                iHashCode = this.A01.hashCode() * 31;
                long j = this.A00;
                iHashCode2 = (int) (j ^ (j >>> 32));
                return iHashCode + iHashCode2;
            case 2:
                iA00 = C18O.A00(this.A00);
                iHashCode = iA00 * 31;
                Object obj = this.A01;
                iHashCode2 = obj != null ? 0 : obj.hashCode();
                return iHashCode + iHashCode2;
            case 4:
                long j2 = this.A00;
                iA00 = (int) (j2 ^ (j2 >>> 32));
                iHashCode = iA00 * 31;
                Object obj2 = this.A01;
                if (obj2 != null) {
                }
                return iHashCode + iHashCode2;
            default:
                return super.hashCode();
        }
    }

    public String toString() {
        if (2 - this.f409$t != 0) {
            return super.toString();
        }
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("GridItemAnimationOption(duration=");
        sbA0k.append(this.A00);
        sbA0k.append(AbstractC93724aA.A00(222));
        return AnonymousClass001.A0a(this.A01, sbA0k);
    }

    @NeverInline
    public C186298pl(long j, Object obj, int i) {
        this.f409$t = i;
        this.A00 = j;
        this.A01 = obj;
    }

    public C186298pl(UserKey userKey, long j) {
        this.f409$t = 0;
        this.A01 = userKey;
        this.A00 = j;
    }

    public C186298pl(ThreadKey threadKey, int i, long j) {
        this.f409$t = i;
        this.A01 = threadKey;
        this.A00 = j;
    }
}
