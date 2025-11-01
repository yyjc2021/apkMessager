package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.attachments.AudioAttachmentData;
import com.facebook.messaging.attachments.ImageAttachmentData;
import com.facebook.messaging.attachments.VideoAttachmentData;
import com.facebook.messaging.model.attachment.Attachment;
import com.facebook.messaging.model.attachment.ImageData;
import com.facebook.messaging.model.attachment.VideoData;
import com.facebook.messaging.model.messages.GenericAdminMessageInfo;
import com.facebook.messaging.model.messages.Message;
import com.facebook.messaging.model.messages.MessageRepliedTo;
import com.facebook.messaging.model.mms.MmsData;
import com.facebook.messaging.model.send.SendError;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.threadview.params.HighlightRange;
import com.facebook.mobileconfig.init.MobileConfigSessionlessInit;
import com.facebook.secure.secrettypes.SecretString;
import com.facebook.xapp.messaging.capability.vector.Capabilities;
import com.facebook.xapp.messaging.reactions.multi.model.MessageReactionsCount;
import com.google.common.base.Objects;
import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableMap;
import com.google.common.collect.ImmutableSet;
import com.meta.wearable.warp.core.utils.proto.snappmanager.SnAppManagerProtos;
import dalvik.annotation.optimization.NeverInline;
import java.util.List;

/* renamed from: X.8gO */
/* loaded from: classes5.dex */
public final class C181488gO implements InterfaceC22328Ajp {
    public final int A00;
    public final AudioAttachmentData A01;
    public final VideoAttachmentData A02;

    @Deprecated
    public final Message A03;
    public final C8YU A04;
    public final ThreadSummary A05;

    @Deprecated
    public final C8Z7 A06;
    public final C8YD A07;
    public final EnumC113175So A08;
    public final EnumC113165Sn A09;
    public final SecretString A0A;
    public final SecretString A0B;
    public final InterfaceC21908AcS A0C;
    public final ImmutableList A0D;
    public final Integer A0E;
    public final Integer A0F;
    public final Integer A0G;
    public final Long A0H;
    public final String A0I;
    public final String A0J;
    public final String A0K;
    public final String A0L;
    public final String A0M;
    public final String A0N;
    public final String A0O;
    public final String A0P;
    public final String A0Q;
    public final List A0R;
    public final List A0S;
    public final List A0T;
    public final boolean A0U;
    public final boolean A0V;
    public final boolean A0W;
    public final boolean A0X;
    public final boolean A0Y;
    public final boolean A0Z;
    public final boolean A0a;
    public final boolean A0b;
    public final boolean A0c;
    public final boolean A0d;
    public final boolean A0e;
    public final boolean A0f;
    public final boolean A0g;
    public final boolean A0h;
    public final boolean A0i;
    public final boolean A0j;
    public final boolean A0k;
    public final boolean A0l;
    public final boolean A0m;
    public final boolean A0n;

    public C181488gO(C8Z6 c8z6) {
        this.A03 = c8z6.A03;
        this.A0C = c8z6.A0C;
        this.A0j = c8z6.A0m;
        this.A0a = c8z6.A0e;
        this.A0R = c8z6.A0R;
        this.A01 = c8z6.A01;
        this.A02 = c8z6.A02;
        this.A0Q = c8z6.A0M;
        this.A0F = c8z6.A0F;
        this.A07 = c8z6.A07;
        this.A0S = c8z6.A0S;
        this.A0T = c8z6.A0T;
        this.A0U = c8z6.A0a;
        this.A0E = c8z6.A0E;
        this.A0e = c8z6.A0h;
        this.A0f = c8z6.A0i;
        this.A0H = c8z6.A0H;
        this.A0h = c8z6.A0k;
        this.A0i = c8z6.A0l;
        this.A0d = c8z6.A0g;
        this.A0g = c8z6.A0j;
        this.A0Z = c8z6.A0d;
        this.A0b = c8z6.A0f;
        this.A0D = c8z6.A0D;
        this.A0Y = c8z6.A0c;
        C8Z7 c8z7 = c8z6.A06;
        this.A06 = c8z7 == null ? new C8Z7() : c8z7;
        this.A0N = c8z6.A0O;
        this.A0c = c8z6.A0W;
        this.A0O = c8z6.A0P;
        this.A0l = c8z6.A0Y;
        this.A00 = c8z6.A00;
        this.A0n = c8z6.A0n;
        this.A0m = c8z6.A0Z;
        this.A0L = c8z6.A0L;
        this.A0W = c8z6.A0V;
        this.A0P = c8z6.A0Q;
        this.A0G = c8z6.A0G;
        this.A0J = c8z6.A0J;
        this.A0K = c8z6.A0K;
        this.A0I = c8z6.A0I;
        this.A04 = c8z6.A04;
        this.A05 = c8z6.A05;
        this.A09 = c8z6.A09;
        this.A0k = c8z6.A0X;
        this.A08 = c8z6.A08;
        this.A0X = c8z6.A0b;
        this.A0V = c8z6.A0U;
        this.A0A = c8z6.A0A;
        this.A0B = c8z6.A0B;
        this.A0M = c8z6.A0N;
    }

    @NeverInline
    public C2A9 A00() {
        C2A9 c2a9A04 = this.A03.A04();
        return (c2a9A04 == C2A9.A0M && this.A0j) ? C2A9.A0N : c2a9A04;
    }

    public boolean A01() {
        return (this.A01 == null && !A03() && this.A02 == null) ? false : true;
    }

    public boolean A02() {
        C118265hN c118265hNBG0;
        C118275hO c118275hOA0y;
        InterfaceC22304AjR interfaceC22304AjR = this.A03.A09;
        return (interfaceC22304AjR == null || (c118265hNBG0 = interfaceC22304AjR.BG0()) == null || (c118275hOA0y = c118265hNBG0.A0y()) == null || c118275hOA0y.getIntValue(1208616083) != 3008) ? false : true;
    }

    public boolean A03() {
        List list = this.A0R;
        return (list == null || list.isEmpty()) ? false : true;
    }

    public boolean A04() {
        String str;
        List<ImageAttachmentData> list = this.A0R;
        if (list != null && !list.isEmpty()) {
            for (ImageAttachmentData imageAttachmentData : list) {
                if (imageAttachmentData.A05 != null || (str = imageAttachmentData.A0D) == null || str.equals("image/gif")) {
                }
            }
            return true;
        }
        return false;
    }

    public boolean A05() {
        C118265hN c118265hNBG0;
        C118275hO c118275hOA0y;
        InterfaceC22304AjR interfaceC22304AjR = this.A03.A09;
        if (interfaceC22304AjR == null || (c118265hNBG0 = interfaceC22304AjR.BG0()) == null || (c118275hOA0y = c118265hNBG0.A0y()) == null) {
            return false;
        }
        return ImmutableSet.A07(2000, Integer.valueOf(SnAppManagerProtos.SNAPP_START_RESPONSE_MSGTYPE), Integer.valueOf(SnAppManagerProtos.SNAPP_STOP_RESPONSE_MSGTYPE), 2009, 3007, Integer.valueOf(MobileConfigSessionlessInit.SYNC_UPDATE_WAIT_TIME_MS), new Integer[0]).contains(Integer.valueOf(c118275hOA0y.getIntValue(1208616083)));
    }

    public boolean A06(FbUserSession fbUserSession, Capabilities capabilities) {
        C272118f.A01(68275);
        Message message = this.A03;
        return C8Z8.A00(message).Azi(fbUserSession, message, capabilities, this.A0Y);
    }

    @Override // p000X.InterfaceC22030AeS
    public long Auf() {
        Message message = this.A03;
        String str = message.A1f;
        if (str == null) {
            str = message.A1q;
            Preconditions.checkNotNull(str);
        }
        return AbstractC29281Ij.A00(str);
    }

    @Override // p000X.InterfaceC22328Ajp
    public Message Az3() {
        return this.A03;
    }

    @Override // p000X.InterfaceC163767kz
    public Message B38() {
        return this.A03;
    }

    @Override // p000X.InterfaceC163767kz
    public Integer BBN() {
        return C0RG.A01;
    }

    @Override // p000X.InterfaceC22329Ajq
    public EnumC181448gJ BBO() {
        return EnumC181448gJ.A0G;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:549:0x0287  */
    /* JADX WARN: Removed duplicated region for block: B:554:0x029d  */
    @Override // p000X.InterfaceC22329Ajq
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean Bar(InterfaceC22329Ajq interfaceC22329Ajq) {
        String str;
        SendError sendErrorA08;
        SendError sendErrorA082;
        boolean z;
        boolean z2;
        if (interfaceC22329Ajq == this) {
            return true;
        }
        if (interfaceC22329Ajq.getClass() != C181488gO.class) {
            return false;
        }
        C181488gO c181488gO = (C181488gO) interfaceC22329Ajq;
        Message message = this.A03;
        Message message2 = c181488gO.A03;
        if (!Objects.equal(message.A0V, message2.A0V) || !this.A04.equals(c181488gO.A04)) {
            return false;
        }
        InterfaceC21908AcS interfaceC21908AcS = this.A0C;
        InterfaceC21908AcS interfaceC21908AcS2 = c181488gO.A0C;
        if (interfaceC21908AcS == null) {
            if (interfaceC21908AcS2 != null) {
                return false;
            }
        } else if (interfaceC21908AcS2 == null || !interfaceC21908AcS.equals(interfaceC21908AcS2)) {
            return false;
        }
        ImmutableList immutableList = C2A7.A06;
        InterfaceC22304AjR interfaceC22304AjR = message.A09;
        if (!(interfaceC22304AjR == null && message2.A09 == null) && (interfaceC22304AjR != message2.A09 || C2A7.A0j(message))) {
            return false;
        }
        GenericAdminMessageInfo genericAdminMessageInfo = message.A0D;
        if (genericAdminMessageInfo != null && genericAdminMessageInfo.A03 != null) {
            return false;
        }
        GenericAdminMessageInfo genericAdminMessageInfo2 = message2.A0D;
        if ((genericAdminMessageInfo2 != null && genericAdminMessageInfo2.A03 != null) || !Objects.equal(message.A14, message2.A14) || message.A06 != message2.A06) {
            return false;
        }
        String str2 = message.A1f;
        if (((str2 == null || !str2.equals(message2.A1f)) && ((str = message.A1q) == null || !str.equals(message2.A1q))) || !Objects.equal(message.A0L, message2.A0L)) {
            return false;
        }
        Integer num = this.A0F;
        boolean zA00 = C8ZE.A00(num);
        Integer num2 = c181488gO.A0F;
        if (zA00 != C8ZE.A00(num2) || C8ZE.A01(num) != C8ZE.A01(num2) || this.A06.A03() != c181488gO.A06.A03() || this.A0U != c181488gO.A0U) {
            return false;
        }
        C8YD c8yd = this.A07;
        C8YD c8yd2 = c181488gO.A07;
        if (c8yd == null) {
            if (c8yd2 != null) {
                return false;
            }
        } else if (c8yd2 == null || !c8yd.equals(c8yd2)) {
            return false;
        }
        ImmutableList immutableList2 = message.A10;
        if (immutableList2 != null) {
            ImmutableList immutableList3 = message2.A10;
            if (immutableList3 == null || immutableList2.size() != immutableList3.size()) {
                return false;
            }
            if (!immutableList2.isEmpty()) {
                VideoData videoData = ((Attachment) immutableList2.get(0)).A08;
                VideoData videoData2 = ((Attachment) immutableList3.get(0)).A08;
                if (videoData == null) {
                    if (videoData2 != null) {
                        return false;
                    }
                } else if (videoData2 == null || !videoData.A0B.equals(videoData2.A0B)) {
                    return false;
                }
                ImageData imageData = ((Attachment) immutableList2.get(0)).A07;
                ImageData imageData2 = ((Attachment) immutableList3.get(0)).A07;
                if (imageData == null) {
                    if (imageData2 != null) {
                        return false;
                    }
                } else if (imageData2 == null || !AbstractC29281Ij.A0B(imageData.A05, imageData2.A05)) {
                    return false;
                }
                if (!Objects.equal(((Attachment) immutableList2.get(0)).A06, ((Attachment) immutableList3.get(0)).A06)) {
                    return false;
                }
            }
        } else if (message2.A10 != null) {
            return false;
        }
        ImmutableList immutableList4 = message.A19;
        ImmutableList immutableList5 = message2.A19;
        if (immutableList4 == null) {
            if (immutableList5 != null) {
                return false;
            }
        } else if (immutableList5 == null || immutableList4.size() != immutableList5.size()) {
            return false;
        }
        List list = this.A0S;
        List list2 = c181488gO.A0S;
        if (list == null) {
            if (list2 != null) {
                return false;
            }
        } else if (list2 == null || list.size() != list2.size()) {
            return false;
        }
        AudioAttachmentData audioAttachmentData = this.A01;
        AudioAttachmentData audioAttachmentData2 = c181488gO.A01;
        if (audioAttachmentData == null) {
            if (audioAttachmentData2 != null) {
                return false;
            }
        } else if (audioAttachmentData2 == null || audioAttachmentData.A01 != audioAttachmentData2.A01 || audioAttachmentData.A00 != audioAttachmentData2.A00) {
            return false;
        }
        if (this.A0Z != c181488gO.A0Z || this.A0X != c181488gO.A0X || this.A0b != c181488gO.A0b || (sendErrorA08 = message.A08()) == null || (sendErrorA082 = message2.A08()) == null || sendErrorA08.A02 != sendErrorA082.A02 || !Objects.equal(message.A1T, message2.A1T)) {
            return false;
        }
        String str3 = message2.A1f;
        if ((Objects.equal(str2, str3) && message.A1V != null && C2A7.A0a(message) && C2A7.A0a(message2) && message.A2C && !message2.A2C) || !message.A00().equals(message2.A00())) {
            return false;
        }
        MessageReactionsCount messageReactionsCount = message.A0l;
        MessageReactionsCount messageReactionsCount2 = message2.A0l;
        if (messageReactionsCount == null) {
            if (messageReactionsCount2 != null) {
                return false;
            }
        } else if (!messageReactionsCount.equals(messageReactionsCount2)) {
            return false;
        }
        if (this.A0e != c181488gO.A0e || this.A0f != c181488gO.A0f || this.A0g != c181488gO.A0g || !Objects.equal(this.A0H, c181488gO.A0H) || this.A0h != c181488gO.A0h || this.A0i != c181488gO.A0i) {
            return false;
        }
        MessageRepliedTo messageRepliedTo = message.A0G;
        MessageRepliedTo messageRepliedTo2 = message2.A0G;
        if (messageRepliedTo != null) {
            if (messageRepliedTo2 == null || !Objects.equal(messageRepliedTo.A0C, messageRepliedTo2.A0C) || !Objects.equal(messageRepliedTo.A0E, messageRepliedTo2.A0E)) {
                return false;
            }
        } else if (messageRepliedTo != messageRepliedTo2) {
            return false;
        }
        ImmutableList immutableList6 = this.A0D;
        if (immutableList6 != null) {
            ImmutableList immutableList7 = c181488gO.A0D;
            if (immutableList7 == null || immutableList6.size() != immutableList7.size()) {
                return false;
            }
            for (int i = 0; i < immutableList6.size(); i++) {
                HighlightRange highlightRange = (HighlightRange) immutableList6.get(i);
                HighlightRange highlightRange2 = (HighlightRange) immutableList7.get(i);
                if (highlightRange == null) {
                    if (highlightRange2 != null) {
                        return false;
                    }
                } else if (highlightRange2 == null || highlightRange.A01 != highlightRange2.A01 || highlightRange.A00 != highlightRange2.A00) {
                    return false;
                }
            }
        } else if (c181488gO.A0D != null) {
            return false;
        }
        if (this.A0Y != c181488gO.A0Y || !Objects.equal(message.A0G(), message2.A0G()) || !Objects.equal(message.A22, message2.A22) || !Objects.equal(message.A20, message2.A20)) {
            return false;
        }
        ImmutableMap immutableMap = message.A1B;
        if (immutableMap.containsKey("message")) {
            z = AbstractC165607oQ.A1A(immutableMap, "message").equals("save");
        }
        ImmutableMap immutableMap2 = message2.A1B;
        if (immutableMap2.containsKey("message")) {
            z2 = AbstractC165607oQ.A1A(immutableMap2, "message").equals("save");
        }
        if (z != z2 || this.A0W != c181488gO.A0W) {
            return false;
        }
        MmsData mmsDataA07 = message.A07();
        MmsData mmsDataA072 = message2.A07();
        if (mmsDataA07 != null) {
            if (mmsDataA072 == null) {
                return false;
            }
            ImmutableList immutableList8 = mmsDataA07.A02;
            int size = immutableList8.size();
            ImmutableList immutableList9 = mmsDataA072.A02;
            if (size != immutableList9.size()) {
                return false;
            }
            if (!immutableList8.isEmpty()) {
                for (int i2 = 0; i2 < immutableList8.size(); i2++) {
                    if (!immutableList8.get(i2).equals(immutableList9.get(i2))) {
                        return false;
                    }
                }
            }
        } else if (mmsDataA072 != null) {
            return false;
        }
        if (message.A0Z != message2.A0Z || !Objects.equal(message.A0o, message2.A0o)) {
            return false;
        }
        SecretString secretStringA0F = message.A0F();
        SecretString secretStringA0F2 = message2.A0F();
        return secretStringA0F2 != null && secretStringA0F.A00(secretStringA0F2.A00) && Objects.equal(immutableMap, immutableMap2) && message.A2F == message2.A2F && Objects.equal(message.A0C(), message2.A0C()) && message.A25 == message2.A25 && secretStringA0F == secretStringA0F2 && str2 == str3 && message.A05 == message2.A05 && message.A04 == message2.A04 && A00() == c181488gO.A00() && message.A02() == message2.A02() && this.A0E == c181488gO.A0E && this.A00 == c181488gO.A00 && this.A0n == c181488gO.A0n;
    }

    @Override // p000X.InterfaceC22329Ajq
    public boolean Bat(InterfaceC22329Ajq interfaceC22329Ajq) {
        String str;
        if (interfaceC22329Ajq.getClass() != C181488gO.class || EnumC181448gJ.A0G != interfaceC22329Ajq.BBO()) {
            return false;
        }
        Message message = this.A03;
        Message message2 = ((C181488gO) interfaceC22329Ajq).A03;
        if (!Objects.equal(message.A1B.getOrDefault("from_different_thread", null), message2.A1B.getOrDefault("from_different_thread", null))) {
            return false;
        }
        String str2 = message.A1g;
        if (str2 != null && str2.equals(message2.A1g)) {
            return true;
        }
        String str3 = message.A1q;
        if (str3 == null || (str = message2.A1q) == null) {
            str3 = message.A1f;
            str = message2.A1f;
        }
        return Objects.equal(str3, str);
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("RowMessageItem{message=");
        sbA0k.append(this.A03);
        return AnonymousClass001.A0f(sbA0k);
    }
}
