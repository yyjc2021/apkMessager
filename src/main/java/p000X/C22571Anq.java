package p000X;

import android.content.Context;
import com.facebook.messaging.model.messages.Message;
import com.facebook.secure.secrettypes.SecretString;
import dalvik.annotation.optimization.NeverInline;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* renamed from: X.Anq */
/* loaded from: classes6.dex */
public final class C22571Anq extends C0JW {

    /* renamed from: $t */
    public final int f973$t;
    public Object A00;

    public static boolean A00(int i, Object obj) {
        return (obj instanceof C22571Anq) && ((C22571Anq) obj).f973$t == i;
    }

    /* JADX WARN: Removed duplicated region for block: B:167:0x008b  */
    /* JADX WARN: Removed duplicated region for block: B:176:0x00a5  */
    /* JADX WARN: Removed duplicated region for block: B:178:0x00ad A[ADDED_TO_REGION, ORIG_RETURN, RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:182:? A[ADDED_TO_REGION, RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean equals(Object obj) {
        int i;
        int i2;
        switch (this.f973$t) {
            case 0:
                if (this == obj) {
                    return true;
                }
                i = 0;
                return !A00(i, obj) && this.A00 == ((C22571Anq) obj).A00;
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
                return !A00(i2, obj) && C24750yX.areEqual(this.A00, ((C22571Anq) obj).A00);
            case 3:
                if (this == obj) {
                    return true;
                }
                i2 = 3;
                if (A00(i2, obj)) {
                    return false;
                }
            case 4:
                if (this == obj) {
                    return true;
                }
                i2 = 4;
                if (A00(i2, obj)) {
                }
                break;
            case 5:
                if (this == obj) {
                    return true;
                }
                i2 = 5;
                if (A00(i2, obj)) {
                }
                break;
            case 6:
                if (this == obj) {
                    return true;
                }
                i2 = 6;
                if (A00(i2, obj)) {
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
                }
                break;
            case 9:
                if (this == obj) {
                    return true;
                }
                i2 = 9;
                if (A00(i2, obj)) {
                }
                break;
            case 10:
                if (this == obj) {
                    return true;
                }
                i2 = 10;
                if (A00(i2, obj)) {
                }
                break;
            case 11:
                if (this == obj) {
                    return true;
                }
                i2 = 11;
                if (A00(i2, obj)) {
                }
                break;
            case 12:
                if (this == obj) {
                    return true;
                }
                i = 12;
                if (A00(i, obj)) {
                }
                break;
            case 13:
                if (this == obj) {
                    return true;
                }
                i2 = 13;
                if (A00(i2, obj)) {
                }
                break;
            case 14:
                if (this == obj) {
                    return true;
                }
                i2 = 14;
                if (A00(i2, obj)) {
                }
                break;
            case 15:
                if (this == obj) {
                    return true;
                }
                i2 = 15;
                if (A00(i2, obj)) {
                }
                break;
            case 16:
                if (this == obj) {
                    return true;
                }
                i2 = 16;
                if (A00(i2, obj)) {
                }
                break;
            case 17:
                if (this == obj) {
                    return true;
                }
                i2 = 17;
                if (A00(i2, obj)) {
                }
                break;
            case 18:
                if (this == obj) {
                    return true;
                }
                i2 = 18;
                if (A00(i2, obj)) {
                }
                break;
            case 19:
                if (this == obj) {
                    return true;
                }
                i2 = 19;
                if (A00(i2, obj)) {
                }
                break;
            case 20:
                if (this == obj) {
                    return true;
                }
                i2 = 20;
                if (A00(i2, obj)) {
                }
                break;
            case 21:
                if (this == obj) {
                    return true;
                }
                i2 = 21;
                if (A00(i2, obj)) {
                }
                break;
            case 22:
                if (this == obj) {
                    return true;
                }
                i2 = 22;
                if (A00(i2, obj)) {
                }
                break;
            case 23:
                if (this == obj) {
                    return true;
                }
                i = 23;
                if (A00(i, obj)) {
                }
                break;
            case 24:
                if (this == obj) {
                    return true;
                }
                i2 = 24;
                if (A00(i2, obj)) {
                }
                break;
            case 25:
                if (this == obj) {
                    return true;
                }
                i2 = 25;
                if (A00(i2, obj)) {
                }
                break;
            case 26:
                if (this == obj) {
                    return true;
                }
                i2 = 26;
                if (A00(i2, obj)) {
                }
                break;
            case 27:
                if (this == obj) {
                    return true;
                }
                i2 = 27;
                if (A00(i2, obj)) {
                }
                break;
            default:
                return super.equals(obj);
        }
    }

    public int hashCode() {
        int iA01;
        String str;
        Object obj;
        switch (this.f973$t) {
            case 0:
                Number number = (Number) this.A00;
                if (number == null) {
                    return 0;
                }
                iA01 = number.intValue();
                str = 1 != iA01 ? "Facebook" : "Instagram";
                return AbstractC22353AkE.A04(str, iA01);
            case 1:
                iA01 = AnonymousClass001.A01(this.A00);
                str = 1 != iA01 ? "BROWSER" : "INTERNAL_SETTINGS";
                return AbstractC22353AkE.A04(str, iA01);
            case 2:
            case 3:
            case 4:
            case 6:
            case 7:
            case 9:
            case 10:
            case 11:
            case 12:
            case 13:
            case 14:
            case 15:
            case 16:
            case 17:
            case 18:
            case 20:
            case 22:
            case 23:
            case 24:
            case 25:
            case 26:
                obj = this.A00;
                return obj.hashCode();
            case 5:
            case 8:
            case 19:
            case 21:
            case 27:
                obj = this.A00;
                if (obj == null) {
                    return 0;
                }
                return obj.hashCode();
            default:
                return super.hashCode();
        }
    }

    public String toString() {
        StringBuilder sbA0k;
        String str;
        switch (this.f973$t) {
            case 20:
                sbA0k = AnonymousClass001.A0k();
                str = "TextExample(tokens=";
                break;
            case 21:
                sbA0k = AnonymousClass001.A0k();
                str = "GraphQLInAppPurchaseOffer(subscriptionOffers=";
                break;
            case 22:
                sbA0k = AnonymousClass001.A0k();
                str = "MaybeEndPreCallAction(endedPreCallState=";
                break;
            default:
                return super.toString();
        }
        sbA0k.append(str);
        return AnonymousClass001.A0a(this.A00, sbA0k);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C22571Anq() {
        this(C0RG.A00, 1);
        this.f973$t = 1;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r2v1 */
    /* JADX WARN: Type inference failed for: r2v2, types: [java.util.List, kotlin.jvm.internal.DefaultConstructorMarker] */
    /* JADX WARN: Type inference failed for: r2v3 */
    public C22571Anq(int i) {
        ?? r2;
        int i2;
        int i3;
        this((List) null, 21);
        this.f973$t = i;
        switch (i) {
            case 0:
                this.f973$t = 0;
                this((Integer) null, 0);
                return;
            case 1:
                this.f973$t = 1;
                this(C0RG.A00, 1);
                return;
            case 2:
                r2 = 0;
                i2 = 1;
                i3 = 2;
                break;
            case 3:
                r2 = 0;
                i2 = 1;
                i3 = 3;
                break;
            case 4:
                this.f973$t = 4;
                this(4, C05A.A0E());
                return;
            case 5:
                this.f973$t = 5;
                this((Object) null, 5);
                return;
            case 6:
                this.f973$t = 6;
                this((List) C17700kr.A00, 6);
                return;
            case 7:
            case 8:
            case 9:
            case 10:
            case 11:
            case 12:
            default:
                this.f973$t = 21;
                return;
            case 13:
                this((Map) null, (DefaultConstructorMarker) null, 1, 13);
                return;
        }
        this((List) r2, (DefaultConstructorMarker) r2, i2, i3);
    }

    public C22571Anq(int i, Map map) {
        this.f973$t = i;
        this.A00 = map;
    }

    public C22571Anq(InterfaceC78183kB interfaceC78183kB) {
        this.f973$t = 18;
        this.A00 = interfaceC78183kB;
    }

    public C22571Anq(EnumC134246Ry enumC134246Ry) {
        this.f973$t = 23;
        this.A00 = enumC134246Ry;
    }

    public C22571Anq(CL4 cl4) {
        this.f973$t = 7;
        this.A00 = cl4;
    }

    public C22571Anq(E6W e6w) {
        this.f973$t = 9;
        C24750yX.A0G(e6w, 1);
        this.A00 = e6w;
    }

    public C22571Anq(MGP mgp) {
        this.f973$t = 12;
        C24750yX.A0G(mgp, 1);
        this.A00 = mgp;
    }

    public C22571Anq(Context context) {
        this.f973$t = 11;
        this.A00 = context;
    }

    public C22571Anq(Message message) {
        this.f973$t = 15;
        C24750yX.A0G(message, 1);
        this.A00 = message;
    }

    @NeverInline
    public C22571Anq(SecretString secretString) {
        this.f973$t = 25;
        C24750yX.A0G(secretString, 1);
        this.A00 = secretString;
    }

    public C22571Anq(Integer num, int i) {
        this.f973$t = i;
        if (i != 0) {
            C24750yX.A0G(num, 1);
        }
        this.A00 = num;
    }

    @NeverInline
    public C22571Anq(Object obj, int i) {
        this.f973$t = i;
        this.A00 = obj;
    }

    public C22571Anq(List list, int i) {
        this.f973$t = i;
        switch (i) {
            case 2:
            case 3:
            case 6:
            case 14:
            case 17:
            case 20:
                C24750yX.A0G(list, 1);
                break;
        }
        this.A00 = list;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public C22571Anq(List list, DefaultConstructorMarker defaultConstructorMarker, int i, int i2) {
        List listA0t;
        int i3;
        this.f973$t = i2;
        switch (i2) {
            case 2:
                listA0t = AnonymousClass001.A0t();
                i3 = 2;
                break;
            case 3:
                listA0t = AnonymousClass001.A0t();
                i3 = 3;
                break;
            case 4:
            case 5:
            default:
                listA0t = null;
                i3 = 21;
                break;
            case 6:
                listA0t = C17700kr.A00;
                i3 = 6;
                break;
        }
        this(listA0t, i3);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public C22571Anq(Map map, DefaultConstructorMarker defaultConstructorMarker, int i, int i2) {
        int i3;
        this.f973$t = i2;
        C08540Fu c08540FuA0E = C05A.A0E();
        if (4 - i2 != 0) {
            i3 = 13;
        } else {
            i3 = 4;
        }
        this(i3, c08540FuA0E);
    }
}
