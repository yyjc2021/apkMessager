package p000X;

import com.facebook.traffic.knob.InbandTelemetryBweEstimate;
import com.facebook.video.common.playerorigin.PlayerOrigin;
import com.facebook.video.exoserviceclient.FbVpsController;
import java.util.Set;

/* renamed from: X.Oh9 */
/* loaded from: classes10.dex */
public final class C50927Oh9 {
    public final C273418w A00;
    public final C273418w A01;
    public final C273418w A02;
    public final FbVpsController A03;

    public C50927Oh9(FbVpsController fbVpsController) {
        C24750yX.A0G(fbVpsController, 1);
        this.A03 = fbVpsController;
        this.A01 = C273518x.A00(114772);
        this.A02 = C273518x.A00(147565);
        this.A00 = C273518x.A00(147566);
    }

    public static final void A00(C50927Oh9 c50927Oh9, Set set, boolean z, boolean z2, boolean z3) {
        C115635cD c115635cD = c50927Oh9.A03.A0Y;
        if (c115635cD != null) {
            C0T6.A01("HeroManager.cancelPrefetchForModule", -1245638873);
            try {
                CharSequence[] charSequenceArr = (CharSequence[]) set.toArray(new String[0]);
                StringBuilder sbA0k = AnonymousClass001.A0k();
                int length = charSequenceArr.length;
                if (length > 0) {
                    sbA0k.append(charSequenceArr[0]);
                    for (int i = 1; i < length; i++) {
                        sbA0k.append((CharSequence) InbandTelemetryBweEstimate.COMPACT_DEBUG_STR_DELIMITER_LEVEL_1);
                        sbA0k.append(charSequenceArr[i]);
                    }
                }
                AbstractC116665e2.A02("cancelPrefetchForModule: %s", sbA0k.toString());
                C116475dj c116475dj = c115635cD.A0C;
                String strA00 = AbstractC50917Ogz.A00(C0RG.A0C);
                C02M.A05("UnifiedPrefetchManager.cancelPrefetchForModule", 1402651562);
                try {
                    C116475dj.A0B(c116475dj, c116475dj.A03.A03(new C50928OhA(c116475dj, set, z, z2, z3), strA00));
                    C02M.A00(190625477);
                    C0T6.A00(390534574);
                } catch (Throwable th) {
                    C02M.A00(948009620);
                    throw th;
                }
            } catch (Throwable th2) {
                C0T6.A00(-1404854619);
                throw th2;
            }
        }
    }

    public final PlayerOrigin A01(PlayerOrigin playerOrigin) {
        EnumC131616Hn enumC131616Hn;
        C0M4 c0m4 = this.A00.A00;
        if (!C18N.A1X(C103434sb.A01((C103434sb) c0m4.get()), 36310894798571175L)) {
            return playerOrigin;
        }
        boolean zA1X = C18N.A1X(C103434sb.A01((C103434sb) c0m4.get()), 36310894799947438L);
        String str = playerOrigin.A00;
        if (zA1X) {
            if (C24750yX.areEqual(str, "FEED")) {
                enumC131616Hn = EnumC131616Hn.A1O;
            } else if (C24750yX.areEqual(str, "WATCH_FEED")) {
                enumC131616Hn = EnumC131616Hn.A26;
            }
            return new PlayerOrigin(enumC131616Hn, playerOrigin.A01);
        }
        return new PlayerOrigin(C24750yX.A04(str), playerOrigin.A01);
    }
}
