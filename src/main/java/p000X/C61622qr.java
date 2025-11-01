package p000X;

import com.facebook.user.model.User;
import com.facebook.xapp.messaging.model.secondarydata.ParcelableSecondaryData;
import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.2qr */
/* loaded from: classes2.dex */
public final class C61622qr extends C0JW {

    /* renamed from: $t */
    public final int f93$t;
    public final Object A00;
    public final Object A01;

    public C61622qr(EnumC28011By enumC28011By, ParcelableSecondaryData parcelableSecondaryData) {
        this.f93$t = 0;
        C24750yX.A0G(enumC28011By, 2);
        this.A00 = parcelableSecondaryData;
        this.A01 = enumC28011By;
    }

    public boolean equals(Object obj) {
        int i;
        switch (this.f93$t) {
            case 0:
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof C61622qr)) {
                    return false;
                }
                C61622qr c61622qr = (C61622qr) obj;
                return c61622qr.f93$t == 0 && C24750yX.areEqual(this.A00, c61622qr.A00) && this.A01 == c61622qr.A01;
            case 1:
                if (this == obj) {
                    return true;
                }
                i = 1;
                break;
            case 2:
            default:
                return super.equals(obj);
            case 3:
                if (this == obj) {
                    return true;
                }
                i = 3;
                break;
        }
        if (!(obj instanceof C61622qr)) {
            return false;
        }
        C61622qr c61622qr2 = (C61622qr) obj;
        return c61622qr2.f93$t == i && C24750yX.areEqual(this.A01, c61622qr2.A01) && C24750yX.areEqual(this.A00, c61622qr2.A00);
    }

    public int hashCode() {
        int iA00;
        Object obj;
        int iHashCode;
        switch (this.f93$t) {
            case 0:
                iA00 = AnonymousClass001.A00(this.A00) * 31;
                obj = this.A01;
                iHashCode = obj.hashCode();
                return iHashCode + iA00;
            case 1:
                iA00 = C18N.A06(this.A01);
                obj = this.A00;
                iHashCode = obj.hashCode();
                return iHashCode + iA00;
            case 2:
            default:
                return super.hashCode();
            case 3:
                iA00 = 0;
                iHashCode = AnonymousClass001.A00(this.A01) * 31;
                Object obj2 = this.A00;
                if (obj2 != null) {
                    iA00 = obj2.hashCode();
                }
                return iHashCode + iA00;
        }
    }

    public String toString() {
        if (this.f93$t != 0) {
            return super.toString();
        }
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("FolderEmptyStateInterfaceModel(extraData=");
        sbA0k.append(this.A00);
        sbA0k.append(", folderName=");
        return AnonymousClass001.A0a(this.A01, sbA0k);
    }

    public C61622qr(C1278960s c1278960s, User user) {
        this.f93$t = 1;
        C24750yX.A0G(c1278960s, 2);
        this.A01 = user;
        this.A00 = c1278960s;
    }

    @NeverInline
    public C61622qr(int i, Object obj, Object obj2) {
        this.f93$t = i;
        this.A01 = obj;
        this.A00 = obj2;
    }
}
