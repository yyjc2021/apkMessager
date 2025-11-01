package p000X;

import android.view.View;
import com.facebook.messaging.business.search.model.PlatformSearchUserData;
import com.facebook.messaging.contacts.ranking.logging.RankingLoggingItem;
import com.facebook.messaging.search.constants.DataSourceIdentifier;

/* renamed from: X.Guu, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C35593Guu implements UBW {
    public final /* synthetic */ int A00;
    public final /* synthetic */ int A01;
    public final /* synthetic */ PlatformSearchUserData A02;
    public final /* synthetic */ RankingLoggingItem A03;
    public final /* synthetic */ InterfaceC36398HQy A04;
    public final /* synthetic */ DataSourceIdentifier A05;
    public final /* synthetic */ InterfaceC36423HSd A06;

    public C35593Guu(PlatformSearchUserData platformSearchUserData, RankingLoggingItem rankingLoggingItem, InterfaceC36398HQy interfaceC36398HQy, DataSourceIdentifier dataSourceIdentifier, InterfaceC36423HSd interfaceC36423HSd, int i, int i2) {
        this.A04 = interfaceC36398HQy;
        this.A02 = platformSearchUserData;
        this.A00 = i;
        this.A06 = interfaceC36423HSd;
        this.A01 = i2;
        this.A05 = dataSourceIdentifier;
        this.A03 = rankingLoggingItem;
    }

    @Override // p000X.UBW
    public final void onClick(View view) {
        InterfaceC36398HQy interfaceC36398HQy = this.A04;
        PlatformSearchUserData platformSearchUserData = this.A02;
        int i = this.A00;
        InterfaceC36423HSd interfaceC36423HSd = this.A06;
        int i2 = this.A01;
        interfaceC36398HQy.CAb(platformSearchUserData, this.A03, this.A05, interfaceC36423HSd, i, i2);
    }
}
