package p000X;

import com.facebook.xapp.messaging.profiledirectory.model.ProfileDirectorySummary;
import dalvik.annotation.optimization.NeverInline;
import java.util.List;
import java.util.Map;

/* renamed from: X.9IU */
/* loaded from: classes5.dex */
public final class C9IU extends C0JW implements InterfaceC118405he {

    /* renamed from: $t */
    public final int f686$t;
    public final Object A00;

    public static boolean A00(int i, Object obj) {
        return (obj instanceof C9IU) && ((C9IU) obj).f686$t == i;
    }

    /* JADX WARN: Removed duplicated region for block: B:68:0x000f  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x001b A[ADDED_TO_REGION, ORIG_RETURN, RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean equals(Object obj) {
        int i;
        int i2;
        switch (this.f686$t) {
            case 0:
                if (this == obj) {
                    return true;
                }
                i = 0;
                return !A00(i, obj) && C24750yX.areEqual(this.A00, ((C9IU) obj).A00);
            case 1:
                if (this == obj) {
                    return true;
                }
                i = 1;
                if (A00(i, obj)) {
                    return false;
                }
            case 2:
                if (this == obj) {
                    return true;
                }
                i2 = 2;
                return A00(i2, obj) && this.A00 == ((C9IU) obj).A00;
            case 3:
                if (this == obj) {
                    return true;
                }
                i = 3;
                if (A00(i, obj)) {
                }
                break;
            case 4:
                if (this == obj) {
                    return true;
                }
                i = 4;
                if (A00(i, obj)) {
                }
                break;
            case 5:
                if (this == obj) {
                    return true;
                }
                i = 5;
                if (A00(i, obj)) {
                }
                break;
            case 6:
                if (this == obj) {
                    return true;
                }
                i = 6;
                if (A00(i, obj)) {
                }
                break;
            case 7:
                if (this == obj) {
                    return true;
                }
                i = 7;
                if (A00(i, obj)) {
                }
                break;
            case 8:
                if (this == obj) {
                    return true;
                }
                i2 = 8;
                if (A00(i2, obj)) {
                    return false;
                }
            case 9:
                if (this == obj) {
                    return true;
                }
                i = 9;
                if (A00(i, obj)) {
                }
                break;
            case 10:
                if (this == obj) {
                    return true;
                }
                i = 10;
                if (A00(i, obj)) {
                }
                break;
            case 11:
                if (this == obj) {
                    return true;
                }
                i = 11;
                if (A00(i, obj)) {
                }
                break;
            default:
                if (this == obj) {
                    return true;
                }
                i = 12;
                if (A00(i, obj)) {
                }
                break;
        }
    }

    public int hashCode() {
        return 8 - this.f686$t != 0 ? this.A00.hashCode() : (-1530925756) + ((Number) this.A00).intValue();
    }

    public String toString() {
        if (11 - this.f686$t != 0) {
            return super.toString();
        }
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("XmaSubattachmentMetadata(subattachments=");
        return AnonymousClass001.A0a(this.A00, sbA0k);
    }

    public C9IU(EnumC182658ij enumC182658ij) {
        this.f686$t = 2;
        this.A00 = enumC182658ij;
    }

    public C9IU(C200949g7 c200949g7) {
        this.f686$t = 3;
        this.A00 = c200949g7;
    }

    public C9IU(InterfaceC22304AjR interfaceC22304AjR) {
        this.f686$t = 1;
        this.A00 = interfaceC22304AjR;
    }

    @NeverInline
    public C9IU(ProfileDirectorySummary profileDirectorySummary) {
        this.f686$t = 7;
        this.A00 = profileDirectorySummary;
    }

    @NeverInline
    public C9IU(C130856Dp c130856Dp) {
        this.f686$t = 5;
        C24750yX.A0G(c130856Dp, 1);
        this.A00 = c130856Dp;
    }

    public C9IU(InterfaceC21910AcU interfaceC21910AcU) {
        this.f686$t = 10;
        C24750yX.A0G(interfaceC21910AcU, 1);
        this.A00 = interfaceC21910AcU;
    }

    @NeverInline
    public C9IU(Integer num) {
        this.f686$t = 8;
        C24750yX.A0G(num, 1);
        this.A00 = num;
    }

    @NeverInline
    public C9IU(List list, int i) {
        this.f686$t = i;
        switch (i) {
            case 0:
            case 6:
                C24750yX.A0G(list, 1);
                break;
        }
        this.A00 = list;
    }

    public C9IU(int i, Map map) {
        this.f686$t = i;
        this.A00 = map;
        boolean zIsEmpty = map.isEmpty();
        if (9 - i != 0) {
            if (zIsEmpty) {
                throw AnonymousClass001.A0P("Map should contain all CTA the XMA has. List for each can be empty if no targets are needed");
            }
        } else if (zIsEmpty) {
            throw AnonymousClass001.A0P("Map should contain all ctas and not be empty");
        }
    }
}
