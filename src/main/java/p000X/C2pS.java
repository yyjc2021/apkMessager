package p000X;

import dalvik.annotation.optimization.NeverInline;
import java.util.Set;
import kotlin.Deprecated;

/* renamed from: X.2pS */
/* loaded from: classes2.dex */
public final class C2pS {
    public final C60842pM A00;
    public final EnumC60882pR A01;
    public final Set A02 = AnonymousClass001.A0x();

    @NeverInline
    public C2pS(C60842pM c60842pM, EnumC60882pR enumC60882pR) {
        this.A01 = enumC60882pR;
        this.A00 = c60842pM;
    }

    @Deprecated(message = "Use AppModuleManager#execute")
    public C60942pY A00() {
        return this.A00.A00(new C672232p(this.A01, null, null, this.A02, -1));
    }

    @NeverInline
    public final void A01(String str) {
        if (str == null || C24750yX.A0W("d_", 1, str)) {
            return;
        }
        this.A02.add(str);
    }
}
