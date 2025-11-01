package p000X;

import kotlin.jvm.functions.Function0;

/* renamed from: X.2Fs, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public abstract class AbstractC49422Fs {
    public static final C49452Fw A00(final InterfaceC883549s interfaceC883549s, Object obj, final Function0 function0) {
        return new C49452Fw(new C4H0(interfaceC883549s, function0) { // from class: X.2Ft
            public final InterfaceC883549s A00;
            public final C49442Fu A01 = new C49442Fu();
            public final InterfaceC90814Lr A02;
            public final Function0 A03;

            {
                this.A03 = function0;
                this.A00 = interfaceC883549s;
                this.A02 = new C2Fv(interfaceC883549s.getClass());
            }

            @Override // p000X.C4H0
            public /* bridge */ /* synthetic */ Object ABe(InterfaceC89194Dx interfaceC89194Dx, Object obj2, Object obj3, Object obj4) {
                C24750yX.A0G(interfaceC89194Dx, 0);
                C49442Fu c49442Fu = this.A01;
                c49442Fu.A00 = interfaceC89194Dx;
                try {
                    return this.A00.ABU(c49442Fu, obj2, obj4);
                } finally {
                    c49442Fu.A00 = null;
                }
            }

            @Override // p000X.C4H0
            public String Ajd() {
                return AbstractC10760Rg.A0Z("binder:", (String) this.A03.invoke());
            }

            @Override // p000X.C4H0
            public InterfaceC90814Lr Aux() {
                return this.A02;
            }

            @Override // p000X.C4H0
            public boolean D95(Object obj2, Object obj3, Object obj4, Object obj5) {
                return this.A00.D95(obj2, obj3, obj4, obj5);
            }

            @Override // p000X.C4H0
            public /* bridge */ /* synthetic */ void DGK(InterfaceC89194Dx interfaceC89194Dx, Object obj2, Object obj3, Object obj4, Object obj5) {
                C2K7 c2k7 = (C2K7) obj5;
                C24750yX.A0G(interfaceC89194Dx, 0);
                C49442Fu c49442Fu = this.A01;
                c49442Fu.A00 = interfaceC89194Dx;
                if (c2k7 != null) {
                    try {
                        c2k7.A00.invoke();
                    } finally {
                        c49442Fu.A00 = null;
                    }
                }
            }
        }, obj);
    }
}
