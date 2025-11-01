package p000X;

import com.facebook.fbservice.service.OperationResult;
import com.facebook.stickers.service.models.FetchStickerTagsResult;
import com.google.common.base.Function;
import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableList;
import java.util.Map;
import redex.C$StoreFenceHelper;

/* renamed from: X.OiQ */
/* loaded from: classes10.dex */
public final class C51006OiQ implements Function {

    /* renamed from: $t */
    public final int f3074$t;
    public final Object A00;

    public C51006OiQ(Object obj, int i) {
        this.f3074$t = i;
        this.A00 = obj;
    }

    @Override // com.google.common.base.Function
    public final Object apply(Object obj) {
        switch (this.f3074$t) {
            case 0:
                return this.A00;
            case 1:
                FetchStickerTagsResult fetchStickerTagsResult = (FetchStickerTagsResult) ((OperationResult) obj).A09();
                ImmutableList immutableList = fetchStickerTagsResult.A00;
                String str = fetchStickerTagsResult.A01;
                C52458Pni c52458Pni = new C52458Pni();
                c52458Pni.A00 = immutableList;
                c52458Pni.A01 = str;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return c52458Pni;
            default:
                final Map.Entry entry = (Map.Entry) obj;
                final InterfaceC163327kG interfaceC163327kG = (InterfaceC163327kG) this.A00;
                Preconditions.checkNotNull(interfaceC163327kG);
                Preconditions.checkNotNull(entry);
                return new AbstractC882449f() { // from class: X.63g
                    @Override // p000X.AbstractC882449f, java.util.Map.Entry
                    public Object getKey() {
                        return entry.getKey();
                    }

                    @Override // p000X.AbstractC882449f, java.util.Map.Entry
                    public Object getValue() {
                        InterfaceC163327kG interfaceC163327kG2 = interfaceC163327kG;
                        Map.Entry entry2 = entry;
                        return interfaceC163327kG2.DFl(entry2.getKey(), entry2.getValue());
                    }
                };
        }
    }
}
