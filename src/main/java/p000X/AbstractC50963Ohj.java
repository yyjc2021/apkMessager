package p000X;

import android.content.Context;
import com.facebook.spherical.video.model.SphericalVideoParams;
import com.facebook.video.common.playerorigin.PlayerOrigin;
import com.facebook.video.engine.api.VideoPlayerParams;
import com.google.common.collect.ImmutableCollection;
import com.google.common.collect.ImmutableMap;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* renamed from: X.Ohj */
/* loaded from: classes10.dex */
public abstract class AbstractC50963Ohj {
    public static final long A00(String str) throws NumberFormatException {
        long j = 0;
        if (str == null) {
            return 0L;
        }
        try {
            j = Long.parseLong(str);
            return j;
        } catch (NumberFormatException e) {
            AbstractC19000nL.A04("VideoLoggingUtils", AbstractC10760Rg.A0a("Failed to parse videoId as Long: '", str, '\''), e);
            return j;
        }
    }

    public static final String A01(C55592e6 c55592e6) {
        List list;
        C24750yX.A0G(c55592e6, 0);
        Context contextA0H = C18P.A0H();
        C24750yX.A0C(contextA0H);
        AbstractC93754aD.A13(contextA0H);
        if (!C18N.A1X(C1CO.A03(), 72342457743844136L)) {
            synchronized (c55592e6) {
                list = c55592e6.A03;
            }
            C55742eN c55742eN = list != null ? (C55742eN) AbstractC12100Xa.A0X(list) : null;
            ArrayList arrayListA0t = AnonymousClass001.A0t();
            if (c55742eN != null) {
                String str = c55742eN.A06;
                if (str != null) {
                    arrayListA0t.add(str);
                }
                String str2 = c55742eN.A08;
                if (str2 != null) {
                    arrayListA0t.add(str2);
                }
            }
            if (arrayListA0t.isEmpty()) {
                return null;
            }
            StringBuilder sbA0k = AnonymousClass001.A0k();
            int size = arrayListA0t.size();
            for (int i = 0; i < size; i++) {
                sbA0k.append((String) arrayListA0t.get(i));
                if (i < arrayListA0t.size() - 1) {
                    sbA0k.append(':');
                }
            }
            return sbA0k.toString();
        }
        try {
            synchronized (c55592e6) {
                List list2 = c55592e6.A03;
                C55742eN c55742eN2 = list2 != null ? (C55742eN) AbstractC12100Xa.A0X(list2) : null;
                ArrayList arrayListA0t2 = AnonymousClass001.A0t();
                if (c55742eN2 != null) {
                    String str3 = c55742eN2.A06;
                    if (str3 != null) {
                        arrayListA0t2.add(str3);
                    }
                    String str4 = c55742eN2.A08;
                    if (str4 != null) {
                        arrayListA0t2.add(str4);
                    }
                }
                if (arrayListA0t2.isEmpty()) {
                    return null;
                }
                StringBuilder sbA0k2 = AnonymousClass001.A0k();
                int size2 = arrayListA0t2.size();
                for (int i2 = 0; i2 < size2; i2++) {
                    sbA0k2.append((String) arrayListA0t2.get(i2));
                    if (i2 < arrayListA0t2.size() - 1) {
                        sbA0k2.append(':');
                    }
                }
                return sbA0k2.toString();
            }
        } catch (Exception e) {
            AbstractC50863Ofy.A1P(e, "VideoLoggingUtils", "Exception caught while getting attribution ID v2 root");
            return null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:65:0x004c  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x005e  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x0072  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void A02(C2R7 c2r7, VideoPlayerParams videoPlayerParams, String str) {
        boolean z;
        SphericalVideoParams sphericalVideoParams;
        EnumC51013OiX enumC51013OiXA00;
        int i;
        Set set;
        PhL phL;
        C6J2 c6j2;
        if (videoPlayerParams != null) {
            if (str == null || !videoPlayerParams.A1a) {
                c2r7.A0G("playback_is_live_streaming", videoPlayerParams.A1a);
                z = videoPlayerParams.A1M;
                c2r7.A0G("playback_is_broadcast", z);
                c2r7.A0G("is_servable_via_fbms", videoPlayerParams.A1g);
                if (z && (c6j2 = videoPlayerParams.A0Y) != null) {
                    c2r7.A0E("playback_broadcast_status", c6j2.toString());
                }
                sphericalVideoParams = videoPlayerParams.A0Z;
                if (sphericalVideoParams != null && (phL = sphericalVideoParams.A06) != null) {
                    c2r7.A0E("projection", String.valueOf(phL));
                }
                enumC51013OiXA00 = videoPlayerParams.A00();
                if (enumC51013OiXA00 != null) {
                    c2r7.A0E(AbstractC93724aA.A00(975), String.valueOf(enumC51013OiXA00));
                }
                i = videoPlayerParams.A0N;
                if (i != -1) {
                    c2r7.A0C(C18M.A00(585), i);
                }
                c2r7.A0G("is_spherical_fallback", videoPlayerParams.A1h);
                set = C115545c3.A15;
                if (set != null) {
                    if (set.contains(str)) {
                        c2r7.A0G(AbstractC93724aA.A00(1183), true);
                    }
                    ImmutableMap immutableMap = videoPlayerParams.A0e;
                    if (immutableMap != null) {
                        C4GG c4ggA0e = C18N.A0e((ImmutableCollection) immutableMap.entrySet());
                        while (c4ggA0e.hasNext()) {
                            Map.Entry entryA13 = AnonymousClass001.A13(c4ggA0e);
                            C24750yX.A0F(entryA13);
                            c2r7.A0E(AnonymousClass001.A0j(entryA13), AnonymousClass001.A0i(entryA13));
                        }
                        return;
                    }
                    return;
                }
            } else {
                Set set2 = C115545c3.A15;
                if (set2 != null) {
                    set2.add(str);
                    c2r7.A0G("playback_is_live_streaming", videoPlayerParams.A1a);
                    z = videoPlayerParams.A1M;
                    c2r7.A0G("playback_is_broadcast", z);
                    c2r7.A0G("is_servable_via_fbms", videoPlayerParams.A1g);
                    if (z) {
                        c2r7.A0E("playback_broadcast_status", c6j2.toString());
                    }
                    sphericalVideoParams = videoPlayerParams.A0Z;
                    if (sphericalVideoParams != null) {
                        c2r7.A0E("projection", String.valueOf(phL));
                    }
                    enumC51013OiXA00 = videoPlayerParams.A00();
                    if (enumC51013OiXA00 != null) {
                    }
                    i = videoPlayerParams.A0N;
                    if (i != -1) {
                    }
                    c2r7.A0G("is_spherical_fallback", videoPlayerParams.A1h);
                    set = C115545c3.A15;
                    if (set != null) {
                    }
                }
            }
            C24750yX.A0O("potentialTransitionVideos");
            throw C0RU.createAndThrow();
        }
    }

    public static final boolean A03(PlayerOrigin playerOrigin, String str, List list) {
        String string;
        C24750yX.A0G(list, 2);
        if (playerOrigin != null && playerOrigin != PlayerOrigin.A0m && (string = playerOrigin.toString()) != null && string.length() != 0 && !list.isEmpty()) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                String str2 = (String) it.next();
                if (str2 != null && str2.length() != 0 && AbstractC18130li.A0V(playerOrigin.toString(), str2, false)) {
                    break;
                }
            }
            return str != null ? true : true;
        }
        if (str != null || !C24750yX.A0W("GIF:", 1, str)) {
        }
        return false;
    }
}
