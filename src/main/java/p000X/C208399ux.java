package p000X;

import com.facebook.messaging.model.messages.Message;
import com.facebook.messaging.model.messages.ParticipantInfo;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.google.common.collect.ImmutableList;

/* renamed from: X.9ux */
/* loaded from: classes5.dex */
public final class C208399ux {
    /* JADX WARN: Removed duplicated region for block: B:52:0x006d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void A00(Message message, String str, String str2) {
        EnumC77263iL enumC77263iL;
        C62112rg c62112rgA0A = C18O.A0A(AbstractC93754aD.A0K(), C18M.A00(1356));
        if (c62112rgA0A.isSampled()) {
            ImmutableList immutableList = C2A7.A06;
            boolean zA1W = C18O.A1W(message.A04(), C2A9.A0S);
            String str3 = null;
            ParticipantInfo participantInfo = message.A0L;
            if (zA1W) {
                if (participantInfo != null) {
                    str3 = participantInfo.A0K;
                }
            } else if (participantInfo != null) {
                str3 = participantInfo.A0G.f3830id;
            }
            String str4 = message.A1f;
            ThreadKey threadKey = message.A0V;
            if (str3 == null || str4 == null || threadKey == null) {
                return;
            }
            C193379Ao c193379Ao = new C193379Ao();
            c193379Ao.A01(C83W.CLICK, "category");
            C193389Ap c193389Ap = new C193389Ap();
            c193389Ap.A01(EnumC125845w6.A0A, "type");
            C193409Ar c193409Ar = new C193409Ar();
            c193409Ar.A07("id", C18O.A0g(threadKey));
            c193409Ar.A07("key", threadKey.A0z());
            C2M9 c2m9 = threadKey.A06;
            if (c2m9 != null) {
                switch (c2m9.ordinal()) {
                    case 0:
                        enumC77263iL = EnumC77263iL.A0G;
                        break;
                    case 1:
                        enumC77263iL = EnumC77263iL.A0C;
                        break;
                    case 3:
                        enumC77263iL = EnumC77263iL.A0K;
                        break;
                    case 7:
                        enumC77263iL = EnumC77263iL.A0J;
                        break;
                    case 8:
                        enumC77263iL = EnumC77263iL.A0F;
                        break;
                    case 18:
                        enumC77263iL = EnumC77263iL.A0A;
                        break;
                    case 19:
                        enumC77263iL = EnumC77263iL.A09;
                        break;
                    case 23:
                        enumC77263iL = EnumC77263iL.A0E;
                        break;
                    default:
                        enumC77263iL = EnumC77263iL.A0L;
                        break;
                }
            }
            c193409Ar.A01(enumC77263iL, "type");
            C193399Aq c193399Aq = new C193399Aq();
            c193399Aq.A07("id", str4);
            c193399Aq.A06("sender_id", C18O.A0c(str3));
            c193399Aq.A04("sent_time", Double.valueOf(message.A05));
            AbstractC165637oT.A18(c193379Ao, c193389Ap, c193409Ar, c193399Aq, c62112rgA0A);
            c62112rgA0A.A7f("cta_type", str);
            if (str2 == null) {
                str2 = "";
            }
            c62112rgA0A.A7f("extra", str2);
            c62112rgA0A.Beo();
        }
    }
}
