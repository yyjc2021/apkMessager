package p000X;

import java.util.Map;
import kotlin.jvm.functions.Function1;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;

/* renamed from: X.5IJ */
/* loaded from: classes4.dex */
public abstract class C5IJ implements C47R {
    public abstract InterfaceC09800Mt A00();

    public C4DL A01(String str, InterfaceC56098Rvo interfaceC56098Rvo) {
        Function1 function1;
        C4DL c4dl;
        C5I8 c5i8BDA = interfaceC56098Rvo.BDA();
        InterfaceC09800Mt interfaceC09800MtA00 = A00();
        C24750yX.A0G(interfaceC09800MtA00, 0);
        Map mapA12 = C18N.A12(interfaceC09800MtA00, c5i8BDA.A03);
        if (mapA12 != null && (c4dl = (C4DL) mapA12.get(str)) != null) {
            return c4dl;
        }
        Object obj = c5i8BDA.A01.get(interfaceC09800MtA00);
        if (!C07260Aa.A06(1, obj) || (function1 = (Function1) obj) == null) {
            return null;
        }
        return (C4DL) function1.invoke(str);
    }

    public InterfaceC874545e A02(Object obj, Encoder encoder) {
        Function1 function1;
        InterfaceC874545e interfaceC874545e;
        C5I8 c5i8 = ((C111135Iz) encoder).A06;
        InterfaceC09800Mt interfaceC09800MtA00 = A00();
        C24750yX.A0G(interfaceC09800MtA00, 0);
        if (interfaceC09800MtA00.BYW(obj)) {
            Map mapA12 = C18N.A12(interfaceC09800MtA00, c5i8.A04);
            if (mapA12 != null && (interfaceC874545e = (InterfaceC874545e) mapA12.get(AbstractC93734aB.A1G(obj.getClass()))) != null) {
                return interfaceC874545e;
            }
            Object obj2 = c5i8.A02.get(interfaceC09800MtA00);
            if (C07260Aa.A06(1, obj2) && (function1 = (Function1) obj2) != null) {
                return (InterfaceC874545e) function1.invoke(obj);
            }
        }
        return null;
    }

    @Override // p000X.C4DL
    public final Object deserialize(Decoder decoder) {
        C24750yX.A0G(decoder, 0);
        SerialDescriptor descriptor = getDescriptor();
        InterfaceC56098Rvo interfaceC56098RvoABN = decoder.ABN(descriptor);
        String strAND = null;
        Object objAN8 = null;
        while (true) {
            int iAMp = interfaceC56098RvoABN.AMp(getDescriptor());
            if (iAMp == -1) {
                if (objAN8 == null) {
                    throw AbstractC10760Rg.A04("Polymorphic value has not been read for class ", strAND);
                }
                interfaceC56098RvoABN.ARV(descriptor);
                return objAN8;
            }
            if (iAMp == 0) {
                strAND = interfaceC56098RvoABN.AND(getDescriptor(), iAMp);
            } else {
                if (iAMp != 1) {
                    if (strAND == null) {
                        strAND = "unknown class";
                    }
                    throw new C79363mS(AbstractC10760Rg.A0H(iAMp, "Invalid index in polymorphic deserialization of ", strAND, "\n Expected 0, 1 or DECODE_DONE(-1), but found "));
                }
                if (strAND == null) {
                    throw AnonymousClass001.A0L("Cannot read polymorphic value before its type token");
                }
                objAN8 = interfaceC56098RvoABN.AN8(AbstractC157657aO.A00(strAND, interfaceC56098RvoABN, this), getDescriptor(), 1);
            }
        }
    }

    @Override // p000X.InterfaceC874545e
    public final void serialize(Encoder encoder, Object obj) {
        boolean zA0Q = C24750yX.A0Q(0, encoder, obj);
        InterfaceC874545e interfaceC874545eA01 = AbstractC157657aO.A01(obj, encoder, this);
        OZ0 oz0ABO = encoder.ABO(getDescriptor());
        oz0ABO.ARA(interfaceC874545eA01.getDescriptor().BD6(), getDescriptor(), 0);
        oz0ABO.AR6(obj, interfaceC874545eA01, getDescriptor(), zA0Q ? 1 : 0);
        oz0ABO.ARW();
    }
}
