package p000X;

import java.util.Arrays;
import java.util.Map;
import java.util.Set;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.json.JsonElement;
import kotlinx.serialization.json.JsonObject;

/* renamed from: X.79L, reason: invalid class name */
/* loaded from: classes4.dex */
public abstract class C79L implements InterfaceC56098Rvo, Decoder {
    private void A01() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append(AbstractC93734aB.A1G(getClass()));
        throw new C79363mS(AnonymousClass001.A0e(" can't retrieve untyped values", sbA0k));
    }

    @Override // kotlinx.serialization.encoding.Decoder
    public InterfaceC56098Rvo ABN(SerialDescriptor serialDescriptor) {
        if (!(this instanceof C5IH)) {
            return this;
        }
        C5IH c5ih = (C5IH) this;
        C24750yX.A0G(serialDescriptor, 0);
        C5I4 c5i4 = c5ih.A02;
        C5IG c5igA01 = C5IK.A01(serialDescriptor, c5i4);
        AbstractC1518178l abstractC1518178l = c5ih.A04;
        C5IF c5if = abstractC1518178l.A03;
        int i = c5if.A00 + 1;
        c5if.A00 = i;
        Object[] objArr = c5if.A02;
        if (i == objArr.length) {
            int i2 = i * 2;
            Object[] objArrCopyOf = Arrays.copyOf(objArr, i2);
            C24750yX.A0C(objArrCopyOf);
            c5if.A02 = objArrCopyOf;
            int[] iArrCopyOf = Arrays.copyOf(c5if.A01, i2);
            C24750yX.A0C(iArrCopyOf);
            c5if.A01 = iArrCopyOf;
        }
        c5if.A02[i] = serialDescriptor;
        abstractC1518178l.A0F(c5igA01.begin);
        if (abstractC1518178l.A05() != 4) {
            int iOrdinal = c5igA01.ordinal();
            return (iOrdinal == 1 || iOrdinal == 2 || iOrdinal == 3 || c5ih.A06 != c5igA01 || !c5i4.A00.A0A) ? new C5IH(serialDescriptor, c5i4, abstractC1518178l, c5ih.A01, c5igA01) : c5ih;
        }
        AbstractC1518178l.A02(AbstractC50862Ofx.A00(61), abstractC1518178l);
        throw C0RU.createAndThrow();
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x006b  */
    @Override // kotlinx.serialization.encoding.Decoder
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean AMh() {
        String strA0a;
        boolean z;
        if (this instanceof C5IH) {
            AbstractC1518178l abstractC1518178l = ((C5IH) this).A04;
            int iA07 = abstractC1518178l.A07();
            String str = ((C5IE) abstractC1518178l).A00;
            int length = str.length();
            if (iA07 != length) {
                boolean z2 = false;
                if (str.charAt(iA07) == '\"') {
                    iA07++;
                    z2 = true;
                }
                if (iA07 >= length) {
                    iA07 = -1;
                }
                if (iA07 < length && iA07 != -1) {
                    int i = iA07 + 1;
                    int iCharAt = str.charAt(iA07) | ' ';
                    if (iCharAt == 102) {
                        AbstractC1518178l.A03("alse", abstractC1518178l, i);
                        z = false;
                    } else if (iCharAt == 116) {
                        AbstractC1518178l.A03("rue", abstractC1518178l, i);
                        z = true;
                    } else {
                        strA0a = AbstractC10760Rg.A0a("Expected valid boolean literal prefix, but had '", abstractC1518178l.A0B(), '\'');
                        AbstractC1518178l.A02(strA0a, abstractC1518178l);
                    }
                    if (z2) {
                        int i2 = abstractC1518178l.A00;
                        if (i2 != length) {
                            if (str.charAt(i2) == '\"') {
                                abstractC1518178l.A00++;
                            } else {
                                strA0a = "Expected closing quotation mark";
                            }
                        }
                        AbstractC1518178l.A02(strA0a, abstractC1518178l);
                    }
                    return z;
                }
                strA0a = "EOF";
                AbstractC1518178l.A02(strA0a, abstractC1518178l);
            }
        } else {
            A01();
        }
        throw C0RU.createAndThrow();
    }

    @Override // p000X.InterfaceC56098Rvo
    public final boolean AMi(SerialDescriptor serialDescriptor, int i) {
        return AMh();
    }

    @Override // kotlinx.serialization.encoding.Decoder
    public byte AMj() {
        AbstractC1518178l abstractC1518178l = ((C5IH) this).A04;
        long jA08 = abstractC1518178l.A08();
        byte b = (byte) jA08;
        if (jA08 == b) {
            return b;
        }
        AbstractC1518178l.A02(AbstractC10760Rg.A0S("Failed to parse byte for input '", '\'', jA08), abstractC1518178l);
        throw C0RU.createAndThrow();
    }

    @Override // p000X.InterfaceC56098Rvo
    public final byte AMk(SerialDescriptor serialDescriptor, int i) {
        return AMj();
    }

    @Override // kotlinx.serialization.encoding.Decoder
    public char AMl() {
        if (this instanceof C5IH) {
            AbstractC1518178l abstractC1518178l = ((C5IH) this).A04;
            String strA0B = abstractC1518178l.A0B();
            if (strA0B.length() == 1) {
                return strA0B.charAt(0);
            }
            AbstractC1518178l.A02(AbstractC10760Rg.A0a("Expected single char, but got '", strA0B, '\''), abstractC1518178l);
        } else {
            A01();
        }
        throw C0RU.createAndThrow();
    }

    @Override // p000X.InterfaceC56098Rvo
    public final char AMm(SerialDescriptor serialDescriptor, int i) {
        return AMl();
    }

    @Override // kotlinx.serialization.encoding.Decoder
    public double AMn() throws NumberFormatException {
        if (this instanceof C5IH) {
            C5IH c5ih = (C5IH) this;
            AbstractC1518178l abstractC1518178l = c5ih.A04;
            String strA0B = abstractC1518178l.A0B();
            try {
                double d = Double.parseDouble(strA0B);
                if (c5ih.A02.A00.A04 || !(Double.isInfinite(d) || Double.isNaN(d))) {
                    return d;
                }
                C5IH.A00(Double.valueOf(d), abstractC1518178l);
            } catch (IllegalArgumentException unused) {
                AbstractC1518178l.A02(AbstractC10760Rg.A0y(AbstractC50862Ofx.A00(55), AnonymousClass000.A00(126), "' for input '", strA0B, '\''), abstractC1518178l);
                throw C0RU.createAndThrow();
            }
        } else {
            A01();
        }
        throw C0RU.createAndThrow();
    }

    @Override // p000X.InterfaceC56098Rvo
    public final double AMo(SerialDescriptor serialDescriptor, int i) {
        return AMn();
    }

    @Override // kotlinx.serialization.encoding.Decoder
    public int AMq(SerialDescriptor serialDescriptor) {
        if (!(this instanceof C5IH)) {
            A01();
            throw C0RU.createAndThrow();
        }
        C5IH c5ih = (C5IH) this;
        C24750yX.A0G(serialDescriptor, 0);
        return C5IR.A00(c5ih.ANC(), AbstractC10760Rg.A0Z(" at path ", c5ih.A04.A03.A00()), serialDescriptor, c5ih.A02);
    }

    @Override // kotlinx.serialization.encoding.Decoder
    public float AMr() throws NumberFormatException {
        if (this instanceof C5IH) {
            C5IH c5ih = (C5IH) this;
            AbstractC1518178l abstractC1518178l = c5ih.A04;
            String strA0B = abstractC1518178l.A0B();
            try {
                float f = Float.parseFloat(strA0B);
                if (c5ih.A02.A00.A04 || !(Float.isInfinite(f) || Float.isNaN(f))) {
                    return f;
                }
                C5IH.A00(Float.valueOf(f), abstractC1518178l);
            } catch (IllegalArgumentException unused) {
                AbstractC1518178l.A02(AbstractC10760Rg.A0y(AbstractC50862Ofx.A00(55), "float", "' for input '", strA0B, '\''), abstractC1518178l);
                throw C0RU.createAndThrow();
            }
        } else {
            A01();
        }
        throw C0RU.createAndThrow();
    }

    @Override // p000X.InterfaceC56098Rvo
    public final float AMs(SerialDescriptor serialDescriptor, int i) {
        return AMr();
    }

    @Override // kotlinx.serialization.encoding.Decoder
    public Decoder AMx(SerialDescriptor serialDescriptor) {
        if (!(this instanceof C5IH)) {
            return this;
        }
        C5IH c5ih = (C5IH) this;
        C24750yX.A0G(serialDescriptor, 0);
        Set set = QCY.A00;
        if (!serialDescriptor.isInline() || !QCY.A00.contains(serialDescriptor)) {
            return c5ih;
        }
        return new C55419RhZ(c5ih.A02, c5ih.A04);
    }

    @Override // p000X.InterfaceC56098Rvo
    public Decoder AMy(SerialDescriptor serialDescriptor, int i) {
        C24750yX.A0G(serialDescriptor, 0);
        return AMx(serialDescriptor.AlL(i));
    }

    @Override // kotlinx.serialization.encoding.Decoder
    public int AMz() {
        AbstractC1518178l abstractC1518178l = ((C5IH) this).A04;
        long jA08 = abstractC1518178l.A08();
        int i = (int) jA08;
        if (jA08 == i) {
            return i;
        }
        AbstractC1518178l.A02(AbstractC10760Rg.A0S("Failed to parse int for input '", '\'', jA08), abstractC1518178l);
        throw C0RU.createAndThrow();
    }

    @Override // p000X.InterfaceC56098Rvo
    public final int AN0(SerialDescriptor serialDescriptor, int i) {
        return AMz();
    }

    @Override // kotlinx.serialization.encoding.Decoder
    public long AN3() {
        return ((C5IH) this).A04.A08();
    }

    @Override // p000X.InterfaceC56098Rvo
    public final long AN4(SerialDescriptor serialDescriptor, int i) {
        return AN3();
    }

    @Override // kotlinx.serialization.encoding.Decoder
    public boolean AN5() {
        if (!(this instanceof C5IH)) {
            return true;
        }
        C5IH c5ih = (C5IH) this;
        QID qid = c5ih.A05;
        return (qid == null || !qid.A00) && !c5ih.A04.A0J(true);
    }

    @Override // p000X.InterfaceC56098Rvo
    public final Object AN6(C4DL c4dl, SerialDescriptor serialDescriptor, int i) {
        C24750yX.A0G(c4dl, 2);
        if (c4dl.getDescriptor().BZd() || AN5()) {
            return AN9(c4dl);
        }
        return null;
    }

    @Override // p000X.InterfaceC56098Rvo
    public Object AN8(C4DL c4dl, SerialDescriptor serialDescriptor, int i) {
        boolean z;
        if (!(this instanceof C5IH)) {
            C24750yX.A0G(c4dl, 2);
            return AN9(c4dl);
        }
        C5IH c5ih = (C5IH) this;
        AbstractC93754aD.A1K(serialDescriptor, c4dl);
        if (c5ih.A06 == C5IG.A03 && (i & 1) == 0) {
            z = true;
            C5IF c5if = c5ih.A04.A03;
            int[] iArr = c5if.A01;
            int i2 = c5if.A00;
            if (iArr[i2] == -2) {
                c5if.A02[i2] = C7B5.A00;
            }
        } else {
            z = false;
        }
        Object objAN9 = c5ih.AN9(c4dl);
        if (z) {
            C5IF c5if2 = c5ih.A04.A03;
            int[] iArrCopyOf = c5if2.A01;
            int i3 = c5if2.A00;
            if (iArrCopyOf[i3] != -2) {
                int i4 = i3 + 1;
                c5if2.A00 = i4;
                Object[] objArr = c5if2.A02;
                if (i4 == objArr.length) {
                    int i5 = i4 * 2;
                    Object[] objArrCopyOf = Arrays.copyOf(objArr, i5);
                    C24750yX.A0C(objArrCopyOf);
                    c5if2.A02 = objArrCopyOf;
                    iArrCopyOf = Arrays.copyOf(c5if2.A01, i5);
                    C24750yX.A0C(iArrCopyOf);
                    c5if2.A01 = iArrCopyOf;
                }
            }
            Object[] objArr2 = c5if2.A02;
            int i6 = c5if2.A00;
            objArr2[i6] = objAN9;
            iArrCopyOf[i6] = -2;
        }
        return objAN9;
    }

    /* JADX WARN: Removed duplicated region for block: B:52:0x0150  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0151  */
    @Override // kotlinx.serialization.encoding.Decoder
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object AN9(C4DL c4dl) {
        String message;
        if (!(this instanceof C5IH)) {
            C24750yX.A0G(c4dl, 1);
            return c4dl.deserialize(this);
        }
        C5IH c5ih = (C5IH) this;
        C24750yX.A0G(c4dl, 0);
        try {
        } catch (C36257HLh e) {
            message = e.getMessage();
            C24750yX.A0F(message);
            if (AbstractC18130li.A0V(message, "at path", false)) {
            }
        }
        if (c4dl instanceof C5IJ) {
            C5I4 c5i4 = c5ih.A02;
            if (!c5i4.A00.A0F) {
                C5IJ c5ij = (C5IJ) c4dl;
                String strA00 = AbstractC156527Vm.A00(c5ij.getDescriptor(), c5i4);
                AbstractC1518178l abstractC1518178l = c5ih.A04;
                boolean z = c5ih.A03.A0C;
                C24750yX.A0G(strA00, 0);
                int i = abstractC1518178l.A00;
                try {
                    String strA0D = null;
                    if (abstractC1518178l.A04() == 6 && C24750yX.areEqual(abstractC1518178l.A0D(z), strA00)) {
                        abstractC1518178l.A01 = null;
                        if (abstractC1518178l.A04() == 5) {
                            strA0D = abstractC1518178l.A0D(z);
                        }
                    }
                    if (strA0D == null) {
                        String strA002 = AbstractC156527Vm.A00(c5ij.getDescriptor(), c5i4);
                        JsonElement jsonElementAN2 = c5ih.AN2();
                        String strBD6 = c5ij.getDescriptor().BD6();
                        if (!(jsonElementAN2 instanceof JsonObject)) {
                            Map map = C08O.A03;
                            String strA01 = AbstractC069208n.A01(JsonObject.class);
                            Class<?> cls = jsonElementAN2.getClass();
                            C24750yX.A0G(cls, 1);
                            throw AbstractC53957Qjq.A01(jsonElementAN2.toString(), AbstractC10760Rg.A16("Expected ", strA01, ", but had ", AbstractC069208n.A01(cls), AbstractC50862Ofx.A00(131), strBD6, AbstractC50862Ofx.A00(132), abstractC1518178l.A03.A00()), -1);
                        }
                        JsonObject jsonObject = (JsonObject) jsonElementAN2;
                        JsonElement jsonElement = (JsonElement) jsonObject.get(strA002);
                        try {
                            C4DL c4dlA00 = AbstractC157657aO.A00(jsonElement != null ? AbstractC51127Okb.A04(AbstractC51127Okb.A07(jsonElement)) : null, c5ih, c5ij);
                            C24750yX.A0K(c4dlA00, "null cannot be cast to non-null type kotlinx.serialization.DeserializationStrategy<T of kotlinx.serialization.json.internal.PolymorphicKt.decodeSerializableValuePolymorphic>");
                            return QB2.A00(strA002, c4dlA00, c5i4, jsonObject);
                        } catch (C79363mS e2) {
                            String message2 = e2.getMessage();
                            C24750yX.A0F(message2);
                            throw AbstractC53957Qjq.A01(jsonObject.toString(), message2, -1);
                        }
                    }
                    try {
                        C4DL c4dlA002 = AbstractC157657aO.A00(strA0D, c5ih, c5ij);
                        C24750yX.A0K(c4dlA002, "null cannot be cast to non-null type kotlinx.serialization.DeserializationStrategy<T of kotlinx.serialization.json.internal.StreamingJsonDecoder.decodeSerializableValue>");
                        C7Pd c7Pd = new C7Pd();
                        c7Pd.A00 = strA00;
                        c5ih.A01 = c7Pd;
                        return c4dlA002.deserialize(c5ih);
                    } catch (C79363mS e3) {
                        String message3 = e3.getMessage();
                        C24750yX.A0F(message3);
                        C24750yX.A0H(message3, 0, message3);
                        int iA04 = AbstractC18130li.A04(message3, '\n', 0);
                        if (iA04 != -1) {
                            message3 = C24750yX.A05(message3, 0, iA04);
                        }
                        String strA0E = AbstractC18130li.A0E(".", message3);
                        String message4 = e3.getMessage();
                        C24750yX.A0F(message4);
                        C24750yX.A0H(message4, 0, "");
                        int iA042 = AbstractC18130li.A04(message4, '\n', 0);
                        abstractC1518178l.A0G(strA0E, iA042 != -1 ? C24750yX.A05(message4, iA042 + 1, message4.length()) : "", abstractC1518178l.A00);
                        throw C0RU.createAndThrow();
                    }
                } finally {
                    abstractC1518178l.A00 = i;
                    abstractC1518178l.A01 = null;
                }
                message = e.getMessage();
                C24750yX.A0F(message);
                if (AbstractC18130li.A0V(message, "at path", false)) {
                    throw new C36257HLh(AbstractC10760Rg.A0k(e.getMessage(), " at path: ", c5ih.A04.A03.A00()), e, e.missingFields);
                }
                throw e;
            }
        }
        return c4dl.deserialize(c5ih);
    }

    @Override // kotlinx.serialization.encoding.Decoder
    public short ANA() {
        AbstractC1518178l abstractC1518178l = ((C5IH) this).A04;
        long jA08 = abstractC1518178l.A08();
        short s = (short) jA08;
        if (jA08 == s) {
            return s;
        }
        AbstractC1518178l.A02(AbstractC10760Rg.A0S("Failed to parse short for input '", '\'', jA08), abstractC1518178l);
        throw C0RU.createAndThrow();
    }

    @Override // p000X.InterfaceC56098Rvo
    public final short ANB(SerialDescriptor serialDescriptor, int i) {
        return ANA();
    }

    @Override // kotlinx.serialization.encoding.Decoder
    public String ANC() {
        if (!(this instanceof C5IH)) {
            A01();
            throw C0RU.createAndThrow();
        }
        C5IH c5ih = (C5IH) this;
        boolean z = c5ih.A03.A0C;
        AbstractC1518178l abstractC1518178l = c5ih.A04;
        return z ? abstractC1518178l.A0C() : abstractC1518178l.A0A();
    }

    @Override // p000X.InterfaceC56098Rvo
    public final String AND(SerialDescriptor serialDescriptor, int i) {
        return ANC();
    }

    @Override // p000X.InterfaceC56098Rvo
    public void ARV(SerialDescriptor serialDescriptor) {
        if (this instanceof C5IH) {
            C5IH c5ih = (C5IH) this;
            C24750yX.A0G(serialDescriptor, 0);
            C5I6 c5i6 = c5ih.A02.A00;
            if (c5i6.A0B && serialDescriptor.AlP() == 0) {
                while (c5ih.AMp(serialDescriptor) != -1) {
                }
            }
            AbstractC1518178l abstractC1518178l = c5ih.A04;
            if (abstractC1518178l.A0I() && !c5i6.A06) {
                AbstractC53957Qjq.A03("", abstractC1518178l);
                throw C0RU.createAndThrow();
            }
            abstractC1518178l.A0F(c5ih.A06.end);
            C5IF c5if = abstractC1518178l.A03;
            int i = c5if.A00;
            int[] iArr = c5if.A01;
            if (iArr[i] == -2) {
                iArr[i] = -1;
                i--;
                c5if.A00 = i;
            }
            if (i != -1) {
                c5if.A00 = i - 1;
            }
        }
    }
}
