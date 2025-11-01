package p000X;

import android.content.Context;
import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.stickers.generatedstickers.search.GeneratedStickerSearchFragment;
import com.facebook.stickers.keyboardls.stickergrid.StickerGridView;
import com.facebook.stickers.model.Sticker;
import com.google.common.collect.ImmutableList;
import com.google.common.util.concurrent.SettableFuture;
import java.util.List;

/* loaded from: classes8.dex */
public final class KI4 implements HOY {
    public final /* synthetic */ GeneratedStickerSearchFragment A00;
    public final /* synthetic */ String A01;

    public KI4(GeneratedStickerSearchFragment generatedStickerSearchFragment, String str) {
        this.A00 = generatedStickerSearchFragment;
        this.A01 = str;
    }

    @Override // p000X.HOY
    public void CEo(Context context, View view, C0X0 c0x0, Sticker sticker, InterfaceC22548AnS interfaceC22548AnS) {
        C24750yX.A0G(sticker, 0);
        C18Q.A0J(1, context, view, c0x0, interfaceC22548AnS);
        GeneratedStickerSearchFragment generatedStickerSearchFragment = this.A00;
        StickerGridView stickerGridView = generatedStickerSearchFragment.A0B;
        if (stickerGridView == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        String str = sticker.A0D;
        int iA0U = stickerGridView.A0U(str);
        if (iA0U < 0) {
            return;
        }
        C41847JqS c41847JqS = (C41847JqS) C273418w.A0D(generatedStickerSearchFragment.A0T);
        if (generatedStickerSearchFragment.A01 != null) {
            ThreadKey threadKey = generatedStickerSearchFragment.A04;
            long j = iA0U;
            String str2 = generatedStickerSearchFragment.A0K;
            if (str2 == null) {
                C24750yX.A0O("promptSessionId");
                throw C0RU.createAndThrow();
            }
            String str3 = this.A01;
            String strA00 = ((C208809w7) C273418w.A0D(generatedStickerSearchFragment.A0R)).A00(sticker);
            Boolean boolValueOf = Boolean.valueOf(generatedStickerSearchFragment.A0M);
            C62112rg c62112rgA0A = C18O.A0A(C273418w.A03(c41847JqS.A00), AbstractC22351AkC.A00(645));
            if (c62112rgA0A.isSampled()) {
                AbstractC22363AkO.A1H(c62112rgA0A, str2, j);
                AbstractC22362AkN.A1H(c62112rgA0A, boolValueOf, str3, (threadKey == null || threadKey.A15()) ? 0L : threadKey.A0w());
                c62112rgA0A.A7f("item_id", str);
                C41847JqS.A01(c62112rgA0A, threadKey, sticker, strA00);
                c62112rgA0A.A0E("is_animated");
                c62112rgA0A.Beo();
            }
            StickerGridView stickerGridView2 = generatedStickerSearchFragment.A0B;
            if (stickerGridView2 == null) {
                throw AnonymousClass001.A0P("Required value was null.");
            }
            C37489Hrk c37489Hrk = stickerGridView2.A05;
            if (c37489Hrk == null) {
                throw AnonymousClass001.A0P("Required value was null.");
            }
            List list = ((AbstractC56454S8e) c37489Hrk).A00.A02;
            C24750yX.A0C(list);
            boolean z = false;
            if (iA0U < list.size() && ((C40884JWn) list.get(iA0U)).A00 != null) {
                z = true;
            }
            StickerGridView stickerGridView3 = generatedStickerSearchFragment.A0B;
            if (z) {
                if (stickerGridView3 == null) {
                    throw AnonymousClass001.A0P("Required value was null.");
                }
                stickerGridView3.A0f(null, iA0U);
                return;
            } else {
                if (stickerGridView3 == null) {
                    throw AnonymousClass001.A0P("Required value was null.");
                }
                stickerGridView3.A0Z(iA0U, true);
                C71T c71t = (C71T) C273418w.A0D(generatedStickerSearchFragment.A0S);
                FbUserSession fbUserSession = generatedStickerSearchFragment.A01;
                if (fbUserSession != null) {
                    SettableFuture settableFutureA04 = c71t.A04(fbUserSession, null, ImmutableList.m411of((Object) str), str3, null, null, true);
                    generatedStickerSearchFragment.A0G = settableFutureA04;
                    C273418w.A0J(generatedStickerSearchFragment.A0X, new KJI(generatedStickerSearchFragment, sticker, 16), settableFutureA04);
                    return;
                }
            }
        }
        C24750yX.A0O("fbUserSession");
        throw C0RU.createAndThrow();
    }
}
