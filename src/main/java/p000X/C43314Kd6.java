package p000X;

import com.meta.metaai.imagine.creation.impl.data.ImagineEditRepository;
import com.meta.metaai.imagine.service.ImagineNetworkService;
import com.meta.metaai.imagine.service.model.ImagineError;
import com.meta.metaai.imagine.service.model.ImagineGeneratedMedia;
import kotlin.jvm.functions.Function2;

/* renamed from: X.Kd6, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C43314Kd6 extends C0NU implements Function2 {

    /* renamed from: $t */
    public final int f2505$t;
    public int A00;
    public final Object A01;
    public final Object A02;
    public final String A03;
    public final boolean A04;
    public final boolean A05;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C43314Kd6(Object obj, Object obj2, String str, InterfaceC09350Kg interfaceC09350Kg, int i, boolean z, boolean z2) {
        super(2, interfaceC09350Kg);
        this.f2505$t = i;
        this.A02 = obj;
        this.A01 = obj2;
        this.A03 = str;
        this.A04 = z;
        this.A05 = z2;
    }

    @Override // p000X.AbstractC09620Lt
    public final InterfaceC09350Kg create(Object obj, InterfaceC09350Kg interfaceC09350Kg) {
        boolean z;
        boolean z2;
        int i;
        int i2 = this.f2505$t;
        Object obj2 = this.A02;
        Object obj3 = this.A01;
        String str = this.A03;
        if (i2 != 0) {
            z2 = this.A05;
            z = this.A04;
            i = 1;
        } else {
            z = this.A04;
            z2 = this.A05;
            i = 0;
        }
        return new C43314Kd6(obj2, obj3, str, interfaceC09350Kg, i, z, z2);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((C43314Kd6) AbstractC22353AkE.A13(obj2, obj, this)).invokeSuspend(C0Es.A00);
    }

    @Override // p000X.AbstractC09620Lt
    public final Object invokeSuspend(Object obj) {
        Object objA0C = obj;
        int i = this.f2505$t;
        C0AY c0ay = C0AY.A02;
        if (i != 0) {
            if (this.A00 != 0) {
                C0AX.A01(objA0C);
            } else {
                C0AX.A01(objA0C);
                ImagineNetworkService imagineNetworkService = ((ImagineEditRepository) this.A02).A05;
                ImagineGeneratedMedia imagineGeneratedMedia = (ImagineGeneratedMedia) this.A01;
                String str = this.A03;
                boolean z = this.A05;
                boolean z2 = this.A04;
                this.A00 = 1;
                objA0C = imagineNetworkService.A0C(imagineGeneratedMedia, str, this, z, z2);
                if (objA0C == c0ay) {
                    return c0ay;
                }
            }
            JGU jgu = (JGU) objA0C;
            ImagineEditRepository imagineEditRepository = (ImagineEditRepository) this.A02;
            imagineEditRepository.A02.A08("query_end");
            if (jgu instanceof C25860CHg) {
                imagineEditRepository.A0D(new C41762Jn7(null, (ImagineGeneratedMedia) ((C25860CHg) jgu).A00, (ImagineGeneratedMedia) this.A01, this.A03, true, false), null);
            } else {
                if (!(jgu instanceof C39433Iox)) {
                    throw C18N.A16();
                }
                ImagineEditRepository.A02(imagineEditRepository, (ImagineError) ((C39433Iox) jgu).A00);
            }
        } else if (this.A00 != 0) {
            C0AX.A01(objA0C);
        } else {
            C0AX.A01(objA0C);
            C42021Jtx c42021Jtx = (C42021Jtx) this.A02;
            EnumC39809IvG enumC39809IvG = (EnumC39809IvG) this.A01;
            String str2 = this.A03;
            boolean z3 = this.A04;
            boolean z4 = this.A05;
            this.A00 = 1;
            if (C42021Jtx.A01(c42021Jtx, enumC39809IvG, str2, null, this, z3, z4) == c0ay) {
                return c0ay;
            }
        }
        return C0Es.A00;
    }
}
