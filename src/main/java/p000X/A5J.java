package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.graphservice.interfaces.Tree;
import com.facebook.graphservice.tree.TreeBuilderJNI;
import com.facebook.messaging.model.messages.MessengerCallLogProperties;
import com.facebook.proxygen.TraceFieldType;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableMap;
import com.mapbox.mapboxsdk.style.layers.Property;
import java.util.Iterator;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes5.dex */
public abstract class A5J {
    public static final C6GM A00(FbUserSession fbUserSession, MessengerCallLogProperties messengerCallLogProperties, ImmutableMap immutableMap, String str, List list, long j) {
        ImmutableList immutableListA03;
        List list2;
        ImmutableMap immutableMap2 = immutableMap;
        C24750yX.A0G(fbUserSession, 0);
        if (list != null) {
            immutableListA03 = A02(list);
        } else {
            H5C h5c = messengerCallLogProperties.A01;
            immutableListA03 = (h5c == null || (list2 = h5c.attachments) == null) ? null : A03(list2);
        }
        if (immutableMap == null) {
            ImmutableMap immutableMap3 = messengerCallLogProperties.A03;
            immutableMap2 = null;
            if (immutableMap3 != null) {
                immutableMap2 = immutableMap3;
            }
        }
        ImmutableList immutableList = messengerCallLogProperties.A02;
        return A01(immutableListA03, immutableList != null ? immutableList : null, immutableMap2, Boolean.valueOf(!AbstractC29281Ij.A0B(messengerCallLogProperties.A07, ECE.A00(74))), Boolean.valueOf(messengerCallLogProperties.A09), Long.valueOf(messengerCallLogProperties.A00), Long.valueOf(j), str, messengerCallLogProperties.A05, messengerCallLogProperties.A04, messengerCallLogProperties.A06);
    }

    public static final C6GM A01(ImmutableList immutableList, ImmutableList immutableList2, ImmutableMap immutableMap, Boolean bool, Boolean bool2, Long l, Long l2, String str, String str2, String str3, String str4) {
        ImmutableList immutableListM411of = ImmutableList.m411of((Object) C6GL.A1C);
        ImmutableList.Builder builderA0x = AbstractC93734aB.A0x();
        if (bool != null) {
            AbstractC165647oU.A1E(builderA0x, bool, "answered");
        }
        if (l2 != null) {
            AbstractC165647oU.A1E(builderA0x, l2, "timestamp");
        }
        if (l != null) {
            AbstractC165647oU.A1E(builderA0x, l, TraceFieldType.Duration);
        }
        if (str2 != null) {
            AbstractC165647oU.A1E(builderA0x, str2, "senderID");
        }
        if (str3 != null) {
            AbstractC165647oU.A1E(builderA0x, str3, "peerUserID");
        }
        if (bool2 != null) {
            AbstractC165647oU.A1E(builderA0x, bool2, "videoCall");
        }
        if (str4 != null) {
            AbstractC165647oU.A1E(builderA0x, str4, "messengerPrefixCallName");
        }
        JSONObject jSONObjectA06 = MessengerCallLogProperties.A06(immutableMap);
        if (jSONObjectA06 != null) {
            AbstractC165647oU.A1E(builderA0x, jSONObjectA06, "participantAppIds");
        }
        JSONArray jSONArrayA05 = MessengerCallLogProperties.A05(immutableList2);
        if (jSONArrayA05 != null) {
            AbstractC165647oU.A1E(builderA0x, jSONArrayA05, "missedCallParticipantIds");
        }
        ImmutableList immutableListA01 = C1C4.A01(builderA0x);
        C64Z c64zA00 = C118265hN.A00();
        c64zA00.setString("title", str);
        c64zA00.A05(immutableListM411of, "style_list");
        c64zA00.setTreeList("attachment_properties", (Iterable) immutableListA01);
        if (immutableList == null) {
            immutableList = ImmutableList.m410of();
        }
        c64zA00.setTreeList("subattachments", (Iterable) immutableList);
        C118265hN c118265hNA03 = c64zA00.A03();
        C64Z c64zA002 = C6GM.A00();
        c64zA002.setTree("story_attachment", (Tree) c118265hNA03);
        C6GM c6gmA04 = c64zA002.A04();
        C24750yX.A0C(c6gmA04);
        return c6gmA04;
    }

    public static final ImmutableList A02(List list) {
        ImmutableList.Builder builder = ImmutableList.builder();
        if (!list.isEmpty()) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                HT4 ht4A0V = AbstractC93734aB.A0V(it);
                HT4 ht4 = (HT4) ht4A0V.A0R(C58462jc.class, -291381862);
                if (ht4 != null) {
                    C64Z c64zA00 = C7IZ.A00();
                    TreeBuilderJNI treeBuilderJNI = (TreeBuilderJNI) C58482jf.A00().newTreeBuilder("Photo", C64Z.class, -727321470);
                    C64Z c64zA002 = C119085j7.A00();
                    c64zA002.setString(TraceFieldType.Uri, ht4.A0n());
                    c64zA002.A07(Property.ICON_TEXT_FIT_WIDTH, AbstractC165607oQ.A05(ht4));
                    c64zA002.A07(Property.ICON_TEXT_FIT_HEIGHT, AbstractC165607oQ.A04(ht4));
                    treeBuilderJNI.setTree("imageLarge", c64zA002.getResult(C119085j7.class, 537206042));
                    treeBuilderJNI.setString("id", ht4A0V.A0t(-1356246079));
                    c64zA00.setTree("media", treeBuilderJNI.getResult(C138736ef.class, -727321470));
                    builder.add((Object) c64zA00.getResult(C7IZ.class, -548190323));
                }
            }
        }
        return C1C4.A01(builder);
    }

    public static final ImmutableList A03(List list) {
        ImmutableList.Builder builder = ImmutableList.builder();
        if (list != null && !list.isEmpty()) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                H5F h5f = (H5F) it.next();
                H3X h3x = h5f.imageMetadata;
                if (h3x != null) {
                    String strA0c = AnonymousClass001.A0c(C2d6.A02.persistentIndex, h3x.imageURIMap);
                    C64Z c64zA00 = C7IZ.A00();
                    TreeBuilderJNI treeBuilderJNI = (TreeBuilderJNI) C58482jf.A00().newTreeBuilder("Photo", C64Z.class, -727321470);
                    C64Z c64zA002 = C119085j7.A00();
                    c64zA002.setString(TraceFieldType.Uri, strA0c);
                    Integer num = h3x.width;
                    C24750yX.A0B(num);
                    c64zA002.A07(Property.ICON_TEXT_FIT_WIDTH, num.intValue());
                    Integer num2 = h3x.height;
                    C24750yX.A0B(num2);
                    c64zA002.A07(Property.ICON_TEXT_FIT_HEIGHT, num2.intValue());
                    treeBuilderJNI.setTree("imageLarge", c64zA002.getResult(C119085j7.class, 537206042));
                    treeBuilderJNI.setString("id", h5f.fbid.toString());
                    c64zA00.setTree("media", treeBuilderJNI.getResult(C138736ef.class, -727321470));
                    builder.add((Object) c64zA00.getResult(C7IZ.class, -548190323));
                }
            }
        }
        return C1C4.A01(builder);
    }
}
