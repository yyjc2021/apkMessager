package p000X;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* renamed from: X.0VW */
/* loaded from: classes.dex */
public final class C0VW extends AbstractC11830Vx implements C0WC, InterfaceC17500kW, InterfaceC17490kV {
    public static final /* synthetic */ AtomicReferenceFieldUpdater A01 = AtomicReferenceFieldUpdater.newUpdater(C0VW.class, Object.class, "_state$volatile");
    public int A00;
    public volatile /* synthetic */ Object _state$volatile;

    public static final boolean A00(Object obj, Object obj2, C0VW c0vw) {
        boolean z;
        int i;
        int i2;
        synchronized (c0vw) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = A01;
            Object obj3 = atomicReferenceFieldUpdater.get(c0vw);
            z = false;
            if (obj == null || C24750yX.areEqual(obj3, obj)) {
                z = true;
                if (!C24750yX.areEqual(obj3, obj2)) {
                    atomicReferenceFieldUpdater.set(c0vw, obj2);
                    int i3 = c0vw.A00;
                    if ((i3 & 1) == 0) {
                        int i4 = i3 + 1;
                        c0vw.A00 = i4;
                        AbstractC11820Vw[] abstractC11820VwArr = c0vw.A01;
                        while (true) {
                            C0VK[] c0vkArr = (C0VK[]) abstractC11820VwArr;
                            if (c0vkArr != null) {
                                for (C0VK c0vk : c0vkArr) {
                                    if (c0vk != null) {
                                        c0vk.A03();
                                    }
                                }
                            }
                            synchronized (c0vw) {
                                i2 = c0vw.A00;
                                if (i2 == i4) {
                                    break;
                                }
                                abstractC11820VwArr = c0vw.A01;
                            }
                            i4 = i2;
                        }
                        i = i4 + 1;
                    } else {
                        i = i3 + 2;
                    }
                    c0vw.A00 = i;
                }
            }
        }
        return z;
    }

    @Override // p000X.AbstractC11830Vx
    public /* bridge */ /* synthetic */ AbstractC11820Vw[] A0E() {
        return new C0VK[2];
    }

    @Override // p000X.AbstractC11830Vx
    public /* bridge */ /* synthetic */ AbstractC11820Vw A0D() {
        return new C0VK();
    }

    @Override // p000X.C0WC
    public boolean AH4(Object obj, Object obj2) {
        if (obj == null) {
            obj = AbstractC07280Ac.A01;
        }
        if (obj2 == null) {
            obj2 = AbstractC07280Ac.A01;
        }
        return A00(obj, obj2, this);
    }

    /* JADX WARN: Code restructure failed: missing block: B:32:0x0019, code lost:
    
        if (r2 == p000X.C0RG.A00) goto L33;
     */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0009  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0017  */
    @Override // p000X.InterfaceC17490kV
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public InterfaceC17500kW AVh(Integer num, InterfaceC09530Lf interfaceC09530Lf, int i) {
        if (i >= 0) {
            if (i < 2) {
                if (num != C0RG.A01) {
                    if (i == 0) {
                    }
                }
                return this;
            }
            return new C0O7(num, interfaceC09530Lf, this, i);
        }
        if (i != -2) {
            if (i == -3) {
            }
            return new C0O7(num, interfaceC09530Lf, this, i);
        }
        if (num != C0RG.A01) {
        }
        return this;
    }

    @Override // p000X.InterfaceC12030Wt
    public void Cs4() {
        throw AnonymousClass001.A0q("MutableStateFlow.resetReplayCache is not supported");
    }

    @Override // p000X.C0WC
    public void D60(Object obj) {
        if (obj == null) {
            obj = AbstractC07280Ac.A01;
        }
        A00(null, obj, this);
    }

    /* JADX WARN: Path cross not found for [B:103:0x00ac, B:105:0x00b2], limit reached: 66 */
    /* JADX WARN: Path cross not found for [B:105:0x00b2, B:103:0x00ac], limit reached: 66 */
    /* JADX WARN: Path cross not found for [B:105:0x00b2, B:114:0x00d3], limit reached: 66 */
    /* JADX WARN: Path cross not found for [B:120:0x00e9, B:99:0x009f], limit reached: 66 */
    /* JADX WARN: Removed duplicated region for block: B:101:0x00a7 A[Catch: all -> 0x00ff, TryCatch #1 {all -> 0x00ff, blocks: (B:96:0x0098, B:98:0x009c, B:99:0x009f, B:101:0x00a7, B:103:0x00ac, B:114:0x00d3, B:116:0x00dd, B:117:0x00e4, B:118:0x00e5, B:120:0x00e9, B:105:0x00b2, B:108:0x00b8, B:111:0x00cc, B:113:0x00d0, B:94:0x0087, B:95:0x008a), top: B:130:0x001c }] */
    /* JADX WARN: Removed duplicated region for block: B:103:0x00ac A[Catch: all -> 0x00ff, TryCatch #1 {all -> 0x00ff, blocks: (B:96:0x0098, B:98:0x009c, B:99:0x009f, B:101:0x00a7, B:103:0x00ac, B:114:0x00d3, B:116:0x00dd, B:117:0x00e4, B:118:0x00e5, B:120:0x00e9, B:105:0x00b2, B:108:0x00b8, B:111:0x00cc, B:113:0x00d0, B:94:0x0087, B:95:0x008a), top: B:130:0x001c }] */
    /* JADX WARN: Removed duplicated region for block: B:107:0x00b7  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x00ca  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x00dd A[Catch: all -> 0x00ff, TryCatch #1 {all -> 0x00ff, blocks: (B:96:0x0098, B:98:0x009c, B:99:0x009f, B:101:0x00a7, B:103:0x00ac, B:114:0x00d3, B:116:0x00dd, B:117:0x00e4, B:118:0x00e5, B:120:0x00e9, B:105:0x00b2, B:108:0x00b8, B:111:0x00cc, B:113:0x00d0, B:94:0x0087, B:95:0x008a), top: B:130:0x001c }] */
    /* JADX WARN: Removed duplicated region for block: B:118:0x00e5 A[Catch: all -> 0x00ff, TryCatch #1 {all -> 0x00ff, blocks: (B:96:0x0098, B:98:0x009c, B:99:0x009f, B:101:0x00a7, B:103:0x00ac, B:114:0x00d3, B:116:0x00dd, B:117:0x00e4, B:118:0x00e5, B:120:0x00e9, B:105:0x00b2, B:108:0x00b8, B:111:0x00cc, B:113:0x00d0, B:94:0x0087, B:95:0x008a), top: B:130:0x001c }] */
    /* JADX WARN: Removed duplicated region for block: B:79:0x0037  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:119:0x00e7 -> B:99:0x009f). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:121:0x00f9 -> B:99:0x009f). Please report as a decompilation issue!!! */
    @Override // p000X.InterfaceC12090Wz, p000X.InterfaceC17500kW
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object collect(InterfaceC17470kT interfaceC17470kT, InterfaceC09350Kg interfaceC09350Kg) throws Throwable {
        C0BR c0br;
        C0VK c0vk;
        AbstractC11830Vx abstractC11830Vx;
        InterfaceC880948m interfaceC880948m;
        Object obj;
        Object andSet;
        Object obj2;
        Object obj3;
        if (interfaceC09350Kg instanceof C0BR) {
            c0br = (C0BR) interfaceC09350Kg;
            int i = c0br.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c0br.label = i - Integer.MIN_VALUE;
            } else {
                c0br = new C0BR(interfaceC09350Kg, this);
            }
        }
        Object obj4 = c0br.result;
        C0AY c0ay = C0AY.A02;
        int i2 = c0br.label;
        try {
            if (i2 == 0) {
                if (obj4 instanceof C0AK) {
                    C0AX.A01(obj4);
                }
                c0vk = (C0VK) A0B();
                try {
                    if (interfaceC17470kT instanceof C0BS) {
                        c0br.L$0 = this;
                        c0br.L$1 = interfaceC17470kT;
                        c0br.L$2 = c0vk;
                        c0br.label = 1;
                        if (((C0BS) interfaceC17470kT).A00(c0br) == c0ay) {
                            return c0ay;
                        }
                    }
                    abstractC11830Vx = this;
                } catch (Throwable th) {
                    th = th;
                    abstractC11830Vx = this;
                    abstractC11830Vx.A0C(c0vk);
                    throw th;
                }
            } else if (i2 == 1) {
                c0vk = (C0VK) c0br.L$2;
                interfaceC17470kT = (InterfaceC17470kT) c0br.L$1;
                abstractC11830Vx = (AbstractC11830Vx) c0br.L$0;
                C0AX.A01(obj4);
            } else {
                if (i2 != 2) {
                    if (i2 != 3) {
                        throw AnonymousClass001.A0N();
                    }
                    obj = c0br.L$4;
                    interfaceC880948m = (InterfaceC880948m) c0br.L$3;
                    c0vk = (C0VK) c0br.L$2;
                    interfaceC17470kT = (InterfaceC17470kT) c0br.L$1;
                    abstractC11830Vx = (AbstractC11830Vx) c0br.L$0;
                    if (obj4 instanceof C0AK) {
                        C0AX.A01(obj4);
                    }
                    obj2 = A01.get(abstractC11830Vx);
                    if (interfaceC880948m != null) {
                        AbstractC42861uR.A02(interfaceC880948m);
                    }
                    if (obj != null || !obj.equals(obj2)) {
                        obj3 = obj2;
                        if (obj2 == AbstractC07280Ac.A01) {
                            obj3 = null;
                        }
                        c0br.L$0 = abstractC11830Vx;
                        c0br.L$1 = interfaceC17470kT;
                        c0br.L$2 = c0vk;
                        c0br.L$3 = interfaceC880948m;
                        c0br.L$4 = obj2;
                        c0br.label = 2;
                        if (interfaceC17470kT.emit(obj3, c0br) != c0ay) {
                            obj = obj2;
                        }
                        return c0ay;
                    }
                    andSet = c0vk.A00.getAndSet(AbstractC07270Ab.A00);
                    if (andSet == null) {
                        C24750yX.A08();
                        throw C0RU.createAndThrow();
                    }
                    if (andSet != AbstractC07270Ab.A01) {
                        c0br.L$0 = abstractC11830Vx;
                        c0br.L$1 = interfaceC17470kT;
                        c0br.L$2 = c0vk;
                        c0br.L$3 = interfaceC880948m;
                        c0br.L$4 = obj;
                        c0br.label = 3;
                        if (c0vk.A02(c0br) != c0ay) {
                        }
                        return c0ay;
                    }
                    obj2 = A01.get(abstractC11830Vx);
                    if (interfaceC880948m != null) {
                    }
                    if (obj != null) {
                    }
                    obj3 = obj2;
                    if (obj2 == AbstractC07280Ac.A01) {
                    }
                    c0br.L$0 = abstractC11830Vx;
                    c0br.L$1 = interfaceC17470kT;
                    c0br.L$2 = c0vk;
                    c0br.L$3 = interfaceC880948m;
                    c0br.L$4 = obj2;
                    c0br.label = 2;
                    if (interfaceC17470kT.emit(obj3, c0br) != c0ay) {
                    }
                    return c0ay;
                }
                obj = c0br.L$4;
                interfaceC880948m = (InterfaceC880948m) c0br.L$3;
                c0vk = (C0VK) c0br.L$2;
                interfaceC17470kT = (InterfaceC17470kT) c0br.L$1;
                abstractC11830Vx = (AbstractC11830Vx) c0br.L$0;
                if (obj4 instanceof C0AK) {
                    C0AX.A01(obj4);
                }
                andSet = c0vk.A00.getAndSet(AbstractC07270Ab.A00);
                if (andSet == null) {
                }
            }
            interfaceC880948m = (InterfaceC880948m) c0br.getContext().get(InterfaceC880948m.A00);
            obj = null;
            obj2 = A01.get(abstractC11830Vx);
            if (interfaceC880948m != null) {
            }
            if (obj != null) {
            }
            obj3 = obj2;
            if (obj2 == AbstractC07280Ac.A01) {
            }
            c0br.L$0 = abstractC11830Vx;
            c0br.L$1 = interfaceC17470kT;
            c0br.L$2 = c0vk;
            c0br.L$3 = interfaceC880948m;
            c0br.L$4 = obj2;
            c0br.label = 2;
            if (interfaceC17470kT.emit(obj3, c0br) != c0ay) {
            }
            return c0ay;
        } catch (Throwable th2) {
            th = th2;
        }
    }

    @Override // p000X.C0WC, p000X.C0WF
    public Object getValue() {
        C0AO c0ao = AbstractC07280Ac.A01;
        Object obj = A01.get(this);
        if (obj == c0ao) {
            return null;
        }
        return obj;
    }

    public C0VW(Object obj) {
        this._state$volatile = obj;
    }

    @Override // p000X.InterfaceC12030Wt
    public boolean DG3(Object obj) {
        D60(obj);
        return true;
    }

    @Override // p000X.InterfaceC12030Wt, p000X.InterfaceC17470kT
    public Object emit(Object obj, InterfaceC09350Kg interfaceC09350Kg) {
        D60(obj);
        return C0Es.A00;
    }
}
