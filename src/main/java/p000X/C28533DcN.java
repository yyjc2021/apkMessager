package p000X;

import android.content.Context;
import android.content.DialogInterface;
import android.view.View;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.MutableLiveData;
import androidx.recyclerview.widget.RecyclerView;
import com.facebook.advancedcryptotransport.model.PeerDevice;
import com.facebook.graphservice.tree.TreeJNI;
import com.facebook.litho.LithoView;
import com.facebook.messaging.aibot.botpicker.ugcbot.creation.parody.ParodyRepository;
import com.facebook.messaging.aibot.botpicker.ugcbot.creation.viewmodels.AiBotCreationViewModel;
import com.facebook.messaging.encryptedbackups.model.DeviceInfo;
import com.facebook.messaging.highlightstab.model.HighlightsFeedContent;
import com.facebook.messaging.model.messages.Message;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.msys.thread.customization.theme.fragment.ThemeCustomizationPickerFragment;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.orca.R;
import com.facebook.quicklog.QuickPerformanceLogger;
import com.facebook.user.model.User;
import com.facebook.xapp.messaging.threadview.theme.custom.model.ThreadThemeInfo;
import com.google.common.collect.ImmutableCollection;
import com.google.common.collect.ImmutableList;
import java.io.File;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import redex.C$StoreFenceHelper;

/* renamed from: X.DcN */
/* loaded from: classes6.dex */
public final class C28533DcN implements C4LW {

    /* renamed from: $t */
    public final int f1394$t;
    public final Object A00;
    public final Object A01;

    public C28533DcN(B64 b64) {
        this.f1394$t = 27;
        this.A01 = b64;
        this.A00 = ((RecyclerView) b64.A06).A0H;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:221:? A[RETURN, SYNTHETIC] */
    @Override // p000X.C4LW
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void onFailure(Throwable th) {
        String str;
        AbstractC62992t9 abstractC62992t9;
        Object objM410of;
        boolean z;
        QuickPerformanceLogger quickPerformanceLoggerA0C;
        int i;
        Context context;
        int i2;
        Object value;
        C23960BSx c23960BSx;
        Function1 function1;
        Object objValueOf;
        Function1 function12;
        Function0 function0;
        Context context2;
        int i3;
        switch (this.f1394$t) {
            case 0:
                Function1 function13 = (Function1) this.A00;
                Integer num = C0RG.A0C;
                C24750yX.A0G(num, 1);
                C0A c0a = new C0A();
                c0a.A00 = num;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                objValueOf = c0a;
                function1 = function13;
                function1.invoke(objValueOf);
                return;
            case 1:
                C24750yX.A0G(th, 0);
                String message = th.getMessage();
                if (message == null || !AbstractC18130li.A0V(message, "4288022", false)) {
                    context2 = (Context) this.A00;
                    i3 = 2132018427;
                } else {
                    context2 = (Context) this.A00;
                    i3 = 2132018426;
                }
                String strA0v = AbstractC22353AkE.A0v(context2, i3);
                C26747Ciu c26747Ciu = (C26747Ciu) this.A01;
                if (c26747Ciu != null) {
                    C24750yX.A0G(strA0v, 0);
                    C0WC c0wc = c26747Ciu.A00.A03;
                    while (!c0wc.AH4(c0wc.getValue(), new C23936BRn(null, null, null, null, null, strA0v, C17700kr.A00, false))) {
                    }
                    return;
                }
                return;
            case 2:
                C24750yX.A0G(th, 0);
                String message2 = th.getMessage();
                if (message2 == null || !AbstractC18130li.A0V(message2, "4288022", false)) {
                    context = (Context) this.A00;
                    i2 = 2132018427;
                } else {
                    context = (Context) this.A00;
                    i2 = 2132018426;
                }
                String strA0v2 = AbstractC22353AkE.A0v(context, i2);
                C26748Civ c26748Civ = (C26748Civ) this.A01;
                C24750yX.A0G(strA0v2, 0);
                C0WC c0wc2 = c26748Civ.A00.A0P;
                do {
                    value = c0wc2.getValue();
                    c23960BSx = (C23960BSx) value;
                } while (!c0wc2.AH4(value, C23960BSx.A00(c23960BSx.A01, c23960BSx.A00, c23960BSx.A02, c23960BSx.A04, c23960BSx.A05, strA0v2, c23960BSx.A07, c23960BSx.A06, c23960BSx.A08, c23960BSx.A09, false)));
                return;
            case 3:
                AbstractC165607oQ.A1D(AbstractC22355AkG.A08(this.A00), 2132019715, 0);
                return;
            case 4:
                quickPerformanceLoggerA0C = C273418w.A0C(((B65) this.A01).A09);
                i = 1072839188;
                quickPerformanceLoggerA0C.markerEnd(i, (short) 3);
                ((C34820Gfu) this.A00).DDQ();
                return;
            case 5:
                quickPerformanceLoggerA0C = C273418w.A0C(((B4O) this.A01).A06);
                i = 1072839062;
                quickPerformanceLoggerA0C.markerEnd(i, (short) 3);
                ((C34820Gfu) this.A00).DDQ();
                return;
            case 6:
                z = false;
                C24750yX.A0G(th, 0);
                function12 = (Function1) this.A00;
                objValueOf = Boolean.valueOf(z);
                function1 = function12;
                function1.invoke(objValueOf);
                return;
            case 7:
                C24750yX.A0G(th, 0);
                C27382Cty.A00((Context) this.A00, AbstractC10760Rg.A1C("onFailure, ", th), 1);
                return;
            case 8:
                abstractC62992t9 = (AbstractC62992t9) this.A00;
                objM410of = ImmutableList.m410of();
                abstractC62992t9.set(objM410of);
                return;
            case 9:
                C24750yX.A0G(th, 0);
                C18960nH.A0H("PeopleYouMayKnowItemActionHandler", "Failed to blacklist user", th);
                function0 = (Function0) this.A00;
                if (function0 == null) {
                    return;
                }
                function0.invoke();
                return;
            case 10:
                C24750yX.A0G(th, 0);
                C18960nH.A0H("FriendRequestsRepository", "Failed to blacklist user", th);
                function0 = (Function0) this.A00;
                function0.invoke();
                return;
            case 11:
            case 13:
                C24750yX.A0G(th, 0);
                AbstractC22352AkD.A1V(this.A00, th);
                return;
            case 12:
                ((C2JG) this.A01).A05(C29862Dzh.A00);
                ((C2JG) this.A00).A05(C29863Dzi.A00);
                return;
            case 14:
            case 26:
            case 27:
            default:
                return;
            case 15:
                C24750yX.A0G(th, 0);
                C18960nH.A0H("HighlightsTabComposerMessageSender", "Send message failure", th);
                InterfaceC30145EAf interfaceC30145EAf = ((DWs) this.A01).A0B;
                if (interfaceC30145EAf != null) {
                    interfaceC30145EAf.CFJ();
                    return;
                }
                return;
            case 16:
            case 17:
                function0 = (Function0) this.A00;
                if (function0 == null) {
                }
                function0.invoke();
                return;
            case 18:
                ((HRT) this.A01).onError(th);
                return;
            case 19:
                C24750yX.A0G(th, 0);
                String str2 = ((C27642CzD) this.A01).A05;
                String message3 = th.getMessage();
                if (message3 == null) {
                    message3 = "";
                }
                C18960nH.A0Q(str2, th, AbstractC10760Rg.A0Z("Error loading notification settings async: ", message3));
                z = true;
                function12 = (Function1) this.A00;
                objValueOf = Boolean.valueOf(z);
                function1 = function12;
                function1.invoke(objValueOf);
                return;
            case 20:
                C24750yX.A0G(th, 0);
                C18960nH.A0H("SecurityAlertsViewModel", "Failed to remove peer device", th);
                return;
            case 21:
                C24750yX.A0G(th, 0);
                C18960nH.A0R("NoteThreadKeyFetcher", th, C18M.A00(282));
                CXF cxf = (CXF) this.A01;
                ReentrantReadWriteLock reentrantReadWriteLock = cxf.A04;
                reentrantReadWriteLock.writeLock().lock();
                try {
                    cxf.A03.put(((User) this.A00).A17, new BTN(10, (Object) null, false));
                    return;
                } finally {
                    AnonymousClass001.A1L(reentrantReadWriteLock);
                }
            case 22:
                C24750yX.A0G(th, 0);
                C18960nH.A0H("ThemeCustomizationPickerFragment", "Msys: Failed to fetched theme", th);
                ThemeCustomizationPickerFragment themeCustomizationPickerFragment = (ThemeCustomizationPickerFragment) this.A01;
                C27522Cwe c27522Cwe = (C27522Cwe) C273418w.A0D(themeCustomizationPickerFragment.A0K);
                Fragment fragment = themeCustomizationPickerFragment.mParentFragment;
                View view = fragment != null ? fragment.mView : null;
                MigColorScheme migColorScheme = themeCustomizationPickerFragment.A01;
                if (migColorScheme != null) {
                    c27522Cwe.A00(view, migColorScheme);
                    themeCustomizationPickerFragment.A0z();
                    return;
                }
                str = "colorScheme";
                C24750yX.A0O(str);
                throw C0RU.createAndThrow();
            case 23:
                C24750yX.A0G(th, 0);
                C18960nH.A0R("ThreadKeyResolver", th, C18M.A00(282));
                abstractC62992t9 = (AbstractC62992t9) this.A00;
                objM410of = false;
                abstractC62992t9.set(objM410of);
                return;
            case 24:
                C24750yX.A0G(th, 0);
                C18960nH.A0H("SharedTabHostFragment", "Failed to fetch content", th);
                B68 b68 = (B68) this.A01;
                CRW crw = b68.A07;
                if (crw == null) {
                    str = "tabContentInterface";
                    C24750yX.A0O(str);
                    throw C0RU.createAndThrow();
                }
                String str3 = ((EnumC25958CLe) this.A00).finderKey;
                MigColorScheme migColorScheme2 = b68.A0A;
                if (migColorScheme2 != null) {
                    B68.A02(crw.A00.A00.ALK(migColorScheme2, str3), b68);
                    return;
                }
                str = "colorScheme";
                C24750yX.A0O(str);
                throw C0RU.createAndThrow();
            case 25:
                D9E d9e = (D9E) this.A01;
                AbstractC22357AkI.A0G(d9e.A07).A00(d9e.A05, CKC.A03);
                return;
            case 28:
                ((C27468Cvc) this.A00).A00();
                return;
            case 29:
                C24750yX.A0G(th, 0);
                C18960nH.A0N(((DWr) this.A01).A05, "Send message failure: %s", th.getMessage());
                return;
            case 30:
                ((C27471Cvf) this.A00).A00(C17700kr.A00);
                return;
            case 31:
                C24750yX.A0G(th, 0);
                InterfaceC30092E8e interfaceC30092E8e = (InterfaceC30092E8e) this.A00;
                if (interfaceC30092E8e != null) {
                    interfaceC30092E8e.CPe(false, th);
                    return;
                }
                return;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:616:0x05d6  */
    /* JADX WARN: Removed duplicated region for block: B:748:? A[RETURN, SYNTHETIC] */
    @Override // p000X.C4LW
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ void onSuccess(Object obj) {
        Function0 function0;
        HT4 ht4A0J;
        HT4 ht4A0J2;
        C23936BRn c23936BRn;
        int i;
        QuickPerformanceLogger quickPerformanceLoggerA0C;
        C23061AwO c23061AwOA0U;
        int i2;
        DialogInterface.OnClickListener onClickListener;
        HT4 ht4A0J3;
        HT4 ht4A0J4;
        Object obj2;
        Object obj3;
        HT4 ht4;
        HT4 ht4A0F;
        HT4 ht4A0J5;
        Object objA0p;
        HT4 ht42;
        HT4 ht4A0J6;
        MutableLiveData mutableLiveData;
        C22G c22gA0G;
        HT4 ht43;
        HT4 ht4A0F2;
        HT4 ht4A0J7;
        HT4 ht4A0J8;
        HT4 ht4A0J9;
        HT4 ht4A0J10;
        Object value;
        C23960BSx c23960BSx;
        HT4 ht44;
        TreeJNI treeJNIA0L;
        HT4 ht4A0J11;
        HT4 ht4A0J12;
        HT4 ht45;
        HT4 ht4A0J13;
        HT4 ht46;
        HT4 ht4A0J14;
        Function1 function1;
        Object objValueOf;
        Object obj4;
        switch (this.f1394$t) {
            case 0:
                HT4 ht47 = (HT4) obj;
                if (ht47 != null) {
                    HT4 ht4A0J15 = C18N.A0J(ht47, BFH.class, -1704445652, 1313132357);
                    String strA0t = ht4A0J15 != null ? ht4A0J15.A0t(302729301) : null;
                    HT4 ht4A0J16 = C18N.A0J(ht47, BFH.class, -1704445652, 1313132357);
                    EnumC25989CMj enumC25989CMj = ht4A0J16 != null ? (EnumC25989CMj) ht4A0J16.A0h(EnumC25989CMj.UNSET_OR_UNRECOGNIZED_ENUM_VALUE, 730835535) : null;
                    if (strA0t == null || enumC25989CMj == null) {
                        return;
                    }
                    ((ParodyRepository) this.A01).A02 = strA0t;
                    Function1 function12 = (Function1) this.A00;
                    C0B c0b = new C0B();
                    c0b.A01 = strA0t;
                    c0b.A00 = enumC25989CMj;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    objValueOf = c0b;
                    function1 = function12;
                    function1.invoke(objValueOf);
                    return;
                }
                return;
            case 1:
                HT4 ht48 = (HT4) obj;
                if (ht48 != null && (ht4A0J = C18N.A0J(ht48, BEF.class, -1073621466, -280263836)) != null && (ht4A0J2 = C18N.A0J(ht4A0J, BEE.class, 1842358085, 810657699)) != null) {
                    C26747Ciu c26747Ciu = (C26747Ciu) this.A01;
                    String strA0m = ht4A0J2.A0m();
                    String strA0t2 = ht4A0J2.A0t(-174080651);
                    if (strA0t2 == null) {
                        strA0t2 = ht4A0J2.A0t(1494782724);
                    }
                    String strA0t3 = ht4A0J2.A0t(-698352555);
                    String strA0t4 = ht4A0J2.A0t(662274248);
                    BFN bfn = (BFN) ht4A0J2.A0W(BFN.class, 1490472999, 42196336, 1110729959);
                    BFP bfp = (BFP) ht4A0J2.A0W(BFP.class, -781714344, 42196336, 461431403);
                    if (strA0m == null || strA0m.length() == 0 || strA0t2 == null || strA0t2.length() == 0) {
                        Integer num = C0RG.A01;
                        C24750yX.A0G(num, 0);
                        AbstractC26261CaW.A00(num, 400888008);
                        c23936BRn = new C23936BRn(null, null, null, null, null, "Missing required fields for image data", C17700kr.A00, false);
                    } else {
                        Integer num2 = C0RG.A00;
                        C24750yX.A0G(num2, 0);
                        AbstractC26261CaW.A00(num2, 400888008);
                        c23936BRn = new C23936BRn(bfn != null ? D9M.A00(bfn) : null, strA0m, strA0t2, strA0t3, strA0t4, null, D9M.A03(bfp), false);
                    }
                    if (c26747Ciu != null) {
                        while (!AbstractC22355AkG.A1a(c23936BRn, c26747Ciu.A00.A03)) {
                        }
                    }
                }
                Integer num3 = C0RG.A01;
                C24750yX.A0G(num3, 0);
                AbstractC26261CaW.A00(num3, 400888008);
                return;
            case 2:
                HT4 ht49 = (HT4) obj;
                if (ht49 == null || (ht4A0J9 = C18N.A0J(ht49, BEK.class, 1764977981, 615454345)) == null || (ht4A0J10 = C18N.A0J(ht4A0J9, BEJ.class, 1842358085, -1317835304)) == null) {
                    return;
                }
                C26748Civ c26748Civ = (C26748Civ) this.A01;
                String strA0m2 = ht4A0J10.A0m();
                BFN bfn2 = (BFN) ht4A0J10.A0W(BFN.class, 1490472999, 42196336, 1110729959);
                BSQ bsqA00 = bfn2 != null ? D9M.A00(bfn2) : null;
                List listA03 = D9M.A03((BFP) ht4A0J10.A0W(BFP.class, -781714344, 42196336, 461431403));
                AiBotCreationViewModel aiBotCreationViewModel = c26748Civ.A00;
                C0WC c0wc = aiBotCreationViewModel.A0P;
                do {
                    value = c0wc.getValue();
                    c23960BSx = (C23960BSx) value;
                } while (!c0wc.AH4(value, C23960BSx.A00(bsqA00, c23960BSx.A00, strA0m2, strA0m2, ((BSa) aiBotCreationViewModel.A0N.getValue()).A07, null, listA03, listA03, c23960BSx.A08, c23960BSx.A09, false)));
                return;
            case 3:
                AbstractC1519679d abstractC1519679d = (AbstractC1519679d) obj;
                if (!AbstractC22359AkK.A1Y((abstractC1519679d == null || (ht44 = (HT4) abstractC1519679d.A03) == null || (treeJNIA0L = ht44.A0L(-1295150276, C23492BAj.class, 2092017530)) == null) ? null : AbstractC22355AkG.A0n(treeJNIA0L, 126941351))) {
                    AbstractC165607oQ.A1D(AbstractC22355AkG.A08(this.A00), 2132019715, 0);
                    return;
                }
                InterfaceC875145m interfaceC875145m = ((C24480BgT) this.A01).A01;
                AbstractC165607oQ.A1O(AbstractC22353AkE.A0R(this.A00));
                C24750yX.A0G(interfaceC875145m, 0);
                if (interfaceC875145m.Baj()) {
                    interfaceC875145m.DA5(new B3e(), B3e.__redex_internal_original_name);
                    return;
                }
                return;
            case 4:
                AbstractC1519679d abstractC1519679d2 = (AbstractC1519679d) obj;
                C24750yX.A0G(abstractC1519679d2, 0);
                ((C34820Gfu) this.A00).DDQ();
                HT4 ht410 = (HT4) abstractC1519679d2.A03;
                HT4 ht4A0J17 = (ht410 == null || (ht4A0J3 = C18N.A0J(ht410, BB6.class, 1832975701, -1652619266)) == null) ? null : C18N.A0J(ht4A0J3, BB4.class, 96784904, -1453375435);
                i = 1072839188;
                B65 b65 = (B65) this.A01;
                quickPerformanceLoggerA0C = C273418w.A0C(b65.A09);
                if (ht4A0J17 != null) {
                    quickPerformanceLoggerA0C.markerEnd(1072839188, (short) 87);
                    String strA0t5 = ht4A0J17.A0t(-1857640538);
                    String strA0j = ht4A0J17.A0j();
                    c23061AwOA0U = AbstractC22361AkM.A0U(AbstractC22358AkJ.A0D(b65), b65.A08);
                    c23061AwOA0U.A0P(strA0t5);
                    c23061AwOA0U.A0J(strA0j);
                    i2 = 2132021763;
                    onClickListener = DCH.A00;
                    c23061AwOA0U.A0C(onClickListener, i2);
                    AbstractC22355AkG.A17(c23061AwOA0U);
                    return;
                }
                quickPerformanceLoggerA0C.markerEnd(i, (short) 2);
                return;
            case 5:
                AbstractC1519679d abstractC1519679d3 = (AbstractC1519679d) obj;
                C24750yX.A0G(abstractC1519679d3, 0);
                ((C34820Gfu) this.A00).DDQ();
                HT4 ht411 = (HT4) abstractC1519679d3.A03;
                HT4 ht4A0J18 = (ht411 == null || (ht4A0J4 = C18N.A0J(ht411, BBA.class, 1297160512, -255988595)) == null) ? null : C18N.A0J(ht4A0J4, BB9.class, 96784904, 1120438193);
                i = 1072839062;
                B4O b4o = (B4O) this.A01;
                quickPerformanceLoggerA0C = C273418w.A0C(b4o.A06);
                if (ht4A0J18 != null) {
                    quickPerformanceLoggerA0C.markerEnd(1072839062, (short) 87);
                    String strA0t6 = ht4A0J18.A0t(-1857640538);
                    String strA0j2 = ht4A0J18.A0j();
                    c23061AwOA0U = AbstractC22361AkM.A0U(AbstractC22358AkJ.A0D(b4o), b4o.A05);
                    c23061AwOA0U.A0P(strA0t6);
                    c23061AwOA0U.A0J(strA0j2);
                    i2 = 2132021763;
                    onClickListener = DCI.A00;
                    c23061AwOA0U.A0C(onClickListener, i2);
                    AbstractC22355AkG.A17(c23061AwOA0U);
                    return;
                }
                quickPerformanceLoggerA0C.markerEnd(i, (short) 2);
                return;
            case 6:
                if (obj != null) {
                    C27859DAp c27859DAp = (C27859DAp) this.A01;
                    AbstractC22357AkI.A0G(c27859DAp.A0A).A00(c27859DAp.A06, obj);
                }
                Function1 function13 = (Function1) this.A00;
                objValueOf = Boolean.valueOf(AnonymousClass001.A1S(obj));
                function1 = function13;
                function1.invoke(objValueOf);
                return;
            case 7:
                C27382Cty.A00((Context) this.A00, "result: Successfully Sent", 1);
                return;
            case 8:
                AbstractC1519679d abstractC1519679d4 = (AbstractC1519679d) obj;
                if (abstractC1519679d4 == null || (obj2 = (InterfaceC30179EBn) abstractC1519679d4.A03) == null || (obj3 = (InterfaceC30178EBm) ((HT4) obj2).A0L(-1898788623, C23868BOv.class, 1345705736)) == null) {
                    ((AbstractC62992t9) this.A00).set(ImmutableList.m410of());
                    return;
                }
                ImmutableList immutableListA0x = AbstractC165607oQ.A0x((HT4) obj3, C23867BOu.class, 1559801053, 255412484);
                AbstractC62992t9 abstractC62992t9 = (AbstractC62992t9) this.A00;
                Cr3 cr3 = (Cr3) this.A01;
                List<Object> listA0m = AbstractC12100Xa.A0m(immutableListA0x);
                ArrayList arrayListA1R = AnonymousClass177.A1R(listA0m);
                for (Object obj5 : listA0m) {
                    C24750yX.A0G(obj5, 0);
                    HT4 ht412 = (HT4) obj5;
                    List listA13 = AbstractC22359AkK.A13(new String[]{ht412.A0t(-1969347631), ht412.A0t(104069929)});
                    String str = "";
                    String strA0b = !listA13.isEmpty() ? AbstractC12100Xa.A0b(" ", "", "", listA13, null, -1) : "";
                    String strA0t7 = ht412.A0t(-139935956);
                    Long lA0n = strA0t7 != null ? AbstractC22360AkL.A0n(Long.parseLong(strA0t7)) : null;
                    String strA0t8 = ht412.A0t(1457964180);
                    String strA0t9 = ht412.A0t(25209764);
                    if (strA0t9 != null) {
                        str = strA0t9;
                    }
                    arrayListA1R.add(new DeviceInfo(lA0n, strA0b, strA0t8, str));
                }
                abstractC62992t9.set(ImmutableList.copyOf((Collection) arrayListA1R));
                long size = AbstractC12100Xa.A0m(immutableListA0x).size();
                C48c c48cA0A = C273418w.A0A(cr3.A01);
                c48cA0A.CkB(AbstractC93754aD.A0a(cr3.A02, C1DM.A6D), size);
                c48cA0A.commitImmediately();
                return;
            case 9:
                function0 = (Function0) this.A01;
                if (function0 == null) {
                    return;
                }
                function0.invoke();
                return;
            case 10:
                obj4 = this.A01;
                function0 = (Function0) obj4;
                function0.invoke();
                return;
            case 11:
                AbstractC1519679d abstractC1519679d5 = (AbstractC1519679d) obj;
                objA0p = (abstractC1519679d5 == null || (ht4 = (HT4) abstractC1519679d5.A03) == null || (ht4A0F = AbstractC165607oQ.A0F(ht4, BCL.class, 352305677)) == null || (ht4A0J5 = C18N.A0J(ht4A0F, BCK.class, 1091464861, 1863182133)) == null) ? null : C18N.A0p(AbstractC93764aE.A0R(ht4A0J5, -714827870));
                AbstractC22352AkD.A1V(this.A01, objA0p);
                return;
            case 12:
                ((C2JG) this.A01).A05(E3Z.A00(obj, 47));
                ((C2JG) this.A00).A05(C29864Dzj.A00);
                return;
            case 13:
                AbstractC1519679d abstractC1519679d6 = (AbstractC1519679d) obj;
                if (abstractC1519679d6 != null && (ht42 = (HT4) abstractC1519679d6.A03) != null && (ht4A0J6 = C18N.A0J(ht42, BCU.class, 805266312, 92035722)) != null) {
                    objA0p = ht4A0J6.A0t(282204136);
                }
                AbstractC22352AkD.A1V(this.A01, objA0p);
                return;
            case 14:
                ThreadKey threadKey = (ThreadKey) obj;
                if (threadKey != null) {
                    ((C1CI) AbstractC165617oR.A0o(this.A00)).A06(new RunnableC28729Dfq((EVe) this.A01, threadKey));
                    return;
                }
                return;
            case 15:
                C32977FgV c32977FgV = (C32977FgV) obj;
                if (c32977FgV != null) {
                    DWs dWs = (DWs) this.A01;
                    BSQ bsq = (BSQ) this.A00;
                    DWs.A03(dWs);
                    C52312Tn c52312Tn = (C52312Tn) AbstractC29061Hl.A06(dWs.A01, 66929);
                    String str2 = bsq.A01;
                    if (str2 != null) {
                        String str3 = c32977FgV.A02;
                        HighlightsFeedContent highlightsFeedContent = dWs.A0A;
                        String str4 = highlightsFeedContent.A0O;
                        Long l = highlightsFeedContent.A0L;
                        C24750yX.A0K(l, AbstractC44809L6o.A00(0));
                        c52312Tn.A00(l.longValue(), str3, C273418w.A00(dWs.A03), str4, str2, highlightsFeedContent.A0V);
                        return;
                    }
                    return;
                }
                return;
            case 16:
                HT4 ht413 = (HT4) obj;
                if (ht413 == null || (ht4A0J11 = C18N.A0J(ht413, BN3.class, 308773152, -59921941)) == null) {
                    return;
                }
                HT4 ht4A0K = AbstractC165647oU.A0K(ht4A0J11, BN2.class, 20177218, 1148695444);
                String strA0m3 = ht4A0K.A0m();
                String strA0t10 = ht4A0K.A0t(752641086);
                String strA0t11 = ht4A0K.A0t(1879474642);
                String strA0Y = strA0t11 != null ? AbstractC18140lj.A0Y(AbstractC18140lj.A0Y(strA0t11, "\n", ""), "\r", "") : null;
                if (AbstractC29281Ij.A09(strA0m3) || AbstractC29281Ij.A09(strA0t10) || AbstractC29281Ij.A09(strA0Y)) {
                    return;
                }
                C0KJ.A01((File) this.A01, AbstractC10760Rg.A0o(strA0m3, strA0t10, strA0Y, '\n', '\n'), AnonymousClass062.A05);
                function0 = (Function0) this.A00;
                if (function0 == null) {
                    return;
                }
                function0.invoke();
                return;
            case 17:
                HT4 ht414 = (HT4) obj;
                if (ht414 == null || (ht4A0J12 = C18N.A0J(ht414, BN6.class, 112202875, 607481254)) == null) {
                    return;
                }
                HT4 ht4A0K2 = AbstractC165647oU.A0K(ht4A0J12, BN5.class, 20177218, 863718923);
                String strA0m4 = ht4A0K2.A0m();
                String strA0t12 = ht4A0K2.A0t(752641086);
                String strA0t13 = ht4A0K2.A0t(1879474642);
                String strA0Y2 = strA0t13 != null ? AbstractC18140lj.A0Y(AbstractC18140lj.A0Y(strA0t13, "\n", ""), "\r", "") : null;
                if (AbstractC29281Ij.A09(strA0m4) || AbstractC29281Ij.A09(strA0t12) || AbstractC29281Ij.A09(strA0Y2)) {
                    return;
                }
                C0KJ.A01((File) this.A01, AbstractC10760Rg.A0o(strA0m4, strA0t12, strA0Y2, '\n', '\n'), AnonymousClass062.A05);
                function0 = (Function0) this.A00;
                if (function0 == null) {
                }
                function0.invoke();
                return;
            case 18:
                ((InterfaceC36416HRw) this.A01).onSuccess();
                return;
            case 19:
                AbstractC22352AkD.A1V(this.A00, obj);
                return;
            case 20:
                ImmutableCollection immutableCollection = (ImmutableCollection) obj;
                if (immutableCollection != null) {
                    PeerDevice peerDevice = (PeerDevice) this.A00;
                    C23150Ay2 c23150Ay2 = (C23150Ay2) this.A01;
                    ArrayList arrayListA0t = AnonymousClass001.A0t();
                    C4GG c4ggA0e = C18N.A0e(immutableCollection);
                    while (c4ggA0e.hasNext()) {
                        PeerDevice peerDevice2 = (PeerDevice) c4ggA0e.next();
                        AbstractC22358AkJ.A1V(peerDevice2.A07, peerDevice.A07, peerDevice2, arrayListA0t);
                    }
                    AbstractC22357AkI.A0G(c23150Ay2.A03).A00((MutableLiveData) c23150Ay2.A07.getValue(), arrayListA0t);
                    return;
                }
                return;
            case 21:
                CXF cxf = (CXF) this.A01;
                ReentrantReadWriteLock reentrantReadWriteLock = cxf.A04;
                reentrantReadWriteLock.writeLock().lock();
                try {
                    cxf.A03.put(((User) this.A00).A17, new BTN(10, obj, false));
                    return;
                } finally {
                    AnonymousClass001.A1L(reentrantReadWriteLock);
                }
            case 22:
                BTS bts = (BTS) obj;
                if (bts != null) {
                    ThemeCustomizationPickerFragment themeCustomizationPickerFragment = (ThemeCustomizationPickerFragment) this.A01;
                    C41681s6 c41681s6 = (C41681s6) this.A00;
                    ThreadThemeInfo threadThemeInfo = (ThreadThemeInfo) bts.A00;
                    long j = threadThemeInfo.A0S;
                    ImmutableList immutableList = (ImmutableList) bts.A01;
                    LithoView lithoView = themeCustomizationPickerFragment.A00;
                    if (lithoView != null) {
                        lithoView.A10(ThemeCustomizationPickerFragment.A06(c41681s6, themeCustomizationPickerFragment, threadThemeInfo, immutableList, j));
                        return;
                    }
                    return;
                }
                C18960nH.A0E("ThemeCustomizationPickerFragment", "Msys: null fetched theme");
                ThemeCustomizationPickerFragment themeCustomizationPickerFragment2 = (ThemeCustomizationPickerFragment) this.A01;
                C27522Cwe c27522Cwe = (C27522Cwe) C273418w.A0D(themeCustomizationPickerFragment2.A0K);
                Fragment fragment = themeCustomizationPickerFragment2.mParentFragment;
                View view = fragment != null ? fragment.mView : null;
                MigColorScheme migColorScheme = themeCustomizationPickerFragment2.A01;
                if (migColorScheme == null) {
                    AbstractC22352AkD.A15();
                    throw C0RU.createAndThrow();
                }
                c27522Cwe.A00(view, migColorScheme);
                themeCustomizationPickerFragment2.A0z();
                return;
            case 23:
                ((AbstractC62992t9) this.A00).set(AnonymousClass001.A0K());
                if (obj != null) {
                    ((List) this.A01).add(obj);
                    return;
                }
                return;
            case 24:
                B68.A02((C1GB) obj, (B68) this.A01);
                return;
            case 25:
                List listA0x = AbstractC22355AkG.A0x(obj);
                boolean zIsEmpty = listA0x.isEmpty();
                D9E d9e = (D9E) this.A01;
                C273418w c273418w = d9e.A07;
                if (zIsEmpty) {
                    AbstractC22357AkI.A0G(c273418w).A00(d9e.A05, CKC.A02);
                    if (!d9e.A0F.isEmpty()) {
                        AbstractC22356AkH.A1S(this.A00);
                        c22gA0G = AbstractC22357AkI.A0G(d9e.A07);
                        mutableLiveData = d9e.A02;
                        c22gA0G.A00(mutableLiveData, EnumC25923CJv.A05);
                    }
                } else {
                    AbstractC22357AkI.A0G(c273418w).A00(d9e.A05, CKC.A04);
                    mutableLiveData = d9e.A02;
                    if (mutableLiveData.getValue() == EnumC25923CJv.A04) {
                        c22gA0G = AbstractC22357AkI.A0G(d9e.A07);
                        c22gA0G.A00(mutableLiveData, EnumC25923CJv.A05);
                    }
                }
                ArrayList arrayListA0t2 = AnonymousClass001.A0t();
                for (Object obj6 : listA0x) {
                    if (!d9e.A0F.contains(obj6)) {
                        arrayListA0t2.add(obj6);
                    }
                }
                AbstractC22357AkI.A0G(d9e.A07).A00(d9e.A03, arrayListA0t2);
                d9e.A00 += d9e.A03();
                return;
            case 26:
                ((AbstractC26205CYm) this.A01).A00 = AbstractC12100Xa.A0G(AbstractC22355AkG.A0y(obj).values());
                obj4 = this.A00;
                function0 = (Function0) obj4;
                function0.invoke();
                return;
            case 27:
                Collection collection = (Collection) obj;
                boolean zA01 = C0DB.A01(collection);
                Object obj7 = this.A01;
                if (!zA01) {
                    ((B64) obj7).A05.A03();
                    ImmutableList immutableListCopyOf = ImmutableList.copyOf(AbstractC88604Ay.A00(collection));
                    C30468EOs c30468EOs = (C30468EOs) this.A00;
                    c30468EOs.A00 = immutableListCopyOf;
                    c30468EOs.A07();
                    return;
                }
                B64 b64 = (B64) obj7;
                b64.A05.A04();
                C0M4 c0m4 = b64.A0B;
                if (C0BV.A01(((MigColorScheme) c0m4.get()).BHB())) {
                    ((TextView) AbstractC22352AkD.A07(b64, R.id._name_removed__res_0x7f0b0a12)).setTextColor(((MigColorScheme) c0m4.get()).B7T());
                    return;
                }
                return;
            case 28:
                AbstractC1519679d abstractC1519679d7 = (AbstractC1519679d) obj;
                if (abstractC1519679d7 == null || (ht45 = (HT4) abstractC1519679d7.A03) == null) {
                    return;
                }
                HT4 ht4A0F3 = AbstractC165607oQ.A0F(ht45, BLJ.class, 926227452);
                if (ht4A0F3 == null || (ht4A0J13 = C18N.A0J(ht4A0F3, BLI.class, 92645877, -2112658714)) == null || (ht46 = (HT4) ht4A0J13.A0N(BLH.class, 137051997)) == null || (ht4A0J14 = C18N.A0J(ht46, BLG.class, 1024603911, -1870764324)) == null) {
                    ((C27468Cvc) this.A00).A00();
                    return;
                }
                int intValue = ht4A0J14.getIntValue(-1577037612);
                ArrayList arrayListA0t3 = AnonymousClass001.A0t();
                C4GG c4ggA0h = AbstractC93754aD.A0h(ht4A0J14, BLF.class, 51098151, 473939180);
                C24750yX.A0C(c4ggA0h);
                while (c4ggA0h.hasNext()) {
                    HT4 ht4A0V = AbstractC93734aB.A0V(c4ggA0h);
                    arrayListA0t3.add(new BRZ(ht4A0V.A0t(133788987), ht4A0V.A0t(1331805594), ht4A0V.A0t(1782139044), 6));
                }
                BTF btf = new BTF(intValue, 9, arrayListA0t3);
                CD9 cd9 = ((C27468Cvc) this.A00).A00;
                if (cd9.A03.get()) {
                    AbstractC22353AkE.A0k(((CHM) cd9).A04).A01(CDM.A00);
                    ((C23131Axi) cd9.A04.getValue()).A01.postValue(btf);
                    return;
                }
                return;
            case 29:
                DWr dWr = (DWr) this.A01;
                if (dWr.A06) {
                    AnonymousClass001.A09().postDelayed(new RunnableC28650DeZ(dWr), 1000L);
                    return;
                }
                int iA00 = DWr.A00((Message) this.A00, dWr);
                EB0 eb0 = dWr.A04;
                if (eb0 != null) {
                    eb0.CPO(iA00);
                }
                if (dWr.A03.A09) {
                    return;
                }
                AbstractC272018e.A05(83299);
                Context context = dWr.A00;
                D16.A00(context, C18N.A0t(context, 2132029257));
                return;
            case 30:
                AbstractC1519679d abstractC1519679d8 = (AbstractC1519679d) obj;
                C27471Cvf c27471Cvf = (C27471Cvf) this.A00;
                List listA0x2 = (abstractC1519679d8 == null || (ht43 = (HT4) abstractC1519679d8.A03) == null || (ht4A0F2 = AbstractC165607oQ.A0F(ht43, C23795BMa.class, 1258977541)) == null || (ht4A0J7 = C18N.A0J(ht4A0F2, BMZ.class, 1091464861, -847931818)) == null || (ht4A0J8 = C18N.A0J(ht4A0J7, BMY.class, 935792774, 742302989)) == null) ? C17700kr.A00 : AbstractC165607oQ.A0x(ht4A0J8, BMX.class, 18903823, -1002586429);
                ArrayList arrayListA0t4 = AnonymousClass001.A0t();
                Iterator it = listA0x2.iterator();
                while (it.hasNext()) {
                    String strA0n = AbstractC93734aB.A0V(it).A0n();
                    if (strA0n != null) {
                        arrayListA0t4.add(strA0n);
                    }
                }
                c27471Cvf.A00(arrayListA0t4);
                return;
            case 31:
                InterfaceC30092E8e interfaceC30092E8e = (InterfaceC30092E8e) this.A00;
                if (interfaceC30092E8e != null) {
                    interfaceC30092E8e.CPe(true, null);
                    return;
                }
                return;
            default:
                return;
        }
    }

    public C28533DcN(Object obj, Object obj2, int i) {
        this.f1394$t = i;
        this.A01 = obj2;
        this.A00 = obj;
    }
}
