package p000X;

import com.facebook.graphservice.tree.TreeJNI;
import com.facebook.messaging.business.search.model.PlatformSearchUserData;
import com.facebook.user.model.Name;
import com.facebook.user.profilepic.PicSquare;
import com.google.common.collect.ImmutableList;

/* loaded from: classes7.dex */
public final class GEW {
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:113:0x0119  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final PlatformSearchUserData A00(HSY hsy) {
        Integer num;
        String strA0k;
        ImmutableList immutableListA1K;
        String strA0k2;
        HT4 ht4A0N;
        String strA0k3;
        GJD gjd = new GJD(0);
        HT4 ht4 = (HT4) hsy;
        PicSquare picSquareA00 = ELA.A00(C18N.A0K(ht4, -1058332932, 1679342960), C18N.A0K(ht4, 1372341280, 1679342960), C18N.A0K(ht4, -1065138896, 1679342960));
        String strA0m = ht4.A0m();
        if (strA0m == null) {
            throw AnonymousClass001.A0P("User id can't be null");
        }
        gjd.A08 = strA0m;
        gjd.A09 = ht4.A0t(-265713450);
        gjd.A02 = picSquareA00;
        EnumC681838w enumC681838w = (EnumC681838w) ht4.A0h(EnumC681838w.UNSET_OR_UNRECOGNIZED_ENUM_VALUE, 844134022);
        if (enumC681838w == null) {
            num = null;
        } else {
            int iOrdinal = enumC681838w.ordinal();
            if (iOrdinal == 1) {
                num = C0RG.A00;
            } else if (iOrdinal == 3) {
                num = C0RG.A01;
            } else if (iOrdinal == 4) {
                num = C0RG.A0C;
            } else if (iOrdinal == 7) {
                num = C0RG.A0N;
            }
        }
        gjd.A03 = num;
        gjd.A01 = new Name(ht4.A0l());
        TreeJNI treeJNI = (TreeJNI) hsy;
        gjd.A00 = treeJNI.getBooleanValue(-401406676) ? EnumC32446FKo.A04 : EnumC32446FKo.A02;
        gjd.A0B = treeJNI.getBooleanValue(1565553213);
        gjd.A0A = treeJNI.getBooleanValue(297677996);
        C58462jc c58462jcA0K = C18N.A0K(ht4, -2079744029, -895884057);
        if (c58462jcA0K != null && (ht4A0N = ECF.A0N(c58462jcA0K, C58462jc.class, 64221624)) != null && (strA0k3 = ht4A0N.A0k()) != null && strA0k3.length() != 0) {
            gjd.A06 = strA0k3;
        }
        String strA0t = ht4.A0t(190792385);
        if (strA0t != null) {
            gjd.A07 = strA0t;
        }
        if (c58462jcA0K != null && (immutableListA1K = c58462jcA0K.A1K(549074779, 1236794441)) != null && !immutableListA1K.isEmpty() && immutableListA1K.get(0) != 0 && (strA0k2 = AbstractC165607oQ.A0G(immutableListA1K, 0).A0k()) != null && strA0k2.length() != 0) {
            gjd.A04 = AbstractC165607oQ.A0G(immutableListA1K, 0).A0k();
        }
        HT4 ht4A0J = C18N.A0J(ht4, C58462jc.class, -880131551, 538981365);
        if (ht4A0J != null && (strA0k = ht4A0J.A0k()) != null && strA0k.length() != 0) {
            gjd.A05 = strA0k;
        }
        return new PlatformSearchUserData(gjd);
    }
}
