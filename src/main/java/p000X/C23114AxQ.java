package p000X;

import androidx.lifecycle.MutableLiveData;
import com.facebook.auth.usersession.FbUserSession;
import java.util.concurrent.Executor;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* renamed from: X.AxQ, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C23114AxQ extends MutableLiveData {
    public FbUserSession A00;
    public C273418w A01;
    public C4LW A02;
    public String A03;
    public Executor A04;
    public Function0 A05;
    public Function1 A06;
    public volatile Object A07;

    @Override // androidx.lifecycle.LiveData
    public void onActive() {
        Object obj = this.A07;
        C95214d3 c95214d3 = (C95214d3) C273418w.A0D(this.A01);
        FbUserSession fbUserSession = this.A00;
        if (obj != null) {
            String str = this.A03;
            c95214d3.A0D(fbUserSession, this.A02, this.A07, str, this.A04, ((AbstractC91064Mx) this.A05.invoke()).A0N.A0F);
        } else {
            String str2 = this.A03;
            InterfaceC89604Fx interfaceC89604Fx = (InterfaceC89604Fx) this.A05.invoke();
            c95214d3.A09(fbUserSession, new C28014DIl(this.A02, 22), new C28018DIp(this, 22), interfaceC89604Fx, str2, this.A04);
        }
    }

    @Override // androidx.lifecycle.LiveData
    public void onInactive() {
        ((C95214d3) C273418w.A0D(this.A01)).A0E(this.A03);
    }
}
