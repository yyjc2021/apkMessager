package p000X;

import com.google.common.collect.ImmutableList;

/* renamed from: X.1AB, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C1AB extends C4GO {
    public final ImmutableList A00;

    public C1AB(ImmutableList list, int index) {
        super(list.size(), index);
        this.A00 = list;
    }

    @Override // p000X.C4GO
    public Object A00(int index) {
        return this.A00.get(index);
    }
}
