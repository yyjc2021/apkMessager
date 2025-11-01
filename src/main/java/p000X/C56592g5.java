package p000X;

import com.google.common.collect.ImmutableList;
import java.util.HashSet;
import java.util.Set;

/* renamed from: X.2g5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C56592g5 {
    public String A01;
    public String A02;
    public Set A03 = new HashSet();
    public ImmutableList A00 = ImmutableList.m410of();

    public void A00(ImmutableList immutableList) {
        this.A00 = immutableList;
        if (immutableList != null) {
            return;
        }
        C2N6.A07(immutableList, "colors");
        throw C0RU.createAndThrow();
    }

    public void A01(String str) {
        this.A01 = str;
        if (str == null) {
            C2N6.A07(str, "direction");
            throw C0RU.createAndThrow();
        }
        if (this.A03.contains("direction")) {
            return;
        }
        HashSet hashSet = new HashSet(this.A03);
        this.A03 = hashSet;
        hashSet.add("direction");
    }
}
