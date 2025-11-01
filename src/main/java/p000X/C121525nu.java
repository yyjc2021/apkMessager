package p000X;

import com.google.common.collect.ImmutableList;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

/* renamed from: X.5nu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C121525nu {
    public final C121535nv A00 = new C121535nv();

    /* JADX WARN: Removed duplicated region for block: B:16:0x004c  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00aa  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final C124895uK A00(C121415nj c121415nj, C121525nu c121525nu, C119195jf c119195jf, C119245jk c119245jk) {
        ImmutableList immutableListCopyOf;
        Integer num;
        Integer num2;
        EnumC119175jM enumC119175jM = c119245jk.A00.type.sdkType;
        if (enumC119175jM != null && enumC119175jM != EnumC119175jM.A05) {
            C0K4 c0k4 = c119245jk.A02;
            if (!((List) c0k4.getValue()).isEmpty() || !((List) c119245jk.A01.getValue()).isEmpty()) {
                for (C119255jl c119255jl : (List) c0k4.getValue()) {
                    boolean z = c121525nu.A00.A00(c121415nj, c119195jf, c119255jl).A02;
                    if (enumC119175jM == EnumC119175jM.A02) {
                        num2 = !z ? C0RG.A01 : C0RG.A0C;
                    } else if (enumC119175jM == EnumC119175jM.A04) {
                        if (z) {
                            num2 = C0RG.A00;
                        }
                    } else if (enumC119175jM != EnumC119175jM.A03 || !z) {
                    }
                    if (num2 != C0RG.A0C) {
                        int iIntValue = num2.intValue();
                        if (iIntValue != 0) {
                            if (iIntValue != 1) {
                                throw AnonymousClass001.A0P("No boolean equivalent for UNSET");
                            }
                            immutableListCopyOf = c119255jl == null ? ImmutableList.m410of() : ImmutableList.m411of((Object) c119255jl);
                            return new C124895uK(null, immutableListCopyOf, false);
                        }
                        return new C124895uK(null, null, true);
                    }
                }
                ArrayList arrayList = new ArrayList();
                Iterator it = ((List) c119245jk.A01.getValue()).iterator();
                while (it.hasNext()) {
                    C124895uK c124895uKA00 = A00(c121415nj, c121525nu, c119195jf, (C119245jk) it.next());
                    EnumC119175jM enumC119175jM2 = EnumC119175jM.A04;
                    if (enumC119175jM == enumC119175jM2 && !c124895uKA00.A02) {
                        arrayList.add(c124895uKA00);
                    }
                    boolean z2 = c124895uKA00.A02;
                    if (enumC119175jM == EnumC119175jM.A02) {
                        num = !z2 ? C0RG.A01 : C0RG.A0C;
                    } else if (enumC119175jM == enumC119175jM2) {
                        if (z2) {
                            num = C0RG.A00;
                        }
                    } else if (enumC119175jM != EnumC119175jM.A03 || !z2) {
                    }
                    if (num != C0RG.A0C) {
                        int iIntValue2 = num.intValue();
                        if (iIntValue2 != 0) {
                            if (iIntValue2 != 1) {
                                throw AnonymousClass001.A0P("No boolean equivalent for UNSET");
                            }
                            immutableListCopyOf = c124895uKA00.A01;
                            return new C124895uK(null, immutableListCopyOf, false);
                        }
                        return new C124895uK(null, null, true);
                    }
                }
                int iOrdinal = enumC119175jM.ordinal();
                if (iOrdinal != 1) {
                    if (iOrdinal != 2 && iOrdinal != 0) {
                        throw new C155207Mt();
                    }
                    return new C124895uK(null, null, true);
                }
                if (((List) c0k4.getValue()).isEmpty()) {
                    ImmutableList.Builder builder = ImmutableList.builder();
                    Iterator it2 = arrayList.iterator();
                    while (it2.hasNext()) {
                        ImmutableList immutableList = ((C124895uK) it2.next()).A01;
                        if (immutableList != null) {
                            builder.addAll(immutableList);
                        }
                    }
                    immutableListCopyOf = C1C4.A01(builder);
                } else {
                    immutableListCopyOf = ImmutableList.copyOf((Collection) c0k4.getValue());
                }
                return new C124895uK(null, immutableListCopyOf, false);
            }
        }
        throw new C155207Mt();
    }

    public final HashMap A01(C121415nj c121415nj, C119195jf c119195jf, C119245jk c119245jk) {
        AbstractC93754aD.A1K(c119195jf, c119245jk);
        HashMap mapA0w = AnonymousClass001.A0w();
        for (C119255jl c119255jl : (List) c119245jk.A02.getValue()) {
            AbstractC93734aB.A1U(c119255jl, mapA0w, this.A00.A00(c121415nj, c119195jf, c119255jl).A02);
        }
        Iterator it = ((List) c119245jk.A01.getValue()).iterator();
        while (it.hasNext()) {
            mapA0w.putAll(A01(c121415nj, c119195jf, (C119245jk) it.next()));
        }
        return mapA0w;
    }
}
