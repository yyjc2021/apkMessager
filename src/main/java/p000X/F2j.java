package p000X;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.inputmethod.InputMethodManager;
import android.widget.EditText;
import android.widget.TextView;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.Transformations;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContextable;
import com.facebook.fbservice.ops.BlueServiceOperationFactory;
import com.facebook.fbservice.service.OperationResult;
import com.facebook.litho.LithoView;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.omnipicker.datamodel.M4OmnipickerParam;
import com.facebook.messaging.service.model.AddMembersParams;
import com.facebook.messaging.service.model.AddMembersResult;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxFutureImpl;
import com.facebook.orca.R;
import com.facebook.user.model.User;
import com.facebook.user.model.UserIdentifier;
import com.facebook.user.profilepic.PicSquare;
import com.facebook.user.profilepic.PicSquareUrlWithSize;
import com.facebook.workshared.syncedgroups.model.WorkSyncGroupModelData;
import com.google.common.base.Platform;
import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableList;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import redex.C$StoreFenceHelper;

/* loaded from: classes7.dex */
public final class F2j extends EVP implements CallerContextable {
    public static final String __redex_internal_original_name = "M4OmnipickerAddGroupMemberFragment";
    public FbUserSession A00;
    public C0M4 A01;
    public C0M4 A02;
    public C0M4 A03;
    public LithoView A04;
    public C2BJ A05;
    public GRi A06;
    public GLJ A07;
    public M4OmnipickerParam A08;
    public C2BO A09;
    public C34447GSv A0A;
    public MigColorScheme A0B;
    public boolean A0D;
    public final C52082Sn A0Q = new C52082Sn();
    public final C0M4 A0G = C271818c.A00(99867);
    public final Runnable A0Y = new RunnableC35982HAc(this);
    public final InterfaceC30117E9d A0R = new GoU(this, 3);
    public final EAF A0T = new C35246Gof(this, 2);
    public final InterfaceC30118E9e A0S = new C35244God(this, 2);
    public final InterfaceC36398HQy A0U = new C35247Gog(this, 3);
    public final C45J A0V = new C35287GpU(this, 4);
    public final InterfaceC82763se A0W = new C35292GpZ(this, 4);
    public final AbstractC89334Eq A0E = new C30471EOy(this, 5);
    public final InterfaceC36305HNg A0X = new C35420Grk(this, 1);
    public final C0M4 A0F = ECF.A0V(this, 99858);
    public final C0M4 A0Z = new C27801Bb(this, 131209);
    public final C0M4 A0N = C271918d.A00(100607);
    public final C0M4 A0M = C271918d.A00(99849);
    public final C0M4 A0O = C271818c.A00(66086);
    public final C0M4 A0P = C271918d.A00(99211);
    public final C0M4 A0I = C271818c.A00(16407);
    public final C0M4 A0K = C271818c.A00(67656);
    public final C0M4 A0J = C271818c.A00(99863);
    public final C0M4 A0L = C271918d.A00(99740);
    public ImmutableList A0C = ImmutableList.m410of();
    public final C0M4 A0H = C271818c.A00(99932);

    public static GA5 A02(F2j f2j) {
        FbUserSession fbUserSession = f2j.A00;
        if (fbUserSession == null) {
            return null;
        }
        return (GA5) C1C7.A04(fbUserSession, 99860);
    }

    public static String A03(F2j f2j) {
        EditText editText;
        if (!f2j.A06.A0g || (editText = (EditText) JD8.A00(f2j.A04, "omnipicker_search_bar_tag")) == null) {
            return null;
        }
        return AbstractC22356AkH.A0p(editText);
    }

    public static void A04(F2j f2j) {
        ListenableFuture listenableFutureA00;
        GRi gRi = f2j.A06;
        Context contextRequireContext = f2j.requireContext();
        G8H g8h = new G8H(f2j);
        gRi.A0e = true;
        C32795Fc2 c32795Fc2 = (C32795Fc2) C273418w.A0D(gRi.A08);
        FbUserSession fbUserSession = gRi.A07;
        ThreadSummary threadSummaryA00 = GRi.A00(gRi);
        if (threadSummaryA00 == null) {
            throw AnonymousClass001.A0O();
        }
        ImmutableList immutableListCopyOf = ImmutableList.copyOf((Collection) gRi.A0Z);
        ThreadKey threadKey = threadSummaryA00.A0i;
        boolean zA11 = threadKey.A11();
        ImmutableList.Builder builder = ImmutableList.builder();
        C4GG it = immutableListCopyOf.iterator();
        while (it.hasNext()) {
            User userA0Z = C18N.A0Z(it);
            builder.add((Object) (zA11 ? userA0Z.A0m : userA0Z.A0l));
        }
        ImmutableList immutableListBuild = builder.build();
        C34446GSu c34446GSu = (C34446GSu) C1C7.A03(c32795Fc2.A06, fbUserSession, 99213);
        if (immutableListBuild.isEmpty()) {
            g8h.A00.A06.A0e = false;
            String strA0q = AbstractC22360AkL.A0q(contextRequireContext);
            String string = contextRequireContext.getString(2132017978);
            GD1 gd1A00 = GRP.A00(contextRequireContext);
            gd1A00.A05 = strA0q;
            gd1A00.A04 = string;
            GRP.A01(gd1A00, (C125865w9) C28231Dh.A01(contextRequireContext, 49309));
        } else {
            C35291fi c35291fi = (C35291fi) c32795Fc2.A05.get();
            if (EPM.A00 == null) {
                synchronized (EPM.class) {
                    if (EPM.A00 == null) {
                        EPM.A00 = new EPM(c35291fi);
                    }
                }
            }
            AbstractC62122ri abstractC62122riA0G = ECF.A0G(EPM.A00, "add_member");
            if (abstractC62122riA0G.A0C()) {
                abstractC62122riA0G.A08("thread_fbid", threadKey.A04);
                abstractC62122riA0G.A09("pigeon_reserved_keyword_module", "add_members");
                abstractC62122riA0G.A09("pigeon_reserved_keyword_obj_id", "add_person");
                abstractC62122riA0G.A03();
            }
            if (C34446GSu.A07(c34446GSu)) {
                C273418w.A0C(c34446GSu.A02).markerStart(948047021, 0);
                C273418w.A0C(c34446GSu.A02).markerPoint(948047021, 0, "GROUP_CHAT_ADD_MEMBER_START");
                C34446GSu.A04(c34446GSu, "AddGroupMemberHelper", 948047021, 0);
            }
            AddMembersParams addMembersParams = new AddMembersParams();
            addMembersParams.A00 = threadKey;
            addMembersParams.A01 = ImmutableList.copyOf((Collection) immutableListBuild);
            addMembersParams.A02 = true;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            C34820Gfu c34820GfuA01 = ((GDQ) AbstractC272018e.A07(contextRequireContext, 82473)).A01(contextRequireContext, 2132017979);
            c34820GfuA01.ABM();
            C272118f.A01(147731);
            C24750yX.A0G(fbUserSession, 0);
            FVm fVm = (FVm) C1C7.A02(null, fbUserSession, 98357);
            ImmutableList.Builder builder2 = ImmutableList.builder();
            Iterator<E> it2 = immutableListCopyOf.iterator();
            while (it2.hasNext()) {
                UserIdentifier userIdentifier = C18N.A0Z(it2).A0l;
                C24750yX.A0C(userIdentifier);
                builder2.add((Object) userIdentifier);
            }
            ImmutableList immutableListA01 = C1C4.A01(builder2);
            AddMembersParams addMembersParams2 = new AddMembersParams();
            addMembersParams2.A00 = threadKey;
            addMembersParams2.A01 = ImmutableList.copyOf((Collection) immutableListA01);
            addMembersParams2.A02 = true;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            if (ThreadKey.A0V(threadKey)) {
                C5QX c5qx = (C5QX) C273418w.A0D(((C463822g) C273418w.A0D(fVm.A01)).A05);
                C0M4 c0m4 = c5qx.A02.A00;
                C32144Ezk c32144Ezk = (C32144Ezk) c0m4.get();
                c32144Ezk.A02(AbstractC93744aC.A0O(c32144Ezk.A00), "act_adding_user_to_group");
                boolean zIsEmpty = immutableListCopyOf.isEmpty();
                C32144Ezk c32144Ezk2 = (C32144Ezk) c0m4.get();
                if (zIsEmpty) {
                    c32144Ezk2.A04(AbstractC93744aC.A0O(c32144Ezk2.A00), AbstractC93724aA.A00(1686));
                } else {
                    c32144Ezk2.A07(AbstractC93744aC.A0O(c32144Ezk2.A00), "act_adding_user_to_group", "act_group_user_selected");
                    ArrayList arrayListA0t = AnonymousClass001.A0t();
                    ArrayList arrayListA0t2 = AnonymousClass001.A0t();
                    C4GG c4ggA0e = C18N.A0e(immutableListCopyOf);
                    while (c4ggA0e.hasNext()) {
                        User userA0Z2 = C18N.A0Z(c4ggA0e);
                        C18N.A1R(arrayListA0t, AbstractC22358AkJ.A0B(userA0Z2));
                        arrayListA0t2.add(AbstractC22358AkJ.A0y(userA0Z2));
                    }
                    ((C37771kB) C273418w.A0D(c5qx.A08)).A06(new EDN(25, threadKey, arrayListA0t, c5qx), arrayListA0t, arrayListA0t2);
                }
                listenableFutureA00 = ECF.A18(OperationResult.A01(new AddMembersResult(null, 0L)));
            } else {
                BlueServiceOperationFactory blueServiceOperationFactoryA0J = AbstractC22359AkK.A0J();
                Bundle bundleA0G = C18N.A0G();
                bundleA0G.putParcelable(C18M.A00(915), addMembersParams2);
                C1ER c1erNewInstance = blueServiceOperationFactoryA0J.newInstance("add_members", bundleA0G, fVm.A00);
                C24750yX.A0C(c1erNewInstance);
                listenableFutureA00 = C1ER.A00(c1erNewInstance, true);
                C24750yX.A0C(listenableFutureA00);
            }
            C1E6.A0D(new EZ6(contextRequireContext, fbUserSession, c34820GfuA01, c34446GSu, c32795Fc2, threadSummaryA00, g8h, addMembersParams, immutableListCopyOf), listenableFutureA00);
        }
        if (f2j.A06.A0O.A11()) {
            C0M4 c0m42 = f2j.A0H;
            C32144Ezk c32144Ezk3 = (C32144Ezk) c0m42.get();
            String string2 = f2j.A06.A0Z.toString();
            C24750yX.A0G(string2, 1);
            c32144Ezk3.A06(AbstractC93744aC.A0O(c32144Ezk3.A00), "act_group_user_added", string2);
            C32144Ezk c32144Ezk4 = (C32144Ezk) c0m42.get();
            c32144Ezk4.A01(AbstractC93744aC.A0O(c32144Ezk4.A00));
        }
    }

    public static void A05(F2j f2j) {
        if (f2j.A06.A0g) {
            TextView textView = (TextView) JD8.A00(f2j.A04, "omnipicker_search_bar_tag");
            if (textView != null) {
                textView.setText("");
            }
            TextView textView2 = (TextView) JD8.A00(f2j.A04, "search_bar_tag");
            if (textView2 != null) {
                textView2.setText("");
            }
        }
    }

    public static void A06(F2j f2j) {
        GRi gRi = f2j.A06;
        if (gRi.A0g) {
            gRi.A0i = true;
            A07(f2j);
            A05(f2j);
            GRi gRi2 = f2j.A06;
            gRi2.A0g = false;
            gRi2.A05();
        }
    }

    public static void A07(F2j f2j) {
        View viewA00;
        if (!f2j.A06.A0g || (viewA00 = JD8.A00(f2j.A04, "omnipicker_search_bar_tag")) == null) {
            return;
        }
        AbstractC22359AkK.A1A(viewA00, (InputMethodManager) f2j.A0Z.get());
    }

    public static void A08(F2j f2j, User user) {
        GA5 ga5A02 = A02(f2j);
        if (ga5A02 != null) {
            ThreadKey threadKey = f2j.A06.A0O;
            C24750yX.A0G(threadKey, 0);
            GA5.A00(EnumC32523FNz.USER_UNSELECT, null, ga5A02, threadKey, user);
        }
        GRi gRi = f2j.A06;
        String str = user.A17;
        C24750yX.A0G(str, 0);
        if (gRi.A0f) {
            return;
        }
        gRi.A0j = false;
        GRi.A01(gRi);
        ArrayList arrayList = gRi.A0Z;
        Iterator itA0z = C18N.A0z(arrayList);
        while (itA0z.hasNext()) {
            User user2 = (User) C18N.A0o(itA0z);
            if (C24750yX.areEqual(user2.A17, str)) {
                arrayList.remove(user2);
                if (gRi.A0O.A11()) {
                    C32144Ezk c32144Ezk = (C32144Ezk) C273418w.A0D(gRi.A09);
                    c32144Ezk.A07(AbstractC93744aC.A0O(c32144Ezk.A00), "act_group_user_unselected", C24750yX.A03(user2));
                }
                GRi.A03(gRi, false);
                if (!user2.A0A()) {
                    gRi.A02--;
                }
                if (!C2BO.A01(user2)) {
                    gRi.A01--;
                    return;
                } else {
                    if (user2.A0C()) {
                        gRi.A03--;
                        return;
                    }
                    return;
                }
            }
        }
    }

    public static void A09(F2j f2j, User user, int i, int i2) {
        ThreadSummary threadSummaryA00;
        String str;
        ImmutableList<PicSquareUrlWithSize> immutableList;
        PicSquareUrlWithSize picSquareUrlWithSize;
        GA5 ga5A02 = A02(f2j);
        if (ga5A02 != null) {
            GRi gRi = f2j.A06;
            ThreadKey threadKey = gRi.A0O;
            boolean z = gRi.A0g;
            C24750yX.A0G(threadKey, 0);
            GA5.A00(EnumC32523FNz.USER_SELECT, (z && i == i2) ? FNj.SEARCH_OMNIPICKER : FNj.SUGGESTED_OMNIPICKER, ga5A02, threadKey, user);
        }
        GRi gRi2 = f2j.A06;
        if (gRi2.A0f) {
            return;
        }
        gRi2.A0j = false;
        if (!user.A0A()) {
            gRi2.A02++;
        }
        if (gRi2.A0O.A11() && user.A0U < 0 && C18N.A1X(AbstractC165617oR.A0Q(gRi2.A0E), 72339305237905980L)) {
            MailboxFeature mailboxFeatureA0Z = AbstractC22357AkI.A0Z(gRi2.A0D);
            long jA0B = AbstractC22358AkJ.A0B(user);
            String strA0z = AbstractC22353AkE.A0z(user);
            if (strA0z == null) {
                strA0z = "";
            }
            PicSquare picSquareA04 = user.A04();
            if (picSquareA04 == null || (immutableList = picSquareA04.mPicSquareUrlsWithSizes) == null || (picSquareUrlWithSize = (PicSquareUrlWithSize) AbstractC12100Xa.A0V(immutableList)) == null || (str = picSquareUrlWithSize.url) == null) {
                str = "";
            }
            EDK edkA01 = EDK.A01(user, gRi2, 18);
            InterfaceExecutorC879147r interfaceExecutorC879147rA0P = C18N.A0P(mailboxFeatureA0Z, 0);
            MailboxFutureImpl mailboxFutureImplA06 = AbstractC62092re.A06(interfaceExecutorC879147rA0P, edkA01);
            C18P.A1A(mailboxFutureImplA06, interfaceExecutorC879147rA0P, new GxH(mailboxFeatureA0Z, mailboxFutureImplA06, strA0z, str, 1, jA0B), false);
        } else {
            gRi2.A0Z.add(user);
        }
        if (gRi2.A0O.A11()) {
            C32144Ezk c32144Ezk = (C32144Ezk) C273418w.A0D(gRi2.A09);
            c32144Ezk.A07(AbstractC93744aC.A0O(c32144Ezk.A00), "act_group_user_selected", C24750yX.A03(user));
        }
        GRi.A03(gRi2, false);
        GRi.A01(gRi2);
        if (!C2BO.A01(user)) {
            gRi2.A01++;
            return;
        }
        if (user.A0C()) {
            if (gRi2.A03 == 0 && ((threadSummaryA00 = GRi.A00(gRi2)) == null || !threadSummaryA00.A2c)) {
                gRi2.A0j = true;
            }
            gRi2.A03++;
        }
    }

    public static void A0A(F2j f2j, User user, int i, int i2, boolean z) {
        if (!z) {
            A09(f2j, user, i, i2);
        }
        A06(f2j);
        A0B(f2j, f2j.A0C, true);
        f2j.A06.A05();
        if (f2j.A06.A0j && f2j.getContext() != null) {
            LithoView lithoView = f2j.A04;
            String string = f2j.getContext().getString(2132029493);
            C40986JaG c40986JaGA00 = AbstractC40470JFp.A00(null, lithoView, string, AbstractC165627oS.A1X(1, lithoView, string) ? 1 : 0);
            c40986JaGA00.A04(f2j.A0B.B7S());
            c40986JaGA00.A02(f2j.A0B.Ab7());
            View viewRequireViewById = c40986JaGA00.A02.A0C.requireViewById(R.id._name_removed__res_0x7f0b14b8);
            C24750yX.A0K(viewRequireViewById, AbstractC36434HSp.A00(0));
            ((TextView) viewRequireViewById).setGravity(17);
            c40986JaGA00.A01();
        }
        if (z) {
            return;
        }
        f2j.A04.post(f2j.A0Y);
    }

    public static void A0B(F2j f2j, ImmutableList immutableList, boolean z) {
        if (f2j.getContext() != null) {
            f2j.A0D = f2j.A06.A0h;
            f2j.A0C = immutableList;
            LithoView lithoView = f2j.A04;
            Ev0 ev0A05 = C32054EyE.A05(lithoView.A0A);
            FbUserSession fbUserSession = f2j.A00;
            Preconditions.checkNotNull(fbUserSession);
            ev0A05.A2Q(fbUserSession);
            ev0A05.A2Z(immutableList);
            ev0A05.A2a(ImmutableList.copyOf((Collection) f2j.A06.A0Z));
            ev0A05.A2e(z);
            C41321rL c41321rLA0u = ECF.A0u(f2j.A0O);
            FbUserSession fbUserSession2 = f2j.A00;
            Preconditions.checkNotNull(fbUserSession2);
            ev0A05.A01.A1G = c41321rLA0u.A0H(fbUserSession2);
            ev0A05.A02.set(21);
            boolean zA00 = ((C1YA) f2j.A0K.get()).A00();
            C32054EyE c32054EyE = ev0A05.A01;
            c32054EyE.A1F = zA00;
            ev0A05.A2V(f2j.A0U);
            ev0A05.A2S(f2j.A0R);
            ev0A05.A2U(f2j.A0T);
            c32054EyE.A0Q = new EEX(f2j, 13);
            c32054EyE.A0J = f2j.A0W;
            ev0A05.A2P(f2j.A0E);
            ev0A05.A2T(f2j.A0S);
            ev0A05.A2h(f2j.A06.A0g);
            ev0A05.A2d(((C126125wc) f2j.A01.get()).A00.A0T());
            ev0A05.A2i(f2j.A0D);
            InterfaceC36305HNg interfaceC36305HNg = f2j.A0X;
            C32054EyE c32054EyE2 = ev0A05.A01;
            c32054EyE2.A0L = interfaceC36305HNg;
            c32054EyE2.A06 = f2j.A05;
            ev0A05.A2g(!f2j.A06.A0g ? false : Platform.stringIsNullOrEmpty(A03(f2j)));
            ev0A05.A2c(f2j.A06.A0Y);
            ev0A05.A2W(f2j.A0V);
            ev0A05.A2R(f2j.A0Q);
            ev0A05.A2f(!r1.A0Z.isEmpty());
            int iA01 = f2j.A08.A01();
            C32054EyE c32054EyE3 = ev0A05.A01;
            C41731sB c41731sB = ((AbstractC88894Cm) ev0A05).A02;
            c32054EyE3.A0X = c41731sB.A0C(iA01);
            ev0A05.A02.set(5);
            ev0A05.A01.A0V = c41731sB.A0C(f2j.A08.A00());
            ev0A05.A02.set(3);
            GRi gRi = f2j.A06;
            ev0A05.A01.A0r = gRi.A0b;
            ev0A05.A01.A1C = gRi.A08();
            GRi gRi2 = f2j.A06;
            boolean z2 = false;
            if (!gRi2.A0T.A07(gRi2.A0O) && !C2BO.A02(gRi2.A0Z)) {
                int size = gRi2.A0Z.size() + gRi2.A0V.size();
                C273418w.A0G(gRi2.A0F);
                if (size >= C18N.A08(C1CO.A0A(gRi2.A07), 36594238056302686L)) {
                    z2 = true;
                }
            }
            ev0A05.A01.A1B = z2;
            ev0A05.A2Y(f2j.A0B);
            ev0A05.A2X(f2j.A08.A0Y ? C2B8.A0I : C2B8.A0H);
            WorkSyncGroupModelData workSyncGroupModelData = f2j.A06.A04().A08;
            String strA0r = workSyncGroupModelData != null ? AbstractC165617oR.A0r(workSyncGroupModelData.A02) : null;
            C32054EyE c32054EyE4 = ev0A05.A01;
            c32054EyE4.A0d = strA0r;
            GRi gRi3 = f2j.A06;
            c32054EyE4.A0w = C18O.A1T(gRi3.A01);
            c32054EyE4.A0x = gRi3.A03 > 0;
            boolean zA07 = gRi3.A07();
            C32054EyE c32054EyE5 = ev0A05.A01;
            c32054EyE5.A0v = zA07;
            c32054EyE5.A0z = f2j.A06.A0O.A11();
            C44811xz c44811xzA01 = f2j.A07.A01();
            C32054EyE c32054EyE6 = ev0A05.A01;
            c32054EyE6.A07 = c44811xzA01;
            c32054EyE6.A0A = f2j.A06.A0M;
            c32054EyE6.A03 = Pj8.A0u;
            lithoView.A11(ev0A05.A2N());
        }
    }

    public static void A0C(F2j f2j, String str) {
        if (f2j.A05.A0H()) {
            ImmutableList immutableListA02 = f2j.A07.A02();
            C2BJ c2bj = f2j.A05;
            C24750yX.A0G(immutableListA02, 1);
            if (c2bj.A07) {
                C2BJ.A00(c2bj).A02(immutableListA02, str);
            }
            f2j.A07.A0B.clear();
        }
    }

    public static void A0D(F2j f2j, String str) {
        String str2 = f2j.A05.A00;
        boolean zA09 = AbstractC29281Ij.A09(str2);
        boolean zA092 = AbstractC29281Ij.A09(str);
        if (zA09 != zA092) {
            f2j.A07.A03(false);
            A0C(f2j, str2);
        }
        f2j.A06.A06(str);
        if (zA09 && zA092) {
            return;
        }
        boolean z = f2j.A06.A0i;
        C2BJ c2bj = f2j.A05;
        if (z) {
            c2bj.A00 = str;
        } else {
            c2bj.A0F(str);
        }
    }

    @Override // p000X.C62082rd
    public void A1S(Bundle bundle) {
        this.A00 = ECJ.A09(this);
        this.A0B = (MigColorScheme) AbstractC165617oR.A0l(this, 66203);
        this.A02 = AbstractC93734aB.A0L(this.A00, 49244);
        this.A08 = (M4OmnipickerParam) requireArguments().getParcelable("omnipicker_param");
        AbstractC272018e.A05(147745);
        Preconditions.checkNotNull(this.A08);
        AbstractC272018e.A05(99848);
        this.A09 = new C2BO(this.A00, AbstractC93734aB.A1C(requireContext()));
        ThreadKey threadKey = this.A08.A00;
        Preconditions.checkNotNull(threadKey);
        FbUserSession fbUserSession = this.A00;
        Context contextRequireContext = requireContext();
        C2B8 c2b8 = this.A08.A0Y ? C2B8.A0I : C2B8.A0H;
        C18P.A1I(threadKey, fbUserSession);
        GRi gRi = new GRi();
        gRi.A0O = threadKey;
        gRi.A07 = fbUserSession;
        gRi.A04 = contextRequireContext;
        gRi.A0U = c2b8;
        gRi.A0H = AbstractC29061Hl.A00(contextRequireContext, fbUserSession, 99375);
        gRi.A0G = C273318u.A01(contextRequireContext, 99373);
        gRi.A0L = AbstractC29061Hl.A00(contextRequireContext, fbUserSession, 65744);
        gRi.A0D = AbstractC29061Hl.A00(contextRequireContext, fbUserSession, 66406);
        gRi.A0E = AbstractC29061Hl.A02(fbUserSession, 68377);
        gRi.A08 = C273318u.A01(contextRequireContext, 99858);
        gRi.A0K = C273518x.A00(65894);
        C273418w.A0G(C273318u.A01(contextRequireContext, 99848));
        gRi.A0T = new C2BO(fbUserSession, AbstractC93734aB.A1C(contextRequireContext));
        gRi.A0F = C273318u.A01(contextRequireContext, 99186);
        gRi.A09 = C273518x.A00(99932);
        gRi.A0A = AbstractC29061Hl.A02(fbUserSession, 99846);
        gRi.A0B = AbstractC29061Hl.A02(fbUserSession, 99850);
        gRi.A0I = C273518x.A00(67655);
        gRi.A0J = C273318u.A01(contextRequireContext, 99924);
        gRi.A0C = C273318u.A01(contextRequireContext, 66265);
        gRi.A0S = (C33236FmC) AbstractC272018e.A07(contextRequireContext, 99210);
        gRi.A0R = new C34418GQk(contextRequireContext, fbUserSession, c2b8, null);
        gRi.A0V = C18N.A0c();
        gRi.A00 = Integer.MAX_VALUE;
        gRi.A0Z = AnonymousClass001.A0t();
        gRi.A0W = C18N.A0c();
        gRi.A0X = C18N.A0c();
        gRi.A0b = AnonymousClass001.A0x();
        gRi.A0c = AnonymousClass001.A0x();
        LiveData liveDataAU7 = ((E9N) C273418w.A0D(gRi.A0K)).AU7(threadKey);
        gRi.A05 = liveDataAU7;
        gRi.A06 = Transformations.map(liveDataAU7, HKU.A00);
        ((Ffg) C273418w.A0D(gRi.A0B)).A00(new C35611Gvm(gRi));
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A06 = gRi;
        gRi.A06.observe(this, new C34570Gbh(this, 5));
        this.A01 = C271818c.A00(65825);
        if (bundle != null) {
            this.A06.A0Z.addAll(bundle.getParcelableArrayList("picked_user_list_key"));
            this.A06.A0Y = Platform.stringIsNullOrEmpty(bundle.getString("search_text")) ? null : bundle.getString("search_text");
            this.A06.A01 = bundle.getInt("num_group_xac_ineligible_users_selected");
            this.A06.A03 = bundle.getInt("num_xac_users_selected");
            this.A06.A02 = bundle.getInt("num_unconnected_users_selected");
        } else {
            this.A06.A0Z.addAll(requireArguments().getParcelableArrayList("prepicked_users"));
            GRi gRi2 = this.A06;
            gRi2.A02 = 0;
            Iterator itA0z = C18N.A0z(gRi2.A0Z);
            while (itA0z.hasNext()) {
                if (!((User) C18N.A0o(itA0z)).A0A()) {
                    gRi2.A02++;
                }
            }
        }
        ImmutableList immutableList = this.A08.A03;
        if (immutableList != null) {
            this.A06.A0X = immutableList;
        }
        AbstractC272018e.A05(67335);
        C2BJ c2bjA00 = C2B3.A00(getContext(), this.A00, this.A08.A0Y ? C2B8.A0I : C2B8.A0H);
        this.A05 = c2bjA00;
        if (!c2bjA00.A0H()) {
            C2BJ c2bj = this.A05;
            int iOrdinal = this.A08.A01.ordinal();
            c2bj.A0D(iOrdinal != 4 ? iOrdinal != 5 ? iOrdinal != 7 ? iOrdinal != 12 ? EnumC32536FOm.A0G : EnumC32536FOm.A0C : EnumC32536FOm.A0F : EnumC32536FOm.A06 : EnumC32536FOm.A07);
        }
        this.A03 = C271818c.A00(65894);
        this.A07 = ((G8L) C272118f.A01(99747)).A00(requireContext(), this.A08.A0Y ? C2B8.A0I : C2B8.A0H);
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int iA02 = C0DX.A02(546821603);
        LithoView lithoViewA0E = ECH.A0E(this);
        this.A04 = lithoViewA0E;
        ECF.A1L(lithoViewA0E, this.A0B);
        LithoView lithoView = this.A04;
        C0DX.A08(-1070420588, iA02);
        return lithoView;
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        ImmutableList immutableListA0d;
        int iA02 = C0DX.A02(1935225215);
        if (this.A05.A0H()) {
            A0C(this, this.A05.A00);
            C2BJ c2bj = this.A05;
            C4SQ c4sq = C4SQ.A02;
            if (this.A06.A06.getValue() != null) {
                C2BO c2bo = this.A09;
                ThreadSummary threadSummaryA00 = GRi.A00(this.A06);
                ArrayList arrayList = this.A06.A0Z;
                C24750yX.A0I(threadSummaryA00, arrayList);
                ImmutableList immutableListA05 = c2bo.A05(threadSummaryA00);
                ImmutableList immutableListA06 = c2bo.A06(arrayList);
                C1F6 c1f6A17 = ECF.A17();
                c1f6A17.A07(immutableListA05);
                c1f6A17.A07(immutableListA06);
                immutableListA0d = C18N.A0d(c1f6A17.build());
            } else {
                immutableListA0d = null;
            }
            c2bj.A0C(null, c4sq, immutableListA0d, this.A06.A06.getValue() != null ? ECF.A1A(GRi.A00(this.A06)) : null, null, false, ECF.A0f(this.A02).A04(GRi.A00(this.A06)));
        }
        GA5 ga5A02 = A02(this);
        if (ga5A02 != null) {
            ga5A02.A02 = null;
            ga5A02.A00 = null;
        }
        AbstractC22356AkH.A1W(((Ffg) C273418w.A0D(this.A06.A0B)).A07);
        super.onDestroy();
        C0DX.A08(-671887123, iA02);
    }

    @Override // androidx.fragment.app.Fragment
    public void onPause() {
        int iA00 = ECL.A00(this, -355205094);
        super.onPause();
        C0DX.A08(-624380315, iA00);
    }

    @Override // p000X.C62082rd, androidx.fragment.app.Fragment
    public void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        bundle.putParcelableArrayList("picked_user_list_key", this.A06.A0Z);
        bundle.putInt("num_group_xac_ineligible_users_selected", this.A06.A01);
        bundle.putInt("num_unconnected_users_selected", this.A06.A02);
        bundle.putInt("num_xac_users_selected", this.A06.A03);
        String strA03 = A03(this);
        if (Platform.stringIsNullOrEmpty(strA03)) {
            return;
        }
        bundle.putString("search_text", strA03);
    }

    @Override // androidx.fragment.app.Fragment
    public void onStart() {
        int iA02 = C0DX.A02(92560810);
        super.onStart();
        this.A07.A03(true);
        C0DX.A08(-620727403, iA02);
    }

    @Override // androidx.fragment.app.Fragment
    public void onStop() {
        int iA02 = C0DX.A02(1610849676);
        this.A04.A0m();
        super.onStop();
        this.A07.A03(false);
        C0DX.A08(-1177053101, iA02);
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x003c  */
    @Override // p000X.C62082rd, androidx.fragment.app.Fragment
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void onViewCreated(View view, Bundle bundle) {
        super.onViewCreated(view, bundle);
        GA5 ga5A02 = A02(this);
        if (ga5A02 != null) {
            ThreadKey threadKey = this.A06.A0O;
            C24750yX.A0G(threadKey, 0);
            boolean zA1L = threadKey.A1L();
            boolean zEquals = threadKey.equals(ga5A02.A02);
            if (!zA1L || !zEquals) {
                ga5A02.A02 = null;
                ga5A02.A00 = null;
                if (zA1L) {
                    CNO cno = CNO.ONE_PX_IMPRESSION;
                    FO4 fo4 = FO4.OMNIPICKER;
                    FO4 fo42 = ga5A02.A00;
                    String strA0g = C18O.A0g(threadKey);
                    C17700kr c17700kr = C17700kr.A00;
                    C08540Fu c08540FuA0E = C05A.A0E();
                    AbstractC93744aC.A1L(c17700kr, 8, c08540FuA0E);
                    C56332fO c56332fOA0I = ECF.A0I(C18O.A0A(C273418w.A03(ga5A02.A01), C18M.A00(1703)), 98);
                    if (C0JZ.A00(c56332fOA0I)) {
                        c56332fOA0I.A08(cno, "event_type");
                        ESX esx = new ESX();
                        esx.A01(fo4, "surface");
                        ECH.A1D(null, fo42, esx, "section");
                        c56332fOA0I.A09(esx, "surface");
                        ESU esu = new ESU();
                        esu.A07("id", strA0g);
                        c56332fOA0I.A09(esu, "message_thread");
                        ESV esv = new ESV();
                        esv.A06("absolute_position", null);
                        esv.A06("relative_position", null);
                        c56332fOA0I.A09(esv, "ranking");
                        ESW esw = new ESW();
                        esw.A08("user_ids", c17700kr);
                        c56332fOA0I.A09(esw, "recipients");
                        c56332fOA0I.A0C("error_code_description", null);
                        c56332fOA0I.A0F(c08540FuA0E);
                        c56332fOA0I.Beo();
                    }
                }
            }
        }
        GRi gRi = this.A06;
        ((C34665GdJ) C273418w.A0D(gRi.A0J)).A02 = new EXl(gRi, 3);
        GRi.A01(gRi);
    }
}
