package p000X;

import com.google.common.collect.ImmutableList;

/* renamed from: X.Gq9, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C35327Gq9 implements HNY {
    public ImmutableList A00;

    @Override // p000X.HNY
    public ImmutableList Bkr(ImmutableList immutableList) {
        C24750yX.A0G(immutableList, 0);
        C4GG c4ggA0e = C18N.A0e(this.A00);
        while (c4ggA0e.hasNext()) {
            immutableList = ((HNY) c4ggA0e.next()).Bkr(immutableList);
        }
        return immutableList;
    }
}
