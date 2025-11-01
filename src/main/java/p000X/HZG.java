package p000X;

import com.meta.metaai.writewithai.creation.impl.data.WriteSuggestionsRepository;
import kotlin.jvm.functions.Function3;

/* loaded from: classes8.dex */
public final class HZG extends C0NU implements Function3 {

    /* renamed from: $t */
    public final int f2157$t = 1;
    public Object A00;
    public Object A01;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HZG(WriteSuggestionsRepository writeSuggestionsRepository, InterfaceC09350Kg interfaceC09350Kg) {
        super(3, interfaceC09350Kg);
        this.A01 = writeSuggestionsRepository;
    }

    @Override // kotlin.jvm.functions.Function3
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) throws Throwable {
        InterfaceC09350Kg interfaceC09350Kg = (InterfaceC09350Kg) obj3;
        if (this.f2157$t != 0) {
            HZG hzg = new HZG(interfaceC09350Kg);
            hzg.A00 = obj;
            hzg.A01 = obj2;
            return hzg.invokeSuspend(C0Es.A00);
        }
        HZG hzg2 = new HZG((WriteSuggestionsRepository) this.A01, interfaceC09350Kg);
        hzg2.A00 = obj2;
        hzg2.invokeSuspend(C0Es.A00);
        throw null;
    }

    @Override // p000X.AbstractC09620Lt
    public final Object invokeSuspend(Object obj) throws Throwable {
        if (this.f2157$t != 0) {
            if (obj instanceof C0AK) {
                C0AX.A01(obj);
            }
            C03R c03r = (C03R) this.A00;
            return C18N.A17(c03r.second, this.A01);
        }
        C0AX.A01(obj);
        Throwable th = (Throwable) this.A00;
        C42017Jtt c42017Jtt = ((WriteSuggestionsRepository) this.A01).A03;
        C42017Jtt.A00(c42017Jtt);
        C42017Jtt.A01(c42017Jtt);
        throw th;
    }

    public HZG(InterfaceC09350Kg interfaceC09350Kg) {
        super(3, interfaceC09350Kg);
    }
}
