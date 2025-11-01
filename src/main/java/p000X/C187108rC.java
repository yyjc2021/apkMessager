package p000X;

import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.net.Uri;
import android.os.Parcelable;
import android.telephony.PhoneNumberUtils;
import android.text.Editable;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelStoreOwner;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.errorreporting.field.ReportFieldString;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.msys.thread.reactions.reactors.fragment.MessageReactorsFragment;
import com.facebook.messaging.msys.thread.whatsappupsell.contextmenu.PhoneNumberContextMenuArgs;
import com.facebook.messaging.msys.thread.whatsappupsell.contextmenu.PhoneNumberContextMenuFragment;
import com.facebook.messaging.msys.thread.writewithai.event.WriteWithAiAppliedEvent;
import com.facebook.messaging.msys.thread.writewithai.fragment.WriteWithAiDialogFragment;
import com.facebook.messaging.msys.thread.xma.youtube.activity.E2EEXmaYoutubePlayerScreenActivity;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.orca.R$dimen.C01882;
import com.facebook.phonenumbers.PhoneNumberUtil;
import com.mapbox.mapboxsdk.C0424R;
import dalvik.annotation.optimization.NeverInline;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.functions.Function0;
import redex.C$StoreFenceHelper;

/* renamed from: X.8rC */
/* loaded from: classes5.dex */
public final class C187108rC extends C0RQ implements Function0 {

    /* renamed from: $t */
    public final int f470$t;
    public final Object A00;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @NeverInline
    public C187108rC(Object obj, int i) {
        super(0);
        this.f470$t = i;
        this.A00 = obj;
    }

    public static Object A00(C187108rC c187108rC) {
        String string;
        int length;
        PhoneNumberContextMenuFragment phoneNumberContextMenuFragment = (PhoneNumberContextMenuFragment) c187108rC.A00;
        Uri uri = PhoneNumberContextMenuFragment.A09;
        A2L a2l = (A2L) C273418w.A0D(phoneNumberContextMenuFragment.A00);
        String str = (String) phoneNumberContextMenuFragment.A07.getValue();
        if (str == null || (length = str.length()) == 0) {
            string = "";
        } else {
            StringBuilder sbA0k = AnonymousClass001.A0k();
            for (int i = 0; i < length; i++) {
                char cCharAt = str.charAt(i);
                if (PhoneNumberUtils.isDialable(cCharAt)) {
                    sbA0k.append(cCharAt);
                }
            }
            string = sbA0k.toString();
            if (string == null) {
                string = "";
            }
            if (!AbstractC18130li.A0V(string, "*", false) && !AbstractC18130li.A0V(string, "#", false) && string.length() >= 7 && (string = a2l.A02(str)) == null) {
                C18960nH.A0E("FbPhoneNumberUtils", "Parsing failed, fallback to normalize only.");
                string = PhoneNumberUtil.normalizeDigitsOnly(str);
                C24750yX.A0C(string);
            }
        }
        return C24750yX.A0W("+", 1, string) ? AbstractC93734aB.A18(string, 1) : phoneNumberContextMenuFragment.A04.getValue();
    }

    public static Object A01(C187108rC c187108rC) throws PackageManager.NameNotFoundException {
        Intent intentA08;
        PhoneNumberContextMenuFragment phoneNumberContextMenuFragment = (PhoneNumberContextMenuFragment) c187108rC.A00;
        Uri uri = PhoneNumberContextMenuFragment.A09;
        C21050A0b c21050A0b = (C21050A0b) C273418w.A0D(phoneNumberContextMenuFragment.A01);
        ThreadKey threadKey = (ThreadKey) phoneNumberContextMenuFragment.A08.getValue();
        C24750yX.A0G(threadKey, 0);
        C21050A0b.A00(threadKey, c21050A0b, "phone_number_context_menu_whatsapp_message");
        boolean z = false;
        try {
            try {
                phoneNumberContextMenuFragment.requireContext().getPackageManager().getPackageInfo("com.whatsapp", 0);
                z = true;
            } catch (PackageManager.NameNotFoundException unused) {
            }
            if (z) {
                intentA08 = AnonymousClass001.A08("android.intent.action.VIEW");
                intentA08.setData(Uri.parse(AbstractC10760Rg.A0k("http://wa.me/", (String) phoneNumberContextMenuFragment.A06.getValue(), "&utm_campaign=e2ee_thread_pn")));
            } else {
                String strA03 = C24750yX.A03(PhoneNumberContextMenuFragment.A09.buildUpon().appendQueryParameter("id", "com.whatsapp").build());
                intentA08 = AnonymousClass001.A08("android.intent.action.VIEW");
                intentA08.setData(Uri.parse(AbstractC10760Rg.A0Z(strA03, "&utm_campaign=e2ee_thread_pn")));
            }
            phoneNumberContextMenuFragment.startActivity(intentA08);
        } catch (Exception unused2) {
        }
        phoneNumberContextMenuFragment.A0z();
        return C0Es.A00;
    }

    public static Object A02(C187108rC c187108rC) throws PackageManager.NameNotFoundException {
        Intent intentA08;
        PhoneNumberContextMenuFragment phoneNumberContextMenuFragment = (PhoneNumberContextMenuFragment) c187108rC.A00;
        Uri uri = PhoneNumberContextMenuFragment.A09;
        C21050A0b c21050A0b = (C21050A0b) C273418w.A0D(phoneNumberContextMenuFragment.A01);
        ThreadKey threadKey = (ThreadKey) phoneNumberContextMenuFragment.A08.getValue();
        C24750yX.A0G(threadKey, 0);
        C21050A0b.A00(threadKey, c21050A0b, "phone_number_context_menu_whatsapp_call");
        boolean z = false;
        try {
            try {
                phoneNumberContextMenuFragment.requireContext().getPackageManager().getPackageInfo("com.whatsapp", 0);
                z = true;
            } catch (PackageManager.NameNotFoundException unused) {
            }
            if (z) {
                intentA08 = AnonymousClass001.A08("android.intent.action.VIEW");
                intentA08.setData(Uri.parse(AbstractC10760Rg.A0k("whatsapp://call-phone-number/?phone=", (String) phoneNumberContextMenuFragment.A06.getValue(), "&utm_campaign=e2ee_thread_pn")));
            } else {
                String strA03 = C24750yX.A03(PhoneNumberContextMenuFragment.A09.buildUpon().appendQueryParameter("id", "com.whatsapp").build());
                intentA08 = AnonymousClass001.A08("android.intent.action.VIEW");
                intentA08.setData(Uri.parse(AbstractC10760Rg.A0Z(strA03, "&utm_campaign=e2ee_thread_pn")));
            }
            phoneNumberContextMenuFragment.startActivity(intentA08);
        } catch (Exception unused2) {
        }
        phoneNumberContextMenuFragment.A0z();
        return C0Es.A00;
    }

    public static Object A03(C187108rC c187108rC) {
        PhoneNumberContextMenuFragment phoneNumberContextMenuFragment = (PhoneNumberContextMenuFragment) c187108rC.A00;
        Uri uri = PhoneNumberContextMenuFragment.A09;
        C21050A0b c21050A0b = (C21050A0b) C273418w.A0D(phoneNumberContextMenuFragment.A01);
        ThreadKey threadKey = (ThreadKey) phoneNumberContextMenuFragment.A08.getValue();
        C24750yX.A0G(threadKey, 0);
        C21050A0b.A00(threadKey, c21050A0b, "phone_number_context_menu_copy");
        Object systemService = phoneNumberContextMenuFragment.requireContext().getApplicationContext().getSystemService("clipboard");
        C24750yX.A0K(systemService, AnonymousClass000.A00(3));
        ((ClipboardManager) systemService).setPrimaryClip(ClipData.newPlainText(ECE.A00(3), (String) phoneNumberContextMenuFragment.A04.getValue()));
        AbstractC165617oR.A1T((C133746Pz) C28231Dh.A01(phoneNumberContextMenuFragment.requireContext(), 49494), 2132030426);
        phoneNumberContextMenuFragment.A0z();
        return C0Es.A00;
    }

    public static Object A04(C187108rC c187108rC) {
        AbstractC272018e.A05(69195);
        WriteWithAiDialogFragment writeWithAiDialogFragment = (WriteWithAiDialogFragment) c187108rC.A00;
        Context contextRequireContext = writeWithAiDialogFragment.requireContext();
        FbUserSession fbUserSession = writeWithAiDialogFragment.fbUserSession;
        String string = writeWithAiDialogFragment.requireArguments().getString("WriteWithAiDialogFragment.arg_original_text");
        if (string == null) {
            throw AnonymousClass001.A0O();
        }
        C273418w.A0G(writeWithAiDialogFragment.A07);
        boolean zA1X = C18N.A1X(C1CO.A0A(writeWithAiDialogFragment.fbUserSession), 36322976509480524L);
        Serializable serializable = writeWithAiDialogFragment.requireArguments().getSerializable("WriteWithAiDialogFragment.arg_entry_point");
        C24750yX.A0K(serializable, "null cannot be cast to non-null type com.facebook.messaging.msys.thread.writewithai.model.WriteWithAiEntryPoint");
        return C27702D0m.A00(contextRequireContext, fbUserSession, (ThreadKey) writeWithAiDialogFragment.requireArguments().getParcelable(AbstractC22351AkC.A00(123)), (C70z) serializable, string, zA1X);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static Object A05(C187108rC c187108rC, int i) {
        C9X9 c9x9;
        switch (i) {
            case C0424R.styleable.mapbox_MapView_mapbox_uiScrollGestures /* 41 */:
                List list = ((C166787qp) c187108rC.A00).A00;
                ArrayList arrayListA0t = AnonymousClass001.A0t();
                for (Object obj : list) {
                    if (obj instanceof C166727qj) {
                        arrayListA0t.add(obj);
                    }
                }
                return AbstractC12100Xa.A0V(arrayListA0t);
            case C0424R.styleable.mapbox_MapView_mapbox_uiTiltGestures /* 42 */:
            case 47:
            default:
                C149256xQ c149256xQ = (C149256xQ) c187108rC.A00;
                MigColorScheme migColorSchemeAf6 = c149256xQ.Af6();
                InterfaceC22078AfE interfaceC22078AfE = (InterfaceC22078AfE) c149256xQ.A0L.getValue();
                InterfaceC875945w interfaceC875945wAmx = c149256xQ.A0W.Amx();
                C18Q.A0W(migColorSchemeAf6, interfaceC22078AfE, interfaceC875945wAmx);
                C9XC c9xc = new C9XC();
                c9xc.A00 = migColorSchemeAf6;
                c9xc.A02 = interfaceC22078AfE;
                c9xc.A01 = interfaceC875945wAmx;
                c9x9 = c9xc;
                break;
            case C0424R.styleable.mapbox_MapView_mapbox_uiZoomGestures /* 43 */:
                AMW amw = (AMW) c187108rC.A00;
                if (!amw.A01() && !amw.A03) {
                    return amw.A04.Az4();
                }
                C165947oy c165947oy = C165947oy.A01;
                C167007rZ c167007rZ = new C167007rZ();
                boolean z = amw.A03;
                C21391AKr c21391AKr = new C21391AKr();
                c21391AKr.A00 = 16;
                c21391AKr.A01 = 16;
                c21391AKr.A02 = c167007rZ;
                c21391AKr.A03 = z;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                C167007rZ c167007rZ2 = new C167007rZ();
                C21391AKr c21391AKr2 = new C21391AKr();
                c21391AKr2.A00 = 72;
                c21391AKr2.A01 = 72;
                c21391AKr2.A02 = c167007rZ2;
                c21391AKr2.A03 = z;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                C167007rZ c167007rZ3 = new C167007rZ();
                C21391AKr c21391AKr3 = new C21391AKr();
                c21391AKr3.A00 = 12;
                c21391AKr3.A01 = 0;
                c21391AKr3.A02 = c167007rZ3;
                c21391AKr3.A03 = z;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                C7s8 c7s8 = C7s8.A00;
                C24750yX.A0G(c7s8, 0);
                return new C7s9(new C1509370m(C01882._name_removed__res_0x7f190119), new C1509370m(2132344837), new C1509370m(C01882._name_removed__res_0x7f19001b), new C1509370m(C01882._name_removed__res_0x7f190091), c7s8, c21391AKr2, c165947oy, c21391AKr3, c21391AKr, false, false);
            case 44:
                MigColorScheme migColorSchemeAf62 = ((C149256xQ) c187108rC.A00).Af6();
                C24750yX.A0G(migColorSchemeAf62, 1);
                C9X8 c9x8 = new C9X8();
                c9x8.A00 = migColorSchemeAf62;
                c9x9 = c9x8;
                break;
            case 45:
                MigColorScheme migColorSchemeAf63 = ((C149256xQ) c187108rC.A00).Af6();
                C24750yX.A0G(migColorSchemeAf63, 1);
                C9XA c9xa = new C9XA();
                c9xa.A00 = migColorSchemeAf63;
                c9x9 = c9xa;
                break;
            case 46:
                InterfaceC22349AkA interfaceC22349AkA = ((C149256xQ) c187108rC.A00).A0W;
                InterfaceC22348Ak9 interfaceC22348Ak9Af7 = interfaceC22349AkA.Af7();
                ThreadKey threadKeyBIw = interfaceC22349AkA.BIw();
                C18P.A1I(interfaceC22348Ak9Af7, threadKeyBIw);
                C9XB c9xb = new C9XB();
                c9xb.A01 = interfaceC22348Ak9Af7;
                c9xb.A00 = threadKeyBIw;
                c9x9 = c9xb;
                break;
            case ReportFieldString.DEFAULT_STRING_FIELD_LENGTH /* 48 */:
                C149256xQ c149256xQ2 = (C149256xQ) c187108rC.A00;
                MigColorScheme migColorSchemeAf64 = c149256xQ2.Af6();
                InterfaceC22078AfE interfaceC22078AfE2 = (InterfaceC22078AfE) c149256xQ2.A0L.getValue();
                InterfaceC875945w interfaceC875945wAmx2 = c149256xQ2.A0W.Amx();
                C18Q.A0W(migColorSchemeAf64, interfaceC22078AfE2, interfaceC875945wAmx2);
                C9X9 c9x92 = new C9X9();
                c9x92.A00 = migColorSchemeAf64;
                c9x92.A02 = interfaceC22078AfE2;
                c9x92.A01 = interfaceC875945wAmx2;
                c9x9 = c9x92;
                break;
        }
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c9x9;
    }

    public static C0K4 A06(Integer num, Object obj, int i) {
        return AnonymousClass016.A00(num, new C187108rC(obj, i));
    }

    public static C03b A07(Object obj, int i) {
        return AnonymousClass016.A01(new C187108rC(obj, i));
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        ArrayList arrayList;
        int i = this.f470$t;
        switch (i) {
            case 0:
                MessageReactorsFragment messageReactorsFragment = (MessageReactorsFragment) this.A00;
                InterfaceC44562Kyi interfaceC44562Kyi = messageReactorsFragment.A06;
                if (interfaceC44562Kyi == null) {
                    C24750yX.A0O("dataHandler");
                    throw C0RU.createAndThrow();
                }
                interfaceC44562Kyi.BeI(messageReactorsFragment.A00);
                return C0Es.A00;
            case 1:
                return new A8B(this.A00, 19);
            case 2:
                C188108ti c188108ti = (C188108ti) this.A00;
                C53F c53f = C188108ti.A0a;
                return new KHB(c188108ti.A01, c188108ti.A0G, c188108ti.A0P);
            case 3:
                C188108ti c188108ti2 = (C188108ti) this.A00;
                C53F c53f2 = C188108ti.A0a;
                return AbstractC148466w3.A00(c188108ti2.A02, c188108ti2.A0N);
            case 4:
                C188108ti c188108ti3 = (C188108ti) this.A00;
                C53F c53f3 = C188108ti.A0a;
                return new C188668ur(c188108ti3, c188108ti3.A0H);
            case 5:
                Parcelable parcelable = ((Fragment) this.A00).requireArguments().getParcelable("PhoneNumberContextMenuFragment.arg_phone_number_context_menu");
                if (parcelable == null) {
                    throw AnonymousClass001.A0O();
                }
                return parcelable;
            case 6:
                PhoneNumberContextMenuFragment phoneNumberContextMenuFragment = (PhoneNumberContextMenuFragment) this.A00;
                Uri uri = PhoneNumberContextMenuFragment.A09;
                return new C03L("[^0-9+]").A01((String) phoneNumberContextMenuFragment.A07.getValue(), "");
            case 7:
            case 21:
                return AbstractC165627oS.A0L().A05((Fragment) this.A00);
            case 8:
                return A00(this);
            case 9:
                return A03(this);
            case 10:
                return A01(this);
            case 11:
                return A02(this);
            case 12:
                PhoneNumberContextMenuFragment phoneNumberContextMenuFragment2 = (PhoneNumberContextMenuFragment) this.A00;
                Uri uri2 = PhoneNumberContextMenuFragment.A09;
                C21050A0b c21050A0b = (C21050A0b) C273418w.A0D(phoneNumberContextMenuFragment2.A01);
                ThreadKey threadKey = (ThreadKey) phoneNumberContextMenuFragment2.A08.getValue();
                C24750yX.A0G(threadKey, 0);
                C21050A0b.A00(threadKey, c21050A0b, "phone_number_context_menu_call");
                Intent intentA08 = AnonymousClass001.A08(ECE.A00(4));
                intentA08.setData(Uri.parse(AbstractC10760Rg.A0Z("tel:", (String) phoneNumberContextMenuFragment2.A04.getValue())));
                try {
                    phoneNumberContextMenuFragment2.startActivity(intentA08);
                } catch (Exception unused) {
                }
                phoneNumberContextMenuFragment2.A0z();
                return C0Es.A00;
            case 13:
                PhoneNumberContextMenuFragment phoneNumberContextMenuFragment3 = (PhoneNumberContextMenuFragment) this.A00;
                Uri uri3 = PhoneNumberContextMenuFragment.A09;
                return ((PhoneNumberContextMenuArgs) phoneNumberContextMenuFragment3.A03.getValue()).A01;
            case 14:
                PhoneNumberContextMenuFragment phoneNumberContextMenuFragment4 = (PhoneNumberContextMenuFragment) this.A00;
                Uri uri4 = PhoneNumberContextMenuFragment.A09;
                return ((PhoneNumberContextMenuArgs) phoneNumberContextMenuFragment4.A03.getValue()).A00;
            case 15:
                return Integer.valueOf(((C45761zk) this.A00).A04(EnumC34131dQ.A0h));
            case 16:
                C33331bj c33331bj = C5NW.A01;
                MigColorScheme migColorScheme = ((C24621Bik) this.A00).A03;
                C24750yX.A0G(migColorScheme, 0);
                return new C5NW(migColorScheme);
            case 17:
                C1282762f c1282762f = new C1282762f();
                c1282762f.A01(((C24622Bil) this.A00).A03.BCT());
                return c1282762f.A00();
            case 18:
                C1282762f c1282762f2 = new C1282762f();
                c1282762f2.A01(((C24622Bil) this.A00).A03.B7S());
                return c1282762f2.A00();
            case 19:
                return new C27836D8t(((C479229a) this.A00).A06);
            case 20:
                return new C167377sO(AbstractC165617oR.A09(this.A00)).Agk(C6ER.A05, true);
            case 22:
                C25175Brg c25175Brg = (C25175Brg) this.A00;
                C25175Brg.A06(c25175Brg);
                return C18P.A0b(C1CO.A05(c25175Brg.A02), 72343617385343059L);
            case 23:
                C1282762f c1282762f3 = new C1282762f();
                c1282762f3.A01(((C24791BlU) this.A00).A03.BCT());
                return c1282762f3.A00();
            case 24:
                C1282762f c1282762f4 = new C1282762f();
                c1282762f4.A01(((C24791BlU) this.A00).A03.B7S());
                return c1282762f4.A00();
            case 25:
                return this.A00;
            case 26:
                return ((Function0) this.A00).invoke();
            case 27:
                return ((ViewModelStoreOwner) AbstractC165607oQ.A14(this.A00)).getViewModelStore();
            case 28:
                return A04(this);
            case 29:
                AbstractC167517se.A02((C137236bs) this.A00, new WriteWithAiAppliedEvent(null, null, false));
                return C0Es.A00;
            case 30:
                Editable editableNewEditable = Editable.Factory.getInstance().newEditable(((EBO) this.A00).getText());
                C24750yX.A0C(editableNewEditable);
                return editableNewEditable;
            case 31:
                return Integer.valueOf(((EBO) this.A00).BCr().A01);
            case 32:
                return Integer.valueOf(((EBO) this.A00).BCr().A00);
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogo /* 33 */:
                AbstractC272018e.A05(114979);
                C21457ANl c21457ANl = (C21457ANl) this.A00;
                return new C6ZJ(c21457ANl.A00, c21457ANl.A01, c21457ANl.A02).A00();
            case 34:
                E2EEXmaYoutubePlayerScreenActivity.A1A((E2EEXmaYoutubePlayerScreenActivity) this.A00);
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginBottom /* 35 */:
                return new C54194Qy3(((Fragment) this.A00).requireContext());
            case 36:
                return ((Fragment) this.A00).requireActivity().getViewModelStore();
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginRight /* 37 */:
                List list = ((C166787qp) this.A00).A00;
                arrayList = new ArrayList();
                for (Object obj : list) {
                    if (obj instanceof C166757qm) {
                        arrayList.add(obj);
                    }
                }
                break;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginTop /* 38 */:
                List list2 = ((C166787qp) this.A00).A00;
                arrayList = AnonymousClass001.A0t();
                for (Object obj2 : list2) {
                    if (obj2 instanceof C21205ACj) {
                        arrayList.add(obj2);
                    }
                }
                break;
            case C0424R.styleable.mapbox_MapView_mapbox_uiQuickZoomGestures /* 39 */:
                List list3 = ((C166787qp) this.A00).A00;
                arrayList = new ArrayList();
                for (Object obj3 : list3) {
                    if (obj3 instanceof C166597qW) {
                        arrayList.add(obj3);
                    }
                }
                break;
            case C0424R.styleable.mapbox_MapView_mapbox_uiRotateGestures /* 40 */:
                List list4 = ((C166787qp) this.A00).A00;
                arrayList = new ArrayList();
                for (Object obj4 : list4) {
                    if (obj4 instanceof C166747ql) {
                        arrayList.add(obj4);
                    }
                }
                break;
            case C0424R.styleable.mapbox_MapView_mapbox_uiScrollGestures /* 41 */:
            case C0424R.styleable.mapbox_MapView_mapbox_uiZoomGestures /* 43 */:
            case 44:
            case 45:
            case 46:
            default:
                return A05(this, i);
            case C0424R.styleable.mapbox_MapView_mapbox_uiTiltGestures /* 42 */:
                return Boolean.valueOf(((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36315739495278772L));
            case 47:
                C149256xQ c149256xQ = (C149256xQ) this.A00;
                InterfaceC22349AkA interfaceC22349AkA = c149256xQ.A0W;
                FbUserSession fbUserSessionAo4 = interfaceC22349AkA.Ao4();
                InterfaceC22348Ak9 interfaceC22348Ak9Af7 = interfaceC22349AkA.Af7();
                MigColorScheme migColorSchemeAf6 = c149256xQ.Af6();
                InterfaceC21913AcX interfaceC21913AcX = (InterfaceC21913AcX) c149256xQ.A0M.getValue();
                InterfaceC22078AfE interfaceC22078AfE = (InterfaceC22078AfE) c149256xQ.A0L.getValue();
                return new C188598uk(fbUserSessionAo4, migColorSchemeAf6, C83N.A02, interfaceC22349AkA.Amx(), interfaceC22348Ak9Af7, interfaceC22078AfE, interfaceC21913AcX, interfaceC22349AkA.AyX(), null, interfaceC22349AkA.BDt());
        }
        return AbstractC12100Xa.A0V(arrayList);
    }
}
