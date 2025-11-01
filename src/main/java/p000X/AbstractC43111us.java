package p000X;

import java.util.Map;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* renamed from: X.1us */
/* loaded from: classes2.dex */
public abstract class AbstractC43111us {
    public static final C43121ut A00(final Integer num, final int i) {
        int i2;
        final int i3 = 1;
        if (i == -2) {
            if (num == C0RG.A00) {
                AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = C43121ut.A05;
                C43101ur c43101ur = InterfaceC43091uq.A00;
                i2 = C43101ur.A00;
                return new C43121ut(i2);
            }
            return new C43121ut(num, i3) { // from class: X.4sL
                public final Integer A00;

                {
                    super(i3);
                    this.A00 = num;
                    if (num == C0RG.A00) {
                        Map map = C08O.A03;
                        throw C18O.A0S("This implementation does not support suspension for senders, use ", AbstractC069208n.A01(C43121ut.class), " instead");
                    }
                    if (i3 < 1) {
                        throw AbstractC10760Rg.A05("Buffered channel capacity must be at least 1, but ", " was specified", i3);
                    }
                }

                private final Object A04(Object obj) {
                    C43141uv c43141uvA06;
                    InterfaceC88844Cg interfaceC88844Cg;
                    if (this.A00 != C0RG.A0C) {
                        Object obj2 = AbstractC43131uu.A03;
                        C43141uv c43141uv = (C43141uv) C43121ut.A09.get(this);
                        while (true) {
                            long andIncrement = C43121ut.A04.getAndIncrement(this);
                            long j = andIncrement & 1152921504606846975L;
                            boolean zA0I = C43121ut.A0I(this, andIncrement, false);
                            int i4 = AbstractC43131uu.A01;
                            long j2 = i4;
                            long j3 = j / j2;
                            int i5 = (int) (j % j2);
                            if (((AbstractC878247c) c43141uv).A00 != j3) {
                                c43141uvA06 = C43121ut.A06(this, c43141uv, j3);
                                if (c43141uvA06 == null) {
                                    if (zA0I) {
                                        break;
                                    }
                                }
                            } else {
                                c43141uvA06 = c43141uv;
                            }
                            int iA00 = C43121ut.A00(obj, obj2, this, c43141uvA06, i5, j, zA0I);
                            if (iA00 == 0) {
                                c43141uvA06.A01();
                                break;
                            }
                            if (iA00 == 1) {
                                break;
                            }
                            if (iA00 != 2) {
                                if (iA00 == 3) {
                                    throw AnonymousClass001.A0P("unexpected");
                                }
                                if (iA00 != 4) {
                                    c43141uvA06.A01();
                                    c43141uv = c43141uvA06;
                                } else if (j < C43121ut.A03.get(this)) {
                                    c43141uvA06.A01();
                                }
                            } else if (zA0I) {
                                c43141uvA06.A05();
                            } else {
                                if ((obj2 instanceof InterfaceC88844Cg) && (interfaceC88844Cg = (InterfaceC88844Cg) obj2) != null) {
                                    interfaceC88844Cg.BUs(c43141uvA06, i5 + i4);
                                }
                                C43121ut.A09(this, (((AbstractC878247c) c43141uvA06).A00 * j2) + i5);
                            }
                        }
                        return new C103774tF(A0L());
                    }
                    Object objDGA = super.DGA(obj);
                    if ((!(objDGA instanceof C43251vD)) || (objDGA instanceof C103774tF)) {
                        return objDGA;
                    }
                    return C0Es.A00;
                }

                @Override // p000X.C43121ut
                public boolean A0N() {
                    return this.A00 == C0RG.A01;
                }

                @Override // p000X.C43121ut, p000X.InterfaceC89424Fb
                public Object Cuo(Object obj, InterfaceC09350Kg interfaceC09350Kg) throws Throwable {
                    if (A04(obj) instanceof C103774tF) {
                        throw A0L();
                    }
                    return C0Es.A00;
                }

                @Override // p000X.C43121ut, p000X.InterfaceC89424Fb
                public Object DGA(Object obj) {
                    return A04(obj);
                }
            };
        }
        if (i == -1) {
            if (num != C0RG.A00) {
                throw AnonymousClass001.A0L("CONFLATED capacity cannot be used with non-default onBufferOverflow");
            }
            final Integer num2 = C0RG.A01;
            return new C43121ut(num2, i3) { // from class: X.4sL
                public final Integer A00;

                {
                    super(i3);
                    this.A00 = num2;
                    if (num2 == C0RG.A00) {
                        Map map = C08O.A03;
                        throw C18O.A0S("This implementation does not support suspension for senders, use ", AbstractC069208n.A01(C43121ut.class), " instead");
                    }
                    if (i3 < 1) {
                        throw AbstractC10760Rg.A05("Buffered channel capacity must be at least 1, but ", " was specified", i3);
                    }
                }

                private final Object A04(Object obj) {
                    C43141uv c43141uvA06;
                    InterfaceC88844Cg interfaceC88844Cg;
                    if (this.A00 != C0RG.A0C) {
                        Object obj2 = AbstractC43131uu.A03;
                        C43141uv c43141uv = (C43141uv) C43121ut.A09.get(this);
                        while (true) {
                            long andIncrement = C43121ut.A04.getAndIncrement(this);
                            long j = andIncrement & 1152921504606846975L;
                            boolean zA0I = C43121ut.A0I(this, andIncrement, false);
                            int i4 = AbstractC43131uu.A01;
                            long j2 = i4;
                            long j3 = j / j2;
                            int i5 = (int) (j % j2);
                            if (((AbstractC878247c) c43141uv).A00 != j3) {
                                c43141uvA06 = C43121ut.A06(this, c43141uv, j3);
                                if (c43141uvA06 == null) {
                                    if (zA0I) {
                                        break;
                                    }
                                }
                            } else {
                                c43141uvA06 = c43141uv;
                            }
                            int iA00 = C43121ut.A00(obj, obj2, this, c43141uvA06, i5, j, zA0I);
                            if (iA00 == 0) {
                                c43141uvA06.A01();
                                break;
                            }
                            if (iA00 == 1) {
                                break;
                            }
                            if (iA00 != 2) {
                                if (iA00 == 3) {
                                    throw AnonymousClass001.A0P("unexpected");
                                }
                                if (iA00 != 4) {
                                    c43141uvA06.A01();
                                    c43141uv = c43141uvA06;
                                } else if (j < C43121ut.A03.get(this)) {
                                    c43141uvA06.A01();
                                }
                            } else if (zA0I) {
                                c43141uvA06.A05();
                            } else {
                                if ((obj2 instanceof InterfaceC88844Cg) && (interfaceC88844Cg = (InterfaceC88844Cg) obj2) != null) {
                                    interfaceC88844Cg.BUs(c43141uvA06, i5 + i4);
                                }
                                C43121ut.A09(this, (((AbstractC878247c) c43141uvA06).A00 * j2) + i5);
                            }
                        }
                        return new C103774tF(A0L());
                    }
                    Object objDGA = super.DGA(obj);
                    if ((!(objDGA instanceof C43251vD)) || (objDGA instanceof C103774tF)) {
                        return objDGA;
                    }
                    return C0Es.A00;
                }

                @Override // p000X.C43121ut
                public boolean A0N() {
                    return this.A00 == C0RG.A01;
                }

                @Override // p000X.C43121ut, p000X.InterfaceC89424Fb
                public Object Cuo(Object obj, InterfaceC09350Kg interfaceC09350Kg) throws Throwable {
                    if (A04(obj) instanceof C103774tF) {
                        throw A0L();
                    }
                    return C0Es.A00;
                }

                @Override // p000X.C43121ut, p000X.InterfaceC89424Fb
                public Object DGA(Object obj) {
                    return A04(obj);
                }
            };
        }
        if (i == 0) {
            if (num == C0RG.A00) {
                i2 = 0;
            }
            return new C43121ut(num, i3) { // from class: X.4sL
                public final Integer A00;

                {
                    super(i3);
                    this.A00 = num;
                    if (num == C0RG.A00) {
                        Map map = C08O.A03;
                        throw C18O.A0S("This implementation does not support suspension for senders, use ", AbstractC069208n.A01(C43121ut.class), " instead");
                    }
                    if (i3 < 1) {
                        throw AbstractC10760Rg.A05("Buffered channel capacity must be at least 1, but ", " was specified", i3);
                    }
                }

                private final Object A04(Object obj) {
                    C43141uv c43141uvA06;
                    InterfaceC88844Cg interfaceC88844Cg;
                    if (this.A00 != C0RG.A0C) {
                        Object obj2 = AbstractC43131uu.A03;
                        C43141uv c43141uv = (C43141uv) C43121ut.A09.get(this);
                        while (true) {
                            long andIncrement = C43121ut.A04.getAndIncrement(this);
                            long j = andIncrement & 1152921504606846975L;
                            boolean zA0I = C43121ut.A0I(this, andIncrement, false);
                            int i4 = AbstractC43131uu.A01;
                            long j2 = i4;
                            long j3 = j / j2;
                            int i5 = (int) (j % j2);
                            if (((AbstractC878247c) c43141uv).A00 != j3) {
                                c43141uvA06 = C43121ut.A06(this, c43141uv, j3);
                                if (c43141uvA06 == null) {
                                    if (zA0I) {
                                        break;
                                    }
                                }
                            } else {
                                c43141uvA06 = c43141uv;
                            }
                            int iA00 = C43121ut.A00(obj, obj2, this, c43141uvA06, i5, j, zA0I);
                            if (iA00 == 0) {
                                c43141uvA06.A01();
                                break;
                            }
                            if (iA00 == 1) {
                                break;
                            }
                            if (iA00 != 2) {
                                if (iA00 == 3) {
                                    throw AnonymousClass001.A0P("unexpected");
                                }
                                if (iA00 != 4) {
                                    c43141uvA06.A01();
                                    c43141uv = c43141uvA06;
                                } else if (j < C43121ut.A03.get(this)) {
                                    c43141uvA06.A01();
                                }
                            } else if (zA0I) {
                                c43141uvA06.A05();
                            } else {
                                if ((obj2 instanceof InterfaceC88844Cg) && (interfaceC88844Cg = (InterfaceC88844Cg) obj2) != null) {
                                    interfaceC88844Cg.BUs(c43141uvA06, i5 + i4);
                                }
                                C43121ut.A09(this, (((AbstractC878247c) c43141uvA06).A00 * j2) + i5);
                            }
                        }
                        return new C103774tF(A0L());
                    }
                    Object objDGA = super.DGA(obj);
                    if ((!(objDGA instanceof C43251vD)) || (objDGA instanceof C103774tF)) {
                        return objDGA;
                    }
                    return C0Es.A00;
                }

                @Override // p000X.C43121ut
                public boolean A0N() {
                    return this.A00 == C0RG.A01;
                }

                @Override // p000X.C43121ut, p000X.InterfaceC89424Fb
                public Object Cuo(Object obj, InterfaceC09350Kg interfaceC09350Kg) throws Throwable {
                    if (A04(obj) instanceof C103774tF) {
                        throw A0L();
                    }
                    return C0Es.A00;
                }

                @Override // p000X.C43121ut, p000X.InterfaceC89424Fb
                public Object DGA(Object obj) {
                    return A04(obj);
                }
            };
        }
        i2 = Integer.MAX_VALUE;
        if (i != Integer.MAX_VALUE) {
            return num == C0RG.A00 ? new C43121ut(i) : new C43121ut(num, i) { // from class: X.4sL
                public final Integer A00;

                {
                    super(i);
                    this.A00 = num;
                    if (num == C0RG.A00) {
                        Map map = C08O.A03;
                        throw C18O.A0S("This implementation does not support suspension for senders, use ", AbstractC069208n.A01(C43121ut.class), " instead");
                    }
                    if (i < 1) {
                        throw AbstractC10760Rg.A05("Buffered channel capacity must be at least 1, but ", " was specified", i);
                    }
                }

                private final Object A04(Object obj) {
                    C43141uv c43141uvA06;
                    InterfaceC88844Cg interfaceC88844Cg;
                    if (this.A00 != C0RG.A0C) {
                        Object obj2 = AbstractC43131uu.A03;
                        C43141uv c43141uv = (C43141uv) C43121ut.A09.get(this);
                        while (true) {
                            long andIncrement = C43121ut.A04.getAndIncrement(this);
                            long j = andIncrement & 1152921504606846975L;
                            boolean zA0I = C43121ut.A0I(this, andIncrement, false);
                            int i4 = AbstractC43131uu.A01;
                            long j2 = i4;
                            long j3 = j / j2;
                            int i5 = (int) (j % j2);
                            if (((AbstractC878247c) c43141uv).A00 != j3) {
                                c43141uvA06 = C43121ut.A06(this, c43141uv, j3);
                                if (c43141uvA06 == null) {
                                    if (zA0I) {
                                        break;
                                    }
                                }
                            } else {
                                c43141uvA06 = c43141uv;
                            }
                            int iA00 = C43121ut.A00(obj, obj2, this, c43141uvA06, i5, j, zA0I);
                            if (iA00 == 0) {
                                c43141uvA06.A01();
                                break;
                            }
                            if (iA00 == 1) {
                                break;
                            }
                            if (iA00 != 2) {
                                if (iA00 == 3) {
                                    throw AnonymousClass001.A0P("unexpected");
                                }
                                if (iA00 != 4) {
                                    c43141uvA06.A01();
                                    c43141uv = c43141uvA06;
                                } else if (j < C43121ut.A03.get(this)) {
                                    c43141uvA06.A01();
                                }
                            } else if (zA0I) {
                                c43141uvA06.A05();
                            } else {
                                if ((obj2 instanceof InterfaceC88844Cg) && (interfaceC88844Cg = (InterfaceC88844Cg) obj2) != null) {
                                    interfaceC88844Cg.BUs(c43141uvA06, i5 + i4);
                                }
                                C43121ut.A09(this, (((AbstractC878247c) c43141uvA06).A00 * j2) + i5);
                            }
                        }
                        return new C103774tF(A0L());
                    }
                    Object objDGA = super.DGA(obj);
                    if ((!(objDGA instanceof C43251vD)) || (objDGA instanceof C103774tF)) {
                        return objDGA;
                    }
                    return C0Es.A00;
                }

                @Override // p000X.C43121ut
                public boolean A0N() {
                    return this.A00 == C0RG.A01;
                }

                @Override // p000X.C43121ut, p000X.InterfaceC89424Fb
                public Object Cuo(Object obj, InterfaceC09350Kg interfaceC09350Kg) throws Throwable {
                    if (A04(obj) instanceof C103774tF) {
                        throw A0L();
                    }
                    return C0Es.A00;
                }

                @Override // p000X.C43121ut, p000X.InterfaceC89424Fb
                public Object DGA(Object obj) {
                    return A04(obj);
                }
            };
        }
        return new C43121ut(i2);
    }
}
