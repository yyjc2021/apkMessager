package p000X;

import com.facebook.secure.strictmodedi.StrictModeDI;
import kotlin.jvm.functions.Function0;

/* loaded from: classes9.dex */
public final class MZX {
    public InterfaceC30062E6z A00;
    public AnonymousClass473 A01;
    public Integer A02;
    public Function0 A03;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof MZX) {
                MZX mzx = (MZX) obj;
                if (!C24750yX.areEqual(this.A01, mzx.A01) || this.A02 != mzx.A02 || !C24750yX.areEqual(this.A00, mzx.A00) || !C24750yX.areEqual(this.A03, mzx.A03)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        int iA06 = C18N.A06(this.A01);
        Integer num = this.A02;
        return C18N.A07(this.A03, AnonymousClass002.A03(this.A00, AbstractC36440HSv.A0A(num, AbstractC48468N6i.A01(num), iA06)));
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("CdsBottomSheetOpenContainerArgs(foaUserSession=");
        sbA0k.append(this.A01);
        sbA0k.append(", keyboardMode=");
        Integer num = this.A02;
        sbA0k.append(num != null ? AbstractC48468N6i.A01(num) : StrictModeDI.empty);
        sbA0k.append(", args=");
        sbA0k.append(this.A00);
        sbA0k.append(", contentFragmentCreator=");
        return AnonymousClass001.A0a(this.A03, sbA0k);
    }
}
