package p000X;

import com.facebook.fbservice.results.DataFetchDisposition;
import com.facebook.messaging.model.messages.MessagesCollection;
import com.facebook.messaging.model.threads.ThreadCustomization;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.user.model.User;
import java.util.List;

/* renamed from: X.60U */
/* loaded from: classes4.dex */
public final class C60U extends C0JW {
    public static final C60U A0A = new C60U(DataFetchDisposition.A0I, null, null, null, C60Y.A09, null, C33901cz.A01, C60V.A00, null, false);
    public final DataFetchDisposition A00;
    public final MessagesCollection A01;
    public final ThreadCustomization A02;
    public final ThreadSummary A03;
    public final C60Y A04;
    public final User A05;
    public final C33901cz A06;
    public final C60X A07;
    public final List A08;
    public final boolean A09;

    public C60U(DataFetchDisposition dataFetchDisposition, MessagesCollection messagesCollection, ThreadCustomization threadCustomization, ThreadSummary threadSummary, C60Y c60y, User user, C33901cz c33901cz, C60X c60x, List list, boolean z) {
        C24750yX.A0G(dataFetchDisposition, 7);
        this.A05 = user;
        this.A03 = threadSummary;
        this.A07 = c60x;
        this.A01 = messagesCollection;
        this.A08 = list;
        this.A09 = z;
        this.A00 = dataFetchDisposition;
        this.A02 = threadCustomization;
        this.A04 = c60y;
        this.A06 = c33901cz;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C60U) {
                C60U c60u = (C60U) obj;
                if (!C24750yX.areEqual(this.A05, c60u.A05) || !C24750yX.areEqual(this.A03, c60u.A03) || !C24750yX.areEqual(this.A07, c60u.A07) || !C24750yX.areEqual(this.A01, c60u.A01) || !C24750yX.areEqual(this.A08, c60u.A08) || this.A09 != c60u.A09 || !C24750yX.areEqual(this.A00, c60u.A00) || !C24750yX.areEqual(this.A02, c60u.A02) || !C24750yX.areEqual(this.A04, c60u.A04) || !C24750yX.areEqual(this.A06, c60u.A06)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C18N.A07(this.A06, AnonymousClass002.A03(this.A04, (AnonymousClass002.A03(this.A00, AbstractC56782gY.A01((((AnonymousClass002.A03(this.A07, ((AnonymousClass001.A00(this.A05) * 31) + AnonymousClass001.A00(this.A03)) * 31) + AnonymousClass001.A00(this.A01)) * 31) + AnonymousClass001.A00(this.A08)) * 31, this.A09)) + AbstractC93734aB.A02(this.A02)) * 31));
    }
}
