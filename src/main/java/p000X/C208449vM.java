package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.video.common.playerorigin.PlayerOrigin;
import com.facebook.video.prefetch.integration.launcher.VideoGraphQLRecordPostProcessor;

/* renamed from: X.9vM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C208449vM {
    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x0038, code lost:
    
        r4 = com.facebook.video.prefetch.integration.launcher.VideoGraphQLRecordPostProcessor.unexpectedEventReporter.ACl("gql_prefetch_info_empty", 817890703);
        r4.A8c("productKey", r20);
     */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:34:0x009c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void A00(FbUserSession fbUserSession, String str, String str2, String str3, String str4, boolean z) {
        InterfaceC09250Jq interfaceC09250JqACl;
        EnumC189278vs enumC189278vs;
        EnumC51004OiO enumC51004OiO;
        EnumC131616Hn enumC131616Hn;
        C24750yX.A0G(fbUserSession, 0);
        if (str.length() != 0 && str2.length() != 0) {
            C88d[] c88dArrValues = C88d.values();
            int length = c88dArrValues.length;
            int i = 0;
            while (true) {
                if (i >= length) {
                    break;
                }
                C88d c88d = c88dArrValues[i];
                if (C24750yX.areEqual(c88d.key, str4)) {
                    switch (str4.hashCode()) {
                        case -1719950800:
                            if (str4.equals("fb_shorts_tab")) {
                                enumC189278vs = EnumC189278vs.A0P;
                                enumC51004OiO = EnumC51004OiO.A07;
                                enumC131616Hn = EnumC131616Hn.A0W;
                                PlayerOrigin playerOrigin = new PlayerOrigin(enumC131616Hn, c88d.subOrigin);
                                if (str4.equals("newsfeed_feed_story") || !C18N.A1X(C1CO.A03(), 72340649565755056L)) {
                                    ((C189208vl) C273418w.A0D(VideoGraphQLRecordPostProcessor.videoPrefetchProfileHelper$delegate)).A02(playerOrigin, enumC51004OiO, c88d, enumC189278vs, str, str2, str3, c88d.subOrigin, z, false);
                                    break;
                                }
                            }
                            break;
                        case -102212738:
                            if (str4.equals("stories_viewer")) {
                                enumC189278vs = EnumC189278vs.A10;
                                enumC51004OiO = EnumC51004OiO.A09;
                                enumC131616Hn = EnumC131616Hn.A0d;
                                PlayerOrigin playerOrigin2 = new PlayerOrigin(enumC131616Hn, c88d.subOrigin);
                                if (str4.equals("newsfeed_feed_story")) {
                                    break;
                                }
                                ((C189208vl) C273418w.A0D(VideoGraphQLRecordPostProcessor.videoPrefetchProfileHelper$delegate)).A02(playerOrigin2, enumC51004OiO, c88d, enumC189278vs, str, str2, str3, c88d.subOrigin, z, false);
                                break;
                            }
                            break;
                        case 684886306:
                            if (str4.equals("newsfeed_feed_story")) {
                                enumC189278vs = EnumC189278vs.A0p;
                                enumC51004OiO = EnumC51004OiO.A0C;
                                enumC131616Hn = EnumC131616Hn.A1O;
                                PlayerOrigin playerOrigin22 = new PlayerOrigin(enumC131616Hn, c88d.subOrigin);
                                if (str4.equals("newsfeed_feed_story")) {
                                }
                                ((C189208vl) C273418w.A0D(VideoGraphQLRecordPostProcessor.videoPrefetchProfileHelper$delegate)).A02(playerOrigin22, enumC51004OiO, c88d, enumC189278vs, str, str2, str3, c88d.subOrigin, z, false);
                                break;
                            }
                            break;
                        case 874051448:
                            if (str4.equals("reels_viewer")) {
                                enumC189278vs = EnumC189278vs.A0a;
                                enumC51004OiO = EnumC51004OiO.A08;
                                enumC131616Hn = EnumC131616Hn.A0c;
                                PlayerOrigin playerOrigin222 = new PlayerOrigin(enumC131616Hn, c88d.subOrigin);
                                if (str4.equals("newsfeed_feed_story")) {
                                }
                                ((C189208vl) C273418w.A0D(VideoGraphQLRecordPostProcessor.videoPrefetchProfileHelper$delegate)).A02(playerOrigin222, enumC51004OiO, c88d, enumC189278vs, str, str2, str3, c88d.subOrigin, z, false);
                                break;
                            }
                            break;
                        case 1272317037:
                            if (str4.equals("reels_native_in_feed_unit")) {
                                enumC189278vs = EnumC189278vs.A0Q;
                                enumC51004OiO = EnumC51004OiO.A0C;
                                enumC131616Hn = EnumC131616Hn.A1O;
                                PlayerOrigin playerOrigin2222 = new PlayerOrigin(enumC131616Hn, c88d.subOrigin);
                                if (str4.equals("newsfeed_feed_story")) {
                                }
                                ((C189208vl) C273418w.A0D(VideoGraphQLRecordPostProcessor.videoPrefetchProfileHelper$delegate)).A02(playerOrigin2222, enumC51004OiO, c88d, enumC189278vs, str, str2, str3, c88d.subOrigin, z, false);
                                break;
                            }
                            break;
                    }
                }
                i++;
            }
        } else {
            interfaceC09250JqACl = VideoGraphQLRecordPostProcessor.unexpectedEventReporter.ACl("missing_prefetchable_video_metadata_fields", 817890703);
            interfaceC09250JqACl.A8c("videoId", str);
            interfaceC09250JqACl.A8d("isPlayableUrlEmpty", AnonymousClass001.A1O(str2.length()));
        }
        interfaceC09250JqACl.report();
    }
}
