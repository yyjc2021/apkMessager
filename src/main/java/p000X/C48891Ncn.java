package p000X;

import android.content.Context;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.communitymessaging.model.Member;
import com.facebook.messaging.data.repository.threadsummary.interfaces.ThreadSummaryDataModel;
import com.facebook.messaging.model.messages.MessengerCallLogProperties;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.orca.R;
import com.facebook.xapp.messaging.model.secondarydata.ParcelableSecondaryData;
import com.fbpay.w3c.CardDetails;
import kotlin.jvm.functions.Function2;
import redex.C$StoreFenceHelper;

/* renamed from: X.Ncn, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C48891Ncn implements Observer {

    /* renamed from: $t */
    public final int f2863$t;
    public final Object A00;
    public final Object A01;
    public final Object A02;
    public final Object A03;
    public final Object A04;
    public final Object A05;

    public C48891Ncn(int i, Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6) {
        this.f2863$t = i;
        this.A04 = obj2;
        this.A05 = obj6;
        this.A02 = obj3;
        this.A01 = obj;
        this.A00 = obj4;
        this.A03 = obj5;
    }

    @Override // androidx.lifecycle.Observer
    public /* bridge */ /* synthetic */ void onChanged(Object obj) throws NumberFormatException {
        ThreadKey threadKey;
        switch (this.f2863$t) {
            case 0:
                C46812MRc c46812MRc = (C46812MRc) obj;
                C24750yX.A0G(c46812MRc, 0);
                AbstractC44810L6p.A19(this, this.A04);
                Throwable th = c46812MRc.A01;
                NG9 ng9 = (NG9) this.A00;
                if (th != null) {
                    C41875Jqv.A00(ng9.A0H, C18N.A0t(ng9.A00, R.string._name_removed__res_0x7f1401d4), null, null).A01();
                    C46098Lq8 c46098Lq8 = ng9.A07.A09;
                    if (c46098Lq8.A00 == 0) {
                        c46098Lq8.A05 = true;
                        c46098Lq8.A00 = 1;
                    } else {
                        c46098Lq8.A05 = false;
                    }
                    Function2 function2 = (Function2) this.A02;
                    if (function2 != null) {
                        function2.invoke(c46812MRc, this.A03);
                        break;
                    }
                } else {
                    CardDetails cardDetails = (CardDetails) this.A03;
                    Object obj2 = this.A01;
                    ng9.A07.A09.A05 = false;
                    new NE6(cardDetails);
                    ng9.A0D.A00.Ac6(AbstractC47622MlR.A02);
                    ng9.A0D.A00.Ac6(AbstractC47622MlR.A03);
                    MutableLiveData mutableLiveDataA0B = AbstractC22352AkD.A0B(NPO.A03(null, ECF.A1I(AbstractC47051MbV.A00(C0RG.A0C))));
                    LifecycleOwner lifecycleOwner = ng9.A03;
                    if (lifecycleOwner != null) {
                        mutableLiveDataA0B.observe(lifecycleOwner, new HUD(new C43772Kku(26, obj2, ng9), 2));
                    } else {
                        NHD.A02(ng9.A0N, "lifecycleOwner is null");
                    }
                    Function2 function22 = (Function2) this.A02;
                    if (function22 != null) {
                        function22.invoke(c46812MRc, cardDetails);
                        break;
                    }
                }
                break;
            case 1:
                Member member = (Member) obj;
                if (member != null) {
                    C41681s6 c41681s6 = (C41681s6) this.A00;
                    FVN fvn = new FVN();
                    fvn.A00 = 1;
                    fvn.A01 = member;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    if (c41681s6.A02 != null) {
                        c41681s6.A0S(new C52122Sr(new Object[]{fvn}, 1), "updateState:ProfileBottomSheetHeaderUnitSection.updateMemberState");
                    }
                    Context context = c41681s6.A0C;
                    C24750yX.A0C(context);
                    C34218GDb c34218GDb = (C34218GDb) C28231Dh.A01(context, 100128);
                    EnumC28011By enumC28011By = (EnumC28011By) this.A03;
                    ParcelableSecondaryData parcelableSecondaryData = (ParcelableSecondaryData) this.A01;
                    ThreadSummary threadSummary = (ThreadSummary) this.A05;
                    long jA00 = GFS.A00(enumC28011By, threadSummary, parcelableSecondaryData);
                    c34218GDb.A02((threadSummary == null || (threadKey = threadSummary.A0i) == null) ? null : Long.valueOf(threadKey.A04), Long.valueOf(jA00), GFS.A01(enumC28011By, threadSummary, parcelableSecondaryData), "ANDROID_CM_STAGE_2");
                }
                AbstractC44810L6p.A19(this, this.A04);
                break;
            default:
                ThreadSummaryDataModel threadSummaryDataModel = (ThreadSummaryDataModel) obj;
                C24750yX.A0G(threadSummaryDataModel, 0);
                if (threadSummaryDataModel.A00 != null) {
                    AbstractC44810L6p.A19(this, this.A04);
                    C208709vs c208709vs = (C208709vs) C273418w.A0D(((C205949pp) this.A05).A00);
                    FbUserSession fbUserSession = (FbUserSession) this.A02;
                    Context context2 = (Context) this.A01;
                    MessengerCallLogProperties messengerCallLogProperties = (MessengerCallLogProperties) this.A00;
                    c208709vs.A00(context2, fbUserSession, messengerCallLogProperties, (ThreadKey) this.A03, AbstractC165597oP.A00(405), messengerCallLogProperties.A08);
                    break;
                }
                break;
        }
    }
}
