package p000X;

import com.facebookpay.offsite.models.message.OffsiteInitAvailabilityRequestKt;
import dalvik.annotation.optimization.NeverInline;
import java.util.Map;

/* renamed from: X.8pj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C186278pj extends C0JW {

    /* renamed from: $t */
    public final int f407$t;
    public Object A00;

    public C186278pj(C45441zC c45441zC) {
        this.f407$t = 3;
        this.A00 = c45441zC;
    }

    @NeverInline
    public static boolean A00(int i, Object obj) {
        return (obj instanceof C186278pj) && ((C186278pj) obj).f407$t == i;
    }

    public final C56266RzI A01(C6XB c6xb) {
        return (C56266RzI) ((Map) this.A00).get(c6xb);
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0035  */
    /* JADX WARN: Removed duplicated region for block: B:34:? A[ADDED_TO_REGION, RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean equals(Object obj) {
        int i;
        int i2;
        switch (this.f407$t) {
            case 0:
                if (this == obj) {
                    return true;
                }
                i = 0;
                return A00(i, obj) && this.A00 == ((C186278pj) obj).A00;
            case 1:
                if (this == obj) {
                    return true;
                }
                i2 = 1;
                return A00(i2, obj) && C24750yX.areEqual(this.A00, ((C186278pj) obj).A00);
            case 2:
                if (this == obj) {
                    return true;
                }
                i2 = 2;
                if (A00(i2, obj)) {
                    return false;
                }
            case 3:
                if (this == obj) {
                    return true;
                }
                i2 = 3;
                if (A00(i2, obj)) {
                }
                break;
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
            default:
                if (this == obj) {
                    return true;
                }
                i = 7;
                if (A00(i, obj)) {
                    return false;
                }
        }
    }

    public int hashCode() {
        int iIntValue;
        String str;
        Object obj;
        switch (this.f407$t) {
            case 0:
                iIntValue = AnonymousClass001.A01(this.A00);
                switch (iIntValue) {
                    case 1:
                        str = "VISIBLE";
                        break;
                    case 2:
                        str = "INVISIBLE";
                        break;
                    default:
                        str = OffsiteInitAvailabilityRequestKt.DEFAULT_PARTNER_ID;
                        break;
                }
            case 2:
                obj = this.A00;
                if (obj == null) {
                    return 0;
                }
                return obj.hashCode();
            case 7:
                iIntValue = ((Number) this.A00).intValue();
                switch (iIntValue) {
                    case 1:
                        str = "THREAD_PIN_RESPONSE_TO_TOP_TAG";
                        break;
                    case 2:
                        str = "THREAD_SCROLL_TO_TOP_SELF_PROMPT_TAG";
                        break;
                    case 3:
                        str = "THREAD_SCROLL_TO_TOP_BOT_RESPONSE_TAG";
                        break;
                    case 4:
                        str = "THREAD_SCROLL_TO_TOP_BOT_COMPLETE_RESPONSE_TAG";
                        break;
                    default:
                        str = "THREAD_HEADER_TAG";
                        break;
                }
            default:
                obj = this.A00;
                return obj.hashCode();
        }
        return str.hashCode() + iIntValue;
    }

    public String toString() {
        StringBuilder sbA0k;
        String str;
        switch (this.f407$t) {
            case 3:
                sbA0k = AnonymousClass001.A0k();
                str = "TitleBarCustomTitleDynamicState(translationX=";
                break;
            case 4:
                sbA0k = AnonymousClass001.A0k();
                str = "GridLayoutStateUpdatedAction(layoutState=";
                break;
            default:
                return super.toString();
        }
        sbA0k.append(str);
        return AnonymousClass001.A0a(this.A00, sbA0k);
    }

    @NeverInline
    public C186278pj(InterfaceC21908AcS interfaceC21908AcS) {
        this.f407$t = 1;
        this.A00 = interfaceC21908AcS;
    }

    @NeverInline
    public C186278pj(int i, Map map) {
        this.f407$t = i;
        if (2 - i != 0) {
            C24750yX.A0G(map, 1);
        }
        this.A00 = map;
    }

    @NeverInline
    public C186278pj(Integer num, int i) {
        this.f407$t = i;
        C24750yX.A0G(num, 1);
        this.A00 = num;
    }

    public C186278pj(AbstractC198759aF abstractC198759aF) {
        this.f407$t = 4;
        this.A00 = abstractC198759aF;
    }
}
