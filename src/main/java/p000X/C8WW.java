package p000X;

import android.content.res.Resources;
import com.facebook.messaging.model.attachment.Attachment;
import com.facebook.messaging.model.attachment.ImageData;
import com.facebook.messaging.model.attachment.VideoData;
import com.facebook.messaging.model.messages.Message;
import com.facebook.messaging.model.messages.ParticipantInfo;
import com.google.common.collect.ImmutableList;

/* renamed from: X.8WW */
/* loaded from: classes5.dex */
public final class C8WW {
    public final C8WX A01 = (C8WX) AbstractC272018e.A05(100109);
    public final C273418w A00 = C273318u.A00(66091);

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:113:0x009a  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x00ba  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x00c2  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x00c6  */
    /* JADX WARN: Removed duplicated region for block: B:135:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final String A00(C8WP c8wp) {
        C8WX c8wx;
        String str;
        String str2;
        int i;
        String str3;
        this.A00.A00.get();
        if (c8wp == null) {
            C24750yX.A0F(c8wp);
        }
        Message message = c8wp.A02;
        ImmutableList immutableList = message.A10;
        if (immutableList.isEmpty() || immutableList.size() > 1) {
            ParticipantInfo participantInfo = c8wp.A03;
            C1CR c1cr = participantInfo != null ? participantInfo.A08 : null;
            C1CR c1cr2 = C1CR.A05;
            c8wx = this.A01;
            str = c1cr != c1cr2 ? "instagram" : message.A1v;
        } else {
            VideoData videoData = ((Attachment) immutableList.get(0)).A08;
            if (videoData == null || videoData.A0D != EnumC55022cq.QUICKCAM) {
                ImageData imageData = ((Attachment) immutableList.get(0)).A07;
                str = (imageData != null && imageData.A04 == C2d9.QUICKCAM) ? "quickcam photo" : "quickcam video";
                ParticipantInfo participantInfo2 = c8wp.A03;
                if (participantInfo2 != null) {
                }
                C1CR c1cr22 = C1CR.A05;
                c8wx = this.A01;
                if (c1cr != c1cr22) {
                }
            }
            c8wx = this.A01;
        }
        Resources resources = c8wx.A00.getResources();
        if (str == null) {
            return null;
        }
        switch (str.hashCode()) {
            case -1436108013:
                str2 = "messenger";
                if (str.equals(str2)) {
                    return null;
                }
                i = 2132033301;
                return resources.getString(i);
            case -1068855134:
                if (!str.equals("mobile")) {
                    return null;
                }
                i = 2132033302;
                return resources.getString(i);
            case 117588:
                str3 = "web";
                break;
            case 3052376:
                str3 = "chat";
                break;
            case 26128212:
                if (!str.equals("quickcam photo")) {
                    return null;
                }
                i = 2132033303;
                return resources.getString(i);
            case 28903346:
                if (!str.equals("instagram")) {
                    return null;
                }
                i = 2132033300;
                return resources.getString(i);
            case 31688093:
                if (!str.equals("quickcam video")) {
                    return null;
                }
                i = 2132033304;
                return resources.getString(i);
            case 96619420:
                if (!str.equals("email")) {
                    return null;
                }
                i = 2132033299;
                return resources.getString(i);
            case 1585792099:
                str2 = "chat:orca";
                if (str.equals(str2)) {
                }
                break;
            default:
                return null;
        }
        if (!str.equals(str3)) {
            return null;
        }
        i = 2132033305;
        return resources.getString(i);
    }
}
