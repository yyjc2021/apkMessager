package p000X;

import com.google.common.base.Preconditions;
import java.util.ListIterator;
import java.util.Map;

/* renamed from: X.POk, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C51927POk extends AnonymousClass453 {
    public final /* synthetic */ C55228Rct A00;
    public final /* synthetic */ C55014RXb A01;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C51927POk(final C55228Rct this$1, C55014RXb backingIterator, final ListIterator val$nodeItr) {
        super(val$nodeItr);
        this.A01 = backingIterator;
        this.A00 = this$1;
    }

    @Override // p000X.AbstractC90804Lq
    public /* bridge */ /* synthetic */ Object A00(Object entry) {
        return ((Map.Entry) entry).getValue();
    }

    @Override // p000X.AnonymousClass453, java.util.ListIterator
    public void set(Object value) {
        PNZ pnz = this.A01.A02;
        Preconditions.checkState(AnonymousClass001.A1S(pnz));
        pnz.A05 = value;
    }
}
