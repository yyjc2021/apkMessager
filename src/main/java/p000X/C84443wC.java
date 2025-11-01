package p000X;

import com.facebook.messaging.threadview.scheme.interfaces.ThreadViewColorScheme;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.orca.R$color.C01872;
import com.facebook.orca.R$drawable.C01903;

/* renamed from: X.3wC */
/* loaded from: classes3.dex */
public final class C84443wC {
    public volatile ThreadViewColorScheme A00;
    public volatile ThreadViewColorScheme A01;

    /* JADX WARN: Removed duplicated region for block: B:29:0x001b  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0071  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x007f A[RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final ThreadViewColorScheme A00() {
        ThreadViewColorScheme threadViewColorScheme;
        MigColorScheme migColorScheme = (MigColorScheme) AbstractC272018e.A05(66204);
        if (this.A00 != null) {
            ThreadViewColorScheme threadViewColorScheme2 = this.A00;
            if (C24750yX.areEqual(migColorScheme, threadViewColorScheme2 != null ? threadViewColorScheme2.A0E : null)) {
                threadViewColorScheme = this.A00;
                if (threadViewColorScheme == null) {
                }
            }
        } else if (migColorScheme != null) {
            int iB7V = migColorScheme.B7V();
            int iAz7 = migColorScheme.Az7();
            int iA00 = AbstractC53852aZ.A00(migColorScheme, 872415231);
            this.A00 = new ThreadViewColorScheme(migColorScheme, "DARK_SCHEME", iB7V, C01872._name_removed__res_0x7f1800c4, AbstractC53852aZ.A00(migColorScheme, migColorScheme.BHB()), AbstractC43351vP.A05(migColorScheme.BCJ(), migColorScheme.BHB()), AbstractC43351vP.A05(migColorScheme.AbE(), migColorScheme.BHB()), AbstractC53852aZ.A00(migColorScheme, 1476395007), iAz7, 1476395007, migColorScheme.BCk(), -16777216, -1, -16777216, C01903.threadname_foreground_dark, iA00);
            threadViewColorScheme = this.A00;
            if (threadViewColorScheme == null) {
                return threadViewColorScheme;
            }
            C24750yX.A08();
        } else {
            C2N6.A07(migColorScheme, "migColorScheme");
        }
        throw C0RU.createAndThrow();
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x001b  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x006a  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0078 A[RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final ThreadViewColorScheme A01() {
        ThreadViewColorScheme threadViewColorScheme;
        MigColorScheme migColorScheme = (MigColorScheme) AbstractC272018e.A05(66205);
        if (this.A01 != null) {
            ThreadViewColorScheme threadViewColorScheme2 = this.A01;
            if (C24750yX.areEqual(migColorScheme, threadViewColorScheme2 != null ? threadViewColorScheme2.A0E : null)) {
                threadViewColorScheme = this.A01;
                if (threadViewColorScheme == null) {
                }
            }
        } else if (migColorScheme != null) {
            int iB7V = migColorScheme.B7V();
            int iAz7 = migColorScheme.Az7();
            int iAz72 = migColorScheme.Az7();
            this.A01 = new ThreadViewColorScheme(migColorScheme, "LIGHT_SCHEME", iB7V, C01872._name_removed__res_0x7f1801d6, AbstractC53852aZ.A00(migColorScheme, migColorScheme.BHB()), AbstractC43351vP.A05(migColorScheme.BCJ(), migColorScheme.BHB()), AbstractC43351vP.A05(migColorScheme.AbE(), migColorScheme.BHB()), -1, iAz7, 855638016, migColorScheme.BCk(), -1, -16777216, -1, C01903.threadname_foreground, iAz72);
            threadViewColorScheme = this.A01;
            if (threadViewColorScheme == null) {
                return threadViewColorScheme;
            }
            C24750yX.A08();
        } else {
            C2N6.A07(migColorScheme, "migColorScheme");
        }
        throw C0RU.createAndThrow();
    }
}
