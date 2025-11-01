package p000X;

import com.facebook.video.heroplayer.ipc.SubtitleConfiguration;
import com.facebook.video.heroplayer.setting.HeroPlayerSetting;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* renamed from: X.6L9, reason: invalid class name */
/* loaded from: classes4.dex */
public abstract class C6L9 {
    /* JADX WARN: Removed duplicated region for block: B:100:0x015b  */
    /* JADX WARN: Removed duplicated region for block: B:102:0x015f  */
    /* JADX WARN: Removed duplicated region for block: B:104:0x0164  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x016e  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x017b  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x0181  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x0195  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x002a  */
    /* JADX WARN: Removed duplicated region for block: B:168:0x0224 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:169:? A[LOOP:1: B:129:0x01ba->B:169:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:180:0x01aa A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0043  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x004d  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0054 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0074  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00a0  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00c4  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x0119  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x011e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static C6LC A00(InterfaceC56100Rvq interfaceC56100Rvq, C132016Je c132016Je, InterfaceC56023RuT interfaceC56023RuT, HeroPlayerSetting heroPlayerSetting, C6NL c6nl) {
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        List list;
        Iterator it;
        int iOrdinal;
        String str;
        List list2;
        Iterator it2;
        int i;
        boolean zA1U;
        String strA00;
        Boolean bool;
        C6LC c6lc = new C6LC(C6LA.A0H);
        boolean zA01 = c132016Je.A01();
        C115315be c115315be = heroPlayerSetting.abrSetting;
        if (!zA01 ? c115315be.shouldFilterHardwareCapabilities : c115315be.liveShouldFilterHardwareCapabilities) {
            c6lc.A0R = true;
            c6lc.A0U = true;
            ((S0S) c6lc).A0E = Integer.MAX_VALUE;
            ((S0S) c6lc).A0F = Integer.MAX_VALUE;
        }
        if (!heroPlayerSetting.gen.exceeds_capabilities_if_all_filtered_refactor) {
            c6lc.A0A = heroPlayerSetting.exceedRendererCapabilitiesIfAllFilteredOut;
        }
        if (c115315be.enableAudioAbrEvaluator || c115315be.enableAudioIbrEvaluator) {
            z = true;
        } else {
            z = false;
            if (c115315be.enableMultiAudioSupport) {
            }
        }
        c6lc.A04 = z;
        c6lc.A0S = true;
        if (c6nl != null && c6nl.A0S) {
            c6lc.A02 = true;
            c6lc.A06 = true;
            C115275bZ c115275bZ = heroPlayerSetting.exoPlayerUpgradeSetting;
            if (c115275bZ != null) {
                boolean z5 = c115275bZ.enableVideoMixedDecoderAdaptivenessForMcm;
                c6lc.A05 = z5;
                if (c115275bZ != null) {
                    z2 = true;
                    if (!c115275bZ.enableAudioMixedDecoderAdaptivenessForMcm) {
                        z2 = false;
                    }
                }
            }
            if (heroPlayerSetting.enableInPlayAudioDubbingSwitch) {
                it2 = ((QOF) list2.get(0)).A03.iterator();
                i = 0;
                while (it2.hasNext()) {
                }
                if (i > 1) {
                }
            }
            C131986Jb c131986Jb = c132016Je.A0R;
            C6J3 c6j3 = C6J3.values()[c132016Je.A0E];
            if (c131986Jb.A05 != null) {
            }
            z4 = heroPlayerSetting.enableEmsgTrackForAll;
            if (c6nl != null) {
                if (heroPlayerSetting.enableVodTextTrackSwitching) {
                    it = list.iterator();
                    while (true) {
                        z3 = true;
                        if (it.hasNext()) {
                        }
                    }
                }
            }
            if (!z3) {
                c6lc.A07(2, true);
            }
            if (!z4) {
            }
            iOrdinal = c6j3.ordinal();
            if (iOrdinal == 2) {
            }
            interfaceC56100Rvq.accept(c6lc);
            return c6lc;
        }
        C115275bZ c115275bZ2 = heroPlayerSetting.exoPlayerUpgradeSetting;
        if (c115275bZ2 != null) {
            c6lc.A05 = c115275bZ2.enableVideoMixedDecoderAdaptiveness;
            z2 = c115275bZ2.enableAudioMixedDecoderAdaptiveness;
        }
        if (heroPlayerSetting.enableInPlayAudioDubbingSwitch && c6nl != null && (list2 = c6nl.A0P) != null && list2.size() != 0) {
            it2 = ((QOF) list2.get(0)).A03.iterator();
            i = 0;
            while (it2.hasNext()) {
                if (((QXX) it2.next()).A05 == 1) {
                    i++;
                }
            }
            if (i > 1) {
                C116885eQ c116885eQ = C116885eQ.A02;
                synchronized (c116885eQ) {
                    zA1U = AnonymousClass001.A1U(C116885eQ.A00.invoke());
                }
                if (zA1U) {
                    ((S0S) c6lc).A0B = 0;
                } else {
                    Iterator it3 = c132016Je.A0c.iterator();
                    while (true) {
                        if (it3.hasNext()) {
                            C7YO c7yo = (C7YO) it3.next();
                            if (c6nl.A0P.get(0) == null || C6NL.A01(c6nl, 0) == null) {
                                bool = false;
                                if (!bool.booleanValue()) {
                                    ((S0S) c6lc).A0B = c7yo.A00.intValue();
                                    strA00 = c7yo.A01;
                                    break;
                                }
                            } else {
                                for (QXX qxx : C6NL.A01(c6nl, 0)) {
                                    if (qxx.A05 == 1) {
                                        Iterator it4 = qxx.A0D.iterator();
                                        while (it4.hasNext()) {
                                            C132756Mc c132756Mc = ((AbstractC54000QlN) it4.next()).A03;
                                            if (c132756Mc.A0J == c7yo.A00.intValue()) {
                                                C6PB c6pbA00 = C6PB.A00(c132756Mc);
                                                if (AbstractC57752iI.A00(c6pbA00 != null ? c6pbA00.A0A : c132756Mc.A0a, c7yo.A01)) {
                                                    bool = true;
                                                    break;
                                                }
                                            }
                                        }
                                    }
                                }
                                bool = false;
                                if (!bool.booleanValue()) {
                                }
                            }
                        } else {
                            strA00 = c132016Je.A0W;
                            if (strA00 == null) {
                                strA00 = c116885eQ.A00();
                            }
                        }
                    }
                    c6lc.A08(strA00);
                    c6lc.A0K = S0S.A01(new String[]{strA00});
                }
            }
        }
        C131986Jb c131986Jb2 = c132016Je.A0R;
        C6J3 c6j32 = C6J3.values()[c132016Je.A0E];
        z3 = c131986Jb2.A05 != null || (c6nl != null && (!(c6nl.A0P.size() <= 0 || c6nl.A0P.get(0) == null || C6NL.A01(c6nl, 0) == null || C6NL.A01(c6nl, 0).isEmpty() || C6NL.A01(c6nl, 0).get(0) == null || ((QXX) C6NL.A01(c6nl, 0).get(0)).A0B == null || ((QXX) C6NL.A01(c6nl, 0).get(0)).A0B.isEmpty()) || (c6nl.A0W && heroPlayerSetting.enableUsingASRCaptions)));
        z4 = heroPlayerSetting.enableEmsgTrackForAll;
        if (c6nl != null && c6nl.A0W && heroPlayerSetting.enableUsingASRCaptions) {
            ArrayList arrayListA03 = C6N8.A03(c6nl);
            if (arrayListA03 == null || arrayListA03.size() != 1 || (str = ((AbstractC54000QlN) arrayListA03.get(0)).A03.A0a) == null || "default".equals(str)) {
                z3 = false;
            } else {
                c6lc.A09(str);
                z3 = true;
                interfaceC56023RuT.CxC(new C132066Jk(str, Collections.singletonList(str), true));
            }
        } else if (heroPlayerSetting.enableVodTextTrackSwitching && (list = c131986Jb2.A0L) != null) {
            it = list.iterator();
            while (true) {
                z3 = true;
                if (it.hasNext()) {
                    z3 = !list.isEmpty();
                    break;
                }
                SubtitleConfiguration subtitleConfiguration = (SubtitleConfiguration) it.next();
                if (subtitleConfiguration.A02) {
                    String str2 = subtitleConfiguration.A01;
                    c6lc.A0S = str2 == null;
                    c6lc.A09(str2);
                }
            }
        }
        if (!z3 || heroPlayerSetting.disableLiveCaptioningOnPlayerInit) {
            c6lc.A07(2, true);
        }
        if (!z4) {
            c6lc.A07(3, true);
        }
        iOrdinal = c6j32.ordinal();
        if (iOrdinal == 2) {
            c6lc.A07(1, true);
        } else if (iOrdinal == 1) {
            c6lc.A07(0, true);
            c6lc.A07(2, true);
        }
        interfaceC56100Rvq.accept(c6lc);
        return c6lc;
        c6lc.A01 = z2;
        if (heroPlayerSetting.enableInPlayAudioDubbingSwitch) {
        }
        C131986Jb c131986Jb22 = c132016Je.A0R;
        C6J3 c6j322 = C6J3.values()[c132016Je.A0E];
        if (c131986Jb22.A05 != null) {
        }
        z4 = heroPlayerSetting.enableEmsgTrackForAll;
        if (c6nl != null) {
        }
        if (!z3) {
        }
        if (!z4) {
        }
        iOrdinal = c6j322.ordinal();
        if (iOrdinal == 2) {
        }
        interfaceC56100Rvq.accept(c6lc);
        return c6lc;
    }
}
