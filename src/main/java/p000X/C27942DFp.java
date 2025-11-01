package p000X;

import android.content.Context;
import android.os.Bundle;
import android.view.MenuItem;
import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.sharedalbum.model.SharedAlbumArgs;
import com.facebook.tigon.tigonhuc.HucClient;
import java.util.LinkedHashMap;
import kotlin.enums.EnumEntries;
import kotlin.jvm.functions.Function1;

/* renamed from: X.DFp, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C27942DFp implements InterfaceC44202Ksk {

    /* renamed from: $t */
    public final int f1202$t;
    public final Object A00;
    public final Object A01;

    public C27942DFp(Object obj, Object obj2, int i) {
        this.f1202$t = i;
        this.A00 = obj2;
        this.A01 = obj;
    }

    @Override // p000X.InterfaceC44202Ksk
    public final boolean onMenuItemClick(MenuItem menuItem) {
        C23061AwO c23061AwOA0U;
        int i;
        DDF ddf;
        String str;
        String str2;
        C2JG c2jg;
        Function1 function1;
        C27171Cq2 c27171Cq2;
        String str3;
        String str4;
        switch (this.f1202$t) {
            case 0:
                Cn2 cn2 = ((C24544BhV) this.A01).A02;
                if (cn2 == null) {
                    return false;
                }
                int itemId = menuItem.getItemId();
                if (itemId == 0) {
                    Context contextA0B = AbstractC22353AkE.A0B(this.A00);
                    C5Y c5y = cn2.A00.A01;
                    if (c5y != null) {
                        C273418w.A0G(c5y.A03);
                        c23061AwOA0U = AbstractC22361AkM.A0U(contextA0B, c5y.A02);
                        c23061AwOA0U.A0M(2132031977);
                        c23061AwOA0U.A05(2132031976);
                        c23061AwOA0U.A0C(null, 2132032181);
                        i = 2132031975;
                        ddf = new DDF(c5y, HucClient.BODY_UPLOAD_TIMEOUT_SECONDS);
                        c23061AwOA0U.A0D(ddf, i);
                        AbstractC22355AkG.A17(c23061AwOA0U);
                        return true;
                    }
                    str = "presenter";
                } else {
                    if (itemId != 1) {
                        return false;
                    }
                    Context contextA0B2 = AbstractC22353AkE.A0B(this.A00);
                    C5Y c5y2 = cn2.A00.A01;
                    if (c5y2 != null) {
                        C273418w.A0G(c5y2.A03);
                        c23061AwOA0U = AbstractC22361AkM.A0U(contextA0B2, c5y2.A02);
                        c23061AwOA0U.A0M(2132032264);
                        c23061AwOA0U.A05(2132032263);
                        c23061AwOA0U.A0C(new DDF(c5y2, 121), 2132032262);
                        i = 2132032181;
                        ddf = null;
                        c23061AwOA0U.A0D(ddf, i);
                        AbstractC22355AkG.A17(c23061AwOA0U);
                        return true;
                    }
                    str = "presenter";
                }
                C24750yX.A0O(str);
                throw C0RU.createAndThrow();
            case 1:
                int itemId2 = menuItem.getItemId();
                if (itemId2 == 0) {
                    AbstractC26194CXw abstractC26194CXw = (AbstractC26194CXw) this.A01;
                    FbUserSession fbUserSession = (FbUserSession) this.A00;
                    C78 c78 = (C78) abstractC26194CXw;
                    C22470AmA c22470AmAA0Y = AbstractC22357AkI.A0Y(c78.A04);
                    SharedAlbumArgs sharedAlbumArgs = c78.A07;
                    ThreadKey threadKey = sharedAlbumArgs.A01;
                    long j = sharedAlbumArgs.A00;
                    C24750yX.A0G(threadKey, 0);
                    C22470AmA.A06(EnumC26024CNy.ALBUM_VIEWER_GRID, threadKey, c22470AmAA0Y, "menu_option_edit", "click", null, j);
                    C27612Cya c27612Cya = c78.A09;
                    Context contextA0B3 = AbstractC93734aB.A0B(c78.A00);
                    BQU bqu = c78.A0B;
                    if (bqu == null || (str4 = bqu.A06) == null) {
                        str4 = "";
                    }
                    c27612Cya.A00(contextA0B3, fbUserSession, str4);
                    return true;
                }
                if (itemId2 == 1) {
                    AbstractC26194CXw abstractC26194CXw2 = (AbstractC26194CXw) this.A01;
                    FbUserSession fbUserSession2 = (FbUserSession) this.A00;
                    C78 c782 = (C78) abstractC26194CXw2;
                    C22470AmA c22470AmAA0Y2 = AbstractC22357AkI.A0Y(c782.A04);
                    SharedAlbumArgs sharedAlbumArgs2 = c782.A07;
                    ThreadKey threadKey2 = sharedAlbumArgs2.A01;
                    long j2 = sharedAlbumArgs2.A00;
                    C24750yX.A0G(threadKey2, 1);
                    C22470AmA.A06(EnumC26024CNy.ALBUM_VIEWER_GRID, threadKey2, c22470AmAA0Y2, AbstractC93724aA.A00(1321), "click", null, j2);
                    c782.A09.A01(AbstractC93734aB.A0B(c782.A00), fbUserSession2, new C90W(49, fbUserSession2, c782));
                    return true;
                }
                if (itemId2 == 2) {
                    C78 c783 = (C78) ((AbstractC26194CXw) this.A01);
                    C22470AmA c22470AmAA0Y3 = AbstractC22357AkI.A0Y(c783.A04);
                    SharedAlbumArgs sharedAlbumArgs3 = c783.A07;
                    ThreadKey threadKey3 = sharedAlbumArgs3.A01;
                    long j3 = sharedAlbumArgs3.A00;
                    C24750yX.A0G(threadKey3, 0);
                    C22470AmA.A04(EnumC26024CNy.ALBUM_MENU, threadKey3, c22470AmAA0Y3, "click", "menu_option_select", j3);
                    c783.A0F = true;
                    BQU bqu2 = c783.A0B;
                    if (bqu2 == null) {
                        return true;
                    }
                    c783.A0E.invoke(bqu2);
                    return true;
                }
                if (itemId2 == 3) {
                    C78 c784 = (C78) ((AbstractC26194CXw) this.A01);
                    C22470AmA c22470AmAA0Y4 = AbstractC22357AkI.A0Y(c784.A04);
                    FbUserSession fbUserSession3 = c784.A02;
                    SharedAlbumArgs sharedAlbumArgs4 = c784.A07;
                    ThreadKey threadKey4 = sharedAlbumArgs4.A01;
                    long j4 = sharedAlbumArgs4.A00;
                    C24750yX.A0G(threadKey4, 1);
                    C22470AmA.A06(EnumC26024CNy.ALBUM_VIEWER_GRID, threadKey4, c22470AmAA0Y4, "menu_option_report", "click", null, j4);
                    C26117CSo c26117CSo = c784.A08;
                    C0X0 c0x0 = c784.A01;
                    String strValueOf = String.valueOf(j4);
                    EnumC113335Tj enumC113335Tj = EnumC113335Tj.A0u;
                    AbstractC93754aD.A1N(fbUserSession3, c0x0, 1);
                    ((HRJ) C273418w.A0D(c26117CSo.A01)).D9y(c0x0, fbUserSession3, enumC113335Tj, threadKey4, strValueOf);
                    return true;
                }
                if (itemId2 != 4) {
                    return false;
                }
                C78 c785 = (C78) ((AbstractC26194CXw) this.A01);
                FbUserSession fbUserSession4 = c785.A02;
                SharedAlbumArgs sharedAlbumArgs5 = c785.A07;
                C24750yX.A0C(c785.A00.getContext());
                InterfaceC875145m interfaceC875145m = c785.A03;
                Object value = c785.A0A.A01.getValue();
                C24750yX.A0K(value, "null cannot be cast to non-null type com.facebook.messaging.sharedalbum.viewstate.SharedAlbumContributionsViewState");
                BQU bqu3 = (BQU) value;
                AbstractC93754aD.A1N(fbUserSession4, sharedAlbumArgs5, 1);
                C24750yX.A0G(interfaceC875145m, 3);
                Bundle bundleA0C = AbstractC22356AkH.A0C(bqu3, 4);
                bundleA0C.putParcelable("SharedAlbumTimelineViewFragment.shared_album_args", sharedAlbumArgs5);
                C23328B3x c23328B3x = new C23328B3x();
                c23328B3x.A03 = bqu3;
                c23328B3x.setArguments(bundleA0C);
                interfaceC875145m.DA6(c23328B3x, C0RG.A0N, "SharedAlbumTimelineViewFragment");
                return true;
            case 2:
                C27622Cyn c27622Cyn = ((C24640Bj3) this.A01).A03;
                EnumC25947CKt enumC25947CKt = EnumC25947CKt.values()[menuItem.getItemId()];
                C24750yX.A0G(enumC25947CKt, 0);
                D9E d9e = c27622Cyn.A00.A02;
                if (d9e == null) {
                    str = "viewData";
                    C24750yX.A0O(str);
                    throw C0RU.createAndThrow();
                }
                C27606CyT c27606CyTA00 = D9E.A00(d9e);
                C24750yX.A0G(d9e.A06, 0);
                int iOrdinal = enumC25947CKt.ordinal();
                if (iOrdinal == 0) {
                    str2 = "LARGEST";
                } else if (iOrdinal == 1) {
                    str2 = "NEWEST";
                } else {
                    if (iOrdinal != 2) {
                        throw C18N.A16();
                    }
                    str2 = "OLDEST";
                }
                c27606CyTA00.A01("MEDIA_MANAGER_SORT_ORDER_CLICK", "SORT_ORDER", str2);
                AbstractC22357AkI.A0G(d9e.A07).A00(d9e.A01, enumC25947CKt);
                d9e.A04(null);
                c2jg = (C2JG) this.A00;
                function1 = E1Y.A00;
                c2jg.A05(function1);
                return true;
            case 3:
                C24750yX.A0G(menuItem, 0);
                C26197CYd c26197CYd = ((C24429Bfe) this.A01).A02;
                int itemId3 = menuItem.getItemId();
                EnumEntries enumEntries = CLZ.A00;
                LinkedHashMap linkedHashMapA0s = AbstractC22352AkD.A0s(AbstractC93764aE.A03(enumEntries));
                for (Object obj : enumEntries) {
                    C18N.A1M(obj, linkedHashMapA0s, ((CLZ) obj).f1144id);
                }
                CLZ clz = (CLZ) linkedHashMapA0s.get(Integer.valueOf(itemId3));
                if (clz == null) {
                    clz = CLZ.A02;
                }
                int iOrdinal2 = clz.ordinal();
                if (iOrdinal2 == 0) {
                    c27171Cq2 = (C27171Cq2) C273418w.A0D(c26197CYd.A07);
                    str3 = "THREAD_MANAGER_SORT_ORDER_BY_LARGEST_CLICKED";
                } else if (iOrdinal2 == 2) {
                    c27171Cq2 = (C27171Cq2) C273418w.A0D(c26197CYd.A07);
                    str3 = "THREAD_MANAGER_SORT_ORDER_BY_OLDEST_CLICKED";
                } else {
                    if (iOrdinal2 != 1) {
                        throw C18N.A16();
                    }
                    c27171Cq2 = (C27171Cq2) C273418w.A0D(c26197CYd.A07);
                    str3 = "THREAD_MANAGER_SORT_ORDER_BY_NEWEST_CLICKED";
                }
                Long l = c27171Cq2.A00;
                if (l != null) {
                    AbstractC22360AkL.A1C(c27171Cq2.A01, str3, l.longValue());
                }
                c26197CYd.A08 = clz;
                ((C27504CwJ) C273418w.A0D(c26197CYd.A06)).A00(c26197CYd.A08.toString());
                c26197CYd.A01();
                c2jg = (C2JG) this.A00;
                function1 = C29911E1e.A00;
                c2jg.A05(function1);
                return true;
            default:
                C22798Arq c22798Arq = (C22798Arq) this.A00;
                int i2 = AbstractC93944aY.A00;
                C4GG it = c22798Arq.A01.iterator();
                while (it.hasNext()) {
                    C22805Ary c22805Ary = (C22805Ary) it.next();
                    if (menuItem.getItemId() == c22805Ary.A02) {
                        return c22805Ary.A05.CAQ((View) this.A01);
                    }
                }
                return false;
        }
    }
}
