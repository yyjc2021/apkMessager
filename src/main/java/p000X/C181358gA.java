package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.messages.GenericAdminMessageInfo;
import com.facebook.messaging.model.messages.Message;
import com.facebook.messaging.model.messages.ParticipantInfo;
import com.facebook.messaging.model.platformmetadata.types.persona.MessagePlatformPersona;
import com.google.common.base.Objects;
import com.google.common.collect.ImmutableList;
import java.util.List;

/* renamed from: X.8gA */
/* loaded from: classes5.dex */
public final class C181358gA {
    public final InterfaceC17960lN A00;
    public final C273418w A01;
    public final C273418w A02;
    public final C273418w A03;
    public final C181388gD A04;
    public final FbUserSession A05;

    public C181358gA(FbUserSession fbUserSession) {
        C24750yX.A0G(fbUserSession, 1);
        this.A05 = fbUserSession;
        this.A03 = C273518x.A00(16759);
        this.A02 = C273318u.A00(68352);
        this.A01 = C273518x.A00(67424);
        this.A00 = (InterfaceC17960lN) C272118f.A01(98315);
        this.A04 = new C181388gD((C181368gB) C1Y5.A00("com_facebook_messaging_threadview_plugins_interfaces_rowitemgrouping_RowItemGroupingInterfaceSpec", "All", new Object[]{fbUserSession}));
    }

    public static final boolean A00(Message message, Message message2, C181358gA c181358gA) {
        if (message2 == null || !C24750yX.areEqual(message.A1k, message2.A1k) || C2A7.A0I(message) || C2A7.A0I(message2)) {
            return false;
        }
        C0M4 c0m4 = c181358gA.A03.A00;
        if (((C2A7) c0m4.get()).A14(message) || ((C2A7) c0m4.get()).A14(message2) || C2A7.A0c(message) || C2A7.A0c(message2) || C2A7.A0X(message) || C2A7.A0X(message2)) {
            return false;
        }
        String strA0A = C2A7.A0A(message);
        if ("ADMIN".equals(strA0A) || "FULLBLEED".equals(strA0A)) {
            return false;
        }
        String strA0A2 = C2A7.A0A(message2);
        if ("ADMIN".equals(strA0A2) || "FULLBLEED".equals(strA0A2) || !C2A7.A0z(message, message2)) {
            return false;
        }
        String strA09 = C2A7.A09(message);
        String strA092 = C2A7.A09(message2);
        if (strA09 != null) {
            if (strA092 == null || !Objects.equal(strA09, strA092)) {
                return false;
            }
        } else if (strA092 != null) {
            return false;
        }
        if (Math.abs(C2A7.A00(message) - C2A7.A00(message2)) >= 60000) {
            return false;
        }
        Boolean bool = message.A1F;
        if (bool != null && bool.booleanValue()) {
            return false;
        }
        Boolean bool2 = message2.A1F;
        return bool2 == null || !bool2.booleanValue();
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x001f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final boolean A01(Message message, Message message2, boolean z) {
        GenericAdminMessageInfo genericAdminMessageInfo;
        C24750yX.A0G(message, 0);
        if (!z || !C2A7.A0I(message) || (genericAdminMessageInfo = message.A0D) == null) {
            ImmutableList immutableList = C2A7.A06;
            C2A9 c2a9A04 = message.A04();
            if (c2a9A04 != C2A9.A0G && c2a9A04 != C2A9.A0F) {
                if (!z && message2 != null) {
                    if (C2A7.A0I(message) && !C2A7.A0p(message)) {
                        return false;
                    }
                    if (Math.abs(C2A7.A00(message) - C2A7.A00(message2)) >= 600000 || !C24750yX.areEqual(message.A1k, message2.A1k)) {
                    }
                }
                return true;
            }
        } else if (!C18M.A00(276).equals(genericAdminMessageInfo.A09)) {
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:84:0x008b A[RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean A02(Message message, List list, boolean z) {
        C201399h5 c201399h5;
        C24750yX.A0G(list, 1);
        if (list.size() == 1) {
            C201399h5 c201399h52 = (C201399h5) list.get(0);
            MessagePlatformPersona messagePlatformPersona = null;
            if (c201399h52 != null && c201399h52.A00 != null) {
                C201399h5 c201399h53 = (C201399h5) list.get(0);
                ParticipantInfo participantInfo = c201399h53 != null ? c201399h53.A00 : null;
                C201399h5 c201399h54 = (C201399h5) list.get(0);
                if (c201399h54 != null && c201399h54.A01 != null && (c201399h5 = (C201399h5) list.get(0)) != null) {
                    messagePlatformPersona = c201399h5.A01;
                }
                if (!C181388gD.A00(C2TA.A02, message, null, null, null, this.A04, null, null) && !z && !C2A7.A0I(message)) {
                    ParticipantInfo participantInfo2 = message.A0L;
                    if (C24750yX.areEqual(participantInfo2 != null ? participantInfo2.A0G : null, participantInfo != null ? participantInfo.A0G : null)) {
                        String strA09 = C2A7.A09(message);
                        if (messagePlatformPersona != null) {
                            String str = messagePlatformPersona.A00;
                            if (strA09 != null) {
                                if (str != null && Objects.equal(strA09, str)) {
                                }
                            } else if (str != null) {
                                return false;
                            }
                            if (Math.abs(this.A00.now() - C2A7.A00(message)) >= 60000) {
                                return true;
                            }
                        } else if (Math.abs(this.A00.now() - C2A7.A00(message)) >= 60000) {
                        }
                    }
                }
            }
        }
        return false;
    }
}
