package p000X;

import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.user.model.User;
import com.facebook.xapp.messaging.capability.vector.Capabilities;
import com.google.common.collect.ImmutableList;
import redex.C$StoreFenceHelper;

/* renamed from: X.Es0 */
/* loaded from: classes7.dex */
public final class C31753Es0 extends C0JW {
    public static final C31753Es0 A07;
    public ThreadSummary A00;
    public User A01;
    public Capabilities A02;
    public Capabilities A03;
    public C33901cz A04;
    public C31759Es8 A05;
    public ImmutableList A06;

    static {
        ImmutableList immutableListA0c = C18N.A0c();
        Capabilities capabilities = C5TE.A06;
        C33901cz c33901cz = C33901cz.A01;
        C24750yX.A0D(c33901cz);
        C31759Es8 c31759Es8 = C31759Es8.A02;
        C18O.A1O(capabilities, 4, c31759Es8);
        C31753Es0 c31753Es0 = new C31753Es0();
        c31753Es0.A00 = null;
        c31753Es0.A01 = null;
        c31753Es0.A06 = immutableListA0c;
        c31753Es0.A02 = capabilities;
        c31753Es0.A04 = c33901cz;
        c31753Es0.A05 = c31759Es8;
        c31753Es0.A03 = capabilities;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        A07 = c31753Es0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C31753Es0) {
                C31753Es0 c31753Es0 = (C31753Es0) obj;
                if (!C24750yX.areEqual(this.A00, c31753Es0.A00) || !C24750yX.areEqual(this.A01, c31753Es0.A01) || !C24750yX.areEqual(this.A06, c31753Es0.A06) || !C24750yX.areEqual(this.A02, c31753Es0.A02) || !C24750yX.areEqual(this.A04, c31753Es0.A04) || !C24750yX.areEqual(this.A05, c31753Es0.A05)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C18N.A07(this.A05, AnonymousClass002.A03(this.A04, AnonymousClass002.A03(this.A02, AnonymousClass002.A03(this.A06, ((AnonymousClass001.A00(this.A00) * 31) + AbstractC93734aB.A02(this.A01)) * 31))));
    }
}
