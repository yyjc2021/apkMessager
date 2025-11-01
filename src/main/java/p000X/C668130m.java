package p000X;

import android.os.Parcelable;
import com.facebook.fbservice.results.DataFetchDisposition;
import com.facebook.fbservice.service.OperationResult;
import com.facebook.messaging.model.threads.ThreadsCollection;
import com.facebook.messaging.service.model.virtualfolders.FetchVirtualFolderThreadsResult;
import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableList;
import java.util.HashSet;

/* renamed from: X.30m */
/* loaded from: classes2.dex */
public final class C668130m extends C45I {

    /* renamed from: $t */
    public final int f289$t;
    public final Object A00;
    public final Object A01;
    public final Object A02;

    public C668130m(int i, Object obj, Object obj2, Object obj3) {
        this.f289$t = i;
        this.A00 = obj2;
        this.A01 = obj;
        this.A02 = obj3;
    }

    @Override // p000X.C45I
    public /* bridge */ /* synthetic */ void A02(Object obj) {
        HT4 ht4A0J;
        Object obj2;
        FetchVirtualFolderThreadsResult fetchVirtualFolderThreadsResult;
        C4G2 c4g2;
        switch (this.f289$t) {
            case 0:
                HT4 ht4 = (HT4) obj;
                ((C133746Pz) C273418w.A0D((C273418w) this.A01)).A02(new C152387Av(2132031494));
                C206939rj c206939rj = (C206939rj) this.A00;
                if (ht4 != null && (ht4A0J = C18N.A0J(ht4, C670631y.class, -16660799, 192379266)) != null) {
                    ht4A0J.A0t(1234304940);
                }
                InterfaceC22121Ag3 interfaceC22121Ag3 = c206939rj.A00;
                if (interfaceC22121Ag3 != null) {
                    interfaceC22121Ag3.AFH();
                    return;
                }
                return;
            case 1:
                OperationResult operationResult = (OperationResult) obj;
                C117705g8 c117705g8 = (C117705g8) this.A00;
                c117705g8.A01 = null;
                Preconditions.checkNotNull(operationResult);
                FetchVirtualFolderThreadsResult fetchVirtualFolderThreadsResult2 = (FetchVirtualFolderThreadsResult) operationResult.A0A();
                if (fetchVirtualFolderThreadsResult2 == null) {
                    ((C28N) c117705g8.A06.get()).A00(this.A02, null);
                    A03(AnonymousClass001.A0R("FetchVirtualFolderThreadsResult is null"));
                    return;
                }
                c117705g8.A03 = fetchVirtualFolderThreadsResult2;
                C28N c28n = (C28N) c117705g8.A06.get();
                obj2 = this.A02;
                c28n.A00(obj2, Integer.valueOf(fetchVirtualFolderThreadsResult2.A01().A01.size()));
                fetchVirtualFolderThreadsResult = c117705g8.A03;
                C4G2 c4g22 = c117705g8.A02;
                if (c4g22 != null) {
                    c4g22.CHR(obj2, fetchVirtualFolderThreadsResult);
                    c4g2 = c117705g8.A02;
                    break;
                } else {
                    return;
                }
            default:
                OperationResult operationResult2 = (OperationResult) obj;
                C117705g8 c117705g82 = (C117705g8) this.A00;
                c117705g82.A00 = null;
                Preconditions.checkNotNull(operationResult2);
                FetchVirtualFolderThreadsResult fetchVirtualFolderThreadsResult3 = (FetchVirtualFolderThreadsResult) operationResult2.A0A();
                if (fetchVirtualFolderThreadsResult3 == null) {
                    ((C28N) c117705g82.A06.get()).A00(this.A02, null);
                    A03(AnonymousClass001.A0R("FetchVirtualFolderThreadsResult is null"));
                    return;
                }
                FetchVirtualFolderThreadsResult fetchVirtualFolderThreadsResult4 = c117705g82.A03;
                EnumC57382hd enumC57382hd = fetchVirtualFolderThreadsResult3.A01;
                Preconditions.checkArgument(C18O.A1W(enumC57382hd, fetchVirtualFolderThreadsResult4.A01));
                ThreadsCollection threadsCollectionA01 = fetchVirtualFolderThreadsResult4.A01();
                ThreadsCollection threadsCollectionA012 = fetchVirtualFolderThreadsResult3.A01();
                Parcelable.Creator creator = ThreadsCollection.CREATOR;
                ThreadsCollection threadsCollectionA00 = AbstractC127625zp.A00(threadsCollectionA01, threadsCollectionA012);
                HashSet hashSetA0x = AnonymousClass001.A0x();
                ImmutableList immutableListM410of = ImmutableList.m410of();
                if (enumC57382hd == null) {
                    C2N6.A07(enumC57382hd, "virtualFolderName");
                    throw C0RU.createAndThrow();
                }
                C2N6.A07(threadsCollectionA00, "threadsCollection");
                if (!hashSetA0x.contains("threadsCollection")) {
                    hashSetA0x = C18O.A0s("threadsCollection", hashSetA0x);
                }
                long j = fetchVirtualFolderThreadsResult3.A00;
                DataFetchDisposition dataFetchDispositionA00 = fetchVirtualFolderThreadsResult3.A00();
                C2N6.A07(dataFetchDispositionA00, "disposition");
                if (!hashSetA0x.contains("disposition")) {
                    hashSetA0x = C18O.A0s("disposition", hashSetA0x);
                }
                c117705g82.A03 = new FetchVirtualFolderThreadsResult(dataFetchDispositionA00, threadsCollectionA00, enumC57382hd, immutableListM410of, hashSetA0x, j);
                C28N c28n2 = (C28N) c117705g82.A06.get();
                obj2 = this.A02;
                c28n2.A00(obj2, Integer.valueOf(threadsCollectionA012.A01.size()));
                fetchVirtualFolderThreadsResult = c117705g82.A03;
                C4G2 c4g23 = c117705g82.A02;
                if (c4g23 != null) {
                    c4g23.CHR(obj2, fetchVirtualFolderThreadsResult);
                    c4g2 = c117705g82.A02;
                    break;
                } else {
                    return;
                }
        }
        c4g2.CCl(obj2, fetchVirtualFolderThreadsResult);
    }

    @Override // p000X.C45I
    public void A03(Throwable th) {
        switch (this.f289$t) {
            case 0:
                C24750yX.A0G(th, 0);
                ((C133746Pz) C273418w.A0D((C273418w) this.A01)).A02(new C152387Av(2132023212));
                C273418w.A06(((C200409eI) this.A02).A02).softReport("MessagingOffersMutator", "Create BIO from Offer mutation failed with exception: ", th);
                InterfaceC22121Ag3 interfaceC22121Ag3 = ((C206939rj) this.A00).A00;
                if (interfaceC22121Ag3 != null) {
                    interfaceC22121Ag3.AFH();
                    break;
                }
                break;
            case 1:
                C117705g8 c117705g8 = (C117705g8) this.A00;
                C28N c28n = (C28N) c117705g8.A06.get();
                Object obj = this.A02;
                c28n.A00(obj, th);
                C18N.A0I(c117705g8.A07).DBI(C117705g8.__redex_internal_original_name, "Failed Recent Group Threads Fetch");
                C4G2 c4g2 = c117705g8.A02;
                if (c4g2 != null) {
                    c4g2.CCM(obj, th);
                }
                c117705g8.A01 = null;
                break;
            default:
                C117705g8 c117705g82 = (C117705g8) this.A00;
                ((C28N) c117705g82.A06.get()).A00(this.A02, th);
                C18N.A0I(c117705g82.A07).DBI(C117705g8.__redex_internal_original_name, "Failed Recent Group Threads Fetch");
                C4G2 c4g22 = c117705g82.A02;
                if (c4g22 != null) {
                    c4g22.CCM(null, th);
                }
                c117705g82.A00 = null;
                break;
        }
    }
}
