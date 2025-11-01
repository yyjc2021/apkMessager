package p000X;

import com.facebook.messaging.model.attachment.Attachment;
import com.facebook.messaging.model.messages.Message;
import com.facebook.messaging.montage.model.cards.MontageFeedbackOverlay;
import com.facebook.messaging.montage.model.cards.MontageReshareContentSticker;
import com.facebook.messaging.montage.model.cards.MontageTagSticker;
import com.facebook.messaging.send.trigger.NavigationTrigger;
import com.facebook.p116ui.media.attachments.model.MediaResource;
import com.facebook.tigon.tigonhuc.HucClient;
import com.google.common.collect.ImmutableList;
import java.util.Map;

/* renamed from: X.54x */
/* loaded from: classes4.dex */
public final class C1079354x {
    public final C273418w A02 = C273518x.A00(65723);
    public final C273418w A00 = C273518x.A00(16518);
    public final C273418w A01 = C273318u.A00(100804);

    public static final void A00(C1079354x c1079354x, String str, Map map) {
        C2R7 c2r7 = new C2R7(str);
        c2r7.A0E("pigeon_reserved_keyword_module", "messaging_montage");
        C2R7.A03(c2r7, map, false);
        C35291fi c35291fi = (C35291fi) c1079354x.A02.A00.get();
        if (C1079554z.A00 == null) {
            synchronized (C1079554z.class) {
                if (C1079554z.A00 == null) {
                    C1079554z.A00 = new C1079554z(c35291fi);
                }
            }
        }
        C1079554z.A00.A03(c2r7);
    }

    public final void A01(EnumC32521FNx enumC32521FNx, String str) {
        C62112rg c62112rgA0A = C18O.A0A(C273418w.A03(this.A00), "ls_montage_composer");
        if (c62112rgA0A.isSampled()) {
            c62112rgA0A.A7f("entrypoint", str);
            c62112rgA0A.A5q(enumC32521FNx, "action");
            c62112rgA0A.A7f("art_item_type", "");
            c62112rgA0A.A7f("art_item_id", "");
            c62112rgA0A.Beo();
        }
    }

    public final void A02(EnumC32521FNx enumC32521FNx, String str, String str2, String str3) {
        AbstractC93764aE.A0j(0, str, str2, str3);
        C62112rg c62112rgA0A = C18O.A0A(C273418w.A03(this.A00), "ls_montage_composer");
        if (c62112rgA0A.isSampled()) {
            c62112rgA0A.A7f("entrypoint", str);
            c62112rgA0A.A5q(enumC32521FNx, "action");
            c62112rgA0A.A7f("art_item_type", str2);
            c62112rgA0A.A7f("art_item_id", str3);
            c62112rgA0A.Beo();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void A03(Message message, NavigationTrigger navigationTrigger, Map map) {
        String str;
        MediaResource mediaResourceA0r;
        C5VO c5vo;
        C24750yX.A0G(message, 0);
        String str2 = message.A1q;
        if (str2 == null) {
            str2 = "";
        }
        map.put("montage_thread_fbid", str2);
        String str3 = message.A1v;
        map.put("message_source", str3 != null ? str3 : "");
        ImmutableList immutableList = message.A10;
        if (immutableList != null && !immutableList.isEmpty() && ((Attachment) immutableList.get(0)).A08 != null) {
            map.put("video_duration", String.valueOf(((Attachment) immutableList.get(0)).A08.A03));
        }
        ImmutableList immutableList2 = message.A18;
        if (!immutableList2.isEmpty() && ((c5vo = (mediaResourceA0r = AbstractC93734aB.A0r(immutableList2, 0)).A0R) == C5VO.A0I || c5vo == C5VO.A07)) {
            map.put("video_duration", String.valueOf(AbstractC93734aB.A07(mediaResourceA0r.A08)));
        }
        ImmutableList immutableList3 = message.A15;
        if (immutableList3 != null && !immutableList3.isEmpty()) {
            ImmutableList.Builder builderA0x = AbstractC93734aB.A0x();
            C4GG c4ggA0e = C18N.A0e(immutableList3);
            while (c4ggA0e.hasNext()) {
                MontageFeedbackOverlay montageFeedbackOverlay = (MontageFeedbackOverlay) c4ggA0e.next();
                MontageReshareContentSticker montageReshareContentSticker = montageFeedbackOverlay.A0A;
                if (montageReshareContentSticker == null) {
                    MontageTagSticker montageTagSticker = montageFeedbackOverlay.A0D;
                    if (montageTagSticker != null && "PEOPLE".equals(montageTagSticker.A03)) {
                        String str4 = montageTagSticker.A02;
                        C24750yX.A0C(str4);
                        if (str4.length() != 0) {
                            builderA0x.add((Object) str4);
                        }
                    }
                } else if (montageReshareContentSticker.A01().equals(FKS.A03) && (str = montageReshareContentSticker.A04) != null) {
                    map.put("reshare_story_id", String.valueOf(str));
                }
            }
            ImmutableList immutableListA01 = C1C4.A01(builderA0x);
            if (!immutableListA01.isEmpty()) {
                map.put("mention_ids", String.valueOf(immutableListA01.size()));
            }
        }
        A04(navigationTrigger, map);
    }

    public final void A04(NavigationTrigger navigationTrigger, Map map) {
        if (navigationTrigger != null) {
            String strA0c = navigationTrigger.A05;
            int iHashCode = strA0c.hashCode();
            if (iHashCode != 244808489) {
                if (iHashCode != 542567654) {
                    if (iHashCode == 618524045 && strA0c.equals("messenger_montage_inbox_composer") && ((strA0c = AnonymousClass001.A0c("entry_point", map)) == null || AbstractC18130li.A0Q(strA0c))) {
                        strA0c = "inbox_composer";
                    }
                } else if (strA0c.equals("messenger_montage_viewer")) {
                    strA0c = "montage_forward_flow";
                }
            } else if (strA0c.equals("messenger_montage_quick_cam")) {
                strA0c = "montage_quick_cam";
            }
            map.put("entry_point", strA0c);
        }
        C33825FwM c33825FwM = (C33825FwM) C273418w.A0D(this.A01);
        map.get(ECE.A00(59));
        String strA0t = AbstractC93744aC.A0t(ECE.A00(27), map);
        String strA0t2 = AbstractC93744aC.A0t("entry_point", map);
        map.get("message_source");
        map.get("montage_thread_fbid");
        map.get("recipient_ids");
        map.get("sent_to_montage");
        C40913JXq c40913JXq = (C40913JXq) C273418w.A0D(c33825FwM.A00);
        if (((C40850JVc) C273418w.A0D(c40913JXq.A00)).A00(C1BN.A02())) {
            return;
        }
        C62112rg c62112rgA0A = C18O.A0A(C273418w.A03(c40913JXq.A01), AbstractC36434HSp.A00(HucClient.BODY_UPLOAD_TIMEOUT_SECONDS));
        if (c62112rgA0A.isSampled()) {
            c62112rgA0A.A7f("action", "share_media_action");
            if (strA0t2 == null) {
                strA0t2 = "";
            }
            c62112rgA0A.A7f("entry_point", strA0t2);
            if (strA0t == null) {
                strA0t = "";
            }
            c62112rgA0A.A7f(AbstractC36434HSp.A00(352), strA0t);
            c62112rgA0A.Beo();
        }
    }
}
