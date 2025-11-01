package p000X;

import java.io.IOException;
import java.io.Serializable;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* renamed from: X.45C */
/* loaded from: classes3.dex */
public abstract class C45C extends AbstractC38141kx implements Serializable {
    public static final long serialVersionUID = 1;

    public EnumC39101mb Bmu() {
        if (this instanceof C91994Rk) {
            return EnumC39101mb.FLOAT;
        }
        if (this instanceof C92004Rl) {
            return EnumC39101mb.BIG_DECIMAL;
        }
        return null;
    }

    @Override // p000X.C4L4
    public void Cvg(C4MK c4mk, AbstractC90784Lo abstractC90784Lo) {
        if (this instanceof C77863jZ) {
            c4mk.A1D(((C77863jZ) this)._value);
            return;
        }
        if (this instanceof C77173i9) {
            C77173i9 c77173i9 = (C77173i9) this;
            List list = c77173i9._children;
            int size = list.size();
            c4mk.A14(c77173i9, size);
            for (int i = 0; i < size; i++) {
                ((C4Fz) list.get(i)).Cvg(c4mk, abstractC90784Lo);
            }
            c4mk.A0i();
            return;
        }
        if (this instanceof C83183tR) {
            Object obj = ((C83183tR) this)._value;
            if (obj == null) {
                abstractC90784Lo.A0W(c4mk);
                return;
            } else if (obj instanceof C4L4) {
                ((C4L4) obj).Cvg(c4mk, abstractC90784Lo);
                return;
            } else {
                abstractC90784Lo.A0R(obj.getClass()).A0D(c4mk, abstractC90784Lo, obj);
                return;
            }
        }
        if (!(this instanceof C4Rn)) {
            if (this instanceof C91994Rk) {
                c4mk.A0p(((C91994Rk) this)._value);
                return;
            } else {
                c4mk.A1B(((C92004Rl) this)._value);
                return;
            }
        }
        byte[] bArr = ((C4Rn) this)._data;
        if (bArr == null) {
            c4mk.A0k();
        } else {
            c4mk.A0w(abstractC90784Lo._config._base._defaultBase64, bArr, 0, bArr.length);
        }
    }

    public abstract int hashCode();

    @Override // p000X.AbstractC38141kx
    public String toString() {
        try {
            return C82953t0.A01.A03(new C4Fz(this) { // from class: X.3t9
                public AbstractC90784Lo A00;
                public final C45C A01;

                {
                    this.A01 = this;
                }

                @Override // p000X.C4L4
                public void Cvg(C4MK c4mk, AbstractC90784Lo abstractC90784Lo) {
                    C83173tQ c83173tQ;
                    Iterator itA0O;
                    this.A00 = abstractC90784Lo;
                    C45C c45c = this.A01;
                    if (c45c instanceof C2L6) {
                        c4mk.A15(this, c45c.A08());
                        c83173tQ = new C83173tQ();
                        itA0O = c45c.A0Q();
                    } else if (!(c45c instanceof C77173i9)) {
                        c45c.Cvg(c4mk, abstractC90784Lo);
                        return;
                    } else {
                        c4mk.A14(this, c45c.A08());
                        c83173tQ = new C83173tQ();
                        itA0O = c45c.A0O();
                    }
                    while (true) {
                        if (itA0O.hasNext()) {
                            Object next = itA0O.next();
                            if (next instanceof Map.Entry) {
                                Map.Entry entry = (Map.Entry) next;
                                c4mk.A16((String) entry.getKey());
                                next = entry.getValue();
                            }
                            AbstractC38141kx abstractC38141kx = (AbstractC38141kx) next;
                            if (abstractC38141kx instanceof C2L6) {
                                c83173tQ.A00(itA0O);
                                itA0O = abstractC38141kx.A0Q();
                                c4mk.A15(abstractC38141kx, abstractC38141kx.A08());
                            } else if (abstractC38141kx instanceof C77173i9) {
                                c83173tQ.A00(itA0O);
                                itA0O = abstractC38141kx.A0O();
                                c4mk.A14(abstractC38141kx, abstractC38141kx.A08());
                            } else if (abstractC38141kx instanceof C83183tR) {
                                try {
                                    abstractC38141kx.Cvg(c4mk, this.A00);
                                } catch (IOException | RuntimeException e) {
                                    c4mk.A1A(String.format("[ERROR: (%s) %s]", AnonymousClass001.A0Y(e), e.getMessage()));
                                }
                            } else {
                                abstractC38141kx.Cvg(c4mk, this.A00);
                            }
                        } else {
                            if (c4mk.A0h().A02 == 1) {
                                c4mk.A0i();
                            } else {
                                c4mk.A0j();
                            }
                            int i = c83173tQ.A00;
                            if (i == 0) {
                                return;
                            }
                            Iterator[] itArr = c83173tQ.A01;
                            int i2 = i - 1;
                            c83173tQ.A00 = i2;
                            itA0O = itArr[i2];
                            if (itA0O == null) {
                                return;
                            }
                        }
                    }
                }

                @Override // p000X.C4L4
                public void Cvi(C4MK c4mk, AbstractC90784Lo abstractC90784Lo, AbstractC111145Jc abstractC111145Jc) {
                    Cvg(c4mk, abstractC90784Lo);
                }
            });
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    public Object writeReplace() {
        try {
            byte[] bArrA0Z = C82953t0.A02.A0Z(this);
            C4XK c4xk = new C4XK();
            c4xk.json = bArrA0Z;
            return c4xk;
        } catch (IOException e) {
            throw new IllegalArgumentException(AbstractC10760Rg.A0x("Failed to JDK serialize `", AnonymousClass001.A0X(this), "` value: ", e.getMessage()), e);
        }
    }
}
