package p000X;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.net.ConnectivityManager;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.ProgressBar;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.LifecycleObserver;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.browser.lite.extensions.autofill.base.model.data.contact.ContactEntryModel;
import com.facebook.browser.lite.extensions.autofill.base.model.data.vault.VaultAutofillPaymentItem;
import com.facebook.errorreporting.field.ReportFieldString;
import com.facebook.graphql.query.GraphQlQueryParamSet;
import com.facebook.messaging.aibot.actiondrawer.listener.SendToMetaAiActionDrawerListener;
import com.facebook.messaging.aibot.botpicker.ugcbot.immersive.preview.viewmodel.AiBotImmersivePreviewTabViewModel;
import com.facebook.messaging.aibot.plugins.core.search.decoration.AISearchXmaDecoration;
import com.facebook.messaging.contactstab.FriendsTabFragment;
import com.facebook.messaging.model.messages.Message;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.msys.thread.writewithai.event.WriteWithAiEntryPointEvent;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.widget.listview.EmptyListViewItem;
import com.facebook.xapp.messaging.threadview.model.photo.Photo;
import com.facebook.xapp.messaging.xma.event.OnXmaCtaClicked;
import com.fbpay.w3c.CardDetails;
import com.fbpay.w3c.W3CCardDetail;
import com.mapbox.mapboxsdk.C0424R;
import dalvik.annotation.optimization.NeverInline;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.Timer;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import redex.C$StoreFenceHelper;

/* loaded from: classes9.dex */
public final class L8D extends C0RQ implements Function0 {

    /* renamed from: $t */
    public final int f2651$t;
    public final Object A00;
    public final Object A01;
    public final Object A02;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @NeverInline
    public L8D(int i, Object obj, Object obj2, Object obj3) {
        super(0);
        this.f2651$t = i;
        this.A00 = obj;
        this.A01 = obj2;
        this.A02 = obj3;
    }

    public static Object A00(L8D l8d) {
        Long lA0g;
        C23341B4m c23341B4m = (C23341B4m) l8d.A02;
        D9Z d9z = (D9Z) AbstractC272018e.A05(82351);
        c23341B4m.A0C = d9z;
        if (d9z != null) {
            String str = ((BRU) l8d.A00).A0B;
            String strA00 = AbstractC27678Czn.A00(C23341B4m.A04(c23341B4m).A09);
            if (str != null && (lA0g = AbstractC18180ln.A0g(str)) != null) {
                C62112rg c62112rgA0A = C18O.A0A(D9Z.A00(d9z), AbstractC22351AkC.A00(60));
                if (c62112rgA0A.isSampled()) {
                    AbstractC22352AkD.A1D(c62112rgA0A, "ai_insights_menu_clicked");
                    c62112rgA0A.A6X(AbstractC76793hO.A00(206), lA0g);
                    AbstractC22352AkD.A1E(c62112rgA0A, C18O.A0x(AbstractC22351AkC.A00(558), strA00));
                    c62112rgA0A.A7f(AbstractC22351AkC.A00(2), AbstractC55752eO.A00);
                    c62112rgA0A.Beo();
                }
            }
        }
        C23109AxG c23109AxGA04 = C23341B4m.A04(c23341B4m);
        InterfaceC875145m interfaceC875145m = c23341B4m.A06;
        if (interfaceC875145m == null) {
            C24750yX.A0O("contentViewManager");
            throw C0RU.createAndThrow();
        }
        ThreadKey threadKey = (ThreadKey) l8d.A01;
        BRU bru = (BRU) l8d.A00;
        String str2 = bru.A0B;
        String str3 = bru.A0A;
        C23341B4m.A01(c23341B4m);
        if (str2 != null && str2.length() != 0 && str3 != null && str3.length() != 0) {
            Context context = c23109AxGA04.A01;
            boolean zA00 = AbstractC31971Xk.A00(context);
            C24750yX.A0G(context, 0);
            C22367AkT c22367AkTA00 = AbstractC30195ECn.A00().A00();
            if (zA00) {
                if (c22367AkTA00 != null) {
                    c22367AkTA00.A0O(context, threadKey, str2, str3);
                }
            } else if (c22367AkTA00 != null) {
                C75.A0A.A00(interfaceC875145m, threadKey, str2, str3);
            }
        }
        return C0Es.A00;
    }

    public static Object A01(L8D l8d) {
        C23924BRb c23924BRb = (C23924BRb) l8d.A01;
        if (c23924BRb != null) {
            int i = ((C0BU) l8d.A00).A00;
            AiBotImmersivePreviewTabViewModel aiBotImmersivePreviewTabViewModel = ((C24574Bhz) l8d.A02).A01;
            String str = c23924BRb.A0I;
            if (str != null || (str = c23924BRb.A0D) != null) {
                C27862DAx c27862DAx = (C27862DAx) C273418w.A0D(aiBotImmersivePreviewTabViewModel.A06);
                C2ON c2on = aiBotImmersivePreviewTabViewModel.A01;
                String str2 = c23924BRb.A0D;
                String str3 = c23924BRb.A0H;
                Integer numValueOf = Integer.valueOf(i);
                String str4 = aiBotImmersivePreviewTabViewModel.A07.A06;
                boolean zA04 = AiBotImmersivePreviewTabViewModel.A04(c23924BRb, aiBotImmersivePreviewTabViewModel);
                boolean z = c23924BRb.A0e;
                boolean zA00 = c23924BRb.A00();
                long jA02 = C27862DAx.A02(str);
                long jA01 = C27862DAx.A01(str2);
                if (str2 == null) {
                    str3 = null;
                }
                C27862DAx.A05(c2on, c27862DAx, Long.valueOf(jA02), Long.valueOf(jA01), "preview_screen_shown", str3, str4, C27862DAx.A04(zA04, z, zA00), C18O.A0x("agent_index", AbstractC93754aD.A0s(numValueOf)), 0);
                aiBotImmersivePreviewTabViewModel.A08.add(str);
                if (z) {
                    C81093pf c81093pf = (C81093pf) C273418w.A0D(aiBotImmersivePreviewTabViewModel.A05);
                    String string = aiBotImmersivePreviewTabViewModel.A01.toString();
                    C24750yX.A0G(string, 1);
                    C81093pf.A00(c81093pf).markerStart(283785377, true);
                    C81093pf.A00(c81093pf).markerAnnotate(283785377, "index", i);
                    C81093pf.A06(c81093pf, "entry_point", string, 283785377);
                }
            }
        }
        return C0Es.A00;
    }

    public static Object A02(L8D l8d) {
        Fragment fragment;
        Fragment fragment2;
        String str;
        Fragment fragment3;
        SendToMetaAiActionDrawerListener sendToMetaAiActionDrawerListener = (SendToMetaAiActionDrawerListener) l8d.A02;
        Context context = ((C41681s6) l8d.A00).A0C;
        C24750yX.A0C(context);
        InterfaceC164647mX interfaceC164647mX = ((C131016Ek) ((InterfaceC21908AcS) l8d.A01)).A00;
        if (interfaceC164647mX instanceof C5W2) {
            Fragment fragment4 = sendToMetaAiActionDrawerListener.A00;
            if (fragment4 != null) {
                AbstractC42681u7.A02(null, AbstractC22353AkE.A14(), new C22715AqH(context, interfaceC164647mX, sendToMetaAiActionDrawerListener, (InterfaceC09350Kg) null, 5), LifecycleOwnerKt.getLifecycleScope(fragment4), 2);
            }
        } else if (interfaceC164647mX instanceof C5WZ) {
            C5WZ c5wz = (C5WZ) interfaceC164647mX;
            Photo photoA08 = c5wz.A08();
            if (photoA08 != null && (str = photoA08.A0G) != null && (fragment3 = sendToMetaAiActionDrawerListener.A00) != null) {
                AbstractC42681u7.A02(null, AbstractC22353AkE.A14(), new C29052DmE(context, sendToMetaAiActionDrawerListener, c5wz, str, null, 1), LifecycleOwnerKt.getLifecycleScope(fragment3), 2);
            }
        } else if (interfaceC164647mX instanceof C113955Wf) {
            C113955Wf c113955Wf = (C113955Wf) interfaceC164647mX;
            String strA01 = AbstractC27673Czi.A01(c113955Wf);
            if (strA01 != null && (fragment2 = sendToMetaAiActionDrawerListener.A00) != null) {
                AbstractC42681u7.A02(null, AbstractC22353AkE.A14(), new C29051DmD(context, sendToMetaAiActionDrawerListener, c113955Wf, strA01, null), LifecycleOwnerKt.getLifecycleScope(fragment2), 2);
            }
        } else if ((interfaceC164647mX instanceof C6BT) && (fragment = sendToMetaAiActionDrawerListener.A00) != null) {
            AbstractC42681u7.A02(null, AbstractC22353AkE.A14(), new C22715AqH(context, interfaceC164647mX, sendToMetaAiActionDrawerListener, (InterfaceC09350Kg) null, 4), LifecycleOwnerKt.getLifecycleScope(fragment), 2);
        }
        return C0Es.A00;
    }

    public static Object A03(L8D l8d) {
        C38534IPb c38534IPb = (C38534IPb) l8d.A02;
        C41681s6 c41681s6 = ((C479229a) l8d.A01).A06;
        EnumC32460FLc enumC32460FLc = (EnumC32460FLc) l8d.A00;
        EnumC39900Iwj enumC39900Iwj = c38534IPb.A01;
        float fA00 = 0.0f;
        float[] fArr = new float[0];
        Context context = c41681s6.A0C;
        EnumC39848Ivt enumC39848Ivt = enumC39900Iwj.interactiveSurface;
        if (context != null && enumC39848Ivt != null) {
            AbstractC40582JJy.A04.getValue();
            throw AnonymousClass001.A0R("getInteractiveBackgroundAttrs");
        }
        C24750yX.A0G(enumC32460FLc, 2);
        if (context != null) {
            if (enumC32460FLc.isFirst || enumC32460FLc.isLast) {
                AbstractC40582JJy.A01.A00();
                throw C0RU.createAndThrow();
            }
            fA00 = C0CS.A00(context, 2.0f);
        }
        if (AbstractC47152MdF.A00(AbstractC40582JJy.A00) && enumC39900Iwj == EnumC39900Iwj.A03) {
            Integer num = C0RG.A00;
            if (context != null) {
                C24750yX.A0G(num, 0);
                AbstractC40582JJy.A04.getValue();
                throw AnonymousClass001.A0R("getBorderColorAttrs");
            }
        }
        C37140HjB c37140HjB = new C37140HjB();
        c37140HjB.A01 = fArr;
        c37140HjB.A00 = fA00;
        return c37140HjB;
    }

    public static Object A04(L8D l8d) {
        FbUserSession fbUserSession = (FbUserSession) l8d.A00;
        C62112rg.A0A(AbstractC93754aD.A0K(), "third_party_ai_connected_apps_launch_account_center");
        Fragment fragment = (Fragment) l8d.A02;
        HXU.A00(fragment.requireContext());
        Context contextA0B = AbstractC93734aB.A0B((View) l8d.A01);
        Context contextRequireContext = fragment.requireContext();
        C24750yX.A0G(fbUserSession, 1);
        GPN.A02(contextA0B, AbstractC44889LAi.A00(contextRequireContext, fbUserSession), "META_AI_INFO_CARD", "third_party_link", C05A.A07(AbstractC93754aD.A1b("deeplink_destination", "third_party_link")));
        return C0Es.A00;
    }

    public static Object A05(L8D l8d) {
        C4I3 c4i3;
        JAW jaw = (JAW) l8d.A02;
        synchronized (jaw) {
            C20H c20h = jaw.A05;
            if (c20h != null && (c4i3 = c20h.A06) != null) {
                c4i3.BuR();
            }
            C49535NqC c49535NqC = jaw.A01;
            C2IO.A02(null);
            c49535NqC.A01 = true;
            List list = c49535NqC.A00;
            Iterator it = list.iterator();
            while (it.hasNext()) {
                AbstractC42901uW.A03(null, ((C2OC) it.next()).A00.A01);
            }
            list.clear();
            jaw.A05 = null;
            jaw.A04 = null;
            jaw.A03 = null;
        }
        ((C65182xJ) ((Function1) l8d.A01).invoke(l8d.A00)).A0y();
        return C0Es.A00;
    }

    public static Object A06(L8D l8d) {
        INJ inj = (INJ) l8d.A02;
        C273418w c273418w = (C273418w) l8d.A01;
        C95214d3 c95214d3 = (C95214d3) C273418w.A0D(c273418w);
        String str = inj.A05;
        C35959H8x c35959H8x = (C35959H8x) l8d.A00;
        String str2 = inj.A04;
        if (!c95214d3.A0F(str2)) {
            FbUserSession fbUserSession = inj.A01;
            GraphQlQueryParamSet graphQlQueryParamSetA0U = AbstractC93734aB.A0U();
            C24750yX.A0G(str, 0);
            graphQlQueryParamSetA0U.A06(AbstractC22351AkC.A00(83), str);
            C84793wt c84793wtA00 = C84793wt.A00(C18O.A0F(graphQlQueryParamSetA0U, new C84783ws(C45545Lfh.class, null, "FBDogfoodingAssistantQuickExperimentCheckQuery", null, "fbandroid", null, -1403589267, 0, 173913878L, 173913878L, false, true)).A0N);
            c95214d3.A09(fbUserSession, new C49374Nmy((C4LW) c35959H8x, 11), new C44962LEl((C4LW) c35959H8x, 6), c84793wtA00, str2, C1E5.A01);
        }
        return new C2JO(new HTR(13, c273418w, inj));
    }

    public static Object A07(L8D l8d, int i) {
        switch (i) {
            case 45:
                C8V0 c8v0 = (C8V0) l8d.A02;
                C8V0.A00(c8v0).A0q(((C181488gO) l8d.A01).A03.A0V);
                C45401z8 c45401z8A0Q = AbstractC22357AkI.A0Q(c8v0.A00);
                C24750yX.A0G(l8d.A00, 0);
                C45401z8.A09(c45401z8A0Q, AbstractC165597oP.A00(415), AbstractC165597oP.A00(416));
                break;
            case 46:
                C8V0 c8v02 = (C8V0) l8d.A02;
                C8V0.A00(c8v02).A0i((FbUserSession) l8d.A00, ((C181488gO) l8d.A01).A03.A0V);
                AbstractC22357AkI.A0Q(c8v02.A00).A0C();
                break;
            case 47:
                C5w7 c5w7 = (C5w7) AbstractC165617oR.A0o(l8d.A01);
                AISearchXmaDecoration aISearchXmaDecoration = (AISearchXmaDecoration) l8d.A02;
                FbUserSession fbUserSession = aISearchXmaDecoration.A00;
                Message message = aISearchXmaDecoration.A02.A03;
                C24750yX.A0B(message);
                c5w7.A0L(((C41681s6) l8d.A00).A0C, fbUserSession, message, null, "cta_1");
                break;
            case ReportFieldString.DEFAULT_STRING_FIELD_LENGTH /* 48 */:
                AbstractC42681u7.A02(null, null, new C22434AlY(l8d.A00, l8d.A02, null, 44), LifecycleOwnerKt.getLifecycleScope((LifecycleOwner) l8d.A01), 3);
                break;
            case 49:
                AbstractC42681u7.A02(null, null, new C22434AlY(l8d.A01, l8d.A02, null, 48), LifecycleOwnerKt.getLifecycleScope((LifecycleOwner) l8d.A00), 3);
                break;
            default:
                InterfaceC44543KyP interfaceC44543KyPA0C = ((HTZ) l8d.A00).A0C();
                if (interfaceC44543KyPA0C != null) {
                    AbstractC44810L6p.A1H(C44871L9k.A01, interfaceC44543KyPA0C, l8d.A01);
                }
                ((AbstractC36523HXa) l8d.A02).A01().A01(ECE.A00(53));
                break;
        }
        return C0Es.A00;
    }

    /* JADX WARN: Removed duplicated region for block: B:527:0x00a9  */
    /* JADX WARN: Removed duplicated region for block: B:564:0x016a  */
    /* JADX WARN: Removed duplicated region for block: B:592:0x0255  */
    /* JADX WARN: Removed duplicated region for block: B:596:0x0261  */
    /* JADX WARN: Removed duplicated region for block: B:600:0x0269  */
    /* JADX WARN: Removed duplicated region for block: B:635:0x02c3  */
    /* JADX WARN: Removed duplicated region for block: B:639:0x02cf  */
    /* JADX WARN: Removed duplicated region for block: B:643:0x02d7  */
    /* JADX WARN: Removed duplicated region for block: B:779:0x057d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final void A08() {
        LinkedHashMap linkedHashMapA10;
        Integer num;
        BTN btn;
        Integer num2;
        Integer num3;
        String str;
        String str2;
        Integer num4;
        C40289J8k c40289J8k;
        String str3;
        Object next;
        NG9 ng9 = (NG9) this.A00;
        LJ5 lj5 = (LJ5) ((C03G) this.A02).element;
        BTP btp = (BTP) this.A01;
        int iA04 = AbstractC93754aD.A04(ng9, btp, 0);
        if (lj5 == null) {
            NHD.A02(ng9.A0N, "view.autofillViewStructure cannot be null in detectFormUsingAndroidFramework method");
        } else {
            ng9.A08 = lj5;
            C48213Mw2 c48213Mw2 = ng9.A07;
            C46103LqF c46103LqF = c48213Mw2.A04;
            HashSet hashSetA0y = C18N.A0y(c46103LqF.A0F);
            C99424kh c99424kh = ng9.A0D;
            boolean zA1X = C18N.A1X(c99424kh.A00, 36311728009580359L);
            LinkedHashMap linkedHashMapA102 = C18N.A10();
            List list = lj5.A0A;
            List listUnmodifiableList = Collections.unmodifiableList(list);
            ArrayList<LJ5> arrayListA0y = AbstractC22356AkH.A0y(listUnmodifiableList);
            for (Object obj : listUnmodifiableList) {
                if (((LJ5) obj).A00 > 0) {
                    arrayListA0y.add(obj);
                }
            }
            for (LJ5 lj52 : arrayListA0y) {
                C24750yX.A0F(lj52);
                String strA00 = AbstractC48504N7v.A00(lj52, c99424kh, NMz.A04, hashSetA0y);
                if (strA00 != null) {
                    if (lj52.A07) {
                        C46103LqF c46103LqF2 = c48213Mw2.A04;
                        c46103LqF2.A04 = strA00;
                        c46103LqF2.A01 = lj52;
                    }
                    ((List) AbstractC22361AkM.A0n(strA00, linkedHashMapA102)).add(Mb2.A00(lj52.A04, lj52.A08));
                }
                c48213Mw2.A02.A0A = AbstractC12100Xa.A15(C18N.A13("current-password"), AbstractC48504N7v.A00(lj52, c99424kh, C18N.A13("current-password"), hashSetA0y));
            }
            Map mapA0A = C05A.A0A(linkedHashMapA102);
            Set setKeySet = mapA0A.keySet();
            C24750yX.A0G(setKeySet, 0);
            c46103LqF.A0A = setKeySet;
            List<LJ5> listUnmodifiableList2 = Collections.unmodifiableList(list);
            ArrayList arrayListA0y2 = AbstractC22356AkH.A0y(listUnmodifiableList2);
            for (LJ5 lj53 : listUnmodifiableList2) {
                if (lj53.A00 > 0) {
                    String strValueOf = String.valueOf(lj53.A01);
                    String strA002 = AbstractC48504N7v.A00(lj53, c99424kh, NMz.A04, hashSetA0y);
                    if (strA002 != null) {
                        if (lj53.A07) {
                            c48213Mw2.A04.A05 = zA1X ? strValueOf : null;
                        }
                        arrayListA0y2.add(new BRZ(strValueOf, Mb2.A00(lj53.A04, lj53.A08), strA002, 0));
                    }
                }
            }
            Set setA0x = AbstractC12100Xa.A0x(arrayListA0y2);
            c46103LqF.A0E = zA1X ? setA0x : null;
            if (!zA1X) {
                setA0x = null;
            }
            C48213Mw2 c48213Mw22 = ng9.A07;
            if (c48213Mw22.A0A.A0B) {
                boolean z = true;
                if (AbstractC44813L6s.A1D(ng9.A0D)) {
                    linkedHashMapA10 = C18N.A10();
                    Iterator itA12 = AnonymousClass001.A12(mapA0A);
                    while (itA12.hasNext()) {
                        Map.Entry entryA13 = AnonymousClass001.A13(itA12);
                        if (!((List) entryA13.getValue()).isEmpty()) {
                            AbstractC93754aD.A1Q(entryA13, linkedHashMapA10);
                        }
                    }
                } else {
                    z = false;
                    linkedHashMapA10 = C18N.A10();
                    Iterator itA122 = AnonymousClass001.A12(mapA0A);
                    while (itA122.hasNext()) {
                        Map.Entry entryA132 = AnonymousClass001.A13(itA122);
                        List list2 = (List) entryA132.getValue();
                        if (!(list2 instanceof Collection) || !list2.isEmpty()) {
                            Iterator it = list2.iterator();
                            while (it.hasNext()) {
                                String strA0h = AnonymousClass001.A0h(it);
                                if (strA0h == null || strA0h.length() == 0) {
                                    AbstractC93754aD.A1Q(entryA132, linkedHashMapA10);
                                    break;
                                }
                            }
                        }
                    }
                }
                Set setA0x2 = AbstractC12100Xa.A0x(linkedHashMapA10.keySet());
                C46103LqF c46103LqF3 = c48213Mw22.A04;
                c46103LqF3.A0G = setA0x2;
                if (setA0x != null) {
                    ArrayList arrayListA0t = AnonymousClass001.A0t();
                    for (Object obj2 : setA0x) {
                        String str4 = ((BRZ) obj2).A02;
                        if (z) {
                            if (str4 != null && str4.length() != 0) {
                                arrayListA0t.add(obj2);
                            }
                        } else if (str4 == null || str4.length() == 0) {
                            arrayListA0t.add(obj2);
                        }
                    }
                    c46103LqF3.A0J = AbstractC12100Xa.A0x(arrayListA0t);
                }
                c46103LqF.A0F = AbstractC12100Xa.A0x(hashSetA0y);
            }
        }
        C48213Mw2 c48213Mw23 = ng9.A07;
        if (c48213Mw23.A04.A04 == null) {
            return;
        }
        if (NQJ.A0D(c48213Mw23)) {
            N4Z.A01(ng9, btp, null);
        }
        C99424kh c99424kh2 = ng9.A0D;
        Integer num5 = C0RG.A01;
        if (NQJ.A0E(c48213Mw23, c99424kh2, num5)) {
            MZY mzy = ng9.A0B;
            if (mzy != null) {
                mzy.A00();
            }
            C48213Mw2 c48213Mw24 = ng9.A07;
            if (!NQJ.A0D(c48213Mw24)) {
                C99424kh c99424kh3 = ng9.A0D;
                if ((!AbstractC44813L6s.A1D(c99424kh3) || !NHH.A02(c48213Mw24, c99424kh3)) && !AbstractC48726NNo.A04(ng9)) {
                    N7R.A00(new O7P(ng9));
                    return;
                }
            }
            AbstractC48723NNk.A04(ng9, btp, null);
            if (c48213Mw24.A02.A04 == null) {
                NHE.A00(new C46101LqC(null, null, null, null, null, null, null, null, null, null, AbstractC44813L6s.A0m("selected_field_type", EnumC99524kr.A03.value, N4V.A01(ng9.A07)), false), MHW.A03, ng9, null, "FIRST_FORM_INTERACTION");
                c48213Mw24.A02.A04 = AnonymousClass002.A06();
                ng9.A0D.A00.Ac6(AbstractC99644l3.A0R);
            }
            C99424kh c99424kh4 = ng9.A0D;
            C28471Ev c28471Ev = AbstractC99644l3.A06;
            if (AbstractC44810L6p.A1T(c99424kh4, c28471Ev)) {
                C48213Mw2 c48213Mw25 = ng9.A07;
                if (NQJ.A0H(c48213Mw25, num5) && c48213Mw25.A0A.A0B) {
                    c48213Mw24.A08.A00 = btp;
                    C99424kh c99424kh5 = ng9.A0D;
                    C48213Mw2 c48213Mw26 = ng9.A07;
                    Iterator it2 = NQC.A05(c48213Mw26, c99424kh5).iterator();
                    while (true) {
                        if (it2.hasNext()) {
                            next = it2.next();
                            if (C24750yX.areEqual(((CardDetails) next).A0B, c48213Mw26.A0A.A06)) {
                                break;
                            }
                        } else {
                            next = null;
                            break;
                        }
                    }
                    N4R.A00(ng9, btp, NQ7.A05((CardDetails) next));
                    AbstractC47052MbW.A00(c48213Mw24, null, ng9.A0D, true);
                    AbstractC48723NNk.A03(ng9, btp, C0RG.A0Q, null);
                    return;
                }
            }
            C24750yX.A0G(ng9.A0D, 0);
            Integer num6 = (Integer) btp.A00;
            C24750yX.A0G(num6, 1);
            C48213Mw2 c48213Mw27 = ng9.A07;
            if (!NQJ.A0H(c48213Mw27, num6) || c48213Mw27.A05.A04 != MHL.A03 || !AbstractC44810L6p.A1T(ng9.A0D, c28471Ev)) {
                AbstractC48723NNk.A03(ng9, btp, C0RG.A0S, null);
                return;
            } else if (NMV.A02(ng9)) {
                new LWT(new C49108Nge(ng9, btp), ng9.A0C, 0).A01(new Void[0]);
                return;
            } else {
                AbstractC48723NNk.A03(ng9, btp, C0RG.A0P, null);
                MbA.A00(ng9, C0RG.A0C);
                return;
            }
        }
        N7R.A00(new O7P(ng9));
        AbstractC48723NNk.A04(ng9, btp, null);
        C48213Mw2 c48213Mw28 = ng9.A07;
        boolean z2 = c48213Mw28.A05.A08;
        Set setA08 = NQJ.A08(c48213Mw28);
        EnumC46576MGd enumC46576MGd = c48213Mw28.A03.A01;
        boolean zContains = NQJ.A05(c48213Mw28).contains("cc-number");
        boolean zContains2 = setA08.contains("cc-number");
        C99424kh c99424kh6 = ng9.A0D;
        if (!AbstractC47061Mbf.A00(c48213Mw28, c99424kh6)) {
            num = C0RG.A0D;
        } else if (enumC46576MGd == EnumC46576MGd.A05 || enumC46576MGd == EnumC46576MGd.A07 || enumC46576MGd == EnumC46576MGd.A06) {
            num = C0RG.A0N;
        } else if (setA08.isEmpty()) {
            num = C0RG.A0u;
        } else if (NQJ.A0E(c48213Mw28, c99424kh6, num5)) {
            num = C0RG.A0I;
        } else if (!zContains2) {
            num = zContains ? C0RG.A0K : C0RG.A0H;
        } else if (AbstractC47059Mbd.A00(ng9)) {
            num = C0RG.A0F;
        } else if (c48213Mw28.A05.A04 == MHL.A04 && !z2) {
            num = C0RG.A0E;
        } else if (C48213Mw2.A00(c48213Mw28).isEmpty()) {
            num = C0RG.A0J;
        } else {
            if (NQC.A0A(c48213Mw28, c99424kh6)) {
                btn = new BTN((Integer) null, (DefaultConstructorMarker) null, iA04, iA04, true);
                num2 = (Integer) btn.A00;
                num3 = C0RG.A0F;
                if (num2 != num3) {
                    AbstractC48723NNk.A03(ng9, btp, num3, null);
                    C48213Mw2 c48213Mw29 = ng9.A07;
                    C24750yX.A0G(c48213Mw29, 0);
                    if (NQJ.A08(c48213Mw29).contains("cc-number")) {
                        C46114Lqg c46114Lqg = c48213Mw29.A0O;
                        if (c46114Lqg.A02) {
                            return;
                        }
                        NHE.A00(new C46101LqC(null, null, 0, null, null, null, AbstractC47057Mbb.A00(NQC.A03(C48213Mw2.A00(ng9.A07))), null, null, null, C05A.A0E(), !r3.A05.A06), NQJ.A00(c48213Mw29, ng9.A0D), ng9, null, "DOMAIN_OPTED_OUT");
                        c46114Lqg.A02 = true;
                        return;
                    }
                    return;
                }
                C48213Mw2 c48213Mw210 = ng9.A07;
                C24750yX.A0G(c48213Mw210, 0);
                String strA03 = NQ1.A03(c48213Mw210.A0O.A01);
                if (AbstractC44814L6t.A1V(NQJ.A05(c48213Mw210), NMz.A0G) && strA03 != null) {
                    C46081Lpi c46081Lpi = c48213Mw210.A03;
                    if (!c46081Lpi.A04.contains(strA03)) {
                        c46081Lpi.A04 = AbstractC061104s.A01(strA03, c46081Lpi.A04);
                        NHE.A00(new C46101LqC(null, null, null, null, null, null, null, strA03, null, null, C18O.A0x("meta_pay_account_payment_method_status", String.valueOf(AbstractC44815L6u.A1W(c48213Mw210.A0F))), false), NQJ.A00(c48213Mw210, ng9.A0D), ng9, null, "PAYMENT_AUTOFILL_DOMAIN_REQUEST");
                    }
                }
                C99424kh c99424kh7 = ng9.A0D;
                if (NQJ.A00(c48213Mw28, c99424kh7) != MHW.A03 && c48213Mw28.A02.A05 == null) {
                    ng9.A07.A02.A05 = AnonymousClass002.A06();
                    C48389N2c c48389N2cA00 = N4O.A00(ng9, "FIRST_FORM_INTERACTION", null);
                    c48389N2cA00.A02("selected_field_type", EnumC99524kr.A06.value);
                    AbstractC48422N4k.A00(ng9, c48389N2cA00);
                    C99424kh c99424kh8 = ng9.A0D;
                    c99424kh8.A00.Ac6(AbstractC47622MlR.A02);
                    C28471Ev c28471Ev2 = AbstractC47622MlR.A04;
                    InterfaceC90164Io interfaceC90164Io = c99424kh8.A00;
                    interfaceC90164Io.Ac6(c28471Ev2);
                    interfaceC90164Io.Ac6(AbstractC47622MlR.A03);
                }
                Integer num7 = C0RG.A0I;
                if (num2 == num7) {
                    AbstractC48723NNk.A03(ng9, btp, num7, null);
                    MZY mzy2 = ng9.A0B;
                    if (mzy2 != null) {
                        mzy2.A00();
                        return;
                    }
                    return;
                }
                List<W3CCardDetail> listA00 = C48213Mw2.A00(ng9.A07);
                C24750yX.A0G(listA00, 0);
                LinkedHashSet linkedHashSetA1B = AbstractC165607oQ.A1B();
                for (W3CCardDetail w3CCardDetail : listA00) {
                    if (NQC.A0C(w3CCardDetail)) {
                        str3 = "IAB_AUTOFILL_UNBOUND_CARD_TRUSTED_DEVICE_CHAIN";
                    } else {
                        C24750yX.A0G(w3CCardDetail, 0);
                        String str5 = w3CCardDetail.A04;
                        String str6 = w3CCardDetail.A03;
                        if (str5 != null) {
                            boolean z3 = str5.length() == 0;
                            if (str6 != null) {
                                boolean z4 = str6.length() == 0;
                                if (z3) {
                                    boolean z5 = z4 ? false : true;
                                    str3 = "IAB_AUTOFILL_BINDING_UPDATER";
                                    boolean z6 = (str5 != null && str5.equals("IAB_AUTOFILL_BINDING_UPDATER")) || (str6 != null && str6.equals("IAB_AUTOFILL_BINDING_UPDATER"));
                                    boolean z7 = z3 || (str5 != null && (str5.equals("IAB_AUTOFILL_BINDING_UPDATER") || NQC.A00.contains(str5)));
                                    boolean z8 = z4 || (str6 != null && (str6.equals("IAB_AUTOFILL_BINDING_UPDATER") || NQC.A00.contains(str6)));
                                    if (!z5 || !z6 || !z7 || !z8) {
                                        String str7 = w3CCardDetail.A04;
                                        String str8 = w3CCardDetail.A03;
                                        if (str7 != null) {
                                            boolean z9 = str7.length() == 0;
                                            if (str8 != null) {
                                                boolean z10 = str8.length() == 0;
                                                if (z9) {
                                                    boolean z11 = z10 ? false : true;
                                                    boolean z12 = ((str7 == null || NQC.A01.contains(str7)) && (str8 == null || NQC.A01.contains(str8))) ? false : true;
                                                    boolean z13 = z9 || (str7 != null && (!NQC.A01.contains(str7) || NQC.A00.contains(str7)));
                                                    boolean z14 = z10 || (str8 != null && (!NQC.A01.contains(str8) || NQC.A00.contains(str8)));
                                                    if (!z11 || !z12 || !z13 || !z14 || (((str3 = w3CCardDetail.A04) == null || NQC.A01.contains(str3)) && ((str3 = w3CCardDetail.A03) == null || NQC.A01.contains(str3)))) {
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                    linkedHashSetA1B.add(str3);
                }
                if (linkedHashSetA1B.contains("IAB_AUTOFILL_UNBOUND_CARD_TRUSTED_DEVICE_CHAIN")) {
                    ((MobileConfigUnsafeContext) NOo.A00()).AcD(C1DO.A09, 36311727997521599L);
                }
                C41875Jqv c41875Jqv = ng9.A0H;
                Object obj3 = c41875Jqv.A01;
                if (obj3 != null) {
                    L73 l73 = new L73(33, c41875Jqv, ng9);
                    if ((obj3 instanceof C40289J8k) && (c40289J8k = (C40289J8k) obj3) != null && c40289J8k.A00.A0A) {
                        c40289J8k.A00();
                        l73.invoke();
                    }
                }
                if (!btn.A01) {
                    Integer num8 = num2;
                    if (num2 == null) {
                        NHD.A02(ng9.A0N, "No Prompt reason can't be null");
                        num8 = C0RG.A04;
                    }
                    AbstractC48723NNk.A03(ng9, btp, num8, null);
                    String strA032 = NQ1.A03(c48213Mw28.A0O.A01);
                    C46102LqD c46102LqD = ng9.A07.A0A;
                    if (c46102LqD.A09 || num2 == null) {
                        return;
                    }
                    Map map = c46102LqD.A08;
                    String strA003 = AbstractC47045MbP.A00(num2);
                    LinkedHashMap linkedHashMapA0m = AbstractC44813L6s.A0m(AbstractC10760Rg.A0Z("NO_AUTOFILL_PROMPT_REASON_", strA003), strA003, map);
                    c46102LqD.A08 = linkedHashMapA0m;
                    N4P.A01(ng9, "NO_PROMPT_AUTOFILL_REASONS_FOR_INTERNAL_SETTINGS", linkedHashMapA0m);
                    C48389N2c c48389N2cA002 = N4O.A00(ng9, "NO_PROMPTED_AUTOFILL", null);
                    c48389N2cA002.A08 = strA032;
                    AbstractC48422N4k.A00(ng9, c48389N2cA002);
                    c46102LqD.A09 = true;
                    return;
                }
                C28471Ev c28471Ev3 = AbstractC47622MlR.A01;
                InterfaceC90164Io interfaceC90164Io2 = c99424kh7.A00;
                interfaceC90164Io2.Ac6(c28471Ev3);
                if ((((interfaceC90164Io2.Ac6(AbstractC99644l3.A0G) && c48213Mw28.A05.A05.A01) || (c48213Mw28.A0A.A0B && C18N.A1X(interfaceC90164Io2, 36311728008335157L)) || AbstractC48726NNo.A01(c48213Mw28, c99424kh7)) ? num5 : C0RG.A00) == num5) {
                    Mb4.A00(ng9);
                    Mb5.A00(ng9, btp);
                    return;
                }
                C46102LqD c46102LqD2 = c48213Mw28.A0A;
                Map map2 = c46102LqD2.A07;
                boolean z15 = c46102LqD2.A0B;
                EnumC99524kr enumC99524kr = EnumC99524kr.A06;
                BTN btnA00 = NHG.A00(enumC99524kr, ng9, map2, z15);
                if (!btnA00.A01) {
                    Mb4.A00(ng9);
                    Mb5.A00(ng9, btp);
                    C48213Mw2 c48213Mw211 = ng9.A07;
                    C46102LqD c46102LqD3 = c48213Mw211.A0A;
                    if (c46102LqD3.A09) {
                        return;
                    }
                    Integer num9 = (Integer) btnA00.A00;
                    if (num9 != null) {
                        Map map3 = c46102LqD3.A08;
                        String strA004 = AbstractC47045MbP.A00(num9);
                        c46102LqD3.A08 = AbstractC44813L6s.A0m(AbstractC10760Rg.A0Z("NO_AUTOFILL_PROMPT_REASON_", strA004), strA004, map3);
                    }
                    N4P.A01(ng9, "NO_PROMPT_AUTOFILL_REASONS_FOR_INTERNAL_SETTINGS", c46102LqD3.A08);
                    EnumC99524kr enumC99524krA01 = NNm.A01(c48213Mw211, C0RG.A00);
                    C48389N2c c48389N2cA003 = N4O.A00(ng9, "NO_PROMPTED_AUTOFILL", null);
                    c48389N2cA003.A0A = enumC99524krA01 != null ? enumC99524krA01.value : null;
                    AbstractC48422N4k.A00(ng9, c48389N2cA003);
                    c46102LqD3.A09 = true;
                    return;
                }
                if (NQC.A05(c48213Mw28, c99424kh7).isEmpty()) {
                    num4 = C0RG.A0G;
                } else {
                    if (!c46102LqD2.A0A) {
                        C99424kh c99424kh9 = ng9.A0D;
                        C48213Mw2 c48213Mw212 = ng9.A07;
                        List listA05 = NQC.A05(c48213Mw212, c99424kh9);
                        if (listA05.isEmpty()) {
                            AbstractC48723NNk.A03(ng9, btp, C0RG.A0G, null);
                            return;
                        }
                        C46082Lpj c46082Lpj = c48213Mw212.A05;
                        int iOrdinal = c46082Lpj.A04.ordinal();
                        if (iOrdinal != 1) {
                            str = "PROMPTED_AUTOFILL";
                            if (iOrdinal == iA04 && c46082Lpj.A08) {
                                str = "PROMPTED_RE_OPT_IN";
                            }
                        } else {
                            str = "PROMPTED_PREFETCH";
                        }
                        C48389N2c c48389N2cA004 = N4O.A00(ng9, str, null);
                        c48389N2cA004.A0K = !c46082Lpj.A06;
                        c48389N2cA004.A0A = enumC99524kr.value;
                        c48389N2cA004.A0G = C05A.A04(NPe.A04(c48213Mw212, c99424kh9));
                        AbstractC48422N4k.A00(ng9, c48389N2cA004);
                        Integer num10 = C0RG.A00;
                        N4d.A01(c48213Mw212, new BTK(enumC99524kr, num10, num10), num5);
                        NHD.A00(c48213Mw212, c99424kh9, new BTK(enumC99524kr, num10, num10), btp, ng9.A0N, "showConsolidatedPaymentAutofillPrompt");
                        List listA002 = C48213Mw2.A00(c48213Mw212);
                        C24750yX.A0G(listA002, 0);
                        W3CCardDetail w3CCardDetail2 = (W3CCardDetail) AbstractC12100Xa.A0V(listA002);
                        if (w3CCardDetail2 == null || (str2 = w3CCardDetail2.A05) == null || str2.length() == 0) {
                            ArrayList arrayListA0t2 = AnonymousClass001.A0t();
                            for (Object obj4 : listA05) {
                                if (NQ7.A09((CardDetails) obj4)) {
                                    arrayListA0t2.add(obj4);
                                }
                            }
                            ArrayList arrayListA0t3 = AnonymousClass001.A0t();
                            for (Object obj5 : arrayListA0t2) {
                                CardDetails cardDetails = (CardDetails) obj5;
                                C24750yX.A0G(cardDetails, 1);
                                List list3 = ng9.A07.A06.A02;
                                if (!(list3 instanceof Collection) || !list3.isEmpty()) {
                                    Iterator it3 = list3.iterator();
                                    while (true) {
                                        if (it3.hasNext()) {
                                            if (C24750yX.areEqual(((VaultAutofillPaymentItem) it3.next()).A00.A01, cardDetails.A0B)) {
                                                arrayListA0t3.add(obj5);
                                                break;
                                            }
                                        } else {
                                            break;
                                        }
                                    }
                                }
                            }
                            if (!arrayListA0t2.isEmpty()) {
                                ng9.A0D.A00.Ac6(AbstractC47622MlR.A04);
                                ng9.A0D.A00.Ac6(AbstractC47622MlR.A03);
                            }
                            Mb6.A00(ng9, btp, listA05, true);
                            return;
                        }
                        if (ng9.A07.A05.A00 < 3) {
                            C99424kh c99424kh10 = ng9.A0D;
                            if (C18N.A1X(c99424kh10.A00, 36324788986206104L) || C18N.A1X(c99424kh10.A00, 36324788986271641L)) {
                                C45160LUc c45160LUc = new C45160LUc();
                                c45160LUc.A01 = ng9;
                                c45160LUc.A04 = listA05;
                                MutableLiveData mutableLiveDataA0B = AbstractC22352AkD.A0B(C18P.A0b(ng9.A0D.A00, 36324788986271641L));
                                c45160LUc.A00 = mutableLiveDataA0B;
                                c45160LUc.A02 = new BTK(enumC99524kr, num10, num10, C0RG.A0j);
                                L72 l72 = new L72(c45160LUc, 37);
                                L72 l722 = new L72(c45160LUc, 38);
                                C46138Lrs c46138Lrs = new C46138Lrs();
                                c46138Lrs.A01 = ng9;
                                c46138Lrs.A02 = listA05;
                                c46138Lrs.A03 = l72;
                                c46138Lrs.A04 = l722;
                                c46138Lrs.A00 = mutableLiveDataA0B;
                                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                c45160LUc.A03 = c46138Lrs;
                                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                MTP mtpA00 = AbstractC47066Mbk.A00(ng9, c45160LUc);
                                if (mtpA00 == null) {
                                    AbstractC48723NNk.A03(ng9, btp, C0RG.A08, null);
                                    return;
                                } else {
                                    ng9.A07.A0A.A0A = true;
                                    NMP.A01(enumC99524kr, ng9, mtpA00, null, btp, null);
                                    return;
                                }
                            }
                        }
                        AbstractC48723NNk.A03(ng9, btp, C0RG.A09, null);
                        return;
                    }
                    num4 = C0RG.A0M;
                }
                AbstractC48723NNk.A03(ng9, btp, num4, null);
                return;
            }
            num = C0RG.A0G;
        }
        btn = new BTN(iA04, (Object) num, false);
        num2 = (Integer) btn.A00;
        num3 = C0RG.A0F;
        if (num2 != num3) {
        }
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        Function0 htr;
        C47721Mn6 c47721Mn6;
        ViewGroup viewGroup;
        InterfaceC875945w interfaceC875945w;
        C113955Wf c113955Wf;
        InterfaceC1519178w interfaceC1519178w;
        int i;
        ThreadKey threadKey;
        ThreadKey threadKey2;
        C45401z8 c45401z8A0Q;
        String strA00;
        int i2;
        int i3 = this.f2651$t;
        switch (i3) {
            case 0:
                View view = (View) this.A02;
                view.removeOnAttachStateChangeListener((ViewOnAttachStateChangeListenerC54164QxT) this.A00);
                Object obj = this.A01;
                C24750yX.A0G(obj, 1);
                C5GW.A00(view).A00.remove(obj);
                return C0Es.A00;
            case 1:
                if (((C0BN) this.A00).element) {
                    C101804pE.A01();
                    ((ConnectivityManager) this.A01).unregisterNetworkCallback((ConnectivityManager.NetworkCallback) this.A02);
                }
                return C0Es.A00;
            case 2:
                Object obj2 = LHV.A03;
                Object obj3 = this.A01;
                ConnectivityManager connectivityManager = (ConnectivityManager) this.A00;
                ConnectivityManager.NetworkCallback networkCallback = (ConnectivityManager.NetworkCallback) this.A02;
                synchronized (obj2) {
                    LHV.A04.remove(obj3);
                    if (LHV.A04.isEmpty()) {
                        C101804pE.A01();
                        connectivityManager.unregisterNetworkCallback(networkCallback);
                        LHV.A02();
                        LHV.A03();
                    }
                }
                return C0Es.A00;
            case 3:
                InterfaceC44543KyP interfaceC44543KyP = (InterfaceC44543KyP) this.A02;
                if (interfaceC44543KyP != null) {
                    HTZ htz = (HTZ) this.A01;
                    C36443HSz c36443HSzA0k = AbstractC22355AkG.A0k(htz);
                    C118825ig c118825ig = (C118825ig) this.A00;
                    c36443HSzA0k.A03(c118825ig);
                    AbstractC22353AkE.A1S(htz, c118825ig, c36443HSzA0k, interfaceC44543KyP);
                }
                return C0Es.A00;
            case 4:
            case 5:
            case 6:
            default:
                return A07(this, i3);
            case 7:
                A08();
                return C0Es.A00;
            case 8:
                NG9 ng9 = (NG9) this.A00;
                Integer num = C0RG.A01;
                EnumC99524kr enumC99524kr = EnumC99524kr.A03;
                BTK btk = new BTK(enumC99524kr, num, C0RG.A00);
                BTP btp = (BTP) this.A02;
                AbstractC47034MbE.A00(ng9, btk, btp);
                NNj.A03(ng9, btp);
                N4S.A01((ContactEntryModel) this.A01, ng9, btp);
                NMU.A03(ng9.A07, enumC99524kr);
                return C0Es.A00;
            case 9:
                return A06(this);
            case 10:
                return A03(this);
            case 11:
                return A05(this);
            case 12:
                return AbstractC41741sC.A00((Context) this.A00, new C20G(((JAW) this.A02).A00), (AnonymousClass050) this.A01);
            case 13:
                JAW jaw = (JAW) this.A01;
                C42501K9z c42501K9z = new C42501K9z(new C42499K9x(jaw, (C2JG) this.A02), new C51283OpI(jaw, 0));
                return new C20F(new C49533NqA((C2JG) this.A00), jaw.A01, jaw.A02, c42501K9z, c42501K9z, new C49540NqH(jaw), jaw.A00);
            case 14:
                LBf lBfA00 = LBf.A00(this.A02, 6);
                LiveData liveData = (LiveData) this.A01;
                liveData.observe((LifecycleOwner) this.A00, lBfA00);
                htr = new HTR(38, liveData, lBfA00);
                return new C2JO(htr);
            case 15:
                C37291Hmd c37291Hmd = (C37291Hmd) this.A00;
                c37291Hmd.setMovementMethod(null);
                c37291Hmd.A05 = null;
                c37291Hmd.A07 = null;
                c37291Hmd.A06 = null;
                if (c37291Hmd.A02 != null) {
                    c37291Hmd.getViewTreeObserver().removeOnWindowFocusChangeListener(c37291Hmd.A02);
                    c37291Hmd.A02 = null;
                }
                c37291Hmd.setPrivateImeOptions(null);
                c37291Hmd.setFilters(A0F.A01);
                ((AtomicReference) ((C2JG) this.A01).A00()).set(null);
                return C0Es.A00;
            case 16:
                if (((C1072051u) this.A02).A00 != 0) {
                    ProgressBar progressBar = (ProgressBar) this.A00;
                    if (progressBar.getIndeterminateDrawable() != null) {
                        progressBar.getIndeterminateDrawable().mutate().clearColorFilter();
                    }
                }
                ((ProgressBar) this.A00).setIndeterminateDrawable((Drawable) this.A01);
                return C0Es.A00;
            case 17:
                C45251ym c45251ym = (C45251ym) this.A01;
                C52202Sz c52202Sz = (C52202Sz) this.A02;
                C2TZ.A02(c52202Sz.A08, c52202Sz.A0B, c45251ym, c52202Sz.A0E);
                c52202Sz.A0C.DGg((ViewGroup) this.A00);
                return C0Es.A00;
            case 18:
                C38595IRm c38595IRm = (C38595IRm) this.A02;
                C120855mo c120855mo = c38595IRm.A05;
                if (c120855mo != null) {
                    c120855mo.A00 = (C873844v) this.A01;
                    c120855mo.A01 = new C28035DJg((D53) this.A00);
                }
                htr = new C36442HSy(c38595IRm, 44);
                return new C2JO(htr);
            case 19:
                C2TZ.A02(null, (AbstractC36968HgI) this.A02, (C45251ym) this.A01, (Integer) this.A00);
                return C0Es.A00;
            case 20:
            case 21:
                return ((Function2) this.A01).invoke(this.A00, this.A02);
            case 22:
                if (this.A02 != EnumC25993CMn.A03) {
                    c47721Mn6 = new C47721Mn6((C1075453g) this.A01);
                    ((C58370TBw) AbstractC165617oR.A0o(this.A00)).A00.add(c47721Mn6);
                } else {
                    c47721Mn6 = null;
                }
                htr = new C22532AnB(16, this.A00, c47721Mn6);
                return new C2JO(htr);
            case 23:
                View view2 = (View) this.A00;
                int i4 = AbstractC26631Cgw.A00;
                ViewParent parent = view2.getParent();
                if ((parent instanceof ViewGroup) && (viewGroup = (ViewGroup) parent) != null) {
                    viewGroup.removeView(view2);
                }
                ((Fragment) this.A01).getLifecycle().removeObserver((LifecycleObserver) this.A02);
                return C0Es.A00;
            case 24:
                C1075453g c1075453g = (C1075453g) this.A00;
                Timer timer = new Timer();
                timer.schedule(new C21685AWj((C2JG) this.A01, (C9OW) this.A02), 0L, 200L);
                c1075453g.A01(timer);
                htr = new C22450Alq(c1075453g, 17);
                return new C2JO(htr);
            case 25:
                ((View) this.A00).setVisibility(8);
                EmptyListViewItem emptyListViewItem = (EmptyListViewItem) this.A01;
                emptyListViewItem.setVisibility(0);
                emptyListViewItem.A0G(true);
                Fragment fragment = (Fragment) this.A02;
                AbstractC42681u7.A02(null, null, new C22672ApY(fragment, null, 4), LifecycleOwnerKt.getLifecycleScope(fragment), 3);
                return C0Es.A00;
            case 26:
                FbUserSession fbUserSession = (FbUserSession) this.A02;
                EDp eDp = (EDp) this.A00;
                Context context = ((C41681s6) this.A01).A0C;
                C24750yX.A0C(context);
                FriendsTabFragment friendsTabFragment = eDp.A00;
                if (friendsTabFragment.A04.Baj()) {
                    friendsTabFragment.A04.DA6(new EW0(), C0RG.A0Y, ECE.A00(395));
                }
                AbstractC29061Hl.A04(context, fbUserSession, 99908);
                GRX.A03(fbUserSession, 63);
                return C0Es.A00;
            case 27:
                C137236bs c137236bs = (C137236bs) this.A00;
                String string = ((C146356sR) this.A01).getText().toString();
                AbstractC167517se.A02(c137236bs, new WriteWithAiEntryPointEvent((C70z) this.A02, string, string, 0, string.length(), true));
                return C0Es.A00;
            case 28:
                View view3 = ((Fragment) this.A01).mView;
                if (view3 != null) {
                    ((C168847uw) this.A00).A00(view3);
                }
                return C0Es.A00;
            case 29:
                ((C2JG) this.A00).A01();
                C208349uq c208349uq = (C208349uq) AbstractC272018e.A05(66233);
                Context context2 = ((C2H4) this.A01).A00.A0C;
                C24750yX.A0C(context2);
                c208349uq.A00(context2, null, String.valueOf(((C1512972b) this.A02).A01.A04));
                return C0Es.A00;
            case 30:
                AI7 ai7 = (AI7) this.A02;
                Context context3 = ((C41681s6) this.A00).A0C;
                C24750yX.A0C(context3);
                D8g.A00.A01(context3, ai7.A01, ai7.A02, new C21476AOe(context3, (C0X0) this.A01, ai7), null, CKR.A05, ai7.A06, ai7.A05);
                return C0Es.A00;
            case 31:
                return A02(this);
            case 32:
                interfaceC875945w = ((ANW) this.A02).A03;
                c113955Wf = (C113955Wf) this.A01;
                interfaceC1519178w = (InterfaceC1519178w) ((C186418px) this.A00).A00;
                i = 1;
                interfaceC875945w.Cjl(new OnXmaCtaClicked(interfaceC1519178w, c113955Wf, Integer.valueOf(i)));
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogo /* 33 */:
                interfaceC875945w = ((ANW) this.A02).A03;
                c113955Wf = (C113955Wf) this.A01;
                interfaceC1519178w = (InterfaceC1519178w) ((C186418px) this.A00).A00;
                i = 0;
                interfaceC875945w.Cjl(new OnXmaCtaClicked(interfaceC1519178w, c113955Wf, Integer.valueOf(i)));
                return C0Es.A00;
            case 34:
                AnonymousClass001.A09().post(new RunnableC28787Dgm((C479229a) this.A01, (C57162hE) this.A00, (BsJ) this.A02));
                return null;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginBottom /* 35 */:
                C23341B4m c23341B4m = (C23341B4m) this.A02;
                C27862DAx c27862DAxA03 = C23341B4m.A03(c23341B4m);
                C2ON c2onA01 = C23341B4m.A01(c23341B4m);
                BRU bru = (BRU) this.A00;
                c27862DAxA03.A09(c2onA01, C23341B4m.A04(c23341B4m).A09, bru.A0B, bru.A08, bru.A0A, C23341B4m.A04(c23341B4m).A05.A07, false, false, false);
                C0X0 c0x0BjJ = c23341B4m.A0h.BjJ();
                if (c0x0BjJ != null && c23341B4m.getContext() != null && (threadKey = (ThreadKey) this.A01) != null) {
                    AbstractC27812D5n.A02(c23341B4m.requireContext(), c0x0BjJ, C23341B4m.A02(c23341B4m), threadKey);
                }
                return C0Es.A00;
            case 36:
                return A00(this);
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginRight /* 37 */:
                C23341B4m c23341B4m2 = (C23341B4m) this.A02;
                C0X0 c0x0BjJ2 = c23341B4m2.A0h.BjJ();
                if (c0x0BjJ2 != null && c23341B4m2.getContext() != null && (threadKey2 = (ThreadKey) this.A01) != null) {
                    C23109AxG c23109AxGA04 = C23341B4m.A04(c23341B4m2);
                    String str = ((BRU) this.A00).A0A;
                    C2ON c2onA012 = C23341B4m.A01(c23341B4m2);
                    if (AbstractC44810L6p.A02(str, 1) != 0) {
                        AbstractC27812D5n.A01(c23109AxGA04.A01, c0x0BjJ2, c2onA012, c23109AxGA04.A02, threadKey2, str);
                    }
                }
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginTop /* 38 */:
                if (C24750yX.areEqual(((D5T) this.A01).A00, ((C24820Blx) this.A02).A07)) {
                    ((C2JG) this.A00).A05(OPe.A00);
                }
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiQuickZoomGestures /* 39 */:
                return A01(this);
            case C0424R.styleable.mapbox_MapView_mapbox_uiRotateGestures /* 40 */:
                C23924BRb c23924BRb = (C23924BRb) this.A01;
                if (c23924BRb != null) {
                    AiBotImmersivePreviewTabViewModel aiBotImmersivePreviewTabViewModel = ((C24574Bhz) this.A02).A01;
                    if (c23924BRb.A0e) {
                        C81093pf.A02((C81093pf) C273418w.A0D(aiBotImmersivePreviewTabViewModel.A05), C0RG.A0C, 283785377);
                    }
                }
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiScrollGestures /* 41 */:
                return A04(this);
            case C0424R.styleable.mapbox_MapView_mapbox_uiTiltGestures /* 42 */:
                C24829Bm6 c24829Bm6 = (C24829Bm6) this.A02;
                if (c24829Bm6.A08.isEmpty()) {
                    return null;
                }
                AnonymousClass001.A09().post(new RunnableC28788Dgn((C479229a) this.A01, (C57162hE) this.A00, c24829Bm6));
                return null;
            case C0424R.styleable.mapbox_MapView_mapbox_uiZoomGestures /* 43 */:
                C8V0 c8v0 = (C8V0) this.A02;
                C2J8 c2j8A00 = C8V0.A00(c8v0);
                ThreadSummary threadSummary = ((C181488gO) this.A01).A05;
                c2j8A00.A0m(threadSummary != null ? threadSummary.A0i : null);
                c45401z8A0Q = AbstractC22357AkI.A0Q(c8v0.A00);
                C24750yX.A0G(this.A00, 0);
                strA00 = AbstractC165597oP.A00(627);
                i2 = 628;
                C45401z8.A09(c45401z8A0Q, strA00, AbstractC165597oP.A00(i2));
                return C0Es.A00;
            case 44:
                C181488gO c181488gO = (C181488gO) this.A01;
                ThreadSummary threadSummary2 = c181488gO.A05;
                AbstractC27703D0n.A01(threadSummary2 != null ? threadSummary2.A0i : null, (C113225St) C272118f.A01(68529), c181488gO.A03.A0t);
                c45401z8A0Q = AbstractC22357AkI.A0Q(((C8V0) this.A02).A00);
                C24750yX.A0G(this.A00, 0);
                strA00 = AbstractC165597oP.A00(629);
                i2 = 630;
                C45401z8.A09(c45401z8A0Q, strA00, AbstractC165597oP.A00(i2));
                return C0Es.A00;
        }
    }
}
