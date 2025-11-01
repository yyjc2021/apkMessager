package p000X;

import com.facebook.mig.scheme.interfaces.MigColorScheme;

/* renamed from: X.CvL */
/* loaded from: classes6.dex */
public final class C27452CvL {
    public final C273418w A00 = AbstractC165607oQ.A0M();

    /* JADX WARN: Removed duplicated region for block: B:37:0x003a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final C5D2 A00(MigColorScheme migColorScheme, Integer num, boolean z) {
        EnumC34131dQ enumC34131dQ;
        C24750yX.A0G(migColorScheme, 2);
        if (num == null) {
            enumC34131dQ = EnumC34131dQ.A66;
        } else {
            int iIntValue = num.intValue();
            if (iIntValue == 1) {
                enumC34131dQ = EnumC34131dQ.A0R;
            } else if (iIntValue == 2) {
                enumC34131dQ = EnumC34131dQ.A0N;
            } else if (iIntValue == 3) {
                enumC34131dQ = EnumC34131dQ.A0J;
            }
        }
        return AbstractC27714D0z.A01("", AbstractC165617oR.A0D(this.A00).A04(enumC34131dQ), migColorScheme.BCP(), z ? migColorScheme.AYk() : migColorScheme.Ask());
    }
}
