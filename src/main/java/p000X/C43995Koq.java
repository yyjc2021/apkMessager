package p000X;

import com.meta.metaai.imagine.service.model.ImagineGeneratedMedia;
import java.util.ArrayList;
import java.util.Collection;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import redex.C$StoreFenceHelper;

/* renamed from: X.Koq */
/* loaded from: classes8.dex */
public final class C43995Koq extends C0RQ implements Function2 {

    /* renamed from: $t */
    public final int f2613$t;
    public final Object A00;
    public final boolean A01;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C43995Koq(int i, Object obj, boolean z) {
        super(2);
        this.f2613$t = i;
        this.A00 = obj;
        this.A01 = z;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        Object value;
        BTG btg;
        KMF kmf;
        switch (this.f2613$t) {
            case 0:
                int iA01 = AnonymousClass001.A01(obj);
                C23944BRv c23944BRv = (C23944BRv) obj2;
                C24750yX.A0G(c23944BRv, 1);
                if (this.A01) {
                    C0WC c0wc = ((C24466BgF) this.A00).A02.A06;
                    ArrayList arrayListA0g = AbstractC12100Xa.A0g((Collection) ((BTG) c0wc.getValue()).A00);
                    boolean z = !c23944BRv.A00;
                    String str = c23944BRv.A01;
                    String str2 = c23944BRv.A02;
                    AbstractC93754aD.A1N(str, str2, 1);
                    arrayListA0g.set(iA01, new C23944BRv(str, str2, 1, z));
                    do {
                        value = c0wc.getValue();
                        btg = (BTG) value;
                    } while (!c0wc.AH4(value, BTG.A00(TSj.A00(arrayListA0g), btg.A02, btg.A03, btg.A04, btg.A01)));
                }
                break;
            case 1:
                boolean z2 = this.A01;
                C37454Hqy c37454Hqy = ((C39656Isk) this.A00).A0B;
                if (z2) {
                    if (c37454Hqy != null) {
                        c37454Hqy.A08();
                        break;
                    }
                    C24750yX.A0O("editViewModel");
                    throw C0RU.createAndThrow();
                }
                if (c37454Hqy != null) {
                    c37454Hqy.A09();
                    break;
                }
                C24750yX.A0O("editViewModel");
                throw C0RU.createAndThrow();
            case 2:
                ImagineGeneratedMedia imagineGeneratedMedia = (ImagineGeneratedMedia) obj;
                int iA012 = AnonymousClass001.A01(obj2);
                C24750yX.A0G(imagineGeneratedMedia, 0);
                IQX iqx = (IQX) this.A00;
                Function1 function1 = iqx.A09;
                if (iqx.A0B || !this.A01) {
                    KMF kmf2 = new KMF();
                    kmf2.A01 = imagineGeneratedMedia;
                    kmf2.A02 = false;
                    kmf2.A00 = iA012;
                    kmf2.A03 = false;
                    kmf = kmf2;
                } else {
                    KM2 km2 = new KM2();
                    km2.A00 = imagineGeneratedMedia;
                    kmf = km2;
                }
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                function1.invoke(kmf);
                break;
            default:
                JAJ jaj = (JAJ) obj2;
                C24750yX.A0G(jaj, 1);
                long j = IQD.A08;
                IR2 ir2 = (IR2) this.A00;
                long j2 = IR2.A0A;
                KOR kor = ir2.A01;
                int i = kor.A01;
                int i2 = kor.A00;
                boolean z3 = this.A01;
                boolean z4 = ir2.A07;
                boolean z5 = ir2.A08;
                boolean z6 = ir2.A09;
                String str3 = ir2.A04;
                IQD iqd = new IQD();
                iqd.A02 = jaj;
                iqd.A01 = i;
                iqd.A00 = i2;
                iqd.A07 = z3;
                iqd.A04 = z4;
                iqd.A05 = z5;
                iqd.A06 = z6;
                iqd.A03 = str3;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return iqd;
        }
        return C0Es.A00;
    }
}
