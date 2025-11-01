package p000X;

import java.nio.ByteBuffer;

/* renamed from: X.6YK, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C6YK extends C56268RzK implements InterfaceC162237iP {
    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000X.InterfaceC162237iP
    public void AMd(int i, ByteBuffer byteBuffer) {
        C58929TfC[] c58929TfCArr = (C58929TfC[]) C6Q8.A06(C6QI.class, byteBuffer, i, 0);
        if (c58929TfCArr == null) {
            throw AnonymousClass001.A0L("colors cannot be null");
        }
        this.A01 = c58929TfCArr;
        this.A00 = c58929TfCArr.length;
    }
}
