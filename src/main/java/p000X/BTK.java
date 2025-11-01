package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.montage.logging.storyevent.MessengerStoryCreationLoggerData;
import com.facebook.secure.strictmodedi.StrictModeDI;
import dalvik.annotation.optimization.NeverInline;
import java.util.AbstractCollection;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* loaded from: classes6.dex */
public final class BTK extends C0JW {

    /* renamed from: $t */
    public final int f1113$t;
    public Object A00;
    public Object A01;
    public Object A02;
    public Object A03;

    public static BTK A00(EnumC34131dQ enumC34131dQ, CharSequence charSequence, Object obj, int i) {
        return new BTK(enumC34131dQ, new DRS(obj, i), charSequence);
    }

    public static void A01(EnumC34131dQ enumC34131dQ, UBW ubw, CharSequence charSequence, CharSequence charSequence2, AbstractCollection abstractCollection) {
        abstractCollection.add(new BTK(enumC34131dQ, ubw, charSequence, charSequence2));
    }

    public static boolean A02(int i, Object obj) {
        return (obj instanceof BTK) && ((BTK) obj).f1113$t == i;
    }

    /* JADX WARN: Removed duplicated region for block: B:172:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:173:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:177:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean equals(Object obj) {
        BTK btk;
        Object obj2;
        Object obj3;
        Object obj4;
        Object obj5;
        switch (this.f1113$t) {
            case 0:
                if (this == obj) {
                    return true;
                }
                if (!A02(0, obj)) {
                    return false;
                }
                BTK btk2 = (BTK) obj;
                return this.A00 == btk2.A00 && this.A01 == btk2.A01 && this.A03 == btk2.A03 && this.A02 == btk2.A02;
            case 1:
                if (this == obj) {
                    return true;
                }
                if (!A02(1, obj)) {
                    return false;
                }
                btk = (BTK) obj;
                if (!C24750yX.areEqual(this.A01, btk.A01) || !C24750yX.areEqual(this.A02, btk.A02)) {
                    return false;
                }
                obj2 = this.A00;
                obj3 = btk.A00;
                if (!C24750yX.areEqual(obj2, obj3)) {
                    return false;
                }
                obj4 = this.A03;
                obj5 = btk.A03;
                return !C24750yX.areEqual(obj4, obj5);
            case 2:
                if (this == obj) {
                    return true;
                }
                if (!A02(2, obj)) {
                    return false;
                }
                btk = (BTK) obj;
                if (!C24750yX.areEqual(this.A00, btk.A00) || !C24750yX.areEqual(this.A02, btk.A02) || this.A01 != btk.A01) {
                    return false;
                }
                obj4 = this.A03;
                obj5 = btk.A03;
                if (!C24750yX.areEqual(obj4, obj5)) {
                }
                break;
            case 3:
            default:
                return super.equals(obj);
            case 4:
                if (this == obj) {
                    return true;
                }
                if (!A02(4, obj)) {
                    return false;
                }
                BTK btk3 = (BTK) obj;
                if (!C24750yX.areEqual(this.A01, btk3.A01) || !C24750yX.areEqual(this.A02, btk3.A02) || !C24750yX.areEqual(this.A03, btk3.A03)) {
                    return false;
                }
                obj4 = this.A00;
                obj5 = btk3.A00;
                if (!C24750yX.areEqual(obj4, obj5)) {
                }
                break;
            case 5:
                if (this == obj) {
                    return true;
                }
                if (!A02(5, obj)) {
                    return false;
                }
                btk = (BTK) obj;
                if (!C24750yX.areEqual(this.A00, btk.A00) || !C24750yX.areEqual(this.A02, btk.A02)) {
                    return false;
                }
                obj2 = this.A01;
                obj3 = btk.A01;
                if (!C24750yX.areEqual(obj2, obj3)) {
                }
                obj4 = this.A03;
                obj5 = btk.A03;
                if (!C24750yX.areEqual(obj4, obj5)) {
                }
                break;
        }
    }

    public int hashCode() {
        int iA00;
        Object obj;
        int iA02;
        int iA03;
        int iHashCode;
        switch (this.f1113$t) {
            case 0:
                int iA01 = AnonymousClass001.A01(this.A00);
                int iA032 = AnonymousClass002.A03(this.A01, AbstractC22353AkE.A04(1 != iA01 ? "Usage" : "Save", iA01) * 31);
                int iA012 = AnonymousClass001.A01(this.A03);
                iA02 = AbstractC93754aD.A05(1 != iA012 ? "Bottomsheet" : "SoftKeyboard", iA012, iA032);
                Integer num = (Integer) this.A02;
                iA00 = num == null ? 0 : C18Q.A03(num, N4b.A01(num));
                return iA02 + iA00;
            case 1:
                iA03 = AnonymousClass002.A03(this.A02, C18N.A06(this.A01));
                iHashCode = AnonymousClass001.A00(this.A00);
                iA02 = (iA03 + iHashCode) * 31;
                iA00 = this.A03.hashCode();
                return iA02 + iA00;
            case 2:
                iA03 = AnonymousClass002.A03(this.A02, C18N.A06(this.A00));
                iHashCode = this.A01.hashCode();
                iA02 = (iA03 + iHashCode) * 31;
                iA00 = this.A03.hashCode();
                return iA02 + iA00;
            case 3:
            default:
                return super.hashCode();
            case 4:
                iA00 = ((((AnonymousClass001.A00(this.A01) * 31) + AnonymousClass001.A00(this.A02)) * 31) + AnonymousClass001.A00(this.A03)) * 31;
                obj = this.A00;
                iA02 = AbstractC93734aB.A02(obj);
                return iA02 + iA00;
            case 5:
                iA00 = ((((AnonymousClass001.A00(this.A00) * 31) + AnonymousClass001.A00(this.A02)) * 31) + AnonymousClass001.A00(this.A01)) * 31;
                obj = this.A03;
                iA02 = AbstractC93734aB.A02(obj);
                return iA02 + iA00;
        }
    }

    public String toString() {
        StringBuilder sbA0k;
        switch (this.f1113$t) {
            case 0:
                sbA0k = AnonymousClass001.A0k();
                sbA0k.append("PromptTypeModel(action=");
                Number number = (Number) this.A00;
                sbA0k.append(number != null ? 1 - number.intValue() != 0 ? "Usage" : "Save" : StrictModeDI.empty);
                sbA0k.append(", autofill=");
                sbA0k.append(this.A01);
                sbA0k.append(", view=");
                Number number2 = (Number) this.A03;
                sbA0k.append(number2 != null ? 1 - number2.intValue() != 0 ? "Bottomsheet" : "SoftKeyboard" : StrictModeDI.empty);
                sbA0k.append(", bottomsheetVariant=");
                Integer num = (Integer) this.A02;
                sbA0k.append(num != null ? N4b.A01(num) : StrictModeDI.empty);
                break;
            case 1:
            case 2:
            case 3:
            default:
                return super.toString();
            case 4:
                sbA0k = AnonymousClass001.A0k();
                sbA0k.append("OutputSurfaceInfo(outputHeight=");
                sbA0k.append(this.A01);
                sbA0k.append(", outputWidth=");
                sbA0k.append(this.A02);
                sbA0k.append(", playbackFps=");
                sbA0k.append(this.A03);
                sbA0k.append(", hdrInfo=");
                sbA0k.append(this.A00);
                break;
        }
        return C18P.A0o(sbA0k);
    }

    public BTK(EnumC34131dQ enumC34131dQ, UBW ubw, CharSequence charSequence, CharSequence charSequence2) {
        this.f1113$t = 3;
        C24750yX.A0G(charSequence, 2);
        this.A01 = enumC34131dQ;
        this.A03 = charSequence;
        this.A02 = charSequence2;
        this.A00 = ubw;
    }

    public BTK(EnumC99524kr enumC99524kr, Integer num, Integer num2, Integer num3) {
        this.f1113$t = 0;
        C18P.A1J(num, num2);
        this.A00 = num;
        this.A01 = enumC99524kr;
        this.A03 = num2;
        this.A02 = num3;
    }

    public BTK(Context context, FbUserSession fbUserSession, C6HV c6hv, MessengerStoryCreationLoggerData messengerStoryCreationLoggerData) {
        this.f1113$t = 2;
        C18P.A1J(context, c6hv);
        this.A00 = context;
        this.A02 = fbUserSession;
        this.A01 = c6hv;
        this.A03 = messengerStoryCreationLoggerData;
    }

    public BTK() {
        this.f1113$t = 1;
        C17700kr c17700kr = C17700kr.A00;
        this.f1113$t = 1;
        C24750yX.A0G(c17700kr, 1);
        this.A01 = c17700kr;
        this.A02 = c17700kr;
        this.A00 = null;
        this.A03 = c17700kr;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public BTK(int i) {
        this(null, null, null, null, 4);
        this.f1113$t = i;
        if (1 - i != 0) {
            this.f1113$t = 4;
        } else {
            this();
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public BTK(Integer num, Integer num2, Integer num3, Integer num4, DefaultConstructorMarker defaultConstructorMarker, int i, int i2) {
        this(null, null, null, null, 4);
        this.f1113$t = 4;
    }

    public BTK(Integer num, Integer num2, Integer num3, Integer num4, int i) {
        this.f1113$t = i;
        if (4 - i != 0) {
            this.A00 = num;
            this.A02 = num2;
            this.A01 = num3;
            this.A03 = num4;
            return;
        }
        this.A01 = num;
        this.A02 = num2;
        this.A03 = num3;
        this.A00 = num4;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public BTK(EnumC34131dQ enumC34131dQ, UBW ubw, CharSequence charSequence) {
        this(enumC34131dQ, ubw, charSequence, (CharSequence) null);
        this.f1113$t = 3;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @NeverInline
    public BTK(EnumC99524kr enumC99524kr, Integer num, Integer num2) {
        this(enumC99524kr, num, num2, (Integer) null);
        this.f1113$t = 0;
    }
}
