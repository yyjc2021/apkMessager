package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.util.TriState;
import com.facebook.inject.FbInjector;
import com.facebook.messaging.model.attachment.Attachment;
import com.facebook.messaging.model.messages.MessagesCollection;
import com.facebook.messaging.model.send.SendError;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.MontageThreadPreview;
import com.facebook.messaging.model.threads.ThreadCustomization;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.p116ui.media.attachments.model.MediaResource;
import com.facebook.secure.strictmodedi.StrictModeDI;
import com.google.common.collect.ImmutableList;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes7.dex */
public final class GQ7 {
    public final C0M4 A00 = ECF.A0U(FbInjector.A00(), 68048);

    public static ArrayList A00(FbUserSession fbUserSession, GQ7 gq7, Collection collection) {
        ArrayList arrayListA0u = AnonymousClass001.A0u(collection.size());
        C36611i3 c36611i3A0I = ECH.A0I(fbUserSession);
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            ThreadSummary threadSummaryA0M = C18N.A0M(it);
            arrayListA0u.add(new G20(gq7, c36611i3A0I.A04(threadSummaryA0M.A0i), threadSummaryA0M));
        }
        return arrayListA0u;
    }

    public static JSONObject A01(Collection collection) throws JSONException {
        String str;
        JSONObject jSONObjectA15 = AnonymousClass001.A15();
        Iterator it = collection.iterator();
        int i = 0;
        while (it.hasNext()) {
            G20 g20 = (G20) it.next();
            ThreadSummary threadSummary = g20.A01;
            JSONObject jSONObjectA152 = AnonymousClass001.A15();
            ThreadKey threadKey = threadSummary.A0i;
            jSONObjectA152.put("thread_key", threadKey.toString());
            jSONObjectA152.put("timestampMs", threadSummary.A0N);
            jSONObjectA152.put("sequenceId", threadSummary.A0L);
            String str2 = threadSummary.A21;
            jSONObjectA152.put("snippet length", str2 == null ? -1 : str2.length());
            String str3 = threadSummary.A1i;
            jSONObjectA152.put("adminSnippet length", str3 != null ? str3.length() : -1);
            jSONObjectA152.put("lastReadWatermarkTimestampMs", threadSummary.A0C);
            jSONObjectA152.put(AbstractC93724aA.A00(383), threadSummary.A0A);
            jSONObjectA152.put("lastSnippetUpdateTimestampMs", threadSummary.A0D);
            jSONObjectA152.put("isUnread", C2P5.A0H(threadSummary));
            jSONObjectA152.put("canReplyTo", threadSummary.A29);
            jSONObjectA152.put("isSubscribed", threadSummary.A2W);
            jSONObjectA152.put("isInitialFetchComplete", threadSummary.A2O);
            jSONObjectA152.put("rawTimestamp", threadSummary.A0I);
            MontageThreadPreview montageThreadPreview = threadSummary.A0m;
            if (montageThreadPreview == null) {
                str = "n/a";
            } else {
                C5QF c5qf = new C5QF();
                c5qf.A0D(montageThreadPreview.A06);
                C2A9 c2a9 = montageThreadPreview.A02;
                c5qf.A05(c2a9);
                c5qf.A0V = threadKey;
                c5qf.A1w = montageThreadPreview.A07;
                C5QF.A00(c5qf, montageThreadPreview.A08);
                Attachment attachment = montageThreadPreview.A01;
                c5qf.A0F(attachment != null ? ImmutableList.m411of((Object) attachment) : ImmutableList.m410of());
                MediaResource mediaResource = montageThreadPreview.A05;
                c5qf.A0H(mediaResource != null ? ImmutableList.m411of((Object) mediaResource) : ImmutableList.m410of());
                c5qf.A0L = montageThreadPreview.A03;
                c5qf.A0X = montageThreadPreview.A04;
                c5qf.A05 = montageThreadPreview.A00;
                if (c2a9 == C2A9.A0A) {
                    c5qf.A07(new SendError(C5QL.OTHER));
                }
                str = AbstractC93734aB.A0g(c5qf).A1f;
            }
            jSONObjectA152.put("montageThreadPreview", str);
            MessagesCollection messagesCollection = g20.A00;
            jSONObjectA152.put("hasPlayableMessages", messagesCollection == null ? TriState.UNSET : TriState.valueOf(((C6GH) g20.A02.A00.get()).A0J(messagesCollection.A01)));
            jSONObjectA152.put("hasUnreadPlayableMessages", messagesCollection == null ? TriState.UNSET : TriState.valueOf(((C6GH) g20.A02.A00.get()).A0K(messagesCollection.A01)));
            ImmutableList immutableList = threadSummary.A1B;
            jSONObjectA152.put(C18M.A00(1983), immutableList.isEmpty() ? "" : immutableList.get(0));
            jSONObjectA152.put(C18M.A00(1984), immutableList.size() >= 2 ? immutableList.get(1) : "");
            ThreadCustomization threadCustomizationBIp = threadSummary.BIp();
            jSONObjectA152.put(C18M.A00(1200), threadCustomizationBIp == null ? StrictModeDI.empty : threadCustomizationBIp.toString());
            jSONObjectA152.put("isPinned", threadSummary.A2X);
            jSONObjectA152.put("jobApplicationTime", threadSummary.A08);
            jSONObjectA15.put(Integer.toString(i), jSONObjectA152);
            i++;
        }
        return jSONObjectA15;
    }

    public JSONObject A02(FbUserSession fbUserSession, EnumC28011By enumC28011By) {
        ImmutableList immutableListA00 = C100914nU.A00((C100914nU) C1C7.A04(fbUserSession, 49389), enumC28011By, 100);
        ArrayList arrayListA0r = C18O.A0r(immutableListA00);
        C101054ni c101054niA0W = ECK.A0W(fbUserSession);
        Iterator<E> it = immutableListA00.iterator();
        while (it.hasNext()) {
            ThreadSummary threadSummaryA0M = C18N.A0M(it);
            arrayListA0r.add(new G20(this, c101054niA0W.A0G(threadSummaryA0M.A0i, 100).A03, threadSummaryA0M));
        }
        return A01(arrayListA0r);
    }
}
