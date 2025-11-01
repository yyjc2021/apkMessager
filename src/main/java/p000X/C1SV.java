package p000X;

import com.facebook.msys.mci.AccountSession;
import com.facebook.msys.mci.AuthData;
import java.io.File;
import java.util.Map;

/* renamed from: X.1SV */
/* loaded from: classes2.dex */
public final class C1SV {
    public C4GH A00;
    public C1SS A01;
    public AccountSession A02;
    public AuthData A03;
    public String A04;
    public final C1SU A05;
    public final C1SZ A06;
    public final Boolean A07;
    public final Boolean A08;
    public final Boolean A09;
    public final String A0A;
    public final String A0B;
    public final boolean A0C;
    public final boolean A0D;
    public final boolean A0E;
    public final boolean A0F;
    public final boolean A0G;
    public final boolean A0H;
    public final boolean A0I;
    public final boolean A0J;

    public C1SV(C1SU c1su, C4GH c4gh, C1SS c1ss, AccountSession accountSession, AuthData authData, Boolean bool, Boolean bool2, String str, String str2, boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, boolean z7, boolean z8) {
        this.A02 = accountSession;
        this.A03 = authData;
        str = str == null ? AbstractC10760Rg.A0Z("msys_database_", authData.getFacebookUserID()) : str;
        this.A04 = str;
        this.A01 = c1ss;
        File databasePath = c1ss.A07.getDatabasePath(str);
        File parentFile = databasePath.getParentFile();
        if (parentFile == null) {
            C1RM.A00(parentFile);
            throw C0RU.createAndThrow();
        }
        parentFile.mkdirs();
        this.A0A = C1SX.A00(databasePath);
        this.A00 = c4gh;
        this.A0F = z3;
        this.A0E = true;
        this.A09 = Boolean.valueOf(z7);
        this.A05 = c1su;
        this.A0B = str2;
        this.A07 = bool;
        this.A0G = z4;
        this.A0H = z5;
        this.A08 = bool2;
        this.A0I = z6;
        this.A0J = z8;
        this.A0C = z;
        this.A0D = z2;
        C1SZ c1sz = new C1SZ();
        this.A06 = c1sz;
        Map map = c1sz.A00;
        map.put("COURIER_ENABLED", false);
        map.put("COURIER_CQL_ENABLED", false);
        map.put("RO_THREADS", 0);
        map.put("RW_THREADS", 0);
    }
}
