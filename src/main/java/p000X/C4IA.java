package p000X;

import com.facebook.messaging.model.messages.Message;
import com.facebook.messaging.model.messages.MessageRepliedTo;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.secure.secrettypes.SecretString;
import com.facebook.secure.strictmodedi.StrictModeDI;
import com.google.common.collect.ImmutableList;

/* renamed from: X.4IA */
/* loaded from: classes3.dex */
public abstract class C4IA {
    /* JADX WARN: Removed duplicated region for block: B:43:0x001a  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0028  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0031  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0039  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x004b  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0056  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Message A00(Message message) {
        boolean z;
        C2A9 c2a9;
        InterfaceC22304AjR interfaceC22304AjR;
        String str;
        ImmutableList immutableListM410of;
        ImmutableList immutableListM410of2;
        C5QF c5qf = new C5QF(message);
        MessageRepliedTo messageRepliedTo = message.A0G;
        if (messageRepliedTo != null) {
            C2A9 c2a9A04 = message.A04();
            if (c2a9A04 == C2A9.A0M || c2a9A04 == C2A9.A0A) {
                z = true;
                c2a9 = messageRepliedTo.A03;
                if (c2a9 != null && !z) {
                    c5qf.A05(c2a9);
                }
                interfaceC22304AjR = messageRepliedTo.A02;
                if (interfaceC22304AjR != null) {
                    c5qf.A02(interfaceC22304AjR);
                }
                if (messageRepliedTo.A01()) {
                    c5qf.A06 = messageRepliedTo.A01;
                }
                str = messageRepliedTo.A0E;
                if (str == null) {
                    str = "";
                }
                c5qf.A0A(new SecretString(str));
                c5qf.A1w = messageRepliedTo.A0D;
                immutableListM410of = messageRepliedTo.A07;
                if (immutableListM410of == null) {
                    immutableListM410of = ImmutableList.m410of();
                }
                c5qf.A0F(immutableListM410of);
                immutableListM410of2 = messageRepliedTo.A08;
                if (immutableListM410of2 == null) {
                    immutableListM410of2 = ImmutableList.m410of();
                }
                c5qf.A0I(immutableListM410of2);
            } else {
                z = false;
                if (c2a9A04 == C2A9.A0V) {
                }
                c2a9 = messageRepliedTo.A03;
                if (c2a9 != null) {
                    c5qf.A05(c2a9);
                }
                interfaceC22304AjR = messageRepliedTo.A02;
                if (interfaceC22304AjR != null) {
                }
                if (messageRepliedTo.A01()) {
                }
                str = messageRepliedTo.A0E;
                if (str == null) {
                }
                c5qf.A0A(new SecretString(str));
                c5qf.A1w = messageRepliedTo.A0D;
                immutableListM410of = messageRepliedTo.A07;
                if (immutableListM410of == null) {
                }
                c5qf.A0F(immutableListM410of);
                immutableListM410of2 = messageRepliedTo.A08;
                if (immutableListM410of2 == null) {
                }
                c5qf.A0I(immutableListM410of2);
            }
        }
        return new Message(c5qf);
    }

    public static ImmutableList A01(Message message) {
        return !ThreadKey.A0v(message.A0V) ? message.A18 : message.A07().A02;
    }

    public static String A02(Message message) {
        if (message == null) {
            return StrictModeDI.empty;
        }
        StringBuilder sb = new StringBuilder();
        sb.append("{");
        sb.append(message.A1f);
        String str = message.A1q;
        if (!AbstractC29281Ij.A0A(str)) {
            sb.append(" (");
            sb.append(str);
            sb.append(")");
        }
        sb.append(" ");
        sb.append(message.A02());
        sb.append(" t: ");
        sb.append(message.A05);
        sb.append(" st: ");
        sb.append(message.A04);
        sb.append(" rm: ");
        sb.append(message.A03);
        sb.append(" na: ");
        sb.append(message.A2C);
        sb.append(" ua: ");
        sb.append(message.A26);
        sb.append("}");
        return sb.toString();
    }

    public static boolean A03(Message message) {
        return message.A06 != 0;
    }
}
