package p000X;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.user.model.User;
import com.facebook.user.model.UserKey;
import com.facebook.xapp.messaging.threadview.theme.custom.model.ThreadThemeReactionAssetInfo;
import com.google.common.collect.ImmutableList;
import java.util.Iterator;
import redex.C$StoreFenceHelper;

/* loaded from: classes7.dex */
public final class G5K {
    public Context A00;
    public FbUserSession A01;
    public C58397TCz A02;
    public C184108lM A03;
    public HT1 A04;
    public ImmutableList A05;
    public String A06;
    public boolean A07;

    /* JADX WARN: Removed duplicated region for block: B:109:0x010d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final InterfaceC163557ke A00(FbUserSession fbUserSession, EnumC28011By enumC28011By, ThreadKey threadKey, InterfaceC36378HQd interfaceC36378HQd, G5K g5k, C57335SlZ c57335SlZ, MigColorScheme migColorScheme, ImmutableList immutableList, String str) {
        String str2;
        ThreadThemeReactionAssetInfo threadThemeReactionAssetInfo;
        UBW c35586Gun;
        InterfaceC162277iT interfaceC162277iTA01;
        Object next;
        User user = c57335SlZ.A00;
        if (user != null) {
            str2 = user.A1O;
            String strA0z = AbstractC22353AkE.A0z(user);
            if (str2 == null) {
                str2 = strA0z != null ? strA0z : c57335SlZ.A02;
            }
        }
        UserKey userKeyA00 = c57335SlZ.A00();
        if (str2 == null || str2.length() == 0) {
            return null;
        }
        Drawable drawableA00 = g5k.A03.A00(fbUserSession, str);
        User user2 = c57335SlZ.A00;
        C27628Cyu c27628Cyu = (C27628Cyu) AbstractC29061Hl.A04(g5k.A00, fbUserSession, 69553);
        InterfaceC78183kB interfaceC78183kBA02 = (c57335SlZ.A00 == null || user2 == null) ? c27628Cyu.A02(ImmutableList.m411of((Object) userKeyA00)) : c27628Cyu.A03(user2);
        C24750yX.A0C(interfaceC78183kBA02);
        C1083656w c1083656wA0c = AbstractC22352AkD.A0c();
        String strA01 = c57335SlZ.A01();
        c1083656wA0c.A00 = AbstractC93754aD.A0A(AbstractC18180ln.A0g(strA01));
        c1083656wA0c.A05(migColorScheme);
        c1083656wA0c.A08 = interfaceC78183kBA02;
        c1083656wA0c.A08(str2);
        if (immutableList != null) {
            C24750yX.A0G(str, 1);
            Iterator<E> it = immutableList.iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                if (str.equals(((ThreadThemeReactionAssetInfo) next).A04)) {
                    break;
                }
            }
            threadThemeReactionAssetInfo = (ThreadThemeReactionAssetInfo) next;
        } else {
            threadThemeReactionAssetInfo = null;
        }
        if (threadThemeReactionAssetInfo == null) {
            if (drawableA00 != null) {
                interfaceC162277iTA01 = C109255Au.A01(drawableA00, null, AbstractC93744aC.A0l(g5k.A04, str, 2132025841), 0);
                AbstractC22355AkG.A1S(c1083656wA0c, interfaceC162277iTA01);
            }
        } else if (drawableA00 != null) {
            String strA0l = AbstractC93744aC.A0l(g5k.A04, str, 2132025841);
            Uri uri = threadThemeReactionAssetInfo.A01;
            C109275Aw c109275Aw = new C109275Aw();
            c109275Aw.A02 = strA0l;
            c109275Aw.A01 = uri;
            c109275Aw.A00 = drawableA00;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            interfaceC162277iTA01 = c109275Aw;
            AbstractC22355AkG.A1S(c1083656wA0c, interfaceC162277iTA01);
        }
        if (!C24750yX.areEqual(g5k.A06, strA01) || g5k.A07) {
            if (ThreadKey.A0i(threadKey) && enumC28011By != null) {
                C272118f.A01(67835);
                if (C18N.A1X(C1CO.A08(), 36319935672368984L)) {
                    c35586Gun = new C35586Gun(1, enumC28011By, interfaceC36378HQd, threadKey, c57335SlZ);
                }
            }
            return c1083656wA0c.A00();
        }
        c1083656wA0c.A07(g5k.A04.getString(2132025853));
        c35586Gun = new C35576Gud(str, interfaceC36378HQd, 1);
        c1083656wA0c.A04 = c35586Gun;
        return c1083656wA0c.A00();
    }
}
