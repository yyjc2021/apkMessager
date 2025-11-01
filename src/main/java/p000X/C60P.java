package p000X;

import com.facebook.fbservice.results.DataFetchDisposition;
import com.facebook.messaging.model.messages.MessagesCollection;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.user.model.User;
import java.util.List;

/* renamed from: X.60P, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C60P extends C0JW {
    public static final C60P A07 = new C60P(DataFetchDisposition.A0I, null, null, C60Q.A03, null, null, false);
    public final DataFetchDisposition A00;
    public final MessagesCollection A01;
    public final ThreadSummary A02;
    public final C60Q A03;
    public final User A04;
    public final List A05;
    public final boolean A06;

    public C60P(DataFetchDisposition dataFetchDisposition, MessagesCollection messagesCollection, ThreadSummary threadSummary, C60Q c60q, User user, List list, boolean z) {
        C24750yX.A0G(dataFetchDisposition, 5);
        this.A04 = user;
        this.A02 = threadSummary;
        this.A01 = messagesCollection;
        this.A05 = list;
        this.A00 = dataFetchDisposition;
        this.A06 = z;
        this.A03 = c60q;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C60P) {
                C60P c60p = (C60P) obj;
                if (!C24750yX.areEqual(this.A04, c60p.A04) || !C24750yX.areEqual(this.A02, c60p.A02) || !C24750yX.areEqual(this.A01, c60p.A01) || !C24750yX.areEqual(this.A05, c60p.A05) || !C24750yX.areEqual(this.A00, c60p.A00) || this.A06 != c60p.A06 || !C24750yX.areEqual(this.A03, c60p.A03)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C18N.A07(this.A03, AbstractC56782gY.A01(AnonymousClass002.A03(this.A00, ((((((AnonymousClass001.A00(this.A04) * 31) + AnonymousClass001.A00(this.A02)) * 31) + AnonymousClass001.A00(this.A01)) * 31) + AbstractC93734aB.A02(this.A05)) * 31), this.A06));
    }
}
