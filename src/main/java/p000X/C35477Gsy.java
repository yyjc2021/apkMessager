package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.sharing.broadcastflow.intent.model.BroadcastFlowIntentModel;
import com.facebook.messaging.sharing.broadcastflow.intent.model.InviteLinkShareIntentModel;
import com.google.common.collect.ImmutableList;

/* renamed from: X.Gsy, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C35477Gsy implements HQH {
    public Context A00;
    public FbUserSession A01;
    public A6P A02;

    /* JADX INFO: Access modifiers changed from: private */
    @Override // p000X.HQH
    /* renamed from: A00, reason: merged with bridge method [inline-methods] */
    public ImmutableList AL8(ThreadKey threadKey, InviteLinkShareIntentModel inviteLinkShareIntentModel, String str) {
        boolean zA0V = C24750yX.A0V(threadKey, inviteLinkShareIntentModel);
        ImmutableList.Builder builder = ImmutableList.builder();
        String str2 = inviteLinkShareIntentModel.A03;
        if (str2 == null) {
            throw AnonymousClass001.A0O();
        }
        if (str == null) {
            str = "";
        }
        String strA0b = AbstractC10760Rg.A0b(str, str2, '\n');
        C24750yX.A0C(strA0b);
        int length = strA0b.length() - (zA0V ? 1 : 0);
        int i = 0;
        boolean z = false;
        while (i <= length) {
            int i2 = length;
            if (!z) {
                i2 = i;
            }
            boolean zA1K = AbstractC93764aE.A1K(strA0b, i2);
            if (z) {
                if (!zA1K) {
                    break;
                }
                length--;
            } else if (zA1K) {
                i++;
            } else {
                z = true;
            }
        }
        return AbstractC22358AkJ.A0r(builder, this.A02.A0J(this.A01, threadKey, AbstractC93754aD.A0o(length, i, strA0b)));
    }

    @Override // p000X.HQH
    public /* bridge */ /* synthetic */ ImmutableList AJU(ThreadKey threadKey, BroadcastFlowIntentModel broadcastFlowIntentModel, String str) {
        InviteLinkShareIntentModel inviteLinkShareIntentModel = (InviteLinkShareIntentModel) broadcastFlowIntentModel;
        C24750yX.A0I(threadKey, inviteLinkShareIntentModel);
        return AL8(threadKey, inviteLinkShareIntentModel, str);
    }

    @Override // p000X.HQH
    public Class BH7() {
        return InviteLinkShareIntentModel.class;
    }
}
