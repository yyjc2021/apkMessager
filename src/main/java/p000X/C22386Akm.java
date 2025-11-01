package p000X;

import android.app.Activity;
import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.LifecycleOwnerKt;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.base.activity.FbFragmentActivity;
import com.facebook.errorreporting.field.ReportFieldString;
import com.facebook.messaging.composer.OneLineComposerView;
import com.facebook.messaging.storagemanagement.mediamanager.fragment.FullScreenMediaViewFragment;
import com.facebook.messaging.threadlist.threaditemmenu.bottomsheet.SimpleUserControlBottomSheetDialogFragment;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.google.common.util.concurrent.SettableFuture;
import com.mapbox.mapboxsdk.C0424R;
import dalvik.annotation.optimization.NeverInline;
import java.util.BitSet;
import kotlin.jvm.functions.Function0;

/* renamed from: X.Akm */
/* loaded from: classes6.dex */
public final class C22386Akm extends C0RQ implements Function0 {

    /* renamed from: $t */
    public final int f866$t;
    public final Object A00;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @NeverInline
    public C22386Akm(Object obj, int i) {
        super(0);
        this.f866$t = i;
        this.A00 = obj;
    }

    public static Drawable A00(C479229a c479229a, Object obj, Object[] objArr, int i) {
        return (Drawable) C2J4.A00(c479229a, new C22386Akm(obj, i), objArr);
    }

    public static BTQ A01(HRZ hrz, C32819Fcg c32819Fcg, H6D h6d, GDH gdh, HOV hov) {
        gdh.A02(hov);
        return new BTQ(h6d, gdh.A00(), new H6B(hrz, c32819Fcg));
    }

    public static BTQ A02(H6D h6d, GDH gdh, HOV hov) {
        gdh.A02(hov);
        return new BTQ(h6d, gdh.A00());
    }

    public static C32819Fcg A03(C22386Akm c22386Akm) {
        C32819Fcg c32819Fcg = ((C32832Fcz) c22386Akm.A00).A03;
        C24750yX.A0G(c32819Fcg, 0);
        return c32819Fcg;
    }

    public static GDH A04(C32819Fcg c32819Fcg) {
        GDH gdh = new GDH();
        gdh.A01(new H6C(c32819Fcg.A00, c32819Fcg.A02, c32819Fcg.A03, c32819Fcg.A08.A01));
        return gdh;
    }

    public static GDH A05(C32819Fcg c32819Fcg) {
        GDH gdh = new GDH();
        gdh.A01(new H6C(c32819Fcg.A00, null, c32819Fcg.A03, c32819Fcg.A08.A01));
        return gdh;
    }

    /* JADX WARN: Removed duplicated region for block: B:57:0x0084  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x00dd  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Object A06(C22386Akm c22386Akm) {
        SettableFuture settableFutureA00;
        D9E d9e = ((C23324B3t) c22386Akm.A00).A02;
        if (d9e == null) {
            AbstractC22352AkD.A11();
            throw C0RU.createAndThrow();
        }
        if (!d9e.A0H && !d9e.A0G) {
            InterfaceC17960lN interfaceC17960lNA0P = C18P.A0P();
            Long l = d9e.A0D;
            d9e.A0H = true;
            if (l == null || l.longValue() < 0) {
                EnumC25947CKt enumC25947CKt = (EnumC25947CKt) d9e.A01.getValue();
                if (enumC25947CKt == null) {
                    settableFutureA00 = C27853DAg.A00((C27853DAg) C273418w.A0D(d9e.A08), d9e.A0C, d9e.A00, 100);
                } else {
                    int iOrdinal = enumC25947CKt.ordinal();
                    if (iOrdinal == 1) {
                        settableFutureA00 = C27853DAg.A03((C27853DAg) C273418w.A0D(d9e.A08), d9e.A0C, d9e.A00, 100, interfaceC17960lNA0P.now(), false);
                    } else if (iOrdinal == 2) {
                        settableFutureA00 = C27853DAg.A03((C27853DAg) C273418w.A0D(d9e.A08), d9e.A0C, d9e.A00, 100, interfaceC17960lNA0P.now(), true);
                    }
                }
            } else {
                EnumC25947CKt enumC25947CKt2 = (EnumC25947CKt) d9e.A01.getValue();
                if (enumC25947CKt2 == null) {
                    settableFutureA00 = C27853DAg.A01((C27853DAg) C273418w.A0D(d9e.A08), d9e.A0C, d9e.A00, 100, l.longValue());
                } else {
                    int iOrdinal2 = enumC25947CKt2.ordinal();
                    if (iOrdinal2 == 1) {
                        settableFutureA00 = C27853DAg.A02((C27853DAg) C273418w.A0D(d9e.A08), d9e.A0C, d9e.A00, 100, l.longValue(), interfaceC17960lNA0P.now(), false);
                    } else if (iOrdinal2 == 2) {
                        settableFutureA00 = C27853DAg.A02((C27853DAg) C273418w.A0D(d9e.A08), d9e.A0C, d9e.A00, 100, l.longValue(), interfaceC17960lNA0P.now(), true);
                    }
                }
            }
            C273418w.A0J(d9e.A0A, C28534DcO.A00(d9e, 65), settableFutureA00);
        }
        return C0Es.A00;
    }

    public static Object A07(C22386Akm c22386Akm) {
        C32819Fcg c32819FcgA03 = A03(c22386Akm);
        C35520Gtj c35520Gtj = new C35520Gtj(c32819FcgA03);
        H6D h6d = new H6D(c32819FcgA03, "MenuItems");
        GDH gdhA05 = A05(c32819FcgA03);
        A0O(c35520Gtj, c32819FcgA03, gdhA05, "Page");
        short sA0N = A0N(c35520Gtj, c32819FcgA03, gdhA05, "Page_About", 6);
        gdhA05.A02(AbstractC33400Fp0.A00(c35520Gtj, c32819FcgA03, "Canonical_One_To_One_Page_Privacy", 14, sA0N));
        gdhA05.A02(AbstractC33400Fp0.A00(c35520Gtj, c32819FcgA03, "Page_Photos", 10, sA0N));
        gdhA05.A02(AbstractC33400Fp0.A00(c35520Gtj, c32819FcgA03, "Page_Products", 17, sA0N));
        gdhA05.A02(AbstractC33400Fp0.A00(c35520Gtj, c32819FcgA03, "About_Business", 12, sA0N));
        gdhA05.A02(AbstractC33400Fp0.A00(c35520Gtj, c32819FcgA03, "Page_Bottom_Photos", 10, sA0N));
        gdhA05.A02(AbstractC33400Fp0.A00(c35520Gtj, c32819FcgA03, "Canonical_One_To_One_Page_More_Actions", 1, sA0N));
        return A02(h6d, gdhA05, AbstractC33400Fp0.A00(c35520Gtj, c32819FcgA03, "Orders", 8, sA0N));
    }

    public static Object A08(C22386Akm c22386Akm) {
        C32819Fcg c32819FcgA03 = A03(c22386Akm);
        String strA00 = AbstractC56223RyW.A00(68);
        H6D h6d = new H6D(c32819FcgA03, strA00);
        GDH gdhA04 = A04(c32819FcgA03);
        HRZ hrz = HRZ.A00;
        A0O(hrz, c32819FcgA03, gdhA04, strA00);
        short sA0N = A0N(hrz, c32819FcgA03, gdhA04, "Interop_Group_Group_Info", 2);
        gdhA04.A02(AbstractC33400Fp0.A00(hrz, c32819FcgA03, "Interop_Group_Privacy", 4, sA0N));
        return A02(h6d, gdhA04, AbstractC33400Fp0.A00(hrz, c32819FcgA03, "Internal_Settings", 9, sA0N));
    }

    public static Object A09(C22386Akm c22386Akm) {
        C32819Fcg c32819FcgA03 = A03(c22386Akm);
        C35520Gtj c35520Gtj = new C35520Gtj(c32819FcgA03);
        H6D h6d = new H6D(c32819FcgA03, "MenuItems");
        GDH gdhA05 = A05(c32819FcgA03);
        A0O(c35520Gtj, c32819FcgA03, gdhA05, "One_To_One");
        gdhA05.A02(AbstractC33400Fp0.A00(c35520Gtj, c32819FcgA03, "Canonical_One_To_One_Message_Request_Top", -1, -1));
        return A01(c35520Gtj, c32819FcgA03, h6d, gdhA05, AbstractC33400Fp0.A00(c35520Gtj, c32819FcgA03, "Canonical_One_To_One_Message_Request_Privacy", 4, -1));
    }

    public static Object A0A(C22386Akm c22386Akm) {
        C32819Fcg c32819FcgA03 = A03(c22386Akm);
        H6D h6d = new H6D(c32819FcgA03, "Advanced_Crypto_One_To_One");
        GDH gdhA04 = A04(c32819FcgA03);
        HRZ hrz = HRZ.A00;
        A0O(hrz, c32819FcgA03, gdhA04, "Advanced_Crypto_One_To_One_Viewer_Blocked");
        return A01(hrz, c32819FcgA03, h6d, gdhA04, AbstractC33400Fp0.A00(hrz, c32819FcgA03, "Advanced_Crypto_One_To_One_Viewer_Blocked_More_Actions", 1, A0N(hrz, c32819FcgA03, gdhA04, "Advanced_Crypto_One_To_One_Viewer_Blocked_Privacy", 4)));
    }

    public static Object A0B(C22386Akm c22386Akm) {
        C32819Fcg c32819FcgA03 = A03(c22386Akm);
        H6D h6d = new H6D(c32819FcgA03, "Advanced_Crypto_One_To_One");
        GDH gdhA05 = A05(c32819FcgA03);
        HRZ hrz = HRZ.A00;
        A0O(hrz, c32819FcgA03, gdhA05, "Advanced_Crypto_Message_Request");
        gdhA05.A02(AbstractC33400Fp0.A00(hrz, c32819FcgA03, "Advanced_Crypto_One_To_One_Primary", -1, -1));
        return A02(h6d, gdhA05, AbstractC33400Fp0.A00(hrz, c32819FcgA03, "Advanced_Crypto_Message_Request_Privacy", 4, 1));
    }

    public static Object A0C(C22386Akm c22386Akm) {
        C32819Fcg c32819FcgA03 = A03(c22386Akm);
        String strA00 = AbstractC56223RyW.A00(69);
        H6D h6d = new H6D(c32819FcgA03, strA00);
        GDH gdhA04 = A04(c32819FcgA03);
        HRZ hrz = HRZ.A00;
        A0O(hrz, c32819FcgA03, gdhA04, strA00);
        return A02(h6d, gdhA04, AbstractC33400Fp0.A00(hrz, c32819FcgA03, "Internal_Settings", 9, A0N(hrz, c32819FcgA03, gdhA04, "Interop_One_To_One_Privacy", 4)));
    }

    public static Object A0D(C22386Akm c22386Akm) {
        C32819Fcg c32819FcgA03 = A03(c22386Akm);
        H6D h6d = new H6D(c32819FcgA03, "MenuItemsWithoutViewer");
        GDH gdhA04 = A04(c32819FcgA03);
        HRZ hrz = HRZ.A00;
        gdhA04.A02(AbstractC33400Fp0.A00(hrz, c32819FcgA03, "Advanced_Crypto_Group_Without_Viewer_More_Actions", 1, -1));
        return A02(h6d, gdhA04, AbstractC33400Fp0.A00(hrz, c32819FcgA03, "Advanced_Crypto_Group_Without_Viewer_Privacy", 4, -1));
    }

    public static Object A0E(C22386Akm c22386Akm) {
        C32819Fcg c32819FcgA03 = A03(c22386Akm);
        C35520Gtj c35520Gtj = new C35520Gtj(c32819FcgA03);
        H6D h6d = new H6D(c32819FcgA03, "MenuItemsWithoutViewer");
        GDH gdhA05 = A05(c32819FcgA03);
        return A02(h6d, gdhA05, AbstractC33400Fp0.A00(c35520Gtj, c32819FcgA03, "Canonical_Group_Without_Viewer_Privacy", 4, A0N(c35520Gtj, c32819FcgA03, gdhA05, "Canonical_Group_Without_Viewer_More_Actions", 1)));
    }

    public static Object A0F(C22386Akm c22386Akm) {
        C32819Fcg c32819FcgA03 = A03(c22386Akm);
        C35520Gtj c35520Gtj = new C35520Gtj(c32819FcgA03);
        String strA00 = AbstractC165597oP.A00(68);
        H6D h6d = new H6D(c32819FcgA03, strA00);
        GDH gdhA05 = A05(c32819FcgA03);
        A0O(c35520Gtj, c32819FcgA03, gdhA05, strA00);
        short sA0N = A0N(c35520Gtj, c32819FcgA03, gdhA05, "Public_Chats_Customization", 16);
        gdhA05.A02(AbstractC33400Fp0.A00(c35520Gtj, c32819FcgA03, "Public_Chats_Info", 2, sA0N));
        gdhA05.A02(AbstractC33400Fp0.A00(c35520Gtj, c32819FcgA03, "Public_Chats_More_Actions", 1, sA0N));
        gdhA05.A02(AbstractC33400Fp0.A00(c35520Gtj, c32819FcgA03, "Public_Chats_Stay_Connected", 27, sA0N));
        return A02(h6d, gdhA05, AbstractC33400Fp0.A00(c35520Gtj, c32819FcgA03, "Public_Chats_Privacy_Support", 4, sA0N));
    }

    public static Object A0G(C22386Akm c22386Akm) {
        C32819Fcg c32819FcgA03 = A03(c22386Akm);
        C35520Gtj c35520Gtj = new C35520Gtj(c32819FcgA03);
        H6D h6d = new H6D(c32819FcgA03, "MenuItems");
        GDH gdhA05 = A05(c32819FcgA03);
        A0O(c35520Gtj, c32819FcgA03, gdhA05, "One_To_One");
        gdhA05.A02(AbstractC33400Fp0.A00(c35520Gtj, c32819FcgA03, "Canonical_One_To_One_Top", -1, -1));
        gdhA05.A02(AbstractC33400Fp0.A00(c35520Gtj, c32819FcgA03, "Canonical_One_To_One_More_Actions", 1, -1));
        gdhA05.A02(AbstractC33400Fp0.A00(c35520Gtj, c32819FcgA03, "Orders", 8, -1));
        return A01(c35520Gtj, c32819FcgA03, h6d, gdhA05, AbstractC33400Fp0.A00(c35520Gtj, c32819FcgA03, "Canonical_One_To_One_Privacy", 4, -1));
    }

    public static Object A0H(C22386Akm c22386Akm) {
        C32819Fcg c32819FcgA03 = A03(c22386Akm);
        H6D h6d = new H6D(c32819FcgA03, "Ai_Bot");
        GDH gdhA05 = A05(c32819FcgA03);
        HRZ hrz = HRZ.A00;
        A0O(hrz, c32819FcgA03, gdhA05, "Ai_Bot");
        short sA0N = A0N(hrz, c32819FcgA03, gdhA05, "Ai_Bot_Creator_Info", 20);
        gdhA05.A02(AbstractC33400Fp0.A00(hrz, c32819FcgA03, "Ai_Bot_More_Actions", 21, sA0N));
        gdhA05.A02(AbstractC33400Fp0.A00(hrz, c32819FcgA03, "Ai_Bot_Info", 22, sA0N));
        return A02(h6d, gdhA05, AbstractC33400Fp0.A00(hrz, c32819FcgA03, "Ai_Bot_Privacy", 4, sA0N));
    }

    public static Object A0I(C22386Akm c22386Akm) {
        C32819Fcg c32819FcgA03 = A03(c22386Akm);
        C35520Gtj c35520Gtj = new C35520Gtj(c32819FcgA03);
        H6D h6d = new H6D(c32819FcgA03, "Community_Info");
        GDH gdhA05 = A05(c32819FcgA03);
        A0O(c35520Gtj, c32819FcgA03, gdhA05, "Community_Channel");
        gdhA05.A02(AbstractC33400Fp0.A00(c35520Gtj, c32819FcgA03, "Canonical_Group_Top", -1, -1));
        gdhA05.A02(AbstractC33400Fp0.A00(c35520Gtj, c32819FcgA03, "Community_Profile", -1, -1));
        gdhA05.A02(AbstractC33400Fp0.A00(c35520Gtj, c32819FcgA03, "Community_Info", 13, -1));
        return A02(h6d, gdhA05, AbstractC33400Fp0.A00(c35520Gtj, c32819FcgA03, "Community_Privacy_And_Support", 14, -1));
    }

    public static Object A0J(C22386Akm c22386Akm) {
        C32819Fcg c32819FcgA03 = A03(c22386Akm);
        C35520Gtj c35520Gtj = new C35520Gtj(c32819FcgA03);
        H6D h6d = new H6D(c32819FcgA03, "MenuItems");
        GDH gdhA05 = A05(c32819FcgA03);
        A0O(c35520Gtj, c32819FcgA03, gdhA05, "Group");
        gdhA05.A02(AbstractC33400Fp0.A00(c35520Gtj, c32819FcgA03, "Canonical_Group_Message_Request_Top", -1, -1));
        gdhA05.A02(AbstractC33400Fp0.A00(c35520Gtj, c32819FcgA03, "Canonical_Group_Message_Request_Group_Info", 2, -1));
        return A01(c35520Gtj, c32819FcgA03, h6d, gdhA05, AbstractC33400Fp0.A00(c35520Gtj, c32819FcgA03, "Canonical_Group_Message_Request_Privacy", 4, -1));
    }

    public static Object A0K(C22386Akm c22386Akm) {
        C32819Fcg c32819FcgA03 = A03(c22386Akm);
        H6D h6d = new H6D(c32819FcgA03, "Ai_Bot");
        GDH gdhA05 = A05(c32819FcgA03);
        HRZ hrz = HRZ.A00;
        A0O(hrz, c32819FcgA03, gdhA05, "Ai_Group_Activity");
        short sA0N = A0N(hrz, c32819FcgA03, gdhA05, "Ai_Group_Activity_Info", 2);
        gdhA05.A02(AbstractC33400Fp0.A00(hrz, c32819FcgA03, "Ai_Group_Activity_More_Actions", 21, sA0N));
        return A02(h6d, gdhA05, AbstractC33400Fp0.A00(hrz, c32819FcgA03, "Ai_Bot_Info", 22, sA0N));
    }

    public static Object A0L(C22386Akm c22386Akm) {
        C32819Fcg c32819FcgA03 = A03(c22386Akm);
        C35520Gtj c35520Gtj = new C35520Gtj(c32819FcgA03);
        H6D h6d = new H6D(c32819FcgA03, "MenuItems");
        GDH gdhA05 = A05(c32819FcgA03);
        A0O(c35520Gtj, c32819FcgA03, gdhA05, "One_To_One");
        gdhA05.A02(AbstractC33400Fp0.A00(c35520Gtj, c32819FcgA03, "Canonical_One_To_One_Top", -1, -1));
        gdhA05.A02(AbstractC33400Fp0.A00(c35520Gtj, c32819FcgA03, "Canonical_One_To_One_Viewer_Blocked_Privacy", 4, -1));
        return A02(h6d, gdhA05, AbstractC33400Fp0.A00(c35520Gtj, c32819FcgA03, "Canonical_One_To_One_Viewer_Blocked_More_Actions", 1, -1));
    }

    public static Object A0M(C22386Akm c22386Akm) {
        C32819Fcg c32819FcgA03 = A03(c22386Akm);
        H6D h6d = new H6D(c32819FcgA03, "Ai_Bot");
        GDH gdhA05 = A05(c32819FcgA03);
        HRZ hrz = HRZ.A00;
        A0O(hrz, c32819FcgA03, gdhA05, "Ai_Bot");
        short sA0N = A0N(hrz, c32819FcgA03, gdhA05, "Ai_Bot_Info", 22);
        gdhA05.A02(AbstractC33400Fp0.A00(hrz, c32819FcgA03, "Ai_Bot_Privacy", 19, sA0N));
        return A02(h6d, gdhA05, AbstractC33400Fp0.A00(hrz, c32819FcgA03, "Ai_Bot_More_Actions", 1, sA0N));
    }

    public static short A0N(HRZ hrz, C32819Fcg c32819Fcg, GDH gdh, String str, int i) {
        gdh.A02(AbstractC33400Fp0.A00(hrz, c32819Fcg, str, i, -1));
        return (short) -1;
    }

    public static void A0O(HRZ hrz, C32819Fcg c32819Fcg, GDH gdh, String str) {
        gdh.A01(new H6A(hrz, c32819Fcg, str));
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        String str;
        Object parcelableExtra;
        C24144Bb3 c24144Bb3;
        float f;
        float f2;
        int i;
        float f3;
        C62O c62oA0T;
        switch (this.f866$t) {
            case 0:
                Activity activity = ((FullScreenMediaViewFragment) this.A00).A00;
                if (activity != null) {
                    activity.finish();
                    return C0Es.A00;
                }
                str = "_activity";
                C24750yX.A0O(str);
                throw C0RU.createAndThrow();
            case 1:
                return new C27012CnO((FullScreenMediaViewFragment) this.A00);
            case 2:
                return new DQT((C23324B3t) this.A00);
            case 3:
                return A06(this);
            case 4:
                Fragment fragment = (Fragment) this.A00;
                C22411AlB.A0G(fragment, null, LifecycleOwnerKt.getLifecycleScope(fragment), 34);
                return C0Es.A00;
            case 5:
                return new C27622Cyn((C23324B3t) this.A00);
            case 6:
                ((Activity) this.A00).onBackPressed();
                return C0Es.A00;
            case 7:
                C25706C6d c25706C6d = ((C24428Bfd) this.A00).A01.A00;
                CXp cXp = c25706C6d.A03;
                if (cXp != null) {
                    Context contextRequireContext = c25706C6d.requireContext();
                    ((C27627Cyt) C273418w.A0D(cXp.A0E)).A00("DEVICE_SETTINGS_CLICK");
                    ((C10E) ((C06I) C273418w.A0D(cXp.A0B)).A01.get()).A0B(contextRequireContext, AnonymousClass001.A08("android.settings.INTERNAL_STORAGE_SETTINGS"));
                    return C0Es.A00;
                }
                str = "viewData";
                C24750yX.A0O(str);
                throw C0RU.createAndThrow();
            case 8:
                CXp cXp2 = ((C24428Bfd) this.A00).A01.A00.A03;
                if (cXp2 != null) {
                    C273418w.A0G(cXp2.A0D);
                    cXp2.A00(C18N.A0B(C1CO.A0A(cXp2.A05), 36605327659114068L));
                    return C0Es.A00;
                }
                str = "viewData";
                C24750yX.A0O(str);
                throw C0RU.createAndThrow();
            case 9:
                return new C27013CnP((C25706C6d) this.A00);
            case 10:
            case 11:
                CVj cVj = (CVj) this.A00;
                C22G c22gA0G = AbstractC22357AkI.A0G(cVj.A04);
                C23J c23j = cVj.A01;
                c22gA0G.A01(c23j, Long.valueOf(AnonymousClass001.A07(c23j.getValue()) + 1));
                return C0Es.A00;
            case 12:
                ((C24286BdL) this.A00).A01.A01();
                return C0Es.A00;
            case 13:
                return new C27014CnQ((B41) this.A00);
            case 14:
                return AbstractC22358AkJ.A0u(((SIW) this.A00).A03, 67875);
            case 15:
                TEZ tez = ((SIP) this.A00).A0D;
                return (tez == null || (parcelableExtra = ((OneLineComposerView) ((C136686aw) tez.A00.A07).A00).A0Z.A0P.A01().A00) == null) ? "" : parcelableExtra;
            case 16:
                FbUserSession fbUserSession = ((SIP) this.A00).A02;
                if (fbUserSession != null) {
                    return C1C7.A05(fbUserSession, 115594);
                }
                str = "fbUserSession";
                C24750yX.A0O(str);
                throw C0RU.createAndThrow();
            case 17:
                FbUserSession fbUserSession2 = ((SIP) this.A00).A02;
                if (fbUserSession2 != null) {
                    return C1C7.A05(fbUserSession2, 115595);
                }
                str = "fbUserSession";
                C24750yX.A0O(str);
                throw C0RU.createAndThrow();
            case 18:
                return new C197899Vl(null, 2);
            case 19:
                return new C2YB((MigColorScheme) this.A00) { // from class: X.2YT
                    public final MigColorScheme A00;

                    public C2YT(MigColorScheme migColorScheme) {
                        C24750yX.A0G(migColorScheme, 1);
                        this.A00 = migColorScheme;
                    }

                    @Override // p000X.C2YB
                    public /* bridge */ /* synthetic */ C1GB Cpm(C41681s6 c41681s6, Object obj, Object obj2) {
                        C2P4 c2p4 = (C2P4) obj;
                        C24750yX.A0G(c41681s6, 0);
                        C24750yX.A0G(c2p4, 1);
                        Context context = c41681s6.A0C;
                        C24750yX.A0C(context);
                        InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) AbstractC272018e.A08(context, null, 65552);
                        FbUserSession fbUserSession3 = C19p.A07;
                        FbUserSession fbUserSessionA06 = C1BN.A06(interfaceC90234Iy);
                        C2YV c2yv = new C2YV(c41681s6, new C2YU());
                        C2YU c2yu = c2yv.A01;
                        c2yu.A00 = fbUserSessionA06;
                        BitSet bitSet = c2yv.A02;
                        bitSet.set(1);
                        c2yu.A02 = c2p4.A00;
                        bitSet.set(2);
                        c2yu.A03 = c2p4.A01;
                        c2yu.A01 = this.A00;
                        bitSet.set(0);
                        c2yv.A1s(AnonymousClass277.VERTICAL, EnumC45451zD.A05.A00());
                        c2yv.A1s(AnonymousClass277.END, EnumC45451zD.A03.A00());
                        c2yv.A0Z(0.0f);
                        AbstractC88894Cm.A05(bitSet, c2yv.A03, 3);
                        if (AnonymousClass050.isZeroAlphaLoggingEnabled) {
                            c2yv.A0D();
                        }
                        return c2yu;
                    }
                };
            case 20:
            case 21:
                return new C2ZE(C29V.A0B, (MigColorScheme) this.A00, false);
            case 22:
                return new C21394ALa((MigColorScheme) this.A00);
            case 23:
                SimpleUserControlBottomSheetDialogFragment simpleUserControlBottomSheetDialogFragment = new SimpleUserControlBottomSheetDialogFragment();
                C32799FcA c32799FcA = ((D5Q) this.A00).A00;
                C24750yX.A0G(c32799FcA, 0);
                simpleUserControlBottomSheetDialogFragment.A00 = c32799FcA;
                simpleUserControlBottomSheetDialogFragment.overrideColorScheme = c32799FcA.A04;
                return simpleUserControlBottomSheetDialogFragment;
            case 24:
                i = ((C24142Bb1) this.A00).A00;
                f3 = 19.2f;
                c62oA0T = AbstractC22353AkE.A0T();
                c62oA0T.setCornerRadius(f3);
                AbstractC165617oR.A10(PorterDuff.Mode.SRC_IN, c62oA0T, i);
                return c62oA0T;
            case 25:
            case 29:
            default:
                f2 = 22.2f;
                c62oA0T = AbstractC22353AkE.A0T();
                c62oA0T.setCornerRadius(f2);
                i = -1;
                AbstractC165617oR.A10(PorterDuff.Mode.SRC_IN, c62oA0T, i);
                return c62oA0T;
            case 26:
                i = ((C24142Bb1) this.A00).A00;
                f3 = 14.784f;
                c62oA0T = AbstractC22353AkE.A0T();
                c62oA0T.setCornerRadius(f3);
                AbstractC165617oR.A10(PorterDuff.Mode.SRC_IN, c62oA0T, i);
                return c62oA0T;
            case 27:
                C62O c62oA0T2 = AbstractC22353AkE.A0T();
                C24143Bb2 c24143Bb2 = (C24143Bb2) this.A00;
                c62oA0T2.setCornerRadius(24.0f);
                AbstractC165617oR.A10(PorterDuff.Mode.SRC_IN, c62oA0T2, c24143Bb2.A00);
                return c62oA0T2;
            case 28:
                c24144Bb3 = (C24144Bb3) this.A00;
                f = 19.2f;
                C62O c62oA0T3 = AbstractC22353AkE.A0T();
                c62oA0T3.setCornerRadius(f);
                AbstractC165617oR.A10(PorterDuff.Mode.SRC_IN, c62oA0T3, c24144Bb3.A00);
                return c62oA0T3;
            case 30:
                c24144Bb3 = (C24144Bb3) this.A00;
                f = 16.896f;
                C62O c62oA0T32 = AbstractC22353AkE.A0T();
                c62oA0T32.setCornerRadius(f);
                AbstractC165617oR.A10(PorterDuff.Mode.SRC_IN, c62oA0T32, c24144Bb3.A00);
                return c62oA0T32;
            case 31:
                f2 = 19.536001f;
                c62oA0T = AbstractC22353AkE.A0T();
                c62oA0T.setCornerRadius(f2);
                i = -1;
                AbstractC165617oR.A10(PorterDuff.Mode.SRC_IN, c62oA0T, i);
                return c62oA0T;
            case 32:
                c24144Bb3 = (C24144Bb3) this.A00;
                f = 12.864001f;
                C62O c62oA0T322 = AbstractC22353AkE.A0T();
                c62oA0T322.setCornerRadius(f);
                AbstractC165617oR.A10(PorterDuff.Mode.SRC_IN, c62oA0T322, c24144Bb3.A00);
                return c62oA0T322;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogo /* 33 */:
                parcelableExtra = ((FbFragmentActivity) this.A00).getIntent().getParcelableExtra("params");
                if (parcelableExtra == null) {
                    throw AnonymousClass001.A0O();
                }
            case 34:
                return A0D(this);
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginBottom /* 35 */:
                return A0B(this);
            case 36:
                return A0A(this);
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginRight /* 37 */:
                return A0M(this);
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginTop /* 38 */:
                return A0K(this);
            case C0424R.styleable.mapbox_MapView_mapbox_uiQuickZoomGestures /* 39 */:
                return A0G(this);
            case C0424R.styleable.mapbox_MapView_mapbox_uiRotateGestures /* 40 */:
                return A09(this);
            case C0424R.styleable.mapbox_MapView_mapbox_uiScrollGestures /* 41 */:
                return A07(this);
            case C0424R.styleable.mapbox_MapView_mapbox_uiTiltGestures /* 42 */:
                return A0L(this);
            case C0424R.styleable.mapbox_MapView_mapbox_uiZoomGestures /* 43 */:
                return A0I(this);
            case 44:
                return A0J(this);
            case 45:
                return A0E(this);
            case 46:
                return A08(this);
            case 47:
                return A0C(this);
            case ReportFieldString.DEFAULT_STRING_FIELD_LENGTH /* 48 */:
                return A0F(this);
            case 49:
                return A0H(this);
        }
    }
}
