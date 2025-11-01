package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import java.util.Arrays;

/* renamed from: X.Ar4, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C22753Ar4 {
    public final int A00;
    public final int A01;
    public final int A02;
    public final FbUserSession A03;
    public final EnumC41021qm A04;
    public final C42271tO A05;
    public final MigColorScheme A06;
    public final String A07;

    public C22753Ar4(FbUserSession fbUserSession, EnumC41021qm enumC41021qm, C42271tO c42271tO, MigColorScheme migColorScheme, String str, int i, int i2, int i3) {
        this.A07 = str;
        this.A03 = fbUserSession;
        this.A06 = migColorScheme;
        this.A05 = c42271tO;
        this.A02 = i;
        this.A01 = i2;
        this.A04 = enumC41021qm;
        this.A00 = i3;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && (obj instanceof C22753Ar4)) {
                C22753Ar4 c22753Ar4 = (C22753Ar4) obj;
                if (C24750yX.areEqual(this.A07, c22753Ar4.A07)) {
                    FbUserSession fbUserSession = this.A03;
                    FbUserSession fbUserSession2 = c22753Ar4.A03;
                    if (fbUserSession != null) {
                        if (fbUserSession.equals(fbUserSession2)) {
                        }
                    } else if (fbUserSession2 != null) {
                        return false;
                    }
                    MigColorScheme migColorScheme = this.A06;
                    MigColorScheme migColorScheme2 = c22753Ar4.A06;
                    if (migColorScheme != null) {
                        if (!migColorScheme.equals(migColorScheme2)) {
                            return false;
                        }
                    } else if (migColorScheme2 != null) {
                        return false;
                    }
                    C42271tO c42271tO = this.A05;
                    C42271tO c42271tO2 = c22753Ar4.A05;
                    if (c42271tO != null) {
                        if (!c42271tO.equals(c42271tO2)) {
                            return false;
                        }
                    } else if (c42271tO2 != null) {
                        return false;
                    }
                    if (this.A02 == c22753Ar4.A02 && this.A01 == c22753Ar4.A01) {
                        EnumC41021qm enumC41021qm = this.A04;
                        EnumC41021qm enumC41021qm2 = c22753Ar4.A04;
                        if (enumC41021qm != null) {
                            if (!enumC41021qm.equals(enumC41021qm2)) {
                                return false;
                            }
                        } else if (enumC41021qm2 != null) {
                            return false;
                        }
                        if (this.A00 != c22753Ar4.A00) {
                            return false;
                        }
                    }
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.A07, this.A03, this.A06, this.A05, Integer.valueOf(this.A02), Integer.valueOf(this.A01), this.A04, Integer.valueOf(this.A00), getClass()});
    }
}
