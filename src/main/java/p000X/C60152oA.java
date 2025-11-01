package p000X;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

/* renamed from: X.2oA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C60152oA {
    public final C60112o6 A00;
    public final C60142o9 A01;
    public final Integer A02;
    public final List A03;
    public final Set A04;
    public final boolean A05;
    public final boolean A06;

    public C60152oA(C60112o6 c60112o6, C60142o9 c60142o9, Integer num, List list, Set set, boolean z, boolean z2) {
        this.A01 = c60142o9;
        this.A00 = c60112o6;
        this.A02 = num;
        this.A06 = z;
        this.A05 = z2;
        this.A04 = Collections.unmodifiableSet(new HashSet(set));
        this.A03 = Collections.unmodifiableList(new ArrayList(list));
    }
}
