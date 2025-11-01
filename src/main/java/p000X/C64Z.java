package p000X;

import com.google.common.collect.ImmutableList;
import dalvik.annotation.optimization.NeverInline;
import java.util.Iterator;

/* renamed from: X.64Z */
/* loaded from: classes4.dex */
public final class C64Z extends C7BM {
    public C64Z(int i) {
        super(i);
    }

    @NeverInline
    public C58462jc A01() {
        return (C58462jc) getResult(C58462jc.class, 1291861580);
    }

    public C118285hP A02() {
        return (C118285hP) getResult(C118285hP.class, -2025197033);
    }

    public C118265hN A03() {
        return (C118265hN) getResult(C118265hN.class, 1548097390);
    }

    public C6GM A04() {
        return (C6GM) getResult(C6GM.class, 1042585914);
    }

    public void A05(ImmutableList immutableList, String str) {
        ImmutableList immutableListBuild;
        if (immutableList == null) {
            immutableListBuild = null;
        } else {
            ImmutableList.Builder builder = new ImmutableList.Builder();
            Iterator<E> it = immutableList.iterator();
            while (it.hasNext()) {
                Object next = it.next();
                builder.add((Object) (next == null ? "UNSET_OR_UNRECOGNIZED_ENUM_VALUE" : next.toString()));
            }
            immutableListBuild = builder.build();
        }
        setStringList(str, (Iterable) immutableListBuild);
    }

    @NeverInline
    public void A06(String str, double d) {
        setDouble(str, Double.valueOf(d));
    }

    public void A07(String str, int i) {
        setInt(str, Integer.valueOf(i));
    }

    public void A08(String str, long j) {
        setTime(str, Long.valueOf(j));
    }

    public void A09(String str, String str2) {
        if (str == null) {
            str = "UNSET_OR_UNRECOGNIZED_ENUM_VALUE";
        }
        setString(str2, str);
    }

    public void A0A(String str, boolean z) {
        setBoolean(str, Boolean.valueOf(z));
    }
}
