package p000X;

import android.media.projection.MediaProjection;
import kotlin.jvm.functions.Function1;
import redex.C$StoreFenceHelper;

/* renamed from: X.Aap, reason: case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C21814Aap extends C0RQ implements Function1 {
    public static final C21814Aap A00 = new C21814Aap();

    public C21814Aap() {
        super(1);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        MediaProjection mediaProjection = (MediaProjection) obj;
        C24750yX.A0G(mediaProjection, 0);
        C21724AYl c21724AYl = C21724AYl.A00;
        C24750yX.A0G(c21724AYl, 3);
        C200439eQ c200439eQ = new C200439eQ();
        c200439eQ.A01 = mediaProjection;
        c200439eQ.A03 = c21724AYl;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c200439eQ;
    }
}
