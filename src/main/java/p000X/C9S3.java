package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.messages.MessengerCallLogProperties;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.google.common.collect.ImmutableList;
import java.util.BitSet;
import redex.C$StoreFenceHelper;

/* renamed from: X.9S3 */
/* loaded from: classes5.dex */
public final class C9S3 extends C94B {
    public C1Ae A00;
    public C273418w A01;

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException
     */
    @Override // p000X.C94B
    public C1GB A04(FbUserSession fbUserSession, C41681s6 c41681s6, InterfaceC187048r6 interfaceC187048r6, InterfaceC22305AjS interfaceC22305AjS, C181488gO c181488gO, InterfaceC187018r0 interfaceC187018r0) throws NumberFormatException {
        MigColorScheme migColorSchemeA0o;
        boolean zA0Q = C24750yX.A0Q(0, fbUserSession, c181488gO);
        int iA0A = AbstractC165627oS.A0A(interfaceC22305AjS, c41681s6, 2);
        ImmutableList immutableListAZo = interfaceC22305AjS.AZo();
        C24750yX.A0C(immutableListAZo);
        C4GG c4ggA0e = C18N.A0e(immutableListAZo);
        long j = 0;
        String str = null;
        String str2 = null;
        String str3 = null;
        String str4 = null;
        String str5 = null;
        ImmutableList immutableListA02 = null;
        long j2 = 0;
        boolean z = false;
        while (c4ggA0e.hasNext()) {
            C194649Ge c194649Ge = (C194649Ge) c4ggA0e.next();
            String strA0t = c194649Ge.A0t(106079);
            C9EL c9elA0w = c194649Ge.A0w();
            String strA0k = c9elA0w != null ? c9elA0w.A0k() : null;
            if (strA0t != null && strA0k != null) {
                switch (strA0t.hashCode()) {
                    case -1793339819:
                        if (!strA0t.equals("call_duration")) {
                            break;
                        } else {
                            j2 = Long.parseLong(strA0k);
                            break;
                        }
                    case -1673285905:
                        if (!strA0t.equals("missed_call_participant_ids")) {
                            break;
                        } else {
                            immutableListA02 = MessengerCallLogProperties.A02(strA0k);
                            break;
                        }
                    case -1040977540:
                        if (!strA0t.equals("callee_id")) {
                            break;
                        } else {
                            str3 = strA0k;
                            break;
                        }
                    case -1040590257:
                        if (!strA0t.equals("caller_id")) {
                            break;
                        } else {
                            str2 = strA0k;
                            break;
                        }
                    case -758906838:
                        if (!strA0t.equals("server_info")) {
                            break;
                        } else {
                            str5 = strA0k;
                            break;
                        }
                    case 55126294:
                        if (!strA0t.equals("timestamp")) {
                            break;
                        } else {
                            j = Long.parseLong(strA0k);
                            break;
                        }
                    case 96891546:
                        if (!strA0t.equals("event")) {
                            break;
                        } else {
                            str = strA0k;
                            break;
                        }
                    case 112202875:
                        if (!strA0t.equals("video")) {
                            break;
                        } else {
                            z = Boolean.parseBoolean(strA0k);
                            break;
                        }
                    case 194625486:
                        if (!strA0t.equals("conference_name")) {
                            break;
                        } else {
                            str4 = strA0k;
                            break;
                        }
                }
            }
        }
        if (str == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        MessengerCallLogProperties messengerCallLogPropertiesA00 = MessengerCallLogProperties.A00(null, immutableListA02, null, str, str2, str3, str4, str5, j2, z);
        if (messengerCallLogPropertiesA00 == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        C199929cm c199929cm = new C199929cm();
        c199929cm.A01 = messengerCallLogPropertiesA00;
        c199929cm.A00 = j;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        C196759Ou c196759Ou = new C196759Ou();
        C195169Ip c195169Ip = new C195169Ip(c196759Ou, c41681s6, 0, 0);
        c195169Ip.A03 = new String[]{"colorScheme", "fbUserSession", "message", "properties", "storyAttachment"};
        BitSet bitSetA1D = AbstractC93734aB.A1D(5);
        c195169Ip.A02 = bitSetA1D;
        c195169Ip.A01 = c196759Ou;
        c195169Ip.A00 = c41681s6;
        bitSetA1D.clear();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c196759Ou.A00 = fbUserSession;
        bitSetA1D.set(zA0Q ? 1 : 0);
        if (interfaceC187048r6 == null || (migColorSchemeA0o = interfaceC187048r6.B0P()) == null) {
            migColorSchemeA0o = AbstractC165627oS.A0o(this.A01);
        }
        C196759Ou c196759Ou2 = c195169Ip.A01;
        c196759Ou2.A04 = migColorSchemeA0o;
        BitSet bitSet = c195169Ip.A02;
        bitSet.set(0);
        c196759Ou2.A01 = interfaceC22305AjS;
        bitSet.set(4);
        c196759Ou2.A03 = c199929cm;
        bitSet.set(iA0A);
        c196759Ou2.A02 = c181488gO.A03;
        bitSet.set(2);
        AbstractC88894Cm.A04(bitSet, c195169Ip.A03);
        c195169Ip.A0D();
        C196759Ou c196759Ou3 = c195169Ip.A01;
        C24750yX.A0C(c196759Ou3);
        return c196759Ou3;
    }
}
