package p000X;

import android.content.Context;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.communitymessaging.communitycreation.communitycreationmodel.CommunityCreationState;
import com.facebook.messaging.communitymessaging.model.CommunityCreationStatus;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxFutureImpl;
import java.util.List;

/* loaded from: classes6.dex */
public final class DAT {
    public final MutableLiveData A00;
    public final Observer A01;
    public final C273418w A02 = AbstractC22354AkF.A0F();
    public final D55 A03;
    public final Context A04;
    public final Observer A05;
    public final Observer A06;
    public final FbUserSession A07;

    public DAT(FbUserSession fbUserSession, Context context) {
        this.A07 = fbUserSession;
        this.A04 = context;
        C271918d.A00(147690).get();
        this.A03 = new D55(fbUserSession, context);
        CommunityCreationStatus communityCreationStatus = CommunityCreationStatus.A04;
        C17700kr c17700kr = C17700kr.A00;
        this.A00 = AbstractC22352AkD.A0B(new CommunityCreationState(Pj8.A0u, communityCreationStatus, null, null, null, null, null, null, null, "", null, null, null, null, c17700kr, c17700kr, false));
        this.A01 = new DGJ(this, 5);
        this.A05 = new DGJ(this, 4);
        this.A06 = new DGJ(this, 6);
    }

    public static CommunityCreationState A00(DAT dat) {
        return (CommunityCreationState) dat.A00.getValue();
    }

    public static CommunityCreationState A01(DAT dat) {
        return (CommunityCreationState) dat.A00.getValue();
    }

    public static final void A02(CommunityCreationState communityCreationState, DAT dat) {
        AbstractC22357AkI.A0G(dat.A02).A00(dat.A00, communityCreationState);
    }

    public static final void A03(DAT dat, List list) {
        CommunityCreationState communityCreationStateA01 = A01(dat);
        if (communityCreationStateA01 != null) {
            A02(CommunityCreationState.A00(null, communityCreationStateA01, null, null, null, null, null, null, null, null, null, null, null, null, null, null, list, 129023, false), dat);
        }
    }

    public final void A04() {
        D55 d55 = this.A03;
        if (d55.A00 != null) {
            C4GJ c4gjA0Z = AbstractC22356AkH.A0Z(d55.A08);
            InterfaceC76223ei interfaceC76223ei = d55.A00;
            C24750yX.A0K(interfaceC76223ei, "null cannot be cast to non-null type com.facebook.msys.mca.Mailbox.StoredProcedureChangedListener");
            AbstractC45281yp.A01(interfaceC76223ei, c4gjA0Z);
        }
        d55.A03.removeObserver(this.A01);
    }

    public final void A05(String str) {
        CommunityCreationState communityCreationStateA01 = A01(this);
        if (communityCreationStateA01 != null) {
            A02(CommunityCreationState.A00(null, communityCreationStateA01, null, null, null, null, null, null, null, null, null, str, null, null, null, null, null, 131067, false), this);
        }
    }

    public final void A06(String str) {
        CommunityCreationState communityCreationStateA01 = A01(this);
        if (communityCreationStateA01 != null) {
            A02(CommunityCreationState.A00(null, communityCreationStateA01, null, null, null, null, null, null, null, null, str, null, null, null, null, null, null, 131070, false), this);
        }
    }

    public final void A07(String str) {
        CommunityCreationState communityCreationStateA01 = A01(this);
        if (communityCreationStateA01 != null) {
            A02(CommunityCreationState.A00(null, communityCreationStateA01, null, null, null, null, null, null, null, null, null, null, str, null, null, null, null, 131007, false), this);
        }
    }

    public final void A08(String str, List list) {
        Long l;
        CommunityCreationState communityCreationStateA00 = A00(this);
        Long l2 = null;
        if (communityCreationStateA00 != null && ((l = communityCreationStateA00.A07) == null || l.longValue() != 0)) {
            l2 = l;
        }
        D55 d55 = this.A03;
        C22388Ako c22388AkoA00 = C22388Ako.A00(d55, 36);
        MailboxFeature mailboxFeatureA0Z = AbstractC22357AkI.A0Z(d55.A07);
        InterfaceExecutorC879147r interfaceExecutorC879147rARm = mailboxFeatureA0Z.mMailboxApiHandleMetaProvider.ARm(0);
        MailboxFutureImpl mailboxFutureImplA06 = AbstractC62092re.A06(interfaceExecutorC879147rARm, c22388AkoA00);
        C18P.A1A(mailboxFutureImplA06, interfaceExecutorC879147rARm, new GxG(mailboxFutureImplA06, l2, mailboxFeatureA0Z, list, str, 0), false);
        d55.A02.observeForever(this.A05);
        d55.A04.observeForever(this.A06);
    }
}
