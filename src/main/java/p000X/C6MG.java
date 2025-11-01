package p000X;

import com.google.common.collect.ByFunctionOrdering;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.NaturalOrdering;
import java.util.List;

/* renamed from: X.6MG, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C6MG {
    public final ImmutableList A00;
    public static final AbstractC40221pF A02 = new ByFunctionOrdering(new C51024Oii(1), NaturalOrdering.A02);
    public static final C6MG A01 = new C6MG(ImmutableList.m410of());

    public C6MG(List list) {
        this.A00 = ImmutableList.sortedCopyOf(A02, list);
    }
}
