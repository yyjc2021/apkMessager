package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.inject.FbInjector;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.quicklog.QuickPerformanceLogger;
import java.util.concurrent.ExecutorService;
import org.apache.http.client.HttpResponseException;

/* renamed from: X.54X, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C54X extends AbstractC1519879f {
    public final C273418w A00;
    public final C273418w A01;
    public final C273418w A02;
    public final C273418w A03;
    public final C273418w A04;
    public final QuickPerformanceLogger A05;
    public final C54Y A06;
    public final C273418w A07;
    public final C273418w A08;

    public C54X() {
        QuickPerformanceLogger quickPerformanceLogger = (QuickPerformanceLogger) C272118f.A01(16494);
        C24750yX.A0G(quickPerformanceLogger, 1);
        this.A05 = quickPerformanceLogger;
        this.A06 = new C54Y(quickPerformanceLogger);
        this.A03 = C273518x.A00(131090);
        this.A00 = C273518x.A00(16547);
        this.A02 = C273518x.A00(65755);
        this.A08 = C273318u.A00(16419);
        this.A01 = C273518x.A00(32834);
        this.A07 = C273518x.A00(32835);
        this.A04 = C273518x.A00(32971);
    }

    @Override // p000X.AbstractC1519879f
    public Integer A01(Throwable th) {
        HttpResponseException httpResponseException;
        if (!(th instanceof HttpResponseException) || (httpResponseException = (HttpResponseException) th) == null) {
            return null;
        }
        return Integer.valueOf(httpResponseException.getStatusCode());
    }

    @Override // p000X.InterfaceC165027nD
    public boolean AQe() {
        Context contextA0H = C18P.A0H();
        C24750yX.A0C(contextA0H);
        InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) C273318u.A05(contextA0H, 65552);
        FbUserSession fbUserSession = C19p.A07;
        C1BN.A06(interfaceC90234Iy);
        return ((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36323826912547545L);
    }

    @Override // p000X.InterfaceC165027nD
    public boolean ARN(String str) {
        if (C24750yX.areEqual(str, "reactnative")) {
            return Alv();
        }
        return false;
    }

    @Override // p000X.InterfaceC165027nD
    public boolean ARO(String str) {
        return (C24750yX.areEqual(str, "reactnative") && Alv()) ? false : true;
    }

    @Override // p000X.InterfaceC165027nD
    public boolean AYj() {
        return false;
    }

    @Override // p000X.InterfaceC165027nD
    public boolean AZ9() {
        Context contextA00 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
        C24750yX.A0C(contextA00);
        InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) AbstractC272018e.A07(contextA00, 65552);
        FbUserSession fbUserSession = C19p.A07;
        C1BN.A06(interfaceC90234Iy);
        return ((MobileConfigUnsafeContext) C1CO.A08()).Ac4(2342155441579168948L);
    }

    @Override // p000X.InterfaceC165027nD
    public boolean AZA() {
        C1BN.A0A();
        return C18N.A1X(C1CO.A08(), 36312432367047873L);
    }

    @Override // p000X.InterfaceC165027nD
    public boolean Ak3() {
        C1BN.A0A();
        return C18N.A1X(C1CO.A08(), 36323826912613082L);
    }

    @Override // p000X.InterfaceC165027nD
    public boolean Alv() {
        Context contextA00 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
        C24750yX.A0C(contextA00);
        InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) AbstractC272018e.A07(contextA00, 65552);
        FbUserSession fbUserSession = C19p.A07;
        C1BN.A06(interfaceC90234Iy);
        return ((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36323826912809692L);
    }

    @Override // p000X.InterfaceC165027nD
    public boolean AmD() {
        return false;
    }

    @Override // p000X.InterfaceC165027nD
    public boolean AmE() {
        return true;
    }

    @Override // p000X.InterfaceC165027nD
    public int An8() {
        C1BN.A0A();
        return C18N.A08(C1CO.A08(), 36593907343689617L);
    }

    @Override // p000X.InterfaceC164657mY
    public C5M4 AsI() {
        Context contextA0H = C18P.A0H();
        C24750yX.A0C(contextA0H);
        InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) C273318u.A05(contextA0H, 65552);
        FbUserSession fbUserSession = C19p.A07;
        C1BN.A06(interfaceC90234Iy);
        if (((MobileConfigUnsafeContext) C1CO.A03()).Ac4(72342698262012963L)) {
            return (C5M4) AbstractC272018e.A05(114752);
        }
        return null;
    }

    @Override // p000X.InterfaceC164657mY
    public C5YX AsS() {
        return (C5YX) C272118f.A01(49517);
    }

    @Override // p000X.InterfaceC165027nD
    public boolean Awq() {
        Context contextA00 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
        C24750yX.A0C(contextA00);
        InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) AbstractC272018e.A07(contextA00, 65552);
        FbUserSession fbUserSession = C19p.A07;
        C1BN.A06(interfaceC90234Iy);
        return ((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36312432364819632L);
    }

    @Override // p000X.InterfaceC165027nD
    public boolean Awt() {
        Context contextA00 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
        C24750yX.A0C(contextA00);
        InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) AbstractC272018e.A07(contextA00, 65552);
        FbUserSession fbUserSession = C19p.A07;
        C1BN.A06(interfaceC90234Iy);
        return ((MobileConfigUnsafeContext) C1CO.A08()).Ac4(2342155441579103411L);
    }

    @Override // p000X.InterfaceC165027nD
    public boolean Awu() {
        Context contextA00 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
        C24750yX.A0C(contextA00);
        InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) AbstractC272018e.A07(contextA00, 65552);
        FbUserSession fbUserSession = C19p.A07;
        C1BN.A06(interfaceC90234Iy);
        return ((MobileConfigUnsafeContext) C1CO.A08()).Ac4(2342155441578710193L);
    }

    @Override // p000X.InterfaceC165027nD
    public boolean Awv() {
        return false;
    }

    @Override // p000X.InterfaceC165027nD
    public boolean Awx() {
        Context contextA00 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
        C24750yX.A0C(contextA00);
        InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) AbstractC272018e.A07(contextA00, 65552);
        FbUserSession fbUserSession = C19p.A07;
        C1BN.A06(interfaceC90234Iy);
        return ((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36312432366785726L);
    }

    @Override // p000X.InterfaceC165027nD
    public boolean Awy() {
        Context contextA00 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
        C24750yX.A0C(contextA00);
        InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) AbstractC272018e.A07(contextA00, 65552);
        FbUserSession fbUserSession = C19p.A07;
        C1BN.A06(interfaceC90234Iy);
        return ((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36312432366916800L);
    }

    @Override // p000X.InterfaceC165027nD
    public boolean Ax7() {
        Context contextA00 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
        C24750yX.A0C(contextA00);
        InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) AbstractC272018e.A07(contextA00, 65552);
        FbUserSession fbUserSession = C19p.A07;
        C1BN.A06(interfaceC90234Iy);
        return ((MobileConfigUnsafeContext) C1CO.A08()).Ac4(2342155441578054831L);
    }

    @Override // p000X.InterfaceC165027nD
    public int Axt() {
        return 42672368;
    }

    @Override // p000X.InterfaceC165027nD
    public int Axu() {
        return 42674874;
    }

    @Override // p000X.InterfaceC164657mY
    public InterfaceC163347kJ B3F() {
        return (InterfaceC163347kJ) this.A07.A00.get();
    }

    @Override // p000X.InterfaceC164657mY
    public C54Y B8H() {
        return this.A06;
    }

    @Override // p000X.InterfaceC164657mY
    public ExecutorService BD5() {
        return (ExecutorService) this.A08.A00.get();
    }

    @Override // p000X.InterfaceC165027nD
    public boolean BFC() {
        return false;
    }

    @Override // p000X.InterfaceC165027nD
    public boolean BFx() {
        Context contextA00 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
        C24750yX.A0C(contextA00);
        InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) AbstractC272018e.A07(contextA00, 65552);
        FbUserSession fbUserSession = C19p.A07;
        C1BN.A06(interfaceC90234Iy);
        return ((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36323826912482008L);
    }

    @Override // p000X.InterfaceC165027nD
    public boolean BML() {
        Context contextA00 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
        C24750yX.A0C(contextA00);
        InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) AbstractC272018e.A07(contextA00, 65552);
        FbUserSession fbUserSession = C19p.A07;
        C1BN.A06(interfaceC90234Iy);
        return ((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36321430320989794L);
    }

    @Override // p000X.InterfaceC165027nD
    public boolean BV4(int i) {
        Context contextA0H = C18P.A0H();
        C24750yX.A0C(contextA0H);
        InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) C273318u.A05(contextA0H, 65552);
        FbUserSession fbUserSession = C19p.A07;
        C1BN.A06(interfaceC90234Iy);
        return i == 42674874 || !((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36312432366720189L);
    }

    @Override // p000X.InterfaceC165027nD
    public boolean BZ0() {
        return ((C4MQ) this.A03.A00.get()).Ac4(18308685373656938L);
    }

    @Override // p000X.InterfaceC165027nD
    public boolean BcM() {
        Context contextA00 = FbInjector.A00();
        C24750yX.A0C(contextA00);
        InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) AbstractC272018e.A07(contextA00, 65552);
        FbUserSession fbUserSession = C19p.A07;
        C1BN.A06(interfaceC90234Iy);
        return ((MobileConfigUnsafeContext) C1CO.A08()).Ac4(2342155441579431095L) && ((C1JY) this.A00.A00.get()).isEnabled();
    }

    @Override // p000X.InterfaceC165027nD
    public boolean Bfx() {
        Context contextA0H = C18P.A0H();
        C24750yX.A0C(contextA0H);
        InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) C273318u.A05(contextA0H, 65552);
        FbUserSession fbUserSession = C19p.A07;
        C1BN.A06(interfaceC90234Iy);
        return ((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36312432367113410L);
    }

    @Override // p000X.InterfaceC165027nD
    public boolean D7M() {
        Context contextA0H = C18P.A0H();
        C24750yX.A0C(contextA0H);
        InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) C273318u.A05(contextA0H, 65552);
        FbUserSession fbUserSession = C19p.A07;
        C1BN.A06(interfaceC90234Iy);
        return ((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36312432367178947L);
    }

    @Override // p000X.InterfaceC165027nD
    public int getMarkerId() {
        return 42663937;
    }
}
