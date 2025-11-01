package p000X;

import android.content.Context;
import com.facebook.cameracore.mediapipeline.arengineservices.interfaces.EffectAttribution;
import com.facebook.cameracore.mediapipeline.arengineservices.interfaces.EffectManifest;
import com.facebook.cameracore.mediapipeline.arengineservices.interfaces.EffectServiceHost;
import com.facebook.cameracore.mediapipeline.services.audio.implementation.AudioPlatformComponentHostImpl;
import com.facebook.cameracore.mediapipeline.services.audio.interfaces.AudioPlatformComponentHost;
import com.facebook.common.callercontext.CallerContext;
import java.util.Map;

/* loaded from: classes10.dex */
public final class P1u extends AbstractC201739hl {

    /* renamed from: $t */
    public final int f3113$t;
    public final Object A00;
    public final Object A01;

    public P1u(Object obj, Object obj2, int i) {
        this.f3113$t = i;
        this.A01 = obj2;
        this.A00 = obj;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x002b  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0094  */
    /* JADX WARN: Removed duplicated region for block: B:54:? A[RETURN, SYNTHETIC] */
    @Override // p000X.AbstractC201739hl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void A01(EffectAttribution effectAttribution, EffectManifest effectManifest, EffectServiceHost effectServiceHost, String str) {
        boolean z;
        Map map;
        EnumC52154Pde enumC52154Pde;
        EnumC174368Cd enumC174368Cd;
        AudioPlatformComponentHost audioPlatformComponentHost;
        switch (this.f3113$t) {
            case 0:
                C24750yX.A0G(effectManifest, 1);
                AudioPlatformComponentHost audioPlatformComponentHost2 = effectServiceHost.getAudioPlatformComponentHost();
                if (audioPlatformComponentHost2 != null) {
                    z = ((AudioPlatformComponentHostImpl) audioPlatformComponentHost2).mIsCaptureEnabled;
                }
                R3N r3n = (R3N) this.A01;
                r3n.A0F.A01 = z;
                r3n.A02 = effectManifest;
                C52447PnX c52447PnX = r3n.A0A;
                Context context = r3n.A00;
                EnumC52154Pde enumC52154Pde2 = effectManifest.specifiedCameraFacing;
                C24750yX.A0B(enumC52154Pde2);
                C53385QEw c53385QEw = r3n.A0D;
                EnumC174368Cd enumC174368Cd2 = ((AbstractC51679OxY) R7L.A00(c53385QEw.A00.A07)).A00 == 1 ? EnumC174368Cd.FRONT : EnumC174368Cd.BACK;
                C41793Jng c41793Jng = c53385QEw.A00;
                boolean z2 = c41793Jng.A0m.get();
                C24750yX.A0G(context, 0);
                if (!z2 || enumC52154Pde2 == c52447PnX.A00) {
                    return;
                }
                c52447PnX.A00 = enumC52154Pde2;
                int iOrdinal = enumC52154Pde2.ordinal();
                if (iOrdinal != 0) {
                    if (iOrdinal == 1) {
                        map = c52447PnX.A01;
                        enumC52154Pde = EnumC52154Pde.FRONT;
                        if (!map.containsKey(enumC52154Pde)) {
                            enumC174368Cd = EnumC174368Cd.FRONT;
                            if (enumC174368Cd2 != enumC174368Cd) {
                                return;
                            } else {
                                return;
                            }
                        }
                    } else {
                        if (iOrdinal != 2) {
                            throw C18N.A16();
                        }
                        map = c52447PnX.A01;
                        enumC52154Pde = EnumC52154Pde.BACK;
                        if (!map.containsKey(enumC52154Pde)) {
                            enumC174368Cd = EnumC174368Cd.BACK;
                            if (enumC174368Cd2 != enumC174368Cd || !QV5.A00(context.getPackageManager()).contains(enumC174368Cd)) {
                                return;
                            }
                        }
                    }
                    if (c41793Jng.A0m.get()) {
                        return;
                    }
                    c41793Jng.A0o = true;
                    C273418w.A0E(c41793Jng.A0K).execute(c41793Jng.A0g);
                    return;
                }
                map = c52447PnX.A01;
                enumC52154Pde = EnumC52154Pde.UNSPECIFIED;
                if (!map.containsKey(enumC52154Pde)) {
                    return;
                }
                if (enumC174368Cd2 == map.get(enumC52154Pde)) {
                    return;
                }
                if (c41793Jng.A0m.get()) {
                }
                break;
            case 1:
                if (((C53916QiY) this.A01).A06 == null || (audioPlatformComponentHost = effectServiceHost.getAudioPlatformComponentHost()) == null) {
                    return;
                }
                ((AudioPlatformComponentHostImpl) audioPlatformComponentHost).mIsCaptureEnabled = false;
                return;
            default:
                return;
        }
    }

    @Override // p000X.AbstractC201739hl
    public void A02(EffectManifest effectManifest) {
        if (this.f3113$t == 0) {
            C24750yX.A0G(effectManifest, 0);
            boolean z = effectManifest.supportsLandscape;
            ((R3N) this.A01).A0D.A00.A0c.CyR(z);
        }
    }

    @Override // p000X.AbstractC201739hl
    public void A03(String str) {
        switch (this.f3113$t) {
            case 1:
                C24750yX.A0G(str, 0);
                QF1 qf1 = (QF1) this.A00;
                if (qf1 != null) {
                    C53779Qay c53779Qay = qf1.A00.A00;
                    C42349K4c c42349K4c = c53779Qay.A06.A00;
                    CallerContext callerContext = C42349K4c.A1j;
                    if (c42349K4c.A1L.A0T.A01) {
                        AbstractC93754aD.A0I(c53779Qay.A05).post(new RunnableC42943KRv(c53779Qay));
                        return;
                    }
                    return;
                }
                return;
            case 2:
                C53916QiY c53916QiY = (C53916QiY) this.A01;
                R2F r2f = c53916QiY.A04;
                if (r2f == null) {
                    throw AnonymousClass001.A0P("Required value was null.");
                }
                C174378Ce c174378Ce = c53916QiY.A03;
                if (c174378Ce == null) {
                    throw AnonymousClass001.A0P("Required value was null.");
                }
                r2f.DEj(null, new C54347R1u(this.A00, 1), c174378Ce, null);
                return;
            default:
                return;
        }
    }
}
