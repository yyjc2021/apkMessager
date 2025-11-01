package p000X;

import com.meta.metaai.imagine.creation.impl.data.ImagineGenerationImageRepository;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* renamed from: X.Kda */
/* loaded from: classes8.dex */
public final class C43333Kda extends C0NU implements Function2 {

    /* renamed from: $t */
    public final int f2523$t;
    public int A00;
    public int A01;
    public Object A02;
    public Object A03;
    public final Object A04;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C43333Kda(C118825ig c118825ig, HTZ htz, InterfaceC44543KyP interfaceC44543KyP, InterfaceC09350Kg interfaceC09350Kg, int i) {
        super(2, interfaceC09350Kg);
        this.f2523$t = 0;
        this.A03 = interfaceC44543KyP;
        this.A02 = htz;
        this.A00 = i;
        this.A04 = c118825ig;
    }

    @Override // p000X.AbstractC09620Lt
    public final InterfaceC09350Kg create(Object obj, InterfaceC09350Kg interfaceC09350Kg) {
        C40957JZm c40957JZm;
        ImagineGenerationImageRepository imagineGenerationImageRepository;
        int i;
        int i2;
        switch (this.f2523$t) {
            case 0:
                InterfaceC44543KyP interfaceC44543KyP = (InterfaceC44543KyP) this.A03;
                return new C43333Kda((C118825ig) this.A04, (HTZ) this.A02, interfaceC44543KyP, interfaceC09350Kg, this.A00);
            case 1:
                C43333Kda c43333Kda = new C43333Kda(interfaceC09350Kg, (Function1) this.A04, (C066307b) this.A02, this.A00);
                c43333Kda.A03 = obj;
                return c43333Kda;
            case 2:
                c40957JZm = (C40957JZm) this.A04;
                imagineGenerationImageRepository = (ImagineGenerationImageRepository) this.A03;
                i = this.A00;
                i2 = 2;
                break;
            case 3:
                c40957JZm = (C40957JZm) this.A04;
                imagineGenerationImageRepository = (ImagineGenerationImageRepository) this.A03;
                i = this.A00;
                i2 = 3;
                break;
            default:
                C38486INf c38486INf = (C38486INf) this.A03;
                return new C43333Kda((C2JG) this.A02, (C120855mo) this.A04, c38486INf, interfaceC09350Kg);
        }
        C43333Kda c43333Kda2 = new C43333Kda(imagineGenerationImageRepository, c40957JZm, interfaceC09350Kg, i, i2);
        c43333Kda2.A02 = obj;
        return c43333Kda2;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((C43333Kda) AbstractC22353AkE.A13(obj2, obj, this)).invokeSuspend(C0Es.A00);
    }

    /* JADX WARN: Removed duplicated region for block: B:92:0x010e A[RETURN] */
    @Override // p000X.AbstractC09620Lt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        C0AY c0ay;
        int i;
        Object obj2;
        Object obj3;
        Object obj4;
        int i2;
        InterfaceC09350Kg interfaceC09350Kg;
        int i3;
        C43327KdU c43327KdU;
        C38486INf c38486INf;
        C40343JAm c40343JAm;
        int iIndexOf;
        switch (this.f2523$t) {
            case 0:
                if (this.A01 != 0) {
                    throw AnonymousClass001.A0N();
                }
                C0AX.A01(obj);
                InterfaceC44543KyP interfaceC44543KyP = (InterfaceC44543KyP) this.A03;
                if (interfaceC44543KyP != null) {
                    HTZ htz = (HTZ) this.A02;
                    C36443HSz c36443HSz = new C36443HSz();
                    c36443HSz.A02(new Float(this.A00 / 100.0f));
                    C118825ig c118825ig = (C118825ig) this.A04;
                    c36443HSz.A03(c118825ig);
                    AbstractC36766Hcw.A03(htz, c118825ig, c36443HSz, interfaceC44543KyP);
                }
                return C0Es.A00;
            case 1:
                C0AY c0ay2 = C0AY.A02;
                if (this.A01 != 0) {
                    C0AX.A01(obj);
                    return obj;
                }
                C0AX.A01(obj);
                C4D0 c4d0 = (C4D0) this.A03;
                C09710Mg c09710Mg = (C09710Mg) this.A02;
                ArrayList arrayListA0c = AbstractC12100Xa.A0c(c09710Mg, (c09710Mg.A01 - c09710Mg.A00) / this.A00);
                Object obj5 = this.A04;
                ArrayList arrayListA1R = AnonymousClass177.A1R(arrayListA0c);
                Iterator it = arrayListA0c.iterator();
                while (it.hasNext()) {
                    arrayListA1R.add(AbstractC42681u7.A01(C0RG.A00, AbstractC43031uk.A02(C0RG.A0C), new C29046Dm8(obj5, it.next(), null, 21), c4d0));
                }
                this.A01 = 1;
                Object objA00 = AbstractC126935yV.A00(arrayListA1R, this);
                return objA00 == c0ay2 ? c0ay2 : objA00;
            case 2:
                c0ay = C0AY.A02;
                i = 1;
                if (this.A01 == 0) {
                    C0AX.A01(obj);
                    obj2 = this.A02;
                    obj3 = this.A04;
                    obj4 = this.A03;
                    i2 = this.A00;
                    interfaceC09350Kg = null;
                    i3 = 2;
                    c43327KdU = new C43327KdU(obj4, obj3, obj2, interfaceC09350Kg, i2, i3);
                    this.A01 = i;
                    if (AbstractC42831uN.A00(this, c43327KdU) == c0ay) {
                        return c0ay;
                    }
                    return C0Es.A00;
                }
                C0AX.A01(obj);
                return C0Es.A00;
            case 3:
                c0ay = C0AY.A02;
                i = 1;
                if (this.A01 == 0) {
                    C0AX.A01(obj);
                    obj2 = this.A02;
                    obj3 = this.A04;
                    obj4 = this.A03;
                    i2 = this.A00;
                    interfaceC09350Kg = null;
                    i3 = 3;
                    c43327KdU = new C43327KdU(obj4, obj3, obj2, interfaceC09350Kg, i2, i3);
                    this.A01 = i;
                    if (AbstractC42831uN.A00(this, c43327KdU) == c0ay) {
                    }
                    return C0Es.A00;
                }
                C0AX.A01(obj);
                return C0Es.A00;
            default:
                C0AY c0ay3 = C0AY.A02;
                if (this.A01 == 0) {
                    C0AX.A01(obj);
                    C2JG c2jg = (C2JG) this.A02;
                    C24750yX.A0G(c2jg, 0);
                    if (AnonymousClass001.A1U(c2jg.A00()) && (c40343JAm = (c38486INf = (C38486INf) this.A03).A00) != null && (iIndexOf = c38486INf.A04.indexOf(c40343JAm)) != -1) {
                        this.A00 = iIndexOf;
                        this.A01 = 1;
                        if (AbstractC43451vZ.A01(this, 250L) == c0ay3) {
                            return c0ay3;
                        }
                    }
                    return C0Es.A00;
                }
                iIndexOf = this.A00;
                C0AX.A01(obj);
                ((C120855mo) this.A04).A02(C0RG.A0Y, iIndexOf, 0);
                return C0Es.A00;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C43333Kda(ImagineGenerationImageRepository imagineGenerationImageRepository, C40957JZm c40957JZm, InterfaceC09350Kg interfaceC09350Kg, int i, int i2) {
        super(2, interfaceC09350Kg);
        this.f2523$t = i2;
        this.A04 = c40957JZm;
        this.A03 = imagineGenerationImageRepository;
        this.A00 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C43333Kda(InterfaceC09350Kg interfaceC09350Kg, Function1 function1, C066307b c066307b, int i) {
        super(2, interfaceC09350Kg);
        this.f2523$t = 1;
        this.A02 = c066307b;
        this.A00 = i;
        this.A04 = function1;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C43333Kda(C2JG c2jg, C120855mo c120855mo, C38486INf c38486INf, InterfaceC09350Kg interfaceC09350Kg) {
        super(2, interfaceC09350Kg);
        this.f2523$t = 4;
        this.A03 = c38486INf;
        this.A04 = c120855mo;
        this.A02 = c2jg;
    }
}
