package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.sharing.broadcastflow.intent.model.BroadcastFlowIntentModel;
import com.facebook.messaging.sharing.broadcastflow.intent.model.GameShareIntentModel;
import com.facebook.quicksilver.common.sharing.GameAsyncShareExtras;
import com.facebook.quicksilver.common.sharing.GameShareExtras;
import com.google.common.base.Platform;
import com.google.common.collect.ImmutableList;
import java.lang.ref.WeakReference;
import java.util.HashMap;

/* renamed from: X.Gsv, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C35474Gsv implements HQH {
    public FbUserSession A00;
    public WeakReference A01;

    @Override // p000X.HQH
    public /* bridge */ /* synthetic */ ImmutableList AJU(ThreadKey threadKey, BroadcastFlowIntentModel broadcastFlowIntentModel, String str) {
        return C18N.A0c();
    }

    @Override // p000X.HQH
    public /* bridge */ /* synthetic */ ImmutableList AL8(ThreadKey threadKey, BroadcastFlowIntentModel broadcastFlowIntentModel, String str) {
        C5QF c5qfA0L;
        ImmutableList immutableListM411of;
        GameShareIntentModel gameShareIntentModel = (GameShareIntentModel) broadcastFlowIntentModel;
        C24750yX.A0I(threadKey, gameShareIntentModel);
        Context context = (Context) this.A01.get();
        if (context == null) {
            immutableListM411of = ImmutableList.m410of();
        } else {
            A6P a6p = (A6P) C28231Dh.A01(context, 69572);
            FbUserSession fbUserSession = this.A00;
            GameShareExtras gameShareExtras = gameShareIntentModel.A01;
            String strA0z = ECI.A0z(a6p);
            if (gameShareExtras.A00() == C0RG.A0C) {
                c5qfA0L = ECH.A0L(fbUserSession, threadKey, a6p, strA0z);
                c5qfA0L.A02(a6p.A06.A00(gameShareExtras));
            } else {
                GameAsyncShareExtras gameAsyncShareExtras = (GameAsyncShareExtras) gameShareExtras;
                String str2 = gameAsyncShareExtras.A03;
                String str3 = gameAsyncShareExtras.A05;
                HashMap mapA0w = AnonymousClass001.A0w();
                mapA0w.put("message_extensible_data_key_image_path", str2);
                if (!Platform.stringIsNullOrEmpty(str3)) {
                    mapA0w.put("message_extensible_data_key_optional_data", str3);
                }
                c5qfA0L = ECH.A0L(fbUserSession, threadKey, a6p, strA0z);
                c5qfA0L.A02(a6p.A06.A00(gameShareExtras));
                c5qfA0L.A0K(mapA0w);
                c5qfA0L.A1v = "message_source";
            }
            immutableListM411of = ImmutableList.m411of((Object) AbstractC93734aB.A0g(c5qfA0L));
        }
        C24750yX.A0C(immutableListM411of);
        return immutableListM411of;
    }

    @Override // p000X.HQH
    public Class BH7() {
        return GameShareIntentModel.class;
    }
}
