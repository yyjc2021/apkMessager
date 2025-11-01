package p000X;

import android.content.Context;
import android.os.Parcelable;
import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.errorreporting.field.ReportFieldString;
import com.facebook.litho.LithoView;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.settings.mesettings.surface.MessengerMePreferenceActivity;
import com.facebook.messaging.settings.plugins.iadrawer.drawerheader.MeSettingsDrawerHeaderImplementation;
import com.facebook.messaging.sharedalbum.bottomsheet.SharedAlbumBottomSheetFragment;
import com.facebook.messaging.sharedalbum.model.MediaResourceList;
import com.facebook.messaging.sharedalbum.model.SharedAlbumArgs;
import com.facebook.messaging.sharedalbum.viewstate.SharedAlbumsViewState;
import com.facebook.messaging.sharedcontent.plugins.advancedcryptofiles.tabcontent.AdvancedCryptoSharedFilesTabContentImplementation;
import com.facebook.mig.bottomsheet.MigBottomSheetDialogFragment;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.user.model.Name;
import com.facebook.user.model.User;
import com.google.common.collect.ImmutableList;
import com.mapbox.mapboxsdk.C0424R;
import java.util.AbstractCollection;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import redex.C$StoreFenceHelper;

/* renamed from: X.AnK */
/* loaded from: classes6.dex */
public final class C22540AnK extends C0RQ implements Function1 {

    /* renamed from: $t */
    public final int f960$t;
    public final Object A00;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C22540AnK(Object obj, int i) {
        super(1);
        this.f960$t = i;
        this.A00 = obj;
    }

    public static C49332Fj A00(Object obj, int i) {
        return new C49332Fj(new C22540AnK(obj, i));
    }

    public static C22540AnK A01(Object obj, int i) {
        return new C22540AnK(obj, i);
    }

    private final void A02(SharedAlbumsViewState sharedAlbumsViewState) {
        String str;
        B5R b5r = (B5R) this.A00;
        C24750yX.A0F(sharedAlbumsViewState);
        LithoView lithoView = b5r.A02;
        if (lithoView != null) {
            FbUserSession fbUserSession = b5r.A00;
            if (fbUserSession == null) {
                str = "fbUserSession";
            } else {
                MigColorScheme migColorSchemeA0o = AbstractC165627oS.A0o(b5r.A06);
                C27000CnC c27000CnC = b5r.A04;
                if (c27000CnC != null) {
                    C24750yX.A0J(sharedAlbumsViewState, migColorSchemeA0o);
                    C24423BfY c24423BfY = new C24423BfY();
                    c24423BfY.A00 = fbUserSession;
                    c24423BfY.A02 = sharedAlbumsViewState;
                    c24423BfY.A03 = migColorSchemeA0o;
                    c24423BfY.A01 = c27000CnC;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    lithoView.A10(c24423BfY);
                    return;
                }
                str = "listener";
            }
            C24750yX.A0O(str);
            throw C0RU.createAndThrow();
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:289:0x0196, code lost:
    
        if (r2 != null) goto L308;
     */
    /* JADX WARN: Code restructure failed: missing block: B:415:0x062a, code lost:
    
        if (r6 == null) goto L416;
     */
    @Override // kotlin.jvm.functions.Function1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        Function1 function1;
        Object obj2;
        Function0 function0;
        boolean z;
        String str;
        AbstractCollection abstractCollectionA0t;
        AbstractCollection abstractCollection;
        C0WC c0wc;
        Object value;
        BTC btc;
        C24741Bkg c24741Bkg;
        String str2;
        Integer num;
        LithoView lithoViewA1d;
        C24796BlZ c24796BlZA06;
        SharedAlbumBottomSheetFragment sharedAlbumBottomSheetFragment;
        Integer num2;
        switch (this.f960$t) {
            case 0:
                Bs7 bs7 = (Bs7) this.A00;
                function1 = bs7.A0B;
                obj2 = bs7.A08;
                function1.invoke(obj2);
                return C0Es.A00;
            case 1:
                C112665Pu c112665Pu = (C112665Pu) obj;
                C24750yX.A0G(c112665Pu, 0);
                Bs7 bs72 = (Bs7) this.A00;
                bs72.A06.A00(Integer.valueOf(c112665Pu.A00().getAction() == 0 ? bs72.A02 : bs72.A00));
                return false;
            case 2:
                Bs7 bs73 = (Bs7) this.A00;
                bs73.A06.A00(Integer.valueOf(bs73.A00));
                return C0Es.A00;
            case 3:
                C30246EEu c30246EEu = (C30246EEu) obj;
                InterfaceC36423HSd interfaceC36423HSd = (InterfaceC36423HSd) this.A00;
                if (c30246EEu != null) {
                    return EEv.A01(interfaceC36423HSd, c30246EEu);
                }
                throw AnonymousClass001.A0O();
            case 4:
                function0 = ((C24638Bj1) this.A00).A03;
                function0.invoke();
                return C0Es.A00;
            case 5:
                InterfaceC89114Dn interfaceC89114Dn = (InterfaceC89114Dn) obj;
                C24750yX.A0G(interfaceC89114Dn, 0);
                if (interfaceC89114Dn.BeV() == C21n.A04) {
                    EWE ewe = (EWE) this.A00;
                    if (ewe.A06 == C0RG.A01) {
                        ewe.A06 = null;
                        EWE.A01(null, ewe);
                    }
                }
                return C0Es.A00;
            case 6:
                InterfaceC89114Dn interfaceC89114Dn2 = (InterfaceC89114Dn) obj;
                C24750yX.A0G(interfaceC89114Dn2, 0);
                if (interfaceC89114Dn2.BeV() == C21n.A04) {
                    EWF ewf = (EWF) this.A00;
                    if (ewf.A06 == C0RG.A01) {
                        ewf.A06 = null;
                        EWF.A01(ewf);
                    }
                }
                return C0Es.A00;
            case 7:
                function0 = ((C24420BfV) this.A00).A03;
                function0.invoke();
                return C0Es.A00;
            case 8:
                C27484Cvt c27484Cvt = (C27484Cvt) obj;
                C24750yX.A0G(c27484Cvt, 0);
                C23323B3s c23323B3s = (C23323B3s) this.A00;
                String strA00 = c27484Cvt.A00();
                C23145Axw c23145Axw = (C23145Axw) c23323B3s.A07.getValue();
                String strA002 = C23145Axw.A00(AbstractC93744aC.A0r(strA00));
                int i = 0;
                while (true) {
                    if (i >= strA002.length()) {
                        z = true;
                    } else if (Character.isDigit(strA002.charAt(i))) {
                        i++;
                    } else {
                        z = false;
                    }
                }
                str = "_phoneContacts";
                if (!AbstractC18130li.A0Q(strA00)) {
                    ImmutableList immutableList = c23145Axw.A00;
                    if (!z) {
                        if (immutableList != null) {
                            abstractCollectionA0t = AnonymousClass001.A0t();
                            Iterator<E> it = immutableList.iterator();
                            while (it.hasNext()) {
                                Object next = it.next();
                                if (AbstractC18130li.A0V(((C23951BSo) next).A01, strA00, true)) {
                                    abstractCollectionA0t.add(next);
                                }
                            }
                            abstractCollection = abstractCollectionA0t;
                            c0wc = c23145Axw.A03;
                            do {
                                value = c0wc.getValue();
                                btc = (BTC) value;
                            } while (!c0wc.AH4(value, new BTC(AbstractC07670Bu.A00(abstractCollection), btc.A01, btc.A00)));
                        }
                        C24750yX.A0O(str);
                        throw C0RU.createAndThrow();
                    }
                    if (immutableList != null) {
                        abstractCollectionA0t = AnonymousClass001.A0t();
                        Iterator<E> it2 = immutableList.iterator();
                        while (it2.hasNext()) {
                            Object next2 = it2.next();
                            C23951BSo c23951BSo = (C23951BSo) next2;
                            if ((!AbstractC18130li.A0Q(strA002) && AbstractC18130li.A0V(c23951BSo.A03, strA002, false)) || AbstractC18130li.A0V(c23951BSo.A02, strA00, false)) {
                                abstractCollectionA0t.add(next2);
                            }
                        }
                        abstractCollection = abstractCollectionA0t;
                        c0wc = c23145Axw.A03;
                        do {
                            value = c0wc.getValue();
                            btc = (BTC) value;
                        } while (!c0wc.AH4(value, new BTC(AbstractC07670Bu.A00(abstractCollection), btc.A01, btc.A00)));
                    }
                    C24750yX.A0O(str);
                    throw C0RU.createAndThrow();
                }
                abstractCollectionA0t = c23145Axw.A00;
                break;
                return C0Es.A00;
            case 9:
                C24750yX.A0G(obj, 0);
                C23323B3s c23323B3s2 = (C23323B3s) this.A00;
                c23323B3s2.A07.getValue();
                c23323B3s2.requireContext();
                return C0Es.A00;
            case 10:
                C24750yX.A0G(obj, 0);
                ((C23145Axw) ((C23323B3s) this.A00).A07.getValue()).A02.add(obj);
                return C0Es.A00;
            case 11:
                c24741Bkg = (C24741Bkg) this.A00;
                function1 = c24741Bkg.A07;
                obj2 = c24741Bkg.A04;
                function1.invoke(obj2);
                return C0Es.A00;
            case 12:
                c24741Bkg = (C24741Bkg) this.A00;
                function1 = c24741Bkg.A05;
                obj2 = c24741Bkg.A04;
                function1.invoke(obj2);
                return C0Es.A00;
            case 13:
                C24741Bkg c24741Bkg2 = (C24741Bkg) this.A00;
                function1 = c24741Bkg2.A06;
                obj2 = ((C23951BSo) c24741Bkg2.A04.A01).A03;
                function1.invoke(obj2);
                return C0Es.A00;
            case 14:
                function0 = ((C24546BhX) this.A00).A04;
                function0.invoke();
                return C0Es.A00;
            case 15:
                function0 = ((C24546BhX) this.A00).A03;
                function0.invoke();
                return C0Es.A00;
            case 16:
                C03R c03r = (C03R) obj;
                C24750yX.A0G(c03r, 0);
                List<C123255rC> list = (List) c03r.first;
                boolean zBooleanValue = ((Boolean) c03r.second).booleanValue();
                C122855qP c122855qP = (C122855qP) this.A00;
                C122915qV c122915qV = (C122915qV) c122855qP.A03.A00.get();
                C122915qV.A01(c122915qV).markerPoint(628361321, 999, "load_from_msys_end");
                C122915qV.A01(c122915qV).markerPoint(628361321, 999, "write_to_cache_start");
                C122915qV.A00(c122915qV).now();
                c122855qP.A05.clear();
                for (C123255rC c123255rC : list) {
                    C123265rE c123265rE = (C123265rE) c122855qP.A01.A00.get();
                    C24750yX.A0G(c123255rC, 0);
                    User user = c123255rC.A02;
                    C186438pz c186438pz = c123255rC.A00;
                    LinkedHashSet linkedHashSet = new LinkedHashSet();
                    Name name = user.A0a;
                    List listA00 = C123265rE.A00(name.firstName);
                    if (listA00 != null) {
                        linkedHashSet.addAll(listA00);
                    }
                    List listA002 = C123265rE.A00(name.lastName);
                    if (listA002 != null) {
                        linkedHashSet.addAll(listA002);
                    }
                    List listA003 = C123265rE.A00(name.displayName);
                    if (listA003 != null) {
                        linkedHashSet.addAll(listA003);
                    }
                    String str3 = user.A1O;
                    List listA004 = C123265rE.A00(str3);
                    if (listA004 != null) {
                        linkedHashSet.addAll(listA004);
                    }
                    String str4 = c186438pz.A01;
                    List listA005 = C123265rE.A00(str4);
                    if (listA005 != null) {
                        linkedHashSet.addAll(listA005);
                    }
                    String str5 = name.firstName;
                    if (str5 != null) {
                        String lowerCase = str5.toLowerCase(Locale.ROOT);
                        C24750yX.A0C(lowerCase);
                        linkedHashSet.add(lowerCase);
                    }
                    String str6 = name.lastName;
                    if (str6 != null) {
                        String lowerCase2 = str6.toLowerCase(Locale.ROOT);
                        C24750yX.A0C(lowerCase2);
                        linkedHashSet.add(lowerCase2);
                    }
                    String str7 = name.displayName;
                    if (str7 != null) {
                        String lowerCase3 = str7.toLowerCase(Locale.ROOT);
                        C24750yX.A0C(lowerCase3);
                        linkedHashSet.add(lowerCase3);
                    }
                    if (str3 != null) {
                        linkedHashSet.add(C24750yX.A04(str3));
                    }
                    if (str4 != null) {
                        linkedHashSet.add(C24750yX.A04(str4));
                    }
                    String str8 = c186438pz.A00;
                    if (str8 != null) {
                        String lowerCase4 = str8.toLowerCase(Locale.ROOT);
                        C24750yX.A0C(lowerCase4);
                        linkedHashSet.add(lowerCase4);
                    }
                    if (((C41321rL) c123265rE.A00.A00.get()).A05() && (str2 = user.A1S) != null) {
                        Locale locale = Locale.ROOT;
                        String lowerCase5 = str2.toLowerCase(locale);
                        C24750yX.A0C(lowerCase5);
                        linkedHashSet.add(lowerCase5);
                        String lowerCase6 = str2.toLowerCase(locale);
                        C24750yX.A0C(lowerCase6);
                        linkedHashSet.add(AbstractC10760Rg.A0N(lowerCase6, '@'));
                    }
                    Iterator it3 = linkedHashSet.iterator();
                    while (it3.hasNext()) {
                        c122855qP.A05.A54((String) it3.next(), c123255rC);
                    }
                }
                C122915qV c122915qV2 = (C122915qV) c122855qP.A03.A00.get();
                int size = list.size();
                C122915qV.A01(c122915qV2).markerPoint(628361321, 999, "write_to_cache_end");
                C122915qV.A01(c122915qV2).markerAnnotate(628361321, 999, "contact_count", size);
                C122915qV.A01(c122915qV2).markerEnd(628361321, 999, (short) 2);
                C122915qV.A00(c122915qV2).now();
                C122915qV.A00(c122915qV2).now();
                C122875qR c122875qR = c122855qP.A04;
                c122875qR.A05 = zBooleanValue;
                c122875qR.A04 = ((InterfaceC17960lN) c122875qR.A01.A00.get()).now();
                c122855qP.A06 = C0RG.A01;
                list.size();
                return C0Es.A00;
            case 17:
                C03R c03r2 = (C03R) obj;
                C24750yX.A0G(c03r2, 0);
                List<C123125qv> list2 = (List) c03r2.first;
                boolean zBooleanValue2 = ((Boolean) c03r2.second).booleanValue();
                C122925qY c122925qY = (C122925qY) this.A00;
                C122915qV c122915qV3 = (C122915qV) c122925qY.A01.A00.get();
                C122915qV.A01(c122915qV3).markerPoint(628361321, 998, "load_from_msys_end");
                C122915qV.A01(c122915qV3).markerPoint(628361321, 998, "write_to_cache_start");
                C122915qV.A00(c122915qV3).now();
                c122925qY.A05.clear();
                for (C123125qv c123125qv : list2) {
                    C23951BSo c23951BSo2 = c123125qv.A01;
                    AbstractC165617oR.A19(c122925qY.A02, c23951BSo2, 0);
                    LinkedHashSet linkedHashSetA1B = AbstractC165607oQ.A1B();
                    String str9 = c23951BSo2.A02;
                    List listA006 = C123135qw.A00(str9);
                    if (listA006 != null) {
                        linkedHashSetA1B.addAll(listA006);
                    }
                    String str10 = c23951BSo2.A01;
                    List listA007 = C123135qw.A00(str10);
                    if (listA007 != null) {
                        linkedHashSetA1B.addAll(listA007);
                    }
                    String str11 = c23951BSo2.A03;
                    List listA008 = C123135qw.A00(str11);
                    if (listA008 != null) {
                        linkedHashSetA1B.addAll(listA008);
                    }
                    List listA009 = C123135qw.A00(c23951BSo2.A00);
                    if (listA009 != null) {
                        linkedHashSetA1B.addAll(listA009);
                    }
                    if (str9 != null) {
                        linkedHashSetA1B.add(C24750yX.A04(str9));
                    }
                    if (str10 != null) {
                        linkedHashSetA1B.add(C24750yX.A04(str10));
                    }
                    if (str11 != null) {
                        linkedHashSetA1B.add(C24750yX.A04(str11));
                    }
                    Iterator it4 = linkedHashSetA1B.iterator();
                    while (it4.hasNext()) {
                        c122925qY.A05.A54(AnonymousClass001.A0h(it4), c123125qv);
                    }
                }
                C122915qV c122915qV4 = (C122915qV) c122925qY.A01.A00.get();
                int size2 = list2.size();
                C122915qV.A00(c122915qV4).now();
                C122915qV.A01(c122915qV4).markerPoint(628361321, 998, "write_to_cache_end");
                C122915qV.A01(c122915qV4).markerAnnotate(628361321, 998, "thread_count", size2);
                C122915qV.A01(c122915qV4).markerEnd(628361321, 998, (short) 2);
                C122915qV.A00(c122915qV4).now();
                C122875qR c122875qR2 = c122925qY.A04;
                c122875qR2.A05 = zBooleanValue2;
                c122875qR2.A04 = ((InterfaceC17960lN) c122875qR2.A01.A00.get()).now();
                c122925qY.A06 = C0RG.A01;
                return C0Es.A00;
            case 18:
                ((C24422BfX) this.A00).A03.invoke(AbstractC22355AkG.A0P(obj).A00());
                return C0Es.A00;
            case 19:
                View view = (View) obj;
                C24750yX.A0G(view, 0);
                AbstractC272018e.A05(148076);
                Context contextA0B = AbstractC93734aB.A0B(view);
                AbstractC10200Or.A09(contextA0B, C18N.A0E(contextA0B, MessengerMePreferenceActivity.class));
                return C0Es.A00;
            case 20:
                View view2 = (View) obj;
                C24750yX.A0G(view2, 0);
                GAX gax = (GAX) AbstractC272018e.A05(101292);
                MeSettingsDrawerHeaderImplementation meSettingsDrawerHeaderImplementation = (MeSettingsDrawerHeaderImplementation) this.A00;
                gax.A00(AbstractC93734aB.A0B(view2), meSettingsDrawerHeaderImplementation.A01, MeSettingsDrawerHeaderImplementation.A0E, ((C4C0) C273418w.A0D(meSettingsDrawerHeaderImplementation.A03)).A00.A00);
                FbUserSession fbUserSession = meSettingsDrawerHeaderImplementation.A01;
                AbstractC29061Hl.A06(fbUserSession, 101296);
                C24750yX.A0G(fbUserSession, 0);
                C140096h2.A02("tap", "left_nav_header_account_info_button", "open_account_switcher", AbstractC93724aA.A00(1212), C05A.A0E(), 0L);
                return C0Es.A00;
            case 21:
                SharedAlbumsViewState sharedAlbumsViewState = (SharedAlbumsViewState) obj;
                SharedAlbumBottomSheetFragment sharedAlbumBottomSheetFragment2 = (SharedAlbumBottomSheetFragment) this.A00;
                CHG chg = MigBottomSheetDialogFragment.A00;
                sharedAlbumBottomSheetFragment2.A03 = sharedAlbumsViewState;
                if (sharedAlbumBottomSheetFragment2.A04 != C0RG.A01) {
                    int iIntValue = sharedAlbumsViewState.A00.intValue();
                    if (iIntValue == 1) {
                        num = C0RG.A0N;
                    } else if (iIntValue == 0 || iIntValue == 2) {
                        num = C0RG.A0C;
                    } else {
                        if (iIntValue != 3) {
                            throw C18N.A16();
                        }
                        num = C0RG.A00;
                    }
                    sharedAlbumBottomSheetFragment2.A04 = num;
                    lithoViewA1d = sharedAlbumBottomSheetFragment2.A1d();
                    c24796BlZA06 = SharedAlbumBottomSheetFragment.A06(sharedAlbumBottomSheetFragment2, sharedAlbumsViewState, num);
                    lithoViewA1d.A11(c24796BlZA06);
                }
                return C0Es.A00;
            case 22:
                sharedAlbumBottomSheetFragment = ((C24548BhZ) this.A00).A02.A00;
                ThreadKey threadKey = sharedAlbumBottomSheetFragment.A01;
                if (threadKey != null) {
                    C22470AmA c22470AmAA0Y = AbstractC22357AkI.A0Y(sharedAlbumBottomSheetFragment.A09);
                    String str12 = sharedAlbumBottomSheetFragment.A07;
                    if (str12 != null) {
                        C22470AmA.A01(EnumC26024CNy.BOTTOM_SHEET_ADD_TO, EnumC26018CNs.valueOf(str12), threadKey, c22470AmAA0Y, "click", "button_new_album");
                    }
                    str = "entryPoint";
                    C24750yX.A0O(str);
                    throw C0RU.createAndThrow();
                }
                num2 = C0RG.A01;
                sharedAlbumBottomSheetFragment.A04 = num2;
                sharedAlbumBottomSheetFragment.A05 = (String) sharedAlbumBottomSheetFragment.A0H.getValue();
                SharedAlbumsViewState sharedAlbumsViewState2 = sharedAlbumBottomSheetFragment.A03;
                lithoViewA1d = sharedAlbumBottomSheetFragment.A1d();
                c24796BlZA06 = SharedAlbumBottomSheetFragment.A06(sharedAlbumBottomSheetFragment, sharedAlbumsViewState2, num2);
                lithoViewA1d.A11(c24796BlZA06);
                return C0Es.A00;
            case 23:
                SharedAlbumBottomSheetFragment sharedAlbumBottomSheetFragment3 = ((C24548BhZ) this.A00).A02.A00;
                CHG chg2 = MigBottomSheetDialogFragment.A00;
                ThreadKey threadKey2 = sharedAlbumBottomSheetFragment3.A01;
                if (threadKey2 != null) {
                    C22470AmA c22470AmAA0Y2 = AbstractC22357AkI.A0Y(sharedAlbumBottomSheetFragment3.A09);
                    FbUserSession fbUserSession2 = sharedAlbumBottomSheetFragment3.fbUserSession;
                    String str13 = sharedAlbumBottomSheetFragment3.A07;
                    if (str13 != null) {
                        C24750yX.A0G(fbUserSession2, 0);
                        C22470AmA.A01(EnumC26024CNy.BOTTOM_SHEET_ADD_TO, EnumC26018CNs.valueOf(str13), threadKey2, c22470AmAA0Y2, "impression", "none");
                    }
                    str = "entryPoint";
                    C24750yX.A0O(str);
                    throw C0RU.createAndThrow();
                }
                return C0Es.A00;
            case 24:
                SharedAlbumBottomSheetFragment sharedAlbumBottomSheetFragment4 = ((C24773BlC) this.A00).A03.A00;
                CHG chg3 = MigBottomSheetDialogFragment.A00;
                ThreadKey threadKey3 = sharedAlbumBottomSheetFragment4.A01;
                if (threadKey3 != null) {
                    C22470AmA c22470AmAA0Y3 = AbstractC22357AkI.A0Y(sharedAlbumBottomSheetFragment4.A09);
                    FbUserSession fbUserSession3 = sharedAlbumBottomSheetFragment4.fbUserSession;
                    String str14 = sharedAlbumBottomSheetFragment4.A07;
                    if (str14 != null) {
                        C24750yX.A0G(fbUserSession3, 0);
                        C22470AmA.A01(EnumC26024CNy.BOTTOM_SHEET_CREATE, EnumC26018CNs.valueOf(str14), threadKey3, c22470AmAA0Y3, "impression", "none");
                    }
                    str = "entryPoint";
                    C24750yX.A0O(str);
                    throw C0RU.createAndThrow();
                }
                return C0Es.A00;
            case 25:
                C26999CnB c26999CnB = ((C24773BlC) this.A00).A03;
                Integer num3 = C0RG.A0C;
                SharedAlbumBottomSheetFragment sharedAlbumBottomSheetFragment5 = c26999CnB.A00;
                sharedAlbumBottomSheetFragment5.A04 = num3;
                SharedAlbumsViewState sharedAlbumsViewState3 = sharedAlbumBottomSheetFragment5.A03;
                lithoViewA1d = sharedAlbumBottomSheetFragment5.A1d();
                c24796BlZA06 = SharedAlbumBottomSheetFragment.A06(sharedAlbumBottomSheetFragment5, sharedAlbumsViewState3, num3);
                lithoViewA1d.A11(c24796BlZA06);
                return C0Es.A00;
            case 26:
                C26999CnB c26999CnB2 = ((C24773BlC) this.A00).A03;
                String strA003 = ((C27484Cvt) obj).A00();
                sharedAlbumBottomSheetFragment = c26999CnB2.A00;
                String strA0r = AbstractC93744aC.A0r(strA003);
                CHG chg4 = MigBottomSheetDialogFragment.A00;
                sharedAlbumBottomSheetFragment.A05 = strA0r;
                num2 = sharedAlbumBottomSheetFragment.A04;
                break;
            case 27:
                SharedAlbumBottomSheetFragment sharedAlbumBottomSheetFragment6 = ((C24773BlC) this.A00).A03.A00;
                CHG chg5 = MigBottomSheetDialogFragment.A00;
                ThreadKey threadKey4 = sharedAlbumBottomSheetFragment6.A01;
                if (threadKey4 != null) {
                    C22470AmA c22470AmAA0Y4 = AbstractC22357AkI.A0Y(sharedAlbumBottomSheetFragment6.A09);
                    FbUserSession fbUserSession4 = sharedAlbumBottomSheetFragment6.fbUserSession;
                    String str15 = sharedAlbumBottomSheetFragment6.A07;
                    if (str15 != null) {
                        C24750yX.A0G(fbUserSession4, 0);
                        C22470AmA.A01(EnumC26024CNy.BOTTOM_SHEET_CREATE, EnumC26018CNs.valueOf(str15), threadKey4, c22470AmAA0Y4, "click", "button_create");
                        boolean z2 = sharedAlbumBottomSheetFragment6.A00 instanceof MediaResourceList;
                        C27647CzI c27647CzI = (C27647CzI) C273418w.A0D(sharedAlbumBottomSheetFragment6.A0B);
                        FbUserSession fbUserSession5 = sharedAlbumBottomSheetFragment6.fbUserSession;
                        String str16 = sharedAlbumBottomSheetFragment6.A05;
                        Parcelable parcelable = sharedAlbumBottomSheetFragment6.A00;
                        if (z2) {
                            C24750yX.A0K(parcelable, "null cannot be cast to non-null type com.facebook.messaging.sharedalbum.model.MediaResourceList");
                            c27647CzI.A03(fbUserSession5, threadKey4, (MediaResourceList) parcelable, str16, sharedAlbumBottomSheetFragment6.A0I, C22605AoO.A01(sharedAlbumBottomSheetFragment6, 13));
                        } else {
                            c27647CzI.A02(parcelable, fbUserSession5, threadKey4, str16, sharedAlbumBottomSheetFragment6.A0I);
                        }
                    }
                    str = "entryPoint";
                    C24750yX.A0O(str);
                    throw C0RU.createAndThrow();
                }
                return C0Es.A00;
            case 28:
            case 29:
                function0 = ((C24549Bha) this.A00).A03;
                function0.invoke();
                return C0Es.A00;
            case 30:
            case 31:
                C25070Bpz c25070Bpz = (C25070Bpz) this.A00;
                c25070Bpz.A03.invoke(c25070Bpz.A01, Integer.valueOf(c25070Bpz.A00));
                return C0Es.A00;
            case 32:
                AbstractC22353AkE.A1V((Function1) this.A00, AnonymousClass001.A01(obj));
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogo /* 33 */:
                C4b5 c4b5A0F = AbstractC165617oR.A0F(obj);
                S2B s2b = ((C24695Bjw) this.A00).A03;
                if (s2b != null) {
                    s2b.onClick(c4b5A0F.A00());
                }
                return C0Es.A00;
            case 34:
                function0 = ((C24695Bjw) this.A00).A04;
                function0.invoke();
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginBottom /* 35 */:
                AbstractC22352AkD.A1Q(this.A00);
                return C0Es.A00;
            case 36:
                B5R b5r = ((C24423BfY) this.A00).A01.A00;
                C22470AmA c22470AmAA0Y5 = AbstractC22357AkI.A0Y(b5r.A07);
                if (b5r.A00 == null) {
                    str = "fbUserSession";
                } else {
                    ThreadKey threadKey5 = b5r.A03;
                    if (threadKey5 != null) {
                        C22470AmA.A07(threadKey5, c22470AmAA0Y5, "impression", "none", 0, 0L, true);
                        return C0Es.A00;
                    }
                    str = "threadKey";
                }
                C24750yX.A0O(str);
                throw C0RU.createAndThrow();
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginRight /* 37 */:
                A02((SharedAlbumsViewState) obj);
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginTop /* 38 */:
                ((C24696Bjx) this.A00).A03.CeO();
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiQuickZoomGestures /* 39 */:
                BQU bqu = (BQU) obj;
                B5W b5w = (B5W) this.A00;
                C24750yX.A0F(bqu);
                b5w.A1X(bqu);
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiRotateGestures /* 40 */:
                function0 = ((C24424BfZ) this.A00).A03;
                function0.invoke();
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiScrollGestures /* 41 */:
                Iterable iterable = (Iterable) obj;
                C24750yX.A0G(iterable, 0);
                Set setA0w = AbstractC12100Xa.A0w(iterable);
                AbstractC22361AkM.A1Q(this.A00, setA0w);
                return AbstractC12100Xa.A0x(setA0w);
            case C0424R.styleable.mapbox_MapView_mapbox_uiTiltGestures /* 42 */:
                C78 c78 = (C78) ((C24698Bjz) this.A00).A02;
                C22470AmA c22470AmAA0Y6 = AbstractC22357AkI.A0Y(c78.A04);
                SharedAlbumArgs sharedAlbumArgs = c78.A07;
                ThreadKey threadKey6 = sharedAlbumArgs.A01;
                long j = sharedAlbumArgs.A00;
                C24750yX.A0G(threadKey6, 0);
                C22470AmA.A06(EnumC26024CNy.ALBUM_VIEWER_GRID, threadKey6, c22470AmAA0Y6, "none", "impression", null, j);
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiZoomGestures /* 43 */:
                C27612Cya c27612Cya = (C27612Cya) this.A00;
                AbstractC22359AkK.A17(c27612Cya.A01, c27612Cya.A02, AbstractC165627oS.A0o(c27612Cya.A04), (C93834aM) C273418w.A0D(c27612Cya.A06), 2132021906);
                return C0Es.A00;
            case 44:
                ((Number) obj).longValue();
                function0 = (Function0) this.A00;
                function0.invoke();
                return C0Es.A00;
            case 45:
            case 46:
            default:
                function0 = (Function0) this.A00;
                function0.invoke();
                return C0Es.A00;
            case 47:
                AdvancedCryptoSharedFilesTabContentImplementation advancedCryptoSharedFilesTabContentImplementation = (AdvancedCryptoSharedFilesTabContentImplementation) this.A00;
                advancedCryptoSharedFilesTabContentImplementation.A0C.A04(advancedCryptoSharedFilesTabContentImplementation.A02);
                return C0Es.A00;
            case ReportFieldString.DEFAULT_STRING_FIELD_LENGTH /* 48 */:
                ((AdvancedCryptoSharedFilesTabContentImplementation) this.A00).A0C.A08(AdvancedCryptoSharedFilesTabContentImplementation.A0G);
                return C0Es.A00;
            case 49:
                ((AdvancedCryptoSharedFilesTabContentImplementation) this.A00).A0B.A00(AdvancedCryptoSharedFilesTabContentImplementation.A0G);
                return C0Es.A00;
        }
    }
}
