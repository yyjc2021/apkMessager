package p000X;

/* loaded from: classes10.dex */
public abstract class QMI {
    public static final QMI A00 = C51396OsS.A00;
    public static final QMI A02 = C51398OsU.A00;
    public static final QMI A01 = C51397OsT.A00;

    public int A00(EnumC56738STv enumC56738STv, int i) {
        if (this instanceof C51398OsU) {
            if (enumC56738STv == EnumC56738STv.A02) {
                return 0;
            }
        } else {
            if (!(this instanceof C51397OsT)) {
                return i / 2;
            }
            if (enumC56738STv != EnumC56738STv.A02) {
                return 0;
            }
        }
        return i;
    }
}
