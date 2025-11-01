package p000X;

import java.util.ArrayList;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.json.JsonElement;

/* renamed from: X.5IH */
/* loaded from: classes4.dex */
public final class C5IH extends C79L implements InterfaceC56219RyN {
    public int A00;
    public C7Pd A01;
    public final C5I4 A02;
    public final C5I6 A03;
    public final AbstractC1518178l A04;
    public final QID A05;
    public final C5IG A06;
    public final C5I8 A07;

    public C5IH(SerialDescriptor serialDescriptor, C5I4 c5i4, AbstractC1518178l abstractC1518178l, C7Pd c7Pd, C5IG c5ig) {
        C24750yX.A0G(c5i4, 1);
        C24750yX.A0G(serialDescriptor, 4);
        this.A02 = c5i4;
        this.A06 = c5ig;
        this.A04 = abstractC1518178l;
        this.A07 = c5i4.A02;
        this.A00 = -1;
        this.A01 = c7Pd;
        C5I6 c5i6 = c5i4.A00;
        this.A03 = c5i6;
        this.A05 = c5i6.A0A ? null : new QID(serialDescriptor);
    }

    public static final void A00(Number number, AbstractC1518178l abstractC1518178l) {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("Unexpected special floating-point value ");
        sbA0k.append(number);
        abstractC1518178l.A0G(AnonymousClass001.A0e(". By default, non-finite floating point values are prohibited because they do not conform JSON specification", sbA0k), "It is possible to deserialize them using 'JsonBuilder.allowSpecialFloatingPointValues = true'", abstractC1518178l.A00);
        throw C0RU.createAndThrow();
    }

    /* JADX WARN: Code restructure failed: missing block: B:232:0x0089, code lost:
    
        if (r15.A02.A00.A06 == false) goto L341;
     */
    /* JADX WARN: Code restructure failed: missing block: B:300:0x0183, code lost:
    
        r1.append(r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:301:0x0194, code lost:
    
        throw p000X.AbstractC53957Qjq.A01(((p000X.C5IE) r3).A00, p000X.AnonymousClass001.A0b(r3.A03, r1), r2);
     */
    /* JADX WARN: Code restructure failed: missing block: B:339:0x024e, code lost:
    
        p000X.C24750yX.A0G(r9, 0);
        r1 = ((p000X.C5IE) r3).A00.subSequence(0, r3.A00).toString();
        p000X.C24750yX.A0G(r1, 0);
        r2 = p000X.AbstractC18130li.A07(r1, r9, r1.length() - 1);
        r1 = p000X.AbstractC10760Rg.A0a("Encountered an unknown key '", r9, '\'');
        r0 = "Use 'ignoreUnknownKeys = true' in 'Json {}' builder to ignore unknown keys.";
     */
    /* JADX WARN: Code restructure failed: missing block: B:341:0x027c, code lost:
    
        r0 = "object";
     */
    /* JADX WARN: Removed duplicated region for block: B:247:0x00ba  */
    /* JADX WARN: Removed duplicated region for block: B:256:0x00e7  */
    @Override // p000X.InterfaceC56098Rvo
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public int AMp(SerialDescriptor serialDescriptor) {
        int iNumberOfTrailingZeros;
        AbstractC1518178l abstractC1518178l;
        int i;
        String strA00;
        boolean zBZd;
        String strA0D;
        int i2;
        StringBuilder sbA0k;
        String str;
        C24750yX.A0G(serialDescriptor, 0);
        C5IG c5ig = this.A06;
        int iOrdinal = c5ig.ordinal();
        if (iOrdinal == 2) {
            int i3 = this.A00;
            boolean zA0I = false;
            boolean z = i3 % 2 != 0;
            iNumberOfTrailingZeros = -1;
            if (!z) {
                this.A04.A0F(':');
            } else if (i3 != -1) {
                zA0I = this.A04.A0I();
            }
            abstractC1518178l = this.A04;
            if (!abstractC1518178l.A0H()) {
                if (zA0I) {
                }
                if (c5ig != C5IG.A03) {
                }
                return iNumberOfTrailingZeros;
            }
            if (z) {
                int i4 = this.A00;
                int iA07 = abstractC1518178l.A00;
                if (i4 == -1) {
                    if (zA0I) {
                        strA00 = AbstractC50862Ofx.A00(61);
                        String str2 = "";
                        abstractC1518178l.A0G(strA00, str2, iA07);
                    }
                } else if (!zA0I) {
                    strA00 = "Expected comma after the key-value pair";
                    String str22 = "";
                    abstractC1518178l.A0G(strA00, str22, iA07);
                }
            }
            i = this.A00;
            iNumberOfTrailingZeros = i + 1;
            this.A00 = iNumberOfTrailingZeros;
            if (c5ig != C5IG.A03) {
            }
            return iNumberOfTrailingZeros;
        }
        abstractC1518178l = this.A04;
        if (iOrdinal != 0) {
            boolean zA0I2 = abstractC1518178l.A0I();
            iNumberOfTrailingZeros = -1;
            if (!abstractC1518178l.A0H()) {
                if (zA0I2 && !this.A02.A00.A06) {
                    String str3 = "array";
                    AbstractC53957Qjq.A03(str3, abstractC1518178l);
                }
                if (c5ig != C5IG.A03) {
                }
                return iNumberOfTrailingZeros;
            }
            i = this.A00;
            if (i != -1 && !zA0I2) {
                AbstractC1518178l.A02("Expected end of the array or comma", abstractC1518178l);
            }
            iNumberOfTrailingZeros = i + 1;
            this.A00 = iNumberOfTrailingZeros;
            if (c5ig != C5IG.A03) {
                C5IF c5if = abstractC1518178l.A03;
                c5if.A01[c5if.A00] = iNumberOfTrailingZeros;
            }
            return iNumberOfTrailingZeros;
        }
        loop0: while (true) {
            boolean zA0I3 = abstractC1518178l.A0I();
            if (abstractC1518178l.A0H()) {
                C5I6 c5i6 = this.A03;
                boolean z2 = c5i6.A0C;
                String strA0C = z2 ? abstractC1518178l.A0C() : abstractC1518178l.A09();
                abstractC1518178l.A0F(':');
                C5I4 c5i4 = this.A02;
                iNumberOfTrailingZeros = C5IR.A01(strA0C, serialDescriptor, c5i4);
                if (iNumberOfTrailingZeros == -3) {
                    if (!c5i6.A0B) {
                        C7Pd c7Pd = this.A01;
                        if (c7Pd == null || !C24750yX.areEqual(c7Pd.A00, strA0C)) {
                            break;
                        }
                        c7Pd.A00 = null;
                    }
                    ArrayList arrayListA0t = AnonymousClass001.A0t();
                    byte bA05 = abstractC1518178l.A05();
                    if (bA05 == 8 || bA05 == 6) {
                        while (true) {
                            byte bA052 = abstractC1518178l.A05();
                            if (bA052 != 1) {
                                if (bA052 == 8 || bA052 == 6) {
                                    arrayListA0t.add(Byte.valueOf(bA052));
                                } else if (bA052 == 9) {
                                    if (((Number) AbstractC12100Xa.A0W(arrayListA0t)).byteValue() != 8) {
                                        i2 = abstractC1518178l.A00;
                                        sbA0k = AnonymousClass001.A0k();
                                        str = "found ] instead of } at path: ";
                                        break loop0;
                                    }
                                    AbstractC11850Vz.A03(arrayListA0t);
                                } else if (bA052 == 7) {
                                    if (((Number) AbstractC12100Xa.A0W(arrayListA0t)).byteValue() != 6) {
                                        i2 = abstractC1518178l.A00;
                                        sbA0k = AnonymousClass001.A0k();
                                        str = "found } instead of ] at path: ";
                                        break loop0;
                                    }
                                    AbstractC11850Vz.A03(arrayListA0t);
                                } else if (bA052 == 10) {
                                    AbstractC1518178l.A02("Unexpected end of input due to malformed JSON during ignoring unknown keys", abstractC1518178l);
                                    break loop0;
                                }
                                abstractC1518178l.A04();
                                if (arrayListA0t.size() == 0) {
                                    break;
                                }
                            } else if (z2) {
                                abstractC1518178l.A0B();
                            } else {
                                abstractC1518178l.A09();
                            }
                        }
                    } else {
                        abstractC1518178l.A0B();
                    }
                } else {
                    if (!c5i6.A07) {
                        break;
                    }
                    boolean zBWg = serialDescriptor.BWg(iNumberOfTrailingZeros);
                    SerialDescriptor serialDescriptorAlL = serialDescriptor.AlL(iNumberOfTrailingZeros);
                    if (!zBWg || serialDescriptorAlL.BZd() || !abstractC1518178l.A0J(true)) {
                        if (!C24750yX.areEqual(serialDescriptorAlL.AvE(), C55418RhY.A00) || (((zBZd = serialDescriptorAlL.BZd()) && abstractC1518178l.A0J(false)) || (strA0D = abstractC1518178l.A0D(z2)) == null)) {
                            break;
                        }
                        int iA01 = C5IR.A01(strA0D, serialDescriptorAlL, c5i4);
                        if (!c5i4.A00.A0A) {
                            boolean z3 = zBZd;
                            if (iA01 != -3 || (!zBWg && !z3)) {
                                break;
                            }
                            abstractC1518178l.A0A();
                        }
                    }
                }
            } else if (!zA0I3 || this.A02.A00.A06) {
                QID qid = this.A05;
                if (qid != null) {
                    C53489QJu c53489QJu = qid.A01;
                    SerialDescriptor serialDescriptor2 = c53489QJu.A02;
                    int iAlP = serialDescriptor2.AlP();
                    while (true) {
                        long j = c53489QJu.A00;
                        if (j != -1) {
                            iNumberOfTrailingZeros = Long.numberOfTrailingZeros(j ^ (-1));
                            c53489QJu.A00 = j | (1 << iNumberOfTrailingZeros);
                            if (AnonymousClass001.A1U(c53489QJu.A01.invoke(serialDescriptor2, Integer.valueOf(iNumberOfTrailingZeros)))) {
                                break;
                            }
                        } else if (iAlP > 64) {
                            long[] jArr = c53489QJu.A03;
                            int length = jArr.length;
                            loop3: for (int i5 = 0; i5 < length; i5++) {
                                int i6 = (i5 + 1) * 64;
                                long j2 = jArr[i5];
                                while (j2 != -1) {
                                    int iNumberOfTrailingZeros2 = Long.numberOfTrailingZeros((-1) ^ j2);
                                    j2 |= 1 << iNumberOfTrailingZeros2;
                                    iNumberOfTrailingZeros = iNumberOfTrailingZeros2 + i6;
                                    if (AnonymousClass001.A1U(c53489QJu.A01.invoke(c53489QJu.A02, Integer.valueOf(iNumberOfTrailingZeros)))) {
                                        jArr[i5] = j2;
                                        break loop3;
                                    }
                                }
                                jArr[i5] = j2;
                            }
                        }
                    }
                } else {
                    iNumberOfTrailingZeros = -1;
                }
            }
        }
        QID qid2 = this.A05;
        if (qid2 != null) {
            C53489QJu c53489QJu2 = qid2.A01;
            if (iNumberOfTrailingZeros < 64) {
                c53489QJu2.A00 |= 1 << iNumberOfTrailingZeros;
            } else {
                int i7 = (iNumberOfTrailingZeros >>> 6) - 1;
                long[] jArr2 = c53489QJu2.A03;
                jArr2[i7] = jArr2[i7] | (1 << (iNumberOfTrailingZeros & 63));
            }
        }
        if (c5ig != C5IG.A03) {
        }
        return iNumberOfTrailingZeros;
        throw C0RU.createAndThrow();
    }

    @Override // p000X.InterfaceC56219RyN
    public JsonElement AN2() {
        return new C51126OkY(this.A02.A00, this.A04).A03();
    }

    @Override // p000X.InterfaceC56098Rvo
    public C5I8 BDA() {
        return this.A07;
    }
}
