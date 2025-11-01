package p000X;

import com.facebook.messaging.notify.logging.conditionalworkerimpl.PushSettingsReporter;

/* renamed from: X.GfE */
/* loaded from: classes7.dex */
public final class C34782GfE implements InterfaceC162087iA {
    public final PushSettingsReporter A00 = (PushSettingsReporter) C272118f.A01(98464);

    @Override // p000X.InterfaceC162087iA
    public boolean CtB(C51K c51k) {
        C24750yX.A0G(c51k, 0);
        if (!c51k.A01()) {
            return false;
        }
        PushSettingsReporter pushSettingsReporter = this.A00;
        pushSettingsReporter.A00();
        pushSettingsReporter.A01();
        return true;
    }
}
