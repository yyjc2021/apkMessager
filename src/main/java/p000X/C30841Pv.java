package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.inject.FbInjector;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.quicklog.QuickPerformanceLogger;
import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.1Pv */
/* loaded from: classes2.dex */
public final class C30841Pv {
    public final Context A00;
    public final C273418w A02;
    public final C273418w A03;
    public final C273418w A01 = C273518x.A00(65561);
    public final C273418w A04 = C273518x.A00(114698);

    public C30841Pv() {
        Context contextA00 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
        C24750yX.A0C(contextA00);
        this.A00 = contextA00;
        this.A03 = C273518x.A00(65562);
        this.A02 = C273518x.A00(16494);
    }

    public static final void A00(final FbUserSession fbUserSession, final C30841Pv c30841Pv, final C1QL c1ql, final String str) {
        if (((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36323199847321606L)) {
            final boolean zA1X = C18N.A1X(C1CO.A08(), 36323199847387143L);
            ((C28521Fb) C272118f.A01(65816)).A00("logCallerInfo", new Runnable() { // from class: X.3Zv
                public static final String __redex_internal_original_name = "DefaultPhoneIdStore$logCallerInfo$1";

                @Override // java.lang.Runnable
                public final void run() {
                    C0M4 c0m4 = c30841Pv.A02.A00;
                    C18N.A0W(c0m4).markerStart(632561682);
                    QuickPerformanceLogger quickPerformanceLoggerA0W = C18N.A0W(c0m4);
                    C1QL c1ql2 = c1ql;
                    quickPerformanceLoggerA0W.markerAnnotate(632561682, "use_case", c1ql2.usecasename);
                    C18N.A0W(c0m4).markerEnd(632561682, zA1X ? (short) 2 : (short) 3);
                    C62112rg c62112rgA0A = C18O.A0A(AbstractC187008qz.A00(), "family_device_id_client_library_usage_event");
                    if (c62112rgA0A.isSampled()) {
                        c62112rgA0A.A7f("use_case_name", c1ql2.usecasename);
                        c62112rgA0A.A5N("should_holdout", Boolean.valueOf(c1ql2.shouldholdout));
                        c62112rgA0A.A7f("holdout_type", c1ql2.holdouttype.toString());
                        c62112rgA0A.A7f(AbstractC93724aA.A00(152), str);
                        c62112rgA0A.Beo();
                    }
                }
            });
        }
    }

    public final C1G8 A01(C1QL c1ql) {
        Context contextA00 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
        C24750yX.A0C(contextA00);
        InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) AbstractC272018e.A08(contextA00, null, 65552);
        FbUserSession fbUserSession = C19p.A07;
        A00(C1BN.A06(interfaceC90234Iy), this, c1ql, "getPhoneIdApi");
        if (c1ql.shouldholdout && C18N.A1X(C1CO.A08(), 36323199847256069L)) {
            C1QM c1qm = c1ql.holdouttype;
            if (c1qm == C1QM.A03) {
                return null;
            }
            if (c1qm == C1QM.A02) {
                C1QO c1qoA00 = C30851Pw.A00((C30851Pw) C273418w.A0D(this.A04));
                String str = c1qoA00.A01;
                long j = c1qoA00.A00;
                String packageName = this.A00.getPackageName();
                if (TKT.A00().containsKey(packageName)) {
                    packageName = AnonymousClass001.A0c(packageName, TKT.A00());
                }
                return new C1G8(str, j, packageName);
            }
        }
        return ((C28601Fl) this.A01.A00.get()).A00();
    }

    @NeverInline
    public final String A02(FbUserSession fbUserSession, C1QL c1ql) {
        C24750yX.A0G(fbUserSession, 0);
        A00(fbUserSession, this, c1ql, "getUniquePhoneIdApi");
        C1G8 c1g8A01 = A01(c1ql);
        if (c1g8A01 != null) {
            return c1g8A01.A01;
        }
        return null;
    }

    public final String A03(C1QL c1ql) {
        A00(C1BN.A05(C18N.A0D()), this, c1ql, "getAsynchronizedFamilyDeviceID");
        if (c1ql.shouldholdout && C18N.A1X(C1CO.A08(), 36323199847256069L)) {
            C1QM c1qm = c1ql.holdouttype;
            if (c1qm == C1QM.A03) {
                return null;
            }
            if (c1qm == C1QM.A02) {
                return C30851Pw.A01(C273418w.A0D(this.A04));
            }
        }
        return ((C28601Fl) C273418w.A0D(this.A01)).A07.getString("phone_id", null);
    }

    public final String A04(C1QL c1ql) {
        Context contextA00 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
        C24750yX.A0C(contextA00);
        InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) AbstractC272018e.A08(contextA00, null, 65552);
        FbUserSession fbUserSession = C19p.A07;
        return A02(C1BN.A06(interfaceC90234Iy), c1ql);
    }
}
