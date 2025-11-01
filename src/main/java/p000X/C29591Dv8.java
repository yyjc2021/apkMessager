package p000X;

import kotlin.jvm.functions.Function0;
import redex.C$StoreFenceHelper;

/* renamed from: X.Dv8, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C29591Dv8 extends C0RQ implements Function0 {
    public static final C29591Dv8 A00 = new C29591Dv8();

    public C29591Dv8() {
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
