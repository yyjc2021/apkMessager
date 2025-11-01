package p000X;

import com.facebook.messaging.integrity.frx.model.AdditionalAction;
import com.google.common.collect.ImmutableList;
import java.util.Arrays;

/* renamed from: X.GHc */
/* loaded from: classes7.dex */
public final class C34298GHc {
    public final C273418w A00 = AbstractC165607oQ.A0N();

    public static final ImmutableList A00(ImmutableList immutableList, FLF[] flfArr, boolean z) {
        ImmutableList.Builder builderA0x = AbstractC93734aB.A0x();
        C4GG c4ggA0e = C18N.A0e(immutableList);
        while (c4ggA0e.hasNext()) {
            AdditionalAction additionalAction = (AdditionalAction) c4ggA0e.next();
            FLF flfA01 = additionalAction.A01();
            C24750yX.A0C(flfA01);
            FLF[] flfArr2 = (FLF[]) Arrays.copyOf(flfArr, flfArr.length);
            int length = flfArr2.length;
            int i = 0;
            while (true) {
                if (i >= length) {
                    break;
                }
                if (flfA01 == flfArr2[i]) {
                    GL8 gl8 = new GL8(additionalAction);
                    gl8.A09 = z;
                    additionalAction = new AdditionalAction(gl8);
                    break;
                }
                i++;
            }
            builderA0x.add((Object) additionalAction);
        }
        return C1C4.A01(builderA0x);
    }
}
