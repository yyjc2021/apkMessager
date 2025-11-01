package p000X;

import kotlin.jvm.functions.Function0;
import redex.C$StoreFenceHelper;

/* renamed from: X.DvF, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C29598DvF extends C0RQ implements Function0 {
    public static final C29598DvF A00 = new C29598DvF();

    public C29598DvF() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        C17700kr c17700kr = C17700kr.A00;
        CGZ cgz = new CGZ();
        cgz.A00 = c17700kr;
        cgz.A01 = true;
        cgz.A02 = true;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return cgz;
    }
}
