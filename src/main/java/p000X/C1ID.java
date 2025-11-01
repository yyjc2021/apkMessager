package p000X;

import java.util.Collections;
import java.util.List;

/* renamed from: X.1ID, reason: invalid class name */
/* loaded from: classes2.dex */
public abstract class C1ID {
    public static final List A00;
    public static final List A01;
    public static final List A02;
    public static final List A03;

    static {
        List listA1H = AbstractC16250gj.A1H("BusinessThreadQuery", "ThreadQuery", "UsersQuery", "MessagingContactsRankingQuery", "FetchMyMontageThreadFbidQuery", "MessagingSearchCacheQuery", "FetchCmsQuery");
        A01 = listA1H;
        A03 = AbstractC12100Xa.A0e(AbstractC16250gj.A1H("UpdateThreadSessionId", "RunCutoverMigration"), listA1H);
        A02 = AbstractC12100Xa.A0e(AbstractC16250gj.A1H("FetchThreadList", "ThreadsQuery", "MessagesQuery"), listA1H);
        List listSingletonList = Collections.singletonList("FetchStickerCoordinator");
        C24750yX.A0C(listSingletonList);
        A00 = AbstractC12100Xa.A0e(listSingletonList, listA1H);
    }
}
