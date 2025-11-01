package p000X;

import android.view.View;
import com.facebook.messaging.contacts.ranking.logging.RankingLoggingItem;
import com.facebook.messaging.search.constants.DataSourceIdentifier;
import com.facebook.user.model.User;

/* renamed from: X.Guy, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C35597Guy implements UBW {
    public final /* synthetic */ int A00;
    public final /* synthetic */ int A01;
    public final /* synthetic */ int A02;
    public final /* synthetic */ RankingLoggingItem A03;
    public final /* synthetic */ InterfaceC36398HQy A04;
    public final /* synthetic */ DataSourceIdentifier A05;
    public final /* synthetic */ C51b A06;
    public final /* synthetic */ InterfaceC36423HSd A07;
    public final /* synthetic */ User A08;
    public final /* synthetic */ String A09;
    public final /* synthetic */ boolean A0A;
    public final /* synthetic */ boolean A0B;
    public final /* synthetic */ boolean A0C;
    public final /* synthetic */ boolean A0D;

    public C35597Guy(RankingLoggingItem rankingLoggingItem, InterfaceC36398HQy interfaceC36398HQy, DataSourceIdentifier dataSourceIdentifier, C51b c51b, InterfaceC36423HSd interfaceC36423HSd, User user, String str, int i, int i2, int i3, boolean z, boolean z2, boolean z3, boolean z4) {
        this.A0D = z;
        this.A04 = interfaceC36398HQy;
        this.A09 = str;
        this.A0C = z2;
        this.A0A = z3;
        this.A0B = z4;
        this.A08 = user;
        this.A00 = i;
        this.A01 = i2;
        this.A06 = c51b;
        this.A07 = interfaceC36423HSd;
        this.A02 = i3;
        this.A05 = dataSourceIdentifier;
        this.A03 = rankingLoggingItem;
    }

    @Override // p000X.UBW
    public final void onClick(View view) {
        if (this.A0D) {
            this.A04.C7F(this.A09, this.A0C);
            return;
        }
        if (this.A0A || this.A0B) {
            InterfaceC36398HQy interfaceC36398HQy = this.A04;
            String str = this.A09;
            User user = this.A08;
            interfaceC36398HQy.C0l(str, user.A0B() ? C0RG.A01 : !user.A0A() ? C0RG.A0C : C0RG.A00, user.A17);
            return;
        }
        this.A04.CAd(this.A03, this.A05, this.A06, this.A07, this.A08, this.A00, this.A01, this.A02);
    }
}
