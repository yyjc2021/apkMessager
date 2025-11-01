package p000X;

import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.orca.R$drawable.C01892;

/* renamed from: X.6DG */
/* loaded from: classes4.dex */
public final class C6DG {
    public final C0K4 A00 = AnonymousClass016.A01(C6DH.A00);
    public final C1Ae A01;

    public C6DG(C1Ae c1Ae) {
        this.A01 = c1Ae;
    }

    public String A00(int i) {
        int iA05;
        if (i == 10 || i == 11) {
            boolean zA01 = C0BV.A01(((MigColorScheme) AbstractC93744aC.A0f(this.A01, 66203)).BHB());
            iA05 = C01892.msgr_ic_placeholder_woman_36;
            if (zA01) {
                iA05 = C01892.msgr_ic_placeholder_woman_36_dark;
            }
        } else {
            iA05 = i != 15 ? C01892.default_avatar_neutral : ((C45761zk) C272118f.A01(16710)).A05(EnumC34131dQ.A5w, EnumC45771zl.SIZE_32);
        }
        String string = C0CP.A00(iA05).toString();
        C24750yX.A0C(string);
        return string;
    }
}
