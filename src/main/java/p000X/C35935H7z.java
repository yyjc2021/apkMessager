package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.rtc.launch.CallStartOutcome;
import com.facebook.user.model.User;
import com.google.common.collect.ImmutableList;
import com.google.common.util.concurrent.ListenableFuture;
import com.google.common.util.concurrent.SettableFuture;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* renamed from: X.H7z, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C35935H7z implements InterfaceC878647k {
    public final /* synthetic */ Context A00;
    public final /* synthetic */ FbUserSession A01;
    public final /* synthetic */ C32192F4r A02;
    public final /* synthetic */ String A03;
    public final /* synthetic */ List A04;
    public final /* synthetic */ boolean A05;
    public final /* synthetic */ boolean A06;
    public final /* synthetic */ boolean A07;

    public C35935H7z(Context context, FbUserSession fbUserSession, C32192F4r c32192F4r, String str, List list, boolean z, boolean z2, boolean z3) {
        this.A02 = c32192F4r;
        this.A00 = context;
        this.A04 = list;
        this.A07 = z;
        this.A05 = z2;
        this.A03 = str;
        this.A06 = z3;
        this.A01 = fbUserSession;
    }

    @Override // p000X.InterfaceC878647k
    public /* bridge */ /* synthetic */ ListenableFuture A8o(Object obj) throws NumberFormatException {
        String strA00;
        CallStartOutcome callStartOutcome;
        Boolean bool = (Boolean) obj;
        String.valueOf(bool);
        if (bool != null && bool.booleanValue()) {
            C32192F4r c32192F4r = this.A02;
            Context context = this.A00;
            List list = this.A04;
            boolean z = this.A07;
            boolean z2 = this.A05;
            String str = this.A03;
            boolean z3 = this.A06;
            FbUserSession fbUserSession = this.A01;
            if (list.isEmpty()) {
                callStartOutcome = new CallStartOutcome(C8BI.A02, null);
            } else {
                String strA0i = C18P.A0i();
                if (str.length() > 0) {
                    strA0i = str;
                }
                if (list.size() == 1) {
                    String str2 = (String) list.get(0);
                    if (z2) {
                        try {
                            ThreadKey threadKeyA01 = z3 ? ThreadKey.A01(Long.parseLong(str2)) : ECH.A0M(str2);
                            AbstractC29061Hl.A06(fbUserSession, 99468);
                            str2 = str;
                            return C2AA.A00(new EL1(new HKB(context, fbUserSession, c32192F4r, str2, strA0i, z), 12), C34667GdL.A00(threadKeyA01), C273418w.A0E(c32192F4r.A00));
                        } catch (NumberFormatException e) {
                            C18960nH.A0K(C32192F4r.__redex_internal_original_name, "Invalid group thread id: %s", e, str2);
                            callStartOutcome = new CallStartOutcome(C8BI.A02, "NotCallable");
                        }
                    } else {
                        try {
                            long j = Long.parseLong(str2);
                            C34667GdL c34667GdL = (C34667GdL) AbstractC29061Hl.A06(fbUserSession, 99468);
                            C273418w c273418wA02 = AbstractC29061Hl.A02(fbUserSession, 66124);
                            ThreadKey threadKeyA012 = c34667GdL.A01(context, str2, false, z3);
                            if (threadKeyA012 != null) {
                                String.valueOf(threadKeyA012.A06);
                                C9UY c9uy = new C9UY(threadKeyA012, null, strA0i, "stella_call", null, "stella", str, j, z, false, false, false);
                                GSJ.A01(str).A04();
                                return ((AnonymousClass463) C273418w.A0D(c273418wA02)).A0F(context, fbUserSession, c9uy);
                            }
                            callStartOutcome = new CallStartOutcome(C8BI.A02, null);
                        } catch (NumberFormatException unused) {
                            callStartOutcome = new CallStartOutcome(C8BI.A02, null);
                        }
                    }
                } else {
                    if (!z2) {
                        ArrayList arrayListA0t = AnonymousClass001.A0t();
                        Iterator it = list.iterator();
                        while (it.hasNext()) {
                            arrayListA0t.add(AbstractC22355AkG.A0i(AbstractC22352AkD.A0g(), AnonymousClass001.A0h(it)));
                        }
                        ImmutableList immutableListA0d = C18N.A0d(arrayListA0t);
                        C34667GdL c34667GdL2 = (C34667GdL) AbstractC29061Hl.A06(fbUserSession, 99468);
                        User userA0h = ECH.A0h();
                        SettableFuture settableFutureA0f = C18N.A0f();
                        C0M4 c0m4 = c34667GdL2.A03;
                        ((C34665GdJ) c0m4.get()).A01();
                        ((C34665GdJ) c0m4.get()).A02 = new EXj(1, c34667GdL2, immutableListA0d, settableFutureA0f);
                        ((C34665GdJ) c0m4.get()).A02(c34667GdL2.A01, AbstractC33099Fjv.A00(userA0h, immutableListA0d, true, false));
                        SettableFuture settableFutureA0f2 = C18N.A0f();
                        C273418w.A0J(c32192F4r.A00, new C35952H8q(context, fbUserSession, c34667GdL2, c32192F4r, list, settableFutureA0f2, str, strA0i, 4, z), settableFutureA0f);
                        return settableFutureA0f2;
                    }
                    C18960nH.A0F(C32192F4r.__redex_internal_original_name, "Unable to start group call with more than one thread id.");
                    strA00 = "NotCallable";
                }
            }
            return new C1FJ(callStartOutcome);
        }
        strA00 = AbstractC165597oP.A00(134);
        callStartOutcome = new CallStartOutcome(C8BI.A02, strA00);
        return new C1FJ(callStartOutcome);
    }
}
