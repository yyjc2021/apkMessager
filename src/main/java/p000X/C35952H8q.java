package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.rtc.launch.CallStartOutcome;
import com.google.common.collect.ImmutableList;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.Collection;

/* renamed from: X.H8q, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C35952H8q implements C4LW {

    /* renamed from: $t */
    public final int f2048$t;
    public final Object A00;
    public final Object A01;
    public final Object A02;
    public final Object A03;
    public final Object A04;
    public final Object A05;
    public final String A06;
    public final String A07;
    public final boolean A08;

    public C35952H8q(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, String str, String str2, int i, boolean z) {
        this.f2048$t = i;
        this.A05 = obj4;
        this.A00 = obj5;
        this.A03 = obj6;
        this.A08 = z;
        this.A06 = str;
        this.A07 = str2;
        this.A01 = obj;
        this.A02 = obj2;
        this.A04 = obj3;
    }

    @Override // p000X.C4LW
    public void onFailure(Throwable th) {
        switch (this.f2048$t) {
            case 0:
            case 1:
                C24750yX.A0G(th, 0);
                C78343kV.A03.A02("RtcCallHelperImpl", "Fetch thread id failed", th, new Object[0]);
                break;
            case 2:
                C24750yX.A0G(th, 0);
                C18960nH.A0Q(C32192F4r.__redex_internal_original_name, th, "Failed to create call");
                ((AbstractC62992t9) this.A03).set(new CallStartOutcome(C8BI.A02, null));
                break;
            default:
                C24750yX.A0G(th, 0);
                ((AbstractC62992t9) this.A03).setException(th);
                break;
        }
    }

    @Override // p000X.C4LW
    public /* bridge */ /* synthetic */ void onSuccess(Object obj) {
        AbstractC62992t9 abstractC62992t9;
        ListenableFuture listenableFutureA00;
        Long l;
        String str;
        C125125um c125125um;
        FbUserSession fbUserSession;
        ThreadKey threadKey;
        ImmutableList immutableList;
        boolean z;
        String str2;
        String strA0s;
        Context context;
        boolean zA1S;
        switch (this.f2048$t) {
            case 0:
                l = (Long) obj;
                C78353kW c78353kW = C78343kV.A03;
                str = this.A07;
                c78353kW.A05("RtcCallHelperImpl", AbstractC10760Rg.A0Z("Starting/joining group call with fetched server info data: ", str), C18N.A1Z());
                c125125um = (C125125um) this.A05;
                fbUserSession = (FbUserSession) this.A01;
                threadKey = (ThreadKey) this.A04;
                immutableList = (ImmutableList) this.A02;
                z = this.A08;
                str2 = this.A06;
                strA0s = AbstractC93754aD.A0s(this.A03);
                context = (Context) this.A00;
                zA1S = true;
                c125125um.A03(context, fbUserSession, threadKey, immutableList, l, str, str2, strA0s, zA1S, z);
                break;
            case 1:
                l = (Long) obj;
                C78353kW c78353kW2 = C78343kV.A03;
                str = this.A07;
                c78353kW2.A05("RtcCallHelperImpl", AbstractC10760Rg.A0Z("Starting/joining group call with provided server info data: ", str), C18N.A1Z());
                c125125um = (C125125um) this.A05;
                fbUserSession = (FbUserSession) this.A01;
                threadKey = (ThreadKey) this.A04;
                immutableList = (ImmutableList) this.A02;
                zA1S = AnonymousClass001.A1S(str);
                z = this.A08;
                str2 = this.A06;
                strA0s = AbstractC93754aD.A0s(this.A03);
                context = (Context) this.A00;
                c125125um.A03(context, fbUserSession, threadKey, immutableList, l, str, str2, strA0s, zA1S, z);
                break;
            case 2:
                ThreadKey threadKey2 = (ThreadKey) this.A05;
                ImmutableList immutableList2 = (ImmutableList) this.A00;
                immutableList2.size();
                if (obj != null) {
                    boolean z2 = this.A08;
                    String string = obj.toString();
                    String str3 = this.A06;
                    C1920293f c1920293f = new C1920293f(threadKey2, immutableList2, string, "stella_call", null, "stella", str3, this.A07, z2, false, false);
                    Context context2 = (Context) this.A01;
                    GSJ.A01(str3).A04();
                    abstractC62992t9 = (AbstractC62992t9) this.A03;
                    listenableFutureA00 = ((AnonymousClass463) AbstractC165617oR.A0o(this.A04)).A0F(context2, (FbUserSession) this.A02, c1920293f);
                    abstractC62992t9.setFuture(listenableFutureA00);
                    break;
                }
                ((AbstractC62992t9) this.A03).set(new CallStartOutcome(C8BI.A02, null));
                break;
            case 3:
                C24750yX.A0G(obj, 0);
                abstractC62992t9 = (AbstractC62992t9) this.A03;
                C32192F4r c32192F4r = (C32192F4r) this.A05;
                Context context3 = (Context) this.A01;
                ThreadKey threadKey3 = (ThreadKey) this.A04;
                ImmutableList immutableListA0d = C18N.A0d((Collection) this.A00);
                boolean z3 = this.A08;
                listenableFutureA00 = C32192F4r.A00(context3, (FbUserSession) this.A02, threadKey3, c32192F4r, immutableListA0d, this.A06, this.A07, z3);
                abstractC62992t9.setFuture(listenableFutureA00);
                break;
            default:
                ThreadKey threadKey4 = (ThreadKey) obj;
                if (threadKey4 != null) {
                    ListenableFuture listenableFutureA002 = C34667GdL.A00(threadKey4);
                    Object obj2 = this.A03;
                    C32192F4r c32192F4r2 = (C32192F4r) this.A05;
                    Object obj3 = this.A01;
                    Object obj4 = this.A00;
                    boolean z4 = this.A08;
                    C273418w.A0J(c32192F4r2.A00, new C35952H8q(obj3, this.A02, threadKey4, c32192F4r2, obj4, obj2, this.A06, this.A07, 3, z4), listenableFutureA002);
                    break;
                } else {
                    C18960nH.A0F(C32192F4r.__redex_internal_original_name, "Unable to fetch or create thread.");
                    ((AbstractC62992t9) this.A03).set(new CallStartOutcome(C8BI.A02, null));
                    break;
                }
        }
    }
}
