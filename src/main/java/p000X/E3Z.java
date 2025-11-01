package p000X;

import android.net.Uri;
import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.errorreporting.field.ReportFieldString;
import com.facebook.litho.LithoView;
import com.facebook.messaging.encryptedbackups.web2mobile.p047ui.fragment.Web2MobileResetFragment;
import com.facebook.messaging.friending.plugins.pymkinboxviewbinders.hscrollitemviewbinder.PeopleYouMayKnowHscrollViewBinderImplementation;
import com.facebook.messaging.games.emojipong.emojipongappjob.EmojiPongLoadAvatarJob;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.montage.viewer.MontageViewerFragment;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxFutureImpl;
import com.google.common.collect.ImmutableList;
import com.mapbox.mapboxsdk.C0424R;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* loaded from: classes6.dex */
public final class E3Z extends C0RQ implements Function1 {

    /* renamed from: $t */
    public final int f1550$t;
    public final Object A00;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public E3Z(Object obj, int i) {
        super(1);
        this.f1550$t = i;
        this.A00 = obj;
    }

    public static E3Z A00(Object obj, int i) {
        return new E3Z(obj, i);
    }

    /* JADX WARN: Removed duplicated region for block: B:528:0x060b  */
    /* JADX WARN: Removed duplicated region for block: B:539:0x0642  */
    @Override // kotlin.jvm.functions.Function1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        Function0 function0;
        LithoView lithoView;
        Runnable ddW;
        BO6 bo6;
        Map mapA0E;
        String strName;
        C23411B7g c23411B7gA0w;
        C23411B7g c23411B7gA0w2;
        String strName2;
        String strName3;
        String strName4;
        C4b5 c4b5A0F;
        Function2 function2;
        Object obj2;
        Function1 function1;
        Object objA0l;
        C4b5 c4b5A0F2;
        Function3 function3;
        Object obj3;
        int i;
        C26939Cm2 c26939Cm2;
        switch (this.f1550$t) {
            case 0:
                Web2MobileResetFragment web2MobileResetFragment = (Web2MobileResetFragment) this.A00;
                AbstractC93754aD.A1J(obj);
                if (obj.equals(C3r.A00)) {
                    Web2MobileResetFragment.A07(web2MobileResetFragment);
                } else if (obj.equals(C3s.A00)) {
                    web2MobileResetFragment.A1g();
                } else if (obj instanceof C3q) {
                    web2MobileResetFragment.A1m(new C22832AsQ(web2MobileResetFragment, 10), new C22832AsQ(web2MobileResetFragment, 11), 2132022235, 2132022234, 2132022233, 2132022229);
                } else {
                    if (!obj.equals(C25682C3t.A00)) {
                        throw C18N.A16();
                    }
                    web2MobileResetFragment.A1g();
                }
                return C0Es.A00;
            case 1:
                List listA0x = AbstractC22355AkG.A0x(obj);
                ArrayList arrayListA0t = AnonymousClass001.A0t();
                for (Object obj4 : listA0x) {
                    BQZ bqz = (BQZ) obj4;
                    Long l = bqz.A06;
                    Long l2 = bqz.A05;
                    if (Math.max(AbstractC93754aD.A0A(l), l2 != null ? l2.longValue() : 0L) > C18P.A0P().now()) {
                        arrayListA0t.add(obj4);
                    }
                }
                return arrayListA0t;
            case 2:
                Function1 function12 = (Function1) obj;
                C24750yX.A0G(function12, 0);
                MailboxFeature mailboxFeature = (MailboxFeature) AbstractC165617oR.A0o(this.A00);
                InterfaceExecutorC879147r interfaceExecutorC879147rA0P = C18N.A0P(mailboxFeature, 0);
                MailboxFutureImpl mailboxFutureImplA04 = AbstractC62092re.A04(interfaceExecutorC879147rA0P);
                C18P.A1A(mailboxFutureImplA04, interfaceExecutorC879147rA0P, C22463Am3.A00(mailboxFeature, mailboxFutureImplA04, 20), false);
                mailboxFutureImplA04.addResultCallback(new C22388Ako(function12, 73));
                return C0Es.A00;
            case 3:
                ThreadKey threadKeyA0V = AbstractC22356AkH.A0V(obj);
                C27809D5j c27809D5j = (C27809D5j) this.A00;
                C273418w.A0E(c27809D5j.A06).execute(new RunnableC28726Dfn(threadKeyA0V, (C1289265n) AbstractC165627oS.A12(c27809D5j.A00, 68269)));
                return C0Es.A00;
            case 4:
                return this.A00;
            case 5:
                C65012wz c65012wz = (C65012wz) obj;
                C24750yX.A0G(c65012wz, 0);
                C27518Cwa c27518Cwa = ((PeopleYouMayKnowHscrollViewBinderImplementation) this.A00).A08;
                String str = c65012wz.A00.A06;
                C24750yX.A0G(str, 0);
                c27518Cwa.A00.A04(Long.parseLong(str), c27518Cwa.A02, AbstractC22355AkG.A0s(c27518Cwa.A01));
                return C0Es.A00;
            case 6:
                C23333B4d c23333B4d = ((C24813Blq) this.A00).A04.A00;
                C23333B4d.A01(EnumC81693qi.A04, c23333B4d);
                C23061AwO c23061AwOA0U = AbstractC22361AkM.A0U(AbstractC22358AkJ.A0D(c23333B4d), c23333B4d.A0C);
                AbstractC22354AkF.A12(c23333B4d.requireContext(), c23061AwOA0U, 2132030356);
                AbstractC22354AkF.A11(c23333B4d.requireContext(), c23061AwOA0U, 2132030355);
                DDF.A01(c23061AwOA0U, c23333B4d.requireContext().getString(2132030354), c23333B4d, 99);
                c23061AwOA0U.A0E(DialogInterfaceOnClickListenerC27907DCv.A00, c23333B4d.requireContext().getString(2132030359));
                c23061AwOA0U.A03();
                return C0Es.A00;
            case 7:
                C23333B4d c23333B4d2 = ((C24813Blq) this.A00).A04.A00;
                C37601jo c37601joA0W = AbstractC22357AkI.A0W(c23333B4d2.A0E);
                if (c23333B4d2.A00 == null) {
                    C18N.A1A();
                    throw C0RU.createAndThrow();
                }
                int iA08 = C18N.A08(C37601jo.A00(c37601joA0W), 36605061371272651L);
                if (iA08 == 1 || iA08 == 2) {
                    c23333B4d2.A0G.A00();
                }
                C23333B4d.A01(EnumC81693qi.A0h, c23333B4d2);
                AbstractC22359AkK.A1C(c23333B4d2);
                return C0Es.A00;
            case 8:
                C23333B4d c23333B4d3 = ((C24813Blq) this.A00).A04.A00;
                c23333B4d3.A04 = C0RG.A0Y;
                C23333B4d.A02(c23333B4d3);
                return C0Es.A00;
            case 9:
                C24813Blq c24813Blq = (C24813Blq) this.A00;
                c24813Blq.A02.A06(null, null, C2KN.A02, C2KO.A0y, C2KS.A0l, C2KL.ONE_PX_IMPRESSION, null, null, null, "pymk_messenger_onboarding_app_launch", AbstractC22355AkG.A0s(c24813Blq.A05));
                return C0Es.A00;
            case 10:
                boolean zA1U = AnonymousClass001.A1U(obj);
                LithoView lithoView2 = ((C25692C4n) this.A00).A03;
                if (lithoView2 != null) {
                    lithoView2.setVisibility(zA1U ? 0 : 4);
                }
                return C0Es.A00;
            case 11:
                InterfaceC30039E6c interfaceC30039E6c = (InterfaceC30039E6c) obj;
                C24750yX.A0G(interfaceC30039E6c, 0);
                if (interfaceC30039E6c instanceof C23963BVc) {
                    C23963BVc c23963BVc = (C23963BVc) interfaceC30039E6c;
                    View view = c23963BVc.A00;
                    C22614AoY c22614AoY = c23963BVc.A01;
                    C25692C4n c25692C4n = (C25692C4n) this.A00;
                    MigColorScheme migColorScheme = c25692C4n.A09;
                    LithoView lithoView3 = null;
                    if (migColorScheme == null) {
                        AbstractC22352AkD.A15();
                        throw C0RU.createAndThrow();
                    }
                    LithoView lithoView4 = c25692C4n.A03;
                    if (lithoView4 != null && lithoView4.getVisibility() == 0) {
                        lithoView3 = c25692C4n.A03;
                    }
                    AbstractC26409Cd0.A00(view, lithoView3, c22614AoY, migColorScheme);
                } else if ((interfaceC30039E6c instanceof DNP) && (c26939Cm2 = ((C25692C4n) this.A00).A06) != null) {
                    MontageViewerFragment.A0a(c26939Cm2.A00, C0RG.A00);
                }
                return C0Es.A00;
            case 12:
                C24675Bjc c24675Bjc = (C24675Bjc) this.A00;
                function1 = c24675Bjc.A06;
                objA0l = C18N.A0l(c24675Bjc.A04.size());
                function1.invoke(objA0l);
                return C0Es.A00;
            case 13:
                c4b5A0F2 = AbstractC165617oR.A0F(obj);
                C25124Bqr c25124Bqr = (C25124Bqr) this.A00;
                function3 = c25124Bqr.A09;
                obj3 = c25124Bqr.A03;
                i = c25124Bqr.A00;
                function3.invoke(obj3, Integer.valueOf(i), c4b5A0F2.A00());
                return C0Es.A00;
            case 14:
                C25124Bqr c25124Bqr2 = (C25124Bqr) this.A00;
                function1 = c25124Bqr2.A06;
                objA0l = c25124Bqr2.A03;
                function1.invoke(objA0l);
                return C0Es.A00;
            case 15:
                C25124Bqr c25124Bqr3 = (C25124Bqr) this.A00;
                function1 = c25124Bqr3.A05;
                objA0l = c25124Bqr3.A02;
                function1.invoke(objA0l);
                return C0Es.A00;
            case 16:
                Collection collection = (Collection) obj;
                C24750yX.A0G(collection, 0);
                Iterable iterable = (Iterable) ((C0MK) this.A00).first;
                ArrayList arrayListA1R = AnonymousClass177.A1R(iterable);
                Iterator it = iterable.iterator();
                while (it.hasNext()) {
                    AbstractC22362AkN.A1V(arrayListA1R, it);
                }
                return AbstractC12100Xa.A0e(arrayListA1R, collection);
            case 17:
                ImmutableList immutableListA01 = ((C25220BsX) this.A00).A04.A01(Integer.MAX_VALUE);
                ArrayList arrayListA1R2 = AnonymousClass177.A1R(immutableListA01);
                Iterator<E> it2 = immutableListA01.iterator();
                while (it2.hasNext()) {
                    AbstractC22362AkN.A1V(arrayListA1R2, it2);
                }
                return arrayListA1R2;
            case 18:
                if (AnonymousClass001.A01(obj) != 0) {
                    ((C2JG) this.A00).A05(C29855Dza.A00);
                }
                return C0Es.A00;
            case 19:
                C24903BnI c24903BnI = (C24903BnI) this.A00;
                long j = C24903BnI.A04;
                function0 = c24903BnI.A01;
                function0.invoke();
                return C0Es.A00;
            case 20:
                function0 = ((C24821Bly) this.A00).A0A;
                function0.invoke();
                return C0Es.A00;
            case 21:
                C22614AoY c22614AoY2 = (C22614AoY) obj;
                C24750yX.A0G(c22614AoY2, 0);
                C24821Bly c24821Bly = (C24821Bly) this.A00;
                c24821Bly.A05.A07(c22614AoY2, false);
                c24821Bly.A03.A07(c24821Bly.A01, c22614AoY2.A06, "PYMK_MESSENGER_INBOX_ALL_COUNT", null, null);
                return C0Es.A00;
            case 22:
                c4b5A0F2 = AbstractC165617oR.A0F(obj);
                C25117Bqk c25117Bqk = (C25117Bqk) this.A00;
                function3 = c25117Bqk.A08;
                obj3 = c25117Bqk.A02;
                i = c25117Bqk.A00;
                function3.invoke(obj3, Integer.valueOf(i), c4b5A0F2.A00());
                return C0Es.A00;
            case 23:
                c4b5A0F = AbstractC165617oR.A0F(obj);
                C25117Bqk c25117Bqk2 = (C25117Bqk) this.A00;
                function2 = c25117Bqk2.A07;
                obj2 = c25117Bqk2.A02;
                function2.invoke(obj2, c4b5A0F.A00());
                return C0Es.A00;
            case 24:
                c4b5A0F = AbstractC165617oR.A0F(obj);
                C25117Bqk c25117Bqk3 = (C25117Bqk) this.A00;
                function2 = c25117Bqk3.A06;
                obj2 = c25117Bqk3.A03;
                function2.invoke(obj2, c4b5A0F.A00());
                return C0Es.A00;
            case 25:
                C25216BsT c25216BsT = (C25216BsT) this.A00;
                c25216BsT.A04.C6W(c25216BsT.A03);
                return C0Es.A00;
            case 26:
                function0 = ((C33I) this.A00).A02;
                function0.invoke();
                return C0Es.A00;
            case 27:
                function0 = ((C33I) this.A00).A03;
                function0.invoke();
                return C0Es.A00;
            case 28:
                function0 = ((C25083BqC) this.A00).A03;
                function0.invoke();
                return C0Es.A00;
            case 29:
                function0 = ((C25083BqC) this.A00).A02;
                function0.invoke();
                return C0Es.A00;
            case 30:
                function0 = ((C25083BqC) this.A00).A01;
                function0.invoke();
                return C0Es.A00;
            case 31:
                InterfaceC30067E7e interfaceC30067E7e = ((C25083BqC) this.A00).A00;
                if (interfaceC30067E7e != null) {
                    interfaceC30067E7e.CeO();
                }
                return C0Es.A00;
            case 32:
                function0 = ((C24834BmB) this.A00).A0A;
                function0.invoke();
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogo /* 33 */:
                C22614AoY c22614AoY3 = (C22614AoY) obj;
                C24750yX.A0G(c22614AoY3, 0);
                C24834BmB c24834BmB = (C24834BmB) this.A00;
                c24834BmB.A04.A07(c22614AoY3, true);
                C27809D5j c27809D5j2 = c24834BmB.A02;
                FbUserSession fbUserSession = c24834BmB.A01;
                String str2 = c22614AoY3.A06;
                int i2 = c24834BmB.A00;
                c27809D5j2.A07(fbUserSession, str2, i2 != 7 ? i2 != 15 ? "PYMK_MESSENGER_INBOX" : "PYMK_MESSENGER_INBOX_ALL_COUNT" : "PYMK_MESSENGER_HIGHLIGHTS_TAB", null, null);
                C26894ClJ c26894ClJ = c24834BmB.A03;
                if (c26894ClJ != null) {
                    PeopleYouMayKnowHscrollViewBinderImplementation peopleYouMayKnowHscrollViewBinderImplementation = c26894ClJ.A00;
                    AbstractC22360AkL.A19(peopleYouMayKnowHscrollViewBinderImplementation.A05);
                    C27518Cwa c27518Cwa2 = peopleYouMayKnowHscrollViewBinderImplementation.A08;
                    C24750yX.A0I(peopleYouMayKnowHscrollViewBinderImplementation.A02, c22614AoY3);
                    c27518Cwa2.A00.A09(c27518Cwa2.A02, AbstractC22355AkG.A0s(c27518Cwa2.A01), Long.parseLong(c22614AoY3.A06));
                }
                return C0Es.A00;
            case 34:
                C24750yX.A0G(obj, 0);
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginBottom /* 35 */:
                c4b5A0F2 = AbstractC165617oR.A0F(obj);
                Bs9 bs9 = (Bs9) this.A00;
                function3 = bs9.A0A;
                obj3 = bs9.A03;
                i = bs9.A00;
                function3.invoke(obj3, Integer.valueOf(i), c4b5A0F2.A00());
                return C0Es.A00;
            case 36:
                Bs9 bs92 = (Bs9) this.A00;
                function1 = bs92.A06;
                objA0l = bs92.A03;
                function1.invoke(objA0l);
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginRight /* 37 */:
                c4b5A0F = AbstractC165617oR.A0F(obj);
                Bs9 bs93 = (Bs9) this.A00;
                function2 = bs93.A08;
                obj2 = bs93.A02;
                function2.invoke(obj2, c4b5A0F.A00());
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginTop /* 38 */:
                C25219BsW c25219BsW = (C25219BsW) this.A00;
                E9V e9v = c25219BsW.A04;
                if (e9v != null) {
                    e9v.CeR(c25219BsW.A02);
                }
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiQuickZoomGestures /* 39 */:
                E9V e9v2 = ((C25219BsW) this.A00).A04;
                if (e9v2 != null) {
                    e9v2.CA3();
                }
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiRotateGestures /* 40 */:
                AbstractC1519679d abstractC1519679d = (AbstractC1519679d) obj;
                HT4 ht4 = abstractC1519679d != null ? (HT4) abstractC1519679d.A03 : null;
                if (ht4 == null) {
                    return new C22571Anq((Map) null, (DefaultConstructorMarker) null, 1, 13);
                }
                HashMap mapA0w = AnonymousClass001.A0w();
                C4GG c4ggA0h = AbstractC93754aD.A0h(ht4, C23406B7b.class, -569459434, -745215860);
                C24750yX.A0C(c4ggA0h);
                while (c4ggA0h.hasNext()) {
                    HT4 ht4A0V = AbstractC93734aB.A0V(c4ggA0h);
                    String strA0t = ht4A0V.A0t(1886157650);
                    String strA0t2 = ht4A0V.A0t(1522122312);
                    if (strA0t != null && strA0t.length() != 0 && strA0t2 != null && strA0t2.length() != 0) {
                        if (mapA0w.containsKey(strA0t)) {
                            List list = (List) mapA0w.get(strA0t);
                            if (list != null) {
                                list.add(strA0t2);
                            }
                        } else {
                            mapA0w.put(strA0t, AbstractC16250gj.A1E(strA0t2));
                        }
                    }
                }
                return new C22571Anq(13, mapA0w);
            case C0424R.styleable.mapbox_MapView_mapbox_uiScrollGestures /* 41 */:
                AbstractC1519679d abstractC1519679d2 = (AbstractC1519679d) obj;
                if (abstractC1519679d2 != null) {
                    bo6 = (BO6) abstractC1519679d2.A03;
                    if (bo6 != null && (c23411B7gA0w2 = bo6.A0w()) != null) {
                        ImmutableList immutableListA0x = AbstractC165607oQ.A0x(c23411B7gA0w2, BO5.class, 1379209310, -375682779);
                        mapA0E = AbstractC22352AkD.A0s(AbstractC93764aE.A03(immutableListA0x));
                        Iterator<E> it3 = immutableListA0x.iterator();
                        while (it3.hasNext()) {
                            HT4 ht42 = (HT4) it3.next();
                            EnumC25972CLs enumC25972CLs = (EnumC25972CLs) ht42.A0h(EnumC25972CLs.UNSET_OR_UNRECOGNIZED_ENUM_VALUE, 359880149);
                            if (enumC25972CLs == null || (strName2 = enumC25972CLs.name()) == null) {
                                strName2 = "";
                            }
                            EnumC25974CLu enumC25974CLu = (EnumC25974CLu) ht42.A0f(EnumC25974CLu.UNSET_OR_UNRECOGNIZED_ENUM_VALUE);
                            if (enumC25974CLu == null || (strName3 = enumC25974CLu.name()) == null) {
                                throw AnonymousClass001.A0O();
                            }
                            ImmutableList immutableListA0x2 = AbstractC165607oQ.A0x(ht42, C23410B7f.class, 1237226061, 1155519493);
                            ArrayList arrayListA1S = AnonymousClass177.A1S(immutableListA0x2);
                            Iterator<E> it4 = immutableListA0x2.iterator();
                            while (it4.hasNext()) {
                                HT4 ht4A0V2 = AbstractC93734aB.A0V(it4);
                                String strA0t3 = ht4A0V2.A0t(38524440);
                                if (strA0t3 == null) {
                                    throw AnonymousClass001.A0O();
                                }
                                ImmutableList immutableListA0x3 = AbstractC165607oQ.A0x(ht4A0V2, C23409B7e.class, 2039195309, 725287313);
                                ArrayList arrayListA1S2 = AnonymousClass177.A1S(immutableListA0x3);
                                Iterator<E> it5 = immutableListA0x3.iterator();
                                while (it5.hasNext()) {
                                    HT4 ht4A0V3 = AbstractC93734aB.A0V(it5);
                                    String strA0t4 = ht4A0V3.A0t(1381589052);
                                    if (strA0t4 == null) {
                                        throw AnonymousClass001.A0P("Required value was null.");
                                    }
                                    EnumC25973CLt enumC25973CLt = (EnumC25973CLt) ht4A0V3.A0h(EnumC25973CLt.UNSET_OR_UNRECOGNIZED_ENUM_VALUE, 562535963);
                                    if (enumC25973CLt == null || (strName4 = enumC25973CLt.name()) == null) {
                                        throw AnonymousClass001.A0P("Required value was null.");
                                    }
                                    String strA0t5 = ht4A0V3.A0t(-1815906495);
                                    if (strA0t5 == null) {
                                        throw AnonymousClass001.A0P("Required value was null.");
                                    }
                                    arrayListA1S2.add(new NGQ(strA0t4, strName4, strA0t5, C17700kr.A00));
                                }
                                arrayListA1S.add(new NGJ(strA0t3, arrayListA1S2));
                            }
                            ImmutableList immutableListA0x4 = AbstractC165607oQ.A0x(ht42, C23408B7d.class, -1653892916, 1349788626);
                            HashMap mapA0w2 = AnonymousClass001.A0w();
                            Iterator<E> it6 = immutableListA0x4.iterator();
                            while (it6.hasNext()) {
                                HT4 ht43 = (HT4) it6.next();
                                String strA0t6 = ht43.A0t(1789384778);
                                String str3 = "";
                                if (strA0t6 == null) {
                                    strA0t6 = "";
                                }
                                String strA0t7 = ht43.A0t(1621884060);
                                if (strA0t7 != null) {
                                    str3 = strA0t7;
                                }
                                mapA0w2.put(strA0t6, str3);
                            }
                            mapA0E.put(strName2, new NGR(strName3, mapA0w2, arrayListA1S, System.currentTimeMillis()));
                        }
                    }
                    List<BO5> listA0x2 = (bo6 != null || (c23411B7gA0w = bo6.A0w()) == null) ? C17700kr.A00 : AbstractC165607oQ.A0x(c23411B7gA0w, BO5.class, 1379209310, -375682779);
                    LinkedHashMap linkedHashMapA10 = C18N.A10();
                    for (BO5 bo5 : listA0x2) {
                        if (bo5.A0w() != null) {
                            EnumC25972CLs enumC25972CLs2 = (EnumC25972CLs) bo5.A0h(EnumC25972CLs.UNSET_OR_UNRECOGNIZED_ENUM_VALUE, 359880149);
                            if (enumC25972CLs2 == null || (strName = enumC25972CLs2.name()) == null) {
                                throw AnonymousClass001.A0O();
                            }
                            C23407B7c c23407B7cA0w = bo5.A0w();
                            linkedHashMapA10.put(strName, c23407B7cA0w != null ? AbstractC165607oQ.A0H(c23407B7cA0w, C23405B7a.class, -277358451, 58295399) : null);
                        }
                    }
                    return new BTQ(mapA0E, linkedHashMapA10);
                }
                bo6 = null;
                mapA0E = C05A.A0E();
                if (bo6 != null) {
                }
                LinkedHashMap linkedHashMapA102 = C18N.A10();
                while (r6.hasNext()) {
                }
                return new BTQ(mapA0E, linkedHashMapA102);
            case C0424R.styleable.mapbox_MapView_mapbox_uiTiltGestures /* 42 */:
                C667330b c667330b = (C667330b) this.A00;
                c667330b.A0b = (String) obj;
                lithoView = c667330b.A09;
                if (lithoView != null) {
                    ddW = new DdV(c667330b);
                    lithoView.post(ddW);
                }
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiZoomGestures /* 43 */:
                C667330b c667330b2 = (C667330b) this.A00;
                c667330b2.A0b = null;
                lithoView = c667330b2.A09;
                if (lithoView != null) {
                    ddW = new DdW(c667330b2);
                    lithoView.post(ddW);
                }
                return C0Es.A00;
            case 44:
                C196369Nf c196369Nf = (C196369Nf) this.A00;
                c196369Nf.A04.CF9(c196369Nf.A00, c196369Nf.A07);
                return C0Es.A00;
            case 45:
            case 47:
                AbstractC1519679d abstractC1519679d3 = (AbstractC1519679d) this.A00;
                if (abstractC1519679d3 != null) {
                    return abstractC1519679d3.A03;
                }
                return null;
            case 46:
                String str4 = (String) obj;
                if (str4 != null) {
                    EmojiPongLoadAvatarJob emojiPongLoadAvatarJob = (EmojiPongLoadAvatarJob) this.A00;
                    Uri uriA0F = AbstractC93734aB.A0F(str4);
                    if (!AbstractC22359AkK.A1Y(C2CI.A00().A0A().A0D(uriA0F).BAr())) {
                        ((InterfaceC164697mc) C273418w.A0D(emojiPongLoadAvatarJob.A01)).CiL(uriA0F, AbstractC22352AkD.A0G(AbstractC165607oQ.A0E()), EmojiPongLoadAvatarJob.A02);
                    }
                }
                return C0Es.A00;
            case ReportFieldString.DEFAULT_STRING_FIELD_LENGTH /* 48 */:
                C24609BiY c24609BiY = (C24609BiY) this.A00;
                C27776D3o c27776D3oA0c = AbstractC22359AkK.A0c();
                FbUserSession fbUserSession2 = c24609BiY.A00;
                Integer num = C0RG.A01;
                c27776D3oA0c.A01(fbUserSession2, num, num);
                function0 = c24609BiY.A04;
                function0.invoke();
                return C0Es.A00;
            default:
                AbstractC22359AkK.A0c().A01(((C24609BiY) this.A00).A00, C0RG.A01, C0RG.A0C);
                return C0Es.A00;
        }
    }
}
