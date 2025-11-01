package p000X;

import com.facebook.common.dextricks.DalvikInternals;
import kotlin.Deprecated;

/* renamed from: X.SoA, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public abstract class AbstractC57477SoA {
    /* JADX WARN: Removed duplicated region for block: B:14:0x0034  */
    @Deprecated(message = "Compose based MDS components are not supported by the MDS team. Use at your own risk. Consider using the Litho components instead.")
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void A00(InterfaceC10960Sg interfaceC10960Sg, UCC ucc, UBR ubr, EnumC34131dQ enumC34131dQ, EnumC45771zl enumC45771zl, String str, int i, int i2, long j) {
        String str2 = str;
        UBR ubr2 = ubr;
        EnumC45771zl enumC45771zl2 = enumC45771zl;
        long j2 = j;
        UCC ucc2 = ucc;
        C24750yX.A0G(enumC34131dQ, 0);
        interfaceC10960Sg.DCg(267174124);
        int iA03 = (i2 & 1) != 0 ? i | 6 : (i & 6) == 0 ? AbstractC22364AkP.A03(interfaceC10960Sg, enumC34131dQ) | i : i;
        int i3 = i2 & 2;
        if (i3 != 0) {
            iA03 |= 48;
        } else if ((i & 48) == 0) {
            iA03 |= AbstractC56226RyZ.A0C(interfaceC10960Sg, ucc);
        }
        if ((i & 384) == 0) {
            if ((i2 & 4) == 0) {
                int i4 = interfaceC10960Sg.AEf(j2) ? 256 : 128;
                iA03 |= i4;
            }
        }
        int i5 = i2 & 8;
        if (i5 != 0) {
            iA03 |= 3072;
        } else if ((i & 3072) == 0) {
            iA03 |= AbstractC56226RyZ.A0E(interfaceC10960Sg, enumC45771zl2);
        }
        int i6 = i2 & 16;
        if (i6 != 0) {
            iA03 |= DalvikInternals.IOPRIO_BACKGROUND;
        } else if ((i & DalvikInternals.IOPRIO_BACKGROUND) == 0) {
            iA03 |= AbstractC56226RyZ.A0F(interfaceC10960Sg, ubr2);
        }
        int i7 = i2 & 32;
        int iA0G = 196608;
        if (i7 != 0) {
            iA03 |= iA0G;
        } else if ((i & 196608) == 0) {
            iA0G = AbstractC56226RyZ.A0G(interfaceC10960Sg, str2);
            iA03 |= iA0G;
        }
        if ((74899 & iA03) == 74898 && interfaceC10960Sg.BEM()) {
            interfaceC10960Sg.DB8();
        } else {
            interfaceC10960Sg.DBz();
            if ((i & 1) == 0 || interfaceC10960Sg.AjO()) {
                if (i3 != 0) {
                    ucc2 = UCC.A00;
                }
                if ((i2 & 4) != 0) {
                    j2 = TUZ.A02((C11000Sk) interfaceC10960Sg, AbstractC57789SvB.A00).A0N;
                    iA03 &= -897;
                }
                if (i5 != 0) {
                    enumC45771zl2 = EnumC45771zl.SIZE_32;
                }
                if (i6 != 0) {
                    ubr2 = C58508TKc.A02;
                }
                if (i7 != 0) {
                    str2 = null;
                }
            } else {
                interfaceC10960Sg.DB8();
                if ((i2 & 4) != 0) {
                    iA03 &= -897;
                }
            }
            interfaceC10960Sg.ARK();
            C11000Sk c11000Sk = (C11000Sk) interfaceC10960Sg;
            TKH.A00(interfaceC10960Sg, (TUZ.A04(c11000Sk, TRj.A05) == EnumC56738STv.A03 && AbstractC94014af.A01(enumC34131dQ)) ? ucc2.DEr(AbstractC57386SmQ.A00(ucc2)) : ucc2, AbstractC57725Su3.A00(interfaceC10960Sg, ((C45761zk) TUZ.A04(c11000Sk, AbstractC57787Sv9.A00)).A05(enumC34131dQ, enumC45771zl2), 0), ubr2, str2, ((iA03 >> 12) & 112) | (iA03 & 57344), 32, j2, false);
        }
        U61 u61ARR = interfaceC10960Sg.ARR();
        if (u61ARR != null) {
            C58610TZj.A00(u61ARR, new C60002U3o(ucc2, ubr2, enumC34131dQ, enumC45771zl2, str2, i, i2, j2));
        }
    }
}
