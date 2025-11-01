package p000X;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* renamed from: X.Ta2 */
/* loaded from: classes11.dex */
public final class C58629Ta2 implements UAR {
    public C42121sv A00;
    public final Function1 A01;
    public final C42121sv A02;

    public C58629Ta2(Map map, Function1 function1) {
        C42121sv c42121sv;
        this.A01 = function1;
        if (map == null || map.isEmpty()) {
            c42121sv = null;
        } else {
            c42121sv = new C42121sv(map.size());
            Iterator itA12 = AnonymousClass001.A12(map);
            while (itA12.hasNext()) {
                Map.Entry entryA13 = AnonymousClass001.A13(itA12);
                c42121sv.A0E(entryA13.getKey(), entryA13.getValue());
            }
        }
        this.A02 = c42121sv;
    }

    @Override // p000X.UAR
    public boolean ADP(Object obj) {
        return AbstractC165627oS.A1Z(obj, this.A01);
    }

    @Override // p000X.UAR
    public Object AHz(String str) {
        List list;
        C42121sv c42121sv = this.A02;
        if (c42121sv == null || (list = (List) c42121sv.A0A(str)) == null || list.isEmpty()) {
            return null;
        }
        if (list.size() > 1) {
            c42121sv.A0D(str, list.subList(1, list.size()));
        }
        return C18N.A0p(list);
    }

    /* JADX WARN: Removed duplicated region for block: B:109:0x0063  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x010b  */
    @Override // p000X.UAR
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Map ChA() {
        int i;
        ArrayList arrayListA0u;
        C42121sv c42121sv = this.A02;
        if (c42121sv != null) {
            i = c42121sv.A01;
        } else {
            if (this.A00 == null) {
                return C05A.A0E();
            }
            i = 0;
        }
        C42121sv c42121sv2 = this.A00;
        HashMap map = new HashMap(i + (c42121sv2 != null ? c42121sv2.A01 : 0));
        long j = -9187201950435737472L;
        if (c42121sv != null) {
            Object[] objArr = c42121sv.A03;
            Object[] objArr2 = c42121sv.A04;
            long[] jArr = c42121sv.A02;
            int length = jArr.length - 2;
            if (length >= 0) {
                int i2 = 0;
                while (true) {
                    long j2 = jArr[i2];
                    if ((AbstractC56224RyX.A0N(j2, 7) & j) != j) {
                        int iA09 = AbstractC56224RyX.A09(i2, length);
                        for (int i3 = 0; i3 < iA09; i3++) {
                            if ((j2 & 255) < 128) {
                                int i4 = (i2 << 3) + i3;
                                map.put(objArr[i4], objArr2[i4]);
                            }
                            j2 >>= 8;
                        }
                        if (iA09 != 8) {
                            break;
                        }
                        if (i2 == length) {
                            break;
                        }
                        i2++;
                        j = -9187201950435737472L;
                    }
                }
            }
        }
        C42121sv c42121sv3 = this.A00;
        if (c42121sv3 != null) {
            Object[] objArr3 = c42121sv3.A03;
            Object[] objArr4 = c42121sv3.A04;
            long[] jArr2 = c42121sv3.A02;
            int length2 = jArr2.length - 2;
            if (length2 >= 0) {
                int i5 = 0;
                while (true) {
                    long j3 = jArr2[i5];
                    if ((((j3 ^ (-1)) << 7) & j3 & (-9187201950435737472L)) != -9187201950435737472L) {
                        int iA092 = AbstractC56224RyX.A09(i5, length2);
                        for (int i6 = 0; i6 < iA092; i6++) {
                            if ((j3 & 255) < 128) {
                                int i7 = (i5 << 3) + i6;
                                Object obj = objArr3[i7];
                                List list = (List) objArr4[i7];
                                if (list.size() == 1) {
                                    Object objInvoke = ((Function0) C18N.A0p(list)).invoke();
                                    if (objInvoke == null) {
                                        continue;
                                    } else {
                                        if (!AbstractC165627oS.A1Z(objInvoke, this.A01)) {
                                            throw AnonymousClass001.A0Q(" cannot be saved using the current SaveableStateRegistry. The default implementation only supports types which can be stored inside the Bundle. Please consider implementing a custom Saver for this class and pass it to rememberSaveable().", AbstractC44811L6q.A0o(objInvoke));
                                        }
                                        arrayListA0u = AbstractC16250gj.A1D(objInvoke);
                                    }
                                } else {
                                    int size = list.size();
                                    arrayListA0u = AnonymousClass001.A0u(size);
                                    for (int i8 = 0; i8 < size; i8++) {
                                        Object objInvoke2 = ((Function0) list.get(i8)).invoke();
                                        if (objInvoke2 != null && !AbstractC165627oS.A1Z(objInvoke2, this.A01)) {
                                            throw AnonymousClass001.A0Q(" cannot be saved using the current SaveableStateRegistry. The default implementation only supports types which can be stored inside the Bundle. Please consider implementing a custom Saver for this class and pass it to rememberSaveable().", AbstractC44811L6q.A0o(objInvoke2));
                                        }
                                        arrayListA0u.add(objInvoke2);
                                    }
                                }
                                map.put(obj, arrayListA0u);
                            }
                            j3 >>= 8;
                        }
                        if (iA092 != 8) {
                            break;
                        }
                        if (i5 == length2) {
                            break;
                        }
                        i5++;
                    }
                }
            }
        }
        return map;
    }

    @Override // p000X.UAR
    public U7Y Cmc(String str, Function0 function0) {
        int length = str.length();
        for (int i = 0; i < length; i++) {
            if (!C05B.A00(str.charAt(i))) {
                C42121sv c42121svA03 = this.A00;
                if (c42121svA03 == null) {
                    c42121svA03 = AbstractC56237Ryl.A03();
                    this.A00 = c42121svA03;
                }
                Object objA04 = c42121svA03.A04(str);
                if (objA04 == null) {
                    objA04 = AnonymousClass001.A0t();
                    c42121svA03.A0E(str, objA04);
                }
                ((List) objA04).add(function0);
                return new C58627Ta0(c42121svA03, str, function0);
            }
        }
        throw AnonymousClass001.A0L("Registered key is empty or blank");
    }
}
