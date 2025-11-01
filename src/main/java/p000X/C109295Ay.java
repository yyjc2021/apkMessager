package p000X;

import com.facebook.mig.scheme.interfaces.MigColorScheme;
import redex.C$StoreFenceHelper;

/* renamed from: X.5Ay, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C109295Ay implements InterfaceC165347no {
    public MigColorScheme A00;
    public Integer A01;
    public String A02;

    public static C109295Ay A00(MigColorScheme migColorScheme) {
        C109295Ay c109295Ay = new C109295Ay();
        c109295Ay.A00 = migColorScheme;
        c109295Ay.A01 = null;
        c109295Ay.A02 = "";
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c109295Ay;
    }

    @Override // p000X.InterfaceC162277iT
    public boolean Bam(InterfaceC162277iT interfaceC162277iT) {
        return interfaceC162277iT instanceof C109295Ay;
    }
}
