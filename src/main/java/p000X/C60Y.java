package p000X;

import com.facebook.messaging.model.messages.MessagesCollection;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.user.model.User;
import java.util.List;

/* renamed from: X.60Y */
/* loaded from: classes4.dex */
public final class C60Y extends C0JW {
    public static final C60Y A09 = new C60Y(null, null, C60Q.A03, null, C33901cz.A01, null, 0, false, false);
    public final int A00;
    public final MessagesCollection A01;
    public final ThreadSummary A02;
    public final C60Q A03;
    public final User A04;
    public final C33901cz A05;
    public final List A06;
    public final boolean A07;
    public final boolean A08;

    public C60Y(MessagesCollection messagesCollection, ThreadSummary threadSummary, C60Q c60q, User user, C33901cz c33901cz, List list, int i, boolean z, boolean z2) {
        C24750yX.A0G(c60q, 8);
        this.A02 = threadSummary;
        this.A04 = user;
        this.A01 = messagesCollection;
        this.A06 = list;
        this.A00 = i;
        this.A08 = z;
        this.A07 = z2;
        this.A03 = c60q;
        this.A05 = c33901cz;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C60Y) {
                C60Y c60y = (C60Y) obj;
                if (!C24750yX.areEqual(this.A02, c60y.A02) || !C24750yX.areEqual(this.A04, c60y.A04) || !C24750yX.areEqual(this.A01, c60y.A01) || !C24750yX.areEqual(this.A06, c60y.A06) || this.A00 != c60y.A00 || this.A08 != c60y.A08 || this.A07 != c60y.A07 || !C24750yX.areEqual(this.A03, c60y.A03) || !C24750yX.areEqual(this.A05, c60y.A05)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C18N.A07(this.A05, AnonymousClass002.A03(this.A03, AbstractC56782gY.A01(AbstractC56782gY.A01(((((((((AnonymousClass001.A00(this.A02) * 31) + AnonymousClass001.A00(this.A04)) * 31) + AnonymousClass001.A00(this.A01)) * 31) + AbstractC93734aB.A02(this.A06)) * 31) + this.A00) * 31, this.A08), this.A07)));
    }

    public C60Y() {
        this(null, null, C60Q.A03, null, C33901cz.A01, null, 0, false, false);
    }
}
