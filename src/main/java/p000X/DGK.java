package p000X;

import android.content.Context;
import android.os.Bundle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.graphql.query.GraphQlQueryParamSet;
import com.facebook.messaging.communitymessaging.communitynickname.SetCommunityNicknameDialogFragment;
import com.facebook.messaging.communitymessaging.model.MemberActionsState;
import com.facebook.messaging.data.repository.threadsummary.interfaces.ThreadSummaryDataModel;
import com.facebook.messaging.events.plugins.p048qp.communitymessaging.CommunityEventBanner;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.sharedcontent.plugins.advancedcryptofiles.tabcontent.AdvancedCryptoSharedFilesTabContentImplementation;
import com.facebook.messaging.sharedcontent.plugins.advancedcryptolinks.tabcontent.AdvancedCryptoSharedLinksTabContentImplementation;
import com.facebook.messaging.sharedcontent.plugins.advancedcryptomedia.tabcontent.AdvancedCryptoSharedMediaTabContentImplementation;
import java.util.AbstractCollection;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Future;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.jvm.functions.Function1;
import redex.C$StoreFenceHelper;

/* loaded from: classes6.dex */
public final class DGK implements Observer {

    /* renamed from: $t */
    public final int f1209$t;
    public Object A00;
    public final Object A01;
    public final Object A02;

    public DGK(MediatorLiveData mediatorLiveData, C27374Ctn c27374Ctn) {
        this.f1209$t = 4;
        this.A02 = c27374Ctn;
        this.A01 = mediatorLiveData;
    }

    public static C5R1 A00(GraphQlQueryParamSet graphQlQueryParamSet, C26169CVr c26169CVr, Number number, String str) {
        graphQlQueryParamSet.A05(str, number);
        return (C5R1) c26169CVr.A05.A00.get();
    }

    public static final void A01(ThreadKey threadKey, DGK dgk) {
        C27374Ctn c27374Ctn = (C27374Ctn) dgk.A02;
        C26169CVr c26169CVr = (C26169CVr) C273418w.A0D(c27374Ctn.A09);
        FbUserSession fbUserSession = c27374Ctn.A05;
        String str = c27374Ctn.A0B;
        MutableLiveData mutableLiveDataA0A = AbstractC22352AkD.A0A();
        GraphQlQueryParamSet graphQlQueryParamSetA0U = AbstractC93734aB.A0U();
        graphQlQueryParamSetA0U.A07("thread_ids", AbstractC93734aB.A0y(C18O.A0g(threadKey)));
        if (str == null) {
            str = "ALL";
        }
        graphQlQueryParamSetA0U.A06("category", str);
        graphQlQueryParamSetA0U.A05(AbstractC93724aA.A00(465), Integer.valueOf(A00(graphQlQueryParamSetA0U, c26169CVr, Integer.valueOf(A00(graphQlQueryParamSetA0U, c26169CVr, Integer.valueOf(A00(graphQlQueryParamSetA0U, c26169CVr, Integer.valueOf(A00(graphQlQueryParamSetA0U, c26169CVr, Integer.valueOf(A00(graphQlQueryParamSetA0U, c26169CVr, Integer.valueOf(A00(graphQlQueryParamSetA0U, c26169CVr, Integer.valueOf(C5R1.A00(A00(graphQlQueryParamSetA0U, c26169CVr, Integer.valueOf(C5R1.A00((C5R1) C273418w.A0D(c26169CVr.A05))), "full_screen_width"))), AbstractC93724aA.A00(355)).A07() * 2), AbstractC93724aA.A00(382)).A07()), AbstractC93724aA.A00(381)).A08() * 2), "medium_preview_width").A08()), "medium_preview_height").A09() * 2), AbstractC93724aA.A00(466)).A09()));
        AbstractC22362AkN.A1L(graphQlQueryParamSetA0U, c26169CVr.A06);
        graphQlQueryParamSetA0U.A05("blur", Double.valueOf(((C2A6) C273418w.A0D(c26169CVr.A08)).A03(C0RG.A00) ? 50.0f : 0.0f));
        C84783ws c84783ws = new C84783ws(BCW.class, null, "PinnedMessagesQuery", null, "fbandroid", null, 1981951238, 0, 1163656786L, 1163656786L, false, true);
        c84783ws.A00 = graphQlQueryParamSetA0U;
        C1F6 c1f6 = new C1F6();
        c1f6.A08(1735518709);
        c1f6.A08(-338181066);
        c1f6.A08(109250890);
        c1f6.build();
        C84793wt c84793wtA07 = AbstractC22354AkF.A07(c84783ws);
        AbstractC93734aB.A1N(c84793wtA07, 415192073395620L);
        C273418w.A0G(c26169CVr.A02);
        C1O9.A02(fbUserSession).ASb(new C28008DIf(mutableLiveDataA0A, c26169CVr, 1), new C34867Ggi(2, mutableLiveDataA0A, fbUserSession, c26169CVr, threadKey), c84793wtA07);
        LiveData liveData = (LiveData) dgk.A00;
        if (liveData != mutableLiveDataA0A) {
            if (liveData != null) {
                ((MediatorLiveData) dgk.A01).removeSource(liveData);
            }
            dgk.A00 = mutableLiveDataA0A;
            MediatorLiveData mediatorLiveData = (MediatorLiveData) dgk.A01;
            DGL.A01(mutableLiveDataA0A, mediatorLiveData, C22597AoG.A00(mediatorLiveData, 45), 97);
        }
    }

    @Override // androidx.lifecycle.Observer
    public /* bridge */ /* synthetic */ void onChanged(Object obj) {
        int i;
        ThreadSummary threadSummary;
        BTQ btq;
        AbstractCollection abstractCollection;
        LifecycleOwner lifecycleOwner;
        MutableLiveData mutableLiveData;
        Function1 function1A01;
        int i2;
        switch (this.f1209$t) {
            case 0:
                ((C1CI) AbstractC165617oR.A0o(this.A01)).A06(new RunnableC28848Dhl((MutableLiveData) this.A00, (SetCommunityNicknameDialogFragment) this.A02, this, AbstractC22356AkH.A0v(obj)));
                return;
            case 1:
                List listA0x = AbstractC22355AkG.A0x(obj);
                C22750Ar1 c22750Ar1 = (C22750Ar1) this.A02;
                if (c22750Ar1.A09.getAndSet(true) && C24750yX.areEqual(c22750Ar1.A08.get(this.A00), listA0x)) {
                    return;
                }
                listA0x.size();
                c22750Ar1.A08.put(this.A00, listA0x);
                ((AbstractC140106h3) ((C22598AoH) this.A01).A00).A1a();
                return;
            case 2:
                ThreadSummaryDataModel threadSummaryDataModel = (ThreadSummaryDataModel) obj;
                C24750yX.A0G(threadSummaryDataModel, 0);
                ThreadSummary threadSummary2 = threadSummaryDataModel.A00;
                if (threadSummary2 != null) {
                    Future future = (Future) ((AtomicReference) this.A01).get();
                    if (future != null) {
                        future.cancel(false);
                    }
                    ((LiveData) this.A02).removeObserver(this);
                    ((C27558CxX) this.A00).A00(threadSummary2);
                    return;
                }
                return;
            case 3:
                List list = (List) obj;
                C24750yX.A0G(list, 0);
                CommunityEventBanner communityEventBanner = (CommunityEventBanner) this.A02;
                communityEventBanner.A08 = list;
                if (!AbstractC27860DAt.A06(list)) {
                    ((LC1) this.A00).A00();
                    return;
                }
                Context context = communityEventBanner.A00;
                LC1 lc1 = (LC1) this.A00;
                BQZ bqz = (BQZ) AbstractC12100Xa.A0Z(list);
                CLH clh = bqz != null ? bqz.A04 : null;
                CLH clh2 = CLH.A07;
                if (clh == clh2) {
                    i = 2132032749;
                } else {
                    i = 2132032742;
                    if (list.size() == 1) {
                        i = 2132035268;
                    }
                }
                String strA0t = C18N.A0t(communityEventBanner.A00, i);
                DFI dfiA01 = DFI.A01(list, communityEventBanner, 28);
                BQZ bqz2 = (BQZ) AbstractC12100Xa.A0Z(list);
                AbstractC27860DAt.A01(context, dfiA01, DFJ.A01(list, this.A01, communityEventBanner, 18), new NrZ(communityEventBanner, list, 0), lc1, strA0t, (bqz2 == null || bqz2.A04 != clh2) ? null : communityEventBanner.A00.getString(2132031733), list);
                AbstractC27860DAt.A03(context, communityEventBanner.A03, communityEventBanner.A07, list);
                return;
            case 4:
                ThreadSummaryDataModel threadSummaryDataModel2 = (ThreadSummaryDataModel) obj;
                if (threadSummaryDataModel2 == null || (threadSummary = threadSummaryDataModel2.A00) == null) {
                    throw AnonymousClass001.A0O();
                }
                ThreadKey threadKeyA0b = AbstractC22352AkD.A0b(threadSummary);
                C27374Ctn c27374Ctn = (C27374Ctn) this.A02;
                MediatorLiveData mediatorLiveData = c27374Ctn.A04;
                BTQ btq2 = (BTQ) mediatorLiveData.getValue();
                Object obj2 = btq2 != null ? btq2.A02 : null;
                Integer num = C0RG.A0C;
                if (obj2 == num && (btq = (BTQ) mediatorLiveData.getValue()) != null && (abstractCollection = (AbstractCollection) btq.A00) != null) {
                    ArrayList arrayListA0t = AnonymousClass001.A0t();
                    Iterator it = abstractCollection.iterator();
                    while (it.hasNext()) {
                        Object next = it.next();
                        C201649hY c201649hY = (C201649hY) next;
                        if (c201649hY != null) {
                            C8VX c8vx = (C8VX) C273418w.A0D(c27374Ctn.A08);
                            String str = c201649hY.A00.A03.A1f;
                            if (str == null) {
                                throw AnonymousClass001.A0P("Required value was null.");
                            }
                            Object obj3 = c8vx.A02.get(str);
                            if (obj3 == null) {
                                obj3 = C8VY.A02;
                            }
                            if (obj3 != C8VY.A04) {
                                arrayListA0t.add(next);
                            }
                        }
                    }
                    AbstractC22357AkI.A0G(c27374Ctn.A07).A00(mediatorLiveData, new BTQ(threadSummary, C18N.A0d(arrayListA0t), num));
                }
                if (!c27374Ctn.A00) {
                    c27374Ctn.A06.A01(new RunnableC28751DgC(threadKeyA0b, this), threadKeyA0b);
                    return;
                } else {
                    A01(threadKeyA0b, this);
                    c27374Ctn.A00 = false;
                    return;
                }
            case 5:
                MemberActionsState memberActionsState = (MemberActionsState) obj;
                Bundle bundle = (Bundle) this.A02;
                if (bundle != null) {
                    bundle.putParcelable("member_state_key", memberActionsState);
                }
                C41681s6 c41681s6 = (C41681s6) this.A01;
                C26113CSh c26113CSh = new C26113CSh();
                c26113CSh.A00 = 1;
                c26113CSh.A01 = memberActionsState;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                if (c41681s6.A02 != null) {
                    c41681s6.A0S(AbstractC165627oS.A0W(c26113CSh, 1), "updateState:ThreadActionsMenuListComponent.updateLoadingState");
                }
                ((LiveData) this.A00).removeObserver(this);
                return;
            case 6:
                ThreadSummaryDataModel threadSummaryDataModel3 = (ThreadSummaryDataModel) obj;
                C24750yX.A0G(threadSummaryDataModel3, 0);
                ((LiveData) this.A00).removeObserver(this);
                AdvancedCryptoSharedFilesTabContentImplementation advancedCryptoSharedFilesTabContentImplementation = (AdvancedCryptoSharedFilesTabContentImplementation) this.A02;
                ThreadSummary threadSummary3 = threadSummaryDataModel3.A00;
                advancedCryptoSharedFilesTabContentImplementation.A0F = threadSummary3 != null ? threadSummary3.A1Y : null;
                lifecycleOwner = (LifecycleOwner) this.A01;
                advancedCryptoSharedFilesTabContentImplementation.A0C.A06(advancedCryptoSharedFilesTabContentImplementation.A02, EnumC25958CLe.A02);
                C27859DAp c27859DAp = advancedCryptoSharedFilesTabContentImplementation.A09;
                C22540AnK c22540AnKA01 = C22540AnK.A01(advancedCryptoSharedFilesTabContentImplementation, 48);
                c27859DAp.A0E(new C22431AlV(9, c22540AnKA01, c27859DAp, true), new C29706Dwz(38, c22540AnKA01, c27859DAp));
                mutableLiveData = c27859DAp.A06;
                function1A01 = C22540AnK.A01(advancedCryptoSharedFilesTabContentImplementation, 49);
                i2 = 106;
                break;
            case 7:
                ThreadSummary threadSummaryA0j = AbstractC22358AkJ.A0j(obj);
                if (threadSummaryA0j != null) {
                    LiveData liveData = (LiveData) this.A00;
                    AdvancedCryptoSharedLinksTabContentImplementation advancedCryptoSharedLinksTabContentImplementation = (AdvancedCryptoSharedLinksTabContentImplementation) this.A02;
                    lifecycleOwner = (LifecycleOwner) this.A01;
                    liveData.removeObserver(this);
                    boolean z = threadSummaryA0j.A2L && !threadSummaryA0j.A2M;
                    advancedCryptoSharedLinksTabContentImplementation.A0J = z;
                    C27859DAp c27859DAp2 = advancedCryptoSharedLinksTabContentImplementation.A09;
                    if (!c27859DAp2.A0L) {
                        if (z) {
                            c27859DAp2.A0E(null, new C22395Akv(c27859DAp2, 23));
                        } else {
                            C27859DAp.A02(c27859DAp2, -1L);
                        }
                    }
                    c27859DAp2.A0D(C22605AoO.A01(advancedCryptoSharedLinksTabContentImplementation, 27));
                    mutableLiveData = c27859DAp2.A07;
                    function1A01 = C29975E3q.A01(advancedCryptoSharedLinksTabContentImplementation, 4);
                    i2 = 107;
                    break;
                } else {
                    return;
                }
                break;
            default:
                ThreadSummary threadSummaryA0j2 = AbstractC22358AkJ.A0j(obj);
                if (threadSummaryA0j2 != null) {
                    LiveData liveData2 = (LiveData) this.A00;
                    AdvancedCryptoSharedMediaTabContentImplementation advancedCryptoSharedMediaTabContentImplementation = (AdvancedCryptoSharedMediaTabContentImplementation) this.A02;
                    LifecycleOwner lifecycleOwner2 = (LifecycleOwner) this.A01;
                    liveData2.removeObserver(this);
                    advancedCryptoSharedMediaTabContentImplementation.A0i = threadSummaryA0j2.A2L && !threadSummaryA0j2.A2M;
                    if (C18P.A1Z(advancedCryptoSharedMediaTabContentImplementation.A0V)) {
                        AdvancedCryptoSharedMediaTabContentImplementation.A01(lifecycleOwner2, advancedCryptoSharedMediaTabContentImplementation);
                    }
                    advancedCryptoSharedMediaTabContentImplementation.A0Q = threadSummaryA0j2.A1Y;
                    advancedCryptoSharedMediaTabContentImplementation.A0P = threadSummaryA0j2.A1Z;
                    advancedCryptoSharedMediaTabContentImplementation.A0O = threadSummaryA0j2.A1a;
                    advancedCryptoSharedMediaTabContentImplementation.A0N = Boolean.valueOf(threadSummaryA0j2.A2E);
                    return;
                }
                return;
        }
        DGL.A00(lifecycleOwner, mutableLiveData, function1A01, i2);
    }

    public DGK(int i, Object obj, Object obj2, Object obj3) {
        this.f1209$t = i;
        this.A02 = obj;
        this.A01 = obj3;
        this.A00 = obj2;
    }
}
