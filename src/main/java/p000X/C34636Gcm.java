package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.common.callercontext.CallerContextable;
import com.facebook.messaging.model.messages.Message;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.montage.logging.MontagePostReliabilityLogging;
import com.facebook.messaging.montage.model.montagemetadata.MontageMetadata;
import com.mapbox.mapboxsdk.style.layers.Property;
import java.util.HashMap;

/* renamed from: X.Gcm */
/* loaded from: classes7.dex */
public final class C34636Gcm implements CallerContextable {
    public static final String __redex_internal_original_name = "NewMontageMessageListener";
    public FbUserSession A00;
    public C273418w A01;
    public C273418w A02;
    public C273418w A03;
    public C273418w A04;
    public C273418w A05;

    public final void A00(C32423FJq c32423FJq) {
        String strA0C;
        MontageMetadata montageMetadata;
        String str;
        C24750yX.A0G(c32423FJq, 0);
        GB5 gb5 = (GB5) C273418w.A0D(this.A03);
        try {
            C32421FJo c32421FJoA0C = c32423FJq.A0C();
            if (c32421FJoA0C == null || (strA0C = c32421FJoA0C.A0C()) == null) {
                return;
            }
            Message messageA0I = gb5.A04.A0I(gb5.A00, ThreadKey.A0E(Long.parseLong(strA0C)), c32423FJq);
            C1NF c1nf = (C1NF) AbstractC187008qz.A00();
            C1OD c1od = C1OD.A02;
            C62112rg c62112rgA00 = C1NF.A00(c1nf, c1od, "messenger_stories_client_delivery");
            if (c62112rgA00.isSampled() && (montageMetadata = messageA0I.A0X) != null && montageMetadata.A0U && (str = messageA0I.A1f) != null) {
                try {
                    c62112rgA00.A6X("story_card_id", C18O.A0c(str));
                    c62112rgA00.Beo();
                } catch (NumberFormatException e) {
                    C273418w.A06(this.A01).softReport("MessengerMontageReceiveNewStory", AbstractC10760Rg.A0Z("Received story card id is not a number. Id: ", str), e.fillInStackTrace());
                }
            }
            GSn gSn = (GSn) C273418w.A0D(this.A04);
            if (GSn.A06(messageA0I, gSn)) {
                HashMap map = gSn.A04;
                MontagePostReliabilityLogging montagePostReliabilityLogging = (MontagePostReliabilityLogging) map.get(GSn.A02(messageA0I));
                map.remove(GSn.A02(messageA0I));
                C62112rg c62112rgA0K = AbstractC93734aB.A0K(c1od, AbstractC187008qz.A00(), "composer_post_server_content_rendered");
                if (c62112rgA0K.isSampled() && montagePostReliabilityLogging != null) {
                    c62112rgA0K.A7f("destination", "story");
                    c62112rgA0K.A7f("pigeon_reserved_keyword_module", "composer");
                    c62112rgA0K.A7f(C18M.A00(15), montagePostReliabilityLogging.A08);
                    c62112rgA0K.Beo();
                }
            }
            C123085qr c123085qr = (C123085qr) C273418w.A0D(this.A02);
            CallerContext callerContextA06 = CallerContext.A06(C34636Gcm.class);
            Integer num = C0RG.A0C;
            C2N6.A07(callerContextA06, "callerContext");
            C2N6.A07(num, Property.SYMBOL_Z_ORDER_SOURCE);
            C123085qr.A04(this.A00, callerContextA06, c123085qr, messageA0I, num, true, false);
            String str2 = messageA0I.A1f;
            if (str2 != null) {
                ((C34161G9y) C273418w.A0D(this.A05)).A00(str2);
            }
        } catch (Exception e2) {
            C273418w.A06(gb5.A01).softReport(GB5.A06, e2.getMessage(), e2);
        }
    }
}
