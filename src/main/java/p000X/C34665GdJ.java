package p000X;

import android.os.Bundle;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.common.callercontext.CallerContextable;
import com.facebook.fbservice.ops.BlueServiceOperationFactory;
import com.facebook.fbservice.service.ServiceException;
import com.facebook.messaging.service.model.FetchThreadKeyByParticipantsParams;
import com.facebook.user.model.UserKey;
import com.google.common.collect.ImmutableSet;
import java.util.concurrent.Executor;
import redex.C$StoreFenceHelper;

/* renamed from: X.GdJ */
/* loaded from: classes7.dex */
public final class C34665GdJ implements CallerContextable {
    public static final String __redex_internal_original_name = "ThreadByParticipantsLoader";
    public C0NH A00;
    public C475727j A01;
    public C4G2 A02;
    public BlueServiceOperationFactory A03;
    public C1Ae A04;
    public C32739Faa A05;
    public Executor A06;

    public static final void A00(ServiceException serviceException, C32739Faa c32739Faa, C34665GdJ c34665GdJ) {
        C4G2 c4g2 = c34665GdJ.A02;
        if (c4g2 == null) {
            c34665GdJ.A00.DBI("ThreadViewByParticipantsLoader", "Load resulted in error but callback is null.");
            return;
        }
        C32634FSh c32634FSh = new C32634FSh();
        c32634FSh.A00 = serviceException;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c4g2.CCM(c32739Faa, c32634FSh);
    }

    public final void A01() {
        C475727j c475727j = this.A01;
        if (c475727j != null) {
            c475727j.A00(false);
            this.A01 = null;
            this.A05 = null;
        }
    }

    public final void A02(FbUserSession fbUserSession, C32739Faa c32739Faa) {
        C24750yX.A0G(fbUserSession, 1);
        if (c32739Faa.A01.isEmpty()) {
            return;
        }
        if (this.A01 != null) {
            C32739Faa c32739Faa2 = this.A05;
            if (c32739Faa2 == null) {
                throw AnonymousClass001.A0P("Required value was null.");
            }
            if (C24750yX.areEqual(c32739Faa2.A01, c32739Faa.A01)) {
                return;
            } else {
                A01();
            }
        }
        C4G2 c4g2 = this.A02;
        if (c4g2 == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        this.A05 = c32739Faa;
        Bundle bundleA0G = C18N.A0G();
        UserKey userKey = c32739Faa.A00;
        ImmutableSet immutableSet = c32739Faa.A01;
        ImmutableSet immutableSet2 = c32739Faa.A02;
        boolean z = c32739Faa.A04;
        boolean z2 = c32739Faa.A03;
        FetchThreadKeyByParticipantsParams fetchThreadKeyByParticipantsParams = new FetchThreadKeyByParticipantsParams();
        fetchThreadKeyByParticipantsParams.A02 = new EEX(fetchThreadKeyByParticipantsParams, 25);
        fetchThreadKeyByParticipantsParams.A01 = new EEX(fetchThreadKeyByParticipantsParams, 26);
        fetchThreadKeyByParticipantsParams.A00 = userKey;
        fetchThreadKeyByParticipantsParams.A03 = ImmutableSet.A08(immutableSet);
        fetchThreadKeyByParticipantsParams.A04 = ImmutableSet.A08(immutableSet2);
        fetchThreadKeyByParticipantsParams.A06 = z;
        fetchThreadKeyByParticipantsParams.A05 = z2;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        bundleA0G.putParcelable(C18M.A00(425), fetchThreadKeyByParticipantsParams);
        C1EZ c1ezA09 = ECG.A09(C1EO.A00(bundleA0G, fbUserSession, CallerContext.A06(C34665GdJ.class), this.A03, AbstractC76793hO.A00(12), 55281152), false);
        c4g2.CD3(c1ezA09, c32739Faa);
        EZ1 ez1 = new EZ1(1, c32739Faa, fbUserSession, this);
        this.A01 = new C475727j(ez1, c1ezA09);
        C1E6.A0E(ez1, c1ezA09, this.A06);
    }
}
