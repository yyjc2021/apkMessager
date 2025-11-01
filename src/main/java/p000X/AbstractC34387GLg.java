package p000X;

import com.facebook.common.dextricks.StringTreeSet;
import com.facebook.errorreporting.field.ReportFieldString;
import com.facebook.messaging.integrity.frx.model.FRXEvidencePrompt;
import com.google.common.collect.ImmutableList;
import java.util.HashSet;

/* renamed from: X.GLg, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public abstract class AbstractC34387GLg {
    public static final EnumC34141dR A00(FLF flf) {
        C24750yX.A0G(flf, 0);
        switch (flf.ordinal()) {
            case 1:
                return EnumC34141dR.A0V;
            case 2:
                return EnumC34141dR.A2I;
            case 3:
            case 4:
                return EnumC34141dR.A2P;
            case 5:
            case 6:
            case 11:
            case 18:
            case 21:
            case 22:
                return EnumC34141dR.A0n;
            case 7:
            case 8:
                return EnumC34141dR.A1z;
            case 9:
                return EnumC34141dR.A1O;
            case 10:
            case 12:
            case 13:
            case 14:
            case 15:
            case 16:
            case 17:
                return EnumC34141dR.A1s;
            case 19:
            case 20:
                return EnumC34141dR.A1p;
            case 23:
            default:
                C18960nH.A0G("FRXModelTransformer", "unrecognized action type while getting M4 drawable");
                return EnumC34141dR.A1v;
            case 24:
                return EnumC34141dR.A02;
        }
    }

    public static final FLF A01(SXZ sxz) {
        if (sxz == null) {
            C18960nH.A0G("FRXModelTransformer", "GraphQL additional action type is null");
            return FLF.A0M;
        }
        switch (sxz.ordinal()) {
            case 4:
                break;
            case 8:
            case 12:
            case 92:
            case 96:
                break;
            case ReportFieldString.DEFAULT_STRING_FIELD_LENGTH /* 48 */:
            case 169:
                break;
            case 85:
            case 124:
            case 129:
            case 130:
            case 161:
                break;
            case 94:
                break;
            case 98:
                break;
            case 99:
                break;
            case 100:
                break;
            case 102:
                break;
            case 105:
                break;
            case 106:
                break;
            case 110:
            case 114:
                break;
            case 113:
                break;
            case 118:
                break;
            case 119:
            case 122:
                break;
            case 121:
                break;
            case 126:
                break;
            case StringTreeSet.OFFSET_BASE_ENCODING /* 127 */:
                break;
            case 136:
                break;
            case 154:
                break;
            case 155:
                break;
            case 163:
                break;
            case 236:
                break;
            case 237:
                break;
            default:
                C18960nH.A0P("FRXModelTransformer", "GraphQL additional action type %s is unknown", sxz.toString());
                break;
        }
        return FLF.A0M;
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x006c  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0090  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final FRXEvidencePrompt A02(ImmutableList immutableList, String str, String str2, String str3) {
        FLV flv;
        EnumC32448FKq enumC32448FKq;
        if (str3 == null) {
            return null;
        }
        int iHashCode = str3.hashCode();
        if (iHashCode != -1242696311) {
            if (iHashCode != 458697615) {
                if (iHashCode == 1977274075 && str3.equals("CELEBRITY_SELECTOR")) {
                    flv = FLV.A02;
                } else {
                    C18960nH.A0P("FRXModelTransformer", "GraphQL evidence type %s is unknown", str3);
                    flv = FLV.A05;
                }
            } else if (str3.equals("PAGE_SELECTOR")) {
                flv = FLV.A04;
            }
        } else if (str3.equals("PERSON_SELECTOR")) {
            flv = FLV.A06;
        }
        ImmutableList.Builder builderA0x = AbstractC93734aB.A0x();
        C4GG c4ggA0e = C18N.A0e(immutableList);
        while (c4ggA0e.hasNext()) {
            String str4 = (String) C18N.A0o(c4ggA0e);
            int iHashCode2 = str4.hashCode();
            if (iHashCode2 != 64006727) {
                if (iHashCode2 != 75888548) {
                    if (iHashCode2 == 215175251 && str4.equals("CONTACTS")) {
                        enumC32448FKq = EnumC32448FKq.A03;
                    } else {
                        C18960nH.A0P("FRXModelTransformer", "GraphQL evidence data source type %s is unknown", str4);
                        enumC32448FKq = EnumC32448FKq.A05;
                    }
                } else if (str4.equals("PAGES")) {
                    enumC32448FKq = EnumC32448FKq.A04;
                }
            } else if (str4.equals("CELEB")) {
                enumC32448FKq = EnumC32448FKq.A02;
            }
            builderA0x.add((Object) enumC32448FKq);
        }
        ImmutableList immutableListA01 = C1C4.A01(builderA0x);
        HashSet hashSetA0x = AnonymousClass001.A0x();
        ImmutableList.m410of();
        return new FRXEvidencePrompt(flv, immutableListA01, str2, str, AbstractC93764aE.A0e("fRXEvidenceType", hashSetA0x, hashSetA0x));
    }
}
