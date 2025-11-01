package p000X;

import com.facebook.common.callercontext.CallerContext;
import com.facebook.fbservice.service.OperationResult;
import com.facebook.graphservice.tree.TreeJNI;
import com.facebook.stickers.service.models.StickerSearchResult;
import com.google.common.base.Function;
import com.google.common.collect.ImmutableList;
import redex.C$StoreFenceHelper;

/* renamed from: X.KIx */
/* loaded from: classes8.dex */
public final class C42725KIx implements Function {

    /* renamed from: $t */
    public final int f2435$t;

    public C42725KIx(int i) {
        this.f2435$t = i;
    }

    @Override // com.google.common.base.Function
    public final Object apply(Object obj) {
        switch (this.f2435$t) {
            case 0:
            case 2:
            case 6:
                return C18N.A0K((C58462jc) obj, 869797367, -538753547);
            case 1:
                return Boolean.valueOf(((TreeJNI) obj).getBooleanValue(-1600906823));
            case 3:
            case 5:
            case 7:
                return ((HT4) obj).A0L(-227250431, C58462jc.class, 635826327);
            case 4:
                return ((HT4) obj).A0t(1017967493);
            case 8:
                return ((HT4) obj).A0t(-684896309);
            case 9:
                return ((HT4) obj).A0L(-753206271, C58462jc.class, 65898594);
            case 10:
                return ((HT4) obj).A0h(EnumC39971Ixs.UNSET_OR_UNRECOGNIZED_ENUM_VALUE, -1033462314);
            case 11:
                OperationResult operationResult = (OperationResult) obj;
                CallerContext callerContext = C37834HyT.A03;
                ImmutableList immutableListM410of = operationResult == null ? ImmutableList.m410of() : ((StickerSearchResult) operationResult.A09()).A00;
                J2N j2n = new J2N();
                j2n.A00 = immutableListM410of;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return j2n;
            case 12:
                return Integer.valueOf(((JS4) obj).A00);
            default:
                return null;
        }
    }
}
