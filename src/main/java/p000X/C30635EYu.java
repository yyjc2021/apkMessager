package p000X;

import android.database.SQLException;
import androidx.lifecycle.MutableLiveData;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.http.protocol.ApiErrorResult;
import com.facebook.messaging.publicchats.creation.newgroupchat.model.CreatePublicChatResult;
import com.facebook.messaging.publicchats.creation.newgroupchat.model.CreatePublicChatSummary;
import com.facebook.messaging.service.model.FetchThreadResult;
import com.facebook.messaging.service.model.communitymessaging.CommunityMessagingThreadSummary;
import java.util.concurrent.CancellationException;
import redex.C$StoreFenceHelper;

/* renamed from: X.EYu, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C30635EYu extends C4CG {

    /* renamed from: $t */
    public final int f1718$t;
    public final Object A00;
    public final Object A01;

    public C30635EYu(Object obj, Object obj2, int i) {
        this.f1718$t = i;
        this.A01 = obj2;
        this.A00 = obj;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0055  */
    @Override // p000X.C45I
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ void A02(Object obj) throws SQLException {
        boolean z;
        switch (this.f1718$t) {
            case 0:
                ((C61612qq) ((C34676GdU) this.A00).A00.get()).A00((FbUserSession) this.A01).A04(AbstractC103994te.A04, Integer.toString(13));
                break;
            case 1:
                FetchThreadResult fetchThreadResult = (FetchThreadResult) ECH.A0B(obj).A0A();
                if (fetchThreadResult != null) {
                    z = fetchThreadResult.A09 == null;
                }
                C22G c22gA0G = AbstractC22357AkI.A0G(((C32925FfA) this.A01).A03);
                MutableLiveData mutableLiveData = (MutableLiveData) this.A00;
                C27341Ct0 c27341Ct0 = new C27341Ct0();
                c27341Ct0.A06 = z;
                c27341Ct0.A05 = !z;
                c27341Ct0.A03 = fetchThreadResult != null ? fetchThreadResult.A09 : null;
                c27341Ct0.A01 = fetchThreadResult != null ? fetchThreadResult.A08 : null;
                c22gA0G.A00(mutableLiveData, new CommunityMessagingThreadSummary(c27341Ct0));
                break;
            default:
                Object objA0A = ECH.A0B(obj).A0A();
                C24750yX.A0K(objA0A, "null cannot be cast to non-null type com.facebook.messaging.publicchats.creation.newgroupchat.model.CreatePublicChatResult");
                CreatePublicChatResult createPublicChatResult = (CreatePublicChatResult) objA0A;
                String str = createPublicChatResult.A01;
                String str2 = createPublicChatResult.A00;
                boolean zA1S = AnonymousClass001.A1S(str);
                CreatePublicChatSummary createPublicChatSummary = new CreatePublicChatSummary();
                createPublicChatSummary.A00 = null;
                createPublicChatSummary.A01 = null;
                createPublicChatSummary.A02 = null;
                createPublicChatSummary.A03 = str2;
                createPublicChatSummary.A05 = zA1S;
                createPublicChatSummary.A04 = str;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                AbstractC22357AkI.A0G(((C34629Gcf) this.A01).A01).A00((MutableLiveData) this.A00, createPublicChatSummary);
                break;
        }
    }

    @Override // p000X.C45I
    public void A03(Throwable th) {
        String strA04;
        switch (this.f1718$t) {
            case 0:
                C18960nH.A08(C34676GdU.class, "Failed to reindex contacts", th, C18N.A1Z());
                break;
            case 1:
                C22G c22gA0G = AbstractC22357AkI.A0G(((C32925FfA) this.A01).A03);
                MutableLiveData mutableLiveData = (MutableLiveData) this.A00;
                C27341Ct0 c27341Ct0 = new C27341Ct0();
                c27341Ct0.A06 = false;
                c27341Ct0.A05 = true;
                c22gA0G.A00(mutableLiveData, new CommunityMessagingThreadSummary(c27341Ct0));
                break;
            default:
                C24750yX.A0G(th, 0);
                Throwable cause = th.getCause();
                String message = th.getMessage();
                Integer numValueOf = null;
                if (cause instanceof C79183m8) {
                    ApiErrorResult apiErrorResult = ((C79183m8) cause).result;
                    strA04 = apiErrorResult.A04();
                    numValueOf = Integer.valueOf(apiErrorResult.A00());
                } else {
                    strA04 = null;
                }
                CreatePublicChatSummary createPublicChatSummary = new CreatePublicChatSummary();
                createPublicChatSummary.A00 = numValueOf;
                createPublicChatSummary.A01 = strA04;
                createPublicChatSummary.A02 = message;
                createPublicChatSummary.A03 = null;
                createPublicChatSummary.A05 = false;
                createPublicChatSummary.A04 = null;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                AbstractC22357AkI.A0G(((C34629Gcf) this.A01).A01).A00((MutableLiveData) this.A00, createPublicChatSummary);
                break;
        }
    }

    @Override // p000X.C45I
    public void A04(CancellationException cancellationException) {
        String strA04;
        if (2 - this.f1718$t == 0) {
            C24750yX.A0G(cancellationException, 0);
            Throwable cause = cancellationException.getCause();
            String message = cancellationException.getMessage();
            Integer numValueOf = null;
            if (cause instanceof C79183m8) {
                ApiErrorResult apiErrorResult = ((C79183m8) cause).result;
                strA04 = apiErrorResult.A04();
                numValueOf = Integer.valueOf(apiErrorResult.A00());
            } else {
                strA04 = null;
            }
            CreatePublicChatSummary createPublicChatSummary = new CreatePublicChatSummary();
            createPublicChatSummary.A00 = numValueOf;
            createPublicChatSummary.A01 = strA04;
            createPublicChatSummary.A02 = message;
            createPublicChatSummary.A03 = null;
            createPublicChatSummary.A05 = false;
            createPublicChatSummary.A04 = null;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            AbstractC22357AkI.A0G(((C34629Gcf) this.A01).A01).A00((MutableLiveData) this.A00, createPublicChatSummary);
        }
    }
}
