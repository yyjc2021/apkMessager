package p000X;

import android.util.Pair;
import com.facebook.ipc.model.FacebookPhonebookContact;
import com.facebook.presence.model.PresenceItem;
import com.facebook.stickers.model.StickerTag;
import com.google.common.collect.ReverseNaturalOrdering;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.Map;

/* renamed from: X.Ogt */
/* loaded from: classes10.dex */
public final class C50913Ogt implements Comparator {

    /* renamed from: $t */
    public final int f3068$t;

    public C50913Ogt(int i) {
        this.f3068$t = i;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:132:0x005e  */
    @Override // java.util.Comparator
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int compare(Object obj, Object obj2) {
        Comparable comparableValueOf;
        int i;
        Comparable comparableValueOf2;
        int i2;
        int i3;
        AbstractC40221pF abstractC40221pF;
        AbstractC40221pF abstractC40221pFA03;
        int i4;
        int i5;
        switch (this.f3068$t) {
            case 0:
                byte[] bArr = (byte[]) obj;
                byte[] bArr2 = (byte[]) obj2;
                int length = bArr.length;
                int length2 = bArr2.length;
                if (length != length2) {
                    return length - length2;
                }
                for (int i6 = 0; i6 < length; i6++) {
                    i2 = bArr[i6];
                    i3 = bArr2[i6];
                    if (i2 != i3) {
                        return i2 - i3;
                    }
                }
                return 0;
            case 1:
            case 16:
                return ((C132756Mc) obj2).A05 - ((C132756Mc) obj).A05;
            case 2:
                return C133466Ox.A00((C133466Ox) Collections.max((Collection) obj), (C133466Ox) Collections.max((Collection) obj2));
            case 3:
                return C51463Otk.A00((C51463Otk) ((List) obj).get(0), (C51463Otk) ((List) obj2).get(0));
            case 4:
                C133476Oy c133476Oy = (C133476Oy) obj;
                C133476Oy c133476Oy2 = (C133476Oy) obj2;
                AbstractC119365jy abstractC119365jyA04 = AbstractC119365jy.A00.A04(c133476Oy.A0E, c133476Oy2.A0E);
                Integer numValueOf = Integer.valueOf(c133476Oy.A03);
                Integer numValueOf2 = Integer.valueOf(c133476Oy2.A03);
                ReverseNaturalOrdering reverseNaturalOrdering = ReverseNaturalOrdering.A00;
                AbstractC119365jy abstractC119365jyA03 = abstractC119365jyA04.A03(numValueOf, numValueOf2, reverseNaturalOrdering).A01(c133476Oy.A04, c133476Oy2.A04).A01(c133476Oy.A06, c133476Oy2.A06).A04(c133476Oy.A0B, c133476Oy2.A0B).A01(c133476Oy.A07, c133476Oy2.A07).A04(c133476Oy.A0C, c133476Oy2.A0C).A04(c133476Oy.A0D, c133476Oy2.A0D).A03(Integer.valueOf(c133476Oy.A05), Integer.valueOf(c133476Oy2.A05), reverseNaturalOrdering);
                boolean z = c133476Oy.A0G;
                AbstractC119365jy abstractC119365jyA042 = abstractC119365jyA03.A04(z, c133476Oy2.A0G);
                boolean z2 = c133476Oy.A0F;
                AbstractC119365jy abstractC119365jyA043 = abstractC119365jyA042.A04(z2, c133476Oy2.A0F);
                if (z && z2) {
                    abstractC119365jyA043 = abstractC119365jyA043.A01(c133476Oy.A01, c133476Oy2.A01);
                }
                return abstractC119365jyA043.A00();
            case 5:
                C133476Oy c133476Oy3 = (C133476Oy) obj;
                C133476Oy c133476Oy4 = (C133476Oy) obj2;
                if (c133476Oy3.A0C && c133476Oy3.A0E) {
                    abstractC40221pF = C6LD.A07;
                    abstractC40221pFA03 = abstractC40221pF;
                } else {
                    abstractC40221pF = C6LD.A07;
                    abstractC40221pFA03 = abstractC40221pF.A03();
                }
                AbstractC119365jy abstractC119365jy = AbstractC119365jy.A00;
                Integer numValueOf3 = Integer.valueOf(c133476Oy3.A00);
                Integer numValueOf4 = Integer.valueOf(c133476Oy4.A00);
                return abstractC119365jy.A03(numValueOf3, numValueOf4, c133476Oy3.A09.A0P ? abstractC40221pF.A03() : C6LD.A08).A03(Integer.valueOf(c133476Oy3.A02), Integer.valueOf(c133476Oy4.A02), abstractC40221pFA03).A03(numValueOf3, numValueOf4, abstractC40221pFA03).A00();
            case 6:
                i4 = ((QIK) obj).A01.A00;
                i5 = ((QIK) obj2).A01.A00;
                if (i4 != i5) {
                    return i4 < i5 ? -1 : 1;
                }
                return 0;
            case 7:
                return (((C52523Poq) obj).A01 > ((C52523Poq) obj2).A01 ? 1 : (((C52523Poq) obj).A01 == ((C52523Poq) obj2).A01 ? 0 : -1));
            case 8:
                AbstractC53782Qb4 abstractC53782Qb4 = (AbstractC53782Qb4) obj;
                AbstractC53782Qb4 abstractC53782Qb42 = (AbstractC53782Qb4) obj2;
                i2 = abstractC53782Qb4.A03;
                i3 = abstractC53782Qb42.A03;
                float f = abstractC53782Qb4.A02;
                float f2 = abstractC53782Qb42.A02;
                if (i2 == i3) {
                    if (f != f2) {
                        return (int) Math.signum(f - f2);
                    }
                    i2 = abstractC53782Qb4.A06;
                    i3 = abstractC53782Qb42.A06;
                }
                return i2 - i3;
            case 9:
                comparableValueOf = Integer.valueOf(((C51286OpT) obj).A00);
                i = ((C51286OpT) obj2).A00;
                comparableValueOf2 = Integer.valueOf(i);
                return C06B.A00(comparableValueOf, comparableValueOf2);
            case 10:
                return C06B.A00(((FacebookPhonebookContact) obj).name, ((FacebookPhonebookContact) obj2).name);
            case 11:
                return (AnonymousClass001.A07(((Pair) obj).first) > AnonymousClass001.A07(((Pair) obj2).first) ? 1 : (AnonymousClass001.A07(((Pair) obj).first) == AnonymousClass001.A07(((Pair) obj2).first) ? 0 : -1));
            case 12:
                comparableValueOf = Boolean.valueOf(((PresenceItem) obj2).A07);
                comparableValueOf2 = Boolean.valueOf(((PresenceItem) obj).A07);
                return C06B.A00(comparableValueOf, comparableValueOf2);
            case 13:
                comparableValueOf = Integer.valueOf(((StickerTag) obj).A00);
                i = ((StickerTag) obj2).A00;
                comparableValueOf2 = Integer.valueOf(i);
                return C06B.A00(comparableValueOf, comparableValueOf2);
            case 14:
                comparableValueOf = Long.valueOf(((QLD) obj).A00);
                comparableValueOf2 = Long.valueOf(((QLD) obj2).A00);
                return C06B.A00(comparableValueOf, comparableValueOf2);
            case 15:
                QJM qjm = (QJM) obj;
                QJM qjm2 = (QJM) obj2;
                return (int) (qjm.A01.A06[qjm.A00].A00 - qjm2.A01.A06[qjm2.A00].A00);
            case 17:
                return ((C4UK) obj2).A00 - ((C4UK) obj).A00;
            case 18:
                return ((String) obj).compareTo((String) obj2);
            case 19:
                C52825Pu4 c52825Pu4 = (C52825Pu4) obj;
                C52825Pu4 c52825Pu42 = (C52825Pu4) obj2;
                int i7 = c52825Pu4.A00;
                int i8 = c52825Pu42.A00;
                return i7 == i8 ? c52825Pu4.A02.compareTo(c52825Pu42.A02) : i7 < i8 ? -1 : 1;
            case 20:
                i4 = ((AbstractC54000QlN) obj).A03.A05;
                i5 = ((AbstractC54000QlN) obj2).A03.A05;
                if (i4 != i5) {
                }
                return 0;
            case 21:
                i4 = ((QIR) obj).A01.A00;
                i5 = ((QIR) obj2).A01.A00;
                if (i4 != i5) {
                }
                return 0;
            case 22:
                return (((C52570Ppd) obj).A01 > ((C52570Ppd) obj2).A01 ? 1 : (((C52570Ppd) obj).A01 == ((C52570Ppd) obj2).A01 ? 0 : -1));
            case 23:
            default:
                return 0;
            case 24:
                comparableValueOf = Integer.valueOf(((QIC) obj2).A00);
                i = ((QIC) obj).A00;
                comparableValueOf2 = Integer.valueOf(i);
                return C06B.A00(comparableValueOf, comparableValueOf2);
            case 25:
                String str = (String) obj;
                String str2 = (String) obj2;
                Map map = C53887Qi2.A1x;
                int length3 = str.length();
                int length4 = str2.length();
                int iMin = Math.min(length3, length4);
                for (int i9 = 4; i9 < iMin; i9++) {
                    char cCharAt = str.charAt(i9);
                    char cCharAt2 = str2.charAt(i9);
                    if (cCharAt != cCharAt2) {
                        return cCharAt < cCharAt2 ? -1 : 1;
                    }
                }
                if (length3 != length4) {
                    return length3 < length4 ? -1 : 1;
                }
                return 0;
        }
    }
}
