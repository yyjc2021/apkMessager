package p000X;

/* renamed from: X.CgZ, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public abstract class AbstractC26610CgZ {
    public static int A00(Integer num) {
        String str;
        int iIntValue = num.intValue();
        switch (iIntValue) {
            case 1:
                str = "SECONDARY";
                break;
            case 2:
                str = "SECONDARY_BORDERLESS";
                break;
            default:
                str = "PRIMARY";
                break;
        }
        return AbstractC22353AkE.A04(str, iIntValue);
    }
}
