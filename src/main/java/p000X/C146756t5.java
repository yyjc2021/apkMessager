package p000X;

import android.content.Context;
import android.os.Parcelable;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.inject.FbInjector;
import com.facebook.messaging.composer.stax.theme.model.MigComposerColorTheme;
import com.facebook.messaging.msys.thread.componentcreator.threadview.initparams.ThreadViewAiBotParamsMetadata;
import com.facebook.messaging.threadview.scheme.interfaces.ThreadViewColorScheme;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.mig.scheme.schemes.delegating.DelegatingMigColorScheme;
import com.facebook.orca.R$color.C01872;
import com.facebook.xapp.messaging.map.HeterogeneousMap;

/* renamed from: X.6t5 */
/* loaded from: classes4.dex */
public final class C146756t5 implements EBM {
    public final FbUserSession A00;
    public final C1Ae A01;
    public final C273418w A02 = C273518x.A00(68520);

    public C146756t5(C1Ae c1Ae) {
        this.A01 = c1Ae;
        C271918d c271918d = new C271918d(c1Ae.A00.A00, 65552);
        FbUserSession fbUserSession = C19p.A07;
        this.A00 = C1BN.A06((InterfaceC90234Iy) c271918d.get());
    }

    public final MigComposerColorTheme A00() {
        Parcelable.Creator creator = HeterogeneousMap.CREATOR;
        return AWX(C35811gf.A02(), null, null, null, 1, 0);
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x007b A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:74:0x0071  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x00c6  */
    @Override // p000X.EBM
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ MigComposerColorTheme AWX(HeterogeneousMap heterogeneousMap, Integer num, Integer num2, Integer num3, int i, int i2) {
        int iB7P = i2;
        Integer num4 = num2;
        C24750yX.A0G(heterogeneousMap, 5);
        ThreadViewColorScheme threadViewColorScheme = (ThreadViewColorScheme) AbstractC272018e.A09(this.A01.A00.A00, 66153);
        Context contextA00 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
        C24750yX.A0C(contextA00);
        MigColorScheme migColorScheme = threadViewColorScheme.A0E;
        if (migColorScheme != null) {
            int iIntValue = num != null ? num.intValue() : ((C125365vF) this.A02.A00.get()).A00(contextA00, C01872._name_removed__res_0x7f1800d7);
            int iIntValue2 = num3 != null ? num3.intValue() : threadViewColorScheme.A00;
            ThreadViewAiBotParamsMetadata threadViewAiBotParamsMetadata = (ThreadViewAiBotParamsMetadata) heterogeneousMap.A00(ThreadViewAiBotParamsMetadata.A10);
            if (threadViewAiBotParamsMetadata != null && threadViewAiBotParamsMetadata.A0P) {
                Context contextA0D = C18N.A0D();
                if (iB7P != -1) {
                    if (i2 == 0) {
                        Number number = (Number) AbstractC12100Xa.A0X(AbstractC84463wF.A00(AZM()));
                        if (number != null) {
                            iB7P = number.intValue();
                        }
                    }
                    C272118f.A01(67762);
                    if (C34781ei.A0Y(this.A00)) {
                        migColorScheme = (DelegatingMigColorScheme) C272118f.A01(82588);
                        C24750yX.A0K(migColorScheme, AbstractC36434HSp.A00(368));
                        if (migColorScheme != null) {
                            num4 = 0;
                            iIntValue2 = ((C125365vF) C273418w.A0D(this.A02)).A00(contextA0D, C01872._name_removed__res_0x7f1800d6);
                        }
                    } else {
                        num4 = 0;
                    }
                }
                iB7P = migColorScheme.B7P();
                C272118f.A01(67762);
                if (C34781ei.A0Y(this.A00)) {
                }
            } else if (i == 7 || i == 8 || iB7P == -1) {
                iB7P = migColorScheme.B7P();
            } else if (i2 == 0) {
                Number number2 = (Number) AbstractC12100Xa.A0X(AbstractC84463wF.A00(AZM()));
                if (number2 != null) {
                    iB7P = number2.intValue();
                }
            }
            return new MigComposerColorTheme(migColorScheme, num4, iIntValue2, iB7P, iIntValue);
        }
        C2N6.A07(migColorScheme, "colorScheme");
        throw C0RU.createAndThrow();
    }

    @Override // p000X.EBM
    public EnumC84453wE AZM() {
        ThreadViewColorScheme threadViewColorScheme = (ThreadViewColorScheme) AbstractC272018e.A09(this.A01.A00.A00, 66153);
        C33291be c33291be = new C33291be();
        c33291be.A01 = EnumC84453wE.A03;
        c33291be.A00 = EnumC84453wE.A02;
        return (EnumC84453wE) threadViewColorScheme.A0E.CsK(c33291be.A00());
    }
}
