package p000X;

/* renamed from: X.Asc, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public abstract class AbstractC22844Asc {
    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public static final EnumC25910CJi A00(EnumC25910CJi enumC25910CJi, String str) {
        C24750yX.A0G(enumC25910CJi, 1);
        if (str != null) {
            switch (str.hashCode()) {
                case -1881872635:
                    if (str.equals("stretch")) {
                        return EnumC25910CJi.STRETCH;
                    }
                    break;
                case -1364013995:
                    if (str.equals("center")) {
                        return EnumC25910CJi.CENTER;
                    }
                    break;
                case 100571:
                    if (str.equals("end")) {
                        return EnumC25910CJi.FLEX_END;
                    }
                    break;
                case 109757538:
                    if (str.equals("start")) {
                        return EnumC25910CJi.FLEX_START;
                    }
                    break;
            }
        }
        return enumC25910CJi;
    }
}
