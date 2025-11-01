package p000X;

import com.facebook.inject.FbInjector;

/* renamed from: X.4dd */
/* loaded from: classes4.dex */
public final class C95514dd extends AbstractC23570vN {
    @Override // p000X.InterfaceC09380Kk
    public String getName() {
        return "SharedPrefsANRFixer";
    }

    @Override // p000X.InterfaceC09380Kk
    public void init() {
        if (AbstractC93734aB.A0T(this) != null) {
            AbstractC93744aC.A17(FbInjector.A00());
            if ((C18N.A1X(C1CO.A08(), 36316787468480170L) || C18N.A1X(AbstractC93764aE.A0K(), 36316787464679043L)) && AbstractC96574fi.A04()) {
                if (C18N.A1X(AbstractC93764aE.A0K(), 36316787468480170L)) {
                    new R4Z(this).A01();
                } else {
                    new C96614fm(this).A01();
                }
            }
        }
    }
}
