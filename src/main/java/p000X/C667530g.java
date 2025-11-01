package p000X;

import java.util.Iterator;

/* renamed from: X.30g, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C667530g extends AbstractC63802uo implements Iterator {
    public final /* synthetic */ C51192Og A00;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C667530g(C51192Og c51192Og) {
        super(c51192Og);
        this.A00 = c51192Og;
    }

    @Override // java.util.Iterator
    public Object next() {
        A00();
        return getKey();
    }
}
