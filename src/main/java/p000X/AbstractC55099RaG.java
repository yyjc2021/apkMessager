package p000X;

import java.util.ArrayList;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Set;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.json.JsonElement;
import kotlinx.serialization.json.JsonLiteral;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.JsonPrimitive;
import redex.C$StoreFenceHelper;

/* renamed from: X.RaG */
/* loaded from: classes10.dex */
public abstract class AbstractC55099RaG implements InterfaceC56098Rvo, Decoder {
    public boolean A00;
    public final ArrayList A01 = AnonymousClass001.A0t();

    public static final Object A00(AbstractC55099RaG abstractC55099RaG) {
        ArrayList arrayList = abstractC55099RaG.A01;
        C24750yX.A0G(arrayList, 0);
        Object objRemove = arrayList.remove(AnonymousClass001.A05(arrayList));
        abstractC55099RaG.A00 = true;
        return objRemove;
    }

    public static String A01(Object obj, String str, AbstractC55458RiC abstractC55458RiC) {
        Map map = C08O.A03;
        String strA01 = AbstractC069208n.A01(JsonObject.class);
        Class<?> cls = obj.getClass();
        C24750yX.A0G(cls, 1);
        return AbstractC10760Rg.A16("Expected ", strA01, ", but had ", AbstractC069208n.A01(cls), " as the serialized body of ", str, " at element: ", abstractC55458RiC.A0H());
    }

    public static String A02(SerialDescriptor serialDescriptor, AbstractC55099RaG abstractC55099RaG, int i) {
        C24750yX.A0G(serialDescriptor, 0);
        AbstractC55458RiC abstractC55458RiC = (AbstractC55458RiC) abstractC55099RaG;
        String strA0I = abstractC55458RiC.A0I(serialDescriptor, i);
        C24750yX.A0G(strA0I, 0);
        AbstractC12100Xa.A0X(abstractC55458RiC.A01);
        return strA0I;
    }

    public static C55463RiJ A03(Object obj, String str, String str2, AbstractC55458RiC abstractC55458RiC) {
        Map map = C08O.A03;
        String strA01 = AbstractC069208n.A01(JsonPrimitive.class);
        Class<?> cls = obj.getClass();
        C24750yX.A0G(cls, 1);
        return AbstractC53957Qjq.A01(obj.toString(), AbstractC10760Rg.A16("Expected ", strA01, ", but had ", AbstractC069208n.A01(cls), " as the serialized body of ", str, " at element: ", AbstractC10760Rg.A0b(abstractC55458RiC.A0H(), str2, '.')), -1);
    }

    public static C55463RiJ A04(Object obj, String str, String str2, AbstractC55458RiC abstractC55458RiC, int i) {
        Map map = C08O.A03;
        String strA01 = AbstractC069208n.A01(JsonPrimitive.class);
        Class<?> cls = obj.getClass();
        C24750yX.A0G(cls, i);
        return AbstractC53957Qjq.A01(obj.toString(), AbstractC10760Rg.A16("Expected ", strA01, ", but had ", AbstractC069208n.A01(cls), " as the serialized body of ", str, " at element: ", AbstractC10760Rg.A0b(abstractC55458RiC.A0H(), str2, '.')), -1);
    }

    private byte A07(Object obj) {
        AbstractC55432Rhm abstractC55432Rhm = (AbstractC55432Rhm) this;
        String strA0v = AbstractC22356AkH.A0v(obj);
        JsonElement jsonElementA0L = abstractC55432Rhm.A0L(strA0v);
        if (!(jsonElementA0L instanceof JsonPrimitive)) {
            throw A03(jsonElementA0L, "byte", strA0v, abstractC55432Rhm);
        }
        JsonPrimitive jsonPrimitive = (JsonPrimitive) jsonElementA0L;
        try {
            int iA00 = AbstractC51127Okb.A00(jsonPrimitive);
            if (-128 <= iA00 && iA00 <= 127) {
                byte b = (byte) iA00;
                if (Byte.valueOf(b) != null) {
                    return b;
                }
            }
            AbstractC55432Rhm.A06("byte", strA0v, jsonPrimitive, abstractC55432Rhm);
            throw C0RU.createAndThrow();
        } catch (IllegalArgumentException unused) {
            AbstractC55432Rhm.A06("byte", strA0v, jsonPrimitive, abstractC55432Rhm);
            throw C0RU.createAndThrow();
        }
    }

    private char A08(Object obj) {
        AbstractC55432Rhm abstractC55432Rhm = (AbstractC55432Rhm) this;
        String str = (String) obj;
        C24750yX.A0G(str, 0);
        JsonElement jsonElementA0L = abstractC55432Rhm.A0L(str);
        if (!(jsonElementA0L instanceof JsonPrimitive)) {
            throw A03(jsonElementA0L, "char", str, abstractC55432Rhm);
        }
        JsonPrimitive jsonPrimitive = (JsonPrimitive) jsonElementA0L;
        try {
            String strA00 = jsonPrimitive.A00();
            C24750yX.A0G(strA00, 0);
            int length = strA00.length();
            if (length == 0) {
                throw new NoSuchElementException(AnonymousClass000.A00(34));
            }
            if (length == 1) {
                return strA00.charAt(0);
            }
            throw AnonymousClass001.A0L("Char sequence has more than one element.");
        } catch (IllegalArgumentException unused) {
            AbstractC55432Rhm.A06("char", str, jsonPrimitive, abstractC55432Rhm);
            throw C0RU.createAndThrow();
        }
    }

    private double A09(Object obj) throws NumberFormatException {
        AbstractC55432Rhm abstractC55432Rhm = (AbstractC55432Rhm) this;
        String str = (String) obj;
        C24750yX.A0G(str, 0);
        JsonElement jsonElementA0L = abstractC55432Rhm.A0L(str);
        boolean z = jsonElementA0L instanceof JsonPrimitive;
        String strA00 = AnonymousClass000.A00(126);
        if (!z) {
            throw A03(jsonElementA0L, strA00, str, abstractC55432Rhm);
        }
        JsonPrimitive jsonPrimitive = (JsonPrimitive) jsonElementA0L;
        try {
            SerialDescriptor serialDescriptor = AbstractC51127Okb.A00;
            C24750yX.A0G(jsonPrimitive, 0);
            double d = Double.parseDouble(jsonPrimitive.A00());
            if (abstractC55432Rhm.A01.A00.A04 || !(Double.isInfinite(d) || Double.isNaN(d))) {
                return d;
            }
            throw AbstractC55432Rhm.A05(Double.valueOf(d), str, abstractC55432Rhm.A0K().toString());
        } catch (IllegalArgumentException unused) {
            AbstractC55432Rhm.A06(strA00, str, jsonPrimitive, abstractC55432Rhm);
            throw C0RU.createAndThrow();
        }
    }

    private float A0A(Object obj) throws NumberFormatException {
        AbstractC55432Rhm abstractC55432Rhm = (AbstractC55432Rhm) this;
        String str = (String) obj;
        C24750yX.A0G(str, 0);
        JsonElement jsonElementA0L = abstractC55432Rhm.A0L(str);
        if (!(jsonElementA0L instanceof JsonPrimitive)) {
            throw A03(jsonElementA0L, "float", str, abstractC55432Rhm);
        }
        JsonPrimitive jsonPrimitive = (JsonPrimitive) jsonElementA0L;
        try {
            SerialDescriptor serialDescriptor = AbstractC51127Okb.A00;
            C24750yX.A0G(jsonPrimitive, 0);
            float f = Float.parseFloat(jsonPrimitive.A00());
            if (abstractC55432Rhm.A01.A00.A04 || !(Float.isInfinite(f) || Float.isNaN(f))) {
                return f;
            }
            throw AbstractC55432Rhm.A05(Float.valueOf(f), str, abstractC55432Rhm.A0K().toString());
        } catch (IllegalArgumentException unused) {
            AbstractC55432Rhm.A06("float", str, jsonPrimitive, abstractC55432Rhm);
            throw C0RU.createAndThrow();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r0v4, types: [int] */
    private int A0B(Object obj) {
        AbstractC55432Rhm abstractC55432Rhm = (AbstractC55432Rhm) this;
        String strA0v = AbstractC22356AkH.A0v(obj);
        JsonElement jsonElementA0L = abstractC55432Rhm.A0L(strA0v);
        String strA00 = "int";
        if (!(jsonElementA0L instanceof JsonPrimitive)) {
            throw A03(jsonElementA0L, "int", strA0v, abstractC55432Rhm);
        }
        JsonPrimitive jsonPrimitive = (JsonPrimitive) jsonElementA0L;
        try {
            strA00 = AbstractC51127Okb.A00(jsonPrimitive);
            return strA00;
        } catch (IllegalArgumentException unused) {
            AbstractC55432Rhm.A06(strA00, strA0v, jsonPrimitive, abstractC55432Rhm);
            throw C0RU.createAndThrow();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r0v4, types: [long] */
    private long A0C(Object obj) {
        AbstractC55432Rhm abstractC55432Rhm = (AbstractC55432Rhm) this;
        String strA0v = AbstractC22356AkH.A0v(obj);
        JsonElement jsonElementA0L = abstractC55432Rhm.A0L(strA0v);
        String strA01 = "long";
        if (!(jsonElementA0L instanceof JsonPrimitive)) {
            throw A03(jsonElementA0L, "long", strA0v, abstractC55432Rhm);
        }
        JsonPrimitive jsonPrimitive = (JsonPrimitive) jsonElementA0L;
        try {
            strA01 = AbstractC51127Okb.A01(jsonPrimitive);
            return strA01;
        } catch (IllegalArgumentException unused) {
            AbstractC55432Rhm.A06(strA01, strA0v, jsonPrimitive, abstractC55432Rhm);
            throw C0RU.createAndThrow();
        }
    }

    private String A0D(Object obj) {
        String strA16;
        StringBuilder sbA0k;
        String strA0b;
        AbstractC55432Rhm abstractC55432Rhm = (AbstractC55432Rhm) this;
        String strA0v = AbstractC22356AkH.A0v(obj);
        JsonElement jsonElementA0L = abstractC55432Rhm.A0L(strA0v);
        if (jsonElementA0L instanceof JsonPrimitive) {
            JsonPrimitive jsonPrimitive = (JsonPrimitive) jsonElementA0L;
            if (jsonPrimitive instanceof JsonLiteral) {
                JsonLiteral jsonLiteral = (JsonLiteral) jsonPrimitive;
                if (jsonLiteral.A01 || abstractC55432Rhm.A01.A00.A0C) {
                    return jsonLiteral.A00;
                }
                sbA0k = AnonymousClass001.A0k();
                sbA0k.append("String literal for key '");
                sbA0k.append(strA0v);
                sbA0k.append("' should be quoted at element: ");
                sbA0k.append(AbstractC10760Rg.A0b(abstractC55432Rhm.A0H(), strA0v, '.'));
                strA0b = ".\nUse 'isLenient = true' in 'Json {}' builder to accept non-compliant JSON.";
            } else {
                sbA0k = AnonymousClass001.A0k();
                sbA0k.append("Expected string value for a non-null key '");
                sbA0k.append(strA0v);
                sbA0k.append("', got null literal instead at element: ");
                strA0b = AbstractC10760Rg.A0b(abstractC55432Rhm.A0H(), strA0v, '.');
            }
            strA16 = AnonymousClass001.A0e(strA0b, sbA0k);
            jsonElementA0L = abstractC55432Rhm.A0K();
        } else {
            Map map = C08O.A03;
            String strA01 = AbstractC069208n.A01(JsonPrimitive.class);
            Class<?> cls = jsonElementA0L.getClass();
            C24750yX.A0G(cls, 1);
            strA16 = AbstractC10760Rg.A16("Expected ", strA01, ", but had ", AbstractC069208n.A01(cls), " as the serialized body of ", "string", " at element: ", AbstractC10760Rg.A0b(abstractC55432Rhm.A0H(), strA0v, '.'));
        }
        throw AbstractC53957Qjq.A01(jsonElementA0L.toString(), strA16, -1);
    }

    private Decoder A0E(Object obj, SerialDescriptor serialDescriptor) {
        AbstractC55432Rhm abstractC55432Rhm = (AbstractC55432Rhm) this;
        String str = (String) obj;
        boolean zA0V = C24750yX.A0V(str, serialDescriptor);
        Set set = QCY.A00;
        if (!serialDescriptor.isInline() || !QCY.A00.contains(serialDescriptor)) {
            ((AbstractC55099RaG) abstractC55432Rhm).A01.add(str);
            return abstractC55432Rhm;
        }
        C5I4 c5i4 = abstractC55432Rhm.A01;
        JsonElement jsonElementA0L = abstractC55432Rhm.A0L(str);
        String strBD6 = serialDescriptor.BD6();
        if (!(jsonElementA0L instanceof JsonPrimitive)) {
            throw A04(jsonElementA0L, strBD6, str, abstractC55432Rhm, zA0V ? 1 : 0);
        }
        String strA00 = ((JsonPrimitive) jsonElementA0L).A00();
        C24750yX.A0G(strA00, zA0V ? 1 : 0);
        return new C55419RhZ(c5i4, !c5i4.A00.A03 ? new C5IE(strA00) : new C5IP(strA00));
    }

    private short A0F(Object obj) {
        AbstractC55432Rhm abstractC55432Rhm = (AbstractC55432Rhm) this;
        String strA0v = AbstractC22356AkH.A0v(obj);
        JsonElement jsonElementA0L = abstractC55432Rhm.A0L(strA0v);
        if (!(jsonElementA0L instanceof JsonPrimitive)) {
            throw A03(jsonElementA0L, "short", strA0v, abstractC55432Rhm);
        }
        JsonPrimitive jsonPrimitive = (JsonPrimitive) jsonElementA0L;
        try {
            int iA00 = AbstractC51127Okb.A00(jsonPrimitive);
            if (-32768 <= iA00 && iA00 <= 32767) {
                short s = (short) iA00;
                if (Short.valueOf(s) != null) {
                    return s;
                }
            }
            AbstractC55432Rhm.A06("short", strA0v, jsonPrimitive, abstractC55432Rhm);
            throw C0RU.createAndThrow();
        } catch (IllegalArgumentException unused) {
            AbstractC55432Rhm.A06("short", strA0v, jsonPrimitive, abstractC55432Rhm);
            throw C0RU.createAndThrow();
        }
    }

    private boolean A0G(Object obj) {
        AbstractC55432Rhm abstractC55432Rhm = (AbstractC55432Rhm) this;
        String strA0v = AbstractC22356AkH.A0v(obj);
        JsonElement jsonElementA0L = abstractC55432Rhm.A0L(strA0v);
        if (!(jsonElementA0L instanceof JsonPrimitive)) {
            throw A03(jsonElementA0L, "boolean", strA0v, abstractC55432Rhm);
        }
        JsonPrimitive jsonPrimitive = (JsonPrimitive) jsonElementA0L;
        try {
            Boolean boolA02 = AbstractC51127Okb.A02(jsonPrimitive);
            if (boolA02 != null) {
                return boolA02.booleanValue();
            }
            AbstractC55432Rhm.A06("boolean", strA0v, jsonPrimitive, abstractC55432Rhm);
            throw C0RU.createAndThrow();
        } catch (IllegalArgumentException unused) {
            AbstractC55432Rhm.A06("boolean", strA0v, jsonPrimitive, abstractC55432Rhm);
            throw C0RU.createAndThrow();
        }
    }

    @Override // kotlinx.serialization.encoding.Decoder
    public final boolean AMh() {
        return A0G(A00(this));
    }

    @Override // p000X.InterfaceC56098Rvo
    public final boolean AMi(SerialDescriptor serialDescriptor, int i) {
        return A0G(A02(serialDescriptor, this, i));
    }

    @Override // kotlinx.serialization.encoding.Decoder
    public final byte AMj() {
        return A07(A00(this));
    }

    @Override // p000X.InterfaceC56098Rvo
    public final byte AMk(SerialDescriptor serialDescriptor, int i) {
        return A07(A02(serialDescriptor, this, i));
    }

    @Override // kotlinx.serialization.encoding.Decoder
    public final char AMl() {
        return A08(A00(this));
    }

    @Override // p000X.InterfaceC56098Rvo
    public final char AMm(SerialDescriptor serialDescriptor, int i) {
        return A08(A02(serialDescriptor, this, i));
    }

    @Override // kotlinx.serialization.encoding.Decoder
    public final double AMn() {
        return A09(A00(this));
    }

    @Override // p000X.InterfaceC56098Rvo
    public final double AMo(SerialDescriptor serialDescriptor, int i) {
        return A09(A02(serialDescriptor, this, i));
    }

    @Override // kotlinx.serialization.encoding.Decoder
    public final int AMq(SerialDescriptor serialDescriptor) {
        C24750yX.A0G(serialDescriptor, 0);
        AbstractC55432Rhm abstractC55432Rhm = (AbstractC55432Rhm) this;
        String str = (String) A00(this);
        C24750yX.A0G(str, 0);
        C5I4 c5i4 = abstractC55432Rhm.A01;
        JsonElement jsonElementA0L = abstractC55432Rhm.A0L(str);
        String strBD6 = serialDescriptor.BD6();
        if (jsonElementA0L instanceof JsonPrimitive) {
            return C5IR.A00(((JsonPrimitive) jsonElementA0L).A00(), "", serialDescriptor, c5i4);
        }
        throw A04(jsonElementA0L, strBD6, str, abstractC55432Rhm, 1);
    }

    @Override // kotlinx.serialization.encoding.Decoder
    public final float AMr() {
        return A0A(A00(this));
    }

    @Override // p000X.InterfaceC56098Rvo
    public final float AMs(SerialDescriptor serialDescriptor, int i) {
        return A0A(A02(serialDescriptor, this, i));
    }

    @Override // kotlinx.serialization.encoding.Decoder
    public Decoder AMx(SerialDescriptor serialDescriptor) {
        AbstractC55432Rhm abstractC55432Rhm = (AbstractC55432Rhm) this;
        C24750yX.A0G(serialDescriptor, 0);
        if (AbstractC12100Xa.A0X(((AbstractC55099RaG) abstractC55432Rhm).A01) != null) {
            return abstractC55432Rhm.A0E(A00(abstractC55432Rhm), serialDescriptor);
        }
        C5I4 c5i4 = abstractC55432Rhm.A01;
        JsonElement jsonElementA0J = abstractC55432Rhm.A0J();
        String str = abstractC55432Rhm.A00;
        C24750yX.A0G(jsonElementA0J, 2);
        C55459RiF c55459RiF = new C55459RiF(str, c5i4, jsonElementA0J);
        c55459RiF.A00 = jsonElementA0J;
        ((AbstractC55099RaG) c55459RiF).A01.add("primitive");
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c55459RiF.AMx(serialDescriptor);
    }

    @Override // p000X.InterfaceC56098Rvo
    public final Decoder AMy(SerialDescriptor serialDescriptor, int i) {
        return A0E(A02(serialDescriptor, this, i), serialDescriptor.AlL(i));
    }

    @Override // kotlinx.serialization.encoding.Decoder
    public final int AMz() {
        return A0B(A00(this));
    }

    @Override // p000X.InterfaceC56098Rvo
    public final int AN0(SerialDescriptor serialDescriptor, int i) {
        return A0B(A02(serialDescriptor, this, i));
    }

    @Override // kotlinx.serialization.encoding.Decoder
    public final long AN3() {
        return A0C(A00(this));
    }

    @Override // p000X.InterfaceC56098Rvo
    public final long AN4(SerialDescriptor serialDescriptor, int i) {
        return A0C(A02(serialDescriptor, this, i));
    }

    @Override // p000X.InterfaceC56098Rvo
    public final Object AN6(C4DL c4dl, SerialDescriptor serialDescriptor, int i) {
        AbstractC93754aD.A1K(serialDescriptor, c4dl);
        AbstractC55458RiC abstractC55458RiC = (AbstractC55458RiC) this;
        String strA0I = abstractC55458RiC.A0I(serialDescriptor, i);
        C24750yX.A0G(strA0I, 0);
        AbstractC12100Xa.A0X(abstractC55458RiC.A01);
        this.A01.add(strA0I);
        Object objAN9 = (c4dl.getDescriptor().BZd() || AN5()) ? AN9(c4dl) : null;
        if (!this.A00) {
            A00(this);
        }
        this.A00 = false;
        return objAN9;
    }

    @Override // p000X.InterfaceC56098Rvo
    public final Object AN8(C4DL c4dl, SerialDescriptor serialDescriptor, int i) {
        AbstractC93754aD.A1K(serialDescriptor, c4dl);
        AbstractC55458RiC abstractC55458RiC = (AbstractC55458RiC) this;
        String strA0I = abstractC55458RiC.A0I(serialDescriptor, i);
        C24750yX.A0G(strA0I, 0);
        AbstractC12100Xa.A0X(abstractC55458RiC.A01);
        this.A01.add(strA0I);
        Object objAN9 = AN9(c4dl);
        if (!this.A00) {
            A00(this);
        }
        this.A00 = false;
        return objAN9;
    }

    @Override // kotlinx.serialization.encoding.Decoder
    public Object AN9(C4DL c4dl) {
        AbstractC55432Rhm abstractC55432Rhm = (AbstractC55432Rhm) this;
        C24750yX.A0G(c4dl, 0);
        if (c4dl instanceof C5IJ) {
            C5I4 c5i4 = abstractC55432Rhm.A01;
            if (!c5i4.A00.A0F) {
                C5IJ c5ij = (C5IJ) c4dl;
                String strA00 = AbstractC156527Vm.A00(c5ij.getDescriptor(), c5i4);
                JsonElement jsonElementA0K = abstractC55432Rhm.A0K();
                String strBD6 = c5ij.getDescriptor().BD6();
                if (!(jsonElementA0K instanceof JsonObject)) {
                    throw AbstractC53957Qjq.A01(jsonElementA0K.toString(), A01(jsonElementA0K, strBD6, abstractC55432Rhm), -1);
                }
                JsonObject jsonObject = (JsonObject) jsonElementA0K;
                JsonElement jsonElement = (JsonElement) jsonObject.get(strA00);
                try {
                    C4DL c4dlA00 = AbstractC157657aO.A00(jsonElement != null ? AbstractC51127Okb.A04(AbstractC51127Okb.A07(jsonElement)) : null, abstractC55432Rhm, c5ij);
                    C24750yX.A0K(c4dlA00, AbstractC93724aA.A00(1450));
                    return QB2.A00(strA00, c4dlA00, c5i4, jsonObject);
                } catch (C79363mS e) {
                    String message = e.getMessage();
                    C24750yX.A0F(message);
                    throw AbstractC53957Qjq.A01(jsonObject.toString(), message, -1);
                }
            }
        }
        return c4dl.deserialize(abstractC55432Rhm);
    }

    @Override // kotlinx.serialization.encoding.Decoder
    public final short ANA() {
        return A0F(A00(this));
    }

    @Override // p000X.InterfaceC56098Rvo
    public final short ANB(SerialDescriptor serialDescriptor, int i) {
        return A0F(A02(serialDescriptor, this, i));
    }

    @Override // kotlinx.serialization.encoding.Decoder
    public final String ANC() {
        return A0D(A00(this));
    }

    @Override // p000X.InterfaceC56098Rvo
    public final String AND(SerialDescriptor serialDescriptor, int i) {
        return A0D(A02(serialDescriptor, this, i));
    }
}
