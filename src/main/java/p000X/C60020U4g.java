package p000X;

import kotlin.jvm.functions.Function2;
import redex.C$StoreFenceHelper;

/* renamed from: X.U4g, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C60020U4g extends C0RQ implements Function2 {
    public static final C60020U4g A00 = new C60020U4g();

    public C60020U4g() {
        super(2);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        long jA07 = AnonymousClass001.A07(obj);
        AbstractC187648sH abstractC187648sH = (AbstractC187648sH) obj2;
        C24750yX.A0G(abstractC187648sH, 1);
        C56563SHu c56563SHu = new C56563SHu(jA07, abstractC187648sH.A0B("thread_key"), 0, abstractC187648sH.A0A(C18M.A00(1932)));
        C59251Tku c59251Tku = new C59251Tku();
        c59251Tku.A00 = c56563SHu;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return new C56636SMt(c59251Tku);
    }
}
