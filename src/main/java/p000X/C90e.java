package p000X;

import android.content.Context;
import com.facebook.rsys.callcontext.gen.CallContext;
import com.facebook.rsys.callmanager.gen.CallApi;
import com.facebook.rsys.execution.gen.TaskExecutor;
import java.util.concurrent.CopyOnWriteArraySet;
import kotlin.jvm.functions.Function1;

/* renamed from: X.90e, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C90e implements InterfaceC186928qq {
    public AbstractC186988qx A00;
    public boolean A01;
    public final CallApi A02;
    public final String A03;
    public final CopyOnWriteArraySet A04;
    public final Function1 A05;
    public final Context A06;
    public final AnonymousClass916 A07;
    public final C9U2 A08;
    public final CallContext A09;
    public final C9U6 A0A;
    public final C8PV A0B;

    public C90e(Context context, AnonymousClass916 anonymousClass916, C9U2 c9u2, CallContext callContext, CallApi callApi, C9U6 c9u6, TaskExecutor taskExecutor, C8PV c8pv, String str) {
        C18O.A1M(c9u2, 3, c9u6);
        AbstractC165637oT.A1O(c8pv, callApi);
        this.A03 = str;
        this.A09 = callContext;
        this.A08 = c9u2;
        this.A0A = c9u6;
        this.A07 = anonymousClass916;
        this.A06 = context;
        this.A0B = c8pv;
        this.A02 = callApi;
        this.A04 = new CopyOnWriteArraySet();
        this.A05 = new C187868si(taskExecutor, 6);
        this.A02.setAppModelListener(new C90f(this));
    }

    @Override // p000X.InterfaceC186928qq
    public void A6P(Ag6 ag6) {
        C24750yX.A0G(ag6, 0);
        if (this.A04.add(ag6)) {
            AbstractC186988qx abstractC186988qx = this.A00;
            if (abstractC186988qx != null) {
                ag6.CFe(this, abstractC186988qx);
            }
            if (this.A01) {
                ag6.Bsb(this);
            }
        }
    }

    @Override // p000X.InterfaceC186928qq
    public CallApi AZD() {
        return this.A02;
    }

    @Override // p000X.InterfaceC186928qq
    public Object AZE(InterfaceC881448s interfaceC881448s) {
        return C24750yX.areEqual(interfaceC881448s.B0o(), CallApi.class) ? this.A02 : this.A0B.A00.A01(interfaceC881448s);
    }

    @Override // p000X.InterfaceC186928qq
    public AbstractC186988qx AZP() {
        return this.A00;
    }

    @Override // p000X.InterfaceC186928qq
    public C9U2 Aa7() {
        return this.A08;
    }

    @Override // p000X.InterfaceC186928qq
    public CallContext AdF() {
        return this.A09;
    }

    @Override // p000X.InterfaceC186928qq
    public C9U6 Ade() {
        return this.A0A;
    }

    @Override // p000X.InterfaceC186928qq
    public String Awk() {
        return this.A03;
    }

    @Override // p000X.InterfaceC186928qq
    public boolean BYC() {
        return this.A01;
    }

    @Override // p000X.InterfaceC186928qq
    public void Cox(Ag6 ag6) {
        C24750yX.A0G(ag6, 0);
        this.A04.remove(ag6);
    }

    @Override // p000X.InterfaceC186928qq
    public Object Crh(InterfaceC881448s interfaceC881448s) {
        Object objAZE = AZE(interfaceC881448s);
        if (objAZE != null) {
            return objAZE;
        }
        throw AnonymousClass001.A0P(AbstractC10760Rg.A0k("API (", interfaceC881448s.B0o().getSimpleName(), ") is not available on this call"));
    }
}
