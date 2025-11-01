package p000X;

import android.net.Uri;
import android.text.TextUtils;
import android.util.Base64;
import com.facebook.auth.login.p006ui.AuthFragmentLogoViewGroup;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.graphservice.interfaces.Tree;
import com.facebook.graphservice.tree.TreeJNI;
import com.facebook.messaging.model.attachment.Attachment;
import com.facebook.messaging.model.attachment.AttachmentImageMap;
import com.facebook.messaging.model.attachment.AudioData;
import com.facebook.messaging.model.attachment.EphemeralMediaData;
import com.facebook.messaging.model.attachment.EphemeralMediaState;
import com.facebook.messaging.model.attachment.EphemeralMediaType;
import com.facebook.messaging.model.attachment.ImageData;
import com.facebook.messaging.model.attachment.VideoData;
import com.facebook.messaging.model.attribution.AttributionVisibility;
import com.facebook.messaging.model.attribution.ContentAppAttribution;
import com.facebook.messaging.model.messagemetadata.MessageMetadataAtTextRange;
import com.facebook.messaging.model.messages.Message;
import com.facebook.messaging.model.messages.ParticipantInfo;
import com.facebook.messaging.model.messages.ProfileRange;
import com.facebook.messaging.model.messages.Publicity;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.xapp.messaging.threadview.model.audio.WaveformData;
import com.google.common.base.Objects;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableMap;
import com.google.common.collect.RegularImmutableMap;
import java.io.IOException;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;
import redex.C$StoreFenceHelper;

/* renamed from: X.GSs */
/* loaded from: classes7.dex */
public final class C34444GSs {
    public final GQV A09 = ECK.A0d();
    public final C126265wr A08 = (C126265wr) AbstractC272018e.A05(49314);
    public final C100854nO A0A = (C100854nO) AbstractC272018e.A05(65557);
    public final C34167GAi A06 = (C34167GAi) AbstractC93744aC.A0b(100764);
    public final C34684Gdc A05 = (C34684Gdc) C272118f.A01(98475);
    public final C0M4 A07 = C271818c.A00(98421);
    public final C0M4 A00 = AbstractC93744aC.A0G();
    public final GQ9 A04 = (GQ9) AbstractC272018e.A05(100765);
    public final G81 A02 = (G81) C272118f.A01(100830);
    public final C33795Fvq A03 = (C33795Fvq) C272118f.A01(100829);
    public final C0M4 A01 = C271818c.A00(131141);

    public static InterfaceC22304AjR A00(C34444GSs c34444GSs, List list) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            H5F h5f = (H5F) it.next();
            if (!AbstractC29281Ij.A0A(h5f.xmaGraphQL)) {
                C100854nO c100854nO = c34444GSs.A0A;
                String str = h5f.xmaGraphQL;
                if (str != null) {
                    try {
                        TreeJNI treeJNI = (TreeJNI) C58482jf.A03("fbandroid").deserializeFromJson("Query", 2226725815L, TreeJNI.class, 0, new C03L("^\\{\\s*\"\\w+").A02(str, "{\"node"));
                        if (treeJNI != null) {
                            Tree.FieldType fieldType = treeJNI.getFieldType("node");
                            C24750yX.A0C(fieldType);
                            if (fieldType != Tree.FieldType.NONE) {
                                if (fieldType == Tree.FieldType.TREE) {
                                    return (InterfaceC22304AjR) treeJNI.getTree("node", C6GM.class, 1042585914);
                                }
                                throw AnonymousClass001.A0L("Unexpected XMAQuery response format");
                            }
                        }
                    } catch (IOException unused) {
                        c100854nO.A00.DBI("XMA", AbstractC93724aA.A00(722));
                        return null;
                    }
                }
                return null;
            }
        }
        return null;
    }

    public static C5QF A01(ParticipantInfo participantInfo, ThreadKey threadKey, HR9 hr9) {
        C5QF c5qf = new C5QF();
        c5qf.A0V = threadKey;
        c5qf.A0D(hr9.AzR());
        c5qf.A05 = hr9.BJj().longValue();
        c5qf.A1q = ECG.A13(hr9.B30());
        C5QF.A00(c5qf, hr9.AYK());
        c5qf.A0L = participantInfo;
        c5qf.A03(C5QH.MQTT);
        List listBHq = hr9.BHq();
        String str = null;
        if (listBHq != null) {
            Iterator it = listBHq.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                String strA0h = AnonymousClass001.A0h(it);
                if (!strA0h.equals("messenger")) {
                    if (strA0h.startsWith("source:")) {
                        strA0h = strA0h.substring(7);
                    } else {
                        continue;
                    }
                }
                if (strA0h != null) {
                    str = strA0h;
                    break;
                }
            }
        }
        c5qf.A1v = str;
        c5qf.A0J(AbstractC33398Foy.A00(hr9.BHq()));
        ECH.A1O(c5qf, hr9.BEa());
        c5qf.A06(Publicity.A01);
        c5qf.A21 = hr9.BM2();
        String strAzR = hr9.AzR();
        if (strAzR != null) {
            c5qf.A0D(strAzR);
        }
        return c5qf;
    }

    public static C5QF A02(ThreadSummary threadSummary, H5E h5e) {
        C35505GtU c35505GtU = new C35505GtU();
        c35505GtU.A00 = h5e;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return A01(A04(threadSummary, h5e.actorFbId.longValue()), threadSummary.A0i, c35505GtU);
    }

    /* JADX WARN: Removed duplicated region for block: B:217:0x0177  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Message A03(FbUserSession fbUserSession, ThreadSummary threadSummary, HR9 hr9, C34444GSs c34444GSs, Integer num, Long l, String str, String str2, String str3, String str4, List list, Map map, boolean z) throws JSONException {
        ContentAppAttribution contentAppAttribution;
        ImageData imageData;
        Integer num2;
        Integer num3;
        C118265hN c118265hNBG0;
        C58462jc c58462jcA0K;
        GBV gbvA00;
        ImmutableMap immutableMapBuild;
        String str5 = str;
        C5QF c5qfA01 = A01(A04(threadSummary, hr9.AXa().longValue()), threadSummary.A0i, hr9);
        if (str == null) {
            str5 = "";
        }
        C5QF.A00(c5qfA01, str5);
        if (l != null) {
            c5qfA01.A1w = ECG.A13(l);
        }
        if (list == null) {
            contentAppAttribution = null;
        } else {
            if (!list.isEmpty()) {
                c34444GSs.A06.A01(fbUserSession, A00(c34444GSs, list), c5qfA01);
                c5qfA01.A0F(A06(c5qfA01, c34444GSs, hr9.AzR(), list));
            }
            if (!list.isEmpty()) {
                Iterator it = list.iterator();
                while (true) {
                    if (it.hasNext()) {
                        H5F h5f = (H5F) it.next();
                        H3L h3l = h5f.attributionInfo;
                        if (h3l != null) {
                            Long l2 = h5f.fbid;
                            C35788H2e c35788H2e = h3l.visibility;
                            boolean zBooleanValue = c35788H2e.hideAttribution.booleanValue();
                            boolean zBooleanValue2 = c35788H2e.hideInstallButton.booleanValue();
                            AttributionVisibility attributionVisibility = new AttributionVisibility(zBooleanValue2, zBooleanValue, false, zBooleanValue2, c35788H2e.hideReplyButton.booleanValue());
                            gbvA00 = new GBV();
                            gbvA00.A08 = String.valueOf(l2);
                            gbvA00.A04 = String.valueOf(h3l.attributionAppId);
                            gbvA00.A06 = h3l.attributionAppName;
                            gbvA00.A07 = h3l.androidPackageName;
                            gbvA00.A0A = h3l.attributionMetadata;
                            Map map2 = h3l.otherUserAppScopedFbIds;
                            if (map2 == null) {
                                immutableMapBuild = RegularImmutableMap.A03;
                            } else {
                                ImmutableMap.Builder builderA15 = ECF.A15();
                                Iterator itA12 = AnonymousClass001.A12(map2);
                                while (itA12.hasNext()) {
                                    Map.Entry entryA13 = AnonymousClass001.A13(itA12);
                                    builderA15.put(String.valueOf(entryA13.getKey()), String.valueOf(entryA13.getValue()));
                                }
                                immutableMapBuild = builderA15.build();
                            }
                            gbvA00.A03 = ImmutableMap.copyOf((Map) immutableMapBuild);
                            Long l3 = h3l.attributionType;
                            gbvA00.A02 = l3 != null ? FNC.A00(l3.intValue()) : FNC.UNRECOGNIZED;
                            gbvA00.A01 = attributionVisibility;
                            gbvA00.A09 = h3l.attributionAppIconURI;
                        }
                    } else {
                        InterfaceC22304AjR interfaceC22304AjRA00 = A00(c34444GSs, list);
                        if (interfaceC22304AjRA00 != null && (c118265hNBG0 = interfaceC22304AjRA00.BG0()) != null && (c58462jcA0K = C18N.A0K(c118265hNBG0, 1787871172, -1473848428)) != null) {
                            gbvA00 = GQ9.A00(c58462jcA0K);
                        }
                    }
                }
                contentAppAttribution = new ContentAppAttribution(gbvA00);
            }
        }
        c5qfA01.A0A = contentAppAttribution;
        if (num != null) {
            c5qfA01.A1V = C18O.A0b(num);
        }
        c5qfA01.A2G = z;
        c5qfA01.A1Z = str2;
        if (str3 != null) {
            c5qfA01.A1v = str3;
        }
        if (str4 != null) {
            c5qfA01.A21 = str4;
        }
        if (map != null) {
            String strA0c = AnonymousClass001.A0c(AbstractC93724aA.A00(64), map);
            String strA0c2 = AnonymousClass001.A0c(AbstractC93724aA.A00(AuthFragmentLogoViewGroup.LOGIN_GROUP_ANIM_DURATION_MS), map);
            if (!AbstractC29281Ij.A0A(strA0c) && !AbstractC29281Ij.A0A(strA0c2)) {
                ECH.A1O(c5qfA01, strA0c);
                c5qfA01.A1y = strA0c2;
            }
            String strA0c3 = AnonymousClass001.A0c("forward_score", map);
            if (!AbstractC29281Ij.A0A(strA0c3)) {
                c5qfA01.A1J = ECG.A0n(strA0c3);
            }
            HashMap mapA0w = AnonymousClass001.A0w();
            String strA0c4 = AnonymousClass001.A0c("montage_reply_data", map);
            if (!AbstractC29281Ij.A0A(strA0c4)) {
                try {
                    JSONObject jSONObjectA18 = C18N.A18(strA0c4);
                    String strOptString = jSONObjectA18.optString("message_id");
                    if (!AbstractC29281Ij.A0A(strOptString)) {
                        c5qfA01.A1k = strOptString;
                    }
                    String strOptString2 = jSONObjectA18.optString("reply_action");
                    Integer[] numArr = AbstractC33512Fqr.A00;
                    int length = numArr.length;
                    int i = 0;
                    while (true) {
                        if (i >= length) {
                            num2 = null;
                            break;
                        }
                        num2 = numArr[i];
                        if ("MESSAGE_REACTION".equalsIgnoreCase(strOptString2)) {
                            break;
                        }
                        i++;
                    }
                    c5qfA01.A1M = num2;
                    mapA0w.put("montage_reply_snippet", jSONObjectA18.optString("snippet"));
                    c5qfA01.A1N = GPJ.A00(jSONObjectA18.optString("reply_media_type"));
                    c5qfA01.A1O = GPJ.A00(jSONObjectA18.optString("story_media_type"));
                    c5qfA01.A1l = jSONObjectA18.optString("story_name");
                    String strOptString3 = jSONObjectA18.optString("story_type");
                    Integer[] numArr2 = GGj.A00;
                    int length2 = numArr2.length;
                    int i2 = 0;
                    while (true) {
                        if (i2 >= length2) {
                            num3 = null;
                            break;
                        }
                        num3 = numArr2[i2];
                        if (GGj.A00(num3).equalsIgnoreCase(strOptString3)) {
                            break;
                        }
                        i2++;
                    }
                    c5qfA01.A1P = num3;
                    String strOptString4 = jSONObjectA18.optString("preview_thumbnail_uri");
                    if (!AbstractC29281Ij.A0A(strOptString4)) {
                        mapA0w.put("montage_reply_preview_thumbnail_uri", strOptString4);
                    }
                    String strOptString5 = jSONObjectA18.optString("preview_story_id");
                    if (!AbstractC29281Ij.A0A(strOptString5)) {
                        mapA0w.put(AbstractC93724aA.A00(183), strOptString5);
                    }
                    String strOptString6 = jSONObjectA18.optString("preview_expiration_time_precise");
                    if (!AbstractC29281Ij.A0A(strOptString6)) {
                        mapA0w.put("montage_reply_preview_expiration_time", strOptString6);
                    }
                } catch (JSONException e) {
                    C18N.A0I(c34444GSs.A00).softReport("MessageFromDeltaFactory", "Error parsing montage reply data", e);
                }
            }
            String strA0c5 = AnonymousClass001.A0c("montage_status_reply", map);
            if (!AbstractC29281Ij.A0A(strA0c5)) {
                mapA0w.put("montage_status_reply", strA0c5);
            }
            Object obj = map.get("lightweight_status_reply_snippet");
            if (obj != null) {
                try {
                    JSONObject jSONObjectA15 = AnonymousClass001.A15();
                    jSONObjectA15.put("status_context", obj);
                    Object obj2 = map.get("lightweight_status_emoji");
                    Object obj3 = map.get("lightweight_status_description");
                    if (obj2 != null && obj3 != null) {
                        jSONObjectA15.put("emoji", obj2);
                        jSONObjectA15.put("description", obj3);
                    }
                    String string = jSONObjectA15.toString();
                    if (string != null) {
                        mapA0w.put(AbstractC165597oP.A00(202), string);
                    }
                } catch (JSONException e2) {
                    C18N.A0I(c34444GSs.A00).softReport("MessageFromDeltaFactory", C18M.A00(280), e2);
                }
            }
            String strA0c6 = AnonymousClass001.A0c("story_type", map);
            if (!AbstractC29281Ij.A0A(strA0c6)) {
                c5qfA01.A1n = strA0c6;
            }
            String strA0c7 = AnonymousClass001.A0c("meta_ranges", map);
            if (!AbstractC29281Ij.A0A(strA0c7)) {
                c5qfA01.A0G(MessageMetadataAtTextRange.A00(C18N.A0I(c34444GSs.A00), (C47P) c34444GSs.A07.get(), strA0c7));
            }
            String strA0c8 = AnonymousClass001.A0c("prng", map);
            if (!AbstractC29281Ij.A0A(strA0c8)) {
                c5qfA01.A16 = ProfileRange.A01((C47P) c34444GSs.A07.get(), strA0c8);
            }
            String strA0c9 = AnonymousClass001.A0c(AbstractC93724aA.A00(1483), map);
            HashMap mapA0w2 = AnonymousClass001.A0w();
            if (!AbstractC29281Ij.A0A(strA0c9)) {
                mapA0w2.putAll(AbstractC126755xw.A02(C18N.A0I(c34444GSs.A00), (C47P) c34444GSs.A07.get(), strA0c9));
            }
            String strA0c10 = AnonymousClass001.A0c("composer_input_type", map);
            if (!TextUtils.isEmpty(strA0c10)) {
                mapA0w.put("composer_input_type", strA0c10);
            }
            c5qfA01.A0L(mapA0w2);
            String strA0c11 = AnonymousClass001.A0c("neo_video_prompt_id", map);
            if (!AbstractC29281Ij.A0A(strA0c11)) {
                mapA0w.put("neo_video_prompt_id", strA0c11);
            }
            c5qfA01.A1X = AnonymousClass001.A0c("ad_client_token", map);
            c5qfA01.A0K(mapA0w);
            String strA0c12 = AnonymousClass001.A0c("mwrng", map);
            if (!AbstractC29281Ij.A0A(strA0c12)) {
                try {
                    c5qfA01.A13 = (ImmutableList) ((C47P) c34444GSs.A07.get()).A0N(new C32405FGa(c34444GSs), strA0c12);
                } catch (IOException e3) {
                    C18N.A0I(c34444GSs.A00).softReport("MessageFromDeltaFactory", "Error trying to de-serialize ImmutableList<MagicWordRange>", e3);
                }
            }
        }
        Message messageA0g = AbstractC93734aB.A0g(c5qfA01);
        ContentAppAttribution contentAppAttribution2 = messageA0g.A0A;
        if (contentAppAttribution2 != null && Objects.equal(contentAppAttribution2.A04, "1541184119468976")) {
            ImmutableList immutableList = messageA0g.A10;
            if (!immutableList.isEmpty() && (imageData = ((Attachment) C18N.A0p(immutableList)).A07) != null && imageData.A02 == null) {
                C18960nH.A0P("MessageFromDeltaFactory", "Message %s from app '%s' is missing animated images", messageA0g.A1f, contentAppAttribution2.A06);
            }
        }
        return messageA0g;
    }

    public static ParticipantInfo A04(ThreadSummary threadSummary, long j) {
        ImmutableList immutableList = threadSummary.A1B;
        String string = Long.toString(j);
        ParticipantInfo participantInfoA02 = C2NJ.A02(string, immutableList);
        if (participantInfoA02 != null || (participantInfoA02 = C2NJ.A02(string, threadSummary.A17)) != null) {
            return participantInfoA02;
        }
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("Thread ");
        sbA0k.append(threadSummary.A0i);
        sbA0k.append(" does not contain participant with id ");
        sbA0k.append(j);
        throw AnonymousClass001.A0L(sbA0k.toString());
    }

    public static C182348i4 A05(Message message, C34444GSs c34444GSs, AnonymousClass473 anonymousClass473) {
        c34444GSs.A02.A00(message);
        return (C182348i4) C1C7.A04(anonymousClass473, 65537);
    }

    /* JADX WARN: Removed duplicated region for block: B:193:0x0143  */
    /* JADX WARN: Removed duplicated region for block: B:225:0x01c5  */
    /* JADX WARN: Removed duplicated region for block: B:249:0x0248  */
    /* JADX WARN: Removed duplicated region for block: B:251:0x024f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static ImmutableList A06(C5QF c5qf, C34444GSs c34444GSs, String str, List list) {
        String str2;
        EnumC55022cq enumC55022cq;
        Uri uriA04;
        Uri uriA042;
        EnumC55022cq enumC55022cq2;
        Uri uriA043;
        Uri uriA044;
        ImmutableList.Builder builder = ImmutableList.builder();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            H5F h5f = (H5F) it.next();
            if (AbstractC29281Ij.A0A(h5f.xmaGraphQL)) {
                GQV gqv = c34444GSs.A09;
                C54982cl c54982cl = new C54982cl(h5f.f2011id, str);
                c54982cl.A0K = h5f.mimeType;
                c54982cl.A0H = h5f.filename;
                Long l = h5f.fbid;
                if (l != null) {
                    c54982cl.A0G = ECG.A13(l);
                }
                Long l2 = h5f.fileSize;
                if (l2 != null) {
                    c54982cl.A00 = l2.intValue();
                }
                H3X h3x = h5f.imageMetadata;
                Uri uriA045 = null;
                if (h3x != null) {
                    AttachmentImageMap attachmentImageMapA00 = GQV.A00(gqv, str, h3x.imageURIMapFormat, h3x.imageURIMap);
                    H3X h3x2 = h5f.imageMetadata;
                    AttachmentImageMap attachmentImageMapA002 = GQV.A00(gqv, str, h3x2.animatedImageURIMapFormat, h3x2.animatedImageURIMap);
                    H3X h3x3 = h5f.imageMetadata;
                    FPV fpv = h3x3.imageSource;
                    if (fpv != null) {
                        int i = fpv.value;
                        C2d9 c2d9 = C2d9.QUICKCAM;
                        if (i != c2d9.intValue) {
                            c2d9 = C2d9.NONQUICKCAM;
                        }
                        int iIntValue = h3x3.width.intValue();
                        int iIntValue2 = h3x3.height.intValue();
                        boolean zA1X = AbstractC22359AkK.A1X(h3x3.renderAsSticker);
                        byte[] bArr = h3x3.miniPreview;
                        c54982cl.A07 = new ImageData(attachmentImageMapA00, attachmentImageMapA002, c2d9, bArr != null ? Base64.encodeToString(bArr, 0) : null, null, iIntValue, iIntValue2, zA1X);
                    }
                }
                C35800H2q c35800H2q = h5f.audioMetadata;
                if (c35800H2q != null) {
                    String str3 = c35800H2q.url;
                    if (str3 != null) {
                        try {
                            uriA045 = C0C4.A04(str3);
                        } catch (SecurityException | UnsupportedOperationException unused) {
                        }
                    }
                    ImmutableList.Builder builderA0x = AbstractC93734aB.A0x();
                    Iterator it2 = h5f.audioMetadata.waveformData.iterator();
                    while (it2.hasNext()) {
                        builderA0x.add((Object) Double.valueOf(((Number) it2.next()).floatValue()));
                    }
                    ImmutableList.m410of();
                    ImmutableList immutableListBuild = builderA0x.build();
                    if (immutableListBuild == null) {
                        C2N6.A07(immutableListBuild, "amplitudes");
                        throw C0RU.createAndThrow();
                    }
                    C35800H2q c35800H2q2 = h5f.audioMetadata;
                    c54982cl.A05 = new AudioData(uriA045, new WaveformData(immutableListBuild, c35800H2q2.samplingFrequencyHz.intValue()), null, c35800H2q2.callId, null, null, null, null, null, 0, c35800H2q2.durationMs.intValue(), c35800H2q2.isVoicemail.booleanValue());
                }
                H36 h36 = h5f.videoMetadata;
                if (h36 != null) {
                    int iIntValue3 = h36.width.intValue();
                    int iIntValue4 = h36.height.intValue();
                    Integer num = h36.rotation;
                    int iIntValue5 = num == null ? 0 : num.intValue();
                    int iA07 = (int) AbstractC93734aB.A07(h36.durationMs.intValue());
                    Integer num2 = h36.loopCount;
                    int iIntValue6 = num2 != null ? num2.intValue() : 0;
                    EnumC32571FPv enumC32571FPv = h36.source;
                    if (enumC32571FPv == null) {
                        enumC55022cq2 = EnumC55022cq.VIDEO_ATTACHMENT;
                        try {
                            uriA043 = C0C4.A04(h36.videoUri);
                        } catch (SecurityException | UnsupportedOperationException unused2) {
                            uriA043 = null;
                        }
                        try {
                            uriA044 = C0C4.A04(h5f.videoMetadata.thumbnailUri);
                        } catch (SecurityException | UnsupportedOperationException unused3) {
                            uriA044 = null;
                        }
                        VideoData videoData = new VideoData(uriA043, uriA044, enumC55022cq2, null, iIntValue3, iIntValue4, iIntValue5, iA07, iIntValue6);
                        videoData.A0E = null;
                        c54982cl.A08 = videoData;
                    } else {
                        if (enumC32571FPv == EnumC32571FPv.QUICKCAM) {
                            enumC55022cq2 = EnumC55022cq.QUICKCAM;
                        } else if (enumC32571FPv == EnumC32571FPv.RECORDED_STICKER) {
                            enumC55022cq2 = EnumC55022cq.VIDEO_STICKER;
                        } else if (enumC32571FPv == EnumC32571FPv.VIDEO_MAIL) {
                            enumC55022cq2 = EnumC55022cq.VIDEO_MAIL;
                        }
                        uriA043 = C0C4.A04(h36.videoUri);
                        uriA044 = C0C4.A04(h5f.videoMetadata.thumbnailUri);
                        VideoData videoData2 = new VideoData(uriA043, uriA044, enumC55022cq2, null, iIntValue3, iIntValue4, iIntValue5, iA07, iIntValue6);
                        videoData2.A0E = null;
                        c54982cl.A08 = videoData2;
                    }
                }
                H3U h3u = h5f.ravenMetadata;
                if (h3u != null && (str2 = h5f.mimeType) != null) {
                    EphemeralMediaType ephemeralMediaType = str2.startsWith("video/") ? EphemeralMediaType.VIDEO : EphemeralMediaType.PHOTO;
                    c54982cl.A06 = new EphemeralMediaData(h3u.viewMode == EnumC32551FPb.PERMANENT ? EphemeralMediaState.PERMANENT : EphemeralMediaState.UNSEEN, ephemeralMediaType, -1L);
                    if (ephemeralMediaType == EphemeralMediaType.VIDEO) {
                        int iIntValue7 = h3u.width.intValue();
                        int iIntValue8 = h3u.height.intValue();
                        int iIntValue9 = h3u.durationMs.intValue();
                        int iA072 = (int) AbstractC93734aB.A07(iIntValue9);
                        EnumC32571FPv enumC32571FPv2 = h3u.videoSource;
                        if (enumC32571FPv2 == null) {
                            enumC55022cq = EnumC55022cq.VIDEO_ATTACHMENT;
                            try {
                                uriA04 = C0C4.A04(h3u.videoUri);
                            } catch (SecurityException | UnsupportedOperationException unused4) {
                                uriA04 = null;
                            }
                            String str4 = h3u.videoUriFallback;
                            try {
                                uriA042 = C0C4.A04(h3u.videoThumbnailUri);
                            } catch (SecurityException | UnsupportedOperationException unused5) {
                                uriA042 = null;
                            }
                            VideoData videoData3 = new VideoData(uriA04, uriA042, enumC55022cq, null, iIntValue7, iIntValue8, 0, iA072, 0);
                            videoData3.A02 = iIntValue9;
                            videoData3.A0G = str4;
                            videoData3.A0E = null;
                            c54982cl.A08 = videoData3;
                        } else {
                            if (enumC32571FPv2 == EnumC32571FPv.QUICKCAM) {
                                enumC55022cq = EnumC55022cq.QUICKCAM;
                            } else if (enumC32571FPv2 == EnumC32571FPv.RECORDED_STICKER) {
                                enumC55022cq = EnumC55022cq.VIDEO_STICKER;
                            } else if (enumC32571FPv2 == EnumC32571FPv.VIDEO_MAIL) {
                                enumC55022cq = EnumC55022cq.VIDEO_MAIL;
                            }
                            uriA04 = C0C4.A04(h3u.videoUri);
                            String str42 = h3u.videoUriFallback;
                            uriA042 = C0C4.A04(h3u.videoThumbnailUri);
                            VideoData videoData32 = new VideoData(uriA04, uriA042, enumC55022cq, null, iIntValue7, iIntValue8, 0, iA072, 0);
                            videoData32.A02 = iIntValue9;
                            videoData32.A0G = str42;
                            videoData32.A0E = null;
                            c54982cl.A08 = videoData32;
                        }
                    } else {
                        c54982cl.A07 = new ImageData(GQV.A00(gqv, str, h3u.imageURIMapFormat, h3u.imageURIMap), null, C2d9.NONQUICKCAM, null, null, h3u.width.intValue(), h3u.height.intValue(), false);
                    }
                }
                Map map = h5f.data;
                if (map != null) {
                    c54982cl.A0N = map;
                }
                EnumC32570FPu enumC32570FPu = h5f.clientAttachmentType;
                if (enumC32570FPu != null) {
                    int i2 = enumC32570FPu.value;
                    if (i2 >= 0) {
                        EnumC55002cn[] enumC55002cnArr = EnumC55002cn.A00;
                        EnumC55002cn enumC55002cn = i2 < enumC55002cnArr.length ? enumC55002cnArr[i2] : EnumC55002cn.NONE;
                        c54982cl.A04 = enumC55002cn;
                    }
                }
                c54982cl.A02 = System.currentTimeMillis();
                Attachment attachment = new Attachment(c54982cl);
                builder.add((Object) attachment);
                if (attachment.A06 != null) {
                    c5qf.A2D = true;
                }
            }
        }
        return builder.build();
    }
}
