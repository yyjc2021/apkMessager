package p000X;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;

/* renamed from: X.1uL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public class C42821uL {
    public static final /* synthetic */ AtomicIntegerFieldUpdater A01 = AtomicIntegerFieldUpdater.newUpdater(C42821uL.class, "_handled$volatile");
    public final Throwable A00;
    public volatile /* synthetic */ int _handled$volatile;

    public C42821uL(Throwable th, boolean z) {
        this.A00 = th;
        this._handled$volatile = z ? 1 : 0;
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append(AnonymousClass001.A0X(this));
        sbA0k.append('[');
        sbA0k.append(this.A00);
        return C18P.A0p(sbA0k);
    }
}
