package p000X;

import android.graphics.Bitmap;
import android.graphics.Rect;
import android.net.Uri;
import android.view.View;
import com.google.common.collect.ImmutableList;
import dalvik.annotation.optimization.NeverInline;
import java.io.File;
import java.util.LinkedHashSet;
import java.util.List;
import kotlin.jvm.functions.Function1;

/* loaded from: classes6.dex */
public final class BTP extends C0JW {

    /* renamed from: $t */
    public final int f1118$t;
    public Object A00;
    public Object A01;
    public String A02;

    public static BTP A00() {
        return new BTP(DKD.A00, (List) null, 6);
    }

    public static C07290Ad A01(C4D0 c4d0, InterfaceC17500kW interfaceC17500kW) {
        return AbstractC07350Aj.A02(new BTP(DKE.A00, (List) null, 6), c4d0, interfaceC17500kW, C07320Ag.A01);
    }

    public static boolean A02(int i, Object obj) {
        return (obj instanceof BTP) && ((BTP) obj).f1118$t == i;
    }

    /* JADX WARN: Removed duplicated region for block: B:186:0x0044  */
    /* JADX WARN: Removed duplicated region for block: B:195:0x0066  */
    /* JADX WARN: Removed duplicated region for block: B:214:0x00a9  */
    /* JADX WARN: Removed duplicated region for block: B:260:0x0146  */
    /* JADX WARN: Removed duplicated region for block: B:282:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:284:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:288:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:296:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:304:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:306:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:308:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:309:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:323:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:327:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean equals(Object obj) {
        BTP btp;
        int i;
        BTP btp2;
        BTP btp3;
        int i2;
        Object obj2;
        Object obj3;
        int i3;
        Object obj4;
        Object obj5;
        int i4;
        Object obj6;
        Object obj7;
        switch (this.f1118$t) {
            case 0:
                if (this == obj) {
                    return true;
                }
                if (!A02(0, obj)) {
                    return false;
                }
                btp = (BTP) obj;
                if (this.A01 != btp.A01) {
                    return false;
                }
                obj4 = this.A00;
                obj5 = btp.A00;
                if (obj4 != obj5) {
                    return false;
                }
                obj6 = this.A02;
                obj7 = btp.A02;
                return C24750yX.areEqual(obj6, obj7);
            case 1:
                if (this == obj) {
                    return true;
                }
                i = 1;
                if (!A02(i, obj)) {
                    return false;
                }
                btp = (BTP) obj;
                if (!C24750yX.areEqual(this.A01, btp.A01)) {
                    return false;
                }
                obj4 = this.A00;
                obj5 = btp.A00;
                if (obj4 != obj5) {
                }
                obj6 = this.A02;
                obj7 = btp.A02;
                if (C24750yX.areEqual(obj6, obj7)) {
                }
                break;
            case 2:
                if (this == obj) {
                    return true;
                }
                if (!A02(2, obj)) {
                    return false;
                }
                btp2 = (BTP) obj;
                if (this.A01 != btp2.A01) {
                    return false;
                }
                obj2 = this.A02;
                obj3 = btp2.A02;
                if (!C24750yX.areEqual(obj2, obj3)) {
                    return false;
                }
                obj6 = this.A00;
                obj7 = btp2.A00;
                if (C24750yX.areEqual(obj6, obj7)) {
                }
                break;
            case 3:
                if (this == obj) {
                    return true;
                }
                if (!A02(3, obj)) {
                    return false;
                }
                btp3 = (BTP) obj;
                if (!C24750yX.areEqual(this.A02, btp3.A02) || this.A01 != btp3.A01) {
                    return false;
                }
                return this.A00 != btp3.A00;
            case 4:
                if (this == obj) {
                    return true;
                }
                if (!A02(4, obj)) {
                    return false;
                }
                btp3 = (BTP) obj;
                if (!C24750yX.areEqual(this.A01, btp3.A01) || !C24750yX.areEqual(this.A02, btp3.A02)) {
                    return false;
                }
                if (this.A00 != btp3.A00) {
                }
                break;
            case 5:
                if (this == obj) {
                    return true;
                }
                if (!A02(5, obj)) {
                    return false;
                }
                btp = (BTP) obj;
                if (!C24750yX.areEqual(this.A01, btp.A01) || !C24750yX.areEqual(this.A00, btp.A00)) {
                    return false;
                }
                obj6 = this.A02;
                obj7 = btp.A02;
                if (C24750yX.areEqual(obj6, obj7)) {
                }
                break;
            case 6:
                if (this == obj) {
                    return true;
                }
                i = 6;
                if (!A02(i, obj)) {
                }
                break;
            case 7:
                if (this == obj) {
                    return true;
                }
                i2 = 7;
                if (!A02(i2, obj)) {
                    return false;
                }
                btp2 = (BTP) obj;
                if (!C24750yX.areEqual(this.A01, btp2.A01)) {
                    return false;
                }
                obj2 = this.A02;
                obj3 = btp2.A02;
                if (!C24750yX.areEqual(obj2, obj3)) {
                }
                obj6 = this.A00;
                obj7 = btp2.A00;
                if (C24750yX.areEqual(obj6, obj7)) {
                }
                break;
            case 8:
                if (this == obj) {
                    return true;
                }
                if (!A02(8, obj)) {
                    return false;
                }
                btp2 = (BTP) obj;
                if (!C24750yX.areEqual(this.A02, btp2.A02)) {
                    return false;
                }
                obj2 = this.A01;
                obj3 = btp2.A01;
                if (!C24750yX.areEqual(obj2, obj3)) {
                }
                obj6 = this.A00;
                obj7 = btp2.A00;
                if (C24750yX.areEqual(obj6, obj7)) {
                }
                break;
            case 9:
                if (this == obj) {
                    return true;
                }
                i2 = 9;
                if (!A02(i2, obj)) {
                }
                break;
            case 10:
                if (this == obj) {
                    return true;
                }
                i2 = 10;
                if (!A02(i2, obj)) {
                }
                break;
            case 11:
                if (this == obj) {
                    return true;
                }
                i3 = 11;
                if (A02(i3, obj)) {
                    return false;
                }
                btp2 = (BTP) obj;
                if (!C24750yX.areEqual(this.A02, btp2.A02) || this.A01 != btp2.A01) {
                    return false;
                }
                obj6 = this.A00;
                obj7 = btp2.A00;
                if (C24750yX.areEqual(obj6, obj7)) {
                }
                break;
            case 12:
                if (this == obj) {
                    return true;
                }
                i = 12;
                if (!A02(i, obj)) {
                }
                break;
            case 13:
                if (this == obj) {
                    return true;
                }
                i4 = 13;
                if (A02(i4, obj)) {
                    return false;
                }
                btp = (BTP) obj;
                if (!C24750yX.areEqual(this.A00, btp.A00)) {
                    return false;
                }
                obj4 = this.A01;
                obj5 = btp.A01;
                if (obj4 != obj5) {
                }
                obj6 = this.A02;
                obj7 = btp.A02;
                if (C24750yX.areEqual(obj6, obj7)) {
                }
                break;
            case 14:
                if (this == obj) {
                    return true;
                }
                if (!A02(14, obj)) {
                    return false;
                }
                BTP btp4 = (BTP) obj;
                if (!C24750yX.areEqual(this.A02, btp4.A02) || !C24750yX.areEqual(this.A00, btp4.A00)) {
                    return false;
                }
                obj6 = this.A01;
                obj7 = btp4.A01;
                if (C24750yX.areEqual(obj6, obj7)) {
                }
                break;
            case 15:
            default:
                return super.equals(obj);
            case 16:
                if (this == obj) {
                    return true;
                }
                i3 = 16;
                if (A02(i3, obj)) {
                }
                break;
            case 17:
                if (this == obj) {
                    return true;
                }
                i4 = 17;
                if (A02(i4, obj)) {
                }
                break;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:76:0x00a9 A[PHI: r3
      0x00a9: PHI (r3v9 int) = (r3v5 int), (r3v10 int) binds: [B:75:0x00a7, B:69:0x0068] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public int hashCode() {
        int iA00;
        int iA002;
        int iA03;
        int iA003;
        int iA032;
        Object obj;
        int iA06;
        String strA00;
        int iA04;
        int iA062;
        String str;
        switch (this.f1118$t) {
            case 0:
                iA06 = C18N.A06(this.A01);
                Integer num = (Integer) this.A00;
                iA04 = C18Q.A03(num, AbstractC47041MbL.A00(num));
                iA032 = (iA06 + iA04) * 31;
                str = this.A02;
                return iA032 + iA062;
            case 1:
                iA06 = C18N.A06(this.A01);
                iA04 = this.A00.hashCode();
                iA032 = (iA06 + iA04) * 31;
                str = this.A02;
                return iA032 + iA062;
            case 2:
                iA03 = C18N.A06(this.A01);
                iA003 = this.A02.hashCode();
                iA032 = (iA03 + iA003) * 31;
                obj = this.A00;
                iA062 = obj.hashCode();
                return iA032 + iA062;
            case 3:
                iA032 = AnonymousClass002.A03(this.A01, AbstractC93734aB.A03(this.A02));
                obj = this.A00;
                iA062 = obj.hashCode();
                return iA032 + iA062;
            case 4:
                iA03 = AnonymousClass001.A00(this.A01) * 31;
                iA003 = AbstractC93734aB.A04(this.A02);
                iA032 = (iA03 + iA003) * 31;
                obj = this.A00;
                iA062 = obj.hashCode();
                return iA032 + iA062;
            case 5:
                iA032 = AnonymousClass002.A03(this.A00, C18N.A06(this.A01));
                str = this.A02;
                iA062 = str == null ? 0 : str.hashCode();
                return iA032 + iA062;
            case 6:
            case 12:
                iA00 = C18N.A06(this.A01);
                iA002 = AnonymousClass001.A00(this.A00);
                iA062 = (iA00 + iA002) * 31;
                iA032 = AbstractC93734aB.A04(this.A02);
                return iA032 + iA062;
            case 7:
                iA032 = AnonymousClass001.A04(this.A02, C18N.A06(this.A01));
                obj = this.A00;
                iA062 = obj.hashCode();
                return iA032 + iA062;
            case 8:
                iA032 = AnonymousClass002.A03(this.A01, AbstractC93734aB.A03(this.A02));
                obj = this.A00;
                iA062 = obj.hashCode();
                return iA032 + iA062;
            case 9:
                iA032 = AnonymousClass001.A04(this.A02, C18N.A06(this.A01));
                obj = this.A00;
                if (obj != null) {
                    iA062 = obj.hashCode();
                }
                return iA032 + iA062;
            case 10:
                iA062 = (C18N.A06(this.A01) + C18P.A05(this.A02)) * 31;
                iA032 = AbstractC93734aB.A02(this.A00);
                return iA032 + iA062;
            case 11:
                iA03 = AbstractC93734aB.A03(this.A02);
                int iA01 = AnonymousClass001.A01(this.A01);
                iA003 = AbstractC22353AkE.A04(1 != iA01 ? "Primary" : "Secondary", iA01);
                iA032 = (iA03 + iA003) * 31;
                obj = this.A00;
                iA062 = obj.hashCode();
                return iA032 + iA062;
            case 13:
                iA06 = C18N.A06(this.A00);
                int iA012 = AnonymousClass001.A01(this.A01);
                switch (iA012) {
                    case 1:
                        strA00 = AbstractC36434HSp.A00(250);
                        break;
                    case 2:
                        strA00 = "INVALID_FILE";
                        break;
                    case 3:
                        strA00 = "FILE_NOT_FOUND";
                        break;
                    case 4:
                        strA00 = "FILE_NOT_READABLE";
                        break;
                    case 5:
                        strA00 = "INVALID_MEDIA_INPUT_URL";
                        break;
                    case 6:
                        strA00 = "DUPLICATE_TRACK_NAME";
                        break;
                    case 7:
                        strA00 = "EMPTY_TYPE_TO_TRACK_MAP";
                        break;
                    case 8:
                        strA00 = "NO_TRACK_OR_SEGMENTS_AVAILABLE_FOR_TYPE";
                        break;
                    case 9:
                        strA00 = "NO_MEDIA_METADATA_AVAILABLE_FOR_TRACK";
                        break;
                    case 10:
                        strA00 = "NULL_MULTI_IMAGE_MEDIA_METADATA_EXTRACTOR";
                        break;
                    case 11:
                        strA00 = "NULL_IMAGE_MEDIA_METADATA_EXTRACTOR";
                        break;
                    case 12:
                        strA00 = "NULL_NON_IMAGE_MEDIA_METADATA_EXTRACTOR";
                        break;
                    case 13:
                        strA00 = "METADATA_EXTRACTOR_GENERIC_ERROR";
                        break;
                    case 14:
                        strA00 = "SEGMENT_NULL_FILE_OR_URL";
                        break;
                    case 15:
                        strA00 = "TRACK_DURATION_GENERIC_ERROR";
                        break;
                    case 16:
                        strA00 = "AGGREGATE_FILE_SIZE_GENERIC_ERROR";
                        break;
                    case 17:
                        strA00 = "VALIDATION_TIMEOUT";
                        break;
                    default:
                        strA00 = "DEBUG_FAILURE";
                        break;
                }
                iA04 = AbstractC22353AkE.A04(strA00, iA012);
                iA032 = (iA06 + iA04) * 31;
                str = this.A02;
                return iA032 + iA062;
            case 14:
                iA032 = AnonymousClass002.A03(this.A00, AbstractC93734aB.A03(this.A02));
                obj = this.A01;
                iA062 = obj.hashCode();
                return iA032 + iA062;
            case 15:
            default:
                return super.hashCode();
            case 16:
                iA03 = AbstractC93734aB.A03(this.A02);
                iA003 = AbstractC26610CgZ.A00((Integer) this.A01);
                iA032 = (iA03 + iA003) * 31;
                obj = this.A00;
                iA062 = obj.hashCode();
                return iA032 + iA062;
            case 17:
                iA00 = AnonymousClass001.A00(this.A00) * 31;
                iA002 = AbstractC26610CgZ.A00((Integer) this.A01);
                iA062 = (iA00 + iA002) * 31;
                iA032 = AbstractC93734aB.A04(this.A02);
                return iA032 + iA062;
        }
    }

    public String toString() {
        StringBuilder sbA0k;
        String str;
        String str2;
        switch (this.f1118$t) {
            case 8:
                sbA0k = AnonymousClass001.A0k();
                sbA0k.append("FileData(mimeType=");
                sbA0k.append(this.A02);
                sbA0k.append(", uri=");
                sbA0k.append(this.A01);
                str2 = ", file=";
                sbA0k.append(str2);
                sbA0k.append(this.A00);
                sbA0k.append(')');
                return sbA0k.toString();
            case 9:
                sbA0k = AnonymousClass001.A0k();
                sbA0k.append("SectionModel(items=");
                sbA0k.append(this.A01);
                sbA0k.append(", header=");
                sbA0k.append(this.A02);
                str2 = ", ctaConfig=";
                sbA0k.append(str2);
                sbA0k.append(this.A00);
                sbA0k.append(')');
                return sbA0k.toString();
            case 10:
                sbA0k = AnonymousClass001.A0k();
                sbA0k.append("InAppPurchasePrefetchQuoteInputResult(transactionHistoryResult=");
                sbA0k.append(this.A01);
                sbA0k.append(", sku=");
                sbA0k.append(this.A02);
                str2 = ", dcpProductDetails=";
                sbA0k.append(str2);
                sbA0k.append(this.A00);
                sbA0k.append(')');
                return sbA0k.toString();
            case 18:
                sbA0k = AnonymousClass001.A0k();
                sbA0k.append(this.A02);
                sbA0k.append(" - ");
                switch (AnonymousClass001.A01(this.A01)) {
                    case 1:
                        str = "CONNECTING";
                        break;
                    case 2:
                        str = "READY";
                        break;
                    case 3:
                        str = "MAIN";
                        break;
                    default:
                        str = "DISCONNECTED";
                        break;
                }
                sbA0k.append(str);
                sbA0k.append("\n    Result Code: ");
                BT8 bt8 = (BT8) this.A00;
                sbA0k.append(bt8.A00);
                sbA0k.append("\n    Reason: ");
                sbA0k.append(bt8.A02);
                return sbA0k.toString();
            case 19:
                sbA0k = AnonymousClass001.A0k();
                sbA0k.append(this.A02);
                sbA0k.append(" - ");
                sbA0k.append(this.A01);
                sbA0k.append("\n    Result Code: ");
                BT8 bt82 = (BT8) this.A00;
                sbA0k.append(bt82.A00);
                sbA0k.append("\n    Reason: ");
                sbA0k.append(bt82.A02);
                return sbA0k.toString();
            default:
                return super.toString();
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public BTP(EnumC46581MGk enumC46581MGk, Integer num) {
        this(enumC46581MGk, num, C18P.A0i());
        this.f1118$t = 0;
        C18P.A1I(enumC46581MGk, num);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public BTP(E6D e6d, List list, int i) {
        this((i & 1) != 0 ? DKE.A00 : e6d, (String) null, (i & 2) != 0 ? C17700kr.A00 : list);
        this.f1118$t = 5;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public BTP(String str, List list, int i) {
        this((BTR) null, (i & 2) != 0 ? "" : str, list);
        this.f1118$t = 9;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public BTP(int i) {
        this((BTR) null, "", C17700kr.A00);
        this.f1118$t = i;
        if (5 - i != 0) {
            this.f1118$t = 9;
        } else {
            this.f1118$t = 5;
            this(DKE.A00, (String) null, C17700kr.A00);
        }
    }

    public BTP(String str) {
        this.f1118$t = 14;
        LinkedHashSet linkedHashSetA1B = AbstractC165607oQ.A1B();
        LinkedHashSet linkedHashSetA1B2 = AbstractC165607oQ.A1B();
        this.f1118$t = 14;
        this.A02 = str;
        this.A00 = linkedHashSetA1B;
        this.A01 = linkedHashSetA1B2;
    }

    public BTP(EnumC198429Yx enumC198429Yx, Long l) {
        this.f1118$t = 4;
        this.f1118$t = 4;
        this.A01 = l;
        this.A02 = null;
        this.A00 = enumC198429Yx;
    }

    public BTP(Uri uri, File file) {
        this.f1118$t = 8;
        this.A02 = "image/*";
        this.A01 = uri;
        this.A00 = file;
    }

    public BTP(BTR btr, String str, List list) {
        this.f1118$t = 9;
        C18P.A1I(list, str);
        this.A01 = list;
        this.A02 = str;
        this.A00 = btr;
    }

    public BTP(BTL btl, Integer num, String str) {
        this.f1118$t = 16;
        C24750yX.A0G(num, 2);
        this.A02 = str;
        this.A01 = num;
        this.A00 = btl;
    }

    public BTP(AbstractC32583FQh abstractC32583FQh, Integer num, String str) {
        this.f1118$t = 17;
        C24750yX.A0G(num, 2);
        this.A00 = abstractC32583FQh;
        this.A01 = num;
        this.A02 = str;
    }

    public BTP(Integer num, String str, Function1 function1) {
        this.f1118$t = 11;
        C24750yX.A0G(num, 2);
        this.A02 = str;
        this.A01 = num;
        this.A00 = function1;
    }

    public BTP(BTR btr, BRZ brz, String str) {
        this.f1118$t = 7;
        C24750yX.A0G(str, 2);
        this.A01 = btr;
        this.A02 = str;
        this.A00 = brz;
    }

    public BTP(OYk oYk, C155817Qt c155817Qt, String str) {
        this.f1118$t = 10;
        C24750yX.A0G(c155817Qt, 1);
        this.A01 = c155817Qt;
        this.A02 = str;
        this.A00 = oYk;
    }

    public BTP(Rect rect, EnumC46594MHc enumC46594MHc, String str) {
        this.f1118$t = 1;
        C24750yX.A0G(str, 3);
        this.A01 = rect;
        this.A00 = enumC46594MHc;
        this.A02 = str;
    }

    public BTP(View.OnClickListener onClickListener, EnumC34141dR enumC34141dR, String str) {
        this.f1118$t = 2;
        C24750yX.A0G(onClickListener, 3);
        this.A01 = enumC34141dR;
        this.A02 = str;
        this.A00 = onClickListener;
    }

    @NeverInline
    public BTP(E6D e6d, String str, List list) {
        this.f1118$t = 5;
        C18P.A1I(e6d, list);
        this.A01 = e6d;
        this.A00 = list;
        this.A02 = str;
    }

    public BTP(EnumC46581MGk enumC46581MGk, Integer num, String str) {
        this.f1118$t = 0;
        C18P.A1J(enumC46581MGk, str);
        this.A01 = enumC46581MGk;
        this.A00 = num;
        this.A02 = str;
    }

    public BTP(EnumC52235Pgy enumC52235Pgy, ImmutableList immutableList, String str, int i) {
        this.f1118$t = i;
        C24750yX.A0G(immutableList, 1);
        this.A01 = immutableList;
        this.A00 = enumC52235Pgy;
        this.A02 = str;
    }

    public BTP(EnumC46659MKl enumC46659MKl, EEG eeg, String str) {
        this.f1118$t = 3;
        this.A02 = str;
        this.A01 = enumC46659MKl;
        this.A00 = eeg;
    }

    public BTP(BT8 bt8, EnumC39827IvY enumC39827IvY, String str) {
        this.f1118$t = 19;
        this.A02 = str;
        this.A01 = enumC39827IvY;
        this.A00 = bt8;
    }

    public BTP(BT8 bt8, Integer num, String str) {
        this.f1118$t = 18;
        this.A02 = str;
        this.A01 = num;
        this.A00 = bt8;
    }

    public BTP(Bitmap bitmap, C2D2 c2d2, String str) {
        this.f1118$t = 15;
        this.A00 = bitmap;
        this.A02 = str;
        this.A01 = c2d2;
    }
}
