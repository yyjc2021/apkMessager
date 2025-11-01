package p000X;

import com.google.common.collect.ImmutableList;

/* renamed from: X.9wL */
/* loaded from: classes5.dex */
public final class C208909wL {
    public final C273418w A00 = C273318u.A00(66737);
    public final C273418w A01 = C273318u.A00(66401);

    public final ImmutableList A00(String str) {
        ImmutableList immutableListM410of;
        if (str == null || AbstractC18130li.A0Q(str)) {
            immutableListM410of = ImmutableList.m410of();
        } else {
            ImmutableList immutableListA00 = A1e.A00((A1e) C273418w.A0D(this.A00), str);
            ImmutableList.Builder builder = ImmutableList.builder();
            C4GG c4ggA0e = C18N.A0e(immutableListA00);
            while (c4ggA0e.hasNext()) {
                String strA00 = ((C176578Mj) C273418w.A0D(this.A01)).A00(AnonymousClass001.A0h(c4ggA0e));
                if (!AbstractC18130li.A0Q(strA00)) {
                    builder.add((Object) strA00);
                }
            }
            immutableListM410of = builder.build();
        }
        C24750yX.A0C(immutableListM410of);
        return immutableListM410of;
    }
}
