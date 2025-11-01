package p000X;

import android.app.Activity;
import android.content.Context;
import android.content.res.Resources;
import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.RepeatOnLifecycleKt;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.errorreporting.field.ReportFieldString;
import com.facebook.fbavatar.sticker.repository.messaging.artifacto.AvatarStickerArtifactoMediator;
import com.facebook.litho.LithoView;
import com.facebook.messaging.aibot.botpicker.ugcbot.creation.viewmodels.AiBotCreationViewModel;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.mapbox.mapboxsdk.C0424R;
import dalvik.annotation.optimization.NeverInline;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.jvm.functions.Function2;
import redex.C$StoreFenceHelper;

/* renamed from: X.Akq */
/* loaded from: classes6.dex */
public final class C22390Akq extends C0NU implements Function2 {

    /* renamed from: $t */
    public final int f870$t;
    public int A00;
    public Object A01;
    public Object A02;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C22390Akq(InterfaceC09350Kg interfaceC09350Kg, Function2 function2) {
        super(2, interfaceC09350Kg);
        this.f870$t = 7;
        this.A01 = function2;
    }

    public static Object A00(Object obj, C22390Akq c22390Akq) {
        if (c22390Akq.A00 != 0) {
            throw AnonymousClass001.A0N();
        }
        C0AX.A01(obj);
        List list = (List) c22390Akq.A01;
        C27601CyO c27601CyO = (C27601CyO) c22390Akq.A02;
        ArrayList arrayListA1R = AnonymousClass177.A1R(list);
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayListA1R.add(((C22645Ap7) it.next()).A0G);
        }
        c27601CyO.A00 = Collections.synchronizedSet(new HashSet(arrayListA1R));
        C27601CyO c27601CyO2 = (C27601CyO) c22390Akq.A02;
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        for (Object obj2 : list) {
            if (c27601CyO2.A05.get(((C22645Ap7) obj2).A0G) == null) {
                arrayListA0t.add(obj2);
            }
        }
        HashSet hashSetA0x = AnonymousClass001.A0x();
        ArrayList arrayListA0t2 = AnonymousClass001.A0t();
        for (Object obj3 : arrayListA0t) {
            if (hashSetA0x.add(((C22645Ap7) obj3).A0G)) {
                arrayListA0t2.add(obj3);
            }
        }
        ((C27601CyO) c22390Akq.A02).A04.addAll(arrayListA0t2);
        if (arrayListA0t2.isEmpty()) {
            return new AnonymousClass187(C0Es.A00, 0);
        }
        C22645Ap7[] c22645Ap7Arr = (C22645Ap7[]) arrayListA0t2.toArray(new C22645Ap7[0]);
        return new C28955DjV(0, c22390Akq.A02, list, new C18A(Arrays.copyOf(c22645Ap7Arr, c22645Ap7Arr.length), 1));
    }

    public static Object A01(Object obj, C22390Akq c22390Akq) {
        if (c22390Akq.A00 != 0) {
            throw AnonymousClass001.A0N();
        }
        C0AX.A01(obj);
        BRA bra = (BRA) c22390Akq.A01;
        B5O b5o = (B5O) c22390Akq.A02;
        LithoView lithoView = b5o.A00;
        if (lithoView != null) {
            FbUserSession fbUserSessionA0C = AbstractC165607oQ.A0C(b5o.A06);
            Context contextRequireContext = b5o.requireContext();
            MigColorScheme migColorSchemeA0o = AbstractC165627oS.A0o(b5o.A03);
            boolean z = bra.A03;
            boolean z2 = bra.A05;
            boolean z3 = bra.A04;
            List list = bra.A01;
            List list2 = bra.A02;
            C2ON c2onA01 = B5O.A01(b5o);
            C07 c07 = b5o.A01;
            if (c07 == null) {
                throw AnonymousClass001.A0O();
            }
            InterfaceC30140EAa interfaceC30140EAa = b5o.A05;
            C273418w.A0G(b5o.A02);
            boolean zA1X = C18N.A1X(C1CO.A05(b5o.A06.getValue()), 72340211478368754L);
            D9J d9j = (D9J) C273418w.A0D(b5o.A04);
            C18P.A1J(fbUserSessionA0C, migColorSchemeA0o);
            AbstractC93744aC.A1L(list, 9, list2);
            AbstractC165617oR.A1X(interfaceC30140EAa, 13, d9j);
            C25135Br2 c25135Br2 = new C25135Br2();
            c25135Br2.A02 = fbUserSessionA0C;
            c25135Br2.A00 = contextRequireContext;
            c25135Br2.A06 = migColorSchemeA0o;
            c25135Br2.A09 = z;
            c25135Br2.A0D = z2;
            c25135Br2.A0C = z3;
            c25135Br2.A0B = true;
            c25135Br2.A08 = list;
            c25135Br2.A07 = list2;
            c25135Br2.A01 = c2onA01;
            c25135Br2.A03 = c07;
            c25135Br2.A05 = interfaceC30140EAa;
            c25135Br2.A0A = zA1X;
            c25135Br2.A04 = d9j;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            lithoView.A11(c25135Br2);
        }
        return C0Es.A00;
    }

    public static Object A02(Object obj, C22390Akq c22390Akq) {
        if (c22390Akq.A00 != 0) {
            throw AnonymousClass001.A0N();
        }
        C0AX.A01(obj);
        BRB brb = (BRB) c22390Akq.A01;
        B5O b5o = (B5O) c22390Akq.A02;
        LithoView lithoView = b5o.A00;
        if (lithoView != null) {
            FbUserSession fbUserSessionA0C = AbstractC165607oQ.A0C(b5o.A06);
            Context contextRequireContext = b5o.requireContext();
            MigColorScheme migColorSchemeA0o = AbstractC165627oS.A0o(b5o.A03);
            boolean z = brb.A02;
            boolean z2 = brb.A04;
            boolean z3 = brb.A03;
            C17700kr c17700kr = C17700kr.A00;
            List list = brb.A01;
            C2ON c2onA01 = B5O.A01(b5o);
            C07 c07 = b5o.A01;
            if (c07 == null) {
                throw AnonymousClass001.A0O();
            }
            InterfaceC30140EAa interfaceC30140EAa = b5o.A05;
            C273418w.A0G(b5o.A02);
            boolean zA1X = C18N.A1X(AbstractC93734aB.A0o(b5o.A06.getValue(), 0), 72340211478368754L);
            D9J d9j = (D9J) C273418w.A0D(b5o.A04);
            C18P.A1J(fbUserSessionA0C, migColorSchemeA0o);
            AbstractC93744aC.A1L(c17700kr, 9, list);
            AbstractC165617oR.A1X(interfaceC30140EAa, 13, d9j);
            C25135Br2 c25135Br2 = new C25135Br2();
            c25135Br2.A02 = fbUserSessionA0C;
            c25135Br2.A00 = contextRequireContext;
            c25135Br2.A06 = migColorSchemeA0o;
            c25135Br2.A09 = z;
            c25135Br2.A0D = z2;
            c25135Br2.A0C = z3;
            c25135Br2.A0B = false;
            c25135Br2.A08 = c17700kr;
            c25135Br2.A07 = list;
            c25135Br2.A01 = c2onA01;
            c25135Br2.A03 = c07;
            c25135Br2.A05 = interfaceC30140EAa;
            c25135Br2.A0A = zA1X;
            c25135Br2.A04 = d9j;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            lithoView.A11(c25135Br2);
        }
        return C0Es.A00;
    }

    public static Object A03(Object obj, C22390Akq c22390Akq) {
        String string;
        if (c22390Akq.A00 != 0) {
            throw AnonymousClass001.A0N();
        }
        C0AX.A01(obj);
        BTG btg = (BTG) c22390Akq.A01;
        B5E b5e = (B5E) c22390Akq.A02;
        LithoView lithoView = b5e.A00;
        if (lithoView != null) {
            FbUserSession fbUserSessionA0C = AbstractC165607oQ.A0C(b5e.A04);
            MigColorScheme migColorSchemeA0o = AbstractC165627oS.A0o(b5e.A03);
            Bundle bundle = b5e.mArguments;
            if (bundle == null || (string = bundle.getString("UgcAiBotPickerSeeAllFragment.section_name")) == null) {
                string = "";
            }
            C07 c07 = b5e.A01;
            if (c07 == null) {
                throw AnonymousClass001.A0O();
            }
            Bundle bundle2 = b5e.mArguments;
            C2ON c2onA0H = AbstractC22356AkH.A0H(bundle2 != null ? bundle2.getSerializable("UgcAiBotPickerSeeAllFragment.entry_point") : null);
            Bundle bundle3 = b5e.mArguments;
            String string2 = bundle3 != null ? bundle3.getString("UgcAiBotPickerSeeAllFragment.section_title") : null;
            C22424AlO c22424AlO = new C22424AlO(b5e, 32);
            AbstractC165637oT.A1P(fbUserSessionA0C, migColorSchemeA0o, btg);
            C24716BkH c24716BkH = new C24716BkH();
            c24716BkH.A01 = fbUserSessionA0C;
            c24716BkH.A04 = migColorSchemeA0o;
            c24716BkH.A06 = string;
            c24716BkH.A02 = btg;
            c24716BkH.A03 = c07;
            c24716BkH.A00 = c2onA0H;
            c24716BkH.A05 = string2;
            c24716BkH.A07 = c22424AlO;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            lithoView.A11(c24716BkH);
        }
        return C0Es.A00;
    }

    public static Object A04(Object obj, C22390Akq c22390Akq) {
        E9H e9h;
        if (c22390Akq.A00 != 0) {
            throw AnonymousClass001.A0N();
        }
        C0AX.A01(obj);
        BRN brn = (BRN) c22390Akq.A01;
        B5K b5k = (B5K) c22390Akq.A02;
        LithoView lithoView = b5k.A00;
        if (lithoView != null) {
            FbUserSession fbUserSessionA0C = AbstractC165607oQ.A0C(b5k.A06);
            MigColorScheme migColorSchemeA0o = AbstractC165627oS.A0o(b5k.A03);
            C07 c07 = b5k.A02;
            if (c07 == null) {
                throw AnonymousClass001.A0O();
            }
            C2ON c2onA1X = b5k.A1X();
            C27213Cqi c27213Cqi = b5k.A05;
            Bundle bundle = b5k.mArguments;
            boolean z = bundle != null ? bundle.getBoolean("arg_should_redirect_to_creation") : false;
            C22424AlO c22424AlO = new C22424AlO(b5k, 26);
            C18Q.A0W(fbUserSessionA0C, migColorSchemeA0o, brn);
            C25194Brz c25194Brz = new C25194Brz();
            c25194Brz.A01 = fbUserSessionA0C;
            c25194Brz.A08 = migColorSchemeA0o;
            c25194Brz.A06 = brn;
            c25194Brz.A05 = c07;
            c25194Brz.A00 = c2onA1X;
            c25194Brz.A07 = c27213Cqi;
            c25194Brz.A0A = z;
            c25194Brz.A09 = c22424AlO;
            c25194Brz.A04 = C273318u.A00(82349);
            c25194Brz.A03 = AbstractC22354AkF.A0R();
            c25194Brz.A02 = C273518x.A00(66034);
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            lithoView.A11(c25194Brz);
        }
        Bundle bundle2 = b5k.mArguments;
        if (bundle2 != null && bundle2.getBoolean("arg_should_redirect_to_creation") && !brn.A05 && (e9h = b5k.A01) != null) {
            e9h.CeI();
        }
        return C0Es.A00;
    }

    public static Object A05(Object obj, C22390Akq c22390Akq) {
        C0AY c0ay = C0AY.A02;
        if (c22390Akq.A00 != 0) {
            C0AX.A01(obj);
        } else {
            C0AX.A01(obj);
            C23099Ax6 c23099Ax6 = (C23099Ax6) c22390Akq.A02;
            CWw cWw = c23099Ax6.A03;
            Context contextA08 = AbstractC22353AkE.A08(c23099Ax6.A00);
            LifecycleOwner lifecycleOwner = (LifecycleOwner) c22390Akq.A01;
            C24750yX.A0G(lifecycleOwner, 1);
            C07400Ar c07400Ar = new C07400Ar(new C22389Akp(cWw, contextA08, (InterfaceC09350Kg) null, 36, 42));
            C07290Ad c07290AdA02 = AbstractC07350Aj.A02(new BT5(11, true), AbstractC22356AkH.A13(lifecycleOwner), c07400Ar, C07320Ag.A01);
            C22389Akp c22389Akp = new C22389Akp(c22390Akq.A02, c22390Akq.A01, (InterfaceC09350Kg) null, 40, 42);
            c22390Akq.A00 = 1;
            if (C0B1.A00(c22390Akq, c22389Akp, c07290AdA02) == c0ay) {
                return c0ay;
            }
        }
        return C0Es.A00;
    }

    public static Object A06(Object obj, C22390Akq c22390Akq) {
        InterfaceC17500kW anonymousClass187;
        if (c22390Akq.A00 != 0) {
            throw AnonymousClass001.A0N();
        }
        C0AX.A01(obj);
        Object obj2 = c22390Akq.A01;
        if (obj2 != null) {
            AvatarStickerArtifactoMediator avatarStickerArtifactoMediator = (AvatarStickerArtifactoMediator) c22390Akq.A02;
            anonymousClass187 = avatarStickerArtifactoMediator.A01.A00(avatarStickerArtifactoMediator.A04, (String) obj2);
        } else {
            anonymousClass187 = new AnonymousClass187(C17700kr.A00, 0);
        }
        AvatarStickerArtifactoMediator avatarStickerArtifactoMediator2 = (AvatarStickerArtifactoMediator) c22390Akq.A02;
        return C22440Alf.A00(c22390Akq.A02, new InterfaceC17500kW[]{avatarStickerArtifactoMediator2.A00.A00(avatarStickerArtifactoMediator2.A04), anonymousClass187}, 2);
    }

    public static Object A07(Object obj, C22390Akq c22390Akq) {
        Object value;
        BRA bra;
        if (c22390Akq.A00 != 0) {
            throw AnonymousClass001.A0N();
        }
        C0AX.A01(obj);
        List listA00 = C23100Ax7.A00((C23100Ax7) c22390Akq.A02, (List) ((C23954BSr) c22390Akq.A01).A03);
        List list = (List) ((C23954BSr) c22390Akq.A01).A04;
        DAQ.A05.A05(C0RG.A00, ((C23100Ax7) c22390Akq.A02).A05);
        C0WC c0wc = ((C23100Ax7) c22390Akq.A02).A07;
        C23954BSr c23954BSr = (C23954BSr) c22390Akq.A01;
        do {
            value = c0wc.getValue();
            BRA bra2 = (BRA) value;
            boolean z = c23954BSr.A01;
            boolean z2 = c23954BSr.A02;
            boolean z3 = bra2.A04;
            String str = bra2.A00;
            C18P.A1K(list, listA00);
            bra = new BRA();
            bra.A03 = z;
            bra.A05 = z2;
            bra.A04 = z3;
            bra.A00 = str;
            bra.A01 = list;
            bra.A02 = listA00;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        } while (!c0wc.AH4(value, bra));
        return C0Es.A00;
    }

    public static Object A08(Object obj, C22390Akq c22390Akq) {
        Object value;
        BRB brb;
        if (c22390Akq.A00 != 0) {
            throw AnonymousClass001.A0N();
        }
        C0AX.A01(obj);
        List listA00 = C23100Ax7.A00((C23100Ax7) c22390Akq.A02, (List) ((C23954BSr) c22390Akq.A01).A03);
        DAQ.A05.A05(C0RG.A00, ((C23100Ax7) c22390Akq.A02).A05);
        C0WC c0wc = ((C23100Ax7) c22390Akq.A02).A08;
        C23954BSr c23954BSr = (C23954BSr) c22390Akq.A01;
        do {
            value = c0wc.getValue();
            BRB brb2 = (BRB) value;
            boolean z = c23954BSr.A01;
            boolean z2 = c23954BSr.A02;
            boolean z3 = brb2.A03;
            boolean z4 = brb2.A05;
            String str = brb2.A00;
            C24750yX.A0G(listA00, 5);
            brb = new BRB();
            brb.A02 = z;
            brb.A04 = z2;
            brb.A03 = z3;
            brb.A05 = z4;
            brb.A00 = str;
            brb.A01 = listA00;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        } while (!c0wc.AH4(value, brb));
        return C0Es.A00;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:801:0x043e  */
    /* JADX WARN: Removed duplicated region for block: B:808:0x0460  */
    /* JADX WARN: Removed duplicated region for block: B:811:0x047f  */
    /* JADX WARN: Removed duplicated region for block: B:821:0x0508  */
    /* JADX WARN: Removed duplicated region for block: B:987:0x0980 A[RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Object A09(Object obj, C22390Akq c22390Akq, int i) throws Throwable {
        List list;
        C22454Alu c22454Alu;
        C0AY c0ay;
        Object objA00;
        int i2;
        InterfaceC17500kW interfaceC17500kWA00;
        Function2 c22390Akq2;
        C34820Gfu c34820GfuA0D;
        String str;
        Object obj2;
        Object obj3;
        InterfaceC09350Kg interfaceC09350Kg;
        int i3;
        int i4;
        Fragment fragment;
        Lifecycle.State state;
        Object obj4;
        InterfaceC09350Kg interfaceC09350Kg2;
        int i5;
        Integer num;
        C22456Alw c22456Alw;
        boolean z;
        LithoView lithoView;
        LithoView lithoView2;
        C22456Alw c22456Alw2;
        LithoView lithoView3;
        C24318Bdr c24318Bdr;
        Object value;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        switch (i) {
            case 24:
                c0ay = C0AY.A02;
                if (c22390Akq.A00 == 0) {
                    C0AX.A01(obj);
                    Object obj5 = c22390Akq.A01;
                    AbstractC63382tr abstractC63382trA00 = AbstractC43031uk.A00();
                    C22390Akq c22390Akq3 = new C22390Akq(obj5, c22390Akq.A02, null, 23);
                    c22390Akq.A00 = 1;
                    objA00 = AbstractC42681u7.A00(c22390Akq, abstractC63382trA00, c22390Akq3);
                    if (objA00 == c0ay) {
                        return c0ay;
                    }
                    return C0Es.A00;
                }
                C0AX.A01(obj);
                return C0Es.A00;
            case 25:
                c0ay = C0AY.A02;
                i2 = 1;
                if (c22390Akq.A00 == 0) {
                    C0AX.A01(obj);
                    C23100Ax7 c23100Ax7 = (C23100Ax7) c22390Akq.A02;
                    interfaceC17500kWA00 = c23100Ax7.A03.A00(AbstractC22353AkE.A08(c23100Ax7.A00), (LifecycleOwner) c22390Akq.A01);
                    c22390Akq2 = new C22390Akq(c22390Akq.A02, null, 24);
                    c22390Akq.A00 = i2;
                    objA00 = C0B1.A00(c22390Akq, c22390Akq2, interfaceC17500kWA00);
                    if (objA00 == c0ay) {
                    }
                    return C0Es.A00;
                }
                C0AX.A01(obj);
                return C0Es.A00;
            case 26:
            case 28:
            case 29:
            default:
                if (c22390Akq.A00 != 0) {
                    throw AnonymousClass001.A0N();
                }
                C0AX.A01(obj);
                BTC btc = (BTC) c22390Akq.A01;
                Collection collection = (Collection) ((BTG) ((C23085Awq) c22390Akq.A02).A04.getValue()).A00;
                C23085Awq c23085Awq = (C23085Awq) c22390Akq.A02;
                List<BRS> list2 = (List) btc.A02;
                ArrayList arrayListA0t = AnonymousClass001.A0t();
                for (BRS brs : list2) {
                    arrayListA0t.add(new C23940BRr(brs.A02, brs.A03, Integer.valueOf(brs.A00), brs.A04, brs.A0A, brs.A09, brs.A0B, brs.A06, null, brs.A05, brs.A0D, brs.A0C, brs.A08, brs.A01, brs.A0E, AbstractC22357AkI.A0P(c23085Awq.A02).A1H(c23085Awq.A01)));
                }
                ArrayList arrayListA0e = AbstractC12100Xa.A0e(arrayListA0t, collection);
                C0WC c0wc = ((C23085Awq) c22390Akq.A02).A04;
                do {
                    value = c0wc.getValue();
                    BTG btg = (BTG) value;
                    z2 = btc.A01;
                    z3 = btc.A00;
                    z4 = btg.A03;
                    z5 = btg.A04;
                    C24750yX.A0G(arrayListA0e, 4);
                } while (!c0wc.AH4(value, new BTG(arrayListA0e, z2, z3, z4, z5)));
                return C0Es.A00;
            case 27:
                c0ay = C0AY.A02;
                i2 = 1;
                if (c22390Akq.A00 == 0) {
                    C0AX.A01(obj);
                    C23085Awq c23085Awq2 = (C23085Awq) c22390Akq.A02;
                    CWw cWw = c23085Awq2.A03;
                    Context contextA08 = AbstractC22353AkE.A08(c23085Awq2.A00);
                    LifecycleOwner lifecycleOwner = (LifecycleOwner) c22390Akq.A01;
                    C24750yX.A0G(lifecycleOwner, 1);
                    interfaceC17500kWA00 = AbstractC07350Aj.A02(new BTC(), AbstractC22356AkH.A13(lifecycleOwner), new C07400Ar(new C29040Dm2(cWw, contextA08, null, 0, false)), C07320Ag.A01);
                    c22390Akq2 = new C22390Akq(c22390Akq.A02, null, 26);
                    c22390Akq.A00 = i2;
                    objA00 = C0B1.A00(c22390Akq, c22390Akq2, interfaceC17500kWA00);
                    if (objA00 == c0ay) {
                    }
                    return C0Es.A00;
                }
                C0AX.A01(obj);
                return C0Es.A00;
            case 30:
                c0ay = C0AY.A02;
                i2 = 1;
                if (c22390Akq.A00 == 0) {
                    C0AX.A01(obj);
                    C23085Awq c23085Awq3 = (C23085Awq) c22390Akq.A02;
                    CWw cWw2 = c23085Awq3.A03;
                    Context contextA082 = AbstractC22353AkE.A08(c23085Awq3.A00);
                    LifecycleOwner lifecycleOwner2 = (LifecycleOwner) c22390Akq.A01;
                    C24750yX.A0G(lifecycleOwner2, 1);
                    interfaceC17500kWA00 = AbstractC07350Aj.A02(new BTC(), AbstractC22356AkH.A13(lifecycleOwner2), new C07400Ar(C22389Akp.A06(cWw2, contextA082, null, 38)), C07320Ag.A01);
                    c22390Akq2 = new C22390Akq(c22390Akq.A02, null, 29);
                    c22390Akq.A00 = i2;
                    objA00 = C0B1.A00(c22390Akq, c22390Akq2, interfaceC17500kWA00);
                    if (objA00 == c0ay) {
                    }
                    return C0Es.A00;
                }
                C0AX.A01(obj);
                return C0Es.A00;
            case 31:
                if (c22390Akq.A00 != 0) {
                    throw AnonymousClass001.A0N();
                }
                C0AX.A01(obj);
                BQF bqf = (BQF) c22390Akq.A01;
                B5C b5c = (B5C) c22390Akq.A02;
                LithoView lithoView4 = b5c.A00;
                if (lithoView4 != null) {
                    FbUserSession fbUserSessionA0C = AbstractC165607oQ.A0C(b5c.A03);
                    MigColorScheme migColorSchemeA0o = AbstractC165627oS.A0o(((B5C) c22390Akq.A02).A02);
                    AbstractC27651CzM abstractC27651CzM = ((B5C) c22390Akq.A02).A01;
                    if (abstractC27651CzM == null) {
                        throw AnonymousClass001.A0O();
                    }
                    C22456Alw c22456Alw3 = bqf.A00;
                    if (c22456Alw3 == null || (c22454Alu = c22456Alw3.A04) == null || (list = (List) c22454Alu.A01) == null) {
                        list = C17700kr.A00;
                    }
                    C18P.A1I(fbUserSessionA0C, migColorSchemeA0o);
                    C24318Bdr c24318Bdr2 = new C24318Bdr();
                    c24318Bdr2.A00 = fbUserSessionA0C;
                    c24318Bdr2.A02 = migColorSchemeA0o;
                    c24318Bdr2.A01 = abstractC27651CzM;
                    c24318Bdr2.A03 = list;
                    c24318Bdr = c24318Bdr2;
                    lithoView3 = lithoView4;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    lithoView3.A11(c24318Bdr);
                }
                return C0Es.A00;
            case 32:
                if (c22390Akq.A00 != 0) {
                    throw AnonymousClass001.A0N();
                }
                C0AX.A01(obj);
                E6A e6a = (E6A) c22390Akq.A01;
                if (e6a != null) {
                    B5T b5t = (B5T) c22390Akq.A02;
                    C22456Alw c22456AlwA03 = AiBotCreationViewModel.A03(AbstractC22353AkE.A0Z(b5t.A05));
                    Long lA0l = (c22456AlwA03 == null || (str = c22456AlwA03.A0A) == null) ? null : AbstractC22352AkD.A0l(Long.parseLong(str));
                    if (e6a.equals(DK7.A00)) {
                        C34820Gfu c34820Gfu = b5t.A00;
                        if (c34820Gfu != null) {
                            c34820Gfu.DDQ();
                        }
                        AbstractC27651CzM abstractC27651CzM2 = b5t.A02;
                        if (abstractC27651CzM2 != null) {
                            abstractC27651CzM2.A0A();
                        }
                        if (lA0l != null) {
                            long jLongValue = lA0l.longValue();
                            AbstractC27651CzM abstractC27651CzM3 = b5t.A02;
                            if (abstractC27651CzM3 != null) {
                                abstractC27651CzM3.A0E(jLongValue);
                            }
                        }
                    } else if (e6a.equals(DK4.A00)) {
                        View view = b5t.mView;
                        if (view != null) {
                            AbstractC22363AkO.A10(view);
                        }
                        String strA0t = C18N.A0t(b5t.requireContext(), 2132018480);
                        c34820GfuA0D = b5t.A00;
                        if (c34820GfuA0D == null) {
                            c34820GfuA0D = AbstractC22363AkO.A0D(b5t, strA0t);
                            b5t.A00 = c34820GfuA0D;
                        }
                        c34820GfuA0D.ABM();
                    } else if (e6a instanceof BUt) {
                        String strA0z = AbstractC22362AkN.A0z(b5t);
                        String str2 = ((BUt) e6a).A00;
                        C93784aG c93784aGA0l = AbstractC22358AkJ.A0l();
                        Context context = b5t.getContext();
                        if (context == null) {
                            throw AnonymousClass001.A0O();
                        }
                        C23061AwO c23061AwOA04 = c93784aGA0l.A04(context);
                        c23061AwOA04.A0J(str2);
                        c23061AwOA04.A0F(DialogInterfaceOnClickListenerC27870DBk.A00, AbstractC22363AkO.A0k(c23061AwOA04, b5t, strA0z));
                        AbstractC22355AkG.A17(c23061AwOA04);
                        C34820Gfu c34820Gfu2 = b5t.A00;
                        if (c34820Gfu2 != null) {
                            c34820Gfu2.DDQ();
                        }
                    }
                }
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogo /* 33 */:
                c0ay = C0AY.A02;
                i2 = 1;
                if (c22390Akq.A00 == 0) {
                    C0AX.A01(obj);
                    interfaceC17500kWA00 = AbstractC22353AkE.A0Z(((B5X) c22390Akq.A02).A09).A0b;
                    obj2 = c22390Akq.A02;
                    obj3 = c22390Akq.A01;
                    interfaceC09350Kg = null;
                    i3 = 41;
                    c22390Akq2 = C22389Akp.A06(obj2, obj3, interfaceC09350Kg, i3);
                    c22390Akq.A00 = i2;
                    objA00 = C0B1.A00(c22390Akq, c22390Akq2, interfaceC17500kWA00);
                    if (objA00 == c0ay) {
                    }
                    return C0Es.A00;
                }
                C0AX.A01(obj);
                return C0Es.A00;
            case 34:
                c0ay = C0AY.A02;
                i4 = 1;
                if (c22390Akq.A00 == 0) {
                    C0AX.A01(obj);
                    fragment = (Fragment) c22390Akq.A02;
                    state = Lifecycle.State.CREATED;
                    obj4 = c22390Akq.A01;
                    interfaceC09350Kg2 = null;
                    i5 = 33;
                    C22390Akq c22390Akq4 = new C22390Akq(obj4, fragment, interfaceC09350Kg2, i5);
                    c22390Akq.A00 = i4;
                    objA00 = RepeatOnLifecycleKt.repeatOnLifecycle(fragment, state, c22390Akq4, c22390Akq);
                    if (objA00 == c0ay) {
                    }
                    return C0Es.A00;
                }
                C0AX.A01(obj);
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginBottom /* 35 */:
                if (c22390Akq.A00 != 0) {
                    throw AnonymousClass001.A0N();
                }
                C0AX.A01(obj);
                E66 e66 = (E66) c22390Akq.A01;
                if (e66 != null) {
                    Context contextA0C = AbstractC22353AkE.A0C(c22390Akq.A02);
                    FbUserSession fbUserSessionA0C2 = AbstractC165607oQ.A0C(((B5X) c22390Akq.A02).A08);
                    C0X0 c0x0A09 = AbstractC22352AkD.A09((Fragment) c22390Akq.A02);
                    Resources resourcesA05 = AbstractC93744aC.A05((Fragment) c22390Akq.A02);
                    C24750yX.A0C(resourcesA05);
                    Activity activityA1Q = ((C62082rd) c22390Akq.A02).A1Q();
                    B5X b5x = (B5X) c22390Akq.A02;
                    LithoView lithoView5 = b5x.A01;
                    AiBotCreationViewModel aiBotCreationViewModelA0Z = AbstractC22353AkE.A0Z(b5x.A09);
                    B5X b5x2 = (B5X) c22390Akq.A02;
                    C34820Gfu c34820Gfu3 = b5x2.A00;
                    DA3 da3A0X = AbstractC22358AkJ.A0X(b5x2.A06);
                    Bundle bundle = ((Fragment) c22390Akq.A02).mArguments;
                    C2ON c2onA0H = AbstractC22356AkH.A0H(bundle != null ? bundle.getSerializable("AiBotProfileEditableDetailsFragment.entry_point") : null);
                    B5X b5x3 = (B5X) c22390Akq.A02;
                    C18O.A1P(fbUserSessionA0C2, 2, aiBotCreationViewModelA0Z);
                    if (e66 instanceof BUo) {
                        if (c34820Gfu3 != null) {
                            c34820Gfu3.DDQ();
                        }
                        BUo bUo = (BUo) e66;
                        if (bUo != null) {
                            C27847D9o c27847D9o = new C27847D9o(contextA0C, c0x0A09, fbUserSessionA0C2, AbstractC44921yC.A00(lithoView5));
                            String str3 = C1CL.A02(fbUserSessionA0C2).mUserId;
                            if (str3 != null) {
                                if (activityA1Q != null) {
                                    activityA1Q.finish();
                                }
                                C27847D9o.A02(c27847D9o, ThreadKey.A0K(Long.parseLong(bUo.A00), Long.parseLong(str3)));
                                if (da3A0X != null) {
                                    String str4 = aiBotCreationViewModelA0Z.A0B;
                                    C0WF c0wf = aiBotCreationViewModelA0Z.A0b;
                                    String str5 = ((BQF) c0wf.getValue()).A06;
                                    C22456Alw c22456Alw4 = ((BQF) c0wf.getValue()).A00;
                                    da3A0X.A05(c2onA0H, str4, str5, c22456Alw4 != null ? c22456Alw4.A0D : null);
                                }
                            }
                        }
                        num = C0RG.A00;
                    } else if (e66.equals(C28052DJx.A00)) {
                        String strA0t2 = C18N.A0t(contextA0C, 2132018363);
                        c34820GfuA0D = b5x3.A00;
                        if (c34820GfuA0D == null) {
                            c34820GfuA0D = AbstractC22363AkO.A0D(b5x3, strA0t2);
                            b5x3.A00 = c34820GfuA0D;
                        }
                        c34820GfuA0D.ABM();
                    } else {
                        if (!(e66 instanceof BUp)) {
                            throw C18N.A16();
                        }
                        String strA0k = AbstractC93744aC.A0k(resourcesA05, 2132018348);
                        String str6 = ((BUp) e66).A00;
                        C24750yX.A0G(str6, 1);
                        B5X.A02(b5x3, strA0k, str6);
                        if (c34820Gfu3 != null) {
                            c34820Gfu3.DDQ();
                        }
                        num = C0RG.A01;
                    }
                    C24750yX.A0G(num, 0);
                    AbstractC26261CaW.A00(num, 400898017);
                }
                return C0Es.A00;
            case 36:
                c0ay = C0AY.A02;
                i2 = 1;
                if (c22390Akq.A00 == 0) {
                    C0AX.A01(obj);
                    interfaceC17500kWA00 = AbstractC22353AkE.A0Z(((B5X) c22390Akq.A02).A09).A0a;
                    c22390Akq2 = new C22389Akp(c22390Akq.A02, c22390Akq.A01, (InterfaceC09350Kg) null, 42, 42);
                    c22390Akq.A00 = i2;
                    objA00 = C0B1.A00(c22390Akq, c22390Akq2, interfaceC17500kWA00);
                    if (objA00 == c0ay) {
                    }
                    return C0Es.A00;
                }
                C0AX.A01(obj);
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginRight /* 37 */:
                c0ay = C0AY.A02;
                i4 = 1;
                if (c22390Akq.A00 == 0) {
                    C0AX.A01(obj);
                    fragment = (Fragment) c22390Akq.A02;
                    state = Lifecycle.State.STARTED;
                    obj4 = c22390Akq.A01;
                    interfaceC09350Kg2 = null;
                    i5 = 36;
                    C22390Akq c22390Akq42 = new C22390Akq(obj4, fragment, interfaceC09350Kg2, i5);
                    c22390Akq.A00 = i4;
                    objA00 = RepeatOnLifecycleKt.repeatOnLifecycle(fragment, state, c22390Akq42, c22390Akq);
                    if (objA00 == c0ay) {
                    }
                    return C0Es.A00;
                }
                C0AX.A01(obj);
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginTop /* 38 */:
                c0ay = C0AY.A02;
                i2 = 1;
                if (c22390Akq.A00 == 0) {
                    C0AX.A01(obj);
                    interfaceC17500kWA00 = AbstractC22353AkE.A0Z(((B5X) c22390Akq.A02).A09).A0S;
                    obj2 = c22390Akq.A02;
                    obj3 = c22390Akq.A01;
                    interfaceC09350Kg = null;
                    i3 = 43;
                    c22390Akq2 = C22389Akp.A06(obj2, obj3, interfaceC09350Kg, i3);
                    c22390Akq.A00 = i2;
                    objA00 = C0B1.A00(c22390Akq, c22390Akq2, interfaceC17500kWA00);
                    if (objA00 == c0ay) {
                    }
                    return C0Es.A00;
                }
                C0AX.A01(obj);
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiQuickZoomGestures /* 39 */:
                c0ay = C0AY.A02;
                i4 = 1;
                if (c22390Akq.A00 == 0) {
                    C0AX.A01(obj);
                    fragment = (Fragment) c22390Akq.A02;
                    state = Lifecycle.State.STARTED;
                    obj4 = c22390Akq.A01;
                    interfaceC09350Kg2 = null;
                    i5 = 38;
                    C22390Akq c22390Akq422 = new C22390Akq(obj4, fragment, interfaceC09350Kg2, i5);
                    c22390Akq.A00 = i4;
                    objA00 = RepeatOnLifecycleKt.repeatOnLifecycle(fragment, state, c22390Akq422, c22390Akq);
                    if (objA00 == c0ay) {
                    }
                    return C0Es.A00;
                }
                C0AX.A01(obj);
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiRotateGestures /* 40 */:
                if (c22390Akq.A00 != 0) {
                    throw AnonymousClass001.A0N();
                }
                C0AX.A01(obj);
                E69 e69 = (E69) c22390Akq.A01;
                if (e69 != null) {
                    B5X b5x4 = (B5X) c22390Akq.A02;
                    if (e69 instanceof BUs) {
                        C34820Gfu c34820Gfu4 = b5x4.A00;
                        if (c34820Gfu4 != null) {
                            c34820Gfu4.DDQ();
                        }
                        AbstractC22353AkE.A0Z(b5x4.A09).A0V.D60(null);
                        AbstractC27651CzM abstractC27651CzM4 = b5x4.A02;
                        if (abstractC27651CzM4 != null) {
                            BUs bUs = (BUs) e69;
                            BPz bPz = bUs.A00;
                            String str7 = bUs.A01;
                            C0C c0c = (C0C) abstractC27651CzM4;
                            C0C.A06(c0c, bPz.A00, bPz.A02, bPz.A01, str7, C22602AoL.A01(c0c, 14), AbstractC165627oS.A1X(1, bPz, str7));
                        }
                    } else {
                        if (e69.equals(DK3.A00)) {
                            String strA0t3 = C18N.A0t(b5x4.requireContext(), 2132018355);
                            C34820Gfu c34820GfuA0D2 = b5x4.A00;
                            if (c34820GfuA0D2 == null) {
                                c34820GfuA0D2 = AbstractC22363AkO.A0D(b5x4, strA0t3);
                                b5x4.A00 = c34820GfuA0D2;
                            }
                            c34820GfuA0D2.ABM();
                        } else {
                            if (!e69.equals(DK2.A00)) {
                                throw C18N.A16();
                            }
                            B5X.A02(b5x4, AbstractC93744aC.A0k(AbstractC93744aC.A05(b5x4), 2132018354), AbstractC93744aC.A0k(AbstractC93744aC.A05(b5x4), 2132018353));
                            C34820Gfu c34820Gfu5 = b5x4.A00;
                            if (c34820Gfu5 != null) {
                                c34820Gfu5.DDQ();
                            }
                        }
                        AbstractC22353AkE.A0Z(b5x4.A09).A0V.D60(null);
                    }
                }
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiScrollGestures /* 41 */:
                C0AY c0ay2 = C0AY.A02;
                if (c22390Akq.A00 != 0) {
                    c22456Alw = (C22456Alw) c22390Akq.A01;
                    C0AX.A01(obj);
                } else {
                    C0AX.A01(obj);
                    c22456Alw = (C22456Alw) c22390Akq.A01;
                }
                do {
                    if (c22456Alw != null && !c22456Alw.A0T) {
                        return C0Es.A00;
                    }
                    AbstractC22360AkL.A1G(((B5X) c22390Akq.A02).A07);
                    c22390Akq.A01 = c22456Alw;
                    c22390Akq.A00 = 1;
                } while (AbstractC22357AkI.A0l(c22390Akq) != c0ay2);
                return c0ay2;
            case C0424R.styleable.mapbox_MapView_mapbox_uiTiltGestures /* 42 */:
                if (c22390Akq.A00 != 0) {
                    throw AnonymousClass001.A0N();
                }
                C0AX.A01(obj);
                C22456Alw c22456Alw5 = ((BQF) c22390Akq.A01).A00;
                if (c22456Alw5 != null) {
                    B5B b5b = (B5B) c22390Akq.A02;
                    if (!c22456Alw5.A0U) {
                        boolean z6 = c22456Alw5.A0V;
                        Boolean boolValueOf = Boolean.valueOf(z6);
                        boolean z7 = c22456Alw5.A0W;
                        boolean zBooleanValue = boolValueOf.booleanValue();
                        String str8 = c22456Alw5.A0D;
                        if (str8 == null || str8.equals(CM3.UNSET_OR_UNRECOGNIZED_ENUM_VALUE.toString())) {
                            z = false;
                            C34781ei c34781eiA0P = AbstractC22357AkI.A0P(b5b.A04);
                            C0K4 c0k4 = b5b.A07;
                            boolean zA1X = C18N.A1X(AbstractC22359AkK.A0k(c34781eiA0P, c0k4.getValue()), 72341650292284833L);
                            lithoView = b5b.A02;
                            if (lithoView != null) {
                                FbUserSession fbUserSessionA0C3 = AbstractC165607oQ.A0C(c0k4);
                                MigColorScheme migColorSchemeA0o2 = AbstractC165627oS.A0o(b5b.A05);
                                C0K4 c0k42 = b5b.A08;
                                AiBotCreationViewModel aiBotCreationViewModelA0Z2 = AbstractC22353AkE.A0Z(c0k42);
                                AbstractC27651CzM abstractC27651CzM5 = b5b.A03;
                                if (abstractC27651CzM5 == null) {
                                    throw AnonymousClass001.A0O();
                                }
                                C22433AlX c22433AlXA0v = AbstractC22352AkD.A0v(b5b, 6);
                                C29067Dmc c29067Dmc = new C29067Dmc(b5b, 0);
                                C22615AoZ c22615AoZA0w = AbstractC22352AkD.A0w(b5b, 7);
                                C22433AlX c22433AlXA0v2 = AbstractC22352AkD.A0v(b5b, 7);
                                boolean z8 = c22456Alw5.A0S;
                                C22433AlX c22433AlXA0v3 = AbstractC22352AkD.A0v(c0k42.getValue(), 8);
                                Bundle bundle2 = b5b.mArguments;
                                Serializable serializable = bundle2 != null ? bundle2.getSerializable("UgcAudienceSelectionFragment.entry_point") : null;
                                boolean zA1W = C18O.A1W(serializable instanceof C2ON ? serializable : null, C2ON.A06);
                                C22433AlX c22433AlXA0v4 = AbstractC22352AkD.A0v(b5b, 9);
                                C18Q.A0W(fbUserSessionA0C3, migColorSchemeA0o2, aiBotCreationViewModelA0Z2);
                                C25203BsF c25203BsF = new C25203BsF();
                                c25203BsF.A00 = fbUserSessionA0C3;
                                c25203BsF.A04 = migColorSchemeA0o2;
                                c25203BsF.A03 = aiBotCreationViewModelA0Z2;
                                c25203BsF.A02 = abstractC27651CzM5;
                                c25203BsF.A01 = c22456Alw5;
                                c25203BsF.A06 = c22433AlXA0v;
                                c25203BsF.A0A = c29067Dmc;
                                c25203BsF.A05 = c22615AoZA0w;
                                c25203BsF.A0D = z;
                                c25203BsF.A0E = z7;
                                c25203BsF.A08 = c22433AlXA0v2;
                                c25203BsF.A0F = zBooleanValue;
                                c25203BsF.A0C = zA1X;
                                c25203BsF.A0B = z8;
                                c25203BsF.A07 = c22433AlXA0v3;
                                c25203BsF.A0G = zA1W;
                                c25203BsF.A09 = c22433AlXA0v4;
                                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                lithoView.A11(c25203BsF);
                            }
                            if (z) {
                                DA3 da3A0X2 = AbstractC22358AkJ.A0X(b5b.A06);
                                String str9 = c22456Alw5.A0G;
                                C0K4 c0k43 = b5b.A08;
                                String strA08 = AiBotCreationViewModel.A08(c0k43);
                                String strA07 = AiBotCreationViewModel.A07(c0k43);
                                C62112rg c62112rgA02 = DA3.A02(da3A0X2);
                                if (c62112rgA02.isSampled()) {
                                    AbstractC22352AkD.A1D(c62112rgA02, "audience_controls_parody_toggle_shown");
                                    AbstractC22352AkD.A1C(c62112rgA02, AbstractC22358AkJ.A0t(str9));
                                    AbstractC93734aB.A1L(c62112rgA02, strA08);
                                    if (strA07 != null) {
                                        Map mapSingletonMap = Collections.singletonMap("flow_type", strA07);
                                        C24750yX.A0C(mapSingletonMap);
                                        AbstractC22352AkD.A1E(c62112rgA02, mapSingletonMap);
                                    }
                                    AbstractC22359AkK.A1G(c62112rgA02);
                                }
                            }
                        } else {
                            z = true;
                            if (!c22456Alw5.A0N) {
                            }
                            C34781ei c34781eiA0P2 = AbstractC22357AkI.A0P(b5b.A04);
                            C0K4 c0k44 = b5b.A07;
                            boolean zA1X2 = C18N.A1X(AbstractC22359AkK.A0k(c34781eiA0P2, c0k44.getValue()), 72341650292284833L);
                            lithoView = b5b.A02;
                            if (lithoView != null) {
                            }
                            if (z) {
                            }
                        }
                    }
                }
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiZoomGestures /* 43 */:
                c0ay = C0AY.A02;
                if (c22390Akq.A00 == 0) {
                    C0AX.A01(obj);
                    Object obj6 = c22390Akq.A01;
                    C0WF c0wf2 = AbstractC22353AkE.A0Z(((B5B) c22390Akq.A02).A08).A0b;
                    C22389Akp c22389AkpA06 = C22389Akp.A06(c22390Akq.A02, obj6, null, 44);
                    c22390Akq.A00 = 1;
                    objA00 = C0B1.A00(c22390Akq, c22389AkpA06, c0wf2);
                    if (objA00 == c0ay) {
                    }
                    return C0Es.A00;
                }
                C0AX.A01(obj);
                return C0Es.A00;
            case 44:
                if (c22390Akq.A00 != 0) {
                    throw AnonymousClass001.A0N();
                }
                C0AX.A01(obj);
                C22571Anq c22571Anq = (C22571Anq) c22390Akq.A01;
                B5F b5f = (B5F) c22390Akq.A02;
                LithoView lithoView6 = b5f.A00;
                if (lithoView6 != null) {
                    FbUserSession fbUserSessionA0C4 = AbstractC165607oQ.A0C(b5f.A05);
                    MigColorScheme migColorSchemeA0o3 = AbstractC165627oS.A0o(b5f.A03);
                    AbstractC27651CzM abstractC27651CzM6 = b5f.A01;
                    if (abstractC27651CzM6 == null) {
                        throw AnonymousClass001.A0O();
                    }
                    C29693Dwm c29693DwmA02 = C29693Dwm.A02(b5f, 19);
                    boolean zA1D = AbstractC22357AkI.A0P(b5f.A02).A1D(AbstractC165607oQ.A0C(b5f.A05));
                    C18P.A1I(fbUserSessionA0C4, migColorSchemeA0o3);
                    C24750yX.A0G(c22571Anq, 5);
                    C24573Bhy c24573Bhy = new C24573Bhy();
                    c24573Bhy.A00 = fbUserSessionA0C4;
                    c24573Bhy.A03 = migColorSchemeA0o3;
                    c24573Bhy.A02 = abstractC27651CzM6;
                    c24573Bhy.A04 = c29693DwmA02;
                    c24573Bhy.A01 = c22571Anq;
                    c24573Bhy.A05 = zA1D;
                    c24318Bdr = c24573Bhy;
                    lithoView3 = lithoView6;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    lithoView3.A11(c24318Bdr);
                }
                return C0Es.A00;
            case 45:
                if (c22390Akq.A00 != 0) {
                    throw AnonymousClass001.A0N();
                }
                C0AX.A01(obj);
                C22456Alw c22456Alw6 = ((BQF) c22390Akq.A01).A00;
                if (c22456Alw6 != null) {
                    B3n b3n = (B3n) c22390Akq.A02;
                    BSk bSk = c22456Alw6.A01;
                    AbstractC27651CzM abstractC27651CzM7 = b3n.A01;
                    if (abstractC27651CzM7 != null && bSk != null && (lithoView2 = b3n.A00) != null) {
                        FbUserSession fbUserSessionA0C5 = AbstractC165607oQ.A0C(b3n.A04);
                        MigColorScheme migColorSchemeA0o4 = AbstractC165627oS.A0o(b3n.A03);
                        C18P.A1I(fbUserSessionA0C5, migColorSchemeA0o4);
                        C24937Bnq c24937Bnq = new C24937Bnq();
                        c24937Bnq.A00 = fbUserSessionA0C5;
                        c24937Bnq.A03 = migColorSchemeA0o4;
                        c24937Bnq.A02 = abstractC27651CzM7;
                        c24937Bnq.A01 = bSk;
                        c24318Bdr = c24937Bnq;
                        lithoView3 = lithoView2;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        lithoView3.A11(c24318Bdr);
                    }
                }
                return C0Es.A00;
            case 46:
                if (c22390Akq.A00 != 0) {
                    throw AnonymousClass001.A0N();
                }
                C0AX.A01(obj);
                BSa bSa = (BSa) c22390Akq.A01;
                B5N b5n = (B5N) c22390Akq.A02;
                LithoView lithoView7 = b5n.A01;
                if (lithoView7 != null) {
                    FbUserSession fbUserSessionA0C6 = AbstractC165607oQ.A0C(b5n.A05);
                    MigColorScheme migColorSchemeA0o5 = AbstractC165627oS.A0o(((B5N) c22390Akq.A02).A02);
                    String str10 = bSa.A03;
                    if (str10 == null) {
                        str10 = "";
                    }
                    String str11 = bSa.A07;
                    String str12 = str11 != null ? str11 : "";
                    boolean z9 = bSa.A09;
                    String str13 = bSa.A02;
                    B5N b5n2 = (B5N) c22390Akq.A02;
                    C22615AoZ c22615AoZA0w2 = AbstractC22352AkD.A0w(b5n2, 8);
                    C22433AlX c22433AlXA0v5 = AbstractC22352AkD.A0v(b5n2, 10);
                    C22615AoZ c22615AoZA0w3 = AbstractC22352AkD.A0w(b5n2, 9);
                    C45441zC c45441zC = b5n2.A04;
                    C18P.A1I(fbUserSessionA0C6, migColorSchemeA0o5);
                    C24750yX.A0G(c45441zC, 10);
                    C25107Bqa c25107Bqa = new C25107Bqa();
                    c25107Bqa.A00 = fbUserSessionA0C6;
                    c25107Bqa.A02 = migColorSchemeA0o5;
                    c25107Bqa.A04 = str10;
                    c25107Bqa.A05 = str12;
                    c25107Bqa.A09 = z9;
                    c25107Bqa.A03 = str13;
                    c25107Bqa.A06 = c22615AoZA0w2;
                    c25107Bqa.A08 = c22433AlXA0v5;
                    c25107Bqa.A07 = c22615AoZA0w3;
                    c25107Bqa.A01 = c45441zC;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    lithoView7.A11(c25107Bqa);
                }
                Fragment fragment2 = (Fragment) c22390Akq.A02;
                if (bSa.A02 != null) {
                    String strA0k2 = AbstractC93744aC.A0k(AbstractC93744aC.A05(fragment2), 2132018347);
                    C93784aG c93784aGA0l2 = AbstractC22358AkJ.A0l();
                    Context context2 = fragment2.getContext();
                    if (context2 == null) {
                        throw AnonymousClass001.A0O();
                    }
                    C23061AwO c23061AwOA042 = c93784aGA0l2.A04(context2);
                    c23061AwOA042.A0J(strA0k2);
                    c23061AwOA042.A0F(DialogInterfaceOnClickListenerC27873DBn.A00, AbstractC22363AkO.A0k(c23061AwOA042, fragment2, AbstractC93744aC.A05(fragment2).getString(2132018348)));
                    AbstractC22355AkG.A17(c23061AwOA042);
                }
                return C0Es.A00;
            case 47:
                C0AY c0ay3 = C0AY.A02;
                if (c22390Akq.A00 != 0) {
                    c22456Alw2 = (C22456Alw) c22390Akq.A01;
                    C0AX.A01(obj);
                } else {
                    C0AX.A01(obj);
                    c22456Alw2 = (C22456Alw) c22390Akq.A01;
                }
                if (c22456Alw2 != null) {
                    while (c22456Alw2.A0T) {
                        AbstractC22360AkL.A1G(((B5N) c22390Akq.A02).A04);
                        c22390Akq.A01 = c22456Alw2;
                        c22390Akq.A00 = 1;
                        if (AbstractC43451vZ.A01(c22390Akq, 10L) == c0ay3) {
                            return c0ay3;
                        }
                    }
                }
                return C0Es.A00;
            case ReportFieldString.DEFAULT_STRING_FIELD_LENGTH /* 48 */:
                if (c22390Akq.A00 != 0) {
                    throw AnonymousClass001.A0N();
                }
                C0AX.A01(obj);
                C23960BSx c23960BSx = (C23960BSx) c22390Akq.A01;
                B59 b59 = (B59) c22390Akq.A02;
                LithoView lithoView8 = b59.A00;
                if (lithoView8 != null) {
                    FbUserSession fbUserSessionA0C7 = AbstractC165607oQ.A0C(b59.A05);
                    MigColorScheme migColorSchemeA0o6 = AbstractC165627oS.A0o(b59.A03);
                    Context context3 = b59.getContext();
                    if (context3 == null) {
                        throw AnonymousClass001.A0O();
                    }
                    String strA0t4 = C18N.A0t(context3, 2132035339);
                    String str14 = ((BSa) AbstractC22353AkE.A0Z(b59.A06).A0N.getValue()).A07;
                    C22433AlX c22433AlXA0v6 = AbstractC22352AkD.A0v(b59, 11);
                    C22615AoZ c22615AoZA0w4 = AbstractC22352AkD.A0w(b59, 10);
                    AbstractC165637oT.A1P(fbUserSessionA0C7, migColorSchemeA0o6, c23960BSx);
                    C25177Bri c25177Bri = new C25177Bri();
                    c25177Bri.A00 = fbUserSessionA0C7;
                    c25177Bri.A02 = migColorSchemeA0o6;
                    c25177Bri.A04 = strA0t4;
                    c25177Bri.A01 = c23960BSx;
                    c25177Bri.A03 = str14;
                    c25177Bri.A06 = c22433AlXA0v6;
                    c25177Bri.A05 = c22615AoZA0w4;
                    c24318Bdr = c25177Bri;
                    lithoView3 = lithoView8;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    lithoView3.A11(c24318Bdr);
                }
                return C0Es.A00;
            case 49:
                if (c22390Akq.A00 != 0) {
                    throw AnonymousClass001.A0N();
                }
                C0AX.A01(obj);
                C22455Alv c22455Alv = (C22455Alv) c22390Akq.A01;
                List listA1H = AbstractC22353AkE.A1a(c22455Alv.A02) ? AbstractC16250gj.A1H("", "", "") : (List) c22455Alv.A02;
                List list3 = (List) c22455Alv.A03;
                if (list3 == null) {
                    list3 = C17700kr.A00;
                }
                List list4 = (List) c22455Alv.A01;
                if (list4 == null) {
                    list4 = C17700kr.A00;
                }
                List list5 = (List) c22455Alv.A00;
                if (list5 == null) {
                    list5 = C17700kr.A00;
                }
                B5L b5l = (B5L) c22390Akq.A02;
                LithoView lithoView9 = b5l.A00;
                if (lithoView9 != null) {
                    FbUserSession fbUserSessionA0C8 = AbstractC165607oQ.A0C(b5l.A05);
                    MigColorScheme migColorSchemeA0o7 = AbstractC165627oS.A0o(((B5L) c22390Akq.A02).A03);
                    B5L b5l2 = (B5L) c22390Akq.A02;
                    C22615AoZ c22615AoZA0w5 = AbstractC22352AkD.A0w(b5l2, 11);
                    int iA08 = C18N.A08(C34781ei.A03(AbstractC22357AkI.A0P(b5l2.A02), AbstractC165607oQ.A0C(((B5L) c22390Akq.A02).A05)), 72623125267088659L);
                    AbstractC27651CzM abstractC27651CzM8 = ((B5L) c22390Akq.A02).A01;
                    if (abstractC27651CzM8 == null) {
                        throw AnonymousClass001.A0O();
                    }
                    String str15 = c22455Alv.A04;
                    if (str15 == null) {
                        str15 = "";
                    }
                    String str16 = c22455Alv.A05;
                    if (str16 == null) {
                        str16 = "";
                    }
                    boolean zA1W2 = AbstractC22357AkI.A1W(list3.size(), C18N.A08(AbstractC22359AkK.A0k(AbstractC22357AkI.A0P(((B5L) c22390Akq.A02).A02), ((B5L) c22390Akq.A02).A05.getValue()), 72622365057680409L));
                    boolean zA1W3 = AbstractC22357AkI.A1W(list4.size(), C18N.A08(AbstractC22359AkK.A0k(AbstractC22357AkI.A0P(((B5L) c22390Akq.A02).A02), ((B5L) c22390Akq.A02).A05.getValue()), 72622365057745946L));
                    EnumC25885CIf enumC25885CIfA01 = B5L.A01((B5L) c22390Akq.A02);
                    boolean zA1X3 = C18N.A1X(AbstractC22359AkK.A0k(AbstractC22357AkI.A0P(((B5L) c22390Akq.A02).A02), ((B5L) c22390Akq.A02).A05.getValue()), 72341650292481444L);
                    C18P.A1I(fbUserSessionA0C8, migColorSchemeA0o7);
                    C24750yX.A0G(listA1H, 8);
                    C24750yX.A0G(enumC25885CIfA01, 14);
                    C25199BsA c25199BsA = new C25199BsA();
                    c25199BsA.A01 = fbUserSessionA0C8;
                    c25199BsA.A04 = migColorSchemeA0o7;
                    c25199BsA.A0B = c22615AoZA0w5;
                    c25199BsA.A00 = iA08;
                    c25199BsA.A03 = abstractC27651CzM8;
                    c25199BsA.A05 = str15;
                    c25199BsA.A06 = str16;
                    c25199BsA.A09 = listA1H;
                    c25199BsA.A0A = list3;
                    c25199BsA.A0D = zA1W2;
                    c25199BsA.A08 = list4;
                    c25199BsA.A0C = zA1W3;
                    c25199BsA.A07 = list5;
                    c25199BsA.A02 = enumC25885CIfA01;
                    c25199BsA.A0E = zA1X3;
                    c24318Bdr = c25199BsA;
                    lithoView3 = lithoView9;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    lithoView3.A11(c24318Bdr);
                }
                return C0Es.A00;
        }
    }

    @Override // p000X.AbstractC09620Lt
    public final InterfaceC09350Kg create(Object obj, InterfaceC09350Kg interfaceC09350Kg) {
        Object obj2;
        Object obj3;
        int i;
        Object obj4;
        Object obj5;
        int i2;
        Object obj6;
        int i3;
        switch (this.f870$t) {
            case 0:
                obj2 = this.A02;
                obj3 = this.A01;
                i = 0;
                return new C22390Akq(obj3, obj2, interfaceC09350Kg, i);
            case 1:
                obj4 = this.A01;
                obj5 = this.A02;
                i2 = 1;
                return new C22390Akq(obj4, obj5, interfaceC09350Kg, i2);
            case 2:
                obj4 = this.A01;
                obj5 = this.A02;
                i2 = 2;
                return new C22390Akq(obj4, obj5, interfaceC09350Kg, i2);
            case 3:
                obj2 = this.A02;
                obj3 = this.A01;
                i = 3;
                return new C22390Akq(obj3, obj2, interfaceC09350Kg, i);
            case 4:
                obj6 = this.A02;
                i3 = 4;
                C22390Akq c22390Akq = new C22390Akq(obj6, interfaceC09350Kg, i3);
                c22390Akq.A01 = obj;
                return c22390Akq;
            case 5:
                obj6 = this.A02;
                i3 = 5;
                C22390Akq c22390Akq2 = new C22390Akq(obj6, interfaceC09350Kg, i3);
                c22390Akq2.A01 = obj;
                return c22390Akq2;
            case 6:
                obj2 = this.A02;
                obj3 = this.A01;
                i = 6;
                return new C22390Akq(obj3, obj2, interfaceC09350Kg, i);
            case 7:
                C22390Akq c22390Akq3 = new C22390Akq(interfaceC09350Kg, (Function2) this.A01);
                c22390Akq3.A02 = obj;
                return c22390Akq3;
            case 8:
                obj4 = this.A01;
                obj5 = this.A02;
                i2 = 8;
                return new C22390Akq(obj4, obj5, interfaceC09350Kg, i2);
            case 9:
                obj2 = this.A02;
                obj3 = this.A01;
                i = 9;
                return new C22390Akq(obj3, obj2, interfaceC09350Kg, i);
            case 10:
                obj6 = this.A02;
                i3 = 10;
                C22390Akq c22390Akq22 = new C22390Akq(obj6, interfaceC09350Kg, i3);
                c22390Akq22.A01 = obj;
                return c22390Akq22;
            case 11:
                obj4 = this.A01;
                obj5 = this.A02;
                i2 = 11;
                return new C22390Akq(obj4, obj5, interfaceC09350Kg, i2);
            case 12:
                obj6 = this.A02;
                i3 = 12;
                C22390Akq c22390Akq222 = new C22390Akq(obj6, interfaceC09350Kg, i3);
                c22390Akq222.A01 = obj;
                return c22390Akq222;
            case 13:
                obj6 = this.A02;
                i3 = 13;
                C22390Akq c22390Akq2222 = new C22390Akq(obj6, interfaceC09350Kg, i3);
                c22390Akq2222.A01 = obj;
                return c22390Akq2222;
            case 14:
                obj6 = this.A02;
                i3 = 14;
                C22390Akq c22390Akq22222 = new C22390Akq(obj6, interfaceC09350Kg, i3);
                c22390Akq22222.A01 = obj;
                return c22390Akq22222;
            case 15:
                obj6 = this.A02;
                i3 = 15;
                C22390Akq c22390Akq222222 = new C22390Akq(obj6, interfaceC09350Kg, i3);
                c22390Akq222222.A01 = obj;
                return c22390Akq222222;
            case 16:
                obj6 = this.A02;
                i3 = 16;
                C22390Akq c22390Akq2222222 = new C22390Akq(obj6, interfaceC09350Kg, i3);
                c22390Akq2222222.A01 = obj;
                return c22390Akq2222222;
            case 17:
                obj2 = this.A02;
                obj3 = this.A01;
                i = 17;
                return new C22390Akq(obj3, obj2, interfaceC09350Kg, i);
            case 18:
                obj6 = this.A02;
                i3 = 18;
                C22390Akq c22390Akq22222222 = new C22390Akq(obj6, interfaceC09350Kg, i3);
                c22390Akq22222222.A01 = obj;
                return c22390Akq22222222;
            case 19:
                obj2 = this.A02;
                obj3 = this.A01;
                i = 19;
                return new C22390Akq(obj3, obj2, interfaceC09350Kg, i);
            case 20:
                obj6 = this.A02;
                i3 = 20;
                C22390Akq c22390Akq222222222 = new C22390Akq(obj6, interfaceC09350Kg, i3);
                c22390Akq222222222.A01 = obj;
                return c22390Akq222222222;
            case 21:
                obj2 = this.A02;
                obj3 = this.A01;
                i = 21;
                return new C22390Akq(obj3, obj2, interfaceC09350Kg, i);
            case 22:
                obj6 = this.A02;
                i3 = 22;
                C22390Akq c22390Akq2222222222 = new C22390Akq(obj6, interfaceC09350Kg, i3);
                c22390Akq2222222222.A01 = obj;
                return c22390Akq2222222222;
            case 23:
                obj2 = this.A02;
                obj3 = this.A01;
                i = 23;
                return new C22390Akq(obj3, obj2, interfaceC09350Kg, i);
            case 24:
                obj6 = this.A02;
                i3 = 24;
                C22390Akq c22390Akq22222222222 = new C22390Akq(obj6, interfaceC09350Kg, i3);
                c22390Akq22222222222.A01 = obj;
                return c22390Akq22222222222;
            case 25:
                obj2 = this.A02;
                obj3 = this.A01;
                i = 25;
                return new C22390Akq(obj3, obj2, interfaceC09350Kg, i);
            case 26:
                obj6 = this.A02;
                i3 = 26;
                C22390Akq c22390Akq222222222222 = new C22390Akq(obj6, interfaceC09350Kg, i3);
                c22390Akq222222222222.A01 = obj;
                return c22390Akq222222222222;
            case 27:
                obj2 = this.A02;
                obj3 = this.A01;
                i = 27;
                return new C22390Akq(obj3, obj2, interfaceC09350Kg, i);
            case 28:
                obj6 = this.A02;
                i3 = 28;
                C22390Akq c22390Akq2222222222222 = new C22390Akq(obj6, interfaceC09350Kg, i3);
                c22390Akq2222222222222.A01 = obj;
                return c22390Akq2222222222222;
            case 29:
                obj6 = this.A02;
                i3 = 29;
                C22390Akq c22390Akq22222222222222 = new C22390Akq(obj6, interfaceC09350Kg, i3);
                c22390Akq22222222222222.A01 = obj;
                return c22390Akq22222222222222;
            case 30:
                obj2 = this.A02;
                obj3 = this.A01;
                i = 30;
                return new C22390Akq(obj3, obj2, interfaceC09350Kg, i);
            case 31:
                obj6 = this.A02;
                i3 = 31;
                C22390Akq c22390Akq222222222222222 = new C22390Akq(obj6, interfaceC09350Kg, i3);
                c22390Akq222222222222222.A01 = obj;
                return c22390Akq222222222222222;
            case 32:
                obj6 = this.A02;
                i3 = 32;
                C22390Akq c22390Akq2222222222222222 = new C22390Akq(obj6, interfaceC09350Kg, i3);
                c22390Akq2222222222222222.A01 = obj;
                return c22390Akq2222222222222222;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogo /* 33 */:
                obj2 = this.A02;
                obj3 = this.A01;
                i = 33;
                return new C22390Akq(obj3, obj2, interfaceC09350Kg, i);
            case 34:
                obj2 = this.A02;
                obj3 = this.A01;
                i = 34;
                return new C22390Akq(obj3, obj2, interfaceC09350Kg, i);
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginBottom /* 35 */:
                obj6 = this.A02;
                i3 = 35;
                C22390Akq c22390Akq22222222222222222 = new C22390Akq(obj6, interfaceC09350Kg, i3);
                c22390Akq22222222222222222.A01 = obj;
                return c22390Akq22222222222222222;
            case 36:
                obj2 = this.A02;
                obj3 = this.A01;
                i = 36;
                return new C22390Akq(obj3, obj2, interfaceC09350Kg, i);
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginRight /* 37 */:
                obj2 = this.A02;
                obj3 = this.A01;
                i = 37;
                return new C22390Akq(obj3, obj2, interfaceC09350Kg, i);
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginTop /* 38 */:
                obj2 = this.A02;
                obj3 = this.A01;
                i = 38;
                return new C22390Akq(obj3, obj2, interfaceC09350Kg, i);
            case C0424R.styleable.mapbox_MapView_mapbox_uiQuickZoomGestures /* 39 */:
                obj2 = this.A02;
                obj3 = this.A01;
                i = 39;
                return new C22390Akq(obj3, obj2, interfaceC09350Kg, i);
            case C0424R.styleable.mapbox_MapView_mapbox_uiRotateGestures /* 40 */:
                obj6 = this.A02;
                i3 = 40;
                C22390Akq c22390Akq222222222222222222 = new C22390Akq(obj6, interfaceC09350Kg, i3);
                c22390Akq222222222222222222.A01 = obj;
                return c22390Akq222222222222222222;
            case C0424R.styleable.mapbox_MapView_mapbox_uiScrollGestures /* 41 */:
                obj6 = this.A02;
                i3 = 41;
                C22390Akq c22390Akq2222222222222222222 = new C22390Akq(obj6, interfaceC09350Kg, i3);
                c22390Akq2222222222222222222.A01 = obj;
                return c22390Akq2222222222222222222;
            case C0424R.styleable.mapbox_MapView_mapbox_uiTiltGestures /* 42 */:
                obj6 = this.A02;
                i3 = 42;
                C22390Akq c22390Akq22222222222222222222 = new C22390Akq(obj6, interfaceC09350Kg, i3);
                c22390Akq22222222222222222222.A01 = obj;
                return c22390Akq22222222222222222222;
            case C0424R.styleable.mapbox_MapView_mapbox_uiZoomGestures /* 43 */:
                obj6 = this.A02;
                i3 = 43;
                C22390Akq c22390Akq222222222222222222222 = new C22390Akq(obj6, interfaceC09350Kg, i3);
                c22390Akq222222222222222222222.A01 = obj;
                return c22390Akq222222222222222222222;
            case 44:
                obj6 = this.A02;
                i3 = 44;
                C22390Akq c22390Akq2222222222222222222222 = new C22390Akq(obj6, interfaceC09350Kg, i3);
                c22390Akq2222222222222222222222.A01 = obj;
                return c22390Akq2222222222222222222222;
            case 45:
                obj6 = this.A02;
                i3 = 45;
                C22390Akq c22390Akq22222222222222222222222 = new C22390Akq(obj6, interfaceC09350Kg, i3);
                c22390Akq22222222222222222222222.A01 = obj;
                return c22390Akq22222222222222222222222;
            case 46:
                obj6 = this.A02;
                i3 = 46;
                C22390Akq c22390Akq222222222222222222222222 = new C22390Akq(obj6, interfaceC09350Kg, i3);
                c22390Akq222222222222222222222222.A01 = obj;
                return c22390Akq222222222222222222222222;
            case 47:
                obj6 = this.A02;
                i3 = 47;
                C22390Akq c22390Akq2222222222222222222222222 = new C22390Akq(obj6, interfaceC09350Kg, i3);
                c22390Akq2222222222222222222222222.A01 = obj;
                return c22390Akq2222222222222222222222222;
            case ReportFieldString.DEFAULT_STRING_FIELD_LENGTH /* 48 */:
                obj6 = this.A02;
                i3 = 48;
                C22390Akq c22390Akq22222222222222222222222222 = new C22390Akq(obj6, interfaceC09350Kg, i3);
                c22390Akq22222222222222222222222222.A01 = obj;
                return c22390Akq22222222222222222222222222;
            default:
                obj6 = this.A02;
                i3 = 49;
                C22390Akq c22390Akq222222222222222222222222222 = new C22390Akq(obj6, interfaceC09350Kg, i3);
                c22390Akq222222222222222222222222222.A01 = obj;
                return c22390Akq222222222222222222222222222;
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((C22390Akq) AbstractC22353AkE.A13(obj2, obj, this)).invokeSuspend(C0Es.A00);
    }

    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    /* JADX WARN: Removed duplicated region for block: B:259:0x0126 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:291:0x01d4 A[RETURN] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:258:0x0124 -> B:256:0x0109). Please report as a decompilation issue!!! */
    @Override // p000X.AbstractC09620Lt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r9) {
        /*
            Method dump skipped, instructions count: 592
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: p000X.C22390Akq.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @NeverInline
    public C22390Akq(Object obj, Object obj2, InterfaceC09350Kg interfaceC09350Kg, int i) {
        super(2, interfaceC09350Kg);
        this.f870$t = i;
        this.A01 = obj;
        this.A02 = obj2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @NeverInline
    public C22390Akq(Object obj, InterfaceC09350Kg interfaceC09350Kg, int i) {
        super(2, interfaceC09350Kg);
        this.f870$t = i;
        this.A02 = obj;
    }
}
