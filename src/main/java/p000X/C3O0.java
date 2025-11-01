package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.analytics.perf.efficiency.connectiontimeline.MessagingConnectionTimelineLogger;
import com.facebookpay.offsite.models.message.OffsiteInitAvailabilityRequestKt;
import java.io.File;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.Iterator;
import org.json.JSONObject;

/* renamed from: X.3O0 */
/* loaded from: classes2.dex */
public final class C3O0 implements InterfaceC876346d {
    @Override // p000X.InterfaceC876346d
    public MMV getExtraFileFromWorkerThread(FbUserSession fbUserSession, File file) throws IOException {
        C1T9 c1t9;
        boolean zA0V = C24750yX.A0V(fbUserSession, file);
        if (!C18N.A1X(C1CO.A08(), 36310581238891159L)) {
            return new LVO("Feature gated - connection_timeline_enabled disabled");
        }
        PrintWriter printWriter = new PrintWriter(file);
        try {
            JSONObject jSONObjectA15 = AnonymousClass001.A15();
            MessagingConnectionTimelineLogger messagingConnectionTimelineLogger = (MessagingConnectionTimelineLogger) C272118f.A01(67798);
            int i = 0;
            Integer[] numArr = {Integer.valueOf(zA0V ? 1 : 0), 2, 3, 4};
            do {
                int iIntValue = numArr[i].intValue();
                JSONObject jSONObjectA152 = AnonymousClass001.A15();
                if (iIntValue == zA0V) {
                    c1t9 = messagingConnectionTimelineLogger.A09;
                } else if (iIntValue == 2) {
                    c1t9 = messagingConnectionTimelineLogger.A06;
                } else if (iIntValue == 3) {
                    c1t9 = messagingConnectionTimelineLogger.A07;
                } else if (iIntValue != 4) {
                    C18960nH.A0E("MessagingConnectionTimelineLogger", "Unknown network type");
                    c1t9 = new C1T9();
                    c1t9.A00 = 4;
                    c1t9.A04 = null;
                    c1t9.A01 = 0L;
                    c1t9.A03 = 0L;
                    c1t9.A02 = 0L;
                } else {
                    c1t9 = messagingConnectionTimelineLogger.A08;
                }
                jSONObjectA152.put("currentStatus", C8BH.A00(c1t9.A00));
                jSONObjectA152.put("lastConnectedTime", C8BH.A01(c1t9.A01));
                jSONObjectA152.put("lastDisconnectedTime", C8BH.A01(c1t9.A03));
                jSONObjectA152.put("lastConnectionAttempt", C8BH.A01(c1t9.A02));
                jSONObjectA15.put(iIntValue != zA0V ? iIntValue != 2 ? iIntValue != 3 ? iIntValue != 4 ? OffsiteInitAvailabilityRequestKt.DEFAULT_PARTNER_ID : "MOBILE" : "DGW" : "CHATD" : "MQTT", jSONObjectA152);
                i++;
            } while (i < 4);
            JSONObject jSONObjectA153 = AnonymousClass001.A15();
            ArrayList arrayListA0t = AnonymousClass001.A0t();
            arrayListA0t.addAll(messagingConnectionTimelineLogger.A02);
            Iterator itA0z = C18N.A0z(arrayListA0t);
            int i2 = 1;
            while (itA0z.hasNext()) {
                jSONObjectA153.put(String.valueOf(i2), ((C1Ur) C18N.A0o(itA0z)).toString());
                i2++;
            }
            jSONObjectA15.put("connection_timeline", jSONObjectA153);
            JSONObject jSONObjectA154 = AnonymousClass001.A15();
            ArrayList arrayListA0t2 = AnonymousClass001.A0t();
            arrayListA0t2.addAll(messagingConnectionTimelineLogger.A03);
            Iterator itA0z2 = C18N.A0z(arrayListA0t2);
            int i3 = 1;
            while (itA0z2.hasNext()) {
                jSONObjectA154.put(String.valueOf(i3), ((C671932m) C18N.A0o(itA0z2)).toString());
                i3++;
            }
            jSONObjectA15.put("network_timeline", jSONObjectA154);
            printWriter.println(jSONObjectA15.toString());
            printWriter.close();
            return LVP.A00;
        } finally {
        }
    }

    @Override // p000X.InterfaceC876346d
    public String getFilename() {
        return "connection_timeline.txt";
    }

    @Override // p000X.InterfaceC876346d
    public boolean getShouldSendSynchronously__DO_NOT_USE_OR_YOU_WILL_GET_FIRED() {
        C1BN.A0A();
        return !C18N.A1X(C1CO.A08(), 2342153590448063104L);
    }

    @Override // p000X.InterfaceC876346d
    public String getTag() {
        return "BugReportConnectionTimeline";
    }

    @Override // p000X.InterfaceC876346d
    public boolean isMemoryIntensive() {
        return false;
    }

    @Override // p000X.InterfaceC876346d
    public boolean isUserIdentifiable() {
        return false;
    }

    @Override // p000X.InterfaceC876346d
    public void prepareDataForWriting(FbUserSession fbUserSession) {
    }
}
