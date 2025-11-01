package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import java.util.List;
import kotlin.jvm.functions.Function0;

/* renamed from: X.5A6, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C5A6 extends C0JW implements InterfaceC163557ke {
    public FbUserSession A00;
    public BTS A01;
    public MigColorScheme A02;
    public List A03;
    public Function0 A04;

    @Override // p000X.InterfaceC163557ke
    public boolean Bak(InterfaceC163557ke interfaceC163557ke) {
        return C24750yX.areEqual(interfaceC163557ke, this);
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C5A6) {
                C5A6 c5a6 = (C5A6) obj;
                if (!C24750yX.areEqual(this.A01, c5a6.A01) || !C24750yX.areEqual(this.A03, c5a6.A03) || !C24750yX.areEqual(this.A04, c5a6.A04) || !C24750yX.areEqual(this.A02, c5a6.A02) || !C24750yX.areEqual(this.A00, c5a6.A00)) {
                }
            }
            return false;
        }
        return true;
    }

    @Override // p000X.InterfaceC163557ke
    public long getId() {
        return 18L;
    }

    public int hashCode() {
        return C18N.A07(this.A00, AnonymousClass002.A03(this.A02, AnonymousClass002.A03(this.A04, AnonymousClass002.A03(this.A03, AnonymousClass001.A00(this.A01) * 31))));
    }
}
