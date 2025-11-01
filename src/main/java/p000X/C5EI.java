package p000X;

import android.view.View;
import com.facebook.mig.scheme.interfaces.MigColorScheme;

/* renamed from: X.5EI, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C5EI implements InterfaceC162267iS {
    public View.OnClickListener A00;
    public MigColorScheme A01;
    public String A02;

    @Override // p000X.InterfaceC162267iS
    public boolean Bal(InterfaceC162267iS interfaceC162267iS) {
        if (!C24750yX.areEqual(AbstractC93734aB.A0z(interfaceC162267iS, 0), C5EI.class)) {
            return false;
        }
        C5EI c5ei = (C5EI) interfaceC162267iS;
        return C24750yX.areEqual(this.A02, c5ei.A02) && C24750yX.areEqual(this.A01, c5ei.A01) && C24750yX.areEqual(this.A00, c5ei.A00);
    }
}
