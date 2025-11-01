package p000X;

import android.content.Context;
import com.facebook.inject.FbInjector;
import java.util.concurrent.Executor;

/* renamed from: X.4pQ */
/* loaded from: classes4.dex */
public abstract class AbstractC101924pQ {
    public static final C101944pS A00() {
        C101934pR c101934pR;
        Context contextA00 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
        C24750yX.A0C(contextA00);
        if (C16320gt.A01(contextA00).A7Y) {
            C273418w c273418wA00 = C273518x.A00(16494);
            c101934pR = new C101934pR();
            c101934pR.A05 = "WM-";
            Executor executorA1F = AbstractC93734aB.A1F(16940);
            C24750yX.A0G(executorA1F, 0);
            c101934pR.A06 = executorA1F;
            C158227bU c158227bU = new C0U1() { // from class: X.7bU
                @Override // p000X.C0U1
                public /* bridge */ /* synthetic */ void accept(Object obj) {
                    Throwable th = (Throwable) obj;
                    C24750yX.A0G(th, 0);
                    C18960nH.A0I("WM-", "Exception running scheduled work!", th);
                }
            };
            C24750yX.A0G(c158227bU, 0);
            c101934pR.A01 = c158227bU;
            c101934pR.A02 = new AbstractC155267Mz() { // from class: X.7CF
            };
            c101934pR.A00 = 2;
            c101934pR.A03 = new C102014pZ() { // from class: X.7CH
                @Override // p000X.C102014pZ, p000X.InterfaceC163427kR
                public void ADt(Runnable runnable) {
                    C24750yX.A0G(runnable, 0);
                    super.ADt(runnable);
                }

                @Override // p000X.C102014pZ, p000X.InterfaceC163427kR
                public void Cu5(Runnable runnable, long j) {
                    C24750yX.A0G(runnable, 1);
                    super.Cu5(runnable, j);
                }
            };
            c101934pR.A04 = new C45052LMp(c273418wA00);
        } else {
            c101934pR = new C101934pR();
        }
        return new C101944pS(c101934pR);
    }
}
