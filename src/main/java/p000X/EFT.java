package p000X;

import com.facebook.messaging.contacts.ranking.logging.RankingLoggingItem;
import com.facebook.messaging.search.constants.DataSourceIdentifier;
import com.google.common.collect.ImmutableList;

/* loaded from: classes7.dex */
public final class EFT implements InterfaceC88884Cl {
    public final int A00;
    public final int A01;
    public final int A02;
    public final EFJ A03;
    public final RankingLoggingItem A04;
    public final DataSourceIdentifier A05;
    public final C51b A06;
    public final InterfaceC36423HSd A07;
    public final ImmutableList A08;
    public final Integer A09;
    public final Long A0A;
    public final String A0B;
    public final String A0C;
    public final boolean A0D;
    public final boolean A0E;

    public EFT(EFJ efj, RankingLoggingItem rankingLoggingItem, DataSourceIdentifier dataSourceIdentifier, C51b c51b, InterfaceC36423HSd interfaceC36423HSd, ImmutableList immutableList, Integer num, Long l, String str, String str2, int i, int i2, int i3, boolean z, boolean z2) {
        this.A0C = str;
        this.A0A = l;
        this.A06 = c51b;
        this.A07 = interfaceC36423HSd;
        this.A05 = dataSourceIdentifier;
        this.A02 = i;
        this.A01 = i2;
        this.A04 = rankingLoggingItem;
        this.A03 = efj;
        this.A0D = z;
        this.A08 = immutableList;
        this.A0E = z2;
        this.A00 = i3;
        this.A0B = str2;
        this.A09 = num;
    }

    @Override // p000X.InterfaceC88884Cl
    public long Auf() {
        return this.A0C.hashCode();
    }
}
