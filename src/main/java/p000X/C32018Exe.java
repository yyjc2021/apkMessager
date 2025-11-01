package p000X;

import android.content.res.Resources;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.util.StringLocaleUtil;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.messaging.contactstab.intf.FriendsSubTabTag;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.orca.R$dimen.C01882;
import com.facebook.user.model.User;
import com.google.common.collect.ImmutableList;
import java.util.Iterator;
import java.util.List;

/* renamed from: X.Exe, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C32018Exe extends AbstractC63432tz {

    @Comparable(type = 3)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public int A00;

    @Comparable(type = 3)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public int A01;

    @Comparable(type = 3)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public int A02;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public FbUserSession A03;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public HOG A04;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public MigColorScheme A05;

    @Comparable(type = 5)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public List A06;

    public C32018Exe() {
        super("FriendsTabSegmentedControlComponent");
    }

    public static String A05(C41681s6 c41681s6, FriendsSubTabTag friendsSubTabTag, InterfaceC12750aj interfaceC12750aj, int i) throws Resources.NotFoundException {
        Object[] objArrA1a;
        String str;
        String string = AbstractC165607oQ.A09(c41681s6).getString(friendsSubTabTag.nameResId);
        if (i == 0) {
            objArrA1a = new Object[]{string};
            str = "%s";
        } else {
            objArrA1a = AnonymousClass001.A1a(string, i);
            str = "%s (%d)";
        }
        String strA00 = StringLocaleUtil.A00(str, objArrA1a);
        User user = (User) interfaceC12750aj.get();
        return (user != null && user.A1f && friendsSubTabTag == FriendsSubTabTag.A06) ? AbstractC10760Rg.A0Z(strA00, " - MSYS") : strA00;
    }

    @Override // p000X.AbstractC63432tz
    public C1GB A0m(C41681s6 c41681s6) throws Resources.NotFoundException {
        String string;
        FbUserSession fbUserSession = this.A03;
        List list = this.A06;
        MigColorScheme migColorScheme = this.A05;
        HOG hog = this.A04;
        int i = this.A02;
        int i2 = this.A00;
        int i3 = this.A01;
        ImmutableList.Builder builderA0x = AbstractC93734aB.A0x();
        C272118f.A01(68201);
        Iterator it = list.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            int iOrdinal = ((FriendsSubTabTag) it.next()).ordinal();
            if (iOrdinal == 1) {
                string = C31351Sk.A03(fbUserSession) ? AbstractC165607oQ.A09(c41681s6).getString(2132022939) : A05(c41681s6, FriendsSubTabTag.A02, new C30262EFp(2), i2);
            } else if (iOrdinal == 0) {
                string = A05(c41681s6, FriendsSubTabTag.A06, new C30262EFp(3), i3);
            } else if (iOrdinal == 2) {
                string = A05(c41681s6, FriendsSubTabTag.A03, new C30262EFp(4), 0);
            }
            builderA0x.add((Object) string);
        }
        C26u c26uA01 = C26D.A01(c41681s6, null, 0);
        C31882Euz c31882EuzA06 = C32057EyH.A06(c41681s6);
        c31882EuzA06.A2P(fbUserSession);
        c31882EuzA06.A2R(builderA0x.build());
        C32057EyH c32057EyH = c31882EuzA06.A01;
        c32057EyH.A02 = i;
        c32057EyH.A05 = FKY.A03;
        c32057EyH.A04 = hog;
        c31882EuzA06.A2Q(migColorScheme);
        c26uA01.A2O(c31882EuzA06);
        c26uA01.A21(AnonymousClass277.HORIZONTAL, C01882._name_removed__res_0x7f19002f);
        c26uA01.A1N(C01882._name_removed__res_0x7f19002f);
        c26uA01.A21(AnonymousClass277.BOTTOM, list.get(i) != FriendsSubTabTag.A03 ? C01882._name_removed__res_0x7f19001b : 0);
        return c26uA01.A00;
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        return new Object[]{this.A05, this.A03, Integer.valueOf(this.A00), Integer.valueOf(this.A01), Integer.valueOf(this.A02), this.A04, this.A06};
    }
}
