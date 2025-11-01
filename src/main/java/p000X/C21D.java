package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.quicklog.QuickPerformanceLogger;
import com.facebookpay.offsite.models.message.ServerW3CShippingAddressConstants;
import com.google.common.collect.ImmutableList;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.concurrent.ExecutorService;

/* renamed from: X.21D */
/* loaded from: classes2.dex */
public class C21D {
    public C58462jc A00;
    public ImmutableList A01;
    public String A02;
    public boolean A03;
    public boolean A04;
    public boolean A05;
    public boolean A06;
    public boolean A07;
    public boolean A08;
    public final FbUserSession A09;
    public final C273418w A0A;
    public final C273418w A0B;
    public final Set A0C;
    public final ExecutorService A0D;
    public final Set A0E;
    public final ExecutorService A0F;

    public C21D(FbUserSession fbUserSession) {
        C24750yX.A0G(fbUserSession, 1);
        this.A09 = fbUserSession;
        this.A0E = new CopyOnWriteArraySet();
        this.A0C = new CopyOnWriteArraySet();
        this.A0B = C273318u.A00(67289);
        this.A0A = C273518x.A00(67028);
        this.A0F = (ExecutorService) C272118f.A01(16421);
        this.A0D = (ExecutorService) C272118f.A01(16437);
    }

    public final C22614AoY A00(String str) {
        C24750yX.A0G(str, 0);
        ImmutableList immutableList = this.A01;
        Object obj = null;
        if (immutableList == null) {
            return null;
        }
        Iterator<E> it = immutableList.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            if (C24750yX.areEqual(((C22614AoY) next).A06, str)) {
                obj = next;
                break;
            }
        }
        return (C22614AoY) obj;
    }

    public ImmutableList A01(int i) {
        if (!A0A()) {
            return C18N.A0c();
        }
        ImmutableList immutableList = this.A01;
        if (immutableList == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        if (i >= immutableList.size()) {
            ImmutableList immutableList2 = this.A01;
            if (immutableList2 == null) {
                throw AnonymousClass001.A0P("Required value was null.");
            }
            return immutableList2;
        }
        ImmutableList immutableList3 = this.A01;
        if (immutableList3 == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        ImmutableList immutableListSubList = immutableList3.subList(0, i);
        C24750yX.A0F(immutableListSubList);
        return immutableListSubList;
    }

    public final void A02() {
        Iterator it = this.A0E.iterator();
        while (it.hasNext()) {
            ((C4KS) it.next()).CAG();
        }
    }

    public final void A03(Context context, final InterfaceC88664Bi interfaceC88664Bi, Integer num, final String str, int i, final boolean z, final boolean z2, boolean z3) {
        C58462jc c58462jc;
        C24750yX.A0H(context, 0, interfaceC88664Bi);
        if (this.A05) {
            return;
        }
        this.A05 = true;
        final QuickPerformanceLogger quickPerformanceLogger = (QuickPerformanceLogger) C272118f.A01(16494);
        final int iA03 = AbstractC08010Dg.A01.A03();
        quickPerformanceLogger.markerStart(89326751, iA03, "surface", str);
        quickPerformanceLogger.markerAnnotate(89326751, iA03, "pymk_suggestions_count", i);
        C209059wf c209059wf = (C209059wf) C273418w.A0D(this.A0B);
        FbUserSession fbUserSession = this.A09;
        String strA0t = null;
        if (!z && (c58462jc = this.A00) != null) {
            strA0t = c58462jc.A0t(-77796550);
        }
        C1E6.A0E(new C4LW() { // from class: X.3VI
            @Override // p000X.C4LW
            public void onFailure(Throwable th) {
                C24750yX.A0G(th, 0);
                quickPerformanceLogger.markerEnd(89326751, iA03, (short) 3);
                this.A05 = false;
                interfaceC88664Bi.C4R();
                InterfaceC09250Jq interfaceC09250JqACl = C18P.A0X().ACl("graphql_request_failure", 589430785);
                interfaceC09250JqACl.A8c("surface", str);
                interfaceC09250JqACl.CxF(th);
                interfaceC09250JqACl.report();
            }

            @Override // p000X.C4LW
            public /* bridge */ /* synthetic */ void onSuccess(Object obj) {
                C21D c21d;
                ImmutableList immutableListCopyOf;
                ImmutableList immutableList;
                C0MK c0mk = (C0MK) obj;
                C24750yX.A0G(c0mk, 0);
                quickPerformanceLogger.markerEnd(89326751, iA03, (short) 2);
                if (z || (immutableList = (c21d = this).A01) == null || immutableList.isEmpty()) {
                    c21d = this;
                    immutableListCopyOf = (ImmutableList) c0mk.first;
                } else {
                    ImmutableList immutableList2 = c21d.A01;
                    if (immutableList2 == null) {
                        throw AnonymousClass001.A0O();
                    }
                    ArrayList arrayListA0v = AnonymousClass001.A0v(immutableList2);
                    arrayListA0v.addAll((Collection) c0mk.first);
                    immutableListCopyOf = ImmutableList.copyOf((Collection) arrayListA0v);
                }
                c21d.A01 = immutableListCopyOf;
                c21d.A00 = (C58462jc) c0mk.second;
                c21d.A02 = (String) c0mk.third;
                c21d.A05 = false;
                if (z2) {
                    c21d.A03 = true;
                }
                interfaceC88664Bi.CYD(c0mk);
            }
        }, c209059wf.A00(context, fbUserSession, num, strA0t, str, null, i, z3), z3 ? this.A0D : this.A0F);
    }

    public final void A04(final Context context, final InterfaceC88664Bi interfaceC88664Bi, final String str, final int i) {
        C24750yX.A0G(interfaceC88664Bi, 2);
        if (this.A03) {
            return;
        }
        C1I7 c1i7 = (C1I7) AbstractC272018e.A05(67032);
        Runnable runnable = new Runnable() { // from class: X.3iX
            public static final String __redex_internal_original_name = "InboxPymkRepository$fetchInitialSuggestionsForInbox$runnable$1";

            @Override // java.lang.Runnable
            public final void run() {
                this.A03(context, interfaceC88664Bi, null, str, i, true, true, true);
            }
        };
        C1IT c1it = (C1IT) this.A0A.A00.get();
        c1i7.A01 = runnable;
        c1i7.A03("MsgrPeopleYouMayKnowQuery");
        c1i7.A02(ServerW3CShippingAddressConstants.DEFAULT);
        c1it.A03(c1i7.A01(), "None");
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x0018  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void A05(Context context, final InterfaceC88664Bi interfaceC88664Bi, String str, int i) {
        boolean z;
        Integer num;
        boolean z2;
        boolean z3;
        boolean z4;
        int size = i;
        C24750yX.A0G(interfaceC88664Bi, 2);
        C58462jc c58462jc = this.A00;
        if (c58462jc != null) {
            z = c58462jc.getBooleanValue(-1575811850);
        }
        if (A0A()) {
            ImmutableList immutableList = this.A01;
            if (immutableList == null) {
                throw AnonymousClass001.A0P("Required value was null.");
            }
            if (immutableList.size() >= size || !z) {
                AnonymousClass001.A09().postDelayed(new Runnable() { // from class: X.3Xx
                    public static final String __redex_internal_original_name = "InboxPymkRepository$fetchSuggestionsForSeeAll$1";

                    @Override // java.lang.Runnable
                    public final void run() {
                        InterfaceC88664Bi interfaceC88664Bi2 = interfaceC88664Bi;
                        C21D c21d = this;
                        ImmutableList immutableList2 = c21d.A01;
                        if (immutableList2 == null) {
                            throw AnonymousClass001.A0O();
                        }
                        interfaceC88664Bi2.CYD(new C0MK(immutableList2, c21d.A00, c21d.A02));
                    }
                }, 200L);
                return;
            }
            ImmutableList immutableList2 = this.A01;
            if (immutableList2 == null) {
                throw AnonymousClass001.A0P("Required value was null.");
            }
            size = i - immutableList2.size();
            num = null;
            z2 = false;
            z3 = false;
            z4 = false;
        } else {
            num = null;
            z2 = true;
            z3 = false;
            z4 = false;
        }
        A03(context, interfaceC88664Bi, num, str, size, z2, z3, z4);
    }

    public void A06(C22614AoY c22614AoY, C22614AoY c22614AoY2) {
        C24750yX.A0G(c22614AoY, 0);
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        ImmutableList immutableList = this.A01;
        if (immutableList != null) {
            C4GG c4ggA0e = C18N.A0e(immutableList);
            boolean z = false;
            while (c4ggA0e.hasNext()) {
                Object next = c4ggA0e.next();
                if (!C24750yX.areEqual(next, c22614AoY) || c22614AoY.equals(c22614AoY2)) {
                    C24750yX.A0F(next);
                    arrayListA0t.add(next);
                } else {
                    arrayListA0t.add(c22614AoY2);
                    z = true;
                }
            }
            this.A01 = ImmutableList.copyOf((Collection) arrayListA0t);
            if (z) {
                A02();
            }
        }
    }

    public final void A07(C22614AoY c22614AoY, boolean z) {
        ImmutableList immutableList = this.A01;
        if (immutableList != null) {
            ArrayList arrayListA0v = AnonymousClass001.A0v(immutableList);
            arrayListA0v.remove(c22614AoY);
            this.A01 = ImmutableList.copyOf((Collection) arrayListA0v);
        }
        Iterator it = this.A0E.iterator();
        while (it.hasNext()) {
            ((C4KS) it.next()).CAG();
        }
        ImmutableList immutableList2 = this.A01;
        if ((immutableList2 == null || immutableList2.isEmpty()) && z) {
            this.A07 = true;
        }
    }

    public final void A08(C4KS c4ks) {
        C24750yX.A0G(c4ks, 0);
        this.A0E.add(c4ks);
    }

    public final void A09(C4KS c4ks) {
        C24750yX.A0G(c4ks, 0);
        this.A0E.remove(c4ks);
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x000b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean A0A() {
        boolean z;
        ImmutableList immutableList = this.A01;
        if (immutableList != null) {
            z = immutableList.isEmpty();
        }
        return !z;
    }
}
