package p000X;

import com.google.common.collect.ImmutableList;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

/* renamed from: X.Oky */
/* loaded from: classes10.dex */
public final class C51148Oky extends AbstractC51147Okx {
    public final ImmutableList A00;
    public final String A01;

    public C51148Oky(String str, String str2, List list) {
        super(str);
        boolean zA1b = AbstractC165607oQ.A1b(list);
        if (!zA1b) {
            AbstractC116205dI.A05(zA1b);
            throw C0RU.createAndThrow();
        }
        this.A01 = str2;
        ImmutableList immutableListCopyOf = ImmutableList.copyOf((Collection) list);
        this.A00 = immutableListCopyOf;
        immutableListCopyOf.get(0);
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
                C51148Oky c51148Oky = (C51148Oky) obj;
                if (!AbstractC57752iI.A00(super.A00, ((AbstractC51147Okx) c51148Oky).A00) || !AbstractC57752iI.A00(this.A01, c51148Oky.A01) || !this.A00.equals(c51148Oky.A00)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C18N.A07(this.A00, (AnonymousClass001.A04(super.A00, 527) + C18P.A06(this.A01)) * 31);
    }

    @Override // p000X.AbstractC51147Okx
    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append(super.A00);
        sbA0k.append(": description=");
        sbA0k.append(this.A01);
        sbA0k.append(": values=");
        return AnonymousClass001.A0b(this.A00, sbA0k);
    }
}
