package p000X;

import com.facebook.rsys.callcontext.gen.CallContext;
import com.facebook.rsys.callmanager.callclient.gen.CallClient;
import com.facebook.rsys.callmanager.gen.Call;
import com.facebook.rsys.callmanager.gen.CallApi;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* renamed from: X.8PU */
/* loaded from: classes5.dex */
public final class C8PU extends CallClient implements InterfaceC186928qq {
    public C80113nm A00;
    public C9U2 A01;
    public CallContext A02;
    public Call A03;
    public C9U6 A04;
    public C8PV A05;
    public String A06;
    public C0K4 A07;
    public Function0 A08;
    public Function1 A09;
    public boolean A0A;

    @Override // p000X.InterfaceC186928qq
    public void A6P(Ag6 ag6) {
        throw AnonymousClass001.A0T("Listeners are not used for Meta AI calls. Use RpStore instead.");
    }

    @Override // p000X.InterfaceC186928qq
    public CallApi AZD() {
        C8PV c8pv = this.A05;
        if (c8pv != null) {
            CallApi callApi = (CallApi) c8pv.A00.A01(CallApi.CONVERTER);
            if (callApi != null) {
                return callApi;
            }
        }
        throw AnonymousClass001.A0O();
    }

    @Override // p000X.InterfaceC186928qq
    public Object AZE(InterfaceC881448s interfaceC881448s) {
        C8PV c8pv = this.A05;
        if (c8pv != null) {
            return c8pv.A00.A01(interfaceC881448s);
        }
        return null;
    }

    @Override // p000X.InterfaceC186928qq
    public AbstractC186988qx AZP() {
        return AbstractC165627oS.A0q(this.A06).A00;
    }

    @Override // p000X.InterfaceC186928qq
    public C9U2 Aa7() {
        return this.A01;
    }

    @Override // p000X.InterfaceC186928qq
    public CallContext AdF() {
        return this.A02;
    }

    @Override // p000X.InterfaceC186928qq
    public C9U6 Ade() {
        return this.A04;
    }

    @Override // p000X.InterfaceC186928qq
    public String Awk() {
        return this.A06;
    }

    @Override // p000X.InterfaceC186928qq
    public boolean BYC() {
        return this.A0A;
    }

    @Override // p000X.InterfaceC186928qq
    public void Cox(Ag6 ag6) {
        throw AnonymousClass001.A0T("Listeners are not used for Meta AI calls. Use RpStore instead.");
    }

    @Override // p000X.InterfaceC186928qq
    public Object Crh(InterfaceC881448s interfaceC881448s) {
        Object objA01;
        C8PV c8pv = this.A05;
        if (c8pv == null || (objA01 = c8pv.A00.A01(interfaceC881448s)) == null) {
            throw AnonymousClass001.A0O();
        }
        return objA01;
    }

    @Override // com.facebook.rsys.callmanager.callclient.gen.CallClient
    public void dummyApi() {
    }
}
