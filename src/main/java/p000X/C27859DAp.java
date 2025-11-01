package p000X;

import android.content.Context;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.data.repository.threadsummary.interfaces.ThreadSummaryDataModel;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.google.common.util.concurrent.ListenableFuture;
import com.google.common.util.concurrent.SettableFuture;
import dalvik.annotation.optimization.NeverInline;
import java.util.concurrent.ExecutorService;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* renamed from: X.DAp */
/* loaded from: classes6.dex */
public final class C27859DAp {
    public int A00;
    public int A01;
    public int A02;
    public int A03;
    public long A04;
    public Context A05;
    public MutableLiveData A06;
    public MutableLiveData A07;
    public MutableLiveData A08;
    public FbUserSession A09;
    public C273418w A0A;
    public C273418w A0B;
    public C273418w A0C;
    public C273418w A0D;
    public C273418w A0E;
    public ThreadKey A0F;
    public ThreadKey A0G;
    public InterfaceC76223ei A0H;
    public String A0I;
    public C0K4 A0J;
    public boolean A0K;
    public boolean A0L;
    public InterfaceC76223ei A0M;
    public InterfaceC76223ei A0N;
    public Function0 A0O;

    public static ThreadSummaryDataModel A00(C27859DAp c27859DAp) {
        return (ThreadSummaryDataModel) c27859DAp.A06().getValue();
    }

    public static final ExecutorService A01(C27859DAp c27859DAp) {
        return (ExecutorService) C273418w.A0D(c27859DAp.A0E);
    }

    public static final void A02(C27859DAp c27859DAp, long j) {
        C273418w.A0G(c27859DAp.A0B);
        FbUserSession fbUserSession = c27859DAp.A09;
        long j2 = c27859DAp.A0G.A01;
        C24750yX.A0G(fbUserSession, 0);
        A04(c27859DAp, C28534DcO.A00(c27859DAp, 25), C5Q4.A02((C5Q4) C1C7.A05(fbUserSession, 68027), 2, j2, j));
    }

    @NeverInline
    public static final void A03(C27859DAp c27859DAp, long j) {
        C1738789y c1738789yA07 = c27859DAp.A07();
        A04(c27859DAp, C28534DcO.A00(c27859DAp, 26), C5Q4.A02((C5Q4) C273418w.A0D(c1738789yA07.A01), 0, c27859DAp.A0G.A01, j));
    }

    public static void A04(C27859DAp c27859DAp, C4LW c4lw, ListenableFuture listenableFuture) {
        C1E6.A0E(c4lw, listenableFuture, A01(c27859DAp));
    }

    @NeverInline
    public static final void A05(C27859DAp c27859DAp, Function1 function1, long j) {
        C1738789y c1738789yA07 = c27859DAp.A07();
        A04(c27859DAp, new C28533DcN(function1, c27859DAp, 6), C5Q4.A02((C5Q4) C273418w.A0D(c1738789yA07.A01), 1, c27859DAp.A0G.A01, j));
    }

    public final LiveData A06() {
        return ((E9N) C273418w.A0D(this.A0D)).AU7(this.A0G);
    }

    public final C1738789y A07() {
        return (C1738789y) C273418w.A0D(this.A0C);
    }

    public final void A08() {
        Function0 function0 = this.A0O;
        if (function0 != null) {
            function0.invoke();
        }
        this.A0O = null;
        InterfaceC76223ei interfaceC76223ei = this.A0N;
        if (interfaceC76223ei != null) {
            C22388Ako.A05((C4GJ) AbstractC29061Hl.A06(this.A09, 16585), interfaceC76223ei, 64);
        }
        if (AbstractC22361AkM.A1R()) {
            this.A0N = null;
        }
        this.A03 = 0;
        this.A02 = 0;
        this.A0L = false;
        this.A04 = Long.MIN_VALUE;
        this.A00 = 0;
        this.A01 = 0;
    }

    public final void A09() {
        FbUserSession fbUserSession = this.A09;
        if (AbstractC22361AkM.A1R()) {
            InterfaceC76223ei interfaceC76223ei = this.A0M;
            if (interfaceC76223ei != null) {
                C22388Ako.A05(AbstractC22357AkI.A0a(fbUserSession), interfaceC76223ei, 65);
            }
            this.A0M = null;
            InterfaceC76223ei interfaceC76223ei2 = this.A0N;
            if (interfaceC76223ei2 != null) {
                C22388Ako.A05(AbstractC22357AkI.A0a(fbUserSession), interfaceC76223ei2, 66);
            }
            this.A0N = null;
            InterfaceC76223ei interfaceC76223ei3 = this.A0H;
            if (interfaceC76223ei3 != null) {
                C22388Ako.A05(AbstractC22357AkI.A0a(fbUserSession), interfaceC76223ei3, 67);
            }
            this.A0H = null;
        }
    }

    public final void A0A(long j, boolean z) {
        SettableFuture settableFutureA00;
        Function1 function1;
        this.A0K = true;
        if (z) {
            C1738789y c1738789yA07 = A07();
            long j2 = this.A0G.A01;
            C5Q4 c5q4 = (C5Q4) C273418w.A0D(c1738789yA07.A01);
            settableFutureA00 = C18N.A0f();
            C22388Ako.A04(C5Q4.A01(c5q4).A02(j2), settableFutureA00, 97);
            function1 = C29833DzE.A00;
        } else {
            settableFutureA00 = A07().A00(this.A0G.A01);
            function1 = C29834DzF.A00;
        }
        A04(this, new C28518Dc8(this, j, 0), C2AA.A01(new C28510Dc0(function1, 5), settableFutureA00));
    }

    public final void A0B(FbUserSession fbUserSession, Function0 function0) {
        C24750yX.A0G(fbUserSession, 0);
        if (this.A0N == null || !AbstractC22361AkM.A1R()) {
            C28265DSl c28265DSl = new C28265DSl("TamClientMessageRangeGetLatestRange", C29687Dwg.A01(function0, 1));
            this.A0N = c28265DSl;
            C22388Ako.A05(AbstractC22359AkK.A0l(fbUserSession), c28265DSl, 63);
        }
    }

    public final void A0C(Boolean bool, Long l, Function0 function0, Function1 function1, int i, int i2, int i3) {
        if (this.A0L) {
            AbstractC165617oR.A1Z(function1, true);
            return;
        }
        this.A0O = function0;
        this.A0L = true;
        this.A03 = i;
        this.A02 = i2;
        A04(this, new H8U(i3, 0, function1, l, bool, this), A07().A00(this.A0G.A01));
    }

    public final void A0D(Function0 function0) {
        C28265DSl c28265DSl = new C28265DSl("temp_message_attachment_list_attachments_in_range", C29687Dwg.A01(function0, 0));
        FbUserSession fbUserSession = this.A09;
        if (AbstractC22361AkM.A1R()) {
            this.A0M = c28265DSl;
        }
        C22388Ako.A05(AbstractC22357AkI.A0a(fbUserSession), c28265DSl, 62);
    }

    @NeverInline
    public final void A0E(Function0 function0, Function1 function1) {
        ThreadKey threadKey = this.A0F;
        if (threadKey != null) {
            function1.invoke(threadKey);
        } else {
            A04(this, new C28520DcA(4, function1, this, function0), (ListenableFuture) this.A0J.getValue());
        }
    }
}
