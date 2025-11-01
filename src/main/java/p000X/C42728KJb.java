package p000X;

import com.facebook.acra.util.minidump.MinidumpReader;
import com.facebook.common.dextricks.StringTreeSet;
import com.facebook.media.attachment.Kaleidoscope;
import com.facebook.privacy.e2ee.EncryptedBlob;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;

/* renamed from: X.KJb, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C42728KJb implements InterfaceC44368KvW {
    public final /* synthetic */ C4KA A00;
    public final /* synthetic */ C41681s6 A01;
    public final /* synthetic */ C118825ig A02;

    public C42728KJb(C4KA c4ka, C41681s6 c41681s6, C118825ig c118825ig) {
        this.A00 = c4ka;
        this.A02 = c118825ig;
        this.A01 = c41681s6;
    }

    @Override // p000X.InterfaceC44368KvW
    public boolean DL1(int i, Object obj) {
        int length;
        char cCharAt;
        char cCharAt2;
        int length2;
        C4KA c4ka;
        AnonymousClass277 anonymousClass277;
        C4KA c4ka2;
        AnonymousClass277 anonymousClass2772;
        C4KA c4ka3;
        AnonymousClass277 anonymousClass2773;
        C4KA c4ka4;
        AnonymousClass277 anonymousClass2774;
        C4KA c4ka5;
        AnonymousClass277 anonymousClass2775;
        C4KA c4ka6;
        AnonymousClass277 anonymousClass2776;
        C4KA c4ka7;
        AnonymousClass277 anonymousClass2777;
        if (i != 32) {
            if (i == 115) {
                this.A00.A0V(C18N.A00(obj));
                return false;
            }
            if (i == 231) {
                this.A00.A0U(C18N.A00(obj));
                return false;
            }
            if (i == 57) {
                C4KA c4ka8 = this.A00;
                AbstractC36939Hfp.A00(this.A02);
                try {
                    length = ((String) obj).length();
                } catch (Exception unused) {
                }
                C28u c28u = length != 6 ? length != 8 ? length != 10 ? length != 12 ? length == 13 ? C28u.SPACE_BETWEEN : C28u.STRETCH : C28u.SPACE_AROUND : C28u.FLEX_START : C28u.FLEX_END : C28u.CENTER;
                c4ka8.A2Q(c28u);
                return false;
            }
            if (i == 58) {
                C4KA c4ka9 = this.A00;
                AbstractC36939Hfp.A00(this.A02);
                try {
                    cCharAt = ((String) obj).charAt(5);
                } catch (Exception unused2) {
                }
                C28u c28u2 = cCharAt != 'e' ? cCharAt != 'i' ? cCharAt != 'r' ? cCharAt == 's' ? C28u.FLEX_START : C28u.STRETCH : C28u.CENTER : C28u.BASELINE : C28u.FLEX_END;
                c4ka9.A2R(c28u2);
                return false;
            }
            switch (i) {
                case 61:
                    C4KA c4ka10 = this.A00;
                    AbstractC36939Hfp.A00(this.A02);
                    try {
                        length2 = ((String) obj).length();
                    } catch (Exception unused3) {
                    }
                    EnumC25949CKv enumC25949CKv = length2 != 4 ? length2 == 12 ? EnumC25949CKv.WRAP_REVERSE : EnumC25949CKv.NO_WRAP : EnumC25949CKv.WRAP;
                    c4ka10.A2T(enumC25949CKv);
                    return false;
                case 62:
                    C4KA c4ka11 = this.A00;
                    try {
                        cCharAt2 = ((String) obj).charAt(r9.length() - 4);
                    } catch (Exception unused4) {
                    }
                    EnumC49622Gn enumC49622Gn = cCharAt2 != '-' ? cCharAt2 != 'e' ? cCharAt2 != 'w' ? cCharAt2 != 'n' ? cCharAt2 == 'o' ? EnumC49622Gn.SPACE_AROUND : EnumC49622Gn.FLEX_START : EnumC49622Gn.CENTER : EnumC49622Gn.SPACE_BETWEEN : EnumC49622Gn.SPACE_EVENLY : EnumC49622Gn.FLEX_END;
                    c4ka11.A2S(enumC49622Gn);
                    return false;
                case StringTreeSet.PAYLOAD_MASK /* 63 */:
                    this.A00.A1o(AbstractC40448JEr.A00((String) obj));
                    return false;
                default:
                    switch (i) {
                        case 65:
                            c4ka4 = this.A00;
                            anonymousClass2774 = AnonymousClass277.BOTTOM;
                            c4ka4.A22(anonymousClass2774, AbstractC36438HSt.A0M(obj));
                            break;
                        case 66:
                            c4ka3 = this.A00;
                            anonymousClass2773 = AnonymousClass277.BOTTOM;
                            c4ka3.A1w(anonymousClass2773, C18N.A00(obj));
                            break;
                        case 67:
                            this.A00.A18(AbstractC36438HSt.A0M(obj));
                            break;
                        case 68:
                            this.A00.A00.A0J().A05(C18N.A00(obj));
                            break;
                        case 69:
                            this.A00.A0Y(C18N.A00(obj));
                            break;
                        case 70:
                            this.A00.A0Z(C18N.A00(obj));
                            break;
                        case 71:
                            this.A00.A19(AbstractC36438HSt.A0M(obj));
                            break;
                        case 72:
                            this.A00.A0b(C18N.A00(obj));
                            break;
                        case 73:
                            c4ka4 = this.A00;
                            anonymousClass2774 = AnonymousClass277.START;
                            c4ka4.A22(anonymousClass2774, AbstractC36438HSt.A0M(obj));
                            break;
                        case 74:
                            c4ka3 = this.A00;
                            anonymousClass2773 = AnonymousClass277.START;
                            c4ka3.A1w(anonymousClass2773, C18N.A00(obj));
                            break;
                        case 75:
                            c4ka2 = this.A00;
                            anonymousClass2772 = AnonymousClass277.BOTTOM;
                            c4ka2.A1y(anonymousClass2772, AbstractC36438HSt.A0M(obj));
                            break;
                        case 76:
                            Boolean boolA00 = HXV.A00(obj);
                            if (boolA00 != null && boolA00.booleanValue()) {
                                c4ka5 = this.A00;
                                anonymousClass2775 = AnonymousClass277.BOTTOM;
                                c4ka5.A1q(anonymousClass2775);
                                break;
                            }
                            break;
                        case 77:
                            c4ka = this.A00;
                            anonymousClass277 = AnonymousClass277.BOTTOM;
                            c4ka.A00.A0J().A0Y(anonymousClass277, C18N.A00(obj));
                            break;
                        case 78:
                            c4ka2 = this.A00;
                            anonymousClass2772 = AnonymousClass277.START;
                            c4ka2.A1y(anonymousClass2772, AbstractC36438HSt.A0M(obj));
                            break;
                        case 79:
                            Boolean boolA002 = HXV.A00(obj);
                            if (boolA002 != null && boolA002.booleanValue()) {
                                c4ka5 = this.A00;
                                anonymousClass2775 = AnonymousClass277.START;
                                c4ka5.A1q(anonymousClass2775);
                                break;
                            }
                            break;
                        case 80:
                            c4ka = this.A00;
                            anonymousClass277 = AnonymousClass277.START;
                            c4ka.A00.A0J().A0Y(anonymousClass277, C18N.A00(obj));
                            break;
                        case 81:
                            c4ka2 = this.A00;
                            anonymousClass2772 = AnonymousClass277.END;
                            c4ka2.A1y(anonymousClass2772, AbstractC36438HSt.A0M(obj));
                            break;
                        case 82:
                            Boolean boolA003 = HXV.A00(obj);
                            if (boolA003 != null && boolA003.booleanValue()) {
                                c4ka5 = this.A00;
                                anonymousClass2775 = AnonymousClass277.END;
                                c4ka5.A1q(anonymousClass2775);
                                break;
                            }
                            break;
                        case 83:
                            c4ka = this.A00;
                            anonymousClass277 = AnonymousClass277.END;
                            c4ka.A00.A0J().A0Y(anonymousClass277, C18N.A00(obj));
                            break;
                        case 84:
                            c4ka2 = this.A00;
                            anonymousClass2772 = AnonymousClass277.TOP;
                            c4ka2.A1y(anonymousClass2772, AbstractC36438HSt.A0M(obj));
                            break;
                        case 85:
                            Boolean boolA004 = HXV.A00(obj);
                            if (boolA004 != null && boolA004.booleanValue()) {
                                c4ka5 = this.A00;
                                anonymousClass2775 = AnonymousClass277.TOP;
                                c4ka5.A1q(anonymousClass2775);
                                break;
                            }
                            break;
                        case 86:
                            c4ka = this.A00;
                            anonymousClass277 = AnonymousClass277.TOP;
                            c4ka.A00.A0J().A0Y(anonymousClass277, C18N.A00(obj));
                            break;
                        case 87:
                            this.A00.A1C(AbstractC36438HSt.A0M(obj));
                            break;
                        case 88:
                            this.A00.A0d(C18N.A00(obj));
                            break;
                        case 89:
                            this.A00.A1D(AbstractC36438HSt.A0M(obj));
                            break;
                        case Kaleidoscope.DANGEROUS_THREAT_SCORE /* 90 */:
                            this.A00.A0f(C18N.A00(obj));
                            break;
                        case 91:
                            this.A00.A1F(AbstractC36438HSt.A0M(obj));
                            break;
                        default:
                            switch (i) {
                                case 93:
                                    this.A00.A00.A0J().A0B(C18N.A00(obj));
                                    break;
                                case 94:
                                    this.A00.A1H(AbstractC36438HSt.A0M(obj));
                                    break;
                                case 95:
                                    this.A00.A0i(C18N.A00(obj));
                                    break;
                                case 96:
                                    c4ka7 = this.A00;
                                    anonymousClass2777 = AnonymousClass277.BOTTOM;
                                    c4ka7.A20(anonymousClass2777, AbstractC36438HSt.A0M(obj));
                                    break;
                                case 97:
                                    c4ka6 = this.A00;
                                    anonymousClass2776 = AnonymousClass277.BOTTOM;
                                    c4ka6.A1u(anonymousClass2776, C18N.A00(obj));
                                    break;
                                case 98:
                                    c4ka7 = this.A00;
                                    anonymousClass2777 = AnonymousClass277.START;
                                    c4ka7.A20(anonymousClass2777, AbstractC36438HSt.A0M(obj));
                                    break;
                                case 99:
                                    c4ka6 = this.A00;
                                    anonymousClass2776 = AnonymousClass277.START;
                                    c4ka6.A1u(anonymousClass2776, C18N.A00(obj));
                                    break;
                                case 100:
                                    c4ka7 = this.A00;
                                    anonymousClass2777 = AnonymousClass277.END;
                                    c4ka7.A20(anonymousClass2777, AbstractC36438HSt.A0M(obj));
                                    break;
                                case 101:
                                    c4ka6 = this.A00;
                                    anonymousClass2776 = AnonymousClass277.END;
                                    c4ka6.A1u(anonymousClass2776, C18N.A00(obj));
                                    break;
                                case 102:
                                    c4ka7 = this.A00;
                                    anonymousClass2777 = AnonymousClass277.TOP;
                                    c4ka7.A20(anonymousClass2777, AbstractC36438HSt.A0M(obj));
                                    break;
                                case 103:
                                    c4ka6 = this.A00;
                                    anonymousClass2776 = AnonymousClass277.TOP;
                                    c4ka6.A1u(anonymousClass2776, C18N.A00(obj));
                                    break;
                                case EncryptedBlob.ENCRYPTED_DEK_LENGTH_VERSION1 /* 104 */:
                                    C4KA c4ka12 = this.A00;
                                    AbstractC36939Hfp.A00(this.A02);
                                    C2GD c2gd = ((String) obj).charAt(0) == 'a' ? C2GD.ABSOLUTE : C2GD.RELATIVE;
                                    c4ka12.A25(c2gd);
                                    break;
                                case 105:
                                    c4ka4 = this.A00;
                                    anonymousClass2774 = AnonymousClass277.END;
                                    c4ka4.A22(anonymousClass2774, AbstractC36438HSt.A0M(obj));
                                    break;
                                case 106:
                                    c4ka3 = this.A00;
                                    anonymousClass2773 = AnonymousClass277.END;
                                    c4ka3.A1w(anonymousClass2773, C18N.A00(obj));
                                    break;
                                case 107:
                                    c4ka4 = this.A00;
                                    anonymousClass2774 = AnonymousClass277.TOP;
                                    c4ka4.A22(anonymousClass2774, AbstractC36438HSt.A0M(obj));
                                    break;
                                case MinidumpReader.MODULE_FULL_SIZE /* 108 */:
                                    c4ka3 = this.A00;
                                    anonymousClass2773 = AnonymousClass277.TOP;
                                    c4ka3.A1w(anonymousClass2773, C18N.A00(obj));
                                    break;
                                case 109:
                                    this.A00.A1J(AbstractC36438HSt.A0M(obj));
                                    break;
                                case 110:
                                    this.A00.A0q(C18N.A00(obj));
                                    break;
                            }
                    }
            }
        } else {
            ArrayList arrayListA0v = AnonymousClass001.A0v((Collection) obj);
            C118825ig c118825ig = this.A02;
            AbstractC36939Hfp.A00(c118825ig);
            C41681s6 c41681s6 = this.A01;
            C4KA c4ka13 = this.A00;
            Collections.sort(arrayListA0v, AbstractC41180JdU.A00);
            for (int i2 = 0; i2 < arrayListA0v.size(); i2++) {
                c4ka13.A2P(C36597Ha8.A01(c41681s6, (L02) arrayListA0v.get(i2), c118825ig));
            }
        }
        return false;
    }
}
