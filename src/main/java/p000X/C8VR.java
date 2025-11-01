package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.attachment.Attachment;
import com.facebook.messaging.model.messages.Message;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.xapp.messaging.reactions.model.Reaction;
import com.facebook.xapp.messaging.threadview.model.botresponse.BotResponseMetadata;
import com.google.common.collect.ImmutableList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* renamed from: X.8VR */
/* loaded from: classes5.dex */
public final class C8VR {
    public final C273418w A00;
    public final C273418w A01;
    public final FbUserSession A02;
    public final C82883ss A03;

    public C8VR(FbUserSession fbUserSession) {
        C24750yX.A0G(fbUserSession, 1);
        this.A02 = fbUserSession;
        this.A03 = (C82883ss) C272118f.A01(32873);
        this.A00 = C273318u.A00(69108);
        this.A01 = AbstractC29061Hl.A02(fbUserSession, 66588);
    }

    /* JADX WARN: Removed duplicated region for block: B:83:0x0020  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void A00(Message message, Boolean bool, Integer num, String str, String str2, String str3, String str4, String str5, Map map) {
        String str6;
        Map map2;
        C24750yX.A0G(message, 0);
        FbUserSession fbUserSession = this.A02;
        C62112rg c62112rgA00 = C1NF.A00((C1NF) AbstractC93754aD.A0K(), C1OD.A02, "message_action");
        if (!AbstractC182408iA.A05(message)) {
            map2 = map;
            if (C118395hd.A02(message)) {
                HashMap map3 = map != null ? new HashMap(new LinkedHashMap(map)) : AnonymousClass001.A0w();
                BotResponseMetadata botResponseMetadata = message.A0o;
                if (botResponseMetadata != null && (str6 = botResponseMetadata.A0E) != null) {
                    map3.put("bot_response_id", str6);
                }
                String strA03 = AbstractC182408iA.A03(message);
                if (strA03 != null) {
                    map3.put(AbstractC44809L6o.A00(2), strA03);
                }
                String strA02 = AbstractC182408iA.A02(message);
                map2 = map3;
                if (strA02 != null) {
                    map3.put(AbstractC36434HSp.A00(41), strA02);
                    map2 = map3;
                }
            }
        }
        boolean z = false;
        if (C2A7.A0Y(message)) {
            ((C120065lK) this.A00.A00.get()).A04(String.valueOf(message.A1f), false);
        }
        if (bool == null) {
            if (str4 != null) {
                List listAjH = ((InterfaceC22346Ak7) this.A01.A00.get()).AjH();
                if ((listAjH instanceof Collection) && listAjH.isEmpty()) {
                    z = true;
                    bool = Boolean.valueOf(z);
                } else {
                    Iterator it = listAjH.iterator();
                    while (it.hasNext()) {
                        if (C24750yX.areEqual(((Reaction) it.next()).A01, str4)) {
                            break;
                        }
                    }
                    z = true;
                    bool = Boolean.valueOf(z);
                }
            } else {
                bool = null;
            }
        }
        if (c62112rgA00.isSampled()) {
            if (str2 == null || str2.length() == 0) {
                str2 = "NULL";
            }
            c62112rgA00.A7f("action", str2);
            c62112rgA00.A7f("entry_point", String.valueOf(str));
            c62112rgA00.A7f("message_type", this.A03.A01(fbUserSession, message));
            ThreadKey threadKey = message.A0V;
            c62112rgA00.A7f("thread_type", ThreadKey.A0q(threadKey) ? "1v1" : "group");
            c62112rgA00.A7f("mid", message.A1f);
            if (str4 == null || str4.length() == 0) {
                str4 = "NULL";
            }
            c62112rgA00.A7f("reaction", str4);
            if (str3 == null || str3.length() == 0) {
                str3 = "NULL";
            }
            c62112rgA00.A7f("reaction_prior", str3);
            if (bool == null || !((MobileConfigUnsafeContext) C1CO.A03()).Ac4(72343402636650417L)) {
                bool = null;
            }
            c62112rgA00.A5N("has_custom_reaction", bool);
            c62112rgA00.A6X("threadid", threadKey != null ? Long.valueOf(threadKey.A0w()) : null);
            c62112rgA00.A7f("recipient_id", str5);
            c62112rgA00.A6X("groupsize", num != null ? Long.valueOf(num.intValue()) : null);
            c62112rgA00.A6Z("extra", map2);
            c62112rgA00.Beo();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:126:0x009b  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x00b9  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x00c3  */
    /* JADX WARN: Removed duplicated region for block: B:148:0x0119  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void A01(Message message, Integer num, String str, String str2, String str3, String str4, String str5) {
        C9ZW c9zw;
        String strA00;
        BotResponseMetadata botResponseMetadata;
        ImmutableList immutableList;
        A00(message, null, num, str, str2, str3, str4, str5, null);
        if (str2 != null) {
            if (!AbstractC182408iA.A09(message)) {
                if (!AbstractC182408iA.A07(message) || (immutableList = message.A10) == null) {
                    return;
                }
                if ((immutableList instanceof Collection) && immutableList.isEmpty()) {
                    return;
                }
                Iterator<E> it = immutableList.iterator();
                while (it.hasNext()) {
                    if (((Attachment) it.next()).A04 == EnumC55002cn.VIDEO) {
                    }
                }
                return;
            }
            if (!AbstractC182408iA.A05(message) && (((botResponseMetadata = message.A0o) == null || !AbstractC182408iA.A07(message) || botResponseMetadata.A00 != EnumC142706lu.IMAGINE) && !AbstractC182408iA.A0A(message))) {
                if (!AbstractC182408iA.A07(message)) {
                    return;
                }
                if ((botResponseMetadata != null ? botResponseMetadata.A00 : null) != EnumC142706lu.IMAGINE_RESTYLE) {
                    return;
                }
            }
            C62112rg c62112rgA0A = C18O.A0A(AbstractC93754aD.A0K(), AbstractC93724aA.A00(414));
            switch (str2.hashCode()) {
                case -1335458389:
                    if (str2.equals("delete")) {
                        c9zw = C9ZW.DELETE;
                        Long lA00 = AbstractC182408iA.A00(message);
                        String string = lA00 != null ? lA00.toString() : null;
                        if (c62112rgA0A.isSampled()) {
                            c62112rgA0A.A5q(c9zw, "event_type");
                            c62112rgA0A.A7f("thread_session_id", null);
                            c62112rgA0A.A7f("thread_type", ThreadKey.A0q(message.A0V) ? "1v1" : "group");
                            c62112rgA0A.A7f("message_id", message.A1f);
                            c62112rgA0A.A7u(AbstractC93724aA.A00(1078), null);
                            c62112rgA0A.A7f("media_id", string);
                            c62112rgA0A.A7f(AbstractC44809L6o.A00(29), str5);
                            c62112rgA0A.A7u("action_type", C24750yX.A07(CNN.LONG_PRESS_MENU));
                            BotResponseMetadata botResponseMetadata2 = message.A0o;
                            c62112rgA0A.A7f("response_id", botResponseMetadata2 != null ? botResponseMetadata2.A0E : null);
                            c62112rgA0A.Beo();
                            break;
                        }
                    }
                    break;
                case -677145915:
                    if (str2.equals("forward")) {
                        c9zw = C9ZW.FORWARED_MESSAGE;
                        Long lA002 = AbstractC182408iA.A00(message);
                        if (lA002 != null) {
                        }
                        if (c62112rgA0A.isSampled()) {
                        }
                    }
                    break;
                case 1403190297:
                    strA00 = AbstractC93724aA.A00(454);
                    if (!str2.equals(strA00)) {
                        c9zw = C9ZW.DOWNLOAD_TAP;
                        Long lA0022 = AbstractC182408iA.A00(message);
                        if (lA0022 != null) {
                        }
                        if (c62112rgA0A.isSampled()) {
                        }
                    }
                    break;
                case 1415079737:
                    strA00 = AbstractC93724aA.A00(455);
                    if (!str2.equals(strA00)) {
                    }
                    break;
            }
        }
    }
}
