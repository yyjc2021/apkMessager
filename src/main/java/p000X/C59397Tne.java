package p000X;

import java.util.Set;
import redex.C$StoreFenceHelper;

/* renamed from: X.Tne, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final /* synthetic */ class C59397Tne implements InterfaceC89484Fk {
    public static final /* synthetic */ C59397Tne A00 = new C59397Tne();

    @Override // p000X.InterfaceC89484Fk
    public final Object AJE(C49Z c49z) {
        Set<Sft> setA03 = c49z.A03(Sft.class);
        C57109Sec c57109Sec = new C57109Sec();
        c57109Sec.A00 = AnonymousClass001.A0w();
        for (Sft sft : setA03) {
            c57109Sec.A00.put(sft.A01, sft.A00);
        }
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c57109Sec;
    }
}
