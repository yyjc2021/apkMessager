package p000X;

import com.facebook.acra.util.JavaProcFileReader;
import dalvik.annotation.optimization.NeverInline;
import kotlin.jvm.functions.Function2;

/* renamed from: X.0Jd */
/* loaded from: classes.dex */
public abstract class AbstractC09140Jd extends AbstractC09230Jo {
    public final InterfaceC17500kW A00;

    public abstract Object A0A(InterfaceC17470kT interfaceC17470kT, InterfaceC09350Kg interfaceC09350Kg);

    public static /* synthetic */ Object A01(InterfaceC09350Kg interfaceC09350Kg, C4KY c4ky, AbstractC09140Jd abstractC09140Jd) {
        Object objA0A = abstractC09140Jd.A0A(new C0BA(c4ky), interfaceC09350Kg);
        return objA0A != C0AY.A02 ? C0Es.A00 : objA0A;
    }

    /* JADX WARN: Removed duplicated region for block: B:40:0x004d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static /* synthetic */ Object A02(InterfaceC09350Kg interfaceC09350Kg, final InterfaceC17470kT interfaceC17470kT, AbstractC09140Jd abstractC09140Jd) {
        Object objA03;
        if (((AbstractC09230Jo) abstractC09140Jd).A00 == -3) {
            InterfaceC09530Lf context = interfaceC09350Kg.getContext();
            InterfaceC09530Lf interfaceC09530LfA00 = AbstractC42691u8.A00(context, abstractC09140Jd.A02);
            if (C24750yX.areEqual(interfaceC09530LfA00, context)) {
                objA03 = abstractC09140Jd.A0A(interfaceC17470kT, interfaceC09350Kg);
            } else {
                C0AP c0ap = C17K.A00;
                if (C24750yX.areEqual(interfaceC09530LfA00.get(c0ap), context.get(c0ap))) {
                    final InterfaceC09530Lf context2 = interfaceC09350Kg.getContext();
                    if (!(interfaceC17470kT instanceof C0BA) && !(interfaceC17470kT instanceof C0B6)) {
                        interfaceC17470kT = new InterfaceC17470kT(context2, interfaceC17470kT) { // from class: X.0Tr
                            public final Object A00;
                            public final InterfaceC09530Lf A01;
                            public final Function2 A02;

                            @Override // p000X.InterfaceC17470kT
                            public Object emit(Object obj, InterfaceC09350Kg interfaceC09350Kg2) {
                                Object objA00 = AbstractC11390Ud.A00(obj, this.A00, interfaceC09350Kg2, this.A01, this.A02);
                                return objA00 != C0AY.A02 ? C0Es.A00 : objA00;
                            }

                            {
                                this.A01 = context2;
                                this.A00 = AbstractC42751uE.A01(context2);
                                this.A02 = new C11330Tw(null, interfaceC17470kT);
                            }
                        };
                    }
                    objA03 = A00(interfaceC17470kT, interfaceC09350Kg, interfaceC09530LfA00, new C0UT(null, abstractC09140Jd));
                } else {
                    objA03 = AbstractC09230Jo.A03(interfaceC09350Kg, interfaceC17470kT, abstractC09140Jd);
                }
            }
        }
        return objA03 != C0AY.A02 ? C0Es.A00 : objA03;
    }

    public AbstractC09140Jd(Integer num, InterfaceC09530Lf interfaceC09530Lf, InterfaceC17500kW interfaceC17500kW, int i) {
        super(num, interfaceC09530Lf, i);
        this.A00 = interfaceC17500kW;
    }

    @NeverInline
    public static /* synthetic */ Object A00(Object obj, InterfaceC09350Kg interfaceC09350Kg, InterfaceC09530Lf interfaceC09530Lf, Function2 function2) {
        return AbstractC11390Ud.A00(obj, AbstractC42751uE.A01(interfaceC09530Lf), interfaceC09350Kg, interfaceC09530Lf, function2);
    }

    @Override // p000X.AbstractC09230Jo
    public Object A05(C4KY c4ky, InterfaceC09350Kg interfaceC09350Kg) {
        return A01(interfaceC09350Kg, c4ky, this);
    }

    @Override // p000X.AbstractC09230Jo, p000X.InterfaceC17500kW
    public Object collect(InterfaceC17470kT interfaceC17470kT, InterfaceC09350Kg interfaceC09350Kg) {
        return A02(interfaceC09350Kg, interfaceC17470kT, this);
    }

    @Override // p000X.AbstractC09230Jo
    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append(this.A00);
        sbA0k.append(JavaProcFileReader.LS_SYMLINK_ARROW);
        return AnonymousClass001.A0e(super.toString(), sbA0k);
    }
}
