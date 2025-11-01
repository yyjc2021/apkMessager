package p000X;

import android.text.TextUtils;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.cameracore.ardelivery.xplat.models.XplatRemoteAsset;
import com.facebook.messaging.model.attachment.Attachment;
import com.facebook.messaging.model.messages.Message;
import com.facebook.messaging.model.messages.ParticipantInfo;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.secure.secrettypes.SecretString;
import com.facebook.user.model.UserKey;
import com.google.common.base.Platform;
import com.google.common.collect.ImmutableList;

/* renamed from: X.9xC */
/* loaded from: classes5.dex */
public final class C209239xC {
    public final C0M4 A00 = C271818c.A00(32875);

    public ImmutableList A00(FbUserSession fbUserSession, ThreadSummary threadSummary) {
        String str;
        ImmutableList.Builder builderA0x = AbstractC93734aB.A0x();
        ImmutableList.Builder builderA0x2 = AbstractC93734aB.A0x();
        ImmutableList.Builder builderA0x3 = AbstractC93734aB.A0x();
        C2NJ c2nj = (C2NJ) C1C7.A04(fbUserSession, 16774);
        C4GG it = c2nj.A0B(threadSummary).iterator();
        while (it.hasNext()) {
            ParticipantInfo participantInfo = (ParticipantInfo) it.next();
            UserKey userKey = participantInfo.A0G;
            if (!TextUtils.isEmpty(userKey.f3830id)) {
                String strA0E = c2nj.A0E(threadSummary, userKey.f3830id);
                if (Platform.stringIsNullOrEmpty(strA0E)) {
                    strA0E = ((C2NK) C1C7.A04(fbUserSession, 16775)).A01(participantInfo);
                    if (Platform.stringIsNullOrEmpty(strA0E)) {
                        strA0E = participantInfo.A09.A00;
                    }
                }
                if (!TextUtils.isEmpty(strA0E)) {
                    builderA0x.add((Object) userKey.f3830id);
                    builderA0x2.add((Object) strA0E);
                    SecretString secretString = participantInfo.A0C;
                    if (secretString != null && (str = secretString.A00) != null) {
                        builderA0x3.add((Object) str);
                    }
                }
            }
        }
        return ImmutableList.m413of((Object) builderA0x.build(), (Object) builderA0x2.build(), (Object) builderA0x3.build());
    }

    public String A01(Message message) {
        ImmutableList immutableList = C2A7.A06;
        if (!message.A00().A00.isEmpty()) {
            return AbstractC93724aA.A00(1329);
        }
        C5Yc c5Yc = message.A0C;
        if (c5Yc != null && c5Yc != C5Yc.NONE) {
            switch (c5Yc) {
                case NONE:
                    return "text";
                case PHOTO:
                    return "image";
                case VIDEO:
                    return "video";
                case VOICE:
                case AUDIO:
                    return "audio";
                case STICKER:
                    return "sticker";
                case OTHER:
                case P2P_PAYMENT:
                default:
                    return XplatRemoteAsset.UNKNOWN;
                case ANIMATED_IMAGE:
                    return "gif";
                case LOCATION:
                    return "location";
                case LINK:
                    return "link";
            }
        }
        if (C2A7.A0c(message) || C2A7.A0s(message)) {
            return "sticker";
        }
        if (C2A7.A0d(message)) {
            return "location";
        }
        ImmutableList immutableList2 = message.A19;
        if (immutableList2 != null && !immutableList2.isEmpty()) {
            return "link";
        }
        ImmutableList immutableList3 = message.A10;
        if (immutableList3 == null || immutableList3.isEmpty()) {
            return "text";
        }
        Attachment attachment = (Attachment) C18N.A0p(immutableList3);
        C0M4 c0m4 = this.A00;
        c0m4.get();
        String str = attachment.A0I;
        String str2 = attachment.A0N;
        if (str2 != null && str2.startsWith("audio/") && str != null) {
            return "audio";
        }
        c0m4.get();
        if (str2 != null && str2.startsWith("video/")) {
            return "video";
        }
        c0m4.get();
        if (C82903su.A00(attachment)) {
            return "gif";
        }
        c0m4.get();
        return C82903su.A01(attachment) ? "image" : XplatRemoteAsset.UNKNOWN;
    }
}
