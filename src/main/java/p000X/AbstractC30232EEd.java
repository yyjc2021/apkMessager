package p000X;

import com.google.common.collect.ImmutableList;

/* renamed from: X.EEd, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public abstract class AbstractC30232EEd {
    public static final ImmutableList A00(ImmutableList immutableList) {
        ImmutableList.Builder builder = ImmutableList.builder();
        C4GG c4ggA0e = C18N.A0e(immutableList);
        while (c4ggA0e.hasNext()) {
            C5EG c5eg = (C5EG) c4ggA0e.next();
            Object objApply = c5eg.A01.apply(c5eg.A02);
            if (objApply != null) {
                builder.add(objApply);
            }
        }
        return C1C4.A01(builder);
    }
}
