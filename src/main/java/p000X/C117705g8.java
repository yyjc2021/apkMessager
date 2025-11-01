package p000X;

import android.content.Context;
import android.os.Bundle;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.common.callercontext.CallerContextable;
import com.facebook.fbservice.ops.BlueServiceOperationFactory;
import com.facebook.fbservice.results.DataFetchDisposition;
import com.facebook.messaging.model.threads.ThreadsCollection;
import com.facebook.messaging.service.model.virtualfolders.FetchMoreVirtualFolderThreadsParams;
import com.facebook.messaging.service.model.virtualfolders.FetchVirtualFolderThreadsParams;
import com.facebook.messaging.service.model.virtualfolders.FetchVirtualFolderThreadsResult;
import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableList;
import java.util.HashSet;
import redex.C$StoreFenceHelper;

/* renamed from: X.5g8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C117705g8 implements C4EX, CallerContextable {
    public static final String __redex_internal_original_name = "VirtualFolderLoader";
    public C475727j A00;
    public C475727j A01;
    public C4G2 A02;
    public FetchVirtualFolderThreadsResult A03;
    public C70213Jw A04;
    public final C0M4 A05;
    public final FbUserSession A09;
    public final C0M4 A07 = new C271818c(65727);
    public final C0M4 A08 = new C271818c(16398);
    public final C0M4 A06 = new C271818c(16753);

    public C117705g8(FbUserSession fbUserSession, Context context) {
        HashSet hashSet = new HashSet();
        this.A03 = new FetchVirtualFolderThreadsResult(null, null, EnumC57382hd.A0E, ImmutableList.m410of(), hashSet, 0L);
        this.A09 = fbUserSession;
        this.A05 = new C271918d(context, 65947);
    }

    public void A00(C70213Jw c70213Jw) {
        int i;
        EnumC57382hd enumC57382hd = c70213Jw.A01;
        FbUserSession fbUserSession = this.A09;
        Preconditions.checkNotNull(fbUserSession);
        C4G2 c4g2 = this.A02;
        C0M4 c0m4 = this.A06;
        C28N c28n = (C28N) c0m4.get();
        String strA00 = null;
        if (c4g2 != null) {
            c28n.A00(c70213Jw, null);
            Integer numA00 = c70213Jw.A00();
            if (numA00 == C0RG.A00) {
                C0M4 c0m42 = ((C36611i3) C1C7.A04(fbUserSession, 16671)).A00;
                c0m42.get();
                c0m42.get();
                ThreadsCollection threadsCollection = ThreadsCollection.A03;
                HashSet hashSetA0x = AnonymousClass001.A0x();
                ImmutableList immutableListM410of = ImmutableList.m410of();
                C2N6.A07(threadsCollection, "threadsCollection");
                HashSet hashSetA0e = AbstractC93764aE.A0e("threadsCollection", hashSetA0x, hashSetA0x);
                DataFetchDisposition dataFetchDisposition = DataFetchDisposition.A0C;
                C2N6.A07(dataFetchDisposition, "disposition");
                if (!hashSetA0e.contains("disposition")) {
                    hashSetA0e = C18N.A0y(hashSetA0e);
                    hashSetA0e.add("disposition");
                }
                FetchVirtualFolderThreadsResult fetchVirtualFolderThreadsResult = new FetchVirtualFolderThreadsResult(dataFetchDisposition, threadsCollection, enumC57382hd, immutableListM410of, hashSetA0e, 0L);
                this.A03 = fetchVirtualFolderThreadsResult;
                C4G2 c4g22 = this.A02;
                if (c4g22 != null) {
                    c4g22.CHR(c70213Jw, fetchVirtualFolderThreadsResult);
                }
                if (this.A00 != null) {
                    c28n = (C28N) c0m4.get();
                    strA00 = "nonUserActionCannotPrioritizeUserAction";
                } else {
                    if (this.A01 == null) {
                        if (this.A03.A00() != DataFetchDisposition.A0I) {
                            c0m42.get();
                            ((C28N) c0m4.get()).A00(c70213Jw, "loadFinished");
                            FetchVirtualFolderThreadsResult fetchVirtualFolderThreadsResult2 = this.A03;
                            C4G2 c4g23 = this.A02;
                            if (c4g23 != null) {
                                c4g23.CHR(c70213Jw, fetchVirtualFolderThreadsResult2);
                                this.A02.CCl(c70213Jw, fetchVirtualFolderThreadsResult2);
                                return;
                            }
                            return;
                        }
                        ((C28N) c0m4.get()).A00(c70213Jw, "No cached data. Starting load");
                        int iMax = Math.max(this.A03.A01().A01.size(), 25);
                        FetchVirtualFolderThreadsParams fetchVirtualFolderThreadsParams = new FetchVirtualFolderThreadsParams();
                        fetchVirtualFolderThreadsParams.A00 = iMax;
                        fetchVirtualFolderThreadsParams.A01 = enumC57382hd;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        ((C28N) c0m4.get()).A00(c70213Jw, fetchVirtualFolderThreadsParams);
                        Bundle bundleA0G = C18N.A0G();
                        bundleA0G.putParcelable(C18M.A00(420), fetchVirtualFolderThreadsParams);
                        C1EZ c1ezA00 = C1ER.A00(C1EO.A00(bundleA0G, fbUserSession, CallerContext.A09(getClass(), __redex_internal_original_name), (BlueServiceOperationFactory) this.A05.get(), C18M.A00(428), -821978832), true);
                        C668130m c668130m = new C668130m(1, fbUserSession, this, c70213Jw);
                        this.A04 = c70213Jw;
                        C1E6.A0C(this.A08, c668130m, c1ezA00);
                        this.A01 = new C475727j(c668130m, c1ezA00);
                        return;
                    }
                    c28n = (C28N) c0m4.get();
                    i = 469;
                    strA00 = C18M.A00(i);
                }
            } else {
                if (numA00 != C0RG.A01) {
                    return;
                }
                FetchVirtualFolderThreadsResult fetchVirtualFolderThreadsResult3 = this.A03;
                String strA002 = C18M.A00(2230);
                C2N6.A07(enumC57382hd, strA002);
                long j = c70213Jw.A00;
                int iMax2 = Math.max(fetchVirtualFolderThreadsResult3.A01().A01.size(), 25);
                FetchMoreVirtualFolderThreadsParams fetchMoreVirtualFolderThreadsParams = new FetchMoreVirtualFolderThreadsParams();
                fetchMoreVirtualFolderThreadsParams.A01 = j;
                fetchMoreVirtualFolderThreadsParams.A00 = iMax2;
                C2N6.A07(enumC57382hd, strA002);
                fetchMoreVirtualFolderThreadsParams.A02 = enumC57382hd;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                ((C28N) c0m4.get()).A00(c70213Jw, fetchMoreVirtualFolderThreadsParams);
                if (this.A01 != null) {
                    c28n = (C28N) c0m4.get();
                    i = 583;
                } else if (this.A00 != null) {
                    c28n = (C28N) c0m4.get();
                    i = 323;
                } else {
                    if (!this.A03.A01().A01.isEmpty()) {
                        Bundle bundleA0G2 = C18N.A0G();
                        bundleA0G2.putParcelable(C18M.A00(419), fetchMoreVirtualFolderThreadsParams);
                        C1EZ c1ezA002 = C1ER.A00(C1EO.A00(bundleA0G2, fbUserSession, CallerContext.A09(getClass(), __redex_internal_original_name), (BlueServiceOperationFactory) this.A05.get(), C18M.A00(423), -1498054461), true);
                        C668130m c668130m2 = new C668130m(2, fbUserSession, this, c70213Jw);
                        this.A04 = c70213Jw;
                        C1E6.A0C(this.A08, c668130m2, c1ezA002);
                        this.A00 = new C475727j(c668130m2, c1ezA002);
                        return;
                    }
                    c28n = (C28N) c0m4.get();
                    strA00 = "noThreads";
                }
                strA00 = C18M.A00(i);
            }
        }
        c28n.A00(c70213Jw, strA00);
    }

    @Override // p000X.C4EX
    public void AEA() {
        Preconditions.checkNotNull(this.A09);
        if (this.A01 != null) {
            ((C28N) this.A06.get()).A00(this.A04, null);
            this.A01.A00(false);
            this.A01 = null;
        }
        if (this.A00 != null) {
            ((C28N) this.A06.get()).A00(this.A04, null);
            this.A00.A00(false);
            this.A00 = null;
        }
    }

    @Override // p000X.C4EX
    public void Cwp(C4G2 c4g2) {
        this.A02 = c4g2;
    }

    @Override // p000X.C4EX
    public /* bridge */ /* synthetic */ void DCN(Object obj) {
        throw C0RU.createAndThrow();
    }
}
