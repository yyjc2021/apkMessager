package p000X;

import android.animation.ArgbEvaluator;
import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.os.Parcelable;
import android.view.View;
import android.widget.FrameLayout;
import androidx.core.widget.NestedScrollView;
import androidx.fragment.app.Fragment;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.staggeredgrid.HorizontalStaggeredLayoutManager;
import com.facebook.errorreporting.field.ReportFieldString;
import com.facebook.messaging.composer.stax.theme.model.MigComposerColorTheme;
import com.facebook.messaging.customthreads.threadsettings.picker.customtheme.fragment.GeneratedThemeCreationFragment;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.msys.thread.aibot.reminders.contextmenu.AiBotRemindersContextMenuFragment;
import com.facebook.messaging.msys.thread.componentcreator.threadview.initparams.ThreadViewAiBotParamsMetadata;
import com.facebook.messaging.msys.thread.debug.MessageDebugMenuFragment;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.orca.R$dimen.C01882;
import com.facebook.xapp.messaging.composer.event.ComposerEvent;
import com.facebook.xapp.messaging.composer.text.event.TextFieldExpandEvent;
import com.facebook.xapp.messaging.contextualmessage.model.ContextualMessageEntity;
import com.google.common.collect.ImmutableSet;
import com.google.common.collect.RegularImmutableSet;
import com.mapbox.mapboxsdk.C0424R;
import dalvik.annotation.optimization.NeverInline;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.TimeZone;
import kotlin.jvm.functions.Function0;
import redex.C$StoreFenceHelper;

/* renamed from: X.Aki */
/* loaded from: classes6.dex */
public final class C22382Aki extends C0RQ implements Function0 {

    /* renamed from: $t */
    public final int f863$t;
    public final Object A00;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @NeverInline
    public C22382Aki(Object obj, int i) {
        super(0);
        this.f863$t = i;
        this.A00 = obj;
    }

    public static Object A00(C22382Aki c22382Aki) {
        C4r c4r = (C4r) c22382Aki.A00;
        C41681s6 c41681s6 = c4r.A0C;
        InterfaceC30156EAq interfaceC30156EAq = c4r.A0h;
        FrameLayout frameLayout = c4r.A02;
        Fragment fragment = c4r.A03;
        FbUserSession fbUserSession = c4r.A05;
        C0K4 c0k4 = c4r.A15;
        MigColorScheme migColorScheme = ((MigComposerColorTheme) c0k4.getValue()).A03;
        C24750yX.A0C(migColorScheme);
        ThreadKey threadKey = c4r.A0a;
        C0X0 c0x0 = c4r.A04;
        AbstractC93764aE.A0k(1, fbUserSession, threadKey, c0x0);
        DYO dyo = new DYO();
        dyo.A01 = fbUserSession;
        dyo.A03 = migColorScheme;
        dyo.A02 = threadKey;
        dyo.A00 = c0x0;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        MigColorScheme migColorScheme2 = ((MigComposerColorTheme) c0k4.getValue()).A03;
        C24750yX.A0C(migColorScheme2);
        C24750yX.A0G(fbUserSession, 1);
        DYN dyn = new DYN();
        dyn.A00 = fbUserSession;
        dyn.A02 = migColorScheme2;
        dyn.A01 = C273518x.A00(69450);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        MigColorScheme migColorScheme3 = ((MigComposerColorTheme) c0k4.getValue()).A03;
        C24750yX.A0C(migColorScheme3);
        AbstractC93764aE.A0k(1, fbUserSession, threadKey, c0x0);
        DYP dyp = new DYP();
        dyp.A01 = fbUserSession;
        dyp.A03 = migColorScheme3;
        dyp.A02 = threadKey;
        dyp.A00 = c0x0;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        List listA1H = AbstractC16250gj.A1H(dyo, dyn, dyp);
        C146366sS c146366sS = c4r.A0i;
        C146196s9 c146196s9 = new C146196s9();
        AbstractC22363AkO.A1U(c41681s6, interfaceC30156EAq, frameLayout, fragment);
        DXL dxl = new DXL();
        dxl.A03 = c41681s6;
        dxl.A06 = interfaceC30156EAq;
        dxl.A00 = frameLayout;
        dxl.A01 = fragment;
        dxl.A09 = listA1H;
        dxl.A02 = fbUserSession;
        dxl.A07 = c146366sS;
        dxl.A04 = c146196s9;
        C71Z c71z = new C71Z();
        dxl.A08 = c71z;
        dxl.A05 = new C1510271a(c71z);
        dxl.A0A = AnonymousClass016.A01(new C22382Aki(dxl, 34));
        dxl.A0B = AnonymousClass016.A01(new C22382Aki(dxl, 35));
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return dxl;
    }

    public static Object A01(C22382Aki c22382Aki) throws Resources.NotFoundException {
        C23065AwW c23065AwW = (C23065AwW) c22382Aki.A00;
        float f = NestedScrollView.A0T;
        Context context = c23065AwW.getContext();
        int dimensionPixelSize = context.getResources().getDimensionPixelSize(C01882._name_removed__res_0x7f19000e);
        int dimensionPixelSize2 = context.getResources().getDimensionPixelSize(C01882._name_removed__res_0x7f190015);
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        Iterator it = new C066307b(0, c23065AwW.A01).iterator();
        while (it.hasNext()) {
            int i = 0;
            if (AbstractC22352AkD.A03(it) % 2 == 0) {
                i = dimensionPixelSize2;
            }
            AnonymousClass001.A1J(arrayListA0t, i);
        }
        HorizontalStaggeredLayoutManager horizontalStaggeredLayoutManager = new HorizontalStaggeredLayoutManager(context, new C51286OpT((List) arrayListA0t, dimensionPixelSize, dimensionPixelSize, 1), c23065AwW.A01, true, false);
        horizontalStaggeredLayoutManager.A09 = new C26947CmB(c23065AwW);
        return horizontalStaggeredLayoutManager;
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x0044  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Object A02(C22382Aki c22382Aki) {
        C147186tn c147186tnA00;
        C6i1 c6i1 = (C6i1) c22382Aki.A00;
        ImmutableSet immutableSet = AbstractC22421AlL.A1Z;
        ThreadViewAiBotParamsMetadata threadViewAiBotParamsMetadata = (ThreadViewAiBotParamsMetadata) c6i1.A0N.A00(ThreadViewAiBotParamsMetadata.A10);
        if (threadViewAiBotParamsMetadata == null || !threadViewAiBotParamsMetadata.A0P) {
            c147186tnA00 = AbstractC147176tm.A00((MigComposerColorTheme) c6i1.A15.getValue());
        } else {
            c6i1.A0D();
            if (!C34781ei.A0Y(c6i1.A04)) {
                C147186tn c147186tnA002 = AbstractC147176tm.A00((MigComposerColorTheme) c6i1.A15.getValue());
                InterfaceC22548AnS interfaceC22548AnS = c147186tnA002.A03;
                if (interfaceC22548AnS == null) {
                    C2N6.A07(interfaceC22548AnS, "boltTheme");
                    throw C0RU.createAndThrow();
                }
                int i = c147186tnA002.A02;
                c147186tnA00 = new C147186tn(interfaceC22548AnS, c147186tnA002.A04, -1, c147186tnA002.A01, i);
            }
        }
        C24750yX.A0F(c147186tnA00);
        return c147186tnA00;
    }

    public static Object A03(C22382Aki c22382Aki) {
        Date date;
        AiBotRemindersContextMenuFragment aiBotRemindersContextMenuFragment = (AiBotRemindersContextMenuFragment) c22382Aki.A00;
        Context contextRequireContext = aiBotRemindersContextMenuFragment.requireContext();
        if (aiBotRemindersContextMenuFragment.A00 == null) {
            C18N.A1A();
            throw C0RU.createAndThrow();
        }
        String string = aiBotRemindersContextMenuFragment.requireArguments().getString("AiBotRemindersContextMenuFragment.arg_message_text");
        if (string == null) {
            throw AnonymousClass001.A0O();
        }
        ContextualMessageEntity contextualMessageEntity = (ContextualMessageEntity) aiBotRemindersContextMenuFragment.requireArguments().getParcelable("AiBotRemindersContextMenuFragment.arg_contextual_message_entity");
        C22382Aki c22382Aki2 = new C22382Aki(aiBotRemindersContextMenuFragment, 6);
        if (contextualMessageEntity == null || (date = contextualMessageEntity.A01) == null) {
            AbstractC165617oR.A1T(AbstractC22359AkK.A0s(contextRequireContext), 2132020870);
        } else {
            C03R c03r = contextualMessageEntity.A02;
            int iA04 = AbstractC22357AkI.A04(c03r);
            int iA042 = AbstractC22356AkH.A04(c03r);
            if (iA04 >= 0 && iA042 <= string.length() && iA04 < iA042) {
                string = AbstractC93744aC.A0r(AbstractC10760Rg.A0Z(C24750yX.A05(string, 0, iA04), AbstractC93734aB.A18(string, iA042)));
            }
            if (string.length() == 0) {
                string = C18N.A0t(contextRequireContext, 2132020871);
            }
            long time = date.getTime();
            long time2 = date.getTime() + 3600000;
            TimeZone timeZone = TimeZone.getDefault();
            J44 j44 = (J44) AbstractC272018e.A07(contextRequireContext, 115354);
            try {
                Intent intentA08 = AnonymousClass001.A08("android.intent.action.EDIT");
                intentA08.setType("vnd.android.cursor.item/event");
                Intent intentPutExtra = intentA08.putExtra(AnonymousClass000.A00(116), time).putExtra("endTime", time2).putExtra("allDay", false).putExtra("title", string);
                String string2 = ((Context) C273418w.A0D(j44.A01)).getString(2132022438, "");
                C24750yX.A0C(string2);
                intentPutExtra.putExtra("description", string2).putExtra(AbstractC36434HSp.A00(306), timeZone != null ? timeZone.getID() : null);
                C09a.A00().A06().A0B(contextRequireContext, intentA08);
            } catch (Exception unused) {
                AbstractC165617oR.A1T(AbstractC22359AkK.A0s(contextRequireContext), 2132020870);
            }
        }
        c22382Aki2.invoke();
        return C0Es.A00;
    }

    public static Object A04(C22382Aki c22382Aki) {
        Fragment fragment = (Fragment) c22382Aki.A00;
        Context contextRequireContext = fragment.requireContext();
        String string = fragment.requireArguments().getString("AiBotRemindersContextMenuFragment.arg_message_text");
        if (string == null) {
            throw AnonymousClass001.A0O();
        }
        ContextualMessageEntity contextualMessageEntity = (ContextualMessageEntity) fragment.requireArguments().getParcelable("AiBotRemindersContextMenuFragment.arg_contextual_message_entity");
        C22382Aki c22382Aki2 = new C22382Aki(fragment, 4);
        if (contextualMessageEntity != null) {
            C03R c03r = contextualMessageEntity.A02;
            int iA04 = AbstractC22357AkI.A04(c03r);
            int iA042 = AbstractC22356AkH.A04(c03r);
            if (iA04 >= 0 && iA042 <= string.length() && iA04 < iA042) {
                string = C24750yX.A05(string, iA04, iA042);
            }
        }
        ((ClipboardManager) C28231Dh.A01(contextRequireContext, 132499)).setPrimaryClip(ClipData.newPlainText(AbstractC165597oP.A00(39), string));
        AbstractC165617oR.A1T(AbstractC22359AkK.A0s(contextRequireContext), 2132020957);
        c22382Aki2.invoke();
        return C0Es.A00;
    }

    public static Object A05(C22382Aki c22382Aki) {
        AiBotRemindersContextMenuFragment aiBotRemindersContextMenuFragment = (AiBotRemindersContextMenuFragment) c22382Aki.A00;
        D8g d8g = D8g.A00;
        Context contextRequireContext = aiBotRemindersContextMenuFragment.requireContext();
        FbUserSession fbUserSession = aiBotRemindersContextMenuFragment.A00;
        if (fbUserSession == null) {
            C18N.A1A();
            throw C0RU.createAndThrow();
        }
        Parcelable parcelable = aiBotRemindersContextMenuFragment.requireArguments().getParcelable("AiBotRemindersContextMenuFragment.arg_thread_key");
        if (parcelable == null) {
            throw AnonymousClass001.A0O();
        }
        ThreadKey threadKey = (ThreadKey) parcelable;
        String string = aiBotRemindersContextMenuFragment.requireArguments().getString("AiBotRemindersContextMenuFragment.arg_message_text");
        if (string == null) {
            throw AnonymousClass001.A0O();
        }
        String string2 = aiBotRemindersContextMenuFragment.requireArguments().getString("AiBotRemindersContextMenuFragment.arg_message_id");
        if (string2 == null) {
            throw AnonymousClass001.A0O();
        }
        CKR ckr = CKR.A03;
        d8g.A01(contextRequireContext, fbUserSession, threadKey, new C28556Dck(aiBotRemindersContextMenuFragment, 2), new C28559Dcn(aiBotRemindersContextMenuFragment), ckr, string, string2);
        return C0Es.A00;
    }

    public static Object A06(C22382Aki c22382Aki, int i) {
        String str;
        int i2;
        int i3;
        int i4;
        int i5;
        C137236bs c137236bs;
        ComposerEvent composerEventA00;
        switch (i) {
            case 8:
                return AbstractC165627oS.A0L().A04(((Fragment) c22382Aki.A00).mArguments);
            case 9:
            case 10:
            case 18:
            case 19:
            case 20:
            case 21:
            case 22:
            case 23:
            case 24:
            case 25:
            case 26:
            case 27:
            case 28:
            case 29:
            case 30:
            case 31:
            case 32:
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogo /* 33 */:
            default:
                AbstractC22352AkD.A1Q(c22382Aki.A00);
                return C0Es.A00;
            case 11:
                c137236bs = (C137236bs) c22382Aki.A00;
                composerEventA00 = AbstractC26581Cg6.A00(CKZ.A06, null);
                AbstractC167517se.A02(c137236bs, composerEventA00);
                return C0Es.A00;
            case 12:
                c137236bs = (C137236bs) c22382Aki.A00;
                composerEventA00 = TextFieldExpandEvent.A00;
                AbstractC167517se.A02(c137236bs, composerEventA00);
                return C0Es.A00;
            case 13:
                C4s c4s = (C4s) c22382Aki.A00;
                ImmutableSet immutableSet = AbstractC22421AlL.A1Z;
                return AbstractC22358AkJ.A0u(c4s.A05, 148466);
            case 14:
                return A02(c22382Aki);
            case 15:
                C4r c4r = (C4r) c22382Aki.A00;
                ImmutableSet immutableSet2 = AbstractC22421AlL.A1Z;
                return new C7YD(c4r.A00);
            case 16:
                return A00(c22382Aki);
            case 17:
                return new C1729085o((FbUserSession) c22382Aki.A00, C0RG.A01);
            case 34:
                DXL dxl = (DXL) c22382Aki.A00;
                C1513172d c1513172d = new C1513172d(AbstractC93734aB.A0B(dxl.A00), dxl.A01, null, false, false, false);
                c1513172d.A07(dxl.A08);
                return c1513172d;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginBottom /* 35 */:
                return Integer.valueOf(((DXL) c22382Aki.A00).A00.getContext().getResources().getDimensionPixelSize(C01882._name_removed__res_0x7f190039));
            case 36:
                C27644CzF c27644CzF = (C27644CzF) c22382Aki.A00;
                GeneratedThemeCreationFragment generatedThemeCreationFragmentA00 = AbstractC26362CcE.A00(c27644CzF.A08, c27644CzF.A0D, c27644CzF.A0F, null, C29292DqH.A00, c27644CzF.A0G, c27644CzF.A0H, c27644CzF.A0J, c27644CzF.A0K);
                C0X0 c0x0 = c27644CzF.A01;
                if (c0x0 == null) {
                    throw AnonymousClass001.A0O();
                }
                generatedThemeCreationFragmentA00.A0x(c0x0, "GeneratedThemeCreationFragment");
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginRight /* 37 */:
                AbstractC22352AkD.A1S(c22382Aki.A00);
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginTop /* 38 */:
                FbUserSession fbUserSession = ((MessageDebugMenuFragment) c22382Aki.A00).A01;
                if (fbUserSession != null) {
                    C27603CyQ c27603CyQ = new C27603CyQ();
                    c27603CyQ.A00 = fbUserSession;
                    c27603CyQ.A05 = AnonymousClass016.A00(C0RG.A01, C74903cA.A00);
                    c27603CyQ.A01 = C273518x.A00(32974);
                    c27603CyQ.A04 = C273518x.A00(131280);
                    c27603CyQ.A03 = C273518x.A00(68528);
                    c27603CyQ.A02 = C273518x.A00(65572);
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    return c27603CyQ;
                }
                str = "fbUserSession";
                C24750yX.A0O(str);
                throw C0RU.createAndThrow();
            case C0424R.styleable.mapbox_MapView_mapbox_uiQuickZoomGestures /* 39 */:
                return c22382Aki.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiRotateGestures /* 40 */:
                return AbstractC22353AkE.A0t(c22382Aki.A00);
            case C0424R.styleable.mapbox_MapView_mapbox_uiScrollGestures /* 41 */:
                return AbstractC22360AkL.A0I(c22382Aki.A00);
            case C0424R.styleable.mapbox_MapView_mapbox_uiTiltGestures /* 42 */:
                MessageDebugMenuFragment messageDebugMenuFragment = (MessageDebugMenuFragment) c22382Aki.A00;
                FbUserSession fbUserSession2 = messageDebugMenuFragment.A01;
                if (fbUserSession2 != null) {
                    Object objA05 = C1C7.A05(fbUserSession2, 82640);
                    Object objA01 = C272118f.A01(68528);
                    String str2 = messageDebugMenuFragment.A03;
                    if (str2 != null) {
                        Bundle bundle = messageDebugMenuFragment.A00;
                        Object value = messageDebugMenuFragment.A04.getValue();
                        AbstractC93764aE.A0k(2, objA05, value, objA01);
                        return AbstractC22362AkN.A08(C23153Ay5.class, C18N.A10(), new C43786Kl8(objA05, bundle, objA01, value, str2, 1));
                    }
                    str = "messagePk";
                } else {
                    str = "fbUserSession";
                }
                C24750yX.A0O(str);
                throw C0RU.createAndThrow();
            case C0424R.styleable.mapbox_MapView_mapbox_uiZoomGestures /* 43 */:
                View view = (View) c22382Aki.A00;
                view.setOnClickListener(null);
                view.setVisibility(8);
                return C0Es.A00;
            case 44:
                i2 = 148469;
                return ((C3Iq) c22382Aki.A00).A04.A00(i2);
            case 45:
                i2 = 148466;
                return ((C3Iq) c22382Aki.A00).A04.A00(i2);
            case 46:
                C1731786q c1731786q = (C1731786q) c22382Aki.A00;
                P1A p1a = new P1A();
                p1a.A05 = null;
                p1a.A02 = null;
                p1a.A04 = null;
                p1a.A03 = null;
                p1a.A06 = null;
                p1a.A07 = null;
                p1a.A08 = null;
                p1a.A00 = 0L;
                p1a.A01 = null;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                c1731786q.A02(p1a);
                return C0Es.A00;
            case 47:
                C1075453g c1075453g = (C1075453g) c22382Aki.A00;
                c1075453g.A01(AbstractC22362AkN.A0w(c1075453g));
                return C0Es.A00;
            case ReportFieldString.DEFAULT_STRING_FIELD_LENGTH /* 48 */:
                AbstractC22352AkD.A1R(c22382Aki.A00);
                return C0Es.A00;
            case 49:
                C9OX c9ox = (C9OX) c22382Aki.A00;
                if (!c9ox.A0E) {
                    return null;
                }
                int size = c9ox.A08.size();
                boolean zBWL = c9ox.A03.BWL();
                CZF czf = AbstractC26673Chh.A00;
                C24750yX.A0G(czf, 2);
                if (zBWL) {
                    i3 = czf.A04;
                    i4 = czf.A02;
                    i5 = czf.A00;
                } else {
                    i3 = czf.A05;
                    i4 = czf.A03;
                    i5 = czf.A01;
                }
                ArrayList arrayListA0t = AnonymousClass001.A0t();
                int i6 = (int) (size * 0.75d);
                ArgbEvaluator argbEvaluator = new ArgbEvaluator();
                arrayListA0t.addAll(AbstractC26617Cgh.A00(argbEvaluator, i3, i4, i6));
                arrayListA0t.addAll(AbstractC26617Cgh.A00(argbEvaluator, i4, i5, size - i6));
                return arrayListA0t;
        }
    }

    public static C0K4 A07(Integer num, Object obj, int i) {
        return AnonymousClass016.A00(num, new C22382Aki(obj, i));
    }

    /* JADX WARN: Removed duplicated region for block: B:192:0x017d  */
    /* JADX WARN: Removed duplicated region for block: B:197:0x018a  */
    /* JADX WARN: Removed duplicated region for block: B:230:0x02b1  */
    /* JADX WARN: Removed duplicated region for block: B:243:0x038e  */
    /* JADX WARN: Removed duplicated region for block: B:257:0x03f0  */
    @Override // kotlin.jvm.functions.Function0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ Object invoke() {
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        Object objA1Y;
        int i;
        int i2;
        int i3 = this.f863$t;
        switch (i3) {
            case 0:
                return new ViewTreeObserverOnDrawListenerC27928DFb((AwE) this.A00);
            case 1:
                return A01(this);
            case 2:
                return A05(this);
            case 3:
                AiBotRemindersContextMenuFragment aiBotRemindersContextMenuFragment = (AiBotRemindersContextMenuFragment) this.A00;
                C143036mS c143036mS = aiBotRemindersContextMenuFragment.A01;
                if (c143036mS == null) {
                    C24750yX.A0O("aiBotNuxUtils");
                    throw C0RU.createAndThrow();
                }
                Context contextRequireContext = aiBotRemindersContextMenuFragment.requireContext();
                C0X0 parentFragmentManager = aiBotRemindersContextMenuFragment.getParentFragmentManager();
                C22382Aki c22382Aki = new C22382Aki(aiBotRemindersContextMenuFragment, 2);
                C29371DrY c29371DrY = C29371DrY.A00;
                Parcelable parcelable = aiBotRemindersContextMenuFragment.requireArguments().getParcelable("AiBotRemindersContextMenuFragment.arg_thread_key");
                if (parcelable == null) {
                    throw AnonymousClass001.A0O();
                }
                c143036mS.A0M(contextRequireContext, parentFragmentManager, C2ON.A0s, (ThreadKey) parcelable, c22382Aki, c29371DrY);
                break;
            case 4:
            case 6:
            case 8:
            case 11:
            case 12:
            case 13:
            case 14:
            case 15:
            case 16:
            case 17:
            default:
                return A06(this, i3);
            case 5:
                return A04(this);
            case 7:
                return A03(this);
            case 9:
                C146156s1 c146156s1 = (C146156s1) this.A00;
                InterfaceC89594Fw interfaceC89594Fw = C146156s1.A0m;
                C144816pR c144816pR = c146156s1.A0C;
                c144816pR.A03 = null;
                c144816pR.A0O.A01 = new WeakReference(null);
                C144886pY c144886pY = c144816pR.A0L;
                E97 e97 = c144816pR.A0K;
                C24750yX.A0G(e97, 0);
                AbstractC11850Vz.A08(c144886pY.A00, new C186558qE(e97, 8));
                break;
            case 10:
                if (!AbstractC31971Xk.A00(((C144576p3) this.A00).A05)) {
                    z3 = ((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36326073180380069L);
                }
                return Boolean.valueOf(z3);
            case 18:
                return Integer.valueOf(((AbstractC22421AlL) this.A00).A0Z().A00);
            case 19:
                AbstractC22421AlL abstractC22421AlL = (AbstractC22421AlL) this.A00;
                return abstractC22421AlL.A0S(abstractC22421AlL.A0a);
            case 20:
                AbstractC272018e.A05(69017);
                AbstractC22421AlL abstractC22421AlL2 = (AbstractC22421AlL) this.A00;
                ImmutableSet immutableSet = AbstractC22421AlL.A1Z;
                return new C148256vi(abstractC22421AlL2.A04, abstractC22421AlL2.A00);
            case 21:
                AbstractC272018e.A05(68992);
                AbstractC22421AlL abstractC22421AlL3 = (AbstractC22421AlL) this.A00;
                ImmutableSet immutableSet2 = AbstractC22421AlL.A1Z;
                return new C147276ty(abstractC22421AlL3.A04, abstractC22421AlL3.A00);
            case 22:
                AbstractC272018e.A05(68970);
                AbstractC22421AlL abstractC22421AlL4 = (AbstractC22421AlL) this.A00;
                ImmutableSet immutableSet3 = AbstractC22421AlL.A1Z;
                return new C147736uj(abstractC22421AlL4.A04, abstractC22421AlL4.A00);
            case 23:
                AbstractC22421AlL abstractC22421AlL5 = (AbstractC22421AlL) this.A00;
                ImmutableSet immutableSet4 = AbstractC22421AlL.A1Z;
                AbstractC90674Kz abstractC90674Kz = abstractC22421AlL5.A05;
                C24750yX.A0G(abstractC90674Kz, 1);
                return abstractC90674Kz.A00(68594);
            case 24:
                return new C137926d9(((AbstractC22421AlL) this.A00).A0a.A15());
            case 25:
                AbstractC22421AlL abstractC22421AlL6 = (AbstractC22421AlL) this.A00;
                ImmutableSet immutableSet5 = AbstractC22421AlL.A1Z;
                return new C147856uv((C147836ut) C1Y5.A00("com_facebook_messaging_msys_thread_plugins_interfaces_composer_configuration_ComposerConfigurationInterfaceSpec", "AdvancedCrypto", new Object[]{abstractC22421AlL6.A04, abstractC22421AlL6.A00, abstractC22421AlL6.A03, abstractC22421AlL6.A0a, abstractC22421AlL6.A11() ? RegularImmutableSet.A05 : AbstractC22421AlL.A1Z, abstractC22421AlL6.A0K(), C147226ts.A00(abstractC22421AlL6.A0L())}));
            case 26:
                AbstractC22421AlL abstractC22421AlL7 = (AbstractC22421AlL) this.A00;
                if (!abstractC22421AlL7.A0a.A19()) {
                    return null;
                }
                InterfaceC77103i2 interfaceC77103i2 = (InterfaceC77103i2) abstractC22421AlL7.A0E.A00.get();
                C57152hC c57152hC = InterfaceC77103i2.A00;
                return C2IP.A03((C2IP) interfaceC77103i2, C57152hC.A01);
            case 27:
                AbstractC22421AlL abstractC22421AlL8 = (AbstractC22421AlL) this.A00;
                ImmutableSet immutableSet6 = AbstractC22421AlL.A1Z;
                C0M4 c0m4 = abstractC22421AlL8.A0K.A00;
                c0m4.get();
                FbUserSession fbUserSession = abstractC22421AlL8.A04;
                ThreadKey threadKey = abstractC22421AlL8.A0a;
                C24750yX.A0G(threadKey, 1);
                boolean zA15 = threadKey.A15();
                if (!zA15) {
                    z4 = threadKey.A1S();
                }
                c0m4.get();
                if (!zA15) {
                    z5 = threadKey.A1S();
                }
                boolean zA03 = ((C131626Ho) c0m4.get()).A03(threadKey);
                boolean zA02 = ((C131626Ho) c0m4.get()).A02(fbUserSession, threadKey);
                c0m4.get();
                return new C71B(z4, z5, zA03, zA02, ((MobileConfigUnsafeContext) C1CO.A03()).Ac4(72342019657441431L));
            case 28:
                AbstractC22421AlL abstractC22421AlL9 = (AbstractC22421AlL) this.A00;
                C28921Diw c28921Diw = new C28921Diw(abstractC22421AlL9, 5);
                C149666y5 c149666y5 = (C149666y5) abstractC22421AlL9.A12.getValue();
                C24750yX.A0G(c149666y5, 0);
                InterfaceC30156EAq interfaceC30156EAq = abstractC22421AlL9.A0h;
                C24750yX.A0G(interfaceC30156EAq, 0);
                C41681s6 c41681s6 = abstractC22421AlL9.A0Z;
                C24750yX.A0G(c41681s6, 0);
                C22423AlN c22423AlN = abstractC22421AlL9.A0k;
                C24750yX.A0G(c22423AlN, 0);
                C22423AlN c22423AlNA0V = abstractC22421AlL9.A0V();
                C24750yX.A0G(c22423AlNA0V, 0);
                C22423AlN c22423AlN2 = abstractC22421AlL9.A0l;
                C24750yX.A0G(c22423AlN2, 0);
                C142506lZ c142506lZ = abstractC22421AlL9.A0r;
                C24750yX.A0G(c142506lZ, 0);
                FrameLayout frameLayout = abstractC22421AlL9.A02;
                C71B c71b = (C71B) abstractC22421AlL9.A10.getValue();
                C24750yX.A0G(c71b, 0);
                Drawable drawableA0B = abstractC22421AlL9.A0C().A0B(EnumC34131dQ.A5e, EnumC45771zl.SIZE_32, abstractC22421AlL9.A0Z().A03.CsH(C0RG.A0Q));
                C71F c71f = new C71F(abstractC22421AlL9.A0f());
                C71G c71g = (C71G) abstractC22421AlL9.A0J.A00.get();
                C24750yX.A0G(c71g, 0);
                E99 e99 = (E99) abstractC22421AlL9.A0X.A00.get();
                C24750yX.A0G(e99, 0);
                C1296568q c1296568q = (C1296568q) abstractC22421AlL9.A0W.A00.get();
                ThreadKey threadKey2 = abstractC22421AlL9.A0a;
                C24750yX.A0G(threadKey2, 1);
                InterfaceC90164Io interfaceC90164IoA08 = C1CO.A08();
                if (((C1YA) c1296568q.A00.A00.get()).A00() || !C1296568q.A00(threadKey2)) {
                    z = false;
                } else {
                    MobileConfigUnsafeContext mobileConfigUnsafeContext = (MobileConfigUnsafeContext) interfaceC90164IoA08;
                    if (mobileConfigUnsafeContext.Ac4(36323023753662182L)) {
                        z = true;
                        if (!mobileConfigUnsafeContext.Ac4(36323023757004551L)) {
                        }
                    }
                }
                Boolean boolValueOf = Boolean.valueOf(z);
                C24750yX.A0G(abstractC22421AlL9.A0L.A00.get(), 0);
                Fragment fragment = abstractC22421AlL9.A03;
                C0X0 childFragmentManager = fragment.mHost != null ? fragment.mChildFragmentManager : fragment.getChildFragmentManager();
                C24750yX.A0C(childFragmentManager);
                boolean z6 = abstractC22421AlL9 instanceof C4s;
                EB8 eb8 = z6 ? ((C4s) abstractC22421AlL9).A0M : abstractC22421AlL9.A0q;
                C24750yX.A0G(eb8, 0);
                EB8 eb82 = z6 ? ((C4s) abstractC22421AlL9).A0L : abstractC22421AlL9.A0p;
                C24750yX.A0G(eb82, 0);
                InterfaceC30106E8s interfaceC30106E8sA0W = abstractC22421AlL9.A0W();
                boolean z7 = abstractC22421AlL9.A16;
                EB6 eb6 = abstractC22421AlL9.A0f;
                abstractC22421AlL9.A0D();
                if (C34781ei.A0W(abstractC22421AlL9.A00, threadKey2)) {
                    abstractC22421AlL9.A0C.A00.get();
                    z2 = ((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36326163375479771L) ? false : true;
                }
                C0M4 c0m42 = abstractC22421AlL9.A0C.A00;
                c0m42.get();
                boolean zAc4 = ((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36326163375348698L);
                c0m42.get();
                boolean zAc42 = ((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36326163375152089L);
                return new C71I(drawableA0B, frameLayout, childFragmentManager, fragment, c41681s6, c71g, eb6, interfaceC30156EAq, c22423AlNA0V, c22423AlN, c22423AlN2, c149666y5, interfaceC30106E8sA0W, c71b, c71f, eb82, eb8, c142506lZ, e99, boolValueOf, abstractC22421AlL9.A0o() ? abstractC22421AlL9.A0e() : abstractC22421AlL9.A0d(), c28921Diw, abstractC22421AlL9.A0h(), z7, zAc4, abstractC22421AlL9.A0i(), abstractC22421AlL9.A0j(), z2, zAc42, abstractC22421AlL9.A0o());
            case 29:
                return AbstractC147176tm.A00((MigComposerColorTheme) ((AbstractC22421AlL) this.A00).A15.getValue());
            case 30:
                AbstractC22421AlL abstractC22421AlL10 = (AbstractC22421AlL) this.A00;
                if (abstractC22421AlL10.A0a.A15()) {
                    objA1Y = new C71P(abstractC22421AlL10.A04, abstractC22421AlL10.A00);
                    i = 2132032701;
                } else {
                    HTL htl = (HTL) AbstractC272018e.A05(152);
                    Context context = abstractC22421AlL10.A00;
                    objA1Y = htl.A1Y(context, abstractC22421AlL10.A04, null, null, "MESSENGER_INTERFACE", null, null, context.getResources().getDimensionPixelOffset(C01882._name_removed__res_0x7f19009f), false, true);
                    i = 2132032703;
                    if (abstractC22421AlL10.A17) {
                        i = 2132032704;
                    }
                }
                return new C03R(objA1Y, Integer.valueOf(i));
            case 31:
                AbstractC22421AlL abstractC22421AlL11 = (AbstractC22421AlL) this.A00;
                ThreadKey threadKey3 = abstractC22421AlL11.A0a;
                if ((threadKey3.A15() && ((MobileConfigUnsafeContext) abstractC22421AlL11.A0Q()).Ac4(36315739497769160L)) || threadKey3.A1S()) {
                    return new C29973E3o(abstractC22421AlL11, 45).invoke(new C149116xC());
                }
                return null;
            case 32:
                AbstractC22421AlL abstractC22421AlL12 = (AbstractC22421AlL) this.A00;
                C146756t5 c146756t5 = (C146756t5) abstractC22421AlL12.A09.A00.get();
                ThreadKey threadKey4 = abstractC22421AlL12.A0a;
                if (ThreadKey.A0W(threadKey4)) {
                    i2 = 15;
                } else {
                    i2 = 16;
                    if (ThreadKey.A0X(threadKey4)) {
                        i2 = 201;
                    }
                }
                return c146756t5.AWX(abstractC22421AlL12.A0s, null, null, null, i2, 0);
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogo /* 33 */:
                AbstractC272018e.A05(69014);
                return new C112155Ng(((AbstractC22421AlL) this.A00).A0a);
        }
        return C0Es.A00;
    }
}
