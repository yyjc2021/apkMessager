package p000X;

import com.facebook.graphql.enums.EnumHelper;
import java.util.ArrayList;
import java.util.List;

/* renamed from: X.5hb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C118375hb implements InterfaceC162967jg {
    @Override // p000X.InterfaceC162967jg
    public List AoV(InterfaceC164647mX interfaceC164647mX) {
        String str;
        C6HJ c6hj;
        int iOrdinal;
        C24750yX.A0G(interfaceC164647mX, 0);
        ArrayList arrayList = new ArrayList();
        List listA00 = C118395hd.A00(interfaceC164647mX);
        if (listA00 == null || (str = (String) AbstractC12100Xa.A0V(listA00)) == null || (c6hj = (C6HJ) EnumHelper.A00(str, C6HJ.UNSET_OR_UNRECOGNIZED_ENUM_VALUE)) == null || !((iOrdinal = c6hj.ordinal()) == 1 || iOrdinal == 2)) {
            return arrayList;
        }
        arrayList.add(FNB.A0L);
        return arrayList;
    }
}
