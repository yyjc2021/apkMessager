package p000X;

import com.facebook.video.common.playerorigin.PlayerOrigin;
import com.facebook.video.engine.api.VideoPlayerParams;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;

/* renamed from: X.8uO */
/* loaded from: classes5.dex */
public final class C188378uO {
    /* JADX WARN: Removed duplicated region for block: B:282:0x00f7  */
    /* JADX WARN: Removed duplicated region for block: B:284:0x00fb  */
    /* JADX WARN: Removed duplicated region for block: B:298:0x0132  */
    /* JADX WARN: Removed duplicated region for block: B:351:0x01f2  */
    /* JADX WARN: Removed duplicated region for block: B:361:0x020d  */
    /* JADX WARN: Removed duplicated region for block: B:375:0x023c A[PHI: r4
      0x023c: PHI (r4v9 boolean) = (r4v8 boolean), (r4v10 boolean), (r4v10 boolean), (r4v10 boolean), (r4v10 boolean), (r4v10 boolean) binds: [B:352:0x01f3, B:363:0x0210, B:365:0x0224, B:366:0x0226, B:383:0x0257, B:374:0x023a] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:398:0x028b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean A00(C115585c8 c115585c8, C6I3 c6i3, PlayerOrigin playerOrigin, C6J9 c6j9) {
        String strA19;
        boolean zA1V;
        boolean z;
        int iOrdinal;
        boolean zA1V2;
        boolean zA1V3;
        String strA192;
        String strA193;
        C24750yX.A0G(c115585c8, 3);
        if (playerOrigin == null) {
            return false;
        }
        if (c115585c8.A4C) {
            strA19 = c115585c8.A0M;
        } else {
            strA19 = AbstractC165607oQ.A19(C1DO.A09, c115585c8.A4q, 36874574898463090L);
            c115585c8.A0M = strA19;
            c115585c8.A4C = true;
        }
        List listA00 = C115585c8.A00(strA19);
        PlayerOrigin playerOrigin2 = PlayerOrigin.A0m;
        boolean z2 = true;
        if (playerOrigin != playerOrigin2) {
            String string = playerOrigin.toString();
            Iterator it = listA00.iterator();
            zA1V = false;
            while (it.hasNext()) {
                if (AbstractC18130li.A0V(string, (String) it.next(), false)) {
                    zA1V = true;
                }
            }
            if (!zA1V) {
                if (c115585c8.A4B) {
                    strA193 = c115585c8.A0N;
                } else {
                    strA193 = AbstractC165607oQ.A19(C1DO.A09, c115585c8.A4q, 36874574905672054L);
                    c115585c8.A0N = strA193;
                    c115585c8.A4B = true;
                }
                Iterator it2 = C115585c8.A00(strA193).iterator();
                while (true) {
                    zA1V = true;
                    if (it2.hasNext()) {
                        String strA0h = AnonymousClass001.A0h(it2);
                        if (strA0h.length() > 0 && string != null && string.equalsIgnoreCase(strA0h)) {
                            break;
                        }
                    } else {
                        List<String> list = AbstractC189068vX.A02;
                        if ((list instanceof Collection) && list.isEmpty()) {
                            zA1V = false;
                        } else {
                            for (String str : list) {
                                if (str.length() > 0 && string != null && string.equalsIgnoreCase(str)) {
                                    break;
                                }
                            }
                            zA1V = false;
                        }
                    }
                }
                if (!zA1V) {
                }
            }
            if (c6j9 != null) {
                playerOrigin.toString();
                return zA1V;
            }
            if (!zA1V && c6i3 != null) {
                if (PlayerOrigin.A0r.equals(playerOrigin) && C6I3.A0F.equals(c6i3) && !c6j9.A04() && !c6j9.A03.A1i) {
                    if (c115585c8.A1q) {
                        zA1V3 = c115585c8.A1p;
                    } else {
                        zA1V3 = C18N.A1V(C1DO.A09, c115585c8.A4q, 36311624947666415L);
                        c115585c8.A1p = zA1V3;
                        c115585c8.A1q = true;
                    }
                    if (zA1V3) {
                    }
                } else if (C6I3.A0Q.equals(c6i3) && !c6j9.A04() && !c6j9.A03.A1i) {
                    if (c115585c8.A1o) {
                        zA1V2 = c115585c8.A1n;
                    } else {
                        zA1V2 = C18N.A1V(C1DO.A09, c115585c8.A4q, 36311624947731952L);
                        c115585c8.A1n = zA1V2;
                        c115585c8.A1o = true;
                    }
                    if (zA1V2) {
                        zA1V = true;
                    }
                }
            }
            VideoPlayerParams videoPlayerParams = c6j9.A03;
            boolean z3 = videoPlayerParams.A1i;
            if (z3) {
                if (c115585c8.A0R) {
                    zA1V = c115585c8.A0Q;
                } else {
                    zA1V = C18N.A1V(C1DO.A09, c115585c8.A4q, 36311624944979436L);
                    c115585c8.A0Q = zA1V;
                    c115585c8.A0R = true;
                }
            }
            if (AbstractC189068vX.A09 && c6j9.A02("GraphQLStoryPropsAdBreak") != null && AbstractC18130li.A0V(playerOrigin.toString(), "watch_and_browse", false) && z3 && videoPlayerParams.A0Z == null) {
                zA1V = true;
            }
            if (AbstractC189068vX.A07 && AbstractC18130li.A0V(playerOrigin.toString(), "video_home", false) && z3 && videoPlayerParams.A0Z == null) {
                zA1V = true;
            }
            if (AbstractC189068vX.A03 && AbstractC18130li.A0V(playerOrigin.toString(), "instant_shopping", false) && z3 && videoPlayerParams.A0Z == null) {
                zA1V = true;
            }
            if (AbstractC189068vX.A04 && C24750yX.areEqual(playerOrigin.A01, "fb_shorts_viewer") && z3 && videoPlayerParams.A0Z == null && (!C24750yX.areEqual(c6j9.A02("PlayerBehaviorKey"), "UNIFIED_PLAYER_VDD_IN_WARION") || AbstractC189068vX.A06)) {
                zA1V = true;
            }
            if (playerOrigin.equals(PlayerOrigin.A07)) {
                C0M4 c0m4 = AbstractC189068vX.A00.A00;
                if (!C18N.A1X((InterfaceC90164Io) c0m4.get(), 36311023628257408L)) {
                    if (C18N.A1X((InterfaceC90164Io) c0m4.get(), z3 ? 36311023628126334L : 36311023628191871L)) {
                        zA1V = true;
                    }
                }
            }
            if (!z3) {
                z2 = zA1V;
            } else if ((!playerOrigin.equals(PlayerOrigin.A0G) || !AbstractC189068vX.A08) && (!playerOrigin.equals(PlayerOrigin.A0h) || !AbstractC189068vX.A05)) {
                if (c6i3 == C6I3.A0R) {
                    String str2 = playerOrigin.A00;
                    if (C24750yX.areEqual(str2, EnumC131616Hn.A0F.playerOriginSource)) {
                        z = AbstractC189068vX.A08;
                    } else if (C24750yX.areEqual(str2, EnumC131616Hn.A1p.playerOriginSource)) {
                        z = AbstractC189068vX.A05;
                    }
                    if (z) {
                        zA1V = true;
                    }
                }
                if (videoPlayerParams.A0Z == null) {
                    C24750yX.A0B(c6j9.A01);
                    if (!C18N.A1X(C1CO.A03(), 72340370389734199L) || c6i3 == null || ((iOrdinal = c6i3.ordinal()) == 14 || iOrdinal == 8 ? !(playerOrigin.equals(PlayerOrigin.A08) || playerOrigin.equals(PlayerOrigin.A0f) || playerOrigin.equals(PlayerOrigin.A05)) : !(iOrdinal == 25 || iOrdinal == 28))) {
                    }
                }
            }
            playerOrigin.toString();
            return z2;
        }
        zA1V = false;
        if (playerOrigin != playerOrigin2) {
            String string2 = playerOrigin.toString();
            if (c115585c8.A4A) {
                strA192 = c115585c8.A0L;
            } else {
                strA192 = AbstractC165607oQ.A19(C1DO.A09, c115585c8.A4q, 36874574903968117L);
                c115585c8.A0L = strA192;
                c115585c8.A4A = true;
            }
            for (String str3 : C115585c8.A00(strA192)) {
                if (str3.length() > 0 && string2 != null && string2.equalsIgnoreCase(str3)) {
                    zA1V = true;
                }
            }
        }
        if (c6j9 != null) {
        }
    }
}
