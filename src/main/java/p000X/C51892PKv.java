package p000X;

import com.fasterxml.jackson.databind.JsonSerializer;
import com.fasterxml.jackson.databind.annotation.JacksonStdImpl;
import com.fasterxml.jackson.databind.ser.impl.UnwrappingBeanSerializer;
import com.fasterxml.jackson.databind.ser.std.BeanSerializerBase;
import java.io.IOException;
import java.io.Serializable;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.HashMap;
import java.util.Map;
import redex.C$StoreFenceHelper;

@JacksonStdImpl
/* renamed from: X.PKv */
/* loaded from: classes10.dex */
public class C51892PKv extends PKE implements Serializable {
    public static final Object A05 = EnumC38671lo.NON_EMPTY;
    public static final long serialVersionUID = 1;
    public transient AbstractC52808Ptk A00;
    public transient Field A01;
    public transient Method A02;
    public transient HashMap A03;
    public final transient C4EZ A04;
    public final AbstractC38111ku _cfgSerializationType;
    public final AbstractC38111ku _declaredType;
    public final Class[] _includeInViews;
    public final AbstractC65042x3 _member;
    public final C38491lW _name;
    public AbstractC38111ku _nonTrivialBaseType;
    public JsonSerializer _nullSerializer;
    public JsonSerializer _serializer;
    public final boolean _suppressNulls;
    public final Object _suppressableValue;
    public AbstractC111145Jc _typeSerializer;
    public final C38981mM _wrapperName;

    public C51892PKv(C38981mM c38981mM, C51892PKv c51892PKv) {
        super(c51892PKv);
        this._name = new C38491lW(c38981mM._simpleName);
        this._wrapperName = c51892PKv._wrapperName;
        this.A04 = c51892PKv.A04;
        this._declaredType = c51892PKv._declaredType;
        this._member = c51892PKv._member;
        this.A02 = c51892PKv.A02;
        this.A01 = c51892PKv.A01;
        this._serializer = c51892PKv._serializer;
        this._nullSerializer = c51892PKv._nullSerializer;
        HashMap map = c51892PKv.A03;
        if (map != null) {
            this.A03 = AbstractC50863Ofy.A12(map);
        }
        this._cfgSerializationType = c51892PKv._cfgSerializationType;
        this.A00 = c51892PKv.A00;
        this._suppressNulls = c51892PKv._suppressNulls;
        this._suppressableValue = c51892PKv._suppressableValue;
        this._includeInViews = c51892PKv._includeInViews;
        this._typeSerializer = c51892PKv._typeSerializer;
        this._nonTrivialBaseType = c51892PKv._nonTrivialBaseType;
    }

    public JsonSerializer A05(AbstractC90784Lo abstractC90784Lo, AbstractC52808Ptk abstractC52808Ptk, Class cls) {
        JsonSerializer jsonSerializerA0M;
        AbstractC52808Ptk abstractC52808PtkA01;
        if (!(this instanceof C51891PKu)) {
            AbstractC38111ku abstractC38111ku = this._nonTrivialBaseType;
            if (abstractC38111ku != null) {
                AbstractC38111ku abstractC38111kuA0E = abstractC90784Lo.A0E(abstractC38111ku, cls);
                jsonSerializerA0M = abstractC90784Lo.A0H(this, abstractC38111kuA0E);
                abstractC52808PtkA01 = abstractC52808Ptk.A01(jsonSerializerA0M, abstractC38111kuA0E._class);
            } else {
                jsonSerializerA0M = abstractC90784Lo.A0M(this, cls);
                abstractC52808PtkA01 = abstractC52808Ptk.A01(jsonSerializerA0M, cls);
            }
            if (abstractC52808Ptk == abstractC52808PtkA01) {
                return jsonSerializerA0M;
            }
            this.A00 = abstractC52808PtkA01;
            return jsonSerializerA0M;
        }
        C51891PKu c51891PKu = (C51891PKu) this;
        AbstractC38111ku abstractC38111ku2 = c51891PKu._nonTrivialBaseType;
        JsonSerializer jsonSerializerA0I = abstractC38111ku2 != null ? abstractC90784Lo.A0I(c51891PKu, abstractC90784Lo.A0E(abstractC38111ku2, cls)) : abstractC90784Lo.A0N(c51891PKu, cls);
        QY7 qy7 = c51891PKu._nameTransformer;
        if (jsonSerializerA0I.A0E() && (jsonSerializerA0I instanceof UnwrappingBeanSerializer)) {
            QY7 qy72 = ((UnwrappingBeanSerializer) jsonSerializerA0I)._nameTransformer;
            PLa pLa = new PLa();
            pLa._t1 = qy7;
            pLa._t2 = qy72;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            qy7 = pLa;
        }
        JsonSerializer jsonSerializerA09 = jsonSerializerA0I.A09(qy7);
        ((C51892PKv) c51891PKu).A00 = ((C51892PKv) c51891PKu).A00.A01(jsonSerializerA09, cls);
        return jsonSerializerA09;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v1, types: [X.PKe, X.PKv] */
    /* JADX WARN: Type inference failed for: r3v4, types: [X.PKu, X.PKv] */
    /* JADX WARN: Type inference failed for: r3v5, types: [X.PKu, X.PKv] */
    public C51892PKv A06(QY7 qy7) {
        C51881PKd c51881PKd;
        if (this instanceof C51891PKu) {
            C51891PKu c51891PKu = (C51891PKu) this;
            String strA00 = qy7.A00(c51891PKu._name._value);
            QY7 qy72 = c51891PKu._nameTransformer;
            PLa pLa = new PLa();
            pLa._t1 = qy7;
            pLa._t2 = qy72;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            C38491lW c38491lW = new C38491lW(strA00);
            if (c51891PKu instanceof C51890PKt) {
                ?? c51890PKt = new C51890PKt(c38491lW, c51891PKu);
                c51890PKt._nameTransformer = pLa;
                c51881PKd = c51890PKt;
            } else {
                ?? c51891PKu2 = new C51891PKu(c38491lW, c51891PKu);
                c51891PKu2._nameTransformer = pLa;
                c51881PKd = c51891PKu2;
            }
        } else if (this instanceof C51882PKe) {
            C51882PKe c51882PKe = (C51882PKe) this;
            C51892PKv c51892PKvA06 = c51882PKe._delegate.A06(qy7);
            Class cls = c51882PKe._view;
            ?? c51882PKe2 = new C51882PKe(c51892PKvA06._name, c51892PKvA06);
            c51882PKe2._delegate = c51892PKvA06;
            c51882PKe2._view = cls;
            c51881PKd = c51882PKe2;
        } else {
            if (!(this instanceof C51881PKd)) {
                C38491lW c38491lW2 = this._name;
                String strA002 = qy7.A00(c38491lW2._value);
                if (strA002.equals(c38491lW2.toString())) {
                    return this;
                }
                C38981mM c38981mMA00 = C38981mM.A00(strA002);
                return this instanceof C51880PKc ? new C51880PKc(c38981mMA00, this) : new C51892PKv(c38981mMA00, this);
            }
            C51881PKd c51881PKd2 = (C51881PKd) this;
            C51892PKv c51892PKvA062 = c51881PKd2._delegate.A06(qy7);
            Class[] clsArr = c51881PKd2._views;
            C51881PKd c51881PKd3 = new C51881PKd(c51892PKvA062._name, c51892PKvA062);
            c51881PKd3._delegate = c51892PKvA062;
            c51881PKd3._views = clsArr;
            c51881PKd = c51881PKd3;
        }
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c51881PKd;
    }

    /* JADX WARN: Code restructure failed: missing block: B:108:0x0044, code lost:
    
        if (r1 == false) goto L91;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void A07(C4MK c4mk, AbstractC90784Lo abstractC90784Lo, Object obj) {
        Object objInvoke;
        JsonSerializer jsonSerializerA01;
        AbstractC111145Jc abstractC111145Jc;
        JsonSerializer jsonSerializer;
        boolean z;
        C51892PKv c51892PKv;
        if (!(this instanceof C51882PKe)) {
            if (this instanceof C51881PKd) {
                C51881PKd c51881PKd = (C51881PKd) this;
                Class<?> cls = abstractC90784Lo._serializationView;
                if (cls != null) {
                    int length = c51881PKd._views.length;
                    for (int i = 0; i < length; i++) {
                        if (c51881PKd._views[i].isAssignableFrom(cls)) {
                            z = true;
                            break;
                        }
                    }
                    z = false;
                    c51892PKv = c51881PKd._delegate;
                } else {
                    z = true;
                    c51892PKv = c51881PKd._delegate;
                }
                c4mk.A0k();
            }
            if (!(this instanceof AbstractC51884PKg)) {
                Method method = this.A02;
                objInvoke = method == null ? this.A01.get(obj) : method.invoke(obj, null);
                if (objInvoke == null) {
                    JsonSerializer jsonSerializer2 = this._nullSerializer;
                    if (jsonSerializer2 != null) {
                        jsonSerializer2.A0D(c4mk, abstractC90784Lo, null);
                        return;
                    }
                } else {
                    jsonSerializerA01 = AbstractC51172OlW.A01(abstractC90784Lo, this, objInvoke);
                    Object obj2 = this._suppressableValue;
                    if (obj2 != null && AbstractC51172OlW.A02(jsonSerializerA01, abstractC90784Lo, obj2, objInvoke)) {
                        JsonSerializer jsonSerializer3 = this._nullSerializer;
                        if (jsonSerializer3 != null) {
                            jsonSerializer3.A0D(c4mk, abstractC90784Lo, null);
                            return;
                        }
                    } else if (objInvoke == obj && A0B(c4mk, jsonSerializerA01, abstractC90784Lo)) {
                        return;
                    } else {
                        abstractC111145Jc = this._typeSerializer;
                    }
                }
                c4mk.A0k();
            }
            AbstractC51884PKg abstractC51884PKg = (AbstractC51884PKg) this;
            String str = ((C51883PKf) abstractC51884PKg)._attrName;
            C38911mC c38911mC = (C38911mC) abstractC90784Lo.A00;
            Map map = c38911mC.A00;
            if (map == null || (objInvoke = map.get(str)) == null ? (objInvoke = c38911mC._shared.get(str)) != null : objInvoke != C38911mC.A02) {
                jsonSerializerA01 = AbstractC51172OlW.A01(abstractC90784Lo, abstractC51884PKg, objInvoke);
                Object obj3 = abstractC51884PKg._suppressableValue;
                if (obj3 == null || !AbstractC51172OlW.A02(jsonSerializerA01, abstractC90784Lo, obj3, objInvoke)) {
                    if (objInvoke == obj && abstractC51884PKg.A0B(c4mk, jsonSerializerA01, abstractC90784Lo)) {
                        return;
                    } else {
                        abstractC111145Jc = abstractC51884PKg._typeSerializer;
                    }
                }
            }
            jsonSerializer = abstractC51884PKg._nullSerializer;
            if (abstractC111145Jc == null) {
                jsonSerializerA01.A0D(c4mk, abstractC90784Lo, objInvoke);
                return;
            } else {
                jsonSerializerA01.A0C(c4mk, abstractC90784Lo, abstractC111145Jc, objInvoke);
                return;
            }
        }
        C51882PKe c51882PKe = (C51882PKe) this;
        Class<?> cls2 = abstractC90784Lo._serializationView;
        if (cls2 == null || c51882PKe._view.isAssignableFrom(cls2)) {
            c51892PKv = c51882PKe._delegate;
            c51892PKv.A07(c4mk, abstractC90784Lo, obj);
            return;
        } else {
            c51892PKv = c51882PKe._delegate;
            jsonSerializer = c51892PKv._nullSerializer;
        }
        if (jsonSerializer != null) {
            jsonSerializer.A0D(c4mk, abstractC90784Lo, null);
            return;
        }
        c4mk.A0k();
    }

    public void A08(C4MK c4mk, AbstractC90784Lo abstractC90784Lo, Object obj) throws IOException {
        Method method = this.A02;
        Object objInvoke = method == null ? this.A01.get(obj) : method.invoke(obj, null);
        if (objInvoke == null) {
            Object obj2 = this._suppressableValue;
            if ((obj2 == null || !abstractC90784Lo.A0b(obj2)) && this._nullSerializer != null) {
                c4mk.A0y(this._name);
                this._nullSerializer.A0D(c4mk, abstractC90784Lo, null);
                return;
            }
            return;
        }
        JsonSerializer jsonSerializerA01 = AbstractC51172OlW.A01(abstractC90784Lo, this, objInvoke);
        Object obj3 = this._suppressableValue;
        if (obj3 == null || !AbstractC51172OlW.A02(jsonSerializerA01, abstractC90784Lo, obj3, objInvoke)) {
            if (objInvoke == obj && A0B(c4mk, jsonSerializerA01, abstractC90784Lo)) {
                return;
            }
            c4mk.A0y(this._name);
            AbstractC111145Jc abstractC111145Jc = this._typeSerializer;
            if (abstractC111145Jc == null) {
                jsonSerializerA01.A0D(c4mk, abstractC90784Lo, objInvoke);
            } else {
                jsonSerializerA01.A0C(c4mk, abstractC90784Lo, abstractC111145Jc, objInvoke);
            }
        }
    }

    public void A09(JsonSerializer jsonSerializer) {
        C51892PKv c51892PKv;
        if (this instanceof C51882PKe) {
            c51892PKv = ((C51882PKe) this)._delegate;
        } else {
            if (!(this instanceof C51881PKd)) {
                JsonSerializer jsonSerializer2 = this._nullSerializer;
                if (jsonSerializer2 != null && jsonSerializer2 != jsonSerializer) {
                    throw AnonymousClass001.A0P(String.format("Cannot override _nullSerializer: had a %s, trying to set to %s", C38991mN.A07(jsonSerializer2), C38991mN.A07(jsonSerializer)));
                }
                this._nullSerializer = jsonSerializer;
                return;
            }
            c51892PKv = ((C51881PKd) this)._delegate;
        }
        c51892PKv.A09(jsonSerializer);
    }

    public void A0A(JsonSerializer jsonSerializer) {
        JsonSerializer jsonSerializer2 = this._serializer;
        if (jsonSerializer2 != null && jsonSerializer2 != jsonSerializer) {
            throw AnonymousClass001.A0P(String.format("Cannot override _serializer: had a %s, trying to set to %s", C38991mN.A07(jsonSerializer2), C38991mN.A07(jsonSerializer)));
        }
        this._serializer = jsonSerializer;
    }

    public boolean A0B(C4MK c4mk, JsonSerializer jsonSerializer, AbstractC90784Lo abstractC90784Lo) throws IOException {
        if (jsonSerializer.A0F()) {
            return false;
        }
        EnumC38901mB enumC38901mB = EnumC38901mB.FAIL_ON_SELF_REFERENCES;
        C38791m0 c38791m0 = abstractC90784Lo._config;
        if (c38791m0.A0I(enumC38901mB)) {
            if (!(jsonSerializer instanceof BeanSerializerBase)) {
                return false;
            }
            abstractC90784Lo.A0C(this._declaredType, "Direct self-reference leading to cycle");
            throw C0RU.createAndThrow();
        }
        if (!c38791m0.A0I(EnumC38901mB.WRITE_SELF_REFERENCES_AS_NULL)) {
            return false;
        }
        if (this._nullSerializer == null) {
            return true;
        }
        if (c4mk.A0h().A02 != 1) {
            c4mk.A0y(this._name);
        }
        this._nullSerializer.A0D(c4mk, abstractC90784Lo, null);
        return true;
    }

    @Override // p000X.InterfaceC56093Rvi
    public C38981mM Aq1() {
        return new C38981mM(this._name._value, null);
    }

    @Override // p000X.InterfaceC56093Rvi
    public AbstractC65042x3 Ayn() {
        return this._member;
    }

    @Override // p000X.InterfaceC56093Rvi
    public AbstractC38111ku BLU() {
        return this._declaredType;
    }

    @Override // p000X.InterfaceC56093Rvi
    public String getName() {
        return this._name._value;
    }

    public Object readResolve() {
        AbstractC65042x3 abstractC65042x3 = this._member;
        if (abstractC65042x3 instanceof C57W) {
            this.A02 = null;
            this.A01 = (Field) abstractC65042x3.A0D();
        } else if (abstractC65042x3 instanceof C1084557k) {
            this.A02 = (Method) abstractC65042x3.A0D();
            this.A01 = null;
        }
        if (this._serializer == null) {
            this.A00 = C51889PKs.A00;
        }
        return this;
    }

    public String toString() {
        String name;
        StringBuilder sbA0l = AnonymousClass001.A0l(40);
        sbA0l.append("property '");
        sbA0l.append(this._name._value);
        sbA0l.append("' (");
        Method method = this.A02;
        if (method != null) {
            sbA0l.append("via method ");
            sbA0l.append(method.getDeclaringClass().getName());
            sbA0l.append("#");
            name = this.A02.getName();
        } else {
            Field field = this.A01;
            if (field != null) {
                sbA0l.append("field \"");
                sbA0l.append(field.getDeclaringClass().getName());
                sbA0l.append("#");
                name = this.A01.getName();
            } else {
                name = "virtual";
            }
        }
        sbA0l.append(name);
        JsonSerializer jsonSerializer = this._serializer;
        return AbstractC22360AkL.A0t(jsonSerializer == null ? ", no static serializer" : AbstractC10760Rg.A0Z(", static serializer of type ", AnonymousClass001.A0Y(jsonSerializer)), sbA0l);
    }

    public C51892PKv(AbstractC38111ku abstractC38111ku, AbstractC38111ku abstractC38111ku2, JsonSerializer jsonSerializer, AbstractC65042x3 abstractC65042x3, AbstractC65082x7 abstractC65082x7, AbstractC111145Jc abstractC111145Jc, C4EZ c4ez, Object obj, Class[] clsArr, boolean z) {
        C51889PKs c51889PKs;
        super(abstractC65082x7.A0D());
        this._member = abstractC65042x3;
        this.A04 = c4ez;
        C38501lX c38501lX = C38491lW.A01;
        this._name = new C38491lW(abstractC65082x7.A0M());
        this._wrapperName = abstractC65082x7.A0F();
        this._declaredType = abstractC38111ku;
        this._serializer = jsonSerializer;
        if (jsonSerializer == null) {
            c51889PKs = C51889PKs.A00;
        } else {
            c51889PKs = null;
        }
        this.A00 = c51889PKs;
        this._typeSerializer = abstractC111145Jc;
        this._cfgSerializationType = abstractC38111ku2;
        if (abstractC65042x3 instanceof C57W) {
            this.A02 = null;
            this.A01 = (Field) abstractC65042x3.A0D();
        } else if (abstractC65042x3 instanceof C1084557k) {
            this.A02 = (Method) abstractC65042x3.A0D();
            this.A01 = null;
        } else {
            this.A02 = null;
            this.A01 = null;
        }
        this._suppressNulls = z;
        this._suppressableValue = obj;
        this._nullSerializer = null;
        this._includeInViews = clsArr;
    }

    public C51892PKv(C38491lW c38491lW, C51892PKv c51892PKv) {
        super(c51892PKv);
        this._name = c38491lW;
        this._wrapperName = c51892PKv._wrapperName;
        this._member = c51892PKv._member;
        this.A04 = c51892PKv.A04;
        this._declaredType = c51892PKv._declaredType;
        this.A02 = c51892PKv.A02;
        this.A01 = c51892PKv.A01;
        this._serializer = c51892PKv._serializer;
        this._nullSerializer = c51892PKv._nullSerializer;
        HashMap map = c51892PKv.A03;
        if (map != null) {
            this.A03 = AbstractC50863Ofy.A12(map);
        }
        this._cfgSerializationType = c51892PKv._cfgSerializationType;
        this.A00 = c51892PKv.A00;
        this._suppressNulls = c51892PKv._suppressNulls;
        this._suppressableValue = c51892PKv._suppressableValue;
        this._includeInViews = c51892PKv._includeInViews;
        this._typeSerializer = c51892PKv._typeSerializer;
        this._nonTrivialBaseType = c51892PKv._nonTrivialBaseType;
    }

    public C51892PKv() {
        super(C57z.A03);
        this._member = null;
        this.A04 = null;
        this._name = null;
        this._wrapperName = null;
        this._includeInViews = null;
        this._declaredType = null;
        this._serializer = null;
        this.A00 = null;
        this._typeSerializer = null;
        this._cfgSerializationType = null;
        this.A02 = null;
        this.A01 = null;
        this._suppressNulls = false;
        this._suppressableValue = null;
        this._nullSerializer = null;
    }
}
