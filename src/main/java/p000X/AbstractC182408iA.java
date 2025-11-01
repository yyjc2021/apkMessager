package p000X;

import android.content.Context;
import com.facebook.messaging.model.attachment.Attachment;
import com.facebook.messaging.model.messages.Message;
import com.facebook.messaging.model.messages.ParticipantInfo;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.xapp.messaging.threadview.model.aigenerated.AIGeneratedMetadata;
import com.facebook.xapp.messaging.threadview.model.botresponse.AIImagineMediaInfo;
import com.facebook.xapp.messaging.threadview.model.botresponse.BotResponseMetadata;
import com.google.common.collect.ImmutableList;
import dalvik.annotation.optimization.NeverInline;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;

/* renamed from: X.8iA */
/* loaded from: classes5.dex */
public abstract class AbstractC182408iA {
    public static final Long A00(Message message) {
        BotResponseMetadata botResponseMetadata;
        List list;
        AIImagineMediaInfo aIImagineMediaInfo;
        if (message == null || (botResponseMetadata = message.A0o) == null || (list = botResponseMetadata.A0J) == null || (aIImagineMediaInfo = (AIImagineMediaInfo) AbstractC12100Xa.A0V(list)) == null) {
            return null;
        }
        return aIImagineMediaInfo.A01;
    }

    @NeverInline
    public static final String A01(Context context) {
        C24750yX.A0G(context, 0);
        if (AbstractC30428EMr.A00().A01() == null) {
            return null;
        }
        String strA0Z = AbstractC10760Rg.A0Z("@", C18N.A0t(context, 2132025656));
        C24750yX.A0C(strA0Z);
        return strA0Z;
    }

    public static final String A02(Message message) {
        Integer num;
        List list;
        ThreadKey threadKey = message.A0V;
        if (threadKey == null) {
            return null;
        }
        BotResponseMetadata botResponseMetadata = message.A0o;
        if ((botResponseMetadata != null && A07(message) && botResponseMetadata.A00 == EnumC142706lu.IMAGINE) || A0A(message)) {
            num = threadKey.A13() ? C0RG.A0C : C0RG.A01;
        } else {
            C118395hd c118395hd = C118395hd.A00;
            String string = C6HJ.IMAGINE.toString();
            AIGeneratedMetadata aIGeneratedMetadata = message.A0n;
            if (!C24750yX.areEqual(string, (aIGeneratedMetadata == null || (list = aIGeneratedMetadata.A00) == null) ? null : AbstractC12100Xa.A0V(list)) && !c118395hd.A04(message)) {
                return null;
            }
            num = C0RG.A00;
        }
        switch (num.intValue()) {
            case 0:
                return "intent";
            case 1:
                return AnonymousClass000.A00(240);
            default:
                return "canonical";
        }
    }

    @NeverInline
    public static final String A03(Message message) {
        List list;
        EnumC142706lu enumC142706lu;
        if (A05(message)) {
            BotResponseMetadata botResponseMetadata = message.A0o;
            if (botResponseMetadata == null || (enumC142706lu = botResponseMetadata.A00) == null) {
                return null;
            }
            return enumC142706lu.toString();
        }
        AIGeneratedMetadata aIGeneratedMetadata = message.A0n;
        if (aIGeneratedMetadata == null || (list = aIGeneratedMetadata.A00) == null) {
            return null;
        }
        return (String) AbstractC12100Xa.A0V(list);
    }

    public static final boolean A04(Message message) {
        BotResponseMetadata botResponseMetadata;
        List list;
        AIImagineMediaInfo aIImagineMediaInfo;
        if (!A09(message) || message == null || (botResponseMetadata = message.A0o) == null || (list = botResponseMetadata.A0J) == null || (aIImagineMediaInfo = (AIImagineMediaInfo) AbstractC12100Xa.A0V(list)) == null) {
            return false;
        }
        return aIImagineMediaInfo.A03;
    }

    @NeverInline
    public static final boolean A05(Message message) {
        return (message == null || message.A0o == null) ? false : true;
    }

    @NeverInline
    public static final boolean A06(Message message) {
        ParticipantInfo participantInfo;
        if (A07(message)) {
            return ((message == null || (participantInfo = message.A0L) == null) ? null : participantInfo.A08) == C1CR.A08;
        }
        return false;
    }

    public static final boolean A07(Message message) {
        BotResponseMetadata botResponseMetadata;
        String str;
        return (message == null || (botResponseMetadata = message.A0o) == null || (str = botResponseMetadata.A0E) == null || AbstractC18130li.A0Q(str) || botResponseMetadata.A08 != C0RG.A00) ? false : true;
    }

    public static final boolean A08(Message message) {
        BotResponseMetadata botResponseMetadata;
        List list;
        AIImagineMediaInfo aIImagineMediaInfo;
        if (!A09(message) || (botResponseMetadata = message.A0o) == null || (list = botResponseMetadata.A0J) == null || (aIImagineMediaInfo = (AIImagineMediaInfo) AbstractC12100Xa.A0V(list)) == null) {
            return false;
        }
        return aIImagineMediaInfo.A04;
    }

    public static final boolean A09(Message message) {
        ImmutableList immutableList;
        if (!A07(message) || message == null || (immutableList = message.A10) == null) {
            return false;
        }
        if ((immutableList instanceof Collection) && immutableList.isEmpty()) {
            return false;
        }
        Iterator<E> it = immutableList.iterator();
        while (it.hasNext()) {
            if (((Attachment) it.next()).A04 == EnumC55002cn.IMAGE) {
                return true;
            }
        }
        return false;
    }

    public static final boolean A0A(Message message) {
        BotResponseMetadata botResponseMetadata = message.A0o;
        return botResponseMetadata != null && A07(message) && botResponseMetadata.A00 == EnumC142706lu.MEMU;
    }

    public static final boolean A0B(Message message) {
        BotResponseMetadata botResponseMetadata;
        return (message == null || (botResponseMetadata = message.A0o) == null || botResponseMetadata.A08 != C0RG.A01) ? false : true;
    }
}
