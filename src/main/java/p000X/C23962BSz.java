package p000X;

import dalvik.annotation.optimization.NeverInline;
import java.util.AbstractCollection;
import java.util.Iterator;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* renamed from: X.BSz, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C23962BSz extends C0JW {

    /* renamed from: $t */
    public final int f1096$t;
    public String A00;

    /* JADX WARN: Illegal instructions before constructor call */
    public C23962BSz(int i) {
        String str;
        int i2;
        this.f1096$t = i;
        switch (i) {
            case 0:
                this(1, null, 0, null);
                return;
            case 1:
                this(1, null, 1, null);
                return;
            case 2:
                str = null;
                i2 = 2;
                break;
            case 3:
                str = null;
                i2 = 3;
                break;
            default:
                str = null;
                i2 = 8;
                break;
        }
        this.f1096$t = i2;
        this(str, i2);
    }

    public static void A00(AbstractCollection abstractCollection, Iterator it) {
        abstractCollection.add(new C23962BSz(((C23962BSz) it.next()).A00, 3));
    }

    public boolean equals(Object obj) {
        int i;
        switch (this.f1096$t) {
            case 0:
                if (this == obj) {
                    return true;
                }
                i = 0;
                break;
            case 1:
                if (this == obj) {
                    return true;
                }
                i = 1;
                break;
            case 2:
                if (this == obj) {
                    return true;
                }
                i = 2;
                break;
            case 3:
                if (this == obj) {
                    return true;
                }
                i = 3;
                break;
            case 4:
                if (this == obj) {
                    return true;
                }
                i = 4;
                break;
            case 5:
                if (this == obj) {
                    return true;
                }
                i = 5;
                break;
            case 6:
                if (this == obj) {
                    return true;
                }
                i = 6;
                break;
            case 7:
                if (this == obj) {
                    return true;
                }
                i = 7;
                break;
            case 8:
                if (this == obj) {
                    return true;
                }
                i = 8;
                break;
            default:
                return super.equals(obj);
        }
        if (!(obj instanceof C23962BSz)) {
            return false;
        }
        C23962BSz c23962BSz = (C23962BSz) obj;
        return c23962BSz.f1096$t == i && C24750yX.areEqual(this.A00, c23962BSz.A00);
    }

    public int hashCode() {
        String str;
        switch (this.f1096$t) {
            case 0:
            case 1:
            case 4:
            case 5:
            case 7:
                str = this.A00;
                break;
            case 2:
            case 3:
            case 6:
            case 8:
                str = this.A00;
                if (str == null) {
                    return 0;
                }
                break;
            default:
                return super.hashCode();
        }
        return str.hashCode();
    }

    public String toString() {
        return 7 - this.f1096$t != 0 ? super.toString() : AbstractC93764aE.A0b("PromptForBlockedUsersBeforeJoinEventData(surface=", this.A00);
    }

    @NeverInline
    public C23962BSz(String str, int i) {
        this.f1096$t = i;
        switch (i) {
            case 0:
            case 1:
            case 4:
            case 7:
                C24750yX.A0G(str, 1);
                break;
        }
        this.A00 = str;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C23962BSz(int i, String str, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(C18O.A0e(), AbstractC22358AkJ.A1Z(i2) ? 1 : 0);
        this.f1096$t = i2;
    }
}
