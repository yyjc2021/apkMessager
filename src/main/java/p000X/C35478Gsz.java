package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.attribution.ContentAppAttribution;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.sharing.broadcastflow.intent.model.BroadcastFlowIntentModel;
import com.facebook.messaging.sharing.broadcastflow.intent.model.MediaShareIntentModel;
import com.google.common.collect.ImmutableList;
import java.util.Collection;

/* renamed from: X.Gsz, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C35478Gsz implements HQH {
    public FbUserSession A00;
    public C273418w A01;
    public C34349GJi A02;

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:12:0x0038  */
    @Override // p000X.HQH
    /* renamed from: A00, reason: merged with bridge method [inline-methods] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public ImmutableList AL8(ThreadKey threadKey, MediaShareIntentModel mediaShareIntentModel, String str) {
        String str2;
        C24750yX.A0I(threadKey, mediaShareIntentModel);
        ImmutableList.Builder builder = ImmutableList.builder();
        ImmutableList immutableList = mediaShareIntentModel.A03;
        if (immutableList != null && !immutableList.isEmpty()) {
            ImmutableList immutableListA00 = this.A02.A00(immutableList, threadKey.A1Q());
            ContentAppAttribution contentAppAttribution = mediaShareIntentModel.A00;
            int size = immutableListA00.size();
            for (int i = 0; i < size; i++) {
                FbUserSession fbUserSession = this.A00;
                ImmutableList immutableListA0d = C18N.A0d((Collection) immutableListA00.get(i));
                if (i == 0) {
                    str2 = str;
                    if (str == null) {
                        str2 = "";
                    }
                }
                builder.add((Object) ((A6P) C273418w.A0D(this.A01)).A0D(fbUserSession, contentAppAttribution, threadKey, str2, immutableListA0d));
            }
        }
        return C1C4.A01(builder);
    }

    @Override // p000X.HQH
    public /* bridge */ /* synthetic */ ImmutableList AJU(ThreadKey threadKey, BroadcastFlowIntentModel broadcastFlowIntentModel, String str) {
        MediaShareIntentModel mediaShareIntentModel = (MediaShareIntentModel) broadcastFlowIntentModel;
        C24750yX.A0I(threadKey, mediaShareIntentModel);
        return AL8(threadKey, mediaShareIntentModel, str);
    }

    @Override // p000X.HQH
    public Class BH7() {
        return MediaShareIntentModel.class;
    }
}
