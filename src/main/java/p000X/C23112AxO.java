package p000X;

import android.content.Context;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.Observer;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.data.repository.threadsummary.interfaces.ThreadSummaryDataModel;
import com.facebook.messaging.data.repository.user.UserDataModel;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.user.model.User;
import com.facebook.user.model.UserKey;
import com.google.common.collect.ImmutableList;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.functions.Function2;
import redex.C$StoreFenceHelper;

/* renamed from: X.AxO */
/* loaded from: classes6.dex */
public final class C23112AxO extends MediatorLiveData {
    public ThreadSummaryDataModel A00;
    public UserKey A01;
    public ImmutableList A02;
    public UserDataModel A03;
    public UserDataModel A04;
    public final Observer A05;
    public final FbUserSession A06;
    public final C273418w A07;
    public final C273418w A08;
    public final E9N A09;
    public final Integer A0A;
    public final C0K4 A0B;
    public final Context A0C;
    public final C4BJ A0D;
    public final ThreadKey A0E;

    public C23112AxO(Context context, FbUserSession fbUserSession, ThreadKey threadKey, Integer num) {
        LiveData liveDataAU8;
        InterfaceC17500kW interfaceC17500kWA02;
        AbstractC22363AkO.A1U(fbUserSession, context, threadKey, num);
        this.A06 = fbUserSession;
        this.A0C = context;
        this.A0E = threadKey;
        this.A0A = num;
        this.A09 = AbstractC22359AkK.A0Z();
        this.A07 = AbstractC29061Hl.A02(fbUserSession, 83306);
        this.A08 = C273318u.A01(context, 66697);
        ThreadSummaryDataModel threadSummaryDataModel = AbstractC112995Rj.A00;
        this.A00 = new ThreadSummaryDataModel(null, "", "LOADING");
        this.A04 = new UserDataModel(null, "LOADING");
        this.A03 = new UserDataModel(null, "LOADING");
        this.A02 = C18N.A0c();
        this.A05 = new DGJ(this, 16);
        this.A0D = (C4BJ) C272118f.A01(66262);
        this.A0B = C22475AmF.A06(C0RG.A01, this, 45);
        User user = (User) AbstractC272018e.A05(66265);
        if (user != null) {
            addSource(((C30299EHe) C273418w.A0D(this.A08)).A00(user.A0n), this.A05);
        }
        User user2 = (User) AbstractC272018e.A05(66265);
        if (user2 != null) {
            UserKey userKey = user2.A0n;
            if (this.A0A == C0RG.A00 && C18P.A1Z(((C27362CtR) C273418w.A0D(this.A07)).A08) && C18P.A1Z(this.A0B)) {
                C27362CtR c27362CtR = (C27362CtR) C273418w.A0D(this.A07);
                ConcurrentHashMap concurrentHashMap = c27362CtR.A07;
                BTS bts = (BTS) concurrentHashMap.get(threadKey);
                if (bts == null || (interfaceC17500kWA02 = (InterfaceC17500kW) bts.A00) == null) {
                    C07290Ad c07290AdA00 = C27233Cr7.A00(EnumC28011By.A0M, threadKey, (C27233Cr7) C273418w.A0D(c27362CtR.A06));
                    DM0 dm0 = DM0.A00;
                    C0VW c0vwA00 = AbstractC07270Ab.A00(dm0);
                    interfaceC17500kWA02 = AbstractC07350Aj.A02(dm0, c27362CtR.A09, new AnonymousClass189(new C22372AkY(c27362CtR, threadKey, null, 6), new AnonymousClass189((Function2) new C29046Dm8(threadKey, c27362CtR, null, 30), (InterfaceC17500kW) C22372AkY.A08(c07290AdA00, AbstractC22352AkD.A0z(c0vwA00), 5), 1), 0), new C07410As(0L));
                    concurrentHashMap.put(threadKey, new BTS(17, 42, c0vwA00, interfaceC17500kWA02));
                }
                liveDataAU8 = AbstractC22359AkK.A0F(new C07400Ar(new C29046Dm8(null, interfaceC17500kWA02)));
            } else {
                liveDataAU8 = this.A09.AU8(fbUserSession, threadKey);
            }
            addSource(liveDataAU8, new C34563Gba(2, threadKey, fbUserSession, userKey, this));
        }
    }

    public static final void A00(C23112AxO c23112AxO) {
        ThreadSummary threadSummary;
        User user;
        User user2;
        StringBuilder sbA0k;
        UserDataModel userDataModel;
        C26146CUb c26146CUb;
        String str = c23112AxO.A00.A02;
        C24750yX.A0C(str);
        String str2 = c23112AxO.A04.A02;
        C24750yX.A0C(str2);
        if (c23112AxO.A01 != null) {
            String str3 = c23112AxO.A03.A02;
            C24750yX.A0C(str3);
            if ((str.equals("SUCCESS") || str.equals("DATA_NOT_EXIST")) && str2.equals("SUCCESS") && str3.equals("SUCCESS")) {
                threadSummary = c23112AxO.A00.A00;
                user = c23112AxO.A04.A00;
                if (user == null) {
                    throw AnonymousClass001.A0P("Required value was null.");
                }
                user2 = c23112AxO.A03.A00;
                if (user2 == null) {
                    throw AnonymousClass001.A0P("Required value was null.");
                }
                ImmutableList immutableList = c23112AxO.A02;
                C24750yX.A0G(immutableList, 3);
                c26146CUb = new C26146CUb();
                c26146CUb.A00 = threadSummary;
                c26146CUb.A02 = user;
                c26146CUb.A01 = user2;
                c26146CUb.A03 = immutableList;
                c26146CUb.A04 = "SUCCESS";
            } else {
                if (!str.equals("ERROR") && !str2.equals("ERROR") && !str3.equals("ERROR")) {
                    return;
                }
                sbA0k = AnonymousClass001.A0k();
                sbA0k.append(c23112AxO.A00.A01);
                sbA0k.append(" | ");
                sbA0k.append(c23112AxO.A04.A01);
                sbA0k.append(" | ");
                userDataModel = c23112AxO.A03;
                C24750yX.A0G(AnonymousClass001.A0e(userDataModel.A01, sbA0k), 0);
                ImmutableList immutableListM410of = ImmutableList.m410of();
                C24750yX.A0G(immutableListM410of, 4);
                c26146CUb = new C26146CUb();
                c26146CUb.A00 = null;
                c26146CUb.A02 = null;
                c26146CUb.A01 = null;
                c26146CUb.A03 = immutableListM410of;
                c26146CUb.A04 = "ERROR";
            }
        } else if ((str.equals("SUCCESS") || str.equals("DATA_NOT_EXIST")) && str2.equals("SUCCESS")) {
            threadSummary = c23112AxO.A00.A00;
            user = c23112AxO.A04.A00;
            if (user == null) {
                throw AnonymousClass001.A0P("Required value was null.");
            }
            user2 = null;
            ImmutableList immutableList2 = c23112AxO.A02;
            C24750yX.A0G(immutableList2, 3);
            c26146CUb = new C26146CUb();
            c26146CUb.A00 = threadSummary;
            c26146CUb.A02 = user;
            c26146CUb.A01 = user2;
            c26146CUb.A03 = immutableList2;
            c26146CUb.A04 = "SUCCESS";
        } else {
            if (!str.equals("ERROR") && !str2.equals("ERROR")) {
                return;
            }
            sbA0k = AnonymousClass001.A0k();
            sbA0k.append(c23112AxO.A00.A01);
            sbA0k.append(" | ");
            userDataModel = c23112AxO.A04;
            C24750yX.A0G(AnonymousClass001.A0e(userDataModel.A01, sbA0k), 0);
            ImmutableList immutableListM410of2 = ImmutableList.m410of();
            C24750yX.A0G(immutableListM410of2, 4);
            c26146CUb = new C26146CUb();
            c26146CUb.A00 = null;
            c26146CUb.A02 = null;
            c26146CUb.A01 = null;
            c26146CUb.A03 = immutableListM410of2;
            c26146CUb.A04 = "ERROR";
        }
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c23112AxO.setValue(c26146CUb);
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x0027  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void A01(C23112AxO c23112AxO, UserDataModel userDataModel) {
        User user = userDataModel.A00;
        if (user != null) {
            UserKey userKey = user.A0n;
            User userA0Y = C18P.A0Y();
            if (userA0Y == null || !userKey.equals(userA0Y.A0n)) {
                String str = userKey.f3830id;
                User userAwz = c23112AxO.A0D.Awz();
                if (C24750yX.areEqual(str, userAwz != null ? userAwz.A1G : null)) {
                    c23112AxO.A04 = userDataModel;
                }
            }
            if (userKey.equals(c23112AxO.A01)) {
                c23112AxO.A03 = userDataModel;
            }
        }
    }
}
