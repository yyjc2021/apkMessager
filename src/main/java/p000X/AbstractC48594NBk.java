package p000X;

/* renamed from: X.NBk, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public abstract class AbstractC48594NBk {
    public static final C153087Dz A01 = new C153087Dz("server_sync/");
    public static final C153087Dz A00 = new C153087Dz("last_update_time_ms");

    public static final C153087Dz A00(EnumC142416lP enumC142416lP) {
        C24750yX.A0G(enumC142416lP, 0);
        C4JC c4jcA06 = A01.A06(AbstractC10760Rg.A0M(enumC142416lP.name(), '/')).A06(A00.A01());
        C24750yX.A0C(c4jcA06);
        return (C153087Dz) c4jcA06;
    }
}
