package p000X;

import com.meta.metaai.imagine.service.model.ImagineGeneratedMedia;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* renamed from: X.Kpu */
/* loaded from: classes8.dex */
public final class C44057Kpu extends C0RQ implements C08S {

    /* renamed from: $t */
    public final int f2621$t;
    public final Object A00;
    public final Object A01;
    public final Object A02;
    public final boolean A03;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C44057Kpu(int i, Object obj, Object obj2, Object obj3, boolean z) {
        super(6);
        this.f2621$t = i;
        this.A01 = obj;
        this.A02 = obj2;
        this.A03 = z;
        this.A00 = obj3;
    }

    @Override // p000X.C08S
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6) {
        ImagineGeneratedMedia imagineGeneratedMedia = (ImagineGeneratedMedia) obj;
        C41744Jmp c41744Jmp = (C41744Jmp) obj2;
        if (this.f2621$t != 0) {
            int iA01 = AnonymousClass001.A01(obj3);
            Function0 function0 = (Function0) obj4;
            int iA012 = AnonymousClass001.A01(obj5);
            int iA013 = AnonymousClass001.A01(obj6);
            C24750yX.A0G(imagineGeneratedMedia, 0);
            C18O.A1L(c41744Jmp, 1, function0);
            IQX iqx = (IQX) this.A02;
            Function1 function1 = iqx.A09;
            function1.invoke(C42808KMf.A00);
            IQX.A05((C479229a) this.A01, (InterfaceC44260Kth) this.A00, iqx, imagineGeneratedMedia, c41744Jmp, function0, function1, iA01, 0, 0, iA012, iA013, false, true, !this.A03);
        } else {
            int iA014 = AnonymousClass001.A01(obj3);
            int iA015 = AnonymousClass001.A01(obj4);
            int iA016 = AnonymousClass001.A01(obj5);
            Function0 function02 = (Function0) obj6;
            boolean zA0U = C24750yX.A0U(imagineGeneratedMedia, c41744Jmp);
            C24750yX.A0G(function02, 5);
            boolean z = false;
            boolean zA1P = AnonymousClass001.A1P(iA014 & 112, 48);
            int i = iA014 & 7;
            C479229a c479229a = (C479229a) this.A01;
            int i2 = -AbstractC165637oT.A05(c479229a, i == 5 ? 2 : 4);
            int iA05 = zA1P ? -AbstractC165637oT.A05(c479229a, 16.0d) : AbstractC165637oT.A05(c479229a, 8.0d);
            IQX iqx2 = (IQX) this.A02;
            if (iqx2.A0A && AbstractC22353AkE.A1Z(imagineGeneratedMedia.A08) && (!imagineGeneratedMedia.A01.A00() || AbstractC165627oS.A1a(iqx2.A07))) {
                z = true;
            }
            IQX.A05(c479229a, (InterfaceC44260Kth) this.A00, iqx2, imagineGeneratedMedia, c41744Jmp, function02, iqx2.A09, iA014, i2, iA05, iA015, iA016, z, zA0U, !this.A03);
        }
        return C0Es.A00;
    }
}
