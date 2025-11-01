package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.connectionstatus.FbDataConnectionManager;
import com.facebook.common.network.FbNetworkManager;
import com.facebook.messaging.model.messages.Message;
import com.facebook.messaging.montage.logging.MontagePostReliabilityLogging;
import com.facebook.user.model.UserKey;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableMap;
import com.mapbox.mapboxsdk.C0424R;
import java.util.HashMap;
import java.util.HashSet;

/* loaded from: classes7.dex */
public final class GSn {
    public FbUserSession A00;
    public C273418w A01;
    public C273418w A02;
    public MontagePostReliabilityLogging A03;
    public HashMap A04;

    public static final MontagePostReliabilityLogging A00(GSn gSn) {
        MontagePostReliabilityLogging montagePostReliabilityLogging = gSn.A03;
        return montagePostReliabilityLogging == null ? new MontagePostReliabilityLogging(null, null, null, "", "", "", "", "", "", "", null, "", AnonymousClass001.A0x()) : montagePostReliabilityLogging;
    }

    public static final ImmutableMap A01(ImmutableList immutableList) {
        ImmutableMap.Builder builderA15 = ECF.A15();
        C4GG c4ggA0e = C18N.A0e(immutableList);
        long j = 0;
        long j2 = 0;
        while (c4ggA0e.hasNext()) {
            C5VO c5vo = AbstractC93734aB.A0q(c4ggA0e).A0R;
            if (c5vo == C5VO.A06 || c5vo == C5VO.A0G) {
                j++;
            }
            if (c5vo == C5VO.A07 || c5vo == C5VO.A0I) {
                j2++;
            }
        }
        if (j > 0) {
            builderA15.put("PHOTO", Long.valueOf(j));
        }
        if (j2 > 0) {
            builderA15.put("VIDEO", Long.valueOf(j2));
        }
        return AbstractC93744aC.A0R(builderA15);
    }

    public static final String A02(Message message) {
        ImmutableMap immutableMap = message.A1B;
        return (immutableMap == null || immutableMap.isEmpty()) ? message.A1q : AbstractC165607oQ.A1A(immutableMap, "montage_offline_threading_id");
    }

    public static void A03(C62112rg c62112rg, GSn gSn, MontagePostReliabilityLogging montagePostReliabilityLogging) {
        c62112rg.A7f("creation_session_id", montagePostReliabilityLogging.A08);
        c62112rg.A7f(AbstractC50862Ofx.A00(112), ((FbNetworkManager) gSn.A02.A00.get()).A0F());
        c62112rg.A7f(C18M.A00(83), ((FbDataConnectionManager) gSn.A01.A00.get()).A06().name());
        c62112rg.A7f("composer_source_surface", montagePostReliabilityLogging.A09);
        c62112rg.A7f(AbstractC50862Ofx.A00(212), montagePostReliabilityLogging.A06);
        c62112rg.A7f(AbstractC93724aA.A00(35), "status");
        c62112rg.A7f("target_type", montagePostReliabilityLogging.A0B);
    }

    /* JADX WARN: Removed duplicated region for block: B:41:0x000f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void A04(Message message, C6HV c6hv, GSn gSn, UserKey userKey, String str, int i) {
        boolean z;
        String strA00;
        ImmutableList immutableList;
        ImmutableMap immutableMapA01 = null;
        if (message == null || (immutableList = message.A18) == null) {
            z = false;
        } else {
            z = true;
            if (immutableList.isEmpty()) {
            }
        }
        HashSet hashSetA0x = AnonymousClass001.A0x();
        String strValueOf = String.valueOf(i);
        C2N6.A07(strValueOf, "composerPostSource");
        String strA01 = C6HW.A01(c6hv);
        C2N6.A07(strA01, "entryPointName");
        if (c6hv != null) {
            switch (c6hv.ordinal()) {
                case 1:
                case 2:
                case 26:
                    strA00 = "inbox";
                    break;
                case 3:
                    strA00 = "chat_head";
                    break;
                case 10:
                case 11:
                case 12:
                case 13:
                case 15:
                case 23:
                case 27:
                case 28:
                    strA00 = "thread";
                    break;
                case 25:
                    strA00 = "share_sheet";
                    break;
                case 31:
                case 32:
                case 45:
                    strA00 = "story_viewer";
                    break;
                case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginRight /* 37 */:
                case C0424R.styleable.mapbox_MapView_mapbox_uiTiltGestures /* 42 */:
                case 69:
                    strA00 = "people_tab";
                    break;
                case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginTop /* 38 */:
                    strA00 = AbstractC93724aA.A00(1192);
                    break;
                case 51:
                    strA00 = "ai_ready_made_content";
                    break;
                default:
                    strA00 = "ats";
                    break;
            }
        } else {
            strA00 = "";
        }
        String str2 = userKey != null ? userKey.f3830id : "";
        C2N6.A07(str2, "targetId");
        HashSet hashSetA0s = C18P.A0s("targetId", hashSetA0x, hashSetA0x);
        if (z && message != null) {
            ImmutableList immutableList2 = message.A18;
            C24750yX.A0C(immutableList2);
            immutableMapA01 = A01(immutableList2);
        }
        C2N6.A07(str, "sessionId");
        gSn.A03 = new MontagePostReliabilityLogging(c6hv, immutableMapA01, null, "", strValueOf, "", strA01, "", str, strA00, str2, "story", hashSetA0s);
    }

    public static final void A05(GSn gSn, Integer num) {
        MontagePostReliabilityLogging montagePostReliabilityLoggingA00 = A00(gSn);
        new HashSet();
        C2N6.A06(montagePostReliabilityLoggingA00);
        String str = montagePostReliabilityLoggingA00.A03;
        String str2 = montagePostReliabilityLoggingA00.A04;
        String str3 = montagePostReliabilityLoggingA00.A05;
        gSn.A03 = new MontagePostReliabilityLogging(montagePostReliabilityLoggingA00.A00, montagePostReliabilityLoggingA00.A01, num, str, str2, str3, montagePostReliabilityLoggingA00.A06, montagePostReliabilityLoggingA00.A07, montagePostReliabilityLoggingA00.A08, montagePostReliabilityLoggingA00.A09, montagePostReliabilityLoggingA00.A0A, montagePostReliabilityLoggingA00.A0B, C18N.A0y(montagePostReliabilityLoggingA00.A0C));
    }

    public static final boolean A06(Message message, GSn gSn) {
        String strA02 = A02(message);
        return strA02 != null && gSn.A04.containsKey(strA02);
    }

    public final void A07() {
        C62112rg c62112rgA0A = C18O.A0A(AbstractC187008qz.A00(), C18M.A00(1176));
        MontagePostReliabilityLogging montagePostReliabilityLoggingA00 = A00(this);
        if (c62112rgA0A.isSampled()) {
            C6HV c6hv = montagePostReliabilityLoggingA00.A00;
            if ((c6hv == null || !(C6HV.A00.A09(c6hv) || c6hv == C6HV.A0H)) && montagePostReliabilityLoggingA00.A02 == C0RG.A00) {
                A03(c62112rgA0A, this, montagePostReliabilityLoggingA00);
                c62112rgA0A.A7f("target_id", montagePostReliabilityLoggingA00.A00());
                c62112rgA0A.A7f("composer_entry_picker", montagePostReliabilityLoggingA00.A03);
                c62112rgA0A.A6Z("payload", montagePostReliabilityLoggingA00.A01);
                c62112rgA0A.A0E("is_edit_composer");
                c62112rgA0A.A7f("edited_story_id", null);
                c62112rgA0A.A0D("is_visual_composer");
                c62112rgA0A.Beo();
                A05(this, C0RG.A01);
            }
        }
    }
}
