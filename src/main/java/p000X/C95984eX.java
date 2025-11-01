package p000X;

import com.facebook.fixie.fixes.acodec.ACodecFixer$NativeImpl;
import com.facebook.inject.FbInjector;

/* renamed from: X.4eX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C95984eX extends AbstractC23570vN {
    @Override // p000X.InterfaceC09380Kk
    public String getName() {
        return "ACodecFixer";
    }

    @Override // p000X.InterfaceC09380Kk
    public void init() {
        AbstractC93734aB.A0T(this).getClass();
        AbstractC93744aC.A17(FbInjector.A00());
        if (C18N.A1X(C1CO.A08(), 36316787467824801L)) {
            C18960nH.A0F("Fixie/ACodecFixer", "Enable ACodec Hooks");
            ACodecFixer$NativeImpl.install(AnonymousClass001.A1N(C18N.A1X(AbstractC93764aE.A0K(), 36316787467890338L) ? 1 : 0));
        }
    }
}
