package p000X;

import android.os.Handler;
import android.os.Looper;
import dalvik.annotation.optimization.NeverInline;
import java.util.concurrent.CancellationException;
import kotlin.jvm.functions.Function1;

/* renamed from: X.1u4 */
/* loaded from: classes2.dex */
public final class C42651u4 extends C4LS implements InterfaceC22154Age {
    public final Handler A00;
    public final C42651u4 A01;
    public final String A02;
    public final boolean A03;

    public C42651u4(Handler handler, String str, boolean z) {
        this.A00 = handler;
        this.A02 = str;
        this.A03 = z;
        this.A01 = z ? this : new C42651u4(handler, str, true);
    }

    @NeverInline
    private final void A00(InterfaceC09530Lf interfaceC09530Lf, Runnable runnable) {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("The task was rejected, the handler underlying the dispatcher '");
        sbA0k.append(this);
        AbstractC42901uW.A03(new CancellationException(AnonymousClass001.A0e("' was closed", sbA0k)), interfaceC09530Lf);
        AbstractC63382tr abstractC63382tr = AbstractC42501to.A00;
        C8RU.A01.dispatch(interfaceC09530Lf, runnable);
    }

    @Override // p000X.AbstractC75223cg
    public /* bridge */ /* synthetic */ C42651u4 A01() {
        return this.A01;
    }

    @Override // p000X.InterfaceC22154Age
    public InterfaceC76093eU BUw(final Runnable runnable, InterfaceC09530Lf interfaceC09530Lf, long j) {
        Handler handler = this.A00;
        if (j > 4611686018427387903L) {
            j = 4611686018427387903L;
        }
        if (handler.postDelayed(runnable, j)) {
            return new InterfaceC76093eU() { // from class: X.3ay
                @Override // p000X.InterfaceC76093eU
                public final void dispose() {
                    C42651u4 c42651u4 = this;
                    c42651u4.A00.removeCallbacks(runnable);
                }
            };
        }
        A00(interfaceC09530Lf, runnable);
        return C42481tm.A00;
    }

    @Override // p000X.InterfaceC22154Age
    public void Cu4(InterfaceC89104Dm interfaceC89104Dm, long j) {
        RunnableC44071wh runnableC44071wh = new Runnable() { // from class: X.1wh
            public static final String __redex_internal_original_name = "HandlerContext$scheduleResumeAfterDelay$$inlined$Runnable$1";
            public final /* synthetic */ C42651u4 A01;

            public RunnableC44071wh(C42651u4 this) {
                c42651u4 = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                interfaceC89104Dm.Csd(C0Es.A00, c42651u4);
            }
        };
        Handler handler = this.A00;
        if (j > 4611686018427387903L) {
            j = 4611686018427387903L;
        }
        if (handler.postDelayed(runnableC44071wh, j)) {
            interfaceC89104Dm.BUr(new Function1() { // from class: X.1wi
                public final /* synthetic */ Runnable A00;
                public final /* synthetic */ C42651u4 A01;

                public /* synthetic */ C44081wi(Runnable runnableC44071wh2, C42651u4 this) {
                    c42651u4 = this;
                    runnable = runnableC44071wh2;
                }

                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    C42651u4 c42651u4 = c42651u4;
                    c42651u4.A00.removeCallbacks(runnable);
                    return C0Es.A00;
                }
            });
        } else {
            A00(interfaceC89104Dm.getContext(), runnableC44071wh2);
        }
    }

    @Override // p000X.AbstractC63382tr
    public void dispatch(InterfaceC09530Lf interfaceC09530Lf, Runnable runnable) {
        if (this.A00.post(runnable)) {
            return;
        }
        A00(interfaceC09530Lf, runnable);
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof C42651u4)) {
            return false;
        }
        C42651u4 c42651u4 = (C42651u4) obj;
        return c42651u4.A00 == this.A00 && c42651u4.A03 == this.A03;
    }

    public int hashCode() {
        return System.identityHashCode(this.A00) ^ (this.A03 ? 1231 : 1237);
    }

    @Override // p000X.AbstractC63382tr
    public boolean isDispatchNeeded(InterfaceC09530Lf interfaceC09530Lf) {
        return (this.A03 && C24750yX.areEqual(Looper.myLooper(), this.A00.getLooper())) ? false : true;
    }

    @Override // p000X.AbstractC63382tr
    public String toString() {
        String string;
        C42651u4 c42651u4;
        AbstractC63382tr abstractC63382tr = AbstractC42501to.A00;
        AbstractC75223cg abstractC75223cg = AbstractC42631u1.A00;
        if (this == abstractC75223cg) {
            string = "Dispatchers.Main";
        } else {
            string = null;
            try {
                c42651u4 = ((C42651u4) abstractC75223cg).A01;
            } catch (UnsupportedOperationException unused) {
                c42651u4 = null;
            }
            if (this == c42651u4) {
                string = "Dispatchers.Main.immediate";
            }
        }
        if (string == null) {
            string = this.A02;
            if (string == null) {
                string = this.A00.toString();
            }
            if (this.A03) {
                return AbstractC10760Rg.A0Z(string, ".immediate");
            }
        }
        return string;
    }
}
