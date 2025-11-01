package p000X;

import com.facebook.messaging.contacts.ranking.logging.RankingLoggingItem;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.search.constants.DataSourceIdentifier;
import com.facebook.user.model.User;

/* loaded from: classes7.dex */
public final class GwL implements E8P {

    /* renamed from: $t */
    public final int f1946$t;
    public final int A00;
    public final int A01;
    public final int A02;
    public final Object A03;
    public final Object A04;
    public final Object A05;
    public final Object A06;
    public final Object A07;
    public final Object A08;

    public GwL(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, int i, int i2, int i3, int i4) {
        this.f1946$t = i4;
        this.A04 = obj3;
        this.A08 = obj2;
        this.A00 = i;
        this.A01 = i2;
        this.A07 = obj5;
        this.A05 = obj6;
        this.A02 = i3;
        this.A03 = obj4;
        this.A06 = obj;
    }

    @Override // p000X.E8P
    public final void BuG(boolean z) {
        int i = this.f1946$t;
        InterfaceC36398HQy interfaceC36398HQy = (InterfaceC36398HQy) this.A04;
        if (i == 0) {
            ThreadSummary threadSummary = (ThreadSummary) this.A08;
            int i2 = this.A01;
            C51b c51b = (C51b) this.A07;
            InterfaceC36423HSd interfaceC36423HSd = (InterfaceC36423HSd) this.A05;
            int i3 = this.A02;
            interfaceC36398HQy.CAc((RankingLoggingItem) this.A06, threadSummary, (DataSourceIdentifier) this.A03, c51b, interfaceC36423HSd, i2, i3);
            return;
        }
        User user = (User) this.A08;
        int i4 = this.A00;
        int i5 = this.A01;
        C51b c51b2 = (C51b) this.A07;
        InterfaceC36423HSd interfaceC36423HSd2 = (InterfaceC36423HSd) this.A05;
        int i6 = this.A02;
        interfaceC36398HQy.BuE((RankingLoggingItem) this.A06, (DataSourceIdentifier) this.A03, c51b2, interfaceC36423HSd2, user, i4, i5, i6);
    }
}
