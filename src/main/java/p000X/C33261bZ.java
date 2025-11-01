package p000X;

import com.facebook.mig.scheme.interfaces.MigColorScheme;

/* renamed from: X.1bZ */
/* loaded from: classes2.dex */
public final class C33261bZ {
    public final C0M4 A03 = new C271818c(16650);
    public final C0M4 A01 = new C271818c(16708);
    public final C0M4 A02 = new C271818c(67552);
    public Boolean A00 = null;

    public MigColorScheme A00() {
        C0M4 c0m4;
        Boolean bool = this.A00;
        if (bool != null) {
            if (bool.booleanValue()) {
                c0m4 = this.A02;
            }
            return (MigColorScheme) c0m4.get();
        }
        this.A00 = false;
        c0m4 = this.A03;
        return (MigColorScheme) c0m4.get();
    }
}
