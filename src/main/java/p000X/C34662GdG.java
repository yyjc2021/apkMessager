package p000X;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContextable;
import com.facebook.messaging.graph.contactinfomenu.contactbottomsheet.ContactBottomSheetDialogFragment;
import com.facebook.messaging.montage.model.MontageBucketPreview;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.presence.api.model.Note;
import com.facebook.user.model.User;
import com.google.common.collect.ImmutableList;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.jvm.functions.Function0;
import redex.C$StoreFenceHelper;

/* renamed from: X.GdG */
/* loaded from: classes7.dex */
public final class C34662GdG implements CallerContextable {
    public static final String __redex_internal_original_name = "ContactInfoMenuController";
    public Context A00;
    public JY9 A01;
    public C0X0 A02;
    public FUc A03;
    public C33758FvC A04;

    /* JADX WARN: Removed duplicated region for block: B:113:0x0085  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x0108  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x01ab  */
    /* JADX WARN: Removed duplicated region for block: B:152:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void A00(View view, C2w4 c2w4, FbUserSession fbUserSession, C34662GdG c34662GdG, C48U c48u, MontageBucketPreview montageBucketPreview, GBI gbi, EnumC32441FKi enumC32441FKi, MigColorScheme migColorScheme, Note note, User user, String str, Function0 function0, int i) {
        String str2;
        String str3;
        C32817Fce c32817Fce;
        Context context = c34662GdG.A00;
        C34221GDe c34221GDe = (C34221GDe) AbstractC29061Hl.A04(context, fbUserSession, 99744);
        String strA1H = ECF.A1H(user);
        if (c34221GDe.A05 != null || c34221GDe.A04 != null) {
            C34221GDe.A00(FOD.CONTACT_LONGPRESS, c34221GDe, strA1H);
        }
        boolean z = false;
        switch (str.hashCode()) {
            case -1819061892:
                if (str.equals(C18M.A00(1566))) {
                    str2 = "ContactMenuItemsForActiveNowTrayMemoryPog";
                    c32817Fce = new C32817Fce();
                    c32817Fce.A09 = str2;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    c32817Fce.A00 = context;
                    c32817Fce.A08 = user;
                    C0X0 c0x0 = c34662GdG.A02;
                    c32817Fce.A01 = c0x0;
                    c32817Fce.A02 = fbUserSession;
                    C33758FvC c33758FvC = c34662GdG.A04;
                    c32817Fce.A03 = c33758FvC;
                    c32817Fce.A06 = gbi;
                    c32817Fce.A07 = note;
                    c32817Fce.A05 = montageBucketPreview;
                    c32817Fce.A04 = c48u;
                    C33648FtC c33648FtC = (C33648FtC) C1Y5.A00("com_facebook_messaging_graph_plugins_interfaces_contactinfomenuitem_ContactInfoMenuItemInterfaceSpec", c32817Fce.A09, new Object[]{c32817Fce.A00, user, c0x0, Integer.valueOf(i), str, fbUserSession, c33758FvC, c2w4, enumC32441FKi, gbi, note, montageBucketPreview, c48u, Boolean.valueOf(z)});
                    C32632FSf c32632FSf = new C32632FSf();
                    c32632FSf.A00 = c33648FtC;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    if (str.equals("contact_manager_long_click")) {
                        ArrayList arrayListAg9 = c33648FtC.A00.Ag9();
                        C24750yX.A0C(arrayListAg9);
                        if (arrayListAg9.isEmpty()) {
                            return;
                        }
                        C273318u.A05(context, 68400);
                        if (migColorScheme == null) {
                            throw AnonymousClass001.A0P("Required value was null.");
                        }
                        EOX eoxA00 = GQ3.A00(view, migColorScheme, 5);
                        c34662GdG.A01 = eoxA00;
                        K2O k2o = eoxA00.A04;
                        Iterator it = arrayListAg9.iterator();
                        while (it.hasNext()) {
                            C34219GDc c34219GDc = (C34219GDc) it.next();
                            k2o.add(0, c34219GDc.A00, 0, c34219GDc.A02);
                        }
                        Context context2 = c34662GdG.A00;
                        Gb8 gb8 = new Gb8(c2w4, fbUserSession, C27791Ba.A00(context2, 99564), AbstractC29061Hl.A00(context2, fbUserSession, 99744), c34662GdG, c32632FSf, user, str, arrayListAg9, function0, i);
                        JY9 jy9 = c34662GdG.A01;
                        if (jy9 != null) {
                            jy9.A01 = gb8;
                            jy9.A01();
                            return;
                        }
                        return;
                    }
                    ImmutableList.Builder builder = ImmutableList.builder();
                    ArrayList arrayListAg92 = c32632FSf.A00.A00.Ag9();
                    C24750yX.A0C(arrayListAg92);
                    Iterator it2 = arrayListAg92.iterator();
                    while (it2.hasNext()) {
                        C34219GDc c34219GDc2 = (C34219GDc) it2.next();
                        C24750yX.A0G(c34219GDc2, 0);
                        int i2 = c34219GDc2.A00;
                        EnumC34131dQ enumC34131dQA00 = c34219GDc2.A00();
                        C24750yX.A0C(enumC34131dQA00);
                        String str4 = c34219GDc2.A02;
                        C24750yX.A0C(str4);
                        boolean z2 = c34219GDc2.A03;
                        String str5 = c34219GDc2.A01;
                        C24750yX.A0C(str5);
                        C32738FaX c32738FaX = new C32738FaX();
                        c32738FaX.A00 = i2;
                        c32738FaX.A01 = enumC34131dQA00;
                        c32738FaX.A03 = str4;
                        c32738FaX.A04 = z2;
                        c32738FaX.A02 = str5;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        builder.add((Object) c32738FaX);
                    }
                    ImmutableList immutableListA01 = C1C4.A01(builder);
                    if (immutableListA01.isEmpty()) {
                        return;
                    }
                    C35122Gkw c35122Gkw = new C35122Gkw(fbUserSession, c34662GdG, c32632FSf, user);
                    C0X0 c0x02 = c34662GdG.A02;
                    C24750yX.A0G(c0x02, 0);
                    H9B h9b = new H9B();
                    h9b.fragmentManager = c0x02;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    if (migColorScheme != null) {
                        h9b.colorScheme = migColorScheme;
                        h9b.items = immutableListA01;
                        h9b.bottomSheetCallback = c35122Gkw;
                        h9b.user = user;
                        FUc fUc = new FUc();
                        fUc.A00 = h9b;
                        ContactBottomSheetDialogFragment contactBottomSheetDialogFragment = new ContactBottomSheetDialogFragment();
                        contactBottomSheetDialogFragment.overrideColorScheme = h9b.colorScheme;
                        Bundle bundleA0G = C18N.A0G();
                        bundleA0G.putSerializable("builder_key", h9b);
                        contactBottomSheetDialogFragment.setArguments(bundleA0G);
                        fUc.A01 = contactBottomSheetDialogFragment;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        c34662GdG.A03 = fUc;
                        contactBottomSheetDialogFragment.A0x(fUc.A00.fragmentManager, "contact_bottom_sheet_fragment_tag");
                        return;
                    }
                    return;
                }
                return;
            case -1573191092:
                str3 = "people_an_tray_long_click";
                if (str.equals(str3)) {
                    return;
                }
                c32817Fce = new C32817Fce();
                c32817Fce.A09 = "ContactMenuItemsForActiveNowTray";
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                c32817Fce.A00 = context;
                z = true;
                c32817Fce.A08 = user;
                C0X0 c0x03 = c34662GdG.A02;
                c32817Fce.A01 = c0x03;
                c32817Fce.A02 = fbUserSession;
                C33758FvC c33758FvC2 = c34662GdG.A04;
                c32817Fce.A03 = c33758FvC2;
                c32817Fce.A06 = gbi;
                c32817Fce.A07 = note;
                c32817Fce.A05 = montageBucketPreview;
                c32817Fce.A04 = c48u;
                C33648FtC c33648FtC2 = (C33648FtC) C1Y5.A00("com_facebook_messaging_graph_plugins_interfaces_contactinfomenuitem_ContactInfoMenuItemInterfaceSpec", c32817Fce.A09, new Object[]{c32817Fce.A00, user, c0x03, Integer.valueOf(i), str, fbUserSession, c33758FvC2, c2w4, enumC32441FKi, gbi, note, montageBucketPreview, c48u, Boolean.valueOf(z)});
                C32632FSf c32632FSf2 = new C32632FSf();
                c32632FSf2.A00 = c33648FtC2;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                if (str.equals("contact_manager_long_click")) {
                }
                break;
            case -1329370001:
                str3 = "inbox_close_connections_long_click";
                if (str.equals(str3)) {
                }
                break;
            case -578602922:
                if (!str.equals("contact_manager_long_click")) {
                    return;
                }
                str2 = "ContactMenuItemsForContactManager";
                c32817Fce = new C32817Fce();
                c32817Fce.A09 = str2;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                c32817Fce.A00 = context;
                c32817Fce.A08 = user;
                C0X0 c0x032 = c34662GdG.A02;
                c32817Fce.A01 = c0x032;
                c32817Fce.A02 = fbUserSession;
                C33758FvC c33758FvC22 = c34662GdG.A04;
                c32817Fce.A03 = c33758FvC22;
                c32817Fce.A06 = gbi;
                c32817Fce.A07 = note;
                c32817Fce.A05 = montageBucketPreview;
                c32817Fce.A04 = c48u;
                C33648FtC c33648FtC22 = (C33648FtC) C1Y5.A00("com_facebook_messaging_graph_plugins_interfaces_contactinfomenuitem_ContactInfoMenuItemInterfaceSpec", c32817Fce.A09, new Object[]{c32817Fce.A00, user, c0x032, Integer.valueOf(i), str, fbUserSession, c33758FvC22, c2w4, enumC32441FKi, gbi, note, montageBucketPreview, c48u, Boolean.valueOf(z)});
                C32632FSf c32632FSf22 = new C32632FSf();
                c32632FSf22.A00 = c33648FtC22;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                if (str.equals("contact_manager_long_click")) {
                }
                break;
            case -520486493:
                if (!str.equals("inbox_tray_note_prompt_long_click")) {
                    return;
                }
                str2 = "ContactMenuItemsForNotePromptPog";
                c32817Fce = new C32817Fce();
                c32817Fce.A09 = str2;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                c32817Fce.A00 = context;
                c32817Fce.A08 = user;
                C0X0 c0x0322 = c34662GdG.A02;
                c32817Fce.A01 = c0x0322;
                c32817Fce.A02 = fbUserSession;
                C33758FvC c33758FvC222 = c34662GdG.A04;
                c32817Fce.A03 = c33758FvC222;
                c32817Fce.A06 = gbi;
                c32817Fce.A07 = note;
                c32817Fce.A05 = montageBucketPreview;
                c32817Fce.A04 = c48u;
                C33648FtC c33648FtC222 = (C33648FtC) C1Y5.A00("com_facebook_messaging_graph_plugins_interfaces_contactinfomenuitem_ContactInfoMenuItemInterfaceSpec", c32817Fce.A09, new Object[]{c32817Fce.A00, user, c0x0322, Integer.valueOf(i), str, fbUserSession, c33758FvC222, c2w4, enumC32441FKi, gbi, note, montageBucketPreview, c48u, Boolean.valueOf(z)});
                C32632FSf c32632FSf222 = new C32632FSf();
                c32632FSf222.A00 = c33648FtC222;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                if (str.equals("contact_manager_long_click")) {
                }
                break;
            case 379114192:
                str3 = "see_all_active";
                if (str.equals(str3)) {
                }
                break;
            case 384909102:
                if (!str.equals("universal_search_noncontact_long_click")) {
                    return;
                }
                str2 = "ContactMenuItemsForUniversalSearchNoncontacts";
                c32817Fce = new C32817Fce();
                c32817Fce.A09 = str2;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                c32817Fce.A00 = context;
                c32817Fce.A08 = user;
                C0X0 c0x03222 = c34662GdG.A02;
                c32817Fce.A01 = c0x03222;
                c32817Fce.A02 = fbUserSession;
                C33758FvC c33758FvC2222 = c34662GdG.A04;
                c32817Fce.A03 = c33758FvC2222;
                c32817Fce.A06 = gbi;
                c32817Fce.A07 = note;
                c32817Fce.A05 = montageBucketPreview;
                c32817Fce.A04 = c48u;
                C33648FtC c33648FtC2222 = (C33648FtC) C1Y5.A00("com_facebook_messaging_graph_plugins_interfaces_contactinfomenuitem_ContactInfoMenuItemInterfaceSpec", c32817Fce.A09, new Object[]{c32817Fce.A00, user, c0x03222, Integer.valueOf(i), str, fbUserSession, c33758FvC2222, c2w4, enumC32441FKi, gbi, note, montageBucketPreview, c48u, Boolean.valueOf(z)});
                C32632FSf c32632FSf2222 = new C32632FSf();
                c32632FSf2222.A00 = c33648FtC2222;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                if (str.equals("contact_manager_long_click")) {
                }
                break;
            case 468594311:
                if (!str.equals("universal_search_contact_long_click")) {
                    return;
                }
                str2 = "ContactMenuItemsForUniversalSearchContacts";
                c32817Fce = new C32817Fce();
                c32817Fce.A09 = str2;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                c32817Fce.A00 = context;
                c32817Fce.A08 = user;
                C0X0 c0x032222 = c34662GdG.A02;
                c32817Fce.A01 = c0x032222;
                c32817Fce.A02 = fbUserSession;
                C33758FvC c33758FvC22222 = c34662GdG.A04;
                c32817Fce.A03 = c33758FvC22222;
                c32817Fce.A06 = gbi;
                c32817Fce.A07 = note;
                c32817Fce.A05 = montageBucketPreview;
                c32817Fce.A04 = c48u;
                C33648FtC c33648FtC22222 = (C33648FtC) C1Y5.A00("com_facebook_messaging_graph_plugins_interfaces_contactinfomenuitem_ContactInfoMenuItemInterfaceSpec", c32817Fce.A09, new Object[]{c32817Fce.A00, user, c0x032222, Integer.valueOf(i), str, fbUserSession, c33758FvC22222, c2w4, enumC32441FKi, gbi, note, montageBucketPreview, c48u, Boolean.valueOf(z)});
                C32632FSf c32632FSf22222 = new C32632FSf();
                c32632FSf22222.A00 = c33648FtC22222;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                if (str.equals("contact_manager_long_click")) {
                }
                break;
            case 1434557842:
                if (!str.equals("unread_reels_an_tray_long_click")) {
                    return;
                }
                str2 = "ContactMenuItemsForActiveNowTrayUnreadReelsPog";
                c32817Fce = new C32817Fce();
                c32817Fce.A09 = str2;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                c32817Fce.A00 = context;
                c32817Fce.A08 = user;
                C0X0 c0x0322222 = c34662GdG.A02;
                c32817Fce.A01 = c0x0322222;
                c32817Fce.A02 = fbUserSession;
                C33758FvC c33758FvC222222 = c34662GdG.A04;
                c32817Fce.A03 = c33758FvC222222;
                c32817Fce.A06 = gbi;
                c32817Fce.A07 = note;
                c32817Fce.A05 = montageBucketPreview;
                c32817Fce.A04 = c48u;
                C33648FtC c33648FtC222222 = (C33648FtC) C1Y5.A00("com_facebook_messaging_graph_plugins_interfaces_contactinfomenuitem_ContactInfoMenuItemInterfaceSpec", c32817Fce.A09, new Object[]{c32817Fce.A00, user, c0x0322222, Integer.valueOf(i), str, fbUserSession, c33758FvC222222, c2w4, enumC32441FKi, gbi, note, montageBucketPreview, c48u, Boolean.valueOf(z)});
                C32632FSf c32632FSf222222 = new C32632FSf();
                c32632FSf222222.A00 = c33648FtC222222;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                if (str.equals("contact_manager_long_click")) {
                }
                break;
            case 1852541173:
                str3 = "inbox_an_tray_long_click";
                if (str.equals(str3)) {
                }
                break;
            case 1854692882:
                if (!str.equals("universal_search_people_you_may_know_long_click")) {
                    return;
                }
                str2 = "ContactMenuItemsForUniversalSearchPYMK";
                c32817Fce = new C32817Fce();
                c32817Fce.A09 = str2;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                c32817Fce.A00 = context;
                c32817Fce.A08 = user;
                C0X0 c0x03222222 = c34662GdG.A02;
                c32817Fce.A01 = c0x03222222;
                c32817Fce.A02 = fbUserSession;
                C33758FvC c33758FvC2222222 = c34662GdG.A04;
                c32817Fce.A03 = c33758FvC2222222;
                c32817Fce.A06 = gbi;
                c32817Fce.A07 = note;
                c32817Fce.A05 = montageBucketPreview;
                c32817Fce.A04 = c48u;
                C33648FtC c33648FtC2222222 = (C33648FtC) C1Y5.A00("com_facebook_messaging_graph_plugins_interfaces_contactinfomenuitem_ContactInfoMenuItemInterfaceSpec", c32817Fce.A09, new Object[]{c32817Fce.A00, user, c0x03222222, Integer.valueOf(i), str, fbUserSession, c33758FvC2222222, c2w4, enumC32441FKi, gbi, note, montageBucketPreview, c48u, Boolean.valueOf(z)});
                C32632FSf c32632FSf2222222 = new C32632FSf();
                c32632FSf2222222.A00 = c33648FtC2222222;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                if (str.equals("contact_manager_long_click")) {
                }
                break;
            default:
                return;
        }
    }

    public final void A01() {
        FUc fUc = this.A03;
        if (fUc != null) {
            ContactBottomSheetDialogFragment contactBottomSheetDialogFragment = fUc.A01;
            if (contactBottomSheetDialogFragment != null && contactBottomSheetDialogFragment.isAdded() && !contactBottomSheetDialogFragment.isStateSaved()) {
                contactBottomSheetDialogFragment.A0z();
            }
            this.A03 = null;
        }
        JY9 jy9 = this.A01;
        if (jy9 != null) {
            jy9.A05.A01();
            this.A01 = null;
        }
    }
}
