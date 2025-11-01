package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.user.model.User;
import com.facebook.user.model.UserIdentifier;
import com.google.common.collect.ImmutableList;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes7.dex */
public final class EY6 extends FFw {
    public static final EJV A07 = new EJV(0);
    public FbUserSession A00;
    public C273418w A01;
    public C273418w A02;
    public C273418w A03;
    public boolean A04;
    public boolean A05;
    public boolean A06;

    public static final void A00(FbUserSession fbUserSession, String str, Object... objArr) {
        ((C100454mZ) AbstractC29061Hl.A06(fbUserSession, 98459)).A00("orca:ContactPickerFriendFilter", str, Arrays.copyOf(objArr, objArr.length));
    }

    public final ImmutableList A09(FbUserSession fbUserSession, List list, boolean z) {
        Object[] objArr;
        String str;
        C24750yX.A0G(fbUserSession, 0);
        C34794GfR c34794GfR = z ? AbstractC33636Fsv.A00 : AbstractC33636Fsv.A04;
        ImmutableList.Builder builder = ImmutableList.builder();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            User userA0Z = C18N.A0Z(it);
            UserIdentifier userIdentifier = userA0Z.A0l;
            if (userIdentifier == null) {
                objArr = new Object[]{userA0Z};
                str = "addUserPickerRow() Skipping user with no identifier: %s";
            } else if (A08(userIdentifier)) {
                objArr = new Object[]{userIdentifier.getId()};
                str = "Excluding user with identifier: %s";
            } else if (A07(userIdentifier)) {
                objArr = new Object[]{userIdentifier.getId()};
                str = "Excluding user from group with identifier: %s";
            } else {
                InterfaceC36419HRz interfaceC36419HRzAJL = ((FFw) this).A00.AJL(c34794GfR, userA0Z);
                if (interfaceC36419HRzAJL == null) {
                    objArr = new Object[]{userIdentifier.getId()};
                    str = "No user row created for user with identifier: %s";
                } else {
                    builder.add((Object) interfaceC36419HRzAJL);
                }
            }
            A00(fbUserSession, str, objArr);
        }
        return C1C4.A01(builder);
    }

    public final ArrayList A0A(FbUserSession fbUserSession, String str) {
        C56432fa c56432faA01;
        C24750yX.A0G(fbUserSession, 0);
        C473126d c473126dA00 = ((C472926b) C273418w.A0D(this.A01)).A00("contact picker friend filter facebook users");
        c473126dA00.A03 = str;
        c473126dA00.A07 = !this.A06;
        c473126dA00.A09 = true;
        c473126dA00.A0C = true;
        c473126dA00.A01 = EnumC473326g.A04;
        c473126dA00.A0I = true;
        c473126dA00.A00 = 30;
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        C473726k c473726k = (C473726k) C273418w.A0D(this.A03);
        boolean z = this.A05;
        boolean z2 = this.A04;
        if (z) {
            c473126dA00.A05 = C26W.A04;
            c56432faA01 = c473726k.A02(fbUserSession, c473126dA00);
        } else if (z2) {
            c473126dA00.A05 = C26W.A02;
            c56432faA01 = C473726k.A00(fbUserSession, c473126dA00, ((C26m) c473726k.A01.get()).A06);
        } else {
            c56432faA01 = c473726k.A01(fbUserSession, c473126dA00);
        }
        while (c56432faA01.hasNext()) {
            try {
                User user = (User) c56432faA01.next();
                C24750yX.A0F(user);
                arrayListA0t.add(user);
            } finally {
            }
        }
        A00(fbUserSession, "getContacts(\"%s\") found %d results", AnonymousClass001.A1a(str, arrayListA0t.size()));
        return arrayListA0t;
    }
}
