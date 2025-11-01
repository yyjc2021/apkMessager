package p000X;

/* renamed from: X.3EZ, reason: invalid class name */
/* loaded from: classes2.dex */
public abstract class C3EZ {
    public static String A00(Integer num) {
        switch (num.intValue()) {
            case 1:
                return "COMMERCE_PAGE_TYPE_BANK";
            case 2:
                return "COMMERCE_PAGE_TYPE_BUSINESS";
            case 3:
                return "COMMERCE_PAGE_TYPE_RIDE_SHARE";
            case 4:
                return "COMMERCE_PAGE_TYPE_UNKNOWN";
            case 5:
                return "COMMERCE_PAGE_TYPE_MESSENGER_EXTENSION";
            default:
                return "COMMERCE_PAGE_TYPE_AGENT";
        }
    }
}
