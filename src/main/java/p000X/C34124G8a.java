package p000X;

import android.net.Uri;
import android.util.Pair;
import com.facebook.graphservice.tree.TreeJNI;
import com.facebook.location.platform.api.Location;
import com.facebook.messaging.model.attribution.ContentAppAttribution;
import com.facebook.messaging.model.messages.Message;
import com.facebook.messaging.model.messages.MessageRepliedTo;
import com.facebook.messaging.model.messages.ProfileRange;
import com.facebook.messaging.model.share.SentShareAttachment;
import com.facebook.messaging.model.share.Share;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.wellbeing.harmfulcontent.informtreatment.common.data.XMAInformTreatmentParams;
import com.facebook.p116ui.media.attachments.model.MediaResource;
import com.facebook.share.model.ComposerAppAttribution;
import com.facebook.traffic.knob.InbandTelemetryBweEstimate;
import com.facebook.wearable.common.comms.hera.shared.engine.consts.ConstantsKt;
import com.google.common.base.Joiner;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableMap;
import java.io.IOException;
import java.security.InvalidParameterException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import org.apache.http.NameValuePair;
import org.apache.http.message.BasicNameValuePair;

/* renamed from: X.G8a */
/* loaded from: classes7.dex */
public final class C34124G8a {
    public final C0M4 A00 = C271918d.A00(98420);

    /* JADX WARN: Removed duplicated region for block: B:293:0x00cf  */
    /* JADX WARN: Removed duplicated region for block: B:307:0x011b  */
    /* JADX WARN: Removed duplicated region for block: B:326:0x0168  */
    /* JADX WARN: Removed duplicated region for block: B:330:0x017a  */
    /* JADX WARN: Removed duplicated region for block: B:335:0x0192  */
    /* JADX WARN: Removed duplicated region for block: B:340:0x01c4  */
    /* JADX WARN: Removed duplicated region for block: B:364:0x023f  */
    /* JADX WARN: Removed duplicated region for block: B:367:0x0259  */
    /* JADX WARN: Removed duplicated region for block: B:375:0x0281  */
    /* JADX WARN: Removed duplicated region for block: B:382:0x02a6  */
    /* JADX WARN: Removed duplicated region for block: B:398:0x0382  */
    /* JADX WARN: Removed duplicated region for block: B:401:0x0394  */
    /* JADX WARN: Removed duplicated region for block: B:407:0x03ba  */
    /* JADX WARN: Removed duplicated region for block: B:412:0x03dc  */
    /* JADX WARN: Removed duplicated region for block: B:416:0x03f8  */
    /* JADX WARN: Removed duplicated region for block: B:427:0x0467  */
    /* JADX WARN: Removed duplicated region for block: B:432:0x0477 A[LOOP:4: B:430:0x0471->B:432:0x0477, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:435:0x0490  */
    /* JADX WARN: Removed duplicated region for block: B:438:0x049e  */
    /* JADX WARN: Removed duplicated region for block: B:441:0x04c6  */
    /* JADX WARN: Removed duplicated region for block: B:453:0x04ef  */
    /* JADX WARN: Removed duplicated region for block: B:456:0x0501  */
    /* JADX WARN: Removed duplicated region for block: B:472:0x055f  */
    /* JADX WARN: Removed duplicated region for block: B:474:0x0577 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:487:0x0444 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void A00(Message message, String str, String str2, List list) {
        String strA00;
        String string;
        BasicNameValuePair basicNameValuePair;
        MediaResource mediaResourceA0r;
        Uri uri;
        ContentAppAttribution contentAppAttribution;
        BasicNameValuePair basicNameValuePair2;
        String str3;
        String strA002;
        String str4;
        ImmutableMap immutableMap;
        ComposerAppAttribution composerAppAttribution;
        InterfaceC22304AjR interfaceC22304AjR;
        Long l;
        String str5;
        ImmutableMap immutableMap2;
        ImmutableList immutableList;
        ImmutableList immutableList2;
        ImmutableMap immutableMap3;
        MessageRepliedTo messageRepliedTo;
        EnumC113145Sj enumC113145SjA00;
        Integer num;
        String str6;
        C4GG c4ggA0S;
        C118265hN c118265hNBG0;
        I8V i8vBHs;
        HT4 ht4A0J;
        String str7;
        C4GG c4ggA0S2;
        long j;
        String str8;
        XMAInformTreatmentParams xMAInformTreatmentParams;
        if (C2A7.A0H(message)) {
            list.add(new BasicNameValuePair("message", AbstractC93734aB.A13(message)));
        }
        ImmutableMap immutableMap4 = message.A1B;
        if (immutableMap4 != null && !immutableMap4.isEmpty()) {
            C2L6 c2l6A0v = AbstractC93734aB.A0v();
            C4GG c4ggA0S3 = AbstractC93744aC.A0S(immutableMap4);
            while (c4ggA0S3.hasNext()) {
                AbstractC93764aE.A11(c2l6A0v, c4ggA0S3);
            }
            list.add(new BasicNameValuePair("client_tags", c2l6A0v.toString()));
        }
        String str9 = message.A1q;
        if (!AbstractC29281Ij.A0A(str9)) {
            list.add(new BasicNameValuePair("offline_threading_id", str9));
        }
        String str10 = message.A1v;
        if (str10 != null) {
            C2L6 c2l6A0v2 = AbstractC93734aB.A0v();
            c2l6A0v2.A0r("message_source", str10);
            list.add(new BasicNameValuePair("message_source_data", c2l6A0v2.toString()));
        }
        SentShareAttachment sentShareAttachment = message.A0S;
        Share share = sentShareAttachment != null ? sentShareAttachment.A02 : null;
        if (share != null) {
            String str11 = share.A0H;
            if (AbstractC29281Ij.A0A(str11) || (xMAInformTreatmentParams = share.A01) == null) {
                strA00 = "object_attachment";
                if (share != null) {
                    string = share.A0B;
                    if (AbstractC29281Ij.A0A(string)) {
                        String str12 = share.A0H;
                        if (!AbstractC29281Ij.A0A(str12)) {
                            basicNameValuePair = new BasicNameValuePair("shareable_attachment", str12);
                        }
                    } else {
                        basicNameValuePair = new BasicNameValuePair(strA00, string);
                    }
                    list.add(basicNameValuePair);
                    str8 = share.A0E;
                    if (!AbstractC29281Ij.A0A(str8)) {
                        list.add(new BasicNameValuePair("nav_chain", str8));
                    }
                }
                String str13 = message.A1w;
                if (str13 != null) {
                    list.add(new BasicNameValuePair("object_attachment", str13));
                }
                if (share != null) {
                    str8 = share.A0E;
                    if (!AbstractC29281Ij.A0A(str8)) {
                    }
                }
            } else {
                String str14 = xMAInformTreatmentParams.A01;
                if (!AbstractC29281Ij.A0A(str14)) {
                    String str15 = xMAInformTreatmentParams.A00;
                    if (!AbstractC29281Ij.A0A(str15)) {
                        C2L6 c2l6A0v3 = AbstractC93734aB.A0v();
                        c2l6A0v3.A0r(AbstractC93724aA.A00(1586), str14);
                        c2l6A0v3.A0r(AbstractC93724aA.A00(1585), str15);
                        list.add(new BasicNameValuePair("shareable_attachment", str11));
                        strA00 = AbstractC93724aA.A00(202);
                        string = c2l6A0v3.toString();
                    }
                    basicNameValuePair = new BasicNameValuePair(strA00, string);
                    list.add(basicNameValuePair);
                    str8 = share.A0E;
                    if (!AbstractC29281Ij.A0A(str8)) {
                    }
                }
            }
        }
        ImmutableList immutableList3 = message.A18;
        if (immutableList3 != null && immutableList3.size() == 1 && AbstractC93734aB.A0r(immutableList3, 0).A0P.A00()) {
            list.add(new BasicNameValuePair("image_type", C2d9.QUICKCAM.apiStringValue));
        }
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        C4GG it = immutableList3.iterator();
        while (it.hasNext()) {
            String strA02 = AbstractC93734aB.A0q(it).A02();
            if (strA02 != null) {
                arrayListA0t.add(strA02);
            }
        }
        if (arrayListA0t.isEmpty()) {
            if (immutableList3.size() == 1 && (uri = (mediaResourceA0r = AbstractC93734aB.A0r(immutableList3, 0)).A0D) != null && (contentAppAttribution = mediaResourceA0r.A0J) != null) {
                list.add(new BasicNameValuePair("external_attachment_url", uri.toString()));
                list.add(new BasicNameValuePair("attribution_app_id", contentAppAttribution.A04));
                basicNameValuePair2 = mediaResourceA0r.A1A ? new BasicNameValuePair("skip_android_hash_check", ConstantsKt.CAMERA_ID_BACK) : new BasicNameValuePair("android_key_hash", contentAppAttribution.A05);
            }
            str3 = message.A1b;
            if (str3 != null) {
                strA002 = message.A1a;
                if (strA002 != null) {
                    if (ThreadKey.A0p(message.A0V)) {
                        C4GG it2 = immutableList3.iterator();
                        while (it2.hasNext()) {
                            if (AbstractC93734aB.A0q(it2).A19) {
                                str4 = "montage_media_id";
                                break;
                            }
                        }
                        str4 = "copy_attachment";
                    } else {
                        str4 = "copy_attachment";
                    }
                }
                immutableMap = message.A1A;
                if (immutableMap != null && !immutableMap.keySet().isEmpty()) {
                    C2L6 c2l6A0v4 = AbstractC93734aB.A0v();
                    c4ggA0S2 = AbstractC93744aC.A0S(immutableMap);
                    while (c4ggA0S2.hasNext()) {
                        Map.Entry entryA13 = AnonymousClass001.A13(c4ggA0S2);
                        ThreadKey threadKey = (ThreadKey) entryA13.getValue();
                        boolean zA0q = ThreadKey.A0q(threadKey);
                        StringBuilder sbA0k = AnonymousClass001.A0k();
                        if (zA0q) {
                            sbA0k.append("ct_");
                            j = threadKey.A02;
                        } else {
                            sbA0k.append("gt_");
                            j = threadKey.A04;
                        }
                        sbA0k.append(j);
                        c2l6A0v4.A0r(AnonymousClass001.A0j(entryA13), sbA0k.toString());
                    }
                    list.add(new BasicNameValuePair("broadcast_recipients", c2l6A0v4.toString()));
                }
                composerAppAttribution = message.A0g;
                if (composerAppAttribution != null) {
                    list.add(new BasicNameValuePair("proxied_app_id", composerAppAttribution.A01));
                    list.add(new BasicNameValuePair("android_key_hash", composerAppAttribution.A02));
                }
                interfaceC22304AjR = message.A09;
                if (interfaceC22304AjR != null && AbstractC33453Fps.A00(C6GL.A0b, interfaceC22304AjR)) {
                    C38941mF c38941mF = C38941mF.A00;
                    C2L6 c2l6A0w = AbstractC93734aB.A0w(c38941mF);
                    c118265hNBG0 = interfaceC22304AjR.BG0();
                    if (c118265hNBG0 != null && (i8vBHs = c118265hNBG0.BHs()) != null) {
                        ht4A0J = C18N.A0J(i8vBHs, C58462jc.class, 106748167, -1594397932);
                        if (ht4A0J == null) {
                            String strValueOf = ht4A0J.A0m();
                            if (AbstractC29281Ij.A0A(strValueOf)) {
                                TreeJNI treeJNIA0L = i8vBHs.A0L(1871919611, C58462jc.class, 1057028869);
                                if (treeJNIA0L != null) {
                                    C2L6 c2l6A0w2 = AbstractC93734aB.A0w(c38941mF);
                                    ECG.A1G(treeJNIA0L, c2l6A0w2, Location.LATITUDE, -1439978388);
                                    ECG.A1G(treeJNIA0L, c2l6A0w2, "longitude", 137365935);
                                    c2l6A0w.A0i(c2l6A0w2, "coordinates");
                                    strValueOf = String.valueOf(i8vBHs.getBooleanValue(-627557840));
                                    str7 = "is_current_location";
                                }
                            } else {
                                str7 = "place_id";
                            }
                            c2l6A0w.A0r(str7, strValueOf);
                        }
                    }
                    list.add(new BasicNameValuePair("location_attachment", c2l6A0w.toString()));
                }
                if (AbstractC33453Fps.A00(C6GL.A0a, interfaceC22304AjR)) {
                    C38941mF c38941mF2 = C38941mF.A00;
                    C2L6 c2l6A0w3 = AbstractC93734aB.A0w(c38941mF2);
                    if (interfaceC22304AjR == null) {
                        throw new InvalidParameterException("Outgoing message has null xmaModel.");
                    }
                    C118265hN c118265hNBG02 = interfaceC22304AjR.BG0();
                    if (c118265hNBG02 == null) {
                        throw new InvalidParameterException("Outgoing message has null xmaModel.storyAttachment.");
                    }
                    I8V i8vBHs2 = c118265hNBG02.BHs();
                    if (i8vBHs2 == null) {
                        throw new InvalidParameterException("Outgoing message has null xmaModel.storyAttachment.model.");
                    }
                    HT4 ht4A0J2 = C18N.A0J(i8vBHs2, C58462jc.class, 198931832, 1387029381);
                    if (ht4A0J2 == null) {
                        throw new InvalidParameterException("Outgoing message has null xmaModel.storyAttachment.model.coordinateModel");
                    }
                    String strA0t = ht4A0J2.A0t(-781963621);
                    if (strA0t == null) {
                        throw AnonymousClass001.A0O();
                    }
                    long seconds = TimeUnit.MILLISECONDS.toSeconds(Long.parseLong(strA0t));
                    C2L6 c2l6A0w4 = AbstractC93734aB.A0w(c38941mF2);
                    c2l6A0w4.A0l(Location.LATITUDE, ht4A0J2.getDoubleValue(-1439978388));
                    c2l6A0w4.A0l("longitude", ht4A0J2.getDoubleValue(137365935));
                    ECG.A1G(ht4A0J2, c2l6A0w4, Location.ALTITUDE, -169238969);
                    ECG.A1G(ht4A0J2, c2l6A0w4, Location.ACCURACY, -729108464);
                    ECG.A1G(ht4A0J2, c2l6A0w4, AbstractC44809L6o.A00(316), 45730931);
                    ECG.A1G(ht4A0J2, c2l6A0w4, AbstractC36434HSp.A00(109), -388105322);
                    ECG.A1G(ht4A0J2, c2l6A0w4, Location.SPEED, -162475725);
                    c2l6A0w4.A0o("timestamp", seconds);
                    c2l6A0w4.A0r("device_id", i8vBHs2.A0t(4342298));
                    c2l6A0w3.A0i(c2l6A0w4, "coordinates");
                    c2l6A0w3.A0o("expiration_time", i8vBHs2.getTimeValue(767170141));
                    HT4 ht4A0J3 = C18N.A0J(i8vBHs2, C58462jc.class, -8645372, -1869068682);
                    if (ht4A0J3 != null) {
                        C2L6 c2l6A0w5 = AbstractC93734aB.A0w(c38941mF2);
                        ECG.A1G(ht4A0J3, c2l6A0w5, Location.LATITUDE, -1439978388);
                        ECG.A1G(ht4A0J3, c2l6A0w5, "longitude", 137365935);
                        c2l6A0w5.A0r("label", ht4A0J3.A0s());
                        c2l6A0w3.A0i(c2l6A0w5, "destination");
                    }
                    list.add(new BasicNameValuePair("live_location_attachment", c2l6A0w3.toString()));
                }
                l = message.A1V;
                if (l != null) {
                    list.add(new BasicNameValuePair("ttl", String.valueOf(l)));
                }
                str5 = message.A1k;
                if (str5 != null) {
                    C2L6 c2l6A0v5 = AbstractC93734aB.A0v();
                    c2l6A0v5.A0r("message_id", str5);
                    if (message.A1M != null) {
                        c2l6A0v5.A0r("reply_action", "MESSAGE_REACTION");
                    }
                    list.add(new BasicNameValuePair("montage_reply_data", c2l6A0v5.toString()));
                }
                immutableMap2 = message.A1D;
                if (immutableMap2 != null && !immutableMap2.isEmpty()) {
                    Pair pairA00 = AbstractC126755xw.A00(immutableMap2);
                    list.add(new BasicNameValuePair((String) pairA00.first, (String) pairA00.second));
                }
                immutableList = message.A16;
                if (C0DB.A00(immutableList)) {
                    C77173i9 c77173i9A0i = ECG.A0i();
                    C4GG it3 = immutableList.iterator();
                    while (it3.hasNext()) {
                        c77173i9A0i.A0h(((ProfileRange) it3.next()).A02());
                    }
                    list.add(new BasicNameValuePair("prng", c77173i9A0i.toString()));
                }
                immutableList2 = message.A13;
                if (C0DB.A00(immutableList2)) {
                    try {
                        list.add(new BasicNameValuePair("mwrng", ((C47P) this.A00.get()).A0T(immutableList2)));
                    } catch (IOException e) {
                        C18960nH.A05(C34124G8a.class, "Exception while serializing MagicWordRanges", e);
                    }
                }
                immutableMap3 = message.A1C;
                if (immutableMap3 != null && !immutableMap3.isEmpty()) {
                    c4ggA0S = AbstractC93744aC.A0S(immutableMap3);
                    while (c4ggA0S.hasNext()) {
                        Map.Entry entryA132 = AnonymousClass001.A13(c4ggA0S);
                        list.add(new BasicNameValuePair(AnonymousClass001.A0j(entryA132), AnonymousClass001.A0i(entryA132)));
                    }
                }
                if (str != null) {
                    list.add(new BasicNameValuePair("message_attempt_id", str));
                }
                messageRepliedTo = message.A0G;
                if (messageRepliedTo != null) {
                    list.add(new BasicNameValuePair("replied_to_message_id", messageRepliedTo.A09));
                    list.add(new BasicNameValuePair("reply_type", messageRepliedTo.A05.toString()));
                }
                enumC113145SjA00 = message.A0B().A00();
                if (enumC113145SjA00 != EnumC113145Sj.A0I) {
                    String strA003 = AbstractC93724aA.A00(1494);
                    C24750yX.A0G(enumC113145SjA00, 0);
                    AbstractC57564Sqy abstractC57564Sqy = AbstractC57564Sqy.$redex_init_class;
                    int iOrdinal = enumC113145SjA00.ordinal();
                    list.add(new BasicNameValuePair(strA003, iOrdinal != 1 ? iOrdinal != 2 ? iOrdinal != 3 ? iOrdinal != 4 ? "NONE" : "FIRE" : "CELEBRATION" : "GIFT_WRAP" : "LOVE"));
                }
                num = message.A1J;
                if (num != null) {
                    list.add(new BasicNameValuePair("forward_score", String.valueOf(num)));
                }
                str6 = message.A1a;
                if (str6 != null) {
                    Iterator it4 = list.iterator();
                    while (it4.hasNext()) {
                        NameValuePair nameValuePair = (NameValuePair) it4.next();
                        if (nameValuePair.getName().equals("music_usage_metadata")) {
                            String value = nameValuePair.getValue();
                            if (value == null) {
                                break;
                            }
                            try {
                                C2L6 c2l6 = (C2L6) ((C37991kY) this.A00.get()).A0F(value);
                                c2l6.A0r("derived_content_id", str6);
                                list.remove(nameValuePair);
                                list.add(new BasicNameValuePair("music_usage_metadata", c2l6.toString()));
                            } catch (Exception e2) {
                                C18960nH.A05(C34124G8a.class, "Exception in addMediaIdInMusicMetadata", e2);
                            }
                        }
                    }
                }
                if (str2 != null) {
                    C2L6 c2l6A0v6 = AbstractC93734aB.A0v();
                    c2l6A0v6.A0r("extra_tracking_codes", str2);
                    list.add(new BasicNameValuePair("log_info", c2l6A0v6.toString()));
                    return;
                }
                return;
            }
            strA002 = AbstractC33399Foz.A00(str3);
            str4 = "copy_message";
            list.add(new BasicNameValuePair(str4, strA002));
            immutableMap = message.A1A;
            if (immutableMap != null) {
                C2L6 c2l6A0v42 = AbstractC93734aB.A0v();
                c4ggA0S2 = AbstractC93744aC.A0S(immutableMap);
                while (c4ggA0S2.hasNext()) {
                }
                list.add(new BasicNameValuePair("broadcast_recipients", c2l6A0v42.toString()));
            }
            composerAppAttribution = message.A0g;
            if (composerAppAttribution != null) {
            }
            interfaceC22304AjR = message.A09;
            if (interfaceC22304AjR != null) {
                C38941mF c38941mF3 = C38941mF.A00;
                C2L6 c2l6A0w6 = AbstractC93734aB.A0w(c38941mF3);
                c118265hNBG0 = interfaceC22304AjR.BG0();
                if (c118265hNBG0 != null) {
                    ht4A0J = C18N.A0J(i8vBHs, C58462jc.class, 106748167, -1594397932);
                    if (ht4A0J == null) {
                    }
                }
                list.add(new BasicNameValuePair("location_attachment", c2l6A0w6.toString()));
            }
            if (AbstractC33453Fps.A00(C6GL.A0a, interfaceC22304AjR)) {
            }
            l = message.A1V;
            if (l != null) {
            }
            str5 = message.A1k;
            if (str5 != null) {
            }
            immutableMap2 = message.A1D;
            if (immutableMap2 != null) {
                Pair pairA002 = AbstractC126755xw.A00(immutableMap2);
                list.add(new BasicNameValuePair((String) pairA002.first, (String) pairA002.second));
            }
            immutableList = message.A16;
            if (C0DB.A00(immutableList)) {
            }
            immutableList2 = message.A13;
            if (C0DB.A00(immutableList2)) {
            }
            immutableMap3 = message.A1C;
            if (immutableMap3 != null) {
                c4ggA0S = AbstractC93744aC.A0S(immutableMap3);
                while (c4ggA0S.hasNext()) {
                }
            }
            if (str != null) {
            }
            messageRepliedTo = message.A0G;
            if (messageRepliedTo != null) {
            }
            enumC113145SjA00 = message.A0B().A00();
            if (enumC113145SjA00 != EnumC113145Sj.A0I) {
            }
            num = message.A1J;
            if (num != null) {
            }
            str6 = message.A1a;
            if (str6 != null) {
            }
            if (str2 != null) {
            }
        } else {
            basicNameValuePair2 = new BasicNameValuePair("media", new Joiner(InbandTelemetryBweEstimate.COMPACT_DEBUG_STR_DELIMITER_LEVEL_1).join(arrayListA0t));
        }
        list.add(basicNameValuePair2);
        str3 = message.A1b;
        if (str3 != null) {
        }
        list.add(new BasicNameValuePair(str4, strA002));
        immutableMap = message.A1A;
        if (immutableMap != null) {
        }
        composerAppAttribution = message.A0g;
        if (composerAppAttribution != null) {
        }
        interfaceC22304AjR = message.A09;
        if (interfaceC22304AjR != null) {
        }
        if (AbstractC33453Fps.A00(C6GL.A0a, interfaceC22304AjR)) {
        }
        l = message.A1V;
        if (l != null) {
        }
        str5 = message.A1k;
        if (str5 != null) {
        }
        immutableMap2 = message.A1D;
        if (immutableMap2 != null) {
        }
        immutableList = message.A16;
        if (C0DB.A00(immutableList)) {
        }
        immutableList2 = message.A13;
        if (C0DB.A00(immutableList2)) {
        }
        immutableMap3 = message.A1C;
        if (immutableMap3 != null) {
        }
        if (str != null) {
        }
        messageRepliedTo = message.A0G;
        if (messageRepliedTo != null) {
        }
        enumC113145SjA00 = message.A0B().A00();
        if (enumC113145SjA00 != EnumC113145Sj.A0I) {
        }
        num = message.A1J;
        if (num != null) {
        }
        str6 = message.A1a;
        if (str6 != null) {
        }
        if (str2 != null) {
        }
    }
}
