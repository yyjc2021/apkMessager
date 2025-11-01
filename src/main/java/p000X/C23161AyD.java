package p000X;

import android.app.Application;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProvider;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import java.util.concurrent.ConcurrentHashMap;
import redex.C$StoreFenceHelper;

/* renamed from: X.AyD, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C23161AyD extends ViewModelProvider.AndroidViewModelFactory {
    public Application A00;
    public FbUserSession A01;
    public MigColorScheme A02;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:13:0x00a5  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x00c6  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0061  */
    @Override // androidx.lifecycle.ViewModelProvider.AndroidViewModelFactory, androidx.lifecycle.ViewModelProvider.NewInstanceFactory, androidx.lifecycle.ViewModelProvider.Factory
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public ViewModel create(Class cls) {
        C23100Ax7 c23100Ax7;
        C24750yX.A0G(cls, 0);
        if (cls.isAssignableFrom(C23099Ax6.class)) {
            Application application = this.A00;
            FbUserSession fbUserSession = this.A01;
            MigColorScheme migColorScheme = this.A02;
            C18P.A1I(application, fbUserSession);
            C23099Ax6 c23099Ax6 = new C23099Ax6(application);
            c23099Ax6.A00 = application;
            c23099Ax6.A01 = fbUserSession;
            c23099Ax6.A04 = migColorScheme;
            c23099Ax6.A03 = (CWw) C1C7.A02(null, fbUserSession, 82527);
            c23099Ax6.A02 = AbstractC22354AkF.A0G();
            String strA0t = C18N.A0t(application, 2132034747);
            String strA0t2 = C18N.A0t(application, 2132018197);
            C34781ei.A02(AbstractC22357AkI.A0P(c23099Ax6.A02));
            if (C34801ek.A00(fbUserSession)) {
                boolean z = C18N.A1X(C1CO.A03(), 72340211475943899L);
                boolean zA1A = AbstractC22357AkI.A0P(c23099Ax6.A02).A1A(fbUserSession);
                boolean zA19 = AbstractC22357AkI.A0P(c23099Ax6.A02).A19(fbUserSession);
                boolean zA1H = AbstractC22357AkI.A0P(c23099Ax6.A02).A1H(fbUserSession);
                if (C18N.A1X(AbstractC22353AkE.A0i(AbstractC22357AkI.A0P(c23099Ax6.A02)), 72340890080778348L)) {
                    boolean z2 = C18N.A1X(C1CO.A03(), 72340890080843885L);
                    if (C18N.A1X(AbstractC22353AkE.A0i(AbstractC22357AkI.A0P(c23099Ax6.A02)), 72340890080778348L)) {
                        boolean z3 = C18N.A1X(C1CO.A03(), 72340890081695857L);
                        if (migColorScheme != null) {
                            C34781ei.A02(AbstractC22357AkI.A0P(AbstractC26674Chi.A00));
                        }
                        C17700kr c17700kr = C17700kr.A00;
                        C24750yX.A0G(c17700kr, 12);
                        BRN brnA00 = BRN.A00(strA0t, strA0t2, z, zA1A, zA19);
                        brnA00.A0B = zA1H;
                        brnA00.A0A = z2;
                        brnA00.A09 = z3;
                        brnA00.A00 = null;
                        brnA00.A05 = false;
                        brnA00.A04 = false;
                        brnA00.A03 = c17700kr;
                        c23099Ax6.A07 = AbstractC22355AkG.A11(brnA00);
                        c23099Ax6.A06 = AbstractC22352AkD.A10(c17700kr);
                        c23100Ax7 = c23099Ax6;
                    }
                }
            }
        } else if (cls.isAssignableFrom(C23085Awq.class)) {
            Application application2 = this.A00;
            FbUserSession fbUserSession2 = this.A01;
            C18P.A1I(application2, fbUserSession2);
            C23085Awq c23085Awq = new C23085Awq(application2);
            c23085Awq.A00 = application2;
            c23085Awq.A01 = fbUserSession2;
            c23085Awq.A03 = (CWw) C1C7.A05(fbUserSession2, 82527);
            C273418w c273418wA0G = AbstractC22354AkF.A0G();
            c23085Awq.A02 = c273418wA0G;
            c23085Awq.A04 = AbstractC22352AkD.A10(new BTG(AbstractC22357AkI.A0P(c273418wA0G).A1A(fbUserSession2), AbstractC22357AkI.A0P(c23085Awq.A02).A1H(fbUserSession2)));
            c23100Ax7 = c23085Awq;
        } else {
            if (!cls.isAssignableFrom(C23100Ax7.class)) {
                throw AbstractC22363AkO.A0h(cls);
            }
            Application application3 = this.A00;
            FbUserSession fbUserSession3 = this.A01;
            C24750yX.A0H(application3, 1, fbUserSession3);
            C23100Ax7 c23100Ax72 = new C23100Ax7(application3);
            c23100Ax72.A00 = application3;
            c23100Ax72.A01 = fbUserSession3;
            c23100Ax72.A02 = AbstractC22354AkF.A0G();
            c23100Ax72.A03 = (CWw) C1C7.A02(null, fbUserSession3, 82527);
            boolean zA1A2 = AbstractC22357AkI.A0P(c23100Ax72.A02).A1A(fbUserSession3);
            boolean zA1H2 = AbstractC22357AkI.A0P(c23100Ax72.A02).A1H(fbUserSession3);
            C17700kr c17700kr2 = C17700kr.A00;
            C24750yX.A0G(c17700kr2, 6);
            BRB brb = new BRB();
            brb.A02 = false;
            brb.A04 = false;
            brb.A03 = zA1A2;
            brb.A05 = zA1H2;
            brb.A00 = null;
            brb.A01 = c17700kr2;
            c23100Ax72.A08 = AbstractC22355AkG.A11(brb);
            BRA bra = new BRA();
            bra.A03 = false;
            bra.A05 = false;
            bra.A04 = true;
            bra.A00 = null;
            bra.A01 = c17700kr2;
            bra.A02 = c17700kr2;
            c23100Ax72.A07 = AbstractC22355AkG.A11(bra);
            c23100Ax72.A06 = AbstractC22352AkD.A10(new BRZ("", "", "", 1));
            c23100Ax72.A05 = "";
            C25649C0e c25649C0e = C25649C0e.A00;
            C24750yX.A0G(c25649C0e, 0);
            C27490Cvz c27490Cvz = new C27490Cvz();
            c27490Cvz.A00 = c25649C0e;
            c27490Cvz.A01 = new ConcurrentHashMap();
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            c23100Ax72.A04 = c27490Cvz;
            c23100Ax7 = c23100Ax72;
        }
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c23100Ax7;
    }
}
