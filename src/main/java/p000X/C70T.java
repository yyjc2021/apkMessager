package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.xapp.messaging.capability.vector.Capabilities;
import com.facebook.xapp.messaging.composer.event.ComposerEvent;
import java.util.Collections;
import java.util.Set;

/* renamed from: X.70T, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C70T {
    public static volatile InterfaceC162997jj A09;
    public final int A00;
    public final int A01;
    public final int A02;
    public final int A03;
    public final AbstractC187468rq A04;
    public final ComposerEvent A05;
    public final ComposerEvent A06;
    public final InterfaceC162997jj A07;
    public final Set A08;

    public C70T(AbstractC187468rq abstractC187468rq, InterfaceC162997jj interfaceC162997jj, ComposerEvent composerEvent, ComposerEvent composerEvent2, Set set, int i, int i2, int i3, int i4) {
        this.A05 = composerEvent;
        this.A00 = i;
        this.A04 = abstractC187468rq;
        this.A01 = i2;
        this.A02 = i3;
        this.A06 = composerEvent2;
        this.A07 = interfaceC162997jj;
        this.A03 = i4;
        this.A08 = Collections.unmodifiableSet(set);
    }

    public InterfaceC162997jj A00() {
        if (this.A08.contains("isReallyNeededProvider")) {
            return this.A07;
        }
        if (A09 == null) {
            synchronized (this) {
                if (A09 == null) {
                    A09 = new InterfaceC162997jj() { // from class: X.7dR
                        @Override // p000X.InterfaceC162997jj
                        public boolean BaR(FbUserSession fbUserSession, Capabilities capabilities) {
                            return true;
                        }
                    };
                }
            }
        }
        return A09;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C70T) {
                C70T c70t = (C70T) obj;
                if (!C24750yX.areEqual(this.A05, c70t.A05) || this.A00 != c70t.A00 || !C24750yX.areEqual(this.A04, c70t.A04) || this.A01 != c70t.A01 || this.A02 != c70t.A02 || !C24750yX.areEqual(this.A06, c70t.A06) || !C24750yX.areEqual(A00(), c70t.A00()) || this.A03 != c70t.A03) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return (C2N6.A04(A00(), C2N6.A04(this.A06, (((C2N6.A04(this.A04, (C2N6.A03(this.A05) * 31) + this.A00) * 31) + this.A01) * 31) + this.A02)) * 31) + this.A03;
    }
}
