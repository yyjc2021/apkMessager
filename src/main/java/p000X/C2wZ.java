package p000X;

/* renamed from: X.2wZ */
/* loaded from: classes2.dex */
public abstract class C2wZ {
    /* JADX WARN: Removed duplicated region for block: B:61:0x003c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final boolean A00(C41321rL c41321rL, String str, String str2) {
        boolean z;
        C24750yX.A0G(c41321rL, 0);
        if (str2 == null || str2.length() == 0 || str == null || str.length() == 0) {
            return false;
        }
        boolean z2 = c41321rL.A05() || (c41321rL.A05() && c41321rL.A08());
        boolean zA08 = c41321rL.A08();
        if (AbstractC18130li.A0V(str, ".", false)) {
            z = AbstractC18130li.A0V(str, " ", false) ? false : true;
        }
        if (!zA08 ? !z : !(C24750yX.A0W("@", 1, str) || z)) {
            if (!C18N.A1X(C41321rL.A01(c41321rL), 36324423913068077L) && !str.equals(str2)) {
                return false;
            }
        }
        return z2;
    }
}
