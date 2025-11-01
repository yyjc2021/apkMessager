package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.search.constants.DataSourceIdentifier;
import com.google.common.base.Function;

/* loaded from: classes7.dex */
public final class H7M implements Function {
    public final DataSourceIdentifier A03;
    public final GRd A02 = (GRd) AbstractC272018e.A05(99294);
    public final C273418w A00 = ECG.A0H();
    public final FbUserSession A01 = C18P.A0K();

    public H7M(DataSourceIdentifier dataSourceIdentifier) {
        this.A03 = dataSourceIdentifier;
    }

    @Override // com.google.common.base.Function
    /* renamed from: A00 */
    public C30246EEu apply(C34181GBe c34181GBe) {
        C51b c51b;
        ThreadSummary threadSummaryA03;
        if (c34181GBe != null) {
            EnumC32503FMv enumC32503FMv = c34181GBe.A07;
            C24750yX.A0G(enumC32503FMv, 0);
            int iOrdinal = enumC32503FMv.ordinal();
            switch (iOrdinal) {
                case 1:
                case 9:
                    c51b = C51b.A07;
                    break;
                case 2:
                case 4:
                    c51b = C51b.A0R;
                    break;
                case 3:
                case 10:
                    c51b = C51b.A0F;
                    break;
                case 5:
                case 6:
                    c51b = C51b.A0U;
                    break;
                case 7:
                    c51b = C51b.A0Z;
                    break;
                case 8:
                    c51b = C51b.A05;
                    break;
                case 11:
                    c51b = C51b.A0H;
                    break;
                case 12:
                    c51b = C51b.A0d;
                    break;
                case 13:
                    c51b = C51b.A0W;
                    break;
                case 14:
                    c51b = C51b.A0c;
                    break;
                case 15:
                    c51b = C51b.A0G;
                    break;
                case 16:
                    c51b = C51b.A06;
                    break;
                case 17:
                    c51b = C51b.A0a;
                    break;
                default:
                    C0NH c0nhA0O = C18P.A0O();
                    StringBuilder sbA0k = AnonymousClass001.A0k();
                    sbA0k.append("SearchCacheItemType: ");
                    sbA0k.append(enumC32503FMv);
                    c0nhA0O.DBI("SearchCacheItemType", AnonymousClass001.A0e(AbstractC44809L6o.A00(166), sbA0k));
                    c51b = C51b.A0T;
                    break;
            }
            switch (iOrdinal) {
                case 1:
                case 2:
                case 4:
                case 7:
                case 16:
                    return C30246EEu.A03(null, this.A03, c51b, this.A02.A04(c34181GBe));
                case 3:
                case 8:
                case 11:
                case 12:
                case 13:
                case 14:
                case 15:
                case 17:
                    threadSummaryA03 = this.A02.A03(c34181GBe);
                    if (threadSummaryA03 == null) {
                        return null;
                    }
                    break;
                case 5:
                case 6:
                    return new C30246EEu(this.A02.A02(c34181GBe), null, null, null, null, this.A03, c51b, null, null, null, null);
                case 9:
                    threadSummaryA03 = this.A02.A03(c34181GBe);
                    if (threadSummaryA03 != null) {
                        C273418w.A0G(this.A00);
                        if (C18N.A1X(AbstractC93734aB.A0o(this.A01, 0), 72343123464037967L)) {
                            c51b = C51b.A07;
                            break;
                        }
                    }
                    break;
                case 10:
                    threadSummaryA03 = this.A02.A03(c34181GBe);
                    if (threadSummaryA03 != null) {
                        C273418w.A0G(this.A00);
                        if (C18N.A1X(AbstractC93734aB.A0o(this.A01, 0), 72343123463972430L)) {
                            c51b = C51b.A0F;
                            break;
                        }
                    }
                    break;
                default:
                    C18960nH.A0N("SearchCacheItemToSearchResultItemFunction", "SearchCacheItemType: %s is not supported!", enumC32503FMv.toString());
                    break;
            }
            return C30246EEu.A00(null, threadSummaryA03, this.A03, c51b);
        }
        return null;
    }
}
