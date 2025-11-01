package p000X;

import com.facebook.graphservice.tree.TreeJNI;
import com.facebook.stickers.model.StickerPack;
import com.fbpay.w3c.W3CCardDetail;
import java.util.Comparator;
import java.util.Map;
import kotlin.jvm.functions.Function2;

/* loaded from: classes9.dex */
public final class LAc implements Comparator {

    /* renamed from: $t */
    public final int f2679$t;
    public final Object A00;

    public LAc(Function2 function2) {
        this.f2679$t = 8;
        C24750yX.A0G(function2, 1);
        this.A00 = function2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:97:0x006a  */
    @Override // java.util.Comparator
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int compare(Object obj, Object obj2) {
        boolean z;
        Number number;
        long jLongValue;
        String str;
        String str2;
        switch (this.f2679$t) {
            case 0:
                int iCompare = ((Comparator) this.A00).compare(obj, obj2);
                if (iCompare != 0) {
                    return iCompare;
                }
                W3CCardDetail w3CCardDetail = (W3CCardDetail) obj2;
                if (!w3CCardDetail.A06) {
                    z = AbstractC44810L6p.A01(w3CCardDetail.A02) != 0;
                }
                W3CCardDetail w3CCardDetail2 = (W3CCardDetail) obj;
                return C06B.A00(Boolean.valueOf(z), Boolean.valueOf(w3CCardDetail2.A06 || AbstractC44810L6p.A01(w3CCardDetail2.A02) != 0));
            case 1:
                number = (Number) obj2;
                jLongValue = ((Number) obj).longValue();
                break;
            case 2:
                jLongValue = ((Number) ((Map.Entry) obj2).getValue()).longValue();
                number = (Number) ((Map.Entry) obj).getValue();
                break;
            case 3:
                Map map = (Map) this.A00;
                Number numberA0m = C18N.A0m(obj, map);
                Number numberA0m2 = C18N.A0m(obj2, map);
                if (numberA0m == null) {
                    return -1;
                }
                if (numberA0m2 != null) {
                    return numberA0m.intValue() - numberA0m2.intValue();
                }
                return 1;
            case 4:
                throw AnonymousClass001.A0R("bytesTotal");
            case 5:
                InterfaceC50614ObU interfaceC50614ObU = (InterfaceC50614ObU) obj;
                InterfaceC50614ObU interfaceC50614ObU2 = (InterfaceC50614ObU) obj2;
                String strA1J = AbstractC36435HSq.A1J(interfaceC50614ObU);
                if (strA1J != null && strA1J.equals(AbstractC36435HSq.A1J(interfaceC50614ObU2))) {
                    return 0;
                }
                C48401N2t c48401N2t = (C48401N2t) this.A00;
                boolean zA02 = c48401N2t.A02(interfaceC50614ObU);
                return zA02 == c48401N2t.A02(interfaceC50614ObU2) ? Long.valueOf(((TreeJNI) interfaceC50614ObU2).getTimeValue(1932333101)).compareTo(Long.valueOf(((TreeJNI) interfaceC50614ObU).getTimeValue(1932333101))) : zA02 ? -1 : 1;
            case 6:
                StickerPack stickerPack = (StickerPack) obj;
                StickerPack stickerPack2 = (StickerPack) obj2;
                String str3 = "";
                if (stickerPack == null || (str = stickerPack.A0C) == null) {
                    str = "";
                }
                if (stickerPack2 != null && (str2 = stickerPack2.A0C) != null) {
                    str3 = str2;
                }
                return str.compareTo(str3);
            case 7:
                String str4 = ((StickerPack) obj).A0C;
                String str5 = ((StickerPack) obj2).A0C;
                if (str4 == null) {
                    return str5 == null ? 0 : -1;
                }
                if (str5 != null) {
                    return str4.compareTo(str5);
                }
                return 1;
            default:
                return AnonymousClass001.A01(((Function2) this.A00).invoke(obj, obj2));
        }
        return (jLongValue > number.longValue() ? 1 : (jLongValue == number.longValue() ? 0 : -1));
    }

    public LAc(Object obj, int i) {
        this.f2679$t = i;
        this.A00 = obj;
    }
}
