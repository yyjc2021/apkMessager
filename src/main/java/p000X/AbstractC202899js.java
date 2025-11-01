package p000X;

import com.facebook.graphservice.interfaces.Tree;
import com.facebook.messaging.model.messages.MessengerCallLogProperties;
import com.google.common.collect.ImmutableList;
import java.util.List;

/* renamed from: X.9js, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public abstract class AbstractC202899js {
    public static final C6GM A00(MessengerCallLogProperties messengerCallLogProperties, String str, List list, long j) {
        ImmutableList immutableListA03;
        List list2;
        ImmutableList immutableListM411of = ImmutableList.m411of((Object) C6GL.A0c);
        ImmutableList.Builder builderA0x = AbstractC93734aB.A0x();
        String str2 = messengerCallLogProperties.A05;
        if (str2 != null) {
            AbstractC165647oU.A1E(builderA0x, str2, "caller_id");
        }
        String str3 = messengerCallLogProperties.A04;
        if (str3 != null) {
            AbstractC165647oU.A1E(builderA0x, str3, "callee_id");
        }
        String str4 = messengerCallLogProperties.A07;
        if (str4 != null) {
            AbstractC165647oU.A1E(builderA0x, str4, "event");
        }
        String str5 = messengerCallLogProperties.A06;
        if (str5 != null) {
            AbstractC165647oU.A1E(builderA0x, str5, "conference_name");
        }
        Long lValueOf = Long.valueOf(j);
        if (lValueOf != null) {
            AbstractC165647oU.A1E(builderA0x, lValueOf, "timestamp");
        }
        String str6 = messengerCallLogProperties.A08;
        if (str6 != null) {
            AbstractC165647oU.A1E(builderA0x, str6, "server_info");
        }
        Boolean boolValueOf = Boolean.valueOf(messengerCallLogProperties.A09);
        if (boolValueOf != null) {
            AbstractC165647oU.A1E(builderA0x, boolValueOf, "video");
        }
        Long lValueOf2 = Long.valueOf(messengerCallLogProperties.A00);
        if (lValueOf2 != null) {
            AbstractC165647oU.A1E(builderA0x, lValueOf2, "call_duration");
        }
        ImmutableList immutableList = messengerCallLogProperties.A02;
        if (immutableList != null) {
            AbstractC165647oU.A1E(builderA0x, immutableList, "missed_call_participant_ids");
        }
        ImmutableList immutableListA01 = C1C4.A01(builderA0x);
        if (list != null) {
            immutableListA03 = A5J.A02(list);
        } else {
            H5C h5c = messengerCallLogProperties.A01;
            immutableListA03 = (h5c == null || (list2 = h5c.attachments) == null) ? null : A5J.A03(list2);
        }
        C64Z c64zA00 = C118265hN.A00();
        c64zA00.setString("title", str);
        c64zA00.A05(immutableListM411of, "style_list");
        c64zA00.setTreeList("attachment_properties", (Iterable) immutableListA01);
        if (immutableListA03 == null) {
            immutableListA03 = ImmutableList.m410of();
        }
        c64zA00.setTreeList("subattachments", (Iterable) immutableListA03);
        C118265hN c118265hNA03 = c64zA00.A03();
        C64Z c64zA002 = C6GM.A00();
        c64zA002.setTree("story_attachment", (Tree) c118265hNA03);
        C6GM c6gmA04 = c64zA002.A04();
        C24750yX.A0C(c6gmA04);
        return c6gmA04;
    }
}
