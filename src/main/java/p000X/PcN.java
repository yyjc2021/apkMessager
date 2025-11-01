package p000X;

import com.google.common.collect.ImmutableList;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

/* loaded from: classes10.dex */
public final class PcN extends AbstractC54207QyL {
    public final ImmutableList A00;
    public final String A01;

    @Deprecated
    public final String A02;

    public PcN(String str, String str2, List list) {
        super(str);
        AbstractC116205dI.A05(AbstractC165607oQ.A1b(list));
        this.A01 = str2;
        ImmutableList immutableListCopyOf = ImmutableList.copyOf((Collection) list);
        this.A00 = immutableListCopyOf;
        this.A02 = (String) C18N.A0p(immutableListCopyOf);
    }

    public static ArrayList A00(String str) {
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        try {
            int length = str.length();
            if (length >= 10) {
                AbstractC50866Og1.A1S(str, arrayListA0t, 0, 4);
                AbstractC50866Og1.A1S(str, arrayListA0t, 5, 7);
                AbstractC50866Og1.A1S(str, arrayListA0t, 8, 10);
                return arrayListA0t;
            }
            if (length >= 7) {
                AbstractC50866Og1.A1S(str, arrayListA0t, 0, 4);
                AbstractC50866Og1.A1S(str, arrayListA0t, 5, 7);
                return arrayListA0t;
            }
            if (length >= 4) {
                AbstractC50866Og1.A1S(str, arrayListA0t, 0, 4);
            }
            return arrayListA0t;
        } catch (NumberFormatException unused) {
            return AnonymousClass001.A0t();
        }
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && getClass() == obj.getClass()) {
                PcN pcN = (PcN) obj;
                if (!AbstractC57752iI.A00(super.A00, ((AbstractC54207QyL) pcN).A00) || !AbstractC57752iI.A00(this.A01, pcN.A01) || !this.A00.equals(pcN.A00)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C18N.A07(this.A00, (AnonymousClass001.A04(super.A00, 527) + C18P.A06(this.A01)) * 31);
    }

    @Override // p000X.AbstractC54207QyL
    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append(super.A00);
        sbA0k.append(": description=");
        sbA0k.append(this.A01);
        sbA0k.append(": values=");
        return AnonymousClass001.A0b(this.A00, sbA0k);
    }
}
