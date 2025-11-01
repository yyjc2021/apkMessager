package com.facebook.messaging.publicchats.takedowns.bottomsheet;

import android.os.Bundle;
import android.os.Parcelable;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.bottomsheet.MigBottomSheetDialogFragment;
import com.facebook.msys.mca.MailboxFutureImpl;
import p000X.AbstractC22354AkF;
import p000X.AbstractC22359AkK;
import p000X.AbstractC272018e;
import p000X.AbstractC29061Hl;
import p000X.AbstractC62092re;
import p000X.AnonymousClass001;
import p000X.C0DX;
import p000X.C0RU;
import p000X.C18P;
import p000X.C22369AkV;
import p000X.C22463Am3;
import p000X.C24750yX;
import p000X.C25738CBc;
import p000X.C273418w;
import p000X.C27412Cub;
import p000X.C52742Wq;
import p000X.CO7;
import p000X.DT2;
import p000X.InterfaceExecutorC879147r;

/* loaded from: classes6.dex */
public final class ChannelTakedownBottomSheetDialogFragment extends MigBottomSheetDialogFragment {
    public static final C27412Cub A03 = new C27412Cub();
    public ChannelTakedownBottomSheetModel A00;
    public boolean A01 = true;
    public final C273418w A02 = AbstractC22354AkF.A0I();

    @Override // p000X.C4C1
    public void A17() {
        C52742Wq c52742Wq = (C52742Wq) AbstractC29061Hl.A06(AbstractC22359AkK.A0I(this), 65699);
        ChannelTakedownBottomSheetModel channelTakedownBottomSheetModel = this.A00;
        if (channelTakedownBottomSheetModel != null) {
            long j = channelTakedownBottomSheetModel.A00.A0i.A04;
            InterfaceExecutorC879147r interfaceExecutorC879147rARm = c52742Wq.mMailboxApiHandleMetaProvider.ARm(0);
            MailboxFutureImpl mailboxFutureImplA04 = AbstractC62092re.A04(interfaceExecutorC879147rARm);
            C18P.A1A(mailboxFutureImplA04, interfaceExecutorC879147rARm, new DT2(3, j, new C25738CBc(c52742Wq, interfaceExecutorC879147rARm), c52742Wq, mailboxFutureImplA04), false);
            mailboxFutureImplA04.addResultCallback(C22463Am3.A00(c52742Wq, this, 63));
            AbstractC272018e.A05(98344);
            FbUserSession fbUserSessionA0I = AbstractC22359AkK.A0I(this);
            C273418w.A0G(this.A02);
            ChannelTakedownBottomSheetModel channelTakedownBottomSheetModel2 = this.A00;
            if (channelTakedownBottomSheetModel2 != null) {
                long j2 = channelTakedownBottomSheetModel2.A00.A0i.A04;
                C24750yX.A0G(fbUserSessionA0I, 0);
                C22369AkV.A03(CO7.A0X, Long.valueOf(j2), 171, 2, 95, 19);
                return;
            }
        }
        C24750yX.A0O("model");
        throw C0RU.createAndThrow();
    }

    @Override // com.facebook.mig.bottomsheet.BaseMigBottomSheetDialogFragment, p000X.AbstractC48312Ay, p000X.C09Z, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        int iA02 = C0DX.A02(-115916392);
        super.onCreate(bundle);
        Parcelable parcelable = requireArguments().getParcelable("ChannelTakedownBottomSheetModel");
        if (parcelable != null) {
            this.A00 = (ChannelTakedownBottomSheetModel) parcelable;
            C0DX.A08(-1683264589, iA02);
        } else {
            IllegalStateException illegalStateExceptionA0O = AnonymousClass001.A0O();
            C0DX.A08(-1434795229, iA02);
            throw illegalStateExceptionA0O;
        }
    }
}
