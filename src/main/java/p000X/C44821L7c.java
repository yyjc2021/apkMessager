package p000X;

import android.content.Context;
import com.facebook.messaging.msys.thread.aibot.repository.MetaAiRepository;
import dalvik.annotation.optimization.NeverInline;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* renamed from: X.L7c, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C44821L7c extends C0NU implements Function2 {

    /* renamed from: $t */
    public final int f2640$t;
    public int A00;
    public Object A01;
    public Object A02;
    public final Object A03;
    public final Object A04;
    public final boolean A05;
    public final boolean A06;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C44821L7c(Context context, C143036mS c143036mS, EnumC25928CKa enumC25928CKa, CQ1 cq1, InterfaceC09350Kg interfaceC09350Kg, boolean z, boolean z2) {
        super(2, interfaceC09350Kg);
        this.f2640$t = 4;
        this.A02 = c143036mS;
        this.A03 = context;
        this.A01 = enumC25928CKa;
        this.A04 = cq1;
        this.A05 = z;
        this.A06 = z2;
    }

    public static InterfaceC50575Oaq A00(Object obj, C44821L7c c44821L7c) {
        InterfaceC50575Oaq interfaceC50575Oaq = (InterfaceC50575Oaq) c44821L7c.A01;
        C0AX.A01(obj);
        return interfaceC50575Oaq;
    }

    @Override // p000X.AbstractC09620Lt
    public final InterfaceC09350Kg create(Object obj, InterfaceC09350Kg interfaceC09350Kg) {
        boolean z;
        boolean z2;
        C79B c79b;
        Function1 function1;
        int i;
        switch (this.f2640$t) {
            case 0:
                z = this.A05;
                z2 = this.A06;
                c79b = (C79B) this.A04;
                function1 = (Function1) this.A03;
                i = 0;
                break;
            case 1:
                z = this.A05;
                z2 = this.A06;
                c79b = (C79B) this.A04;
                function1 = (Function1) this.A03;
                i = 1;
                break;
            case 2:
                z = this.A05;
                z2 = this.A06;
                c79b = (C79B) this.A04;
                function1 = (Function1) this.A03;
                i = 2;
                break;
            case 3:
                z = this.A05;
                z2 = this.A06;
                c79b = (C79B) this.A04;
                function1 = (Function1) this.A03;
                i = 3;
                break;
            default:
                return new C44821L7c((Context) this.A03, (C143036mS) this.A02, (EnumC25928CKa) this.A01, (CQ1) this.A04, interfaceC09350Kg, this.A05, this.A06);
        }
        C44821L7c c44821L7c = new C44821L7c(c79b, interfaceC09350Kg, function1, i, z, z2);
        c44821L7c.A01 = obj;
        return c44821L7c;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((C44821L7c) create(obj, (InterfaceC09350Kg) obj2)).invokeSuspend(C0Es.A00);
    }

    /* JADX WARN: Code restructure failed: missing block: B:138:0x023f, code lost:
    
        if (p000X.AnonymousClass001.A1U(r13) != false) goto L155;
     */
    /* JADX WARN: Code restructure failed: missing block: B:139:0x0241, code lost:
    
        r1 = (p000X.C79B) r12.A04;
        r0 = r1.A00;
     */
    /* JADX WARN: Code restructure failed: missing block: B:140:0x0247, code lost:
    
        if (r0 != null) goto L142;
     */
    /* JADX WARN: Code restructure failed: missing block: B:141:0x0249, code lost:
    
        r0 = r1.A03();
     */
    /* JADX WARN: Code restructure failed: missing block: B:142:0x024d, code lost:
    
        r0.A03.A07(r0.A08, r0.A07);
     */
    /* JADX WARN: Code restructure failed: missing block: B:143:0x0256, code lost:
    
        return r2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0056, code lost:
    
        if (p000X.AnonymousClass001.A1U(r13) != false) goto L155;
     */
    /* JADX WARN: Code restructure failed: missing block: B:57:0x00ee, code lost:
    
        if (p000X.AnonymousClass001.A1U(r13) != false) goto L155;
     */
    /* JADX WARN: Code restructure failed: missing block: B:96:0x0198, code lost:
    
        if (((java.lang.Boolean) r13).booleanValue() != false) goto L155;
     */
    /* JADX WARN: Removed duplicated region for block: B:112:0x01d1  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x0208 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:125:0x0211  */
    /* JADX WARN: Removed duplicated region for block: B:157:0x0290 A[PHI: r6 r13
      0x0290: PHI (r6v4 X.Oaq) = (r6v3 X.Oaq), (r6v7 X.Oaq) binds: [B:154:0x0289, B:156:0x028c] A[DONT_GENERATE, DONT_INLINE]
      0x0290: PHI (r13v4 java.lang.Object) = (r13v3 java.lang.Object), (r13v0 java.lang.Object) binds: [B:154:0x0289, B:156:0x028c] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:159:0x0294  */
    /* JADX WARN: Removed duplicated region for block: B:168:0x02be  */
    /* JADX WARN: Removed duplicated region for block: B:173:0x02d8 A[PHI: r13
      0x02d8: PHI (r13v22 java.lang.Object) = 
      (r13v4 java.lang.Object)
      (r13v11 java.lang.Object)
      (r13v18 java.lang.Object)
      (r13v21 java.lang.Object)
      (r13v26 java.lang.Object)
     binds: [B:158:0x0292, B:124:0x020f, B:79:0x015b, B:86:0x0178, B:45:0x00c3] A[DONT_GENERATE, DONT_INLINE], RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:176:0x02dd  */
    /* JADX WARN: Removed duplicated region for block: B:178:0x02e5  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0089  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00bc A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00c5  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0121  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x0154 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:80:0x015d  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x017a A[RETURN] */
    @Override // p000X.AbstractC09620Lt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        Object obj2;
        InterfaceC50575Oaq interfaceC50575OaqA00;
        EnumC103264sD enumC103264sD;
        EnumC103264sD enumC103264sD2;
        int i;
        InterfaceC50575Oaq interfaceC50575OaqA002;
        EnumC103264sD enumC103264sD3;
        InterfaceC50575Oaq interfaceC50575OaqA003;
        EnumC103264sD enumC103264sD4;
        switch (this.f2640$t) {
            case 0:
                obj2 = C0AY.A02;
                int i2 = this.A00;
                if (i2 == 0) {
                    if (obj instanceof C0AK) {
                        C0AX.A01(obj);
                    }
                    interfaceC50575OaqA00 = (InterfaceC50575Oaq) this.A01;
                    if (this.A05) {
                        if (this.A06) {
                            enumC103264sD2 = EnumC103264sD.A02;
                            L74 l74 = new L74((InterfaceC09350Kg) null, this.A03, 30);
                            this.A01 = interfaceC50575OaqA00;
                            this.A02 = null;
                            this.A00 = 3;
                            obj = interfaceC50575OaqA00.DLx(enumC103264sD2, this, l74);
                            if (obj == obj2) {
                            }
                            if (!this.A06) {
                            }
                        }
                        enumC103264sD2 = EnumC103264sD.A03;
                        this.A01 = interfaceC50575OaqA00;
                        this.A02 = enumC103264sD2;
                        this.A00 = 1;
                        obj = interfaceC50575OaqA00.BSx(this);
                        if (obj == obj2) {
                            return obj2;
                        }
                        if (!((Boolean) obj).booleanValue()) {
                        }
                        L74 l742 = new L74((InterfaceC09350Kg) null, this.A03, 30);
                        this.A01 = interfaceC50575OaqA00;
                        this.A02 = null;
                        this.A00 = 3;
                        obj = interfaceC50575OaqA00.DLx(enumC103264sD2, this, l742);
                        if (obj == obj2) {
                        }
                        if (!this.A06) {
                        }
                    }
                    if (interfaceC50575OaqA00 == null) {
                        return ((Function1) this.A03).invoke(((InterfaceC50424OSc) interfaceC50575OaqA00).B8W());
                    }
                    C24750yX.A0K(interfaceC50575OaqA00, "null cannot be cast to non-null type androidx.room.coroutines.RawConnectionAccessor");
                    throw C0RU.createAndThrow();
                }
                if (i2 == 1) {
                    enumC103264sD2 = (EnumC103264sD) this.A02;
                    interfaceC50575OaqA00 = A00(obj, this);
                    if (!((Boolean) obj).booleanValue()) {
                        C79B c79b = (C79B) this.A04;
                        C102364qE c102364qEA03 = c79b.A00;
                        if (c102364qEA03 == null) {
                            c102364qEA03 = c79b.A03();
                        }
                        this.A01 = interfaceC50575OaqA00;
                        this.A02 = enumC103264sD2;
                        this.A00 = 2;
                        if (c102364qEA03.A00(this) == obj2) {
                            return obj2;
                        }
                    }
                    L74 l7422 = new L74((InterfaceC09350Kg) null, this.A03, 30);
                    this.A01 = interfaceC50575OaqA00;
                    this.A02 = null;
                    this.A00 = 3;
                    obj = interfaceC50575OaqA00.DLx(enumC103264sD2, this, l7422);
                    if (obj == obj2) {
                    }
                    if (!this.A06) {
                    }
                }
                if (i2 == 2) {
                    enumC103264sD2 = (EnumC103264sD) this.A02;
                    interfaceC50575OaqA00 = A00(obj, this);
                    L74 l74222 = new L74((InterfaceC09350Kg) null, this.A03, 30);
                    this.A01 = interfaceC50575OaqA00;
                    this.A02 = null;
                    this.A00 = 3;
                    obj = interfaceC50575OaqA00.DLx(enumC103264sD2, this, l74222);
                    if (obj == obj2) {
                        return obj2;
                    }
                    if (!this.A06) {
                    }
                }
                if (i2 == 3) {
                    interfaceC50575OaqA00 = A00(obj, this);
                    if (!this.A06) {
                        this.A01 = obj;
                        this.A00 = 4;
                        Boolean boolBSx = interfaceC50575OaqA00.BSx(this);
                        if (boolBSx != obj2) {
                            obj2 = obj;
                            obj = boolBSx;
                        }
                        return obj2;
                    }
                }
                if (i2 != 4) {
                    throw AnonymousClass001.A0N();
                }
                obj2 = this.A01;
                C0AX.A01(obj);
                break;
            case 1:
                obj2 = C0AY.A02;
                int i3 = this.A00;
                i = 5;
                if (i3 == 0) {
                    C0AX.A01(obj);
                    interfaceC50575OaqA002 = (InterfaceC50575Oaq) this.A01;
                    if (this.A05) {
                        if (this.A06) {
                            enumC103264sD3 = EnumC103264sD.A02;
                            L74 l743 = new L74((InterfaceC09350Kg) null, this.A03, 31);
                            this.A01 = interfaceC50575OaqA002;
                            this.A02 = null;
                            this.A00 = 3;
                            obj = interfaceC50575OaqA002.DLx(enumC103264sD3, this, l743);
                            if (obj == obj2) {
                            }
                            if (!this.A06) {
                            }
                        }
                        enumC103264sD3 = EnumC103264sD.A03;
                        this.A01 = interfaceC50575OaqA002;
                        this.A02 = enumC103264sD3;
                        this.A00 = 1;
                        obj = interfaceC50575OaqA002.BSx(this);
                        if (obj == obj2) {
                            return obj2;
                        }
                        if (!AnonymousClass001.A1U(obj)) {
                        }
                        L74 l7432 = new L74((InterfaceC09350Kg) null, this.A03, 31);
                        this.A01 = interfaceC50575OaqA002;
                        this.A02 = null;
                        this.A00 = 3;
                        obj = interfaceC50575OaqA002.DLx(enumC103264sD3, this, l7432);
                        if (obj == obj2) {
                        }
                        if (!this.A06) {
                        }
                    }
                    Function1 function1 = (Function1) this.A03;
                    this.A00 = i;
                    obj = function1.invoke(this);
                    return obj != obj2 ? obj2 : obj;
                }
                if (i3 == 1) {
                    enumC103264sD3 = (EnumC103264sD) this.A02;
                    interfaceC50575OaqA002 = A00(obj, this);
                    if (!AnonymousClass001.A1U(obj)) {
                        C102364qE c102364qEA032 = ((C79B) this.A04).A03();
                        this.A01 = interfaceC50575OaqA002;
                        this.A02 = enumC103264sD3;
                        this.A00 = 2;
                        if (c102364qEA032.A00(this) == obj2) {
                            return obj2;
                        }
                    }
                    L74 l74322 = new L74((InterfaceC09350Kg) null, this.A03, 31);
                    this.A01 = interfaceC50575OaqA002;
                    this.A02 = null;
                    this.A00 = 3;
                    obj = interfaceC50575OaqA002.DLx(enumC103264sD3, this, l74322);
                    if (obj == obj2) {
                    }
                    if (!this.A06) {
                    }
                }
                if (i3 == 2) {
                    enumC103264sD3 = (EnumC103264sD) this.A02;
                    interfaceC50575OaqA002 = A00(obj, this);
                    L74 l743222 = new L74((InterfaceC09350Kg) null, this.A03, 31);
                    this.A01 = interfaceC50575OaqA002;
                    this.A02 = null;
                    this.A00 = 3;
                    obj = interfaceC50575OaqA002.DLx(enumC103264sD3, this, l743222);
                    if (obj == obj2) {
                        return obj2;
                    }
                    if (!this.A06) {
                    }
                }
                if (i3 != 3) {
                    if (i3 == 4) {
                        obj2 = this.A01;
                        C0AX.A01(obj);
                        break;
                    }
                    C0AX.A01(obj);
                    return obj;
                }
                interfaceC50575OaqA002 = A00(obj, this);
                if (!this.A06) {
                    this.A01 = obj;
                    this.A00 = 4;
                    Boolean boolBSx2 = interfaceC50575OaqA002.BSx(this);
                    if (boolBSx2 != obj2) {
                        obj2 = obj;
                        obj = boolBSx2;
                    }
                    return obj2;
                }
            case 2:
                obj2 = C0AY.A02;
                int i4 = this.A00;
                i = 5;
                if (i4 != 0) {
                    if (i4 == 1) {
                        enumC103264sD4 = (EnumC103264sD) this.A02;
                        interfaceC50575OaqA003 = A00(obj, this);
                        if (!AnonymousClass001.A1U(obj)) {
                            C102364qE c102364qEA033 = ((C79B) this.A04).A03();
                            this.A01 = interfaceC50575OaqA003;
                            this.A02 = enumC103264sD4;
                            this.A00 = 2;
                            if (c102364qEA033.A00(this) == obj2) {
                                return obj2;
                            }
                        }
                        L74 l744 = new L74((InterfaceC09350Kg) null, this.A03, 32);
                        this.A01 = interfaceC50575OaqA003;
                        this.A02 = null;
                        this.A00 = 3;
                        obj = interfaceC50575OaqA003.DLx(enumC103264sD4, this, l744);
                        if (obj == obj2) {
                        }
                        if (!this.A06) {
                        }
                    }
                    if (i4 == 2) {
                        enumC103264sD4 = (EnumC103264sD) this.A02;
                        interfaceC50575OaqA003 = A00(obj, this);
                        L74 l7442 = new L74((InterfaceC09350Kg) null, this.A03, 32);
                        this.A01 = interfaceC50575OaqA003;
                        this.A02 = null;
                        this.A00 = 3;
                        obj = interfaceC50575OaqA003.DLx(enumC103264sD4, this, l7442);
                        if (obj == obj2) {
                            return obj2;
                        }
                        if (!this.A06) {
                        }
                    }
                    if (i4 != 3) {
                        if (i4 == 4) {
                            obj2 = this.A01;
                            C0AX.A01(obj);
                            break;
                        }
                        C0AX.A01(obj);
                        return obj;
                    }
                    interfaceC50575OaqA003 = A00(obj, this);
                    if (!this.A06) {
                        this.A01 = obj;
                        this.A00 = 4;
                        Boolean boolBSx3 = interfaceC50575OaqA003.BSx(this);
                        if (boolBSx3 != obj2) {
                            obj2 = obj;
                            obj = boolBSx3;
                        }
                        return obj2;
                    }
                }
                C0AX.A01(obj);
                interfaceC50575OaqA003 = (InterfaceC50575Oaq) this.A01;
                if (this.A05) {
                    if (this.A06) {
                        enumC103264sD4 = EnumC103264sD.A02;
                        L74 l74422 = new L74((InterfaceC09350Kg) null, this.A03, 32);
                        this.A01 = interfaceC50575OaqA003;
                        this.A02 = null;
                        this.A00 = 3;
                        obj = interfaceC50575OaqA003.DLx(enumC103264sD4, this, l74422);
                        if (obj == obj2) {
                        }
                        if (!this.A06) {
                        }
                    }
                    enumC103264sD4 = EnumC103264sD.A03;
                    this.A01 = interfaceC50575OaqA003;
                    this.A02 = enumC103264sD4;
                    this.A00 = 1;
                    obj = interfaceC50575OaqA003.BSx(this);
                    if (obj == obj2) {
                        return obj2;
                    }
                    if (!AnonymousClass001.A1U(obj)) {
                    }
                    L74 l744222 = new L74((InterfaceC09350Kg) null, this.A03, 32);
                    this.A01 = interfaceC50575OaqA003;
                    this.A02 = null;
                    this.A00 = 3;
                    obj = interfaceC50575OaqA003.DLx(enumC103264sD4, this, l744222);
                    if (obj == obj2) {
                    }
                    if (!this.A06) {
                    }
                }
                Function1 function12 = (Function1) this.A03;
                this.A00 = i;
                obj = function12.invoke(this);
                if (obj != obj2) {
                }
                break;
            case 3:
                obj2 = C0AY.A02;
                int i5 = this.A00;
                if (i5 == 0) {
                    if (obj instanceof C0AK) {
                        C0AX.A01(obj);
                    }
                    interfaceC50575OaqA00 = (InterfaceC50575Oaq) this.A01;
                    if (this.A05) {
                        if (this.A06) {
                            enumC103264sD = EnumC103264sD.A02;
                            L74 l745 = new L74((InterfaceC09350Kg) null, this.A03, 34);
                            this.A01 = interfaceC50575OaqA00;
                            this.A02 = null;
                            this.A00 = 3;
                            obj = interfaceC50575OaqA00.DLx(enumC103264sD, this, l745);
                            if (obj != obj2) {
                            }
                            return obj2;
                        }
                        enumC103264sD = EnumC103264sD.A03;
                        this.A01 = interfaceC50575OaqA00;
                        this.A02 = enumC103264sD;
                        this.A00 = 1;
                        obj = interfaceC50575OaqA00.BSx(this);
                        if (obj == obj2) {
                            return obj2;
                        }
                        if (!AnonymousClass001.A1U(obj)) {
                        }
                        L74 l7452 = new L74((InterfaceC09350Kg) null, this.A03, 34);
                        this.A01 = interfaceC50575OaqA00;
                        this.A02 = null;
                        this.A00 = 3;
                        obj = interfaceC50575OaqA00.DLx(enumC103264sD, this, l7452);
                        if (obj != obj2) {
                        }
                        return obj2;
                    }
                    if (interfaceC50575OaqA00 == null) {
                    }
                } else {
                    if (i5 == 1) {
                        enumC103264sD = (EnumC103264sD) this.A02;
                        interfaceC50575OaqA00 = A00(obj, this);
                        if (!AnonymousClass001.A1U(obj)) {
                            C102364qE c102364qEA034 = ((C79B) this.A04).A03();
                            this.A01 = interfaceC50575OaqA00;
                            this.A02 = enumC103264sD;
                            this.A00 = 2;
                            if (c102364qEA034.A00(this) == obj2) {
                                return obj2;
                            }
                        }
                        L74 l74522 = new L74((InterfaceC09350Kg) null, this.A03, 34);
                        this.A01 = interfaceC50575OaqA00;
                        this.A02 = null;
                        this.A00 = 3;
                        obj = interfaceC50575OaqA00.DLx(enumC103264sD, this, l74522);
                        if (obj != obj2) {
                        }
                        return obj2;
                    }
                    if (i5 == 2) {
                        enumC103264sD = (EnumC103264sD) this.A02;
                        interfaceC50575OaqA00 = A00(obj, this);
                        L74 l745222 = new L74((InterfaceC09350Kg) null, this.A03, 34);
                        this.A01 = interfaceC50575OaqA00;
                        this.A02 = null;
                        this.A00 = 3;
                        obj = interfaceC50575OaqA00.DLx(enumC103264sD, this, l745222);
                        if (obj != obj2) {
                            if (!this.A06) {
                            }
                        }
                        return obj2;
                    }
                    if (i5 == 3) {
                        interfaceC50575OaqA00 = A00(obj, this);
                        if (!this.A06) {
                            this.A01 = obj;
                            this.A00 = 4;
                            Boolean boolBSx4 = interfaceC50575OaqA00.BSx(this);
                            if (boolBSx4 != obj2) {
                                obj2 = obj;
                                obj = boolBSx4;
                            }
                            return obj2;
                        }
                    }
                    if (i5 != 4) {
                        throw AnonymousClass001.A0N();
                    }
                    obj2 = this.A01;
                    C0AX.A01(obj);
                    break;
                }
                break;
            default:
                C0AY c0ay = C0AY.A02;
                int i6 = this.A00;
                if (i6 == 0) {
                    C0AX.A01(obj);
                    MetaAiRepository metaAiRepositoryA05 = C143036mS.A05((C143036mS) this.A02);
                    EnumC25928CKa enumC25928CKa = (EnumC25928CKa) this.A01;
                    CQ1 cq1 = (CQ1) this.A04;
                    boolean z = this.A05;
                    boolean z2 = this.A06;
                    this.A00 = 1;
                    if (metaAiRepositoryA05.A03(enumC25928CKa, cq1, this, z, z2) == c0ay) {
                        return c0ay;
                    }
                } else {
                    if (i6 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(obj);
                }
                return C0Es.A00;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @NeverInline
    public C44821L7c(C79B c79b, InterfaceC09350Kg interfaceC09350Kg, Function1 function1, int i, boolean z, boolean z2) {
        super(2, interfaceC09350Kg);
        this.f2640$t = i;
        this.A05 = z;
        this.A06 = z2;
        this.A04 = c79b;
        this.A03 = function1;
    }
}
