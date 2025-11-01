package p000X;

import com.facebook.privacy.e2ee.KeyPairVersion;
import com.facebook.secure.strictmodedi.StrictModeDI;
import com.facebook.wearable.common.comms.hera.shared.engine.consts.ConstantsKt;
import java.util.Set;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Encoder;
import redex.C$StoreFenceHelper;

/* renamed from: X.5Iz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C111135Iz extends AbstractC50881OgI implements InterfaceC111115Ix {
    public String A00;
    public String A01;
    public boolean A02;
    public final C5I4 A03;
    public final C5I6 A04;
    public final C111125Iy A05;
    public final C5I8 A06;
    public final C5IG A07;
    public final InterfaceC111115Ix[] A08;

    public C111135Iz(C5I4 c5i4, C111125Iy c111125Iy, C5IG c5ig, InterfaceC111115Ix[] interfaceC111115IxArr) {
        C24750yX.A0G(c111125Iy, 1);
        C24750yX.A0G(c5i4, 2);
        C24750yX.A0G(c5ig, 3);
        this.A05 = c111125Iy;
        this.A03 = c5i4;
        this.A07 = c5ig;
        this.A08 = interfaceC111115IxArr;
        this.A06 = c5i4.A02;
        this.A04 = c5i4.A00;
        int iOrdinal = c5ig.ordinal();
        if (interfaceC111115IxArr != null) {
            interfaceC111115IxArr[iOrdinal] = this;
        }
    }

    @Override // p000X.AbstractC50881OgI
    public void A01(SerialDescriptor serialDescriptor, int i) {
        C111125Iy c111125Iy;
        int iOrdinal = this.A07.ordinal();
        if (iOrdinal != 1) {
            boolean z = false;
            if (iOrdinal != 2) {
                if (iOrdinal == 3) {
                    if (i == 0) {
                        this.A02 = true;
                        return;
                    }
                    if (i == 1) {
                        C111125Iy c111125Iy2 = this.A05;
                        c111125Iy2.A01(',');
                        if (c111125Iy2 instanceof C5J1) {
                            c111125Iy2.A01(' ');
                        }
                        this.A02 = false;
                        return;
                    }
                    return;
                }
                C111125Iy c111125Iy3 = this.A05;
                if (!c111125Iy3.A00) {
                    c111125Iy3.A01(',');
                }
                c111125Iy3.A00();
                C24750yX.A0G(this.A03, 1);
                C24750yX.areEqual(serialDescriptor.AvE(), C5IL.A00);
                AR9(serialDescriptor.AlO(i));
                c111125Iy3.A01(':');
                if (c111125Iy3 instanceof C5J1) {
                    c111125Iy3.A01(' ');
                    return;
                }
                return;
            }
            c111125Iy = this.A05;
            if (!c111125Iy.A00) {
                if (i % 2 == 0) {
                    c111125Iy.A01(',');
                    c111125Iy.A00();
                    z = true;
                } else {
                    c111125Iy.A01(':');
                    if (c111125Iy instanceof C5J1) {
                        c111125Iy.A01(' ');
                    }
                }
                this.A02 = z;
                return;
            }
            this.A02 = true;
        } else {
            c111125Iy = this.A05;
            if (!c111125Iy.A00) {
                c111125Iy.A01(',');
            }
        }
        c111125Iy.A00();
    }

    @Override // kotlinx.serialization.encoding.Encoder
    public OZ0 ABO(SerialDescriptor serialDescriptor) {
        InterfaceC111115Ix interfaceC111115Ix;
        C24750yX.A0G(serialDescriptor, 0);
        C5I4 c5i4 = this.A03;
        C5IG c5igA01 = C5IK.A01(serialDescriptor, c5i4);
        char c = c5igA01.begin;
        if (c != 0) {
            C111125Iy c111125Iy = this.A05;
            c111125Iy.A01(c);
            if (c111125Iy instanceof C5J1) {
                C5J1 c5j1 = (C5J1) c111125Iy;
                ((C111125Iy) c5j1).A00 = true;
                c5j1.A00++;
            } else {
                c111125Iy.A00 = true;
            }
        }
        String str = this.A00;
        if (str != null) {
            String strBD6 = this.A01;
            if (strBD6 == null) {
                strBD6 = serialDescriptor.BD6();
            }
            C111125Iy c111125Iy2 = this.A05;
            c111125Iy2.A00();
            AR9(str);
            c111125Iy2.A01(':');
            if (c111125Iy2 instanceof C5J1) {
                c111125Iy2.A01(' ');
            }
            AR9(strBD6);
            this.A00 = null;
            this.A01 = null;
        }
        if (this.A07 == c5igA01) {
            return this;
        }
        InterfaceC111115Ix[] interfaceC111115IxArr = this.A08;
        return (interfaceC111115IxArr == null || (interfaceC111115Ix = interfaceC111115IxArr[c5igA01.ordinal()]) == null) ? new C111135Iz(c5i4, this.A05, c5igA01, interfaceC111115IxArr) : interfaceC111115Ix;
    }

    @Override // p000X.AbstractC50881OgI, kotlinx.serialization.encoding.Encoder
    public void AQr(boolean z) {
        if (this.A02) {
            AR9(String.valueOf(z));
        } else {
            this.A05.A01.DM6(String.valueOf(z));
        }
    }

    @Override // p000X.AbstractC50881OgI, kotlinx.serialization.encoding.Encoder
    public void AQt(byte b) {
        if (this.A02) {
            AR9(String.valueOf((int) b));
            return;
        }
        C111125Iy c111125Iy = this.A05;
        if (!(c111125Iy instanceof C161077gX)) {
            ((C111095Iv) c111125Iy.A01).DM6(String.valueOf(b));
            return;
        }
        C161077gX c161077gX = (C161077gX) c111125Iy;
        boolean z = c161077gX.A00;
        String strValueOf = String.valueOf(b & 255);
        if (z) {
            c161077gX.A02(strValueOf);
        } else {
            c161077gX.A03(strValueOf);
        }
    }

    @Override // p000X.AbstractC50881OgI, kotlinx.serialization.encoding.Encoder
    public void AQu(double d) {
        if (this.A02) {
            AR9(String.valueOf(d));
        } else {
            this.A05.A01.DM6(String.valueOf(d));
        }
        if (this.A04.A04) {
            return;
        }
        if (Double.isInfinite(d) || Double.isNaN(d)) {
            Double dValueOf = Double.valueOf(d);
            String string = this.A05.A01.toString();
            C24750yX.A0G(string, 1);
            StringBuilder sbA0k = AnonymousClass001.A0k();
            sbA0k.append("Unexpected special floating-point value ");
            sbA0k.append(dValueOf);
            sbA0k.append(". By default, non-finite floating point values are prohibited because they do not conform JSON specification. It is possible to deserialize them using 'JsonBuilder.allowSpecialFloatingPointValues = true'\nCurrent output: ");
            String strA0b = AnonymousClass001.A0b(AbstractC53957Qjq.A00(-1, string), sbA0k);
            C24750yX.A0G(strA0b, 1);
            throw new C55464RiK(strA0b);
        }
    }

    @Override // kotlinx.serialization.encoding.Encoder
    public void AQw(SerialDescriptor serialDescriptor, int i) {
        C24750yX.A0G(serialDescriptor, 0);
        AR9(serialDescriptor.AlO(i));
    }

    @Override // p000X.AbstractC50881OgI, kotlinx.serialization.encoding.Encoder
    public void AQx(float f) {
        if (this.A02) {
            AR9(String.valueOf(f));
        } else {
            this.A05.A01.DM6(String.valueOf(f));
        }
        if (this.A04.A04) {
            return;
        }
        if (Float.isInfinite(f) || Float.isNaN(f)) {
            Float fValueOf = Float.valueOf(f);
            String string = this.A05.A01.toString();
            C24750yX.A0G(string, 1);
            StringBuilder sbA0k = AnonymousClass001.A0k();
            sbA0k.append("Unexpected special floating-point value ");
            sbA0k.append(fValueOf);
            sbA0k.append(". By default, non-finite floating point values are prohibited because they do not conform JSON specification. It is possible to deserialize them using 'JsonBuilder.allowSpecialFloatingPointValues = true'\nCurrent output: ");
            String strA0b = AnonymousClass001.A0b(AbstractC53957Qjq.A00(-1, string), sbA0k);
            C24750yX.A0G(strA0b, 1);
            throw new C55464RiK(strA0b);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:6:0x0015  */
    @Override // p000X.AbstractC50881OgI, kotlinx.serialization.encoding.Encoder
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Encoder AQz(SerialDescriptor serialDescriptor) {
        boolean z;
        C111125Iy c111125Iy;
        C161087gY c161087gY;
        C24750yX.A0G(serialDescriptor, 0);
        Set set = QCY.A00;
        if (serialDescriptor.isInline()) {
            z = QCY.A00.contains(serialDescriptor);
        }
        if (z) {
            C111125Iy c111125Iy2 = this.A05;
            boolean z2 = c111125Iy2 instanceof C161077gX;
            c111125Iy = c111125Iy2;
            if (!z2) {
                UBV ubv = c111125Iy2.A01;
                boolean z3 = this.A02;
                C161077gX c161077gX = new C161077gX(ubv);
                c161077gX.A00 = z3;
                c161087gY = c161077gX;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                c111125Iy = c161087gY;
            }
        } else {
            if (!serialDescriptor.isInline() || !serialDescriptor.equals(AbstractC51127Okb.A00)) {
                if (this.A00 != null) {
                    this.A01 = serialDescriptor.BD6();
                }
                return this;
            }
            C111125Iy c111125Iy3 = this.A05;
            boolean z4 = c111125Iy3 instanceof C161087gY;
            c111125Iy = c111125Iy3;
            if (!z4) {
                UBV ubv2 = c111125Iy3.A01;
                boolean z5 = this.A02;
                C161087gY c161087gY2 = new C161087gY(ubv2);
                c161087gY2.A00 = z5;
                c161087gY = c161087gY2;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                c111125Iy = c161087gY;
            }
        }
        return new C111135Iz(this.A03, c111125Iy, this.A07, null);
    }

    @Override // p000X.AbstractC50881OgI, kotlinx.serialization.encoding.Encoder
    public void AR0(int i) {
        if (this.A02) {
            AR9(String.valueOf(i));
            return;
        }
        C111125Iy c111125Iy = this.A05;
        if (!(c111125Iy instanceof C161077gX)) {
            ((C111095Iv) c111125Iy.A01).DM6(String.valueOf(i));
            return;
        }
        C161077gX c161077gX = (C161077gX) c111125Iy;
        boolean z = c161077gX.A00;
        String string = Long.toString(i & KeyPairVersion.UINT32MAX, 10);
        if (z) {
            c161077gX.A02(string);
        } else {
            c161077gX.A03(string);
        }
    }

    @Override // p000X.AbstractC50881OgI, kotlinx.serialization.encoding.Encoder
    public void AR2(long j) {
        String str;
        String str2;
        if (this.A02) {
            AR9(String.valueOf(j));
            return;
        }
        C111125Iy c111125Iy = this.A05;
        if (!(c111125Iy instanceof C161077gX)) {
            ((C111095Iv) c111125Iy.A01).DM6(String.valueOf(j));
            return;
        }
        C161077gX c161077gX = (C161077gX) c111125Iy;
        if (c161077gX.A00) {
            if (j == 0) {
                str2 = ConstantsKt.CAMERA_ID_FRONT;
            } else if (j > 0) {
                str2 = Long.toString(j, 10);
            } else {
                char[] cArr = new char[64];
                long j2 = (j >>> 1) / 5;
                int i = 63;
                cArr[63] = Character.forDigit((int) (j - (10 * j2)), 10);
                while (j2 > 0) {
                    i--;
                    cArr[i] = Character.forDigit((int) (j2 % 10), 10);
                    j2 /= 10;
                }
                str2 = new String(cArr, i, 64 - i);
            }
            c161077gX.A02(str2);
            return;
        }
        if (j == 0) {
            str = ConstantsKt.CAMERA_ID_FRONT;
        } else if (j > 0) {
            str = Long.toString(j, 10);
        } else {
            char[] cArr2 = new char[64];
            long j3 = (j >>> 1) / 5;
            int i2 = 63;
            cArr2[63] = Character.forDigit((int) (j - (10 * j3)), 10);
            while (j3 > 0) {
                i2--;
                cArr2[i2] = Character.forDigit((int) (j3 % 10), 10);
                j3 /= 10;
            }
            str = new String(cArr2, i2, 64 - i2);
        }
        c161077gX.A03(str);
    }

    @Override // kotlinx.serialization.encoding.Encoder
    public void AR4() {
        this.A05.A03(StrictModeDI.empty);
    }

    @Override // p000X.AbstractC50881OgI, p000X.OZ0
    public void AR5(Object obj, InterfaceC874545e interfaceC874545e, SerialDescriptor serialDescriptor, int i) {
        C24750yX.A0G(serialDescriptor, 0);
        C24750yX.A0G(interfaceC874545e, 2);
        if (obj != null || this.A04.A0A) {
            super.AR5(obj, interfaceC874545e, serialDescriptor, i);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:28:0x007c, code lost:
    
        if (p000X.C24750yX.areEqual(r1, p000X.C161057gV.A00) == false) goto L45;
     */
    /* JADX WARN: Removed duplicated region for block: B:11:0x001c  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0089  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00bf  */
    @Override // p000X.AbstractC50881OgI, kotlinx.serialization.encoding.Encoder
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void AR7(Object obj, InterfaceC874545e interfaceC874545e) {
        String strA00;
        C24750yX.A0G(interfaceC874545e, 0);
        C5I4 c5i4 = this.A03;
        C5I6 c5i6 = c5i4.A00;
        if (!c5i6.A0F) {
            boolean z = interfaceC874545e instanceof C5IJ;
            Integer num = c5i6.A00;
            if (z) {
                if (num == C0RG.A00) {
                    strA00 = null;
                }
                C5IJ c5ij = (C5IJ) interfaceC874545e;
                if (obj != null) {
                    StringBuilder sbA0k = AnonymousClass001.A0k();
                    sbA0k.append("Value for serializer ");
                    sbA0k.append(c5ij.getDescriptor());
                    throw AnonymousClass001.A0M(" should always be non-null. Please report issue to the kotlinx.serialization tracker.", sbA0k);
                }
                InterfaceC874545e interfaceC874545eA01 = AbstractC157657aO.A01(obj, this, c5ij);
                if (strA00 != null && (interfaceC874545e instanceof C36259HLk)) {
                    SerialDescriptor descriptor = interfaceC874545eA01.getDescriptor();
                    C24750yX.A0G(descriptor, 0);
                    if (AbstractC51140Oko.A00(descriptor).contains(strA00)) {
                        throw AnonymousClass001.A0P(AbstractC10760Rg.A15("Sealed class '", interfaceC874545eA01.getDescriptor().BD6(), "' cannot be serialized as base class '", ((C36259HLk) interfaceC874545e).getDescriptor().BD6(), "' because it has property name that conflicts with JSON class discriminator '", strA00, "'. You can either change class discriminator in JsonConfiguration, rename property with @SerialName annotation or fall back to array polymorphism"));
                    }
                }
                AbstractC52807Ptj abstractC52807PtjAvE = interfaceC874545eA01.getDescriptor().AvE();
                C24750yX.A0G(abstractC52807PtjAvE, 0);
                if (abstractC52807PtjAvE instanceof C55418RhY) {
                    throw AnonymousClass001.A0P("Enums cannot be serialized polymorphically with 'type' parameter. You can use 'JsonBuilder.useArrayPolymorphism' instead");
                }
                if (abstractC52807PtjAvE instanceof AbstractC55417RhX) {
                    throw AnonymousClass001.A0P("Primitives cannot be serialized polymorphically with 'type' parameter. You can use 'JsonBuilder.useArrayPolymorphism' instead");
                }
                if (abstractC52807PtjAvE instanceof C5IM) {
                    throw AnonymousClass001.A0P("Actual serializer for polymorphic cannot be polymorphic itself");
                }
                interfaceC874545e = interfaceC874545eA01;
                if (strA00 != null) {
                    String strBD6 = interfaceC874545e.getDescriptor().BD6();
                    this.A00 = strA00;
                    this.A01 = strBD6;
                }
            } else {
                int iIntValue = num.intValue();
                if (iIntValue != 0 && iIntValue != 2) {
                    if (iIntValue != 1) {
                        throw C18N.A16();
                    }
                    AbstractC52807Ptj abstractC52807PtjAvE2 = interfaceC874545e.getDescriptor().AvE();
                    if (!C24750yX.areEqual(abstractC52807PtjAvE2, C5IL.A00)) {
                    }
                }
            }
            strA00 = AbstractC156527Vm.A00(interfaceC874545e.getDescriptor(), c5i4);
            if (z) {
                C5IJ c5ij2 = (C5IJ) interfaceC874545e;
                if (obj != null) {
                }
            }
            if (strA00 != null) {
            }
        }
        interfaceC874545e.serialize(this, obj);
    }

    @Override // p000X.AbstractC50881OgI, kotlinx.serialization.encoding.Encoder
    public void AR8(short s) {
        if (this.A02) {
            AR9(String.valueOf((int) s));
            return;
        }
        C111125Iy c111125Iy = this.A05;
        if (!(c111125Iy instanceof C161077gX)) {
            ((C111095Iv) c111125Iy.A01).DM6(String.valueOf(s));
            return;
        }
        C161077gX c161077gX = (C161077gX) c111125Iy;
        boolean z = c161077gX.A00;
        String strValueOf = String.valueOf(s & 65535);
        if (z) {
            c161077gX.A02(strValueOf);
        } else {
            c161077gX.A03(strValueOf);
        }
    }

    @Override // p000X.AbstractC50881OgI, kotlinx.serialization.encoding.Encoder
    public void AR9(String str) {
        C24750yX.A0G(str, 0);
        this.A05.A02(str);
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0022  */
    @Override // p000X.OZ0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void ARW() {
        C5IG c5ig = this.A07;
        if (c5ig.end != 0) {
            C111125Iy c111125Iy = this.A05;
            if (c111125Iy instanceof C5J1) {
                C5J1 c5j1 = (C5J1) c111125Iy;
                c5j1.A00--;
                if (c111125Iy.A00) {
                    c111125Iy.A00 = false;
                } else {
                    c111125Iy.A00();
                }
            }
            c111125Iy.A01(c5ig.end);
        }
    }

    @Override // p000X.OZ0
    public boolean D7h() {
        return this.A04.A09;
    }
}
