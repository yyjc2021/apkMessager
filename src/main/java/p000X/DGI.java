package p000X;

import android.content.Context;
import android.content.res.Resources;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.Observer;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.service.model.communitymessaging.CommunityMessagingThreadSummary;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.proxygen.TraceFieldType;
import java.util.ListIterator;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* loaded from: classes6.dex */
public final class DGI implements Observer {
    public final /* synthetic */ Context A00;
    public final /* synthetic */ C0X0 A01;
    public final /* synthetic */ LiveData A02;
    public final /* synthetic */ Pj8 A03;
    public final /* synthetic */ FbUserSession A04;
    public final /* synthetic */ C34820Gfu A05;
    public final /* synthetic */ D8U A06;
    public final /* synthetic */ CL6 A07;
    public final /* synthetic */ ThreadSummary A08;
    public final /* synthetic */ Integer A09;
    public final /* synthetic */ String A0A;
    public final /* synthetic */ Function1 A0B;
    public final /* synthetic */ Function2 A0C;
    public final /* synthetic */ boolean A0D;

    public DGI(Context context, C0X0 c0x0, LiveData liveData, Pj8 pj8, FbUserSession fbUserSession, C34820Gfu c34820Gfu, D8U d8u, CL6 cl6, ThreadSummary threadSummary, Integer num, String str, Function1 function1, Function2 function2, boolean z) {
        this.A02 = liveData;
        this.A05 = c34820Gfu;
        this.A06 = d8u;
        this.A04 = fbUserSession;
        this.A00 = context;
        this.A08 = threadSummary;
        this.A0A = str;
        this.A09 = num;
        this.A03 = pj8;
        this.A01 = c0x0;
        this.A07 = cl6;
        this.A0D = z;
        this.A0C = function2;
        this.A0B = function1;
    }

    @Override // androidx.lifecycle.Observer
    public /* bridge */ /* synthetic */ void onChanged(Object obj) throws Resources.NotFoundException {
        Object objPrevious;
        CommunityMessagingThreadSummary communityMessagingThreadSummary = (CommunityMessagingThreadSummary) obj;
        C24750yX.A0G(communityMessagingThreadSummary, 0);
        this.A02.removeObserver(this);
        this.A05.DDQ();
        if (communityMessagingThreadSummary.A07) {
            if (this.A0D) {
                Context context = this.A00;
                C93834aM c93834aM = (C93834aM) C273318u.A05(context, 67082);
                MigColorScheme migColorScheme = (MigColorScheme) C273318u.A05(context, 66203);
                String strA0t = C18N.A0t(context, 2132023322);
                D8U d8u = this.A06;
                C0X0 c0x0 = this.A01;
                D8U.A01(c0x0, d8u, this.A07);
                ListIterator listIteratorA14 = AbstractC22362AkN.A14(c0x0);
                while (true) {
                    if (!listIteratorA14.hasPrevious()) {
                        objPrevious = null;
                        break;
                    } else {
                        objPrevious = listIteratorA14.previous();
                        if (((Fragment) objPrevious).mView != null) {
                            break;
                        }
                    }
                }
                Fragment fragment = (Fragment) objPrevious;
                if (fragment != null) {
                    c93834aM.A04(AbstractC22361AkM.A06(fragment), migColorScheme, strA0t);
                    return;
                }
                return;
            }
            D8U d8u2 = this.A06;
            C273418w.A0C(((D4S) C273418w.A0D(d8u2.A02)).A01).markerEnd(231282673, (short) 2);
            ThreadSummary threadSummary = this.A08;
            D8U.A02(this.A03, d8u2, threadSummary, this.A09, this.A0A, "thread_join_success", C18N.A10());
            C0X0 c0x02 = this.A01;
            Function2 function2 = this.A0C;
            Function1 function1 = this.A0B;
            CL6 cl6 = this.A07;
            boolean zA1W = C18O.A1W(cl6, CL6.A03);
            Boolean boolA0K = AnonymousClass001.A0K();
            if (zA1W) {
                if (function1 != null) {
                    AbstractC165617oR.A1Z(function1, C24750yX.areEqual(communityMessagingThreadSummary.A00, boolA0K));
                    return;
                }
                return;
            } else {
                if (function2 != null) {
                    AbstractC22354AkF.A1Y(threadSummary, function2, C24750yX.areEqual(communityMessagingThreadSummary.A00, boolA0K));
                }
                D8U.A01(c0x02, d8u2, cl6);
                return;
            }
        }
        D8U d8u3 = this.A06;
        String str = communityMessagingThreadSummary.A03;
        Integer num = communityMessagingThreadSummary.A01;
        D4S d4s = (D4S) C273418w.A0D(d8u3.A02);
        if (str != null) {
            C273418w.A0C(d4s.A01).markerAnnotate(231282673, "end_reason", str);
        }
        if (num != null) {
            C273418w.A0C(d4s.A01).markerAnnotate(231282673, TraceFieldType.ErrorCode, num.intValue());
        }
        C273418w.A0G(d4s.A00);
        Number numberA0m = C18N.A0m(num, D4S.A02);
        if (numberA0m == null) {
            numberA0m = C18N.A0m(num, D4S.A03);
        }
        C273418w.A0C(d4s.A01).markerEnd(231282673, numberA0m != null ? numberA0m.shortValue() : (short) 3);
        Context context2 = this.A00;
        ThreadSummary threadSummary2 = this.A08;
        String str2 = this.A0A;
        Integer num2 = this.A09;
        C0GK c0gk = new C0GK();
        if (str != null) {
            c0gk.put(AbstractC93724aA.A00(148), str);
        }
        if (num != null) {
            c0gk.put(TraceFieldType.ErrorCode, String.valueOf(num));
        }
        D8U.A02(this.A03, d8u3, threadSummary2, num2, str2, "thread_join_error", c0gk.A06());
        if (communityMessagingThreadSummary.A06) {
            String string = communityMessagingThreadSummary.A04;
            String string2 = communityMessagingThreadSummary.A02;
            C22368AkU c22368AkU = new C22368AkU(23, this.A01, threadSummary2, d8u3, this.A07);
            if (C125865w9.A00(context2)) {
                if (string == null || string.length() == 0) {
                    string = context2.getResources().getString(2132024533);
                    C24750yX.A0F(string);
                }
                if (string2 == null || string2.length() == 0) {
                    string2 = context2.getResources().getString(2132024532);
                    C24750yX.A0F(string2);
                }
                C125865w9 c125865w9 = (C125865w9) C28231Dh.A01(context2, 49309);
                context2.getResources();
                c125865w9.A01(context2, new GRP(null, new DDF(c22368AkU, 23), null, string2, string, AbstractC165627oS.A0o(d8u3.A03).Ajy()));
            } else {
                C18960nH.A0O("ChannelJoiningUtil", "The error dialog could not be shown in this context %s", context2);
            }
        } else {
            D8U.A01(this.A01, d8u3, this.A07);
        }
        ((C49Y) C273418w.A0D(d8u3.A04)).Cur(AnonymousClass001.A08("com.facebook.orca.ACTION_COMMUNITY_CHANNEL_JOIN_ACTION_FAILED"));
    }
}
