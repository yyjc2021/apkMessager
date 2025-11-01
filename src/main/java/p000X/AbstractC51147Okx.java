package p000X;

import com.facebook.proxygen.TraceFieldType;
import com.google.common.collect.ImmutableList;
import java.util.ArrayList;

/* renamed from: X.Okx, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public abstract class AbstractC51147Okx implements InterfaceC164057lV {
    public final String A00;

    public AbstractC51147Okx(String str) {
        this.A00 = str;
    }

    @Override // p000X.InterfaceC164057lV
    public /* synthetic */ byte[] BP2() {
        return null;
    }

    @Override // p000X.InterfaceC164057lV
    public /* synthetic */ C132756Mc BP3() {
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:105:0x01c5  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00e2 A[Catch: NumberFormatException | StringIndexOutOfBoundsException -> 0x0015, TRY_ENTER, TRY_LEAVE, TryCatch #0 {NumberFormatException | StringIndexOutOfBoundsException -> 0x0015, blocks: (B:54:0x00e2, B:69:0x0126, B:71:0x012d, B:72:0x0133, B:87:0x0169), top: B:111:0x0012 }] */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00f8  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0109  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x011a  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x0147  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x0158  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x0169 A[Catch: NumberFormatException | StringIndexOutOfBoundsException -> 0x0015, TRY_ENTER, TRY_LEAVE, TryCatch #0 {NumberFormatException | StringIndexOutOfBoundsException -> 0x0015, blocks: (B:54:0x00e2, B:69:0x0126, B:71:0x012d, B:72:0x0133, B:87:0x0169), top: B:111:0x0012 }] */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0194  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x01a5  */
    @Override // p000X.InterfaceC164057lV
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* synthetic */ void Chk(C132536Lg c132536Lg) throws NumberFormatException {
        String str;
        String str2;
        String str3;
        String str4;
        String str5;
        String str6;
        String str7;
        String str8;
        String str9;
        String str10;
        CharSequence charSequenceA0w;
        if (!(this instanceof C51148Oky)) {
            if (this instanceof C51480Ou1) {
                C51480Ou1 c51480Ou1 = (C51480Ou1) this;
                c132536Lg.A01(c51480Ou1.A03, c51480Ou1.A00);
                return;
            }
            return;
        }
        C51148Oky c51148Oky = (C51148Oky) this;
        String str11 = ((AbstractC51147Okx) c51148Oky).A00;
        try {
            switch (str11.hashCode()) {
                case 82815:
                    str2 = "TAL";
                    if (!str11.equals(str2)) {
                        c132536Lg.A06 = AbstractC50863Ofy.A0d(c51148Oky.A00, 0);
                        break;
                    }
                    break;
                case 82878:
                    str3 = "TCM";
                    if (!str11.equals(str3)) {
                        c132536Lg.A09 = AbstractC50863Ofy.A0d(c51148Oky.A00, 0);
                        break;
                    }
                    break;
                case 82897:
                    str4 = "TDA";
                    if (!str11.equals(str4)) {
                        String strA0w = C18N.A0w(c51148Oky.A00, 0);
                        int i = Integer.parseInt(strA0w.substring(2, 4));
                        int i2 = Integer.parseInt(strA0w.substring(0, 2));
                        c132536Lg.A0N = Integer.valueOf(i);
                        c132536Lg.A0M = Integer.valueOf(i2);
                        break;
                    }
                    break;
                case 83253:
                    str5 = "TP1";
                    if (!str11.equals(str5)) {
                        c132536Lg.A07 = AbstractC50863Ofy.A0d(c51148Oky.A00, 0);
                        break;
                    }
                    break;
                case 83254:
                    str6 = "TP2";
                    if (!str11.equals(str6)) {
                        c132536Lg.A05 = AbstractC50863Ofy.A0d(c51148Oky.A00, 0);
                        break;
                    }
                    break;
                case 83255:
                    str = "TP3";
                    if (!str11.equals(str)) {
                        c132536Lg.A0A = AbstractC50863Ofy.A0d(c51148Oky.A00, 0);
                        break;
                    }
                    break;
                case 83341:
                    str7 = "TRK";
                    if (!str11.equals(str7)) {
                        String[] strArrA1b = AbstractC50863Ofy.A1b(C18N.A0w(c51148Oky.A00, 0), "/");
                        int iA01 = AbstractC93734aB.A01(0, strArrA1b);
                        Integer numA0n = strArrA1b.length > 1 ? ECG.A0n(strArrA1b[1]) : null;
                        c132536Lg.A0U = Integer.valueOf(iA01);
                        c132536Lg.A0T = numA0n;
                        break;
                    }
                    break;
                case 83378:
                    str8 = "TT2";
                    if (!str11.equals(str8)) {
                        c132536Lg.A0G = AbstractC50863Ofy.A0d(c51148Oky.A00, 0);
                        break;
                    }
                    break;
                case 83536:
                    str9 = TraceFieldType.TXT;
                    if (!str11.equals(str9)) {
                        c132536Lg.A0H = AbstractC50863Ofy.A0d(c51148Oky.A00, 0);
                        break;
                    }
                    break;
                case 83552:
                    str10 = "TYE";
                    if (!str11.equals(str10)) {
                        c132536Lg.A0O = ECG.A0n(C18N.A0w(c51148Oky.A00, 0));
                        break;
                    }
                    break;
                case 2567331:
                    str2 = "TALB";
                    if (!str11.equals(str2)) {
                    }
                    break;
                case 2569357:
                    str3 = "TCOM";
                    if (!str11.equals(str3)) {
                    }
                    break;
                case 2569358:
                    if (str11.equals("TCON")) {
                        ImmutableList immutableList = c51148Oky.A00;
                        Integer numA03 = C1TD.A03(C18N.A0w(immutableList, 0));
                        if (numA03 == null) {
                            charSequenceA0w = AbstractC50863Ofy.A0d(immutableList, 0);
                        } else {
                            int iIntValue = numA03.intValue();
                            ImmutableList immutableList2 = AbstractC57779Sv1.A00;
                            if (iIntValue >= 0) {
                                ImmutableList immutableList3 = AbstractC57779Sv1.A00;
                                if (iIntValue >= immutableList2.size() || (charSequenceA0w = C18N.A0w(immutableList3, iIntValue)) == null) {
                                }
                            }
                        }
                        c132536Lg.A0D = charSequenceA0w;
                        break;
                    }
                    break;
                case 2569891:
                    str4 = "TDAT";
                    if (!str11.equals(str4)) {
                    }
                    break;
                case 2570401:
                    if (str11.equals("TDRC")) {
                        ArrayList arrayListA00 = C51148Oky.A00(C18N.A0w(c51148Oky.A00, 0));
                        int size = arrayListA00.size();
                        if (size != 1) {
                            if (size != 2) {
                                if (size == 3) {
                                    c132536Lg.A0M = (Integer) arrayListA00.get(2);
                                }
                            }
                            c132536Lg.A0N = (Integer) arrayListA00.get(1);
                        }
                        c132536Lg.A0O = (Integer) arrayListA00.get(0);
                        break;
                    }
                    break;
                case 2570410:
                    if (str11.equals("TDRL")) {
                        ArrayList arrayListA002 = C51148Oky.A00(C18N.A0w(c51148Oky.A00, 0));
                        int size2 = arrayListA002.size();
                        if (size2 != 1) {
                            if (size2 != 2) {
                                if (size2 == 3) {
                                    c132536Lg.A0P = (Integer) arrayListA002.get(2);
                                }
                            }
                            c132536Lg.A0Q = (Integer) arrayListA002.get(1);
                        }
                        c132536Lg.A0R = (Integer) arrayListA002.get(0);
                        break;
                    }
                    break;
                case 2571565:
                    str9 = "TEXT";
                    if (!str11.equals(str9)) {
                    }
                    break;
                case 2575251:
                    str8 = "TIT2";
                    if (!str11.equals(str8)) {
                    }
                    break;
                case 2581512:
                    str5 = "TPE1";
                    if (!str11.equals(str5)) {
                    }
                    break;
                case 2581513:
                    str6 = "TPE2";
                    if (!str11.equals(str6)) {
                    }
                    break;
                case 2581514:
                    str = "TPE3";
                    if (!str11.equals(str)) {
                    }
                    break;
                case 2583398:
                    str7 = "TRCK";
                    if (!str11.equals(str7)) {
                    }
                    break;
                case 2590194:
                    str10 = "TYER";
                    if (!str11.equals(str10)) {
                    }
                    break;
            }
        } catch (NumberFormatException | StringIndexOutOfBoundsException unused) {
        }
    }

    public String toString() {
        return this.A00;
    }
}
