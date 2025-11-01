package p000X;

import com.facebook.fbservice.service.OperationResult;
import com.google.common.base.Function;
import kotlin.jvm.functions.Function1;
import redex.C$StoreFenceHelper;

/* loaded from: classes9.dex */
public final class O45 implements Function {

    /* renamed from: $t */
    public final int f2986$t;
    public final Object A00;

    public O45(Object obj, int i) {
        this.f2986$t = i;
        this.A00 = obj;
    }

    /* JADX WARN: Removed duplicated region for block: B:49:0x0037  */
    @Override // com.google.common.base.Function
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ Object apply(Object obj) {
        int i;
        MSA msa;
        boolean z;
        HT4 ht4A0J;
        switch (this.f2986$t) {
            case 0:
                OperationResult operationResult = (OperationResult) obj;
                EnumC37701k2 enumC37701k2 = operationResult != null ? operationResult.errorCode : null;
                boolean z2 = false;
                if (enumC37701k2 != null) {
                    i = enumC37701k2.mAsInt;
                    if (enumC37701k2 != EnumC37701k2.NO_ERROR) {
                        z2 = true;
                    }
                } else {
                    i = 0;
                }
                String str = operationResult != null ? operationResult.resultDataString : null;
                msa = new MSA();
                msa.A02 = z2;
                msa.A01 = str;
                msa.A00 = i;
                break;
            case 1:
                MQS mqs = (MQS) obj;
                int i2 = mqs.A00;
                boolean zA1U = AbstractC93754aD.A1U(i2, 200);
                String str2 = mqs.A01;
                msa = new MSA();
                msa.A02 = zA1U;
                msa.A01 = str2;
                msa.A00 = i2;
                break;
            case 2:
                return ((OperationResult) obj).A09();
            case 3:
                HT4 ht4A0J2 = C18N.A0J((HT4) ((AbstractC1519679d) obj).A03, C58462jc.class, -7306633, -689858425);
                if (ht4A0J2 == null || (ht4A0J = C18N.A0J(ht4A0J2, C58462jc.class, 13325076, -1804341170)) == null) {
                    z = false;
                } else {
                    String strA0m = ht4A0J.A0m();
                    z = true;
                    if (strA0m == null) {
                    }
                }
                return Boolean.valueOf(z);
            case 4:
                return ((Function1) this.A00).invoke(obj);
            default:
                return null;
        }
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return msa;
    }
}
