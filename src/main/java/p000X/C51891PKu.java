package p000X;

import com.fasterxml.jackson.databind.JsonSerializer;
import com.fasterxml.jackson.databind.ser.impl.UnwrappingBeanSerializer;
import java.io.Serializable;
import java.lang.reflect.Method;
import redex.C$StoreFenceHelper;

/* renamed from: X.PKu */
/* loaded from: classes10.dex */
public class C51891PKu extends C51892PKv implements Serializable {
    public static final long serialVersionUID = 1;
    public QY7 _nameTransformer;

    @Override // p000X.C51892PKv
    public void A08(C4MK c4mk, AbstractC90784Lo abstractC90784Lo, Object obj) {
        Method method = this.A02;
        Object objInvoke = method == null ? this.A01.get(obj) : method.invoke(obj, null);
        if (objInvoke != null) {
            JsonSerializer jsonSerializerA01 = AbstractC51172OlW.A01(abstractC90784Lo, this, objInvoke);
            Object obj2 = this._suppressableValue;
            if (obj2 == null || !AbstractC51172OlW.A02(jsonSerializerA01, abstractC90784Lo, obj2, objInvoke)) {
                if (objInvoke == obj && A0B(c4mk, jsonSerializerA01, abstractC90784Lo)) {
                    return;
                }
                if (!jsonSerializerA01.A0E()) {
                    c4mk.A0y(this._name);
                }
                AbstractC111145Jc abstractC111145Jc = this._typeSerializer;
                if (abstractC111145Jc == null) {
                    jsonSerializerA01.A0D(c4mk, abstractC90784Lo, objInvoke);
                } else {
                    jsonSerializerA01.A0C(c4mk, abstractC90784Lo, abstractC111145Jc, objInvoke);
                }
            }
        }
    }

    @Override // p000X.C51892PKv
    public void A0A(JsonSerializer jsonSerializer) {
        if (jsonSerializer != null) {
            QY7 qy7 = this._nameTransformer;
            if (jsonSerializer.A0E() && (jsonSerializer instanceof UnwrappingBeanSerializer)) {
                QY7 qy72 = ((UnwrappingBeanSerializer) jsonSerializer)._nameTransformer;
                PLa pLa = new PLa();
                pLa._t1 = qy7;
                pLa._t2 = qy72;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                qy7 = pLa;
            }
            jsonSerializer = jsonSerializer.A09(qy7);
        }
        super.A0A(jsonSerializer);
    }
}
