package p000X;

import redex.C$StoreFenceHelper;

/* renamed from: X.Rzi, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C56290Rzi implements UAb, InterfaceC60122U8z {
    public InterfaceC60122U8z A00;
    public C58388TCo A01;
    public boolean A02;
    public final UAb A03;
    public volatile boolean A04;

    public C56290Rzi(UAb uAb) {
        this.A03 = uAb;
    }

    @Override // p000X.UAb
    public void BwM() {
        if (this.A04) {
            return;
        }
        synchronized (this) {
            if (!this.A04) {
                if (!this.A02) {
                    this.A04 = true;
                    this.A02 = true;
                    this.A03.BwM();
                    return;
                }
                C58388TCo c58388TCo = this.A01;
                if (c58388TCo == null) {
                    c58388TCo = new C58388TCo();
                    this.A01 = c58388TCo;
                }
                EnumC56752SUm enumC56752SUm = EnumC56752SUm.A01;
                int i = c58388TCo.A00;
                if (i == 4) {
                    Object[] objArr = new Object[5];
                    c58388TCo.A01[4] = objArr;
                    c58388TCo.A01 = objArr;
                    i = 0;
                }
                c58388TCo.A01[i] = enumC56752SUm;
                c58388TCo.A00 = i + 1;
            }
        }
    }

    @Override // p000X.UAb
    public void CHa(Object obj) {
        if (this.A04) {
            return;
        }
        if (obj == null) {
            this.A00.dispose();
            onError(AnonymousClass001.A0R("onNext called with null. Null values are generally not allowed in 2.x operators and sources."));
            return;
        }
        synchronized (this) {
            if (!this.A04) {
                if (this.A02) {
                    C58388TCo c58388TCo = this.A01;
                    if (c58388TCo == null) {
                        c58388TCo = new C58388TCo();
                        this.A01 = c58388TCo;
                    }
                    int i = c58388TCo.A00;
                    if (i == 4) {
                        Object[] objArr = new Object[5];
                        c58388TCo.A01[4] = objArr;
                        c58388TCo.A01 = objArr;
                        i = 0;
                    }
                    c58388TCo.A01[i] = obj;
                    c58388TCo.A00 = i + 1;
                } else {
                    this.A02 = true;
                    UAb uAb = this.A03;
                    uAb.CHa(obj);
                    while (true) {
                        synchronized (this) {
                            C58388TCo c58388TCo2 = this.A01;
                            if (c58388TCo2 == null) {
                                this.A02 = false;
                                return;
                            }
                            this.A01 = null;
                            Object[] objArr2 = c58388TCo2.A02;
                            while (true) {
                                int i2 = 0;
                                if (objArr2 != null) {
                                    do {
                                        Object obj2 = objArr2[i2];
                                        if (obj2 == null) {
                                            break;
                                        }
                                        if (obj2 == EnumC56752SUm.A01) {
                                            uAb.BwM();
                                            return;
                                        } else if (obj2 instanceof C59555TsJ) {
                                            uAb.onError(((C59555TsJ) obj2).f3425e);
                                            return;
                                        } else {
                                            uAb.CHa(obj2);
                                            i2++;
                                        }
                                        objArr2 = objArr2[4];
                                    } while (i2 < 4);
                                    objArr2 = objArr2[4];
                                }
                            }
                        }
                    }
                }
            }
        }
    }

    @Override // p000X.UAb
    public void CXY(InterfaceC60122U8z interfaceC60122U8z) {
        if (EnumC56292Rzk.A02(this.A00, interfaceC60122U8z)) {
            this.A00 = interfaceC60122U8z;
            this.A03.CXY(this);
        }
    }

    @Override // p000X.InterfaceC60122U8z
    public void dispose() {
        this.A00.dispose();
    }

    @Override // p000X.UAb
    public void onError(Throwable th) {
        if (!this.A04) {
            synchronized (this) {
                boolean z = true;
                if (!this.A04) {
                    if (this.A02) {
                        this.A04 = true;
                        C58388TCo c58388TCo = this.A01;
                        if (c58388TCo == null) {
                            c58388TCo = new C58388TCo();
                            this.A01 = c58388TCo;
                        }
                        C59555TsJ c59555TsJ = new C59555TsJ();
                        c59555TsJ.f3425e = th;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        c58388TCo.A02[0] = c59555TsJ;
                        return;
                    }
                    this.A04 = true;
                    this.A02 = true;
                    z = false;
                }
                if (!z) {
                    this.A03.onError(th);
                    return;
                }
            }
        }
        AbstractC57730SuB.A00(th);
    }
}
