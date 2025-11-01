package p000X;

import java.io.File;

/* renamed from: X.1Rh */
/* loaded from: classes2.dex */
public final class C31131Rh extends AbstractC88424Ab implements C4FV {
    public boolean A00;
    public final C0M4 A02 = new C271918d(16852);
    public final C0M4 A03 = new C271818c(65950);
    public final C0M4 A01 = new C271818c(163923);

    public static SAD A00(C31131Rh c31131Rh) {
        return (SAD) c31131Rh.A01.get();
    }

    @Override // p000X.C4FV
    public boolean Bc6(File file) {
        if (this.A00) {
            return A00(this).Bc6(file);
        }
        return false;
    }

    @Override // p000X.C4FV
    public void DBy(File file) {
        String str;
        if (((InterfaceC76443fK) this.A03.get()).isEnabled()) {
            if (!this.A00) {
                boolean zDG6 = ((C58812ki) this.A02.get()).DG6();
                this.A00 = zDG6;
                str = zDG6 ? "CloudSeederNetworkTracer disabled due to network info collector disabled" : "CloudSeederNetworkTracer disabled due to Liger load failure";
            }
            A00(this).DBy(file);
            return;
        }
        C18960nH.A0F("LazyInjectableTransientNetworkDataCollector", str);
    }

    @Override // p000X.C4FV
    public void DDF(File file) {
        if (this.A00) {
            A00(this).DDF(file);
        }
    }
}
