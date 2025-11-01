package p000X;

import android.os.Bundle;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.fbservice.ops.BlueServiceOperationFactory;
import com.facebook.fbservice.service.OperationResult;
import com.facebook.stickers.model.StickerPack;
import com.facebook.stickers.service.models.FetchStickerPacksParams;
import com.facebook.stickers.service.models.FetchStickerPacksResult;
import com.google.common.base.Function;
import com.google.common.base.Optional;
import com.google.common.collect.ImmutableCollection;
import com.google.common.collect.ImmutableList;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.ArrayList;

/* renamed from: X.6uT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C147576uT implements InterfaceC146526si {
    public static final CallerContext A04 = CallerContext.A0B("BSOStickerPackSupplier");
    public final FbUserSession A00;
    public final BlueServiceOperationFactory A01;
    public final EnumC147146tj A02;
    public final C147586uU A03;

    /* JADX WARN: Type inference failed for: r0v2, types: [X.6uU] */
    public C147576uT(FbUserSession fbUserSession, BlueServiceOperationFactory blueServiceOperationFactory, final EnumC147146tj enumC147146tj) {
        C24750yX.A0G(blueServiceOperationFactory, 1);
        C24750yX.A0G(fbUserSession, 3);
        this.A01 = blueServiceOperationFactory;
        this.A02 = enumC147146tj;
        this.A00 = fbUserSession;
        this.A03 = new Function(enumC147146tj) { // from class: X.6uU
            public final EnumC147146tj A00;

            {
                this.A00 = enumC147146tj;
            }

            @Override // com.google.common.base.Function
            public /* bridge */ /* synthetic */ Object apply(Object obj) {
                OperationResult operationResult = (OperationResult) obj;
                C24750yX.A0G(operationResult, 0);
                FetchStickerPacksResult fetchStickerPacksResult = (FetchStickerPacksResult) operationResult.A09();
                ImmutableList.Builder builderA0x = AbstractC93734aB.A0x();
                ArrayList arrayListA0t = AnonymousClass001.A0t();
                if (fetchStickerPacksResult != null) {
                    Optional optional = fetchStickerPacksResult.A01;
                    if (optional.isPresent()) {
                        C4GG c4ggA0e = C18N.A0e((ImmutableCollection) optional.get());
                        while (c4ggA0e.hasNext()) {
                            StickerPack stickerPack = (StickerPack) c4ggA0e.next();
                            arrayListA0t.add(stickerPack.A0B);
                            if (stickerPack.A06.A01(this.A00)) {
                                builderA0x.add((Object) stickerPack);
                            }
                        }
                    }
                }
                return C1C4.A01(builderA0x);
            }
        };
    }

    @Override // p000X.InterfaceC146526si
    public ListenableFuture AWD(Bundle bundle) {
        Bundle bundleA0G = C18N.A0G();
        bundleA0G.putParcelable("fetchStickerPacksParams", new FetchStickerPacksParams(EnumC28211Dd.A04, EnumC142416lP.A03, C0RG.A0C, C7V2.A00(this.A02)));
        BlueServiceOperationFactory blueServiceOperationFactory = this.A01;
        C1EZ c1ezA00 = C1ER.A00(C1EO.A00(bundleA0G, this.A00, A04, blueServiceOperationFactory, "fetch_sticker_packs", -363914212), true);
        C24750yX.A0C(c1ezA00);
        return C2AA.A01(this.A03, c1ezA00);
    }
}
