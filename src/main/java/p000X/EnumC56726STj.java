package p000X;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.STj, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public abstract class EnumC56726STj {
    public static final /* synthetic */ EnumC56726STj[] A00 = {new SSc(0), new SSc(1), new SSc(2), new SSc(3), new SSc(4), new SSc(5), new SSc(6), new SSc(7)};

    /* JADX INFO: Fake field, exist only in values array */
    EnumC56726STj EF3;

    public EnumC56726STj(String str, int i) {
    }

    public static EnumC56726STj[] values() {
        return (EnumC56726STj[]) A00.clone();
    }

    /* JADX WARN: Removed duplicated region for block: B:22:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:23:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0013 A[ORIG_RETURN, RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean A00(int i, int i2) {
        int i3;
        int i4;
        int i5;
        boolean z;
        int i6;
        int i7;
        switch (((SSc) this).f3329$t) {
            case 0:
                i7 = i + i2;
                z = true;
                i6 = i7 & 1;
                if (i6 == 0) {
                    return false;
                }
                return z;
            case 1:
                z = true;
                i6 = i & 1;
                if (i6 == 0) {
                }
                break;
            case 2:
                i3 = i2 % 3;
                if (i3 == 0) {
                    return true;
                }
                break;
            case 3:
                i3 = (i + i2) % 3;
                if (i3 == 0) {
                }
                break;
            case 4:
                i4 = i / 2;
                i5 = i2 / 3;
                i7 = i4 + i5;
                z = true;
                i6 = i7 & 1;
                if (i6 == 0) {
                }
                break;
            case 5:
                i3 = (i * i2) % 6;
                if (i3 == 0) {
                }
                break;
            case 6:
                if ((i * i2) % 6 < 3) {
                    return true;
                }
                break;
            default:
                i4 = i + i2;
                i5 = (i * i2) % 3;
                i7 = i4 + i5;
                z = true;
                i6 = i7 & 1;
                if (i6 == 0) {
                }
                break;
        }
    }
}
