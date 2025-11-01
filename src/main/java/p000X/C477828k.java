package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.graphql.calls.GraphQlCallInput;
import com.facebook.graphql.query.GraphQlQueryParamSet;
import com.facebook.quicklog.QuickPerformanceLogger;
import com.google.common.collect.ImmutableCollection;
import com.google.common.collect.ImmutableList;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.concurrent.ExecutorService;
import kotlin.jvm.functions.Function0;

/* renamed from: X.28k */
/* loaded from: classes2.dex */
public final class C477828k {
    public C186328po A00;
    public boolean A01;
    public boolean A02;
    public boolean A03;
    public boolean A04;
    public final FbUserSession A05;
    public final C273418w A06;
    public final Set A07;
    public final Set A08;
    public final Set A09;
    public final ExecutorService A0A;
    public final ExecutorService A0B;

    public C477828k(FbUserSession fbUserSession) {
        C24750yX.A0G(fbUserSession, 1);
        this.A05 = fbUserSession;
        this.A06 = C273318u.A00(67288);
        this.A0A = (ExecutorService) C272118f.A01(16437);
        this.A0B = (ExecutorService) C272118f.A01(16421);
        this.A08 = new CopyOnWriteArraySet();
        this.A09 = new CopyOnWriteArraySet();
        this.A07 = new CopyOnWriteArraySet();
    }

    public static final void A00(Context context, C477828k c477828k, String str, String str2, String str3, Function0 function0) {
        boolean zA0Q = C24750yX.A0Q(0, context, str);
        C06T c06tA02 = GraphQlCallInput.A02.A02();
        C06T.A00(c06tA02, str, "friend_requester_id");
        C06T.A00(c06tA02, str2, "friending_channel");
        if (str3 != null) {
            C06T.A00(c06tA02, str3, "origin");
        }
        GraphQlQueryParamSet graphQlQueryParamSet = new GraphQlQueryParamSet();
        GraphQlQueryParamSet.A00(c06tA02, graphQlQueryParamSet, "input");
        C99824lL c99824lLA00 = AbstractC62142rk.A00(graphQlQueryParamSet, new C84803wu(BCE.class, AbstractC22351AkC.A00(346), null, "input", "fbandroid", 132411272, 384, 1033624592L, 1033624592L, false, zA0Q));
        QuickPerformanceLogger quickPerformanceLogger = (QuickPerformanceLogger) C272118f.A01(16494);
        int iA03 = AbstractC08010Dg.A01.A03();
        quickPerformanceLogger.markerStart(89336187, iA03, "surface", str2);
        C1E6.A0E(new C28519Dc9(quickPerformanceLogger, str2, function0, iA03), C1O9.A02(c477828k.A05).A06(c99824lLA00), c477828k.A0A);
    }

    public static final void A01(Context context, C477828k c477828k, String str, String str2, Function0 function0) {
        boolean zA0Q = C24750yX.A0Q(0, context, str);
        C06T c06tA02 = GraphQlCallInput.A02.A02();
        C06T.A00(c06tA02, str, "friend_requester_id");
        C06T.A00(c06tA02, str2, "friending_channel");
        GraphQlQueryParamSet graphQlQueryParamSet = new GraphQlQueryParamSet();
        GraphQlQueryParamSet.A00(c06tA02, graphQlQueryParamSet, "input");
        C1E6.A0E(new C62922t0(function0, 2), C1O9.A02(c477828k.A05).A06(AbstractC62142rk.A00(graphQlQueryParamSet, new C84803wu(C669431m.class, "MSGRFriendRequestDeleteQuery", null, "input", "fbandroid", -1394677658, 384, 3761085244L, 3761085244L, false, zA0Q))), c477828k.A0A);
    }

    public final ImmutableList A02() {
        C186328po c186328po = this.A00;
        return c186328po == null ? ImmutableList.m410of() : (ImmutableList) c186328po.A01;
    }

    public final ImmutableList A03(String str) {
        ImmutableList immutableListA02 = A02();
        if (!immutableListA02.isEmpty() && str != null) {
            Iterator<E> it = immutableListA02.iterator();
            int i = 0;
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                if (!C24750yX.areEqual(((C122265pH) it.next()).A06, str)) {
                    i++;
                } else if (i != -1) {
                    ArrayList arrayListA0t = AnonymousClass001.A0t();
                    E e = immutableListA02.get(i);
                    C24750yX.A0C(e);
                    arrayListA0t.add(e);
                    ImmutableList immutableListSubList = immutableListA02.subList(0, i);
                    C24750yX.A0C(immutableListSubList);
                    arrayListA0t.addAll(immutableListSubList);
                    ImmutableList immutableListSubList2 = immutableListA02.subList(i + 1, immutableListA02.size());
                    C24750yX.A0C(immutableListSubList2);
                    arrayListA0t.addAll(immutableListSubList2);
                    ImmutableList immutableListCopyOf = ImmutableList.copyOf((Iterable) arrayListA0t);
                    C24750yX.A0C(immutableListCopyOf);
                    return immutableListCopyOf;
                }
            }
        }
        return immutableListA02;
    }

    public final void A04(Context context) {
        C24750yX.A0G(context, 0);
        if (this.A01) {
            return;
        }
        this.A01 = true;
        C1E6.A0E(new C63782um(this, 2), ((C119695kc) this.A06.A00.get()).A00(this.A05), this.A0A);
    }

    public final void A05(Context context, String str, String str2, Function0 function0, Function0 function02) {
        boolean zA0Q = C24750yX.A0Q(0, context, str);
        C06T c06tA02 = GraphQlCallInput.A02.A02();
        C06T.A00(c06tA02, str, "cancelled_friend_requestee_id");
        C06T.A00(c06tA02, str2, "friending_channel");
        GraphQlQueryParamSet graphQlQueryParamSet = new GraphQlQueryParamSet();
        GraphQlQueryParamSet.A00(c06tA02, graphQlQueryParamSet, "input");
        C84803wu c84803wu = new C84803wu(C669331l.class, "MSGRFriendRequestCancelQuery", null, "input", "fbandroid", 501600195, 384, 1172019994L, 1172019994L, false, zA0Q);
        ((C84783ws) c84803wu).A00 = graphQlQueryParamSet;
        C99824lL c99824lL = new C99824lL(c84803wu);
        QuickPerformanceLogger quickPerformanceLogger = (QuickPerformanceLogger) C272118f.A01(16494);
        int iA03 = AbstractC08010Dg.A01.A03();
        quickPerformanceLogger.markerStart(89340499, iA03, "surface", str2);
        C1E6.A0E(new C28526DcG(quickPerformanceLogger, str2, function0, function02, iA03, 0), C1O9.A02(this.A05).A06(new C99824lL((C84803wu) c99824lL.A0N)), this.A0A);
    }

    /* JADX WARN: Removed duplicated region for block: B:62:0x0071  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void A06(C122265pH c122265pH) {
        Integer numValueOf;
        Number number;
        C186328po c186328po = this.A00;
        if (c186328po != null) {
            ArrayList arrayListA0t = AnonymousClass001.A0t();
            C4GG c4ggA0e = C18N.A0e((ImmutableCollection) c186328po.A01);
            boolean z = false;
            while (c4ggA0e.hasNext()) {
                Object next = c4ggA0e.next();
                if (C24750yX.areEqual(next, c122265pH)) {
                    z = true;
                } else {
                    C24750yX.A0F(next);
                    arrayListA0t.add(next);
                }
            }
            C186328po c186328po2 = this.A00;
            if (z) {
                numValueOf = (c186328po2 == null || (number = (Number) c186328po2.A00) == null) ? null : Integer.valueOf(number.intValue() - 1);
            } else if (c186328po2 != null) {
                numValueOf = (Integer) c186328po2.A00;
            }
            ImmutableList immutableListA0d = C18N.A0d(arrayListA0t);
            C186328po c186328po3 = this.A00;
            this.A00 = new C186328po(immutableListA0d, numValueOf, c186328po3 != null ? (Integer) c186328po3.A02 : null);
            Iterator it = this.A08.iterator();
            while (it.hasNext()) {
                ((InterfaceC30065E7c) it.next()).CAG();
            }
        }
    }

    public final void A07(C122265pH c122265pH, C122265pH c122265pH2) {
        ImmutableCollection immutableCollection;
        Integer num;
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        C186328po c186328po = this.A00;
        if (c186328po == null || (immutableCollection = (ImmutableCollection) c186328po.A01) == null) {
            return;
        }
        C4GG c4ggA0e = C18N.A0e(immutableCollection);
        boolean z = false;
        while (c4ggA0e.hasNext()) {
            Object next = c4ggA0e.next();
            if (!C24750yX.areEqual(next, c122265pH) || c122265pH.equals(c122265pH2)) {
                C24750yX.A0F(next);
                arrayListA0t.add(next);
            } else {
                arrayListA0t.add(c122265pH2);
                z = true;
            }
        }
        ImmutableList immutableListA0d = C18N.A0d(arrayListA0t);
        C186328po c186328po2 = this.A00;
        Integer num2 = null;
        if (c186328po2 != null) {
            num = (Integer) c186328po2.A00;
            num2 = (Integer) c186328po2.A02;
        } else {
            num = null;
        }
        this.A00 = new C186328po(immutableListA0d, num, num2);
        if (z) {
            Iterator it = this.A08.iterator();
            while (it.hasNext()) {
                ((InterfaceC30065E7c) it.next()).CAG();
            }
        }
    }

    public final void A08(String str, String str2, String str3, String str4, List list, Function0 function0, Function0 function02) {
        EZI ezi = new EZI(20);
        ezi.A0B("friend_requestee_ids", list);
        ezi.A0A("friending_channel", str);
        if (str2 != null) {
            ezi.A0A("origin", str2);
        }
        if (str3 != null) {
            ezi.A0A("location", str3);
        }
        if (str4 != null) {
            ezi.A0A(AbstractC22351AkC.A00(676), str4);
        }
        GraphQlQueryParamSet graphQlQueryParamSet = new GraphQlQueryParamSet();
        graphQlQueryParamSet.A01(ezi, "input");
        C84803wu c84803wu = new C84803wu(C31k.class, "MSGFriendRequestSendMutation", null, "input", "fbandroid", -1830833336, 384, 2159748058L, 2159748058L, false, true);
        ((C84783ws) c84803wu).A00 = graphQlQueryParamSet;
        C99824lL c99824lL = new C99824lL(c84803wu);
        QuickPerformanceLogger quickPerformanceLogger = (QuickPerformanceLogger) C272118f.A01(16494);
        int iA03 = AbstractC08010Dg.A01.A03();
        quickPerformanceLogger.markerStart(89336617, iA03, "surface", str);
        C1E6.A0E(new C28526DcG(quickPerformanceLogger, str, function0, function02, iA03, 1), C1O9.A02(this.A05).A06(new C99824lL((C84803wu) c99824lL.A0N)), this.A0A);
    }
}
