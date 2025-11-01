package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.montage.model.art.BaseItem;
import com.facebook.messaging.montage.model.art.EffectItem;
import com.google.common.collect.ImmutableCollection;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.LinkedHashMap;

/* renamed from: X.K4l, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C42357K4l implements C4G2 {
    public final /* synthetic */ FbUserSession A00;
    public final /* synthetic */ C92144Sn A01;

    public C42357K4l(FbUserSession fbUserSession, C92144Sn c92144Sn) {
        this.A01 = c92144Sn;
        this.A00 = fbUserSession;
    }

    @Override // p000X.C4G2
    public /* bridge */ /* synthetic */ void CCM(Object obj, Object obj2) {
        throw AnonymousClass001.A0U((Throwable) obj2);
    }

    @Override // p000X.C4G2
    public /* bridge */ /* synthetic */ void CCl(Object obj, Object obj2) {
        LinkedHashMap linkedHashMap;
        ImmutableCollection immutableCollection;
        C21065A0w c21065A0w = (C21065A0w) obj2;
        if (c21065A0w != null && (linkedHashMap = c21065A0w.A03) != null && !linkedHashMap.isEmpty() && (immutableCollection = (ImmutableCollection) AbstractC53412Zr.A07(linkedHashMap.values(), 0)) != null && !immutableCollection.isEmpty()) {
            C4GG it = immutableCollection.iterator();
            while (it.hasNext()) {
                BaseItem baseItem = (BaseItem) it.next();
                if (baseItem instanceof EffectItem) {
                    C92144Sn c92144Sn = this.A01;
                    IYt iYt = (IYt) C1C7.A04(this.A00, 114903);
                    iYt.A07(null, new ACO(c92144Sn, iYt, 0), (EffectItem) baseItem, false);
                    return;
                }
            }
        }
        throw new RuntimeException();
    }

    @Override // p000X.C4G2
    public /* bridge */ /* synthetic */ void CD3(ListenableFuture listenableFuture, Object obj) {
    }

    @Override // p000X.C4G2
    public /* bridge */ /* synthetic */ void CHR(Object obj, Object obj2) {
    }
}
