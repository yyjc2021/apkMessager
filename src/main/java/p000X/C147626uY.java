package p000X;

import android.os.Bundle;
import android.os.Parcelable;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.stickers.model.StickerPack;
import com.google.common.util.concurrent.ListenableFuture;
import com.google.common.util.concurrent.SettableFuture;

/* renamed from: X.6uY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C147626uY implements InterfaceC146526si {
    public final FbUserSession A00;
    public final C125375vG A01;

    public C147626uY(FbUserSession fbUserSession, C125375vG c125375vG) {
        C24750yX.A0G(fbUserSession, 1);
        C24750yX.A0G(c125375vG, 2);
        this.A00 = fbUserSession;
        this.A01 = c125375vG;
    }

    @Override // p000X.InterfaceC146526si
    public ListenableFuture AWD(Bundle bundle) {
        C24750yX.A0G(bundle, 0);
        Parcelable parcelable = bundle.getParcelable("extra_sticker_pack");
        if (parcelable == null) {
            throw AnonymousClass001.A0O();
        }
        SettableFuture settableFutureA0f = C18N.A0f();
        C125375vG c125375vG = this.A01;
        c125375vG.A00 = new C34691Gdj(settableFutureA0f, 3);
        c125375vG.A00(new C156977Xi(((StickerPack) parcelable).A08));
        return settableFutureA0f;
    }
}
