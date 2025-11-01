package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.inject.FbInjector;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.p116ui.media.attachments.model.MediaResource;
import com.google.common.collect.ImmutableList;
import java.util.Map;
import org.apache.http.NameValuePair;
import org.apache.http.message.BasicNameValuePair;

/* renamed from: X.P6m */
/* loaded from: classes10.dex */
public final class C51855P6m extends RCE {
    public C34431GRk A00;
    public H9G A01;
    public MediaResource A02;
    public String A03;

    public static void A00(FbUserSession fbUserSession, C51855P6m c51855P6m, Map map) {
        ImmutableList.Builder builder = ImmutableList.builder();
        builder.add((Object) new BasicNameValuePair("attempt_id", c51855P6m.A03));
        C34431GRk c34431GRk = c51855P6m.A00;
        MediaResource mediaResource = c51855P6m.A02;
        c34431GRk.A07(mediaResource, builder);
        boolean zA0p = ThreadKey.A0p(mediaResource.A0K);
        H9G h9g = c51855P6m.A01;
        boolean z = h9g.mSendMessageByServer;
        String str = h9g.mAttachmentCaption;
        if (zA0p) {
            c34431GRk.A05(fbUserSession, mediaResource, builder, str, z);
        } else {
            c34431GRk.A06(fbUserSession, mediaResource, builder, str, z);
        }
        c34431GRk.A08(mediaResource, builder);
        C34431GRk.A02(mediaResource, builder);
        C4GG it = builder.build().iterator();
        while (it.hasNext()) {
            NameValuePair nameValuePair = (NameValuePair) it.next();
            map.put(nameValuePair.getName(), nameValuePair.getValue());
        }
    }

    @Override // p000X.RCE, p000X.InterfaceC55942Rst
    public Map AmG(C52402Pmi c52402Pmi) {
        Map mapAmG = super.AmG(c52402Pmi);
        A00(AbstractC93754aD.A0N(FbInjector.A00()), this, mapAmG);
        return mapAmG;
    }

    @Override // p000X.RCE, p000X.InterfaceC55942Rst
    public Map B8y(C53928Qj7 c53928Qj7, C52402Pmi c52402Pmi, C53769Qah c53769Qah) {
        Map mapB8y = super.B8y(c53928Qj7, c52402Pmi, c53769Qah);
        A00(AbstractC93754aD.A0N(FbInjector.A00()), this, mapB8y);
        return mapB8y;
    }
}
