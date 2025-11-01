package p000X;

import com.facebook.messaging.contacts.ranking.logging.RankingLoggingItem;

@Deprecated
/* renamed from: X.Gfb */
/* loaded from: classes7.dex */
public abstract class AbstractC34804Gfb implements InterfaceC36419HRz {
    public RankingLoggingItem A00;
    public boolean A01;
    public boolean A02;

    public void A01(boolean z) {
        if (this instanceof EYC) {
            ((EYC) this).A01 = z;
        } else if (this instanceof EYB) {
            ((EYB) this).A03 = z;
        } else {
            ((EYA) this).A05 = z;
        }
    }

    public boolean A02() {
        return this instanceof EYC ? ((EYC) this).A01 : this instanceof EYB ? ((EYB) this).A03 : ((EYA) this).A05;
    }

    public abstract boolean equals(Object obj);

    public abstract int hashCode();
}
