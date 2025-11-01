package p000X;

import android.content.Context;
import android.content.res.Resources;
import android.widget.FrameLayout;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.util.TriState;
import com.facebook.litho.LithoView;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.orca.R;
import dalvik.annotation.optimization.NeverInline;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Set;

/* renamed from: X.6Zg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C136016Zg {
    public int A00;
    public int A01;
    public long A02;
    public long A03;
    public ThreadSummary A05;
    public boolean A07;
    public boolean A08;
    public C154917Le A09;
    public final FbUserSession A0A;
    public final InterfaceC165367nq A0C;
    public final C6ZZ A0E;
    public final Context A0G;
    public final FrameLayout A0H;
    public final C41681s6 A0I;
    public final C273418w A0B = C273518x.A00(69164);
    public final Set A0F = new HashSet();
    public TriState A04 = TriState.UNSET;
    public String A06 = "uninitialised_id";
    public final C4KZ A0D = new C187818sd(this, 1);
    public final E8H A0J = new C187828se(this, 1);

    public C136016Zg(Context context, FrameLayout frameLayout, FbUserSession fbUserSession, InterfaceC165367nq interfaceC165367nq, C6ZZ c6zz) {
        this.A0G = context;
        this.A0A = fbUserSession;
        this.A0H = frameLayout;
        this.A0C = interfaceC165367nq;
        this.A0E = c6zz;
        this.A0I = new C41681s6(context);
    }

    public static final int A00(C136016Zg c136016Zg) {
        C134476Sv c134476Sv = (C134476Sv) c136016Zg.A0C;
        int iA00 = C134476Sv.A00(c134476Sv);
        boolean z = false;
        for (int i = 0; i < iA00; i++) {
            InterfaceC22329Ajq interfaceC22329AjqA01 = C134476Sv.A01(c134476Sv, i);
            if (interfaceC22329AjqA01 instanceof C181488gO) {
                if (((C181488gO) interfaceC22329AjqA01).A03.A05 >= c136016Zg.A03) {
                    if (z) {
                        return i + 1;
                    }
                    return -1;
                }
                z = true;
            }
        }
        return C134476Sv.A00(c134476Sv);
    }

    @NeverInline
    public static final void A01(C136016Zg c136016Zg) {
        C154917Le c154917Le = c136016Zg.A09;
        if (c154917Le != null && c136016Zg.A08) {
            AbstractC41102JcB.A01(c154917Le);
        }
        if (c136016Zg.A08) {
            C6TQ.A00(c136016Zg.A0E.A00, false);
        }
        c136016Zg.A08 = false;
        c136016Zg.A01 = 0;
        c136016Zg.A0F.clear();
    }

    public static final void A02(C136016Zg c136016Zg) {
        LithoView lithoView;
        if (c136016Zg.A09 == null) {
            Context contextA00 = C41681s6.A00(c136016Zg.A0I);
            C154917Le c154917Le = new C154917Le(contextA00);
            c136016Zg.A09 = c154917Le;
            c136016Zg.A0H.addView(c154917Le, A4Y.A09.A00(contextA00));
        }
        Context context = c136016Zg.A0I.A0C;
        MigColorScheme migColorSchemeA0Z = AbstractC93754aD.A0Z(context, 66203);
        A4Y a4y = (A4Y) AbstractC29061Hl.A04(context, c136016Zg.A0A, 69165);
        ThreadSummary threadSummary = c136016Zg.A05;
        int i = c136016Zg.A01;
        boolean z = c136016Zg.A07;
        Set set = c136016Zg.A0F;
        E8H e8h = c136016Zg.A0J;
        C18P.A1K(set, migColorSchemeA0Z);
        C24750yX.A0G(e8h, 6);
        Resources resourcesA0F = C18N.A0F(context);
        Integer numValueOf = Integer.valueOf(i);
        String quantityString = resourcesA0F.getQuantityString(R.plurals._name_removed__res_0x7f120141, i, numValueOf);
        C24750yX.A0C(quantityString);
        String strA0l = z ? AbstractC93744aC.A0l(resourcesA0F, numValueOf, 2132034644) : resourcesA0F.getQuantityString(R.plurals._name_removed__res_0x7f120139, i, numValueOf);
        C24750yX.A0F(strA0l);
        ArrayList arrayListA0v = AnonymousClass001.A0v(set);
        FbUserSession fbUserSession = a4y.A01;
        int iA00 = A4Y.A00(threadSummary, a4y, migColorSchemeA0Z);
        int iB7S = migColorSchemeA0Z.B7S();
        C29Y c29y = C29X.A02;
        C9OR c9or = new C9OR(fbUserSession, new C29X(null, new C61692qy(C0RG.A01, "android.widget.Button", 0)), e8h, migColorSchemeA0Z, null, null, strA0l, quantityString, arrayListA0v, iA00, iB7S, z, false);
        C154917Le c154917Le2 = c136016Zg.A09;
        if (c154917Le2 != null && (lithoView = c154917Le2.A00) != null) {
            lithoView.A10(c9or);
        }
        C154917Le c154917Le3 = c136016Zg.A09;
        if (c154917Le3 != null) {
            c154917Le3.setVisibility(0);
        }
        if (!c136016Zg.A08) {
            C154917Le c154917Le4 = c136016Zg.A09;
            if (c154917Le4 == null) {
                throw AnonymousClass001.A0O();
            }
            AbstractC41102JcB.A00(context, c154917Le4, -50);
        }
        C273418w.A0G(c136016Zg.A0B);
        ThreadSummary threadSummary2 = c136016Zg.A05;
        ThreadKey threadKey = threadSummary2 != null ? threadSummary2.A0i : null;
        int i2 = c136016Zg.A01;
        String str = c136016Zg.A06;
        C24750yX.A0G(str, 4);
        C62112rg c62112rgA0A = C18O.A0A(AbstractC93754aD.A0K(), "messenger_unopened_content_pill_impression");
        HashMap mapA0w = AnonymousClass001.A0w();
        mapA0w.put("message", C18N.A0l(i2));
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        if (c62112rgA0A.isSampled()) {
            if (threadKey != null && !mapA0w.isEmpty()) {
                c62112rgA0A.A7f("thread_id", C18O.A0g(threadKey));
                AbstractC93734aB.A1K(A5z.A00(threadKey), c62112rgA0A);
                c62112rgA0A.A7f("pill_id", str);
                c62112rgA0A.A5q(C9ZV.UNOPENED_CONTENT_PILL_FORMAT_NUM_TYPE, "pill_content_type");
                c62112rgA0A.A6Z(AbstractC165597oP.A00(177), mapA0w);
                c62112rgA0A.A6X("profile_pic_count", C18N.A0l(set.size()));
                c62112rgA0A.A7u(AbstractC165597oP.A00(23), arrayListA0t);
                c62112rgA0A.Beo();
            }
            arrayListA0t.clear();
        }
        c136016Zg.A08 = true;
        C6TQ.A00(c136016Zg.A0E.A00, true);
    }

    public static final boolean A03(C136016Zg c136016Zg) {
        ThreadKey threadKey;
        ThreadSummary threadSummary = c136016Zg.A05;
        if (threadSummary != null && (threadKey = threadSummary.A0i) != null && threadKey.A1L()) {
            C134476Sv c134476Sv = (C134476Sv) c136016Zg.A0C;
            int iA1t = ((c134476Sv.A07.A1t() < 0 || c134476Sv.A07.A1r() < 0) ? 5 : (c134476Sv.A07.A1t() - c134476Sv.A07.A1r()) + 1) + 1;
            int i = c136016Zg.A01;
            if (iA1t <= i && i < 200 && c136016Zg.A04.asBoolean(true) && C18N.A1X(C1CO.A03(), 72339764799605570L)) {
                return true;
            }
        }
        return false;
    }
}
