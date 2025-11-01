package p000X;

import com.facebook.fbservice.service.OperationResult;
import com.facebook.stickers.model.Sticker;
import com.facebook.stickers.service.models.FetchRecentStickersResult;
import com.google.common.base.Function;
import com.google.common.collect.ImmutableList;

/* loaded from: classes9.dex */
public final class O43 implements Function {
    public EnumC147146tj A00;

    @Override // com.google.common.base.Function
    public /* bridge */ /* synthetic */ Object apply(Object obj) {
        ImmutableList immutableListBuild;
        OperationResult operationResult = (OperationResult) obj;
        if (operationResult == null) {
            immutableListBuild = ImmutableList.m410of();
        } else {
            ImmutableList.Builder builderA0x = AbstractC93734aB.A0x();
            C4GG c4ggA0e = C18N.A0e(((FetchRecentStickersResult) operationResult.A09()).A00);
            while (c4ggA0e.hasNext()) {
                Sticker sticker = (Sticker) c4ggA0e.next();
                if (sticker.A0C.A01(this.A00)) {
                    builderA0x.add((Object) sticker);
                }
            }
            immutableListBuild = builderA0x.build();
        }
        C24750yX.A0C(immutableListBuild);
        return immutableListBuild;
    }
}
