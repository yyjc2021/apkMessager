package p000X;

import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableMap;

/* renamed from: X.4oh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C101654oh {
    public final ImmutableMap A00;
    public final ImmutableList A01;

    /* JADX WARN: Multi-variable type inference failed */
    public C101654oh(ImmutableList immutableList) {
        this.A01 = immutableList;
        ImmutableMap.Builder builder = new ImmutableMap.Builder(4);
        int size = immutableList.size();
        for (int i = 0; i < size; i++) {
            C101644og c101644og = (C101644og) this.A01.get(i);
            builder.put(c101644og.A00, c101644og);
        }
        this.A00 = builder.build();
    }
}
