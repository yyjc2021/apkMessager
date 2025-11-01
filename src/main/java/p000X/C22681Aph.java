package p000X;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.net.Uri;
import android.os.Bundle;
import android.os.Parcelable;
import android.provider.Settings;
import android.text.Layout;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.text.style.AbsoluteSizeSpan;
import android.text.style.ForegroundColorSpan;
import android.text.style.StrikethroughSpan;
import android.text.style.TypefaceSpan;
import android.util.DisplayMetrics;
import android.util.LongSparseArray;
import android.util.Pair;
import android.util.SparseArray;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.PopupWindow;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.viewercontext.ViewerContext;
import com.facebook.base.activity.FbFragmentActivity;
import com.facebook.common.callercontext.ContextChain;
import com.facebook.errorreporting.field.ReportFieldString;
import com.facebook.fbavatar.cdsavatareditor.richavatarretextureview.impl.AvatarRetextureSparkPreviewController;
import com.facebook.flexlayout.FlexLayoutNative;
import com.facebook.flexlayout.layoutoutput.LayoutOutput;
import com.facebook.litho.ComponentTree;
import com.facebook.media.attachment.Kaleidoscope;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.threadview.jumppill.UnopenedContentPillController;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.orca.R;
import com.facebook.proxygen.TraceFieldType;
import com.facebook.smartcapture.logging.C0251MC;
import com.facebook.smartcapture.logging.SmartCaptureQpl;
import com.facebook.video.common.playerorigin.PlayerOrigin;
import com.facebook.video.engine.api.VideoDataSource;
import com.facebook.video.engine.api.VideoPlayerParams;
import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableList;
import com.mapbox.mapboxsdk.C0424R;
import com.mapbox.mapboxsdk.style.layers.Property;
import dalvik.annotation.optimization.NeverInline;
import java.text.NumberFormat;
import java.util.AbstractCollection;
import java.util.AbstractList;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.BitSet;
import java.util.Calendar;
import java.util.Collection;
import java.util.Collections;
import java.util.Currency;
import java.util.Date;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;
import p000X.AbstractC42501to;
import p000X.AbstractC42631u1;
import p000X.AbstractC42831uN;
import p000X.AbstractC63382tr;
import p000X.C0RU;
import p000X.C24750yX;
import p000X.C44832L7p;
import p000X.N3K;
import p000X.R7L;
import redex.C$StoreFenceHelper;

/* renamed from: X.Aph */
/* loaded from: classes6.dex */
public final class C22681Aph {
    public static final C22681Aph A00 = new C22681Aph();

    public C22681Aph(int i) {
    }

    public static int A00(int i) {
        int mode = View.MeasureSpec.getMode(i);
        int size = View.MeasureSpec.getSize(i);
        if ((mode == Integer.MIN_VALUE || mode == 1073741824) && size < Integer.MAX_VALUE) {
            return size;
        }
        return Integer.MAX_VALUE;
    }

    public static int A01(int i, int i2) {
        int mode = View.MeasureSpec.getMode(i);
        return (mode == Integer.MIN_VALUE || mode == 1073741824) ? View.MeasureSpec.getSize(i) : i2;
    }

    public static final int A02(MigColorScheme migColorScheme, HTZ htz, int i) {
        HTZ htzB0l = htz.B0l(i);
        if (htzB0l == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        String strA0E = htzB0l.A0E();
        if (strA0E != null) {
            return migColorScheme.CsG(AbstractC22879AtB.A01(strA0E));
        }
        throw AnonymousClass001.A0P("Required value was null.");
    }

    public static final int A03(String str) {
        if (str.equals("left")) {
            return 8388627;
        }
        if (str.equals("center")) {
            return 1;
        }
        throw AbstractC10760Rg.A04("can't parse unknown alignment type: ", str);
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public static final int A04(String str) {
        switch (str.hashCode()) {
            case -906336856:
                if (str.equals("search")) {
                    return 3;
                }
                break;
            case 3304:
                if (str.equals("go")) {
                    return 2;
                }
                break;
            case 3089282:
                if (str.equals("done")) {
                    return 6;
                }
                break;
            case 3377907:
                if (str.equals("next")) {
                    return 5;
                }
                break;
            case 3526536:
                if (str.equals("send")) {
                    return 4;
                }
                break;
            case 1544803905:
                if (str.equals("default")) {
                    return 0;
                }
                break;
        }
        throw AbstractC10760Rg.A04("can't parse unknown return key type: ", str);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public static final int A05(String str) {
        String str2;
        switch (str.hashCode()) {
            case -1034364087:
                if (str.equals("number")) {
                    return 2;
                }
                throw AbstractC10760Rg.A04("can't parse unknown input type: ", str);
            case -222547025:
                if (str.equals("text_no_autocorrect")) {
                    return 524433;
                }
                throw AbstractC10760Rg.A04("can't parse unknown input type: ", str);
            case -88662071:
                str2 = "text_autocorrect";
                break;
            case 3556653:
                str2 = "text";
                break;
            case 106642798:
                if (str.equals("phone")) {
                    return 3;
                }
                throw AbstractC10760Rg.A04("can't parse unknown input type: ", str);
            case 1542263633:
                if (str.equals("decimal")) {
                    return 8194;
                }
                throw AbstractC10760Rg.A04("can't parse unknown input type: ", str);
            default:
                throw AbstractC10760Rg.A04("can't parse unknown input type: ", str);
        }
        if (str.equals(str2)) {
            return 1;
        }
        throw AbstractC10760Rg.A04("can't parse unknown input type: ", str);
    }

    public static final SpannableStringBuilder A06(C41681s6 c41681s6, MigColorScheme migColorScheme, C118825ig c118825ig, HTZ htz) {
        int length;
        String strA0E;
        U9Q u9qA01;
        C24750yX.A0G(c118825ig, 0);
        C24750yX.A0G(c41681s6, 1);
        List<HTZ> listAeZ = htz.AeZ(32);
        C24750yX.A0C(listAeZ);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        for (HTZ htz2 : listAeZ) {
            C24750yX.A0F(htz2);
            String string = htz2.getString(36);
            if (string != null && (length = string.length()) != 0) {
                int length2 = spannableStringBuilder.length();
                int i = length2 + length;
                spannableStringBuilder.append((CharSequence) string);
                HTZ htzB0l = htz2.B0l(40);
                if (htzB0l != null) {
                    C2I4 c2i4A04 = AbstractC49822Hj.A04(A0M(htzB0l));
                    Context context = c41681s6.A0C;
                    C24750yX.A0C(context);
                    spannableStringBuilder.setSpan(new TypefaceSpan(c2i4A04.A00(context)), length2, i, 33);
                    spannableStringBuilder.setSpan(new AbsoluteSizeSpan(C0CS.A02(context, AbstractC49822Hj.A03(r7).textSizeSp)), length2, i, 33);
                }
                HTZ htzB0l2 = htz2.B0l(38);
                if (htzB0l2 != null && (strA0E = htzB0l2.A0E()) != null && strA0E.length() != 0 && (u9qA01 = AbstractC22879AtB.A01(strA0E)) != null) {
                    spannableStringBuilder.setSpan(new ForegroundColorSpan(migColorScheme.CsG(u9qA01)), length2, i, 33);
                }
                InterfaceC44543KyP interfaceC44543KyPAnO = htz2.AnO(35);
                if (interfaceC44543KyPAnO != null) {
                    spannableStringBuilder.setSpan(new C22897AtV(0, interfaceC44543KyPAnO, migColorScheme, htz2, c118825ig), length2, i, 33);
                }
                if (htz2.getBoolean(41, false)) {
                    spannableStringBuilder.setSpan(new StrikethroughSpan(), length2, i, 33);
                }
            }
        }
        return spannableStringBuilder;
    }

    /* JADX WARN: Removed duplicated region for block: B:163:0x016d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Pair A07(C36626Hab c36626Hab, HTZ htz, Object obj) {
        String strA0E;
        Object next;
        EnumC25903CJb enumC25903CJb;
        String string;
        C24750yX.A0G(c36626Hab, 0);
        Object obj2 = c36626Hab.A01;
        if (obj2 == null) {
            throw AnonymousClass001.A0O();
        }
        C118825ig c118825ig = (C118825ig) obj2;
        ViewOnAttachStateChangeListenerC54165QxU viewOnAttachStateChangeListenerC54165QxU = (ViewOnAttachStateChangeListenerC54165QxU) AbstractC22353AkE.A0s(htz, c118825ig);
        C24750yX.A0G(c118825ig, 1);
        HTZ htzB0l = htz.B0l(38);
        if (htzB0l == null || (strA0E = htzB0l.A0E()) == null) {
            AbstractC36971HgL.A02("bk.components.VideoV2", "playerIdentifier.mediaId is null");
            strA0E = "-1";
        }
        List<HTZ> listAeZ = htz.AeZ(35);
        ArrayList arrayListA0y = AbstractC22356AkH.A0y(listAeZ);
        for (HTZ htz2 : listAeZ) {
            C24750yX.A0G(htz2, 0);
            Float fValueOf = null;
            if (htz2.A05 == 15820 && (string = htz2.getString(38)) != null) {
                C44899LBa c44899LBa = C44899LBa.A01;
                Uri uriA01 = AbstractC44900LBb.A01(AbstractC93734aB.A0F(string), false);
                if (uriA01 != null) {
                    int i = htz2.getInt(41, 0);
                    int i2 = htz2.getInt(35, 0);
                    if (i != 0 && i2 != 0) {
                        fValueOf = Float.valueOf(i / i2);
                    }
                    String strA0G = htz2.A0G();
                    if (strA0G == null) {
                        strA0G = "regular";
                    }
                    C38284IEt c38284IEt = new C38284IEt();
                    c38284IEt.A00 = uriA01;
                    c38284IEt.A01 = fValueOf;
                    c38284IEt.A02 = strA0G;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    arrayListA0y.add(c38284IEt);
                }
            }
        }
        Iterator it = arrayListA0y.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (C24750yX.areEqual(((C38284IEt) next).A02, "hd")) {
                break;
            }
        }
        C38284IEt c38284IEt2 = (C38284IEt) next;
        if (c38284IEt2 == null) {
            c38284IEt2 = (C38284IEt) AbstractC12100Xa.A0V(arrayListA0y);
        }
        InterfaceC44543KyP interfaceC44543KyPAnO = htz.AnO(43);
        DUS dus = interfaceC44543KyPAnO == null ? null : new DUS(c118825ig, htz, interfaceC44543KyPAnO);
        InterfaceC44543KyP interfaceC44543KyPAnO2 = htz.AnO(44);
        C29972E3n c29972E3n = interfaceC44543KyPAnO2 == null ? null : new C29972E3n(10, interfaceC44543KyPAnO2, c118825ig, htz);
        InterfaceC44543KyP interfaceC44543KyPAnO3 = htz.AnO(45);
        C29972E3n c29972E3n2 = interfaceC44543KyPAnO3 == null ? null : new C29972E3n(9, interfaceC44543KyPAnO3, c118825ig, htz);
        HTZ htzB0l2 = htz.B0l(38);
        String strA0G2 = htzB0l2 != null ? htzB0l2.A0G() : null;
        HTZ htzB0l3 = htz.B0l(38);
        String string2 = htzB0l3 != null ? htzB0l3.getString(38) : null;
        String strA0G3 = htz.A0G();
        boolean z = htz.getBoolean(41, false);
        boolean z2 = htz.getBoolean(40, false);
        String string3 = htz.getString(42);
        if (string3 == null) {
            enumC25903CJb = EnumC25903CJb.A03;
        } else {
            int iHashCode = string3.hashCode();
            if (iHashCode != -1881872635) {
                if (iHashCode != 94852023) {
                    if (iHashCode == 951526612 && string3.equals("contain")) {
                        enumC25903CJb = EnumC25903CJb.A02;
                    }
                } else if (string3.equals("cover")) {
                    enumC25903CJb = EnumC25903CJb.A03;
                }
            } else if (string3.equals("stretch")) {
                enumC25903CJb = EnumC25903CJb.A04;
            }
        }
        String string4 = htz.getString(46);
        return new Pair(AbstractC26565Cfo.A00(viewOnAttachStateChangeListenerC54165QxU, new IF8(string4 != null ? C0C4.A04(string4) : null, dus, enumC25903CJb, c38284IEt2, strA0E, strA0G2, string2, strA0G3, c29972E3n, c29972E3n2, 0, -1, -1, z, z2), C29560Dud.A00, C29561Due.A00, new C22476AmG(6, viewOnAttachStateChangeListenerC54165QxU, c118825ig), htz.A04), obj);
    }

    public static final C27381Ctx A08(C118825ig c118825ig) {
        C27381Ctx c27381Ctx = new C27381Ctx();
        c27381Ctx.A0D = c118825ig;
        Context context = c118825ig.A00;
        C24750yX.A0C(context);
        c27381Ctx.A02 = context;
        Activity activityA00 = D9T.A00(context);
        if (activityA00 == null) {
            throw AnonymousClass001.A0P("Rendering fullscreen without an activity");
        }
        c27381Ctx.A01 = activityA00;
        View viewA0B = AbstractC22355AkG.A0B(activityA00);
        C24750yX.A0K(viewA0B, "null cannot be cast to non-null type android.view.ViewGroup");
        c27381Ctx.A07 = (ViewGroup) viewA0B;
        c27381Ctx.A09 = AbstractC22352AkD.A08(context);
        c27381Ctx.A0B = EnumC56719STc.A05;
        c27381Ctx.A05 = new RectF();
        c27381Ctx.A04 = new RectF();
        c27381Ctx.A0A = new ImageView(context);
        c27381Ctx.A00 = AbstractC22358AkJ.A04(activityA00);
        Window window = activityA00.getWindow();
        c27381Ctx.A0G = (AnonymousClass001.A1N(window.getAttributes().flags & 1024) || AnonymousClass001.A1P(window.getDecorView().getSystemUiVisibility() & 4, 4)) ? false : true;
        c27381Ctx.A0F = AnonymousClass001.A1O(AbstractC22355AkG.A0B(activityA00).getSystemUiVisibility() & 2);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c27381Ctx;
    }

    public static final D3E A09(C118825ig c118825ig, HTZ htz) {
        String strA0E;
        String strA0G = htz.A0G();
        if (strA0G == null || (strA0E = htz.A0E()) == null || !strA0G.equals("GROUP_EFFECTS")) {
            return null;
        }
        D3E d3e = new D3E();
        d3e.A02 = c118825ig;
        d3e.A03 = strA0E;
        d3e.A01 = new C193749Cl(d3e, 0);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return d3e;
    }

    public static C40113J1c A0A(C118825ig c118825ig) {
        Context context = c118825ig.A00;
        C40113J1c c40113J1c = new C40113J1c();
        PopupWindow popupWindow = new PopupWindow(context);
        c40113J1c.A00 = popupWindow;
        popupWindow.setBackgroundDrawable(AbstractC22352AkD.A06(0));
        popupWindow.setContentView(new C36590Ha1(context));
        popupWindow.setInputMethodMode(1);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c40113J1c;
    }

    @NeverInline
    public static final C28538DcS A0B(C118825ig c118825ig, HTZ htz) {
        ComponentTree componentTreeA00 = AbstractC36812Hdg.A00(c118825ig, htz.A04, false);
        C57162hE c57162hEA0Q = AbstractC22352AkD.A0Q();
        C28538DcS c28538DcS = new C28538DcS();
        c28538DcS.A01 = componentTreeA00;
        c28538DcS.A02 = c57162hEA0Q;
        c28538DcS.A03 = "";
        c28538DcS.A00 = 0;
        c28538DcS.A04 = "";
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c28538DcS;
    }

    @NeverInline
    public static final C26094CRn A0C(C118825ig c118825ig, HTZ htz) {
        ComponentTree componentTreeA00 = AbstractC36812Hdg.A00(c118825ig, htz.A04, false);
        C26094CRn c26094CRn = new C26094CRn();
        c26094CRn.A01 = componentTreeA00;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c26094CRn;
    }

    @NeverInline
    public static final C26096CRp A0D() {
        C41722JmS c41722JmS = new C41722JmS(5, 10);
        C26096CRp c26096CRp = new C26096CRp();
        c26096CRp.A00 = c41722JmS;
        c26096CRp.A01 = null;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c26096CRp;
    }

    public static final CX8 A0E(C118825ig c118825ig) {
        CX8 cx8 = new CX8();
        cx8.A02 = c118825ig;
        Context context = c118825ig.A00;
        C24750yX.A0C(context);
        C23059AwH c23059AwH = new C23059AwH(context);
        c23059AwH.A01 = new DFN(c23059AwH, 0);
        c23059AwH.setContentView(new C36590Ha1(context));
        c23059AwH.setInputMethodMode(2);
        c23059AwH.setBackgroundDrawable(AbstractC22352AkD.A06(0));
        c23059AwH.setAnimationStyle(0);
        c23059AwH.setFocusable(true);
        c23059AwH.setOutsideTouchable(true);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        cx8.A00 = c23059AwH;
        cx8.A03 = AnonymousClass016.A00(C0RG.A0C, new C56252Rz4(cx8, 49));
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return cx8;
    }

    public static final C27298CsD A0F(C118825ig c118825ig, HTZ htz) {
        C27298CsD c27298CsD = new C27298CsD();
        c27298CsD.A01 = c118825ig;
        Integer num = C0RG.A0C;
        c27298CsD.A03 = AnonymousClass016.A00(num, new L72(htz, 1));
        c27298CsD.A02 = AnonymousClass016.A00(num, new L72(htz, 0));
        c27298CsD.A04 = AnonymousClass016.A00(num, new L73(22, c27298CsD, htz));
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c27298CsD;
    }

    public static final AvatarRetextureSparkPreviewController A0G(C118825ig c118825ig) {
        FbUserSession fbUserSessionA0A = AbstractC93764aE.A0A(c118825ig.A00(R.id._name_removed__res_0x7f0b026b));
        C54189Qxv c54189Qxv = new C54189Qxv();
        c54189Qxv.A00 = fbUserSessionA0A;
        c54189Qxv.A03 = (C208509vS) C272118f.A01(67305);
        c54189Qxv.A02 = (C52944Pw6) C272118f.A01(82018);
        c54189Qxv.A01 = (D51) C272118f.A01(82077);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        AvatarRetextureSparkPreviewController avatarRetextureSparkPreviewController = new AvatarRetextureSparkPreviewController();
        avatarRetextureSparkPreviewController.A02 = c54189Qxv;
        avatarRetextureSparkPreviewController.A04 = new C42911uX();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return avatarRetextureSparkPreviewController;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:1166:0x03d4  */
    /* JADX WARN: Removed duplicated region for block: B:884:0x00ca  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final EnumC34131dQ A0H(String str) {
        String str2;
        String str3;
        C24750yX.A0G(str, 0);
        switch (str.hashCode()) {
            case -2139908720:
                if (str.equals("family_center")) {
                    return EnumC34131dQ.A3H;
                }
                throw AbstractC10760Rg.A04("No icon found for name: ", str);
            case -2089078544:
                if (str.equals("forward_action")) {
                    return EnumC34131dQ.A3Z;
                }
                throw AbstractC10760Rg.A04("No icon found for name: ", str);
            case -2079216026:
                if (str.equals("arrow_right")) {
                    return EnumC34131dQ.A0i;
                }
                throw AbstractC10760Rg.A04("No icon found for name: ", str);
            case -1973025004:
                if (str.equals("app_instagram")) {
                    return EnumC34131dQ.A0N;
                }
                throw AbstractC10760Rg.A04("No icon found for name: ", str);
            case -1971374445:
                if (str.equals("gen_ai_image")) {
                    return EnumC34131dQ.A3y;
                }
                throw AbstractC10760Rg.A04("No icon found for name: ", str);
            case -1935805821:
                if (str.equals("profile_meta_ai_ring")) {
                    return EnumC34131dQ.A5y;
                }
                throw AbstractC10760Rg.A04("No icon found for name: ", str);
            case -1884266413:
                if (str.equals("stories")) {
                    return EnumC34131dQ.A7H;
                }
                throw AbstractC10760Rg.A04("No icon found for name: ", str);
            case -1870936197:
                if (str.equals(AbstractC44809L6o.A00(556))) {
                    return EnumC34131dQ.A76;
                }
                throw AbstractC10760Rg.A04("No icon found for name: ", str);
            case -1824752398:
                if (str.equals("flash_default")) {
                    return EnumC34131dQ.A3T;
                }
                throw AbstractC10760Rg.A04("No icon found for name: ", str);
            case -1803256333:
                if (str.equals("select_multiple")) {
                    return EnumC34131dQ.A6f;
                }
                throw AbstractC10760Rg.A04("No icon found for name: ", str);
            case -1800778116:
                if (str.equals("group_suspend")) {
                    return EnumC34131dQ.A4B;
                }
                throw AbstractC10760Rg.A04("No icon found for name: ", str);
            case -1787369599:
                if (str.equals("face_happy_outline")) {
                    return EnumC34131dQ.A35;
                }
                throw AbstractC10760Rg.A04("No icon found for name: ", str);
            case -1756340167:
                if (str.equals("friend_man")) {
                    return EnumC34131dQ.A3k;
                }
                throw AbstractC10760Rg.A04("No icon found for name: ", str);
            case -1730050280:
                if (str.equals("arrow_down")) {
                    return EnumC34131dQ.A0g;
                }
                throw AbstractC10760Rg.A04("No icon found for name: ", str);
            case -1729822083:
                if (str.equals("arrow_left")) {
                    return EnumC34131dQ.A0h;
                }
                throw AbstractC10760Rg.A04("No icon found for name: ", str);
            case -1689323191:
                if (str.equals("heart_outline")) {
                    return EnumC34131dQ.A4N;
                }
                throw AbstractC10760Rg.A04("No icon found for name: ", str);
            case -1648893033:
                if (str.equals("shopping_cart")) {
                    return EnumC34131dQ.A6s;
                }
                throw AbstractC10760Rg.A04("No icon found for name: ", str);
            case -1607824149:
                if (str.equals("microphone_cross")) {
                    return EnumC34131dQ.A57;
                }
                throw AbstractC10760Rg.A04("No icon found for name: ", str);
            case -1602169761:
                if (str.equals("wireless_cross")) {
                    return EnumC34131dQ.A7t;
                }
                throw AbstractC10760Rg.A04("No icon found for name: ", str);
            case -1577211727:
                if (str.equals("shopping_bag")) {
                    return EnumC34131dQ.A6r;
                }
                throw AbstractC10760Rg.A04("No icon found for name: ", str);
            case -1568123812:
                if (str.equals("caution_triangle")) {
                    return EnumC34131dQ.A1h;
                }
                throw AbstractC10760Rg.A04("No icon found for name: ", str);
            case -1463005810:
                if (str.equals("truck_shipping")) {
                    return EnumC34131dQ.A7j;
                }
                throw AbstractC10760Rg.A04("No icon found for name: ", str);
            case -1422950650:
                if (str.equals("active")) {
                    return EnumC34131dQ.A04;
                }
                throw AbstractC10760Rg.A04("No icon found for name: ", str);
            case -1400355777:
                if (str.equals("buildings")) {
                    return EnumC34131dQ.A1M;
                }
                throw AbstractC10760Rg.A04("No icon found for name: ", str);
            case -1390297543:
                if (str.equals("bookmark_outline")) {
                    return EnumC34131dQ.A1D;
                }
                throw AbstractC10760Rg.A04("No icon found for name: ", str);
            case -1367751899:
                if (str.equals("camera")) {
                    return EnumC34131dQ.A1c;
                }
                throw AbstractC10760Rg.A04("No icon found for name: ", str);
            case -1324525320:
                if (str.equals("cross_close_button")) {
                    return EnumC34131dQ.A2L;
                }
                throw AbstractC10760Rg.A04("No icon found for name: ", str);
            case -1320338865:
                if (str.equals("chat_pause")) {
                    return EnumC34131dQ.A1l;
                }
                throw AbstractC10760Rg.A04("No icon found for name: ", str);
            case -1295138164:
                if (str.equals("eraser")) {
                    return EnumC34131dQ.A2w;
                }
                throw AbstractC10760Rg.A04("No icon found for name: ", str);
            case -1286551166:
                if (str.equals("message_dots")) {
                    return EnumC34131dQ.A52;
                }
                throw AbstractC10760Rg.A04("No icon found for name: ", str);
            case -1280010607:
                if (str.equals("arrow_up")) {
                    return EnumC34131dQ.A0k;
                }
                throw AbstractC10760Rg.A04("No icon found for name: ", str);
            case -1273535369:
                if (str.equals("status_delivered")) {
                    return EnumC34131dQ.A75;
                }
                throw AbstractC10760Rg.A04("No icon found for name: ", str);
            case -1263194310:
                if (str.equals("open_in")) {
                    return EnumC34131dQ.A5P;
                }
                throw AbstractC10760Rg.A04("No icon found for name: ", str);
            case -1249517705:
                if (str.equals("gen_ai")) {
                    return EnumC34131dQ.A3u;
                }
                throw AbstractC10760Rg.A04("No icon found for name: ", str);
            case -1229219320:
                if (str.equals("message_cross")) {
                    return EnumC34131dQ.A51;
                }
                throw AbstractC10760Rg.A04("No icon found for name: ", str);
            case -1195303778:
                if (str.equals("flash_auto")) {
                    return EnumC34131dQ.A3R;
                }
                throw AbstractC10760Rg.A04("No icon found for name: ", str);
            case -1177318867:
                if (str.equals("account")) {
                    return EnumC34131dQ.A02;
                }
                throw AbstractC10760Rg.A04("No icon found for name: ", str);
            case -1167379531:
                if (str.equals("camera_rotate")) {
                    return EnumC34131dQ.A1e;
                }
                throw AbstractC10760Rg.A04("No icon found for name: ", str);
            case -1141322183:
                if (str.equals("badge_checkmark")) {
                    return EnumC34131dQ.A0x;
                }
                throw AbstractC10760Rg.A04("No icon found for name: ", str);
            case -1139559250:
                if (str.equals("app_instagram_reels")) {
                    return EnumC34131dQ.A0P;
                }
                throw AbstractC10760Rg.A04("No icon found for name: ", str);
            case -1069142846:
                if (str.equals("block_circle")) {
                    return EnumC34131dQ.A16;
                }
                throw AbstractC10760Rg.A04("No icon found for name: ", str);
            case -1068855134:
                if (str.equals(AnonymousClass000.A00(139))) {
                    return EnumC34131dQ.A59;
                }
                throw AbstractC10760Rg.A04("No icon found for name: ", str);
            case -1064101537:
                if (str.equals("camcorder_plus")) {
                    return EnumC34131dQ.A1b;
                }
                throw AbstractC10760Rg.A04("No icon found for name: ", str);
            case -1041767254:
                if (str.equals("focus_mode")) {
                    return EnumC34131dQ.A3U;
                }
                throw AbstractC10760Rg.A04("No icon found for name: ", str);
            case -1028682102:
                if (str.equals("phone_end")) {
                    return EnumC34131dQ.A5Z;
                }
                throw AbstractC10760Rg.A04("No icon found for name: ", str);
            case -991851251:
                if (str.equals("pencil")) {
                    return EnumC34131dQ.A5V;
                }
                throw AbstractC10760Rg.A04("No icon found for name: ", str);
            case -985462686:
                if (str.equals("profile_gen_ai_ring")) {
                    return EnumC34131dQ.A5x;
                }
                throw AbstractC10760Rg.A04("No icon found for name: ", str);
            case -964990823:
                if (str.equals("audio_on_high")) {
                    return EnumC34131dQ.A0q;
                }
                throw AbstractC10760Rg.A04("No icon found for name: ", str);
            case -947686222:
                if (str.equals("shield_check")) {
                    return EnumC34131dQ.A6o;
                }
                throw AbstractC10760Rg.A04("No icon found for name: ", str);
            case -940242166:
                if (str.equals("withdraw")) {
                    return EnumC34131dQ.A7u;
                }
                throw AbstractC10760Rg.A04("No icon found for name: ", str);
            case -934318917:
                if (str.equals("rewind")) {
                    return EnumC34131dQ.A6N;
                }
                throw AbstractC10760Rg.A04("No icon found for name: ", str);
            case -928753233:
                if (str.equals("cross_circle")) {
                    return EnumC34131dQ.A2K;
                }
                throw AbstractC10760Rg.A04("No icon found for name: ", str);
            case -924239266:
                if (str.equals("magnifying_glass")) {
                    return EnumC34131dQ.A4s;
                }
                throw AbstractC10760Rg.A04("No icon found for name: ", str);
            case -903340183:
                if (str.equals("shield")) {
                    return EnumC34131dQ.A6m;
                }
                throw AbstractC10760Rg.A04("No icon found for name: ", str);
            case -899647263:
                if (str.equals("slider")) {
                    return EnumC34131dQ.A6v;
                }
                throw AbstractC10760Rg.A04("No icon found for name: ", str);
            case -891232315:
                if (str.equals("status_sent")) {
                    return EnumC34131dQ.A7A;
                }
                throw AbstractC10760Rg.A04("No icon found for name: ", str);
            case -878512670:
                if (str.equals("fast_forward")) {
                    return EnumC34131dQ.A3J;
                }
                throw AbstractC10760Rg.A04("No icon found for name: ", str);
            case -868304044:
                if (str.equals("toggle")) {
                    return EnumC34131dQ.A7c;
                }
                throw AbstractC10760Rg.A04("No icon found for name: ", str);
            case -865726131:
                if (str.equals("resize_down")) {
                    return EnumC34131dQ.A6L;
                }
                throw AbstractC10760Rg.A04("No icon found for name: ", str);
            case -840442044:
                if (str.equals("unlock")) {
                    return EnumC34131dQ.A7o;
                }
                throw AbstractC10760Rg.A04("No icon found for name: ", str);
            case -821951996:
                if (str.equals("bell_cross")) {
                    return EnumC34131dQ.A15;
                }
                throw AbstractC10760Rg.A04("No icon found for name: ", str);
            case -809688550:
                if (str.equals("pencil_underline")) {
                    return EnumC34131dQ.A5W;
                }
                throw AbstractC10760Rg.A04("No icon found for name: ", str);
            case -798910853:
                if (str.equals("palette")) {
                    return EnumC34131dQ.A5Q;
                }
                throw AbstractC10760Rg.A04("No icon found for name: ", str);
            case -794872265:
                if (str.equals("globe_americas")) {
                    return EnumC34131dQ.A44;
                }
                throw AbstractC10760Rg.A04("No icon found for name: ", str);
            case -781822261:
                if (str.equals("squiggle")) {
                    return EnumC34131dQ.A72;
                }
                throw AbstractC10760Rg.A04("No icon found for name: ", str);
            case -690793361:
                if (str.equals("text_square")) {
                    return EnumC34131dQ.A7W;
                }
                throw AbstractC10760Rg.A04("No icon found for name: ", str);
            case -683805351:
                if (str.equals("admin_assist")) {
                    return EnumC34131dQ.A09;
                }
                throw AbstractC10760Rg.A04("No icon found for name: ", str);
            case -677145915:
                if (str.equals("forward")) {
                    return EnumC34131dQ.A3Y;
                }
                throw AbstractC10760Rg.A04("No icon found for name: ", str);
            case -655921129:
                if (str.equals("scissors")) {
                    return EnumC34131dQ.A6Z;
                }
                throw AbstractC10760Rg.A04("No icon found for name: ", str);
            case -635082182:
                if (str.equals("avatars")) {
                    return AnonymousClass701.A00().migIconName;
                }
                throw AbstractC10760Rg.A04("No icon found for name: ", str);
            case -620628193:
                if (str.equals("chevron_up")) {
                    return EnumC34131dQ.A1w;
                }
                throw AbstractC10760Rg.A04("No icon found for name: ", str);
            case -600094315:
                if (str.equals("friends")) {
                    return EnumC34131dQ.A3d;
                }
                throw AbstractC10760Rg.A04("No icon found for name: ", str);
            case -540894848:
                if (str.equals("house_keyhole")) {
                    return EnumC34131dQ.A4P;
                }
                throw AbstractC10760Rg.A04("No icon found for name: ", str);
            case -435944096:
                if (str.equals("currency_mastercard")) {
                    return EnumC34131dQ.A2O;
                }
                throw AbstractC10760Rg.A04("No icon found for name: ", str);
            case -401509030:
                if (str.equals("camcorder")) {
                    return EnumC34131dQ.A1U;
                }
                throw AbstractC10760Rg.A04("No icon found for name: ", str);
            case -391973373:
                if (str.equals("friend_woman_add")) {
                    return EnumC34131dQ.A3p;
                }
                throw AbstractC10760Rg.A04("No icon found for name: ", str);
            case -363354193:
                if (str.equals("facebook_pay")) {
                    return EnumC34131dQ.A32;
                }
                throw AbstractC10760Rg.A04("No icon found for name: ", str);
            case -340214407:
                if (str.equals("tool_shapes")) {
                    return EnumC34131dQ.A7d;
                }
                throw AbstractC10760Rg.A04("No icon found for name: ", str);
            case -307177112:
                if (str.equals("shield_star")) {
                    return EnumC34131dQ.A6q;
                }
                throw AbstractC10760Rg.A04("No icon found for name: ", str);
            case -289434697:
                if (str.equals("friend_woman_checkmark")) {
                    return EnumC34131dQ.A3q;
                }
                throw AbstractC10760Rg.A04("No icon found for name: ", str);
            case -267931254:
                if (str.equals("photo_sparkles")) {
                    return EnumC34131dQ.A5k;
                }
                throw AbstractC10760Rg.A04("No icon found for name: ", str);
            case -256185264:
                if (str.equals("text_align_right")) {
                    return EnumC34131dQ.A7V;
                }
                throw AbstractC10760Rg.A04("No icon found for name: ", str);
            case -254506219:
                if (str.equals("plus_circle")) {
                    return EnumC34131dQ.A5o;
                }
                throw AbstractC10760Rg.A04("No icon found for name: ", str);
            case -230491182:
                if (str.equals("saturation")) {
                    return EnumC34131dQ.A6V;
                }
                throw AbstractC10760Rg.A04("No icon found for name: ", str);
            case -178324674:
                if (str.equals("calendar")) {
                    return EnumC34131dQ.A1T;
                }
                throw AbstractC10760Rg.A04("No icon found for name: ", str);
            case -115006108:
                if (str.equals(AbstractC36434HSp.A00(98))) {
                    return EnumC34131dQ.A0m;
                }
                throw AbstractC10760Rg.A04("No icon found for name: ", str);
            case -86729347:
                if (str.equals("checkmark_circle_outline")) {
                    return EnumC34131dQ.A1q;
                }
                throw AbstractC10760Rg.A04("No icon found for name: ", str);
            case -66949727:
                if (str.equals("circle_dash")) {
                    return EnumC34131dQ.A1x;
                }
                throw AbstractC10760Rg.A04("No icon found for name: ", str);
            case 97739:
                if (str.equals("box")) {
                    return EnumC34131dQ.A1G;
                }
                throw AbstractC10760Rg.A04("No icon found for name: ", str);
            case 100913:
                if (str.equals("eye")) {
                    return EnumC34131dQ.A30;
                }
                throw AbstractC10760Rg.A04("No icon found for name: ", str);
            case 102340:
                if (str.equals("gif")) {
                    return EnumC34131dQ.A43;
                }
                throw AbstractC10760Rg.A04("No icon found for name: ", str);
            case 110997:
                if (str.equals("pin")) {
                    return EnumC34131dQ.A5l;
                }
                throw AbstractC10760Rg.A04("No icon found for name: ", str);
            case 114252:
                if (str.equals("sun")) {
                    return EnumC34131dQ.A7K;
                }
                throw AbstractC10760Rg.A04("No icon found for name: ", str);
            case 3016252:
                if (str.equals("bank")) {
                    return EnumC34131dQ.A0z;
                }
                throw AbstractC10760Rg.A04("No icon found for name: ", str);
            case 3020035:
                if (str.equals("bell")) {
                    return EnumC34131dQ.A14;
                }
                throw AbstractC10760Rg.A04("No icon found for name: ", str);
            case 3029737:
                if (str.equals("book")) {
                    return EnumC34131dQ.A1A;
                }
                throw AbstractC10760Rg.A04("No icon found for name: ", str);
            case 3035401:
                if (str.equals("bulb")) {
                    return EnumC34131dQ.A1N;
                }
                throw AbstractC10760Rg.A04("No icon found for name: ", str);
            case 3045944:
                if (str.equals("cake")) {
                    return EnumC34131dQ.A1S;
                }
                throw AbstractC10760Rg.A04("No icon found for name: ", str);
            case 3046160:
                if (str.equals("card")) {
                    return EnumC34131dQ.A1g;
                }
                throw AbstractC10760Rg.A04("No icon found for name: ", str);
            case 3143044:
                if (str.equals("film")) {
                    return EnumC34131dQ.A3L;
                }
                throw AbstractC10760Rg.A04("No icon found for name: ", str);
            case 3145580:
                if (str.equals("flag")) {
                    return EnumC34131dQ.A3P;
                }
                throw AbstractC10760Rg.A04("No icon found for name: ", str);
            case 3321751:
                if (str.equals("like")) {
                    return EnumC34131dQ.A4h;
                }
                throw AbstractC10760Rg.A04("No icon found for name: ", str);
            case 3321850:
                if (str.equals("link")) {
                    return EnumC34131dQ.A4j;
                }
                throw AbstractC10760Rg.A04("No icon found for name: ", str);
            case 3327275:
                if (str.equals("lock")) {
                    return EnumC34131dQ.A4n;
                }
                throw AbstractC10760Rg.A04("No icon found for name: ", str);
            case 3357441:
                if (str.equals("moon")) {
                    return EnumC34131dQ.A5B;
                }
                throw AbstractC10760Rg.A04("No icon found for name: ", str);
            case 3357525:
                if (str.equals("more")) {
                    return EnumC34131dQ.A5D;
                }
                throw AbstractC10760Rg.A04("No icon found for name: ", str);
            case 3443508:
                if (str.equals("play")) {
                    return EnumC34131dQ.A5m;
                }
                throw AbstractC10760Rg.A04("No icon found for name: ", str);
            case 3444122:
                if (str.equals("plus")) {
                    return EnumC34131dQ.A5n;
                }
                throw AbstractC10760Rg.A04("No icon found for name: ", str);
            case 3446719:
                if (str.equals("poll")) {
                    return EnumC34131dQ.A5p;
                }
                throw AbstractC10760Rg.A04("No icon found for name: ", str);
            case 3482191:
                if (str.equals("quit")) {
                    return EnumC34131dQ.A6A;
                }
                throw AbstractC10760Rg.A04("No icon found for name: ", str);
            case 3526536:
                if (str.equals("send")) {
                    return EnumC34131dQ.A6g;
                }
                throw AbstractC10760Rg.A04("No icon found for name: ", str);
            case 3540562:
                if (str.equals("star")) {
                    return EnumC34131dQ.A73;
                }
                throw AbstractC10760Rg.A04("No icon found for name: ", str);
            case 3556653:
                if (str.equals("text")) {
                    return EnumC34131dQ.A7S;
                }
                throw AbstractC10760Rg.A04("No icon found for name: ", str);
            case 3594468:
                if (str.equals("undo")) {
                    return EnumC34131dQ.A7m;
                }
                throw AbstractC10760Rg.A04("No icon found for name: ", str);
            case 3642105:
                if (str.equals("wave")) {
                    return EnumC34131dQ.A7s;
                }
                throw AbstractC10760Rg.A04("No icon found for name: ", str);
            case 34350176:
                str2 = "gen-ai-chat";
                if (str.equals(str2)) {
                    return EnumC34131dQ.A3v;
                }
                throw AbstractC10760Rg.A04("No icon found for name: ", str);
            case 69208186:
                if (str.equals("checkmark_circle")) {
                    return EnumC34131dQ.A1p;
                }
                throw AbstractC10760Rg.A04("No icon found for name: ", str);
            case 79344510:
                if (str.equals("multi_panel")) {
                    return EnumC34131dQ.A5F;
                }
                throw AbstractC10760Rg.A04("No icon found for name: ", str);
            case 88901281:
                if (str.equals("friend_woman")) {
                    return EnumC34131dQ.A3o;
                }
                throw AbstractC10760Rg.A04("No icon found for name: ", str);
            case 94755854:
                if (str.equals("clock")) {
                    return EnumC34131dQ.A22;
                }
                throw AbstractC10760Rg.A04("No icon found for name: ", str);
            case 94935104:
                if (str.equals("cross")) {
                    return EnumC34131dQ.A2J;
                }
                throw AbstractC10760Rg.A04("No icon found for name: ", str);
            case 98629247:
                if (str.equals("group")) {
                    return EnumC34131dQ.A47;
                }
                throw AbstractC10760Rg.A04("No icon found for name: ", str);
            case 99151942:
                if (str.equals("heart")) {
                    return EnumC34131dQ.A4M;
                }
                throw AbstractC10760Rg.A04("No icon found for name: ", str);
            case 102846135:
                if (str.equals("leave")) {
                    return EnumC34131dQ.A4e;
                }
                throw AbstractC10760Rg.A04("No icon found for name: ", str);
            case 105650780:
                if (str.equals("offer")) {
                    return EnumC34131dQ.A5O;
                }
                throw AbstractC10760Rg.A04("No icon found for name: ", str);
            case 106440182:
                if (str.equals("pause")) {
                    return EnumC34131dQ.A5U;
                }
                throw AbstractC10760Rg.A04("No icon found for name: ", str);
            case 106642798:
                if (str.equals("phone")) {
                    return EnumC34131dQ.A5X;
                }
                throw AbstractC10760Rg.A04("No icon found for name: ", str);
            case 106642994:
                if (str.equals("photo")) {
                    return EnumC34131dQ.A5e;
                }
                throw AbstractC10760Rg.A04("No icon found for name: ", str);
            case 108401386:
                if (str.equals("reply")) {
                    return EnumC34131dQ.A6J;
                }
                throw AbstractC10760Rg.A04("No icon found for name: ", str);
            case 109400031:
                if (str.equals("share")) {
                    return EnumC34131dQ.A6j;
                }
                throw AbstractC10760Rg.A04("No icon found for name: ", str);
            case 110621496:
                if (str.equals("trash")) {
                    return EnumC34131dQ.A7h;
                }
                throw AbstractC10760Rg.A04("No icon found for name: ", str);
            case 111844307:
                if (str.equals("circle_outline")) {
                    return EnumC34131dQ.A1z;
                }
                throw AbstractC10760Rg.A04("No icon found for name: ", str);
            case 112202875:
                if (str.equals("video")) {
                    return EnumC34131dQ.A7p;
                }
                throw AbstractC10760Rg.A04("No icon found for name: ", str);
            case 112903375:
                if (str.equals("watch")) {
                    return EnumC34131dQ.A7r;
                }
                throw AbstractC10760Rg.A04("No icon found for name: ", str);
            case 188521862:
                if (str.equals("audio_off")) {
                    return EnumC34131dQ.A0o;
                }
                throw AbstractC10760Rg.A04("No icon found for name: ", str);
            case 196117937:
                if (str.equals("info_outline")) {
                    return EnumC34131dQ.A4V;
                }
                throw AbstractC10760Rg.A04("No icon found for name: ", str);
            case 215279777:
                if (str.equals("text_align_center")) {
                    return EnumC34131dQ.A7T;
                }
                throw AbstractC10760Rg.A04("No icon found for name: ", str);
            case 231338879:
                if (str.equals("minus_circle")) {
                    return EnumC34131dQ.A58;
                }
                throw AbstractC10760Rg.A04("No icon found for name: ", str);
            case 269388968:
                if (str.equals("dis_like")) {
                    return EnumC34131dQ.A2i;
                }
                throw AbstractC10760Rg.A04("No icon found for name: ", str);
            case 294004516:
                if (str.equals("app_facebook")) {
                    return EnumC34131dQ.A0J;
                }
                throw AbstractC10760Rg.A04("No icon found for name: ", str);
            case 298520284:
                if (str.equals("paperclip")) {
                    return EnumC34131dQ.A5R;
                }
                throw AbstractC10760Rg.A04("No icon found for name: ", str);
            case 300911179:
                if (str.equals("marketplace")) {
                    return EnumC34131dQ.A4v;
                }
                throw AbstractC10760Rg.A04("No icon found for name: ", str);
            case 321701236:
                if (str.equals(AbstractC36434HSp.A00(26))) {
                    return EnumC34131dQ.A7Q;
                }
                throw AbstractC10760Rg.A04("No icon found for name: ", str);
            case 399321045:
                if (str.equals("checkmark")) {
                    return EnumC34131dQ.A1o;
                }
                throw AbstractC10760Rg.A04("No icon found for name: ", str);
            case 417291168:
                if (str.equals("currency_thai_baht")) {
                    return EnumC34131dQ.A2S;
                }
                throw AbstractC10760Rg.A04("No icon found for name: ", str);
            case 490660229:
                if (str.equals("dots_3_horizontal")) {
                    return EnumC34131dQ.A2l;
                }
                throw AbstractC10760Rg.A04("No icon found for name: ", str);
            case 520641714:
                if (str.equals("eye_cross")) {
                    return EnumC34131dQ.A31;
                }
                throw AbstractC10760Rg.A04("No icon found for name: ", str);
            case 545742675:
                if (str.equals("text_align_left")) {
                    return EnumC34131dQ.A7U;
                }
                throw AbstractC10760Rg.A04("No icon found for name: ", str);
            case 570410817:
                if (str.equals("internet")) {
                    return EnumC34131dQ.A4W;
                }
                throw AbstractC10760Rg.A04("No icon found for name: ", str);
            case 576257062:
                if (str.equals("chevron_down")) {
                    return EnumC34131dQ.A1r;
                }
                throw AbstractC10760Rg.A04("No icon found for name: ", str);
            case 576485259:
                if (str.equals("chevron_left")) {
                    return EnumC34131dQ.A1t;
                }
                throw AbstractC10760Rg.A04("No icon found for name: ", str);
            case 696834840:
                if (str.equals("chevron_right")) {
                    return EnumC34131dQ.A1u;
                }
                throw AbstractC10760Rg.A04("No icon found for name: ", str);
            case 710563760:
                if (str.equals("exclamation_mark_circle")) {
                    return EnumC34131dQ.A2x;
                }
                throw AbstractC10760Rg.A04("No icon found for name: ", str);
            case 785555469:
                if (str.equals("status_sending")) {
                    return EnumC34131dQ.A79;
                }
                throw AbstractC10760Rg.A04("No icon found for name: ", str);
            case 856930933:
                if (str.equals("app_messenger")) {
                    return EnumC34131dQ.A0R;
                }
                throw AbstractC10760Rg.A04("No icon found for name: ", str);
            case 872271238:
                if (str.equals("account_switch")) {
                    return EnumC34131dQ.A03;
                }
                throw AbstractC10760Rg.A04("No icon found for name: ", str);
            case 878602692:
                if (str.equals("comment_left_right")) {
                    return EnumC34131dQ.A28;
                }
                throw AbstractC10760Rg.A04("No icon found for name: ", str);
            case 907974270:
                if (str.equals("face_happy")) {
                    return EnumC34131dQ.A34;
                }
                throw AbstractC10760Rg.A04("No icon found for name: ", str);
            case 940299807:
                if (str.equals("arrows_right_left")) {
                    return EnumC34131dQ.A0e;
                }
                throw AbstractC10760Rg.A04("No icon found for name: ", str);
            case 950398559:
                if (str.equals("comment")) {
                    return EnumC34131dQ.A27;
                }
                throw AbstractC10760Rg.A04("No icon found for name: ", str);
            case 950484242:
                if (str.equals("compass")) {
                    return EnumC34131dQ.A2A;
                }
                throw AbstractC10760Rg.A04("No icon found for name: ", str);
            case 950497682:
                if (str.equals("compose")) {
                    return EnumC34131dQ.A2B;
                }
                throw AbstractC10760Rg.A04("No icon found for name: ", str);
            case 954925063:
                if (str.equals("message")) {
                    return EnumC34131dQ.A50;
                }
                throw AbstractC10760Rg.A04("No icon found for name: ", str);
            case 975912680:
                if (str.equals("audio_on")) {
                    return EnumC34131dQ.A0p;
                }
                throw AbstractC10760Rg.A04("No icon found for name: ", str);
            case 993471989:
                if (str.equals("screen_share_mobile")) {
                    return EnumC34131dQ.A6c;
                }
                throw AbstractC10760Rg.A04("No icon found for name: ", str);
            case 1005614168:
                if (str.equals("currency_usd")) {
                    return EnumC34131dQ.A2T;
                }
                throw AbstractC10760Rg.A04("No icon found for name: ", str);
            case 1042765468:
                if (str.equals("app_spotify")) {
                    return EnumC34131dQ.A0Z;
                }
                throw AbstractC10760Rg.A04("No icon found for name: ", str);
            case 1085444827:
                if (str.equals("refresh")) {
                    return EnumC34131dQ.A6G;
                }
                throw AbstractC10760Rg.A04("No icon found for name: ", str);
            case 1109288879:
                if (str.equals("currency_visa")) {
                    return EnumC34131dQ.A2U;
                }
                throw AbstractC10760Rg.A04("No icon found for name: ", str);
            case 1160102054:
                if (str.equals("adjustments")) {
                    return EnumC34131dQ.A08;
                }
                throw AbstractC10760Rg.A04("No icon found for name: ", str);
            case 1321697056:
                str2 = "gen_ai_chat";
                if (str.equals(str2)) {
                }
                throw AbstractC10760Rg.A04("No icon found for name: ", str);
            case 1352326671:
                if (str.equals("share_android")) {
                    return EnumC34131dQ.A6l;
                }
                throw AbstractC10760Rg.A04("No icon found for name: ", str);
            case 1360758043:
                if (str.equals("camcorder_cross")) {
                    return EnumC34131dQ.A1V;
                }
                throw AbstractC10760Rg.A04("No icon found for name: ", str);
            case 1370921258:
                if (str.equals("microphone")) {
                    return EnumC34131dQ.A55;
                }
                throw AbstractC10760Rg.A04("No icon found for name: ", str);
            case 1388281891:
                if (str.equals("rewind_10")) {
                    return EnumC34131dQ.A6O;
                }
                throw AbstractC10760Rg.A04("No icon found for name: ", str);
            case 1427255842:
                if (str.equals("photo_album")) {
                    return EnumC34131dQ.A5f;
                }
                throw AbstractC10760Rg.A04("No icon found for name: ", str);
            case 1427818632:
                if (str.equals("download")) {
                    return EnumC34131dQ.A2q;
                }
                throw AbstractC10760Rg.A04("No icon found for name: ", str);
            case 1434631203:
                if (str.equals("settings")) {
                    return EnumC34131dQ.A6h;
                }
                throw AbstractC10760Rg.A04("No icon found for name: ", str);
            case 1497395017:
                if (str.equals("question_circle")) {
                    return EnumC34131dQ.A66;
                }
                throw AbstractC10760Rg.A04("No icon found for name: ", str);
            case 1570547026:
                if (str.equals("magic_wand")) {
                    return EnumC34131dQ.A4r;
                }
                throw AbstractC10760Rg.A04("No icon found for name: ", str);
            case 1602041649:
                if (str.equals("flash_cross")) {
                    return EnumC34131dQ.A3S;
                }
                throw AbstractC10760Rg.A04("No icon found for name: ", str);
            case 1619751471:
                if (str.equals("chat_host")) {
                    return EnumC34131dQ.A1k;
                }
                throw AbstractC10760Rg.A04("No icon found for name: ", str);
            case 1626956987:
                if (str.equals("envelope_closed")) {
                    return EnumC34131dQ.A2t;
                }
                throw AbstractC10760Rg.A04("No icon found for name: ", str);
            case 1642806239:
                if (str.equals("novilogo")) {
                    return EnumC34131dQ.A5M;
                }
                throw AbstractC10760Rg.A04("No icon found for name: ", str);
            case 1651731981:
                if (str.equals("stopwatch")) {
                    return EnumC34131dQ.A7F;
                }
                throw AbstractC10760Rg.A04("No icon found for name: ", str);
            case 1731655152:
                if (str.equals("app_whatsapp")) {
                    return EnumC34131dQ.A0c;
                }
                throw AbstractC10760Rg.A04("No icon found for name: ", str);
            case 1734138601:
                str3 = "fastforward";
                if (str.equals(str3)) {
                    return EnumC34131dQ.A3I;
                }
                throw AbstractC10760Rg.A04("No icon found for name: ", str);
            case 1748244927:
                if (str.equals("face_sparkles")) {
                    return EnumC34131dQ.A3A;
                }
                throw AbstractC10760Rg.A04("No icon found for name: ", str);
            case 1762399914:
                if (str.equals("briefcase")) {
                    return EnumC34131dQ.A1I;
                }
                throw AbstractC10760Rg.A04("No icon found for name: ", str);
            case 1856518965:
                str3 = "fastforward_10";
                if (str.equals(str3)) {
                }
                throw AbstractC10760Rg.A04("No icon found for name: ", str);
            case 1859797521:
                if (str.equals("arrows_up_down")) {
                    return EnumC34131dQ.A0f;
                }
                throw AbstractC10760Rg.A04("No icon found for name: ", str);
            case 1901043637:
                if (str.equals("location")) {
                    return EnumC34131dQ.A4m;
                }
                throw AbstractC10760Rg.A04("No icon found for name: ", str);
            case 1925606536:
                if (str.equals("photo_plus_circle")) {
                    return EnumC34131dQ.A5j;
                }
                throw AbstractC10760Rg.A04("No icon found for name: ", str);
            case 1953446263:
                if (str.equals("rotate_image")) {
                    return EnumC34131dQ.A6T;
                }
                throw AbstractC10760Rg.A04("No icon found for name: ", str);
            case 1968882350:
                if (str.equals(AbstractC165597oP.A00(76))) {
                    return EnumC34131dQ.A17;
                }
                throw AbstractC10760Rg.A04("No icon found for name: ", str);
            case 2005378358:
                if (str.equals(AbstractC93724aA.A00(306))) {
                    return EnumC34131dQ.A1B;
                }
                throw AbstractC10760Rg.A04("No icon found for name: ", str);
            case 2006930817:
                if (str.equals("info_circle")) {
                    return EnumC34131dQ.A4U;
                }
                throw AbstractC10760Rg.A04("No icon found for name: ", str);
            case 2016298534:
                if (str.equals("stickers_face")) {
                    return EnumC34131dQ.A7E;
                }
                throw AbstractC10760Rg.A04("No icon found for name: ", str);
            case 2079878987:
                if (str.equals("chat_remove")) {
                    return EnumC34131dQ.A1m;
                }
                throw AbstractC10760Rg.A04("No icon found for name: ", str);
            case 2124250131:
                if (str.equals("star_cross")) {
                    return EnumC34131dQ.A74;
                }
                throw AbstractC10760Rg.A04("No icon found for name: ", str);
            case 2135293735:
                if (str.equals("phone_transcript")) {
                    return EnumC34131dQ.A5d;
                }
                throw AbstractC10760Rg.A04("No icon found for name: ", str);
            case 2144348678:
                if (str.equals("resize_up")) {
                    return EnumC34131dQ.A6M;
                }
                throw AbstractC10760Rg.A04("No icon found for name: ", str);
            case 2147130189:
                if (str.equals("single_panel")) {
                    return EnumC34131dQ.A6t;
                }
                throw AbstractC10760Rg.A04("No icon found for name: ", str);
            default:
                throw AbstractC10760Rg.A04("No icon found for name: ", str);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:87:0x0101 A[PHI: r5
      0x0101: PHI (r5v2 java.lang.String) = (r5v1 java.lang.String), (r5v4 java.lang.String), (r5v4 java.lang.String) binds: [B:82:0x00f2, B:84:0x00f8, B:86:0x00ff] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static C26T A0I(C0X0 c0x0, FbUserSession fbUserSession, C41681s6 c41681s6, MigColorScheme migColorScheme, C118825ig c118825ig, HTZ htz, HTZ htz2) {
        boolean z;
        C1GB c1gb;
        List<HTZ> listAeZ = htz.AeZ(41);
        HTZ htzB0l = htz.B0l(42);
        HTZ htzB0l2 = htz.B0l(38);
        String string = htz.getString(35);
        boolean zEquals = string == null ? true : string.equals("vertical");
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        for (HTZ htz3 : listAeZ) {
            HTZ htzB0l3 = htz3.B0l(38);
            if (htzB0l3 != null) {
                C24072BZt c24072BZtA0Q = A0Q(null, c41681s6, AbstractC22352AkD.A0Q(), migColorScheme, c118825ig, htzB0l3, htz2, true);
                c24072BZtA0Q.A1s(AnonymousClass277.ALL, 6.0f);
                c24072BZtA0Q.A0K();
                arrayListA0t.add(c24072BZtA0Q.A2N());
            }
            HTZ htzB0l4 = htz3.B0l(36);
            if (htzB0l4 != null) {
                C24073BZu c24073BZuA0P = A0P(c41681s6, AbstractC22352AkD.A0Q(), migColorScheme, c118825ig, htzB0l4, htz2, true);
                c24073BZuA0P.A1s(AnonymousClass277.ALL, 6.0f);
                c24073BZuA0P.A0K();
                arrayListA0t.add(c24073BZuA0P.A2N());
            }
            HTZ htzB0l5 = htz3.B0l(41);
            if (htzB0l5 != null) {
                C24057BZe c24057BZeA0S = A0S(c0x0, c41681s6, AbstractC22352AkD.A0Q(), migColorScheme, c118825ig, htzB0l5, htz2, true);
                c24057BZeA0S.A1s(AnonymousClass277.ALL, 6.0f);
                c24057BZeA0S.A0K();
                arrayListA0t.add(c24057BZeA0S.A2N());
            }
            HTZ htzB0l6 = htz3.B0l(40);
            if (htzB0l6 != null) {
                C24056BZd c24056BZdA0R = A0R(c0x0, c41681s6, AbstractC22352AkD.A0Q(), migColorScheme, c118825ig, htzB0l6, htz2, true);
                c24056BZdA0R.A1s(AnonymousClass277.ALL, 6.0f);
                c24056BZdA0R.A0K();
                arrayListA0t.add(c24056BZdA0R.A2N());
            }
            HTZ htzB0l7 = htz3.B0l(35);
            if (htzB0l7 != null) {
                arrayListA0t.add(A0I(c0x0, fbUserSession, c41681s6, migColorScheme, c118825ig, htzB0l7, htz2));
            }
        }
        String strA0G = null;
        String strA0G2 = htzB0l2 != null ? htzB0l2.A0G() : null;
        if (htzB0l == null || (strA0G = htzB0l.A0G()) == null) {
            z = false;
        } else {
            z = true;
            if (TextUtils.isEmpty(strA0G)) {
            }
        }
        BZX bzxA05 = C25455Bwt.A05(c41681s6);
        bzxA05.A2O(fbUserSession);
        bzxA05.A2P(migColorScheme);
        bzxA05.A2S(z);
        bzxA05.A2Q(strA0G);
        bzxA05.A2R(strA0G2);
        AbstractC88894Cm.A04(bzxA05.A02, bzxA05.A03);
        bzxA05.A0D();
        C25455Bwt c25455Bwt = bzxA05.A01;
        if (zEquals) {
            C26u c26uA01 = C26D.A01(c41681s6, null, 0);
            Iterator it = arrayListA0t.iterator();
            while (it.hasNext()) {
                c26uA01.A2P((C1GB) it.next());
            }
            c1gb = c26uA01.A00;
        } else {
            AnonymousClass273 anonymousClass273A0S = AbstractC22353AkE.A0S(c41681s6);
            Iterator it2 = arrayListA0t.iterator();
            while (it2.hasNext()) {
                anonymousClass273A0S.A2P((C1GB) it2.next());
            }
            c1gb = anonymousClass273A0S.A00;
        }
        return AbstractC165607oQ.A0W(AbstractC165607oQ.A0X(AbstractC165607oQ.A0W(c1gb, c41681s6), c25455Bwt), c41681s6).A00;
    }

    public static C49332Fj A0J(InterfaceC60101U7x interfaceC60101U7x, C118825ig c118825ig, HTZ htz, InterfaceC44543KyP interfaceC44543KyP, InterfaceC44543KyP interfaceC44543KyP2) {
        if (interfaceC44543KyP == null && interfaceC44543KyP2 == null) {
            return null;
        }
        return AbstractC165607oQ.A0b(new C59829TyL(2, interfaceC44543KyP2, c118825ig, interfaceC44543KyP, interfaceC60101U7x, htz));
    }

    public static C49332Fj A0K(Object obj, Object obj2, Object obj3, Object obj4) {
        return new C49332Fj(new C59828TyK(7, obj, obj2, obj3, obj4));
    }

    public static final U9Q A0L(HTZ htz, Integer num) {
        int i;
        C24750yX.A0G(num, 1);
        int iIntValue = num.intValue();
        if (iIntValue == 0) {
            i = 36;
        } else if (iIntValue != 3) {
            i = 38;
            if (iIntValue != 1) {
                i = 40;
            }
        } else {
            i = 35;
        }
        HTZ htzB0l = htz.B0l(i);
        if (htzB0l != null) {
            return AbstractC22879AtB.A00(htzB0l);
        }
        throw AnonymousClass001.A0L("normal, pressed, selected and disabled colors are required.");
    }

    public static final C29T A0M(HTZ htz) {
        if (htz.A05 != 13633) {
            throw C18N.A0k();
        }
        String string = htz.getString(35);
        if (string == null) {
            throw AnonymousClass001.A0O();
        }
        if (!"headline_xxlarge_medium".equals(string) && !"headline_bold".equals(string)) {
            if (!"title_xxlarge_bold".equals(string) && !"title_xxlarge_regular".equals(string)) {
                if (!"title_xlarge_bold".equals(string) && !"title_xlarge_medium".equals(string)) {
                    if (!"title_large_bold".equals(string)) {
                        if (!"title_large_medium".equals(string) && !"title_large_semibold".equals(string)) {
                            if (!"title_medium_bold".equals(string)) {
                                if (!"title_medium_medium".equals(string)) {
                                    if (!"title_small_bold".equals(string)) {
                                        if (!"title_small_medium".equals(string) && !"title_small_semibold".equals(string)) {
                                            if (!"subtitle_large_bold".equals(string)) {
                                                if (!"subtitle_large_regular".equals(string)) {
                                                    if (!"subtitle_regular_medium".equals(string)) {
                                                        if (!"body_large_medium".equals(string)) {
                                                            if (!"body_large_regular".equals(string)) {
                                                                if (!"body_medium_medium".equals(string)) {
                                                                    if (!"body_medium_regular".equals(string) && !"body_small_regular".equals(string)) {
                                                                        if (!"body_small_medium_caps".equals(string)) {
                                                                            if (!"caption_small_medium".equals(string)) {
                                                                                if (!"caption_small_regular".equals(string)) {
                                                                                    if (!"caption_xsmall_bold".equals(string) && !"caption_xsmall_regular".equals(string) && !"caption_xxsmall_regular".equals(string)) {
                                                                                        if (!"headline_1".equals(string)) {
                                                                                            if (!"headline_2".equals(string)) {
                                                                                                if (!"headline_3".equals(string)) {
                                                                                                    if (!"title_1_emphasized".equals(string) && !"title_1_medium".equals(string)) {
                                                                                                        if (!"title_1".equals(string)) {
                                                                                                            if (!"label".equals(string)) {
                                                                                                                if (!"title_2".equals(string)) {
                                                                                                                    if (!"body_1_emphasized".equals(string)) {
                                                                                                                        if (!"body_1".equals(string)) {
                                                                                                                            if (!"body_2_emphasized".equals(string) && !"body_2_medium".equals(string)) {
                                                                                                                                if (!"body_2".equals(string)) {
                                                                                                                                    if (!"meta".equals(string)) {
                                                                                                                                        throw AbstractC10760Rg.A04("Unsupported text style: ", string);
                                                                                                                                    }
                                                                                                                                }
                                                                                                                            }
                                                                                                                        }
                                                                                                                    }
                                                                                                                }
                                                                                                            }
                                                                                                        }
                                                                                                    }
                                                                                                }
                                                                                            }
                                                                                        }
                                                                                    }
                                                                                }
                                                                                return C29T.A04;
                                                                            }
                                                                            return C29T.A05;
                                                                        }
                                                                    }
                                                                }
                                                            }
                                                            return C29T.A09;
                                                        }
                                                    }
                                                    return C29T.A0A;
                                                }
                                                return C29T.A02;
                                            }
                                        }
                                        return C29T.A03;
                                    }
                                    return C29T.A0E;
                                }
                            }
                        }
                        return C29T.A0C;
                    }
                    return C29T.A0D;
                }
                return C29T.A08;
            }
            return C29T.A07;
        }
        return C29T.A06;
    }

    public static EnumC94054aj A0N(HTZ htz) {
        return htz.getBoolean(48, false) ? EnumC94054aj.A03 : EnumC94054aj.A02;
    }

    public static final C109605Cd A0O(MigColorScheme migColorScheme, HTZ htz) {
        if (htz.A05 != 15904) {
            throw C18N.A0k();
        }
        HTZ htzB0l = htz.B0l(35);
        if (htzB0l == null || htzB0l.A05 != 13610) {
            return null;
        }
        HTZ htzB0l2 = htz.B0l(44);
        HTZ htzB0l3 = htz.B0l(43);
        U9Q u9qA00 = htzB0l2 != null ? AbstractC22879AtB.A00(htzB0l2) : EnumC45781zm.A0J;
        U9Q u9qA002 = htzB0l3 != null ? AbstractC22879AtB.A00(htzB0l3) : EnumC84673wg.A0B;
        String string = htzB0l.getString(35);
        if (string == null) {
            throw AnonymousClass001.A0O();
        }
        C83K c83kA00 = C83J.A00(A0H(string), u9qA00, u9qA002);
        C109605Cd c109605Cd = new C109605Cd();
        c109605Cd.A01 = migColorScheme;
        c109605Cd.A00 = c83kA00;
        return c109605Cd;
    }

    public static C24073BZu A0P(C41681s6 c41681s6, C57162hE c57162hE, MigColorScheme migColorScheme, C118825ig c118825ig, HTZ htz, HTZ htz2, boolean z) {
        HTZ htzB0l = htz.B0l(43);
        String string = "".toString();
        C24750yX.A0G(string, 1);
        boolean z2 = true;
        if (htzB0l != null) {
            String string2 = htzB0l.getString(42);
            if (string2 == null) {
                string2 = string;
            }
            string = string2;
            String strA0G = htzB0l.A0G();
            iA05 = strA0G != null ? A05(strA0G) : 1;
            String strA0I = htzB0l.A0I();
            iA04 = strA0I != null ? A04(strA0I) : 0;
            z2 = htzB0l.getBoolean(38, true);
            String strA0E = htzB0l.A0E();
            if (strA0E != null) {
                A03(strA0E);
            }
        }
        String strA13 = A13(htz, 41);
        HTZ htzB0l2 = htz.B0l(36);
        C49332Fj c49332FjA0K = null;
        C49332Fj c49332FjA0K2 = null;
        C49332Fj c49332FjA0K3 = null;
        if (htzB0l2 != null) {
            InterfaceC44543KyP interfaceC44543KyPAnO = htzB0l2.AnO(36);
            if (interfaceC44543KyPAnO != null) {
                C24750yX.A0F(c118825ig);
                c49332FjA0K3 = A0K(c118825ig, htzB0l2, interfaceC44543KyPAnO, new DHO(htz2, 1));
            }
            InterfaceC44543KyP interfaceC44543KyPAnO2 = htzB0l2.AnO(40);
            if (interfaceC44543KyPAnO2 != null) {
                C24750yX.A0F(c118825ig);
                c49332FjA0K2 = A0K(c118825ig, htzB0l2, interfaceC44543KyPAnO2, new DHP(c118825ig, htz2, 1));
            }
            InterfaceC44543KyP interfaceC44543KyPA0B = htzB0l2.A0B();
            if (interfaceC44543KyPA0B != null) {
                C24750yX.A0F(c118825ig);
                c49332FjA0K = A0K(c118825ig, htzB0l2, interfaceC44543KyPA0B, new DHP(c118825ig, htz2, 2));
            }
            InterfaceC44543KyP interfaceC44543KyPAnO3 = htzB0l2.AnO(41);
            InterfaceC44543KyP interfaceC44543KyPAnO4 = htzB0l2.AnO(42);
            C24750yX.A0F(c118825ig);
            A0J(new DHP(c118825ig, htz2, 3), c118825ig, htzB0l2, interfaceC44543KyPAnO3, interfaceC44543KyPAnO4);
        }
        HTZ htzB0l3 = htz.B0l(38);
        boolean z3 = !z;
        int i = Integer.MAX_VALUE;
        if (htzB0l3 != null) {
            z3 = htzB0l3.getBoolean(36, z3);
            i = htzB0l3.getInt(38, Integer.MAX_VALUE);
        }
        String strA0E2 = htz.A0E();
        C24073BZu c24073BZuA06 = C24073BZu.A06(AbstractC36939Hfp.A00(c118825ig), c41681s6);
        c24073BZuA06.A1m(c57162hE);
        c24073BZuA06.A2L(strA0E2);
        c24073BZuA06.A2X(migColorScheme);
        c24073BZuA06.A2b(z3);
        c24073BZuA06.A2P(i);
        if (strA13 == null) {
            strA13 = "";
        }
        c24073BZuA06.A2Z(strA13);
        c24073BZuA06.A2Y(string);
        C25502Bxe c25502Bxe = c24073BZuA06.A01;
        c25502Bxe.A0P = z2;
        c25502Bxe.A02 = iA05;
        c25502Bxe.A01 = iA04;
        c24073BZuA06.A2V(c49332FjA0K3);
        c25502Bxe.A0B = c49332FjA0K2;
        c25502Bxe.A08 = c49332FjA0K;
        return c24073BZuA06;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:183:0x016e, code lost:
    
        if (r13.equals("none") == false) goto L174;
     */
    /* JADX WARN: Removed duplicated region for block: B:232:0x025e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static C24072BZt A0Q(TextWatcher textWatcher, C41681s6 c41681s6, C57162hE c57162hE, MigColorScheme migColorScheme, C118825ig c118825ig, HTZ htz, HTZ htz2, boolean z) {
        C49332Fj c49332FjA0K;
        Cs8 cs8;
        String string;
        String str;
        String str2;
        EnumC25925CJx enumC25925CJx = EnumC25925CJx.A04;
        String string2 = htz.getString(44);
        HTZ htzB0l = htz.B0l(43);
        String string3 = "".toString();
        C24750yX.A0G(string3, 1);
        boolean z2 = true;
        int iA03 = 8388627;
        if (htzB0l != null) {
            String string4 = htzB0l.getString(42);
            if (string4 == null) {
                string4 = string3;
            }
            string3 = string4;
            String strA0G = htzB0l.A0G();
            iA05 = strA0G != null ? A05(strA0G) : 1;
            String strA0I = htzB0l.A0I();
            iA04 = strA0I != null ? A04(strA0I) : 0;
            z2 = htzB0l.getBoolean(38, true);
            String strA0E = htzB0l.A0E();
            if (strA0E != null) {
                iA03 = A03(strA0E);
            }
        }
        HTZ htzB0l2 = htz.B0l(41);
        String string5 = null;
        String strA0G2 = null;
        if (htzB0l2 != null) {
            strA0G2 = htzB0l2.A0G();
            htzB0l2.getBoolean(35, false);
        }
        HTZ htzB0l3 = htz.B0l(36);
        C49332Fj c49332FjA0K2 = null;
        C49332Fj c49332FjA0J = null;
        C49332Fj c49332FjA0K3 = null;
        C49332Fj c49332FjA0K4 = null;
        if (htzB0l3 != null) {
            InterfaceC44543KyP interfaceC44543KyPAnO = htzB0l3.AnO(36);
            if (interfaceC44543KyPAnO != null) {
                C24750yX.A0F(c118825ig);
                c49332FjA0K4 = A0K(c118825ig, htzB0l3, interfaceC44543KyPAnO, new DHO(htz2, 1));
            }
            InterfaceC44543KyP interfaceC44543KyPAnO2 = htzB0l3.AnO(40);
            if (interfaceC44543KyPAnO2 != null) {
                C24750yX.A0F(c118825ig);
                c49332FjA0K3 = A0K(c118825ig, htzB0l3, interfaceC44543KyPAnO2, new DHP(c118825ig, htz2, 1));
            }
            InterfaceC44543KyP interfaceC44543KyPA0B = htzB0l3.A0B();
            if (interfaceC44543KyPA0B != null) {
                C24750yX.A0F(c118825ig);
                c49332FjA0K2 = A0K(c118825ig, htzB0l3, interfaceC44543KyPA0B, new DHP(c118825ig, htz2, 2));
            }
            InterfaceC44543KyP interfaceC44543KyPAnO3 = htzB0l3.AnO(41);
            InterfaceC44543KyP interfaceC44543KyPAnO4 = htzB0l3.AnO(42);
            C24750yX.A0F(c118825ig);
            c49332FjA0J = A0J(new DHP(c118825ig, htz2, 3), c118825ig, htzB0l3, interfaceC44543KyPAnO3, interfaceC44543KyPAnO4);
        }
        BRX brx = null;
        String string6 = null;
        HTZ htzB0l4 = htz.B0l(40);
        HTZ htzB0l5 = htz.B0l(46);
        if (htzB0l4 != null && !z) {
            string6 = htzB0l4.getString(36);
        }
        if (htzB0l5 != null) {
            str2 = "";
            String string7 = htzB0l5.getString(36);
            if (string7 == null) {
                string7 = str2;
            }
            boolean z3 = htzB0l5.getBoolean(35, true);
            if (string7.length() != 0) {
                brx = new BRX(z ? "" : string7, z3);
            }
        }
        HTZ htzB0l6 = htz.B0l(45);
        if (htzB0l6 != null) {
            String string8 = htzB0l6.getString(41);
            cs8 = null;
            HTZ htzB0l7 = htzB0l6.B0l(36);
            HTZ htzB0l8 = htzB0l6.B0l(35);
            if (htzB0l7 != null) {
                EnumC34131dQ enumC34131dQA0H = A0H(AbstractC22357AkI.A11(htzB0l7, "", 35));
                C24750yX.A0G(enumC34131dQA0H, 0);
                U9Q u9qA01 = EnumC45781zm.A0J;
                if (htzB0l8 != null) {
                    u9qA01 = AbstractC22879AtB.A01(htzB0l8.getString(35));
                    C24750yX.A0G(u9qA01, 0);
                }
                cs8 = new Cs8(enumC34131dQA0H, u9qA01, null, true);
            }
            if (string8 != null) {
                switch (string8.hashCode()) {
                    case -1538435975:
                        if (string8.equals("password toggle")) {
                            enumC25925CJx = EnumC25925CJx.A05;
                            break;
                        }
                        throw AbstractC10760Rg.A04("can't parse unknown alignment type: ", string8);
                    case -1349088399:
                        if (string8.equals("custom")) {
                            enumC25925CJx = EnumC25925CJx.A03;
                            break;
                        }
                        throw AbstractC10760Rg.A04("can't parse unknown alignment type: ", string8);
                    case -790993120:
                        if (string8.equals("clear text")) {
                            enumC25925CJx = EnumC25925CJx.A02;
                            break;
                        }
                        throw AbstractC10760Rg.A04("can't parse unknown alignment type: ", string8);
                    case 3387192:
                        break;
                    default:
                        throw AbstractC10760Rg.A04("can't parse unknown alignment type: ", string8);
                }
            }
            InterfaceC44543KyP interfaceC44543KyPA0C = htzB0l6.A0C();
            c49332FjA0K = interfaceC44543KyPA0C != null ? A0K(c118825ig, htz2, interfaceC44543KyPA0C, new DHP(c118825ig, htz2, 0)) : null;
        } else {
            c49332FjA0K = null;
            cs8 = null;
        }
        if (htzB0l != null) {
            string = htzB0l.getString(45);
            string5 = htzB0l.getString(48);
        } else {
            string = null;
        }
        String str3 = "";
        if (string5 != null) {
            switch (string5.hashCode()) {
                case -2053263135:
                    if (string5.equals("postal_code")) {
                        str3 = "postalCode";
                        break;
                    }
                    break;
                case -1163041205:
                    str = "address_country";
                    if (string5.equals(str)) {
                        str3 = "addressCountry";
                        break;
                    }
                    break;
                case 352933201:
                    if (string5.equals("address_line_1")) {
                        str3 = "streetAddress";
                        break;
                    }
                    break;
                case 352933202:
                    if (string5.equals("address_line_2")) {
                        str3 = "extendedAddress";
                        break;
                    }
                    break;
                case 825726206:
                    if (string5.equals("administrative_area")) {
                        str3 = "addressRegion";
                        break;
                    }
                    break;
                case 957831062:
                    str = "country";
                    if (string5.equals(str)) {
                    }
                    break;
                case 1900805475:
                    if (string5.equals("locality")) {
                        str3 = "addressLocality";
                        break;
                    }
                    break;
            }
        }
        String[] strArr = str3.isEmpty() ? new String[0] : new String[]{str3};
        int i = strArr.length == 0 ? 2 : 1;
        C24072BZt c24072BZtA05 = C25503Bxf.A05(c41681s6);
        c24072BZtA05.A1m(c57162hE);
        c24072BZtA05.A2L(string2);
        c24072BZtA05.A2S(migColorScheme);
        if (strA0G2 == null) {
            strA0G2 = "";
        }
        c24072BZtA05.A2T(strA0G2);
        C25503Bxf c25503Bxf = c24072BZtA05.A01;
        c25503Bxf.A0M = string3;
        c25503Bxf.A0S = z2;
        c25503Bxf.A04 = iA05;
        c25503Bxf.A02 = iA04;
        c25503Bxf.A00 = iA03;
        c25503Bxf.A0L = string6;
        c25503Bxf.A0J = brx;
        c25503Bxf.A0I = enumC25925CJx;
        c25503Bxf.A0O = string;
        c25503Bxf.A0H = cs8;
        c24072BZtA05.A2R(c49332FjA0K4);
        c25503Bxf.A0A = c49332FjA0K3;
        c25503Bxf.A07 = c49332FjA0K2;
        c25503Bxf.A09 = c49332FjA0J;
        c25503Bxf.A06 = c49332FjA0K;
        if (textWatcher != null) {
            List listA0t = c25503Bxf.A0Q;
            if (listA0t == Collections.EMPTY_LIST) {
                listA0t = AnonymousClass001.A0t();
                c25503Bxf.A0Q = listA0t;
            }
            listA0t.add(textWatcher);
        }
        C25503Bxf c25503Bxf2 = c24072BZtA05.A01;
        c25503Bxf2.A03 = i;
        c25503Bxf2.A0V = strArr;
        return c24072BZtA05;
    }

    public static C24056BZd A0R(C0X0 c0x0, C41681s6 c41681s6, C57162hE c57162hE, MigColorScheme migColorScheme, C118825ig c118825ig, HTZ htz, HTZ htz2, boolean z) {
        InterfaceC44543KyP interfaceC44543KyPA0B;
        String str;
        String string = htz.getString(46);
        Preconditions.checkNotNull(string);
        HTZ htzB0l = htz.B0l(38);
        Date date = C25489BxR.A0J;
        boolean z2 = false;
        Date date2 = null;
        if (htzB0l != null) {
            Date dateA15 = A15(htzB0l.A08());
            if (dateA15 != null) {
                date = dateA15;
                z2 = true;
            }
            Date dateA152 = A15(htzB0l.B0l(38));
            date = dateA152 != null ? dateA152 : null;
            Date dateA153 = A15(htzB0l.B0l(36));
            if (dateA153 != null) {
                date2 = dateA153;
            }
        }
        HTZ htzB0l2 = htz.B0l(45);
        int iA03 = 8388627;
        if (htzB0l2 != null) {
            htzB0l2.getString(42);
            String strA0G = htzB0l2.A0G();
            if (strA0G != null) {
                A05(strA0G);
            }
            String strA0I = htzB0l2.A0I();
            if (strA0I != null) {
                A04(strA0I);
            }
            htzB0l2.getBoolean(38, false);
            String strA0E = htzB0l2.A0E();
            if (strA0E != null) {
                iA03 = A03(strA0E);
            }
        }
        String strA13 = A13(htz, 43);
        BRX brx = null;
        String string2 = null;
        HTZ htzB0l3 = htz.B0l(41);
        HTZ htzB0l4 = htz.B0l(40);
        if (htzB0l3 != null && !z) {
            string2 = htzB0l3.getString(36);
        }
        if (htzB0l4 != null) {
            str = "";
            String string3 = htzB0l4.getString(36);
            if (string3 == null) {
                string3 = str;
            }
            boolean z3 = htzB0l4.getBoolean(35, true);
            if (string3.length() != 0) {
                brx = new BRX(z ? "" : string3, z3);
            }
        }
        HTZ htzB0l5 = htz.B0l(36);
        C49332Fj c49332FjA0K = null;
        if (htzB0l5 != null && (interfaceC44543KyPA0B = htzB0l5.A0B()) != null) {
            C24750yX.A0F(c118825ig);
            c49332FjA0K = A0K(c118825ig, htzB0l5, interfaceC44543KyPA0B, new DHO(htz2, 2));
        }
        String string4 = htz.getString(44);
        FbUserSession fbUserSessionA0N = AbstractC22358AkJ.A0N(c41681s6.A0C);
        C24056BZd c24056BZdA05 = C25489BxR.A05(c41681s6);
        c24056BZdA05.A2Q(fbUserSessionA0N);
        c24056BZdA05.A1m(c57162hE);
        c24056BZdA05.A2L(string4);
        c24056BZdA05.A2T(string);
        c24056BZdA05.A2R(migColorScheme);
        c24056BZdA05.A2P(c0x0);
        C25489BxR c25489BxR = c24056BZdA05.A01;
        c25489BxR.A0H = z2;
        c25489BxR.A0C = date;
        c25489BxR.A0E = date;
        c25489BxR.A0D = date2;
        if (strA13 == null) {
            strA13 = "";
        }
        c24056BZdA05.A2S(strA13);
        c25489BxR.A00 = iA03;
        c25489BxR.A08 = string2;
        c25489BxR.A06 = brx;
        c25489BxR.A04 = c49332FjA0K;
        return c24056BZdA05;
    }

    public static C24057BZe A0S(C0X0 c0x0, C41681s6 c41681s6, C57162hE c57162hE, MigColorScheme migColorScheme, C118825ig c118825ig, HTZ htz, HTZ htz2, boolean z) {
        String str;
        String string = htz.getString(45);
        Preconditions.checkNotNull(string);
        HTZ htzB0l = htz.B0l(43);
        String string2 = "".toString();
        C24750yX.A0G(string2, 1);
        boolean z2 = true;
        int iA03 = 8388627;
        if (htzB0l != null) {
            String string3 = htzB0l.getString(42);
            if (string3 == null) {
                string3 = string2;
            }
            string2 = string3;
            String strA0G = htzB0l.A0G();
            if (strA0G != null) {
                A05(strA0G);
            }
            String strA0I = htzB0l.A0I();
            iA04 = strA0I != null ? A04(strA0I) : -1;
            z2 = htzB0l.getBoolean(38, true);
            String strA0E = htzB0l.A0E();
            if (strA0E != null) {
                iA03 = A03(strA0E);
            }
        }
        HTZ htzB0l2 = htz.B0l(44);
        String strA0H = null;
        List listAwH = null;
        if (htzB0l2 != null) {
            strA0H = htzB0l2.A0H();
            listAwH = htzB0l2.AwH(36);
            C24750yX.A0K(listAwH, AbstractC44809L6o.A00(3));
        }
        HTZ htzB0l3 = htz.B0l(36);
        C49332Fj c49332FjA0J = null;
        C49332Fj c49332FjA0K = null;
        if (htzB0l3 != null) {
            InterfaceC44543KyP interfaceC44543KyPAnO = htzB0l3.AnO(36);
            if (interfaceC44543KyPAnO != null) {
                C24750yX.A0F(c118825ig);
                c49332FjA0K = A0K(c118825ig, htzB0l3, interfaceC44543KyPAnO, new DHO(htz2, 3));
            }
            InterfaceC44543KyP interfaceC44543KyPA0C = htzB0l3.A0C();
            InterfaceC44543KyP interfaceC44543KyPAnO2 = htzB0l3.AnO(40);
            C24750yX.A0F(c118825ig);
            c49332FjA0J = A0J(new DHP(c118825ig, htz2, 4), c118825ig, htzB0l3, interfaceC44543KyPA0C, interfaceC44543KyPAnO2);
        }
        String strA13 = A13(htz, 42);
        BRX brx = null;
        String string4 = null;
        HTZ htzB0l4 = htz.B0l(41);
        HTZ htzB0l5 = htz.B0l(40);
        if (htzB0l4 != null && !z) {
            string4 = htzB0l4.getString(36);
        }
        if (htzB0l5 != null) {
            str = "";
            String string5 = htzB0l5.getString(36);
            if (string5 == null) {
                string5 = str;
            }
            boolean z3 = htzB0l5.getBoolean(35, true);
            if (string5.length() != 0) {
                brx = new BRX(z ? "" : string5, z3);
            }
        }
        String strA0E2 = htz.A0E();
        FbUserSession fbUserSessionA0N = AbstractC22358AkJ.A0N(c118825ig.A00);
        C24057BZe c24057BZeA05 = C25490BxS.A05(c41681s6);
        c24057BZeA05.A2Q(fbUserSessionA0N);
        c24057BZeA05.A1m(c57162hE);
        c24057BZeA05.A2L(strA0E2);
        c24057BZeA05.A2R(migColorScheme);
        c24057BZeA05.A2T(string);
        c24057BZeA05.A2P(c0x0);
        C25490BxS c25490BxS = c24057BZeA05.A01;
        c25490BxS.A0D = string2;
        c25490BxS.A0G = strA0H;
        ImmutableList immutableListA02 = C1C4.A02(ImmutableList.builder(), listAwH);
        C25490BxS c25490BxS2 = c24057BZeA05.A01;
        c25490BxS2.A0B = immutableListA02;
        if (strA13 == null) {
            strA13 = "";
        }
        c24057BZeA05.A2S(strA13);
        c25490BxS2.A0L = z2;
        c25490BxS2.A01 = iA04;
        c25490BxS2.A00 = iA03;
        c25490BxS2.A0C = string4;
        c25490BxS2.A09 = brx;
        c25490BxS2.A0H = "phone-testing-id";
        c25490BxS2.A0F = "country-testing-id";
        c25490BxS2.A05 = c49332FjA0K;
        c25490BxS2.A04 = c49332FjA0J;
        return c24057BZeA05;
    }

    public static MigColorScheme A0T(C118825ig c118825ig) {
        return ((C22839AsX) AbstractC272018e.A05(82017)).A00(c118825ig);
    }

    public static DFJ A0U(C118825ig c118825ig, HTZ htz) {
        InterfaceC44543KyP interfaceC44543KyPAnO = htz.AnO(41);
        if (interfaceC44543KyPAnO == null) {
            return null;
        }
        return DFJ.A01(c118825ig, htz, interfaceC44543KyPAnO, 1);
    }

    public static InterfaceC44614KzY A0V(Context context, Typeface typeface, C49632Go c49632Go, C36662HbB c36662HbB, C118825ig c118825ig, HTZ htz, HTZ htz2, Object obj, float f, int i, int i2, int i3) {
        Integer numValueOf = null;
        String strA00 = JGC.A00(htz2);
        DisplayMetrics displayMetricsA08 = C18O.A08(context);
        HTZ htzB0l = htz.B0l(48);
        if (htzB0l != null) {
            numValueOf = Integer.valueOf(AbstractC36660Hb9.A00(c118825ig, htzB0l, 0));
        } else {
            String string = htz.getString(43);
            if (string != null) {
                try {
                    numValueOf = Integer.valueOf(AbstractC22737Aql.A04(string));
                } catch (C39712Ith e) {
                    throw AnonymousClass001.A0U(e);
                }
            }
        }
        boolean z = htz.getBoolean(50, false);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        int length = spannableStringBuilder.length();
        spannableStringBuilder.append((CharSequence) strA00);
        int length2 = spannableStringBuilder.length();
        if (numValueOf != null) {
            spannableStringBuilder.setSpan(new ForegroundColorSpan(numValueOf.intValue()), length, length2, 0);
        }
        if (f > -1.0f) {
            spannableStringBuilder.setSpan(new AbsoluteSizeSpan((int) TypedValue.applyDimension(i3, f, displayMetricsA08)), length, length2, 0);
        }
        if (typeface != null) {
            spannableStringBuilder.setSpan(new TypefaceSpan(typeface), length, length2, 0);
        }
        if (z) {
            spannableStringBuilder.setSpan(new StrikethroughSpan(), length, length2, 0);
        }
        C22749Aqz c22749AqzA03 = AbstractC36661HbA.A03(c49632Go, (C36588HZz) obj, c36662HbB, spannableStringBuilder, i2, i);
        C24750yX.A0F(c22749AqzA03);
        return c22749AqzA03;
    }

    public static InterfaceC44614KzY A0W(Context context, GradientDrawable gradientDrawable, C41681s6 c41681s6, ComponentTree componentTree, MigColorScheme migColorScheme, C49632Go c49632Go, AbstractC89014Dc abstractC89014Dc, HTZ htz, HTZ htz2, int i, int i2) {
        Drawable drawableA0F = gradientDrawable;
        float fAp7 = htz2.Ap7(38, 0.0f);
        int iA00 = C0CS.A00(context, htz2.Ap7(40, fAp7));
        int iA002 = C0CS.A00(context, htz2.Ap7(41, fAp7));
        int iA003 = C0CS.A00(context, htz2.Ap7(35, fAp7));
        float f = iA00;
        float f2 = iA002;
        float fA00 = C0CS.A00(context, htz2.Ap7(36, fAp7));
        float f3 = iA003;
        gradientDrawable.setCornerRadii(new float[]{f, f, f2, f2, fA00, fA00, f3, f3});
        if (htz.B0l(38) != null) {
            GradientDrawable gradientDrawable2 = new GradientDrawable();
            gradientDrawable2.setColor(A02(migColorScheme, htz, 38));
            drawableA0F = AbstractC22358AkJ.A0F(gradientDrawable2, gradientDrawable);
        }
        AnonymousClass273 anonymousClass273A0S = AbstractC22353AkE.A0S(c41681s6);
        anonymousClass273A0S.A1Q(drawableA0F);
        anonymousClass273A0S.A19(View.MeasureSpec.getSize(i));
        anonymousClass273A0S.A1J(View.MeasureSpec.getSize(i2));
        C22749Aqz c22749AqzA02 = AbstractC36812Hdg.A02(anonymousClass273A0S.A00, componentTree, c49632Go, abstractC89014Dc, i2, i);
        C24750yX.A0F(c22749AqzA02);
        return c22749AqzA02;
    }

    public static InterfaceC44614KzY A0X(Context context, C22980Aur c22980Aur, C49632Go c49632Go, AbstractC89014Dc abstractC89014Dc, HTZ htz, int i, int i2) {
        LongSparseArray longSparseArray;
        int iA00;
        C36667HbG c36667HbGA02;
        C36819Hdn c36819Hdn;
        C36667HbG c36667HbGA022;
        C36819Hdn c36819Hdn2;
        C22981Aus c22981AusA05 = c22980Aur.A05(context, htz);
        int i3 = c22981AusA05.A01;
        int i4 = c22981AusA05.A02;
        int i5 = c22981AusA05.A00;
        int i6 = c22981AusA05.A03;
        Rect rect = c22981AusA05.A04;
        Object objA01 = HTZ.A01(c22981AusA05.A05, 35);
        Number number = objA01 instanceof Number ? (Number) objA01 : null;
        Integer num = c22981AusA05.A06;
        List listA0J = htz.A0J();
        C24750yX.A0C(listA0J);
        ArrayList arrayListA06 = c22980Aur.A06(listA0J, i4);
        int size = arrayListA06.size();
        ArrayList arrayListA0u = AnonymousClass001.A0u(size);
        ArrayList arrayListA0r = C18O.A0r(htz.A0J());
        int i7 = htz.A04;
        int size2 = htz.A0J().size();
        C49592Gk c49592Gk = (C49592Gk) c49632Go.A06.getValue();
        Map map = c49592Gk.A00;
        Long lA0l = C18N.A0l(i7);
        Object obj = map.get(lA0l);
        if (!(obj instanceof LongSparseArray) || (longSparseArray = (LongSparseArray) obj) == null) {
            longSparseArray = new LongSparseArray(size2);
            c49592Gk.A01(lA0l, longSparseArray);
        }
        LongSparseArray longSparseArray2 = (LongSparseArray) c49592Gk.A00(lA0l);
        int size3 = (View.MeasureSpec.getSize(i) - rect.left) - rect.right;
        int size4 = (View.MeasureSpec.getSize(i2) - rect.top) - rect.bottom;
        if (i3 != 1) {
            size3 = size4;
        }
        int[] iArrA04 = C22980Aur.A04(size3, i4);
        ArrayList arrayListA0u2 = AnonymousClass001.A0u(size);
        ArrayList arrayListA0u3 = AnonymousClass001.A0u(size);
        ArrayList arrayListA0u4 = AnonymousClass001.A0u(size);
        int size5 = arrayListA06.size();
        int iMax = 0;
        for (int i8 = 0; i8 < size5; i8++) {
            List list = (List) arrayListA06.get(i8);
            ArrayList arrayListA0t = AnonymousClass001.A0t();
            ArrayList arrayListA01 = C22980Aur.A01(list, i3, i5, i6, size, i4, i8, AbstractC36983HgX.A00(context));
            int size6 = list.size();
            int iMax2 = 0;
            for (int i9 = 0; i9 < size6; i9++) {
                HTZ htz2 = (HTZ) list.get(i9);
                boolean zA03 = C22980Aur.A03(htz2);
                C03R c03rA02 = C22980Aur.A02((Rect) arrayListA01.get(i9), number != null ? Float.valueOf(number.floatValue()) : null, iArrA04, i3, i9, zA03 ? i4 : C22980Aur.A00(htz2), zA03);
                int iA04 = AbstractC22357AkI.A04(c03rA02);
                int iA042 = AbstractC22356AkH.A04(c03rA02);
                C24750yX.A0G(htz2, 2);
                C41973Jsq c41973Jsq = (C41973Jsq) HYU.A00.A01();
                long j = htz2.A04;
                C36819Hdn c36819Hdn3 = (C36819Hdn) longSparseArray.get(j);
                if (c41973Jsq == null) {
                    C36667HbG c36667HbGA023 = null;
                    if (c36819Hdn3 != null || (longSparseArray2 != null && (c36819Hdn3 = (C36819Hdn) longSparseArray2.get(j)) != null)) {
                        c36667HbGA023 = c36819Hdn3.A02();
                    }
                    C49502Gb c49502Gb = C49502Gb.$redex_init_class;
                    long jA00 = AbstractC49552Gg.A00(iA04, iA042);
                    c36819Hdn2 = new C36819Hdn(c36667HbGA023, new CallableC22878AtA(c49632Go, c36667HbGA023, htz2, jA00), jA00);
                } else {
                    if ((c36819Hdn3 == null && (longSparseArray2 == null || (c36819Hdn3 = (C36819Hdn) longSparseArray2.get(j)) == null)) || (c36667HbGA022 = c36819Hdn3.A02()) == null) {
                        c36667HbGA022 = null;
                    }
                    C49502Gb c49502Gb2 = C49502Gb.$redex_init_class;
                    long jA002 = AbstractC49552Gg.A00(iA04, iA042);
                    Object obj2 = c49632Go.A05;
                    if (obj2 == null) {
                        throw AnonymousClass001.A0O();
                    }
                    c36819Hdn2 = new C36819Hdn(c36667HbGA022, new CallableC28914Dip(c36667HbGA022, (C118825ig) obj2, htz2, c41973Jsq, jA002), jA002);
                }
                longSparseArray.put(htz2.A04, c36819Hdn2);
                C2IB c2ib = ((C36667HbG) c36819Hdn2.A00()).A01;
                int iA002 = i3 == 1 ? c2ib.A00() : c2ib.A01();
                iMax = Math.max(iMax, iA002);
                iMax2 = Math.max(iMax2, iA002);
                arrayListA0t.add(new C22984Auv(iA04, iA042));
            }
            arrayListA0u3.add(arrayListA01);
            AnonymousClass001.A1J(arrayListA0u4, iMax2);
            arrayListA0u2.add(arrayListA0t);
        }
        int size7 = arrayListA06.size();
        for (int i10 = 0; i10 < size7; i10++) {
            List list2 = (List) arrayListA06.get(i10);
            ArrayList arrayListA0t2 = AnonymousClass001.A0t();
            Object obj3 = arrayListA0u2.get(i10);
            C24750yX.A0C(obj3);
            List list3 = (List) obj3;
            int size8 = list2.size();
            for (int i11 = 0; i11 < size8; i11++) {
                HTZ htz3 = (HTZ) list2.get(i11);
                C22984Auv c22984Auv = (C22984Auv) list3.get(i11);
                if (num == C0RG.A01) {
                    int i12 = AbstractC44311x6.A00;
                    iA00 = AbstractC22355AkG.A00(iMax);
                } else {
                    Object obj4 = arrayListA0u4.get(i10);
                    C24750yX.A0C(obj4);
                    int iA01 = AnonymousClass001.A01(obj4);
                    int i13 = AbstractC44311x6.A00;
                    iA00 = AbstractC22355AkG.A00(iA01);
                }
                int i14 = iA00;
                if (i3 == 0) {
                    i14 = c22984Auv.A00;
                } else {
                    iA00 = c22984Auv.A01;
                }
                C24750yX.A0G(htz3, 2);
                C41973Jsq c41973Jsq2 = (C41973Jsq) HYU.A00.A01();
                long j2 = htz3.A04;
                C36819Hdn c36819Hdn4 = (C36819Hdn) longSparseArray.get(j2);
                if (c41973Jsq2 == null) {
                    C36667HbG c36667HbGA024 = null;
                    if (c36819Hdn4 != null || (longSparseArray2 != null && (c36819Hdn4 = (C36819Hdn) longSparseArray2.get(j2)) != null)) {
                        c36667HbGA024 = c36819Hdn4.A02();
                    }
                    C49502Gb c49502Gb3 = C49502Gb.$redex_init_class;
                    long jA003 = AbstractC49552Gg.A00(iA00, i14);
                    c36819Hdn = new C36819Hdn(c36667HbGA024, new CallableC22878AtA(c49632Go, c36667HbGA024, htz3, jA003), jA003);
                } else {
                    if ((c36819Hdn4 == null && (longSparseArray2 == null || (c36819Hdn4 = (C36819Hdn) longSparseArray2.get(j2)) == null)) || (c36667HbGA02 = c36819Hdn4.A02()) == null) {
                        c36667HbGA02 = null;
                    }
                    C49502Gb c49502Gb4 = C49502Gb.$redex_init_class;
                    long jA004 = AbstractC49552Gg.A00(iA00, i14);
                    Object obj5 = c49632Go.A05;
                    if (obj5 == null) {
                        throw AnonymousClass001.A0O();
                    }
                    c36819Hdn = new C36819Hdn(c36667HbGA02, new CallableC28914Dip(c36667HbGA02, (C118825ig) obj5, htz3, c41973Jsq2, jA004), jA004);
                }
                longSparseArray.put(htz3.A04, c36819Hdn);
                C36825Hdu c36825Hdu = new C36825Hdu(c36819Hdn, htz3);
                arrayListA0t2.add(new C22983Auu((Rect) AbstractC22352AkD.A0o(arrayListA0u3.get(i10), i11), c36825Hdu));
                arrayListA0r.add(c36825Hdu);
            }
            arrayListA0u.add(arrayListA0t2);
        }
        C118825ig c118825ig = (C118825ig) c49632Go.A05;
        if (c118825ig != null) {
            ((C22873At5) AbstractC22353AkE.A0s(htz, c118825ig)).A0A = AnonymousClass177.A1T(arrayListA0u3);
        }
        C03R c03rA07 = c22980Aur.A07(rect, arrayListA0u, i, i2, i3);
        int iA043 = AbstractC22357AkI.A04(c03rA07);
        int iA044 = AbstractC22356AkH.A04(c03rA07);
        List listA0J2 = htz.A0J();
        C24750yX.A0C(listA0J2);
        ArrayList arrayListA1R = AnonymousClass177.A1R(listA0J2);
        Iterator it = listA0J2.iterator();
        while (it.hasNext()) {
            HTZ htzA0s = AbstractC22358AkJ.A0s(it);
            AnonymousClass001.A1J(arrayListA1R, C22980Aur.A03(htzA0s) ? i4 : C22980Aur.A00(htzA0s));
        }
        return new C22749Aqz(abstractC89014Dc, new C22979Auq(arrayListA0r, arrayListA1R, iA043, iA044), iA043, iA044);
    }

    public static InterfaceC44614KzY A0Y(Context context, InterfaceC162197iL interfaceC162197iL, AbstractC89014Dc abstractC89014Dc, C22772ArP c22772ArP, int i, int i2) {
        Rect rect = new Rect(0, 0, i2, i);
        C1076553s c1076553sA03 = C1075053c.A03();
        Resources resourcesA0F = C18N.A0F(context);
        C53F c53f = c22772ArP.A05;
        boolean z = c22772ArP.A09;
        Object obj = c22772ArP.A07;
        ContextChain contextChain = c22772ArP.A02;
        C1075753k c1075753kA03 = C1075053c.A03().A03(C18N.A0F(context), new Rect(0, 0, i2, i), contextChain, C1075053c.A03().A02(contextChain, c1076553sA03.A03(resourcesA0F, rect, contextChain, null, c53f, interfaceC162197iL, obj, z), obj), c53f, interfaceC162197iL, obj, z);
        c22772ArP.A00 = rect;
        c22772ArP.A01 = c1075753kA03;
        C1075053c.A02().CiF(contextChain, c1075753kA03, null, C0RG.A00, obj, "BloksImageComponent");
        return new C22749Aqz(abstractC89014Dc, new Rect(0, 0, i2, i), i2, i);
    }

    public static InterfaceC44614KzY A0Z(C22841AsZ c22841AsZ, C22841AsZ c22841AsZ2, C49632Go c49632Go, C22749Aqz c22749Aqz, C36588HZz c36588HZz, C36662HbB c36662HbB, CharSequence charSequence, int i, int i2, int i3) {
        Layout layout;
        Layout layout2;
        C22749Aqz c22749AqzA03 = c22749Aqz;
        List<C36850HeL> list = c22841AsZ2.A02;
        list.isEmpty();
        if (i3 != 0) {
            SpannableString spannableStringValueOf = SpannableString.valueOf(charSequence);
            SpannableString spannableStringValueOf2 = SpannableString.valueOf(c22841AsZ.A00);
            List<C36850HeL> list2 = c22841AsZ.A02;
            for (C36850HeL c36850HeL : list) {
                JUF juf = (JUF) c22749AqzA03.A00;
                if (juf == null || (layout2 = juf.A02) == null) {
                    break;
                }
                c36850HeL.A02.A02(layout2, spannableStringValueOf, c36850HeL, i2, i);
                c22749AqzA03 = AbstractC36661HbA.A03(c49632Go, c36588HZz, c36662HbB, spannableStringValueOf, i2, i);
            }
            if (spannableStringValueOf2 != null) {
                for (C36850HeL c36850HeL2 : list2) {
                    JUF juf2 = (JUF) c22749AqzA03.A00;
                    if (juf2 == null || (layout = juf2.A02) == null) {
                        break;
                    }
                    c36850HeL2.A02.A02(layout, spannableStringValueOf2, c36850HeL2, i2, i);
                    c22749AqzA03 = AbstractC36661HbA.A03(c49632Go, c36588HZz, c36662HbB, spannableStringValueOf2, i2, i);
                }
            }
        }
        C24750yX.A0F(c22749AqzA03);
        return c22749AqzA03;
    }

    public static InterfaceC44614KzY A0a(C22841AsZ c22841AsZ, C22841AsZ c22841AsZ2, C49632Go c49632Go, C36662HbB c36662HbB, C118825ig c118825ig, HTZ htz, HTZ htz2, CharSequence charSequence, CharSequence charSequence2, Object obj, int i, int i2, int i3) {
        float fA00 = AbstractC36540HXt.A00(htz, 0.0f, 65);
        float fA002 = AbstractC36540HXt.A00(htz, 0.0f, 63);
        c36662HbB.A0d = new JYx(new RectF(fA00, AbstractC36540HXt.A00(htz, 0.0f, 66), fA002, AbstractC36540HXt.A00(htz, 0.0f, 62)), AbstractC36540HXt.A00(htz, 0.0f, 58), AbstractC36660Hb9.A00(c118825ig, htz2, 0));
        C36588HZz c36588HZz = (C36588HZz) obj;
        C22749Aqz c22749AqzA03 = AbstractC36661HbA.A03(c49632Go, c36588HZz, c36662HbB, charSequence, i2, i);
        if (c22841AsZ != null && !c22841AsZ.A02.isEmpty()) {
            return A0Z(c22841AsZ, c22841AsZ2, c49632Go, c22749AqzA03, c36588HZz, c36662HbB, charSequence2, i, i2, i3);
        }
        List list = c22841AsZ2.A02;
        boolean z = list.isEmpty() ? false : true;
        if (i3 != 0 && z) {
            return A0b(c22841AsZ, c49632Go, c22749AqzA03, c36588HZz, c36662HbB, charSequence2, list, i, i2);
        }
        C24750yX.A0F(c22749AqzA03);
        return c22749AqzA03;
    }

    public static InterfaceC44614KzY A0b(C22841AsZ c22841AsZ, C49632Go c49632Go, C22749Aqz c22749Aqz, C36588HZz c36588HZz, C36662HbB c36662HbB, CharSequence charSequence, List list, int i, int i2) {
        SpannableString spannableStringValueOf;
        Layout layout;
        Layout layout2;
        C22749Aqz c22749AqzA03 = c22749Aqz;
        List<C36850HeL> list2 = null;
        SpannableString spannableStringValueOf2 = SpannableString.valueOf(charSequence);
        if (c22841AsZ == null) {
            spannableStringValueOf = null;
        } else {
            spannableStringValueOf = SpannableString.valueOf(c22841AsZ.A00);
            list2 = c22841AsZ.A02;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            C36850HeL c36850HeL = (C36850HeL) it.next();
            JUF juf = (JUF) c22749AqzA03.A00;
            if (juf == null || (layout2 = juf.A02) == null) {
                break;
            }
            c36850HeL.A02.A02(layout2, spannableStringValueOf2, c36850HeL, i2, i);
            c22749AqzA03 = AbstractC36661HbA.A03(c49632Go, c36588HZz, c36662HbB, spannableStringValueOf2, i2, i);
        }
        if (spannableStringValueOf != null && list2 != null) {
            for (C36850HeL c36850HeL2 : list2) {
                JUF juf2 = (JUF) c22749AqzA03.A00;
                if (juf2 == null || (layout = juf2.A02) == null) {
                    break;
                }
                c36850HeL2.A02.A02(layout, spannableStringValueOf, c36850HeL2, i2, i);
                c22749AqzA03 = AbstractC36661HbA.A03(c49632Go, c36588HZz, c36662HbB, spannableStringValueOf, i2, i);
            }
        }
        C24750yX.A0F(c22749AqzA03);
        return c22749AqzA03;
    }

    /* JADX WARN: Removed duplicated region for block: B:171:0x00e0  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static InterfaceC44614KzY A0c(C22953AuQ c22953AuQ, C49632Go c49632Go, AbstractC89014Dc abstractC89014Dc, HTZ htz, AbstractList abstractList, int i, int i2, int i3, int i4, int i5) {
        int iMin;
        int i6;
        int i7;
        float fA00 = AbstractC36540HXt.A00(htz, 0.0f, 55);
        int iA00 = (int) AbstractC36540HXt.A00(htz, 0.0f, 56);
        int iA002 = (int) AbstractC36540HXt.A00(htz, 0.0f, 44);
        int i8 = (int) fA00;
        int i9 = i5;
        if (i4 == 1) {
            i9 = i3;
            i3 = i5;
        }
        boolean z = htz.getBoolean(73, false);
        int iMin2 = 0;
        boolean z2 = false;
        boolean z3 = true;
        if (i4 == 0) {
            z2 = true;
            z3 = false;
        }
        int mode = View.MeasureSpec.getMode(i);
        int mode2 = View.MeasureSpec.getMode(i2);
        int[] iArr = {-1, -1};
        int size = mode != 0 ? View.MeasureSpec.getSize(i) : Integer.MAX_VALUE;
        if (i9 == 0) {
            iArr[0] = size;
        }
        int size2 = mode2 != 0 ? View.MeasureSpec.getSize(i2) : Integer.MAX_VALUE;
        if (i3 == 0) {
            iArr[1] = size2;
        }
        if (iArr[0] <= -1 || (iMin = iArr[1]) <= -1) {
            int i10 = 0;
            int i11 = 0;
            int i12 = 0;
            if (z2) {
                i10 = iA00;
                i11 = iA002;
                i12 = i8;
            }
            int i13 = 0;
            int i14 = 0;
            int i15 = 0;
            if (z3) {
                i13 = iA00;
                i14 = iA002;
                i15 = i8;
            }
            int size3 = z ? abstractList.size() - 1 : 0;
            int i16 = 0;
            int iMax = 0;
            int i17 = 0;
            while (true) {
                if (!z) {
                    if (size3 >= abstractList.size()) {
                        break;
                    }
                } else {
                    if (size3 < 0) {
                        break;
                    }
                    C2IB c2ib = ((C36667HbG) ((C36825Hdu) abstractList.get(size3)).A00.A00()).A01;
                    boolean zA1O = AnonymousClass001.A1O(size3);
                    boolean zA1U = AbstractC93754aD.A1U(size3, abstractList.size() - 1);
                    int iA01 = c2ib.A01();
                    if (zA1U) {
                        if (zA1O) {
                            iA01 = i10 + iA01;
                        }
                        i6 = iA01 + i11;
                    } else {
                        if (zA1O) {
                            iA01 = i10 + iA01;
                        }
                        i6 = iA01 + i12;
                    }
                    iMin2 = Math.max(iMin2, i6);
                    i16 += i6;
                    if (iArr[0] <= -1 && ((z2 && i16 >= size) || (z3 && iMin2 >= size))) {
                        iArr[0] = size;
                    }
                    int iA003 = c2ib.A00();
                    if (zA1U) {
                        if (zA1O) {
                            iA003 = i13 + iA003;
                        }
                        i7 = iA003 + i14;
                    } else {
                        if (zA1O) {
                            iA003 = i13 + iA003;
                        }
                        i7 = iA003 + i15;
                    }
                    iMax = Math.max(iMax, i7);
                    i17 += i7;
                    if (mode2 != 0 && ((z3 && i17 >= size2) || (z2 && iMax >= size2))) {
                        iArr[1] = size2;
                    }
                    if (iArr[0] > -1 && iArr[1] > -1) {
                        break;
                    }
                    size3 = z ? size3 - 1 : size3 + 1;
                }
            }
            if (iArr[0] <= -1) {
                if (mode != 0) {
                    iMin2 = z2 ? Math.min(i16, size) : Math.min(iMin2, size);
                } else if (z2) {
                    iMin2 = i16;
                }
                iArr[0] = iMin2;
            }
            iMin = iArr[1];
            if (iMin <= -1) {
                if (mode2 == 0) {
                    if (z3) {
                        iMax = i17;
                    }
                    iArr[1] = iMax;
                    iMin = iMax;
                } else {
                    iMin = z3 ? Math.min(i17, size2) : Math.min(iMax, size2);
                    iArr[1] = iMin;
                }
            }
        }
        int i18 = iArr[0];
        Iterator it = abstractList.iterator();
        int i19 = 0;
        while (it.hasNext()) {
            Object next = it.next();
            int i20 = i19 + 1;
            if (i19 < 0) {
                AbstractC16250gj.A1L();
                throw C0RU.createAndThrow();
            }
            HTZ htz2 = ((C36825Hdu) next).A01;
            int i21 = i18;
            if (i4 == 1) {
                i21 = iMin;
            }
            int i22 = AbstractC44311x6.A00;
            int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(i21, Kaleidoscope.KS_CLASSIFY_ALLOW_STREAMING);
            int i23 = iMin;
            if (i4 == 1) {
                i23 = i18;
            }
            abstractList.set(i19, new C36825Hdu(AbstractC22954AuR.A04(c22953AuQ, c49632Go, htz2, htz, i4, iMakeMeasureSpec, View.MeasureSpec.makeMeasureSpec(i23, Kaleidoscope.KS_CLASSIFY_ALLOW_STREAMING), true), htz2));
            i19 = i20;
        }
        C36824Hds c36824HdsA01 = C36767Hcx.A01(abstractList, htz.A04, htz.getBoolean(73, false));
        if (c49632Go.A05 != null) {
            return new C22749Aqz(abstractC89014Dc, new C22869At1(c36824HdsA01, new C22865Asx(abstractList, i18, iMin)), i18, iMin);
        }
        throw AnonymousClass001.A0O();
    }

    public static InterfaceC44614KzY A0d(C41681s6 c41681s6, ComponentTree componentTree, MigColorScheme migColorScheme, C49632Go c49632Go, AbstractC89014Dc abstractC89014Dc, C118825ig c118825ig, HTZ htz, int i, int i2, short s) {
        switch (s) {
            case 0:
            case 2:
                C24067BZo c24067BZoA05 = C25457Bwv.A05(c41681s6);
                c24067BZoA05.A2T(AbstractC22357AkI.A11(htz, "", 42));
                c24067BZoA05.A2M(htz.getBoolean(40, true));
                c24067BZoA05.A01.A05 = A0N(htz);
                HTZ htzB0l = htz.B0l(44);
                EnumC34131dQ enumC34131dQA0H = null;
                if (htzB0l != null) {
                    String strA11 = AbstractC22357AkI.A11(htzB0l, "", 35);
                    int i3 = htz.getInt(45, Integer.MIN_VALUE);
                    if (!strA11.equals("") && i3 != Integer.MIN_VALUE) {
                        enumC34131dQA0H = A0H(strA11);
                    }
                }
                c24067BZoA05.A01.A02 = enumC34131dQA0H;
                c24067BZoA05.A01.A00 = htz.getInt(45, Integer.MIN_VALUE);
                c24067BZoA05.A2R(migColorScheme);
                C22749Aqz c22749AqzA02 = AbstractC36812Hdg.A02(C24067BZo.A06(A0U(c118825ig, htz), c24067BZoA05), componentTree, c49632Go, abstractC89014Dc, i2, i);
                C24750yX.A0F(c22749AqzA02);
                return c22749AqzA02;
            case 1:
            default:
                throw AbstractC10760Rg.A04("Unsupported button filled_size: ", AbstractC22357AkI.A11(htz, "", 43));
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0030  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static InterfaceC44614KzY A0e(C41681s6 c41681s6, ComponentTree componentTree, MigColorScheme migColorScheme, C49632Go c49632Go, AbstractC89014Dc abstractC89014Dc, C118825ig c118825ig, HTZ htz, String str, int i, int i2, int i3) {
        FbUserSession fbUserSessionA00;
        C1GB c1gbA2N;
        boolean zEquals;
        char c;
        switch (i3) {
            case -1174796206:
                if (str.equals("tertiary")) {
                    String strA11 = AbstractC22357AkI.A11(htz, SmartCaptureQpl.ANNOTATION_KEY_MEDIUM, 43);
                    FbUserSession fbUserSessionA002 = AbstractC36939Hfp.A00(c118825ig);
                    switch (strA11.hashCode()) {
                        case -1078030475:
                            zEquals = strA11.equals(SmartCaptureQpl.ANNOTATION_KEY_MEDIUM);
                            c = 1;
                            if (!zEquals) {
                                c = '\uffff';
                                break;
                            }
                            break;
                        case 102742843:
                            zEquals = strA11.equals("large");
                            c = 2;
                            if (!zEquals) {
                            }
                            break;
                        case 109548807:
                            zEquals = strA11.equals("small");
                            c = 0;
                            if (!zEquals) {
                            }
                            break;
                        case 1948771508:
                            zEquals = strA11.equals("x_large");
                            c = 3;
                            if (!zEquals) {
                            }
                            break;
                    }
                    if (c != 0 && c != 1) {
                        throw AbstractC10760Rg.A04("Unsupported button filled_size: ", AbstractC22357AkI.A11(htz, "", 43));
                    }
                    C114035Wo c114035WoA06 = C114025Wn.A06(c41681s6);
                    c114035WoA06.A2Q(fbUserSessionA002);
                    c114035WoA06.A2T(AbstractC22357AkI.A11(htz, "", 42));
                    c114035WoA06.A2M(htz.getBoolean(40, true));
                    EnumC94054aj enumC94054ajA0N = A0N(htz);
                    C114025Wn c114025Wn = c114035WoA06.A01;
                    c114025Wn.A05 = enumC94054ajA0N;
                    c114035WoA06.A2R(migColorScheme);
                    c114025Wn.A01 = A0U(c118825ig, htz);
                    c114025Wn.A0A = htz.getBoolean(49, false);
                    c1gbA2N = c114035WoA06.A2N();
                    break;
                }
                throw AbstractC10760Rg.A04("Unsupported button type: ", AbstractC22357AkI.A11(htz, "", 38));
            case -817598092:
                if (str.equals("secondary")) {
                    String strA112 = AbstractC22357AkI.A11(htz, SmartCaptureQpl.ANNOTATION_KEY_MEDIUM, 43);
                    fbUserSessionA00 = AbstractC36939Hfp.A00(c118825ig);
                    switch (strA112) {
                        case "medium":
                        case "small":
                            C22765ArH c22765ArHA05 = C22766ArI.A05(c41681s6);
                            c22765ArHA05.A2T(AbstractC22357AkI.A11(htz, "", 42));
                            c22765ArHA05.A2M(htz.getBoolean(40, true));
                            c22765ArHA05.A01.A05 = A0N(htz);
                            c22765ArHA05.A2R(migColorScheme);
                            c1gbA2N = C22765ArH.A06(A0U(c118825ig, htz), c22765ArHA05);
                            break;
                        case "large":
                        case "x_large":
                            C24068BZp c24068BZpA06 = C24068BZp.A06(fbUserSessionA00, c41681s6);
                            c24068BZpA06.A2T(AbstractC22357AkI.A11(htz, "", 42));
                            c24068BZpA06.A2M(htz.getBoolean(40, true));
                            c24068BZpA06.A01.A06 = A0N(htz);
                            c24068BZpA06.A2R(migColorScheme);
                            c24068BZpA06.A01.A03 = A0U(c118825ig, htz);
                            c1gbA2N = c24068BZpA06.A2N();
                            break;
                        default:
                            throw AbstractC10760Rg.A04("Unsupported button filled_size: ", AbstractC22357AkI.A11(htz, "", 43));
                    }
                }
                throw AbstractC10760Rg.A04("Unsupported button type: ", AbstractC22357AkI.A11(htz, "", 38));
            default:
                throw AbstractC10760Rg.A04("Unsupported button type: ", AbstractC22357AkI.A11(htz, "", 38));
        }
        C22749Aqz c22749AqzA02 = AbstractC36812Hdg.A02(c1gbA2N, componentTree, c49632Go, abstractC89014Dc, i2, i);
        C24750yX.A0F(c22749AqzA02);
        return c22749AqzA02;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public static InterfaceC44614KzY A0f(C41681s6 c41681s6, ComponentTree componentTree, MigColorScheme migColorScheme, C49632Go c49632Go, AbstractC89014Dc abstractC89014Dc, C118825ig c118825ig, HTZ htz, String str, int i, int i2, int i3) {
        C1GB c1gbA2N;
        switch (i3) {
            case -1174796206:
                if (str.equals("tertiary")) {
                    C24058BZf c24058BZfA05 = C25454Bws.A05(c41681s6);
                    c24058BZfA05.A2R(AbstractC22357AkI.A11(htz, "", 42));
                    c24058BZfA05.A2M(htz.getBoolean(40, true));
                    c24058BZfA05.A01.A01 = A0N(htz);
                    c24058BZfA05.A2P(migColorScheme);
                    c24058BZfA05.A01.A00 = A0U(c118825ig, htz);
                    c1gbA2N = c24058BZfA05.A2N();
                    C22749Aqz c22749AqzA02 = AbstractC36812Hdg.A02(c1gbA2N, componentTree, c49632Go, abstractC89014Dc, i2, i);
                    C24750yX.A0F(c22749AqzA02);
                    return c22749AqzA02;
                }
                throw AbstractC10760Rg.A04("Unsupported button type: ", AbstractC22357AkI.A11(htz, "", 38));
            case -817598092:
                if (str.equals("secondary")) {
                    C22978Aup c22978AupA05 = C22977Auo.A05(c41681s6);
                    c22978AupA05.A2S(AbstractC22357AkI.A11(htz, "", 42));
                    c22978AupA05.A2M(htz.getBoolean(40, true));
                    EnumC94054aj enumC94054ajA0N = A0N(htz);
                    C22977Auo c22977Auo = c22978AupA05.A01;
                    c22977Auo.A01 = enumC94054ajA0N;
                    c22978AupA05.A2Q(migColorScheme);
                    c22977Auo.A00 = A0U(c118825ig, htz);
                    c1gbA2N = c22978AupA05.A2N();
                    C22749Aqz c22749AqzA022 = AbstractC36812Hdg.A02(c1gbA2N, componentTree, c49632Go, abstractC89014Dc, i2, i);
                    C24750yX.A0F(c22749AqzA022);
                    return c22749AqzA022;
                }
                throw AbstractC10760Rg.A04("Unsupported button type: ", AbstractC22357AkI.A11(htz, "", 38));
            default:
                throw AbstractC10760Rg.A04("Unsupported button type: ", AbstractC22357AkI.A11(htz, "", 38));
        }
    }

    public static InterfaceC44614KzY A0g(ComponentTree componentTree, MigColorScheme migColorScheme, C2HE c2he, C49632Go c49632Go, AbstractC89014Dc abstractC89014Dc, HTZ htz, HTZ htz2, int i, int i2) {
        TextUtils.TruncateAt truncateAt;
        Layout.Alignment alignment;
        if (htz2.A05 != 13631) {
            throw C18N.A0k();
        }
        String strA0E = htz2.A0E();
        if (strA0E == null || strA0E.length() == 0) {
            truncateAt = AbstractC26629Cgu.A00;
        } else if ("start".equals(strA0E)) {
            truncateAt = TextUtils.TruncateAt.START;
        } else if ("middle".equals(strA0E)) {
            truncateAt = TextUtils.TruncateAt.MIDDLE;
        } else {
            if (!"end".equals(strA0E)) {
                throw AbstractC10760Rg.A04("Unsupported line break style: ", strA0E);
            }
            truncateAt = TextUtils.TruncateAt.END;
        }
        c2he.A2i(truncateAt);
        HTZ htzB0l = htz.B0l(41);
        if (htzB0l == null) {
            alignment = AbstractC22874At6.A00;
            C24750yX.A0D(alignment);
        } else {
            String string = htzB0l.getString(35);
            if (string == null || string.length() == 0) {
                alignment = AbstractC22874At6.A00;
                C24750yX.A0F(alignment);
            } else if ("localized".equals(string)) {
                alignment = Layout.Alignment.ALIGN_NORMAL;
            } else {
                if (!"center".equals(string)) {
                    throw AbstractC10760Rg.A04("Unsupported text alignment: ", string);
                }
                alignment = Layout.Alignment.ALIGN_CENTER;
            }
        }
        c2he.A2O(alignment);
        c2he.A2s(true);
        C22749Aqz c22749AqzA02 = AbstractC36812Hdg.A02(AbstractC22353AkE.A0g(migColorScheme, c2he), componentTree, c49632Go, abstractC89014Dc, i2, i);
        C24750yX.A0F(c22749AqzA02);
        return c22749AqzA02;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:416:0x03c7 A[PHI: r17
      0x03c7: PHI (r17v6 int) = (r17v4 int), (r17v7 int), (r17v7 int) binds: [B:413:0x03c1, B:428:0x0419, B:415:0x03c5] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:418:0x03cb  */
    /* JADX WARN: Removed duplicated region for block: B:420:0x03ce  */
    /* JADX WARN: Removed duplicated region for block: B:545:0x06c7  */
    /* JADX WARN: Removed duplicated region for block: B:548:0x06d3  */
    /* JADX WARN: Removed duplicated region for block: B:551:0x06db  */
    /* JADX WARN: Removed duplicated region for block: B:554:0x06e2  */
    /* JADX WARN: Removed duplicated region for block: B:566:0x0701  */
    /* JADX WARN: Removed duplicated region for block: B:569:0x0708  */
    /* JADX WARN: Removed duplicated region for block: B:597:0x074c  */
    /* JADX WARN: Removed duplicated region for block: B:600:0x0753  */
    /* JADX WARN: Removed duplicated region for block: B:617:0x0631 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:643:0x072f A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:646:0x072b A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static InterfaceC44614KzY A0h(C49632Go c49632Go, AbstractC89014Dc abstractC89014Dc, HTZ htz, int i, int i2) throws NumberFormatException {
        LongSparseArray longSparseArray;
        int[] iArr;
        boolean z;
        int i3;
        int i4;
        int size;
        int size2;
        C36824Hds c36824HdsA01;
        C22865Asx c22865Asx;
        int iMakeMeasureSpec;
        C36667HbG c36667HbGA02;
        C36819Hdn c36819Hdn;
        Object c22869At1;
        int i5;
        int i6;
        C22749Aqz c22749Aqz;
        LongSparseArray longSparseArray2;
        C24750yX.A0G(abstractC89014Dc, 2);
        int iIntValue = A12(htz).intValue();
        if (iIntValue == 0) {
            String string = htz.getString(99);
            if (string == null) {
                string = "v1";
            }
            if (string.equals("v2")) {
                int iA00 = AbstractC22864Asw.A00(htz);
                boolean z2 = htz.getBoolean(63, false);
                int mode = View.MeasureSpec.getMode(i2);
                int mode2 = View.MeasureSpec.getMode(i);
                if (z2 || (iA00 != 1 ? mode2 == 0 : mode == 0)) {
                    i5 = 1;
                    if (z2) {
                        i6 = 1;
                        if (i5 != 0) {
                            boolean z3 = i6 != 0;
                            C22953AuQ c22953AuQ = new C22953AuQ(c49632Go, htz);
                            List<HTZ> listA0J = htz.A0J();
                            ArrayList arrayList = new ArrayList(listA0J.size());
                            for (HTZ htz2 : listA0J) {
                                C24750yX.A0F(htz2);
                                int i7 = i2;
                                int i8 = i;
                                if (iA00 == 1) {
                                    i7 = i;
                                    i8 = i2;
                                }
                                arrayList.add(new C36825Hdu(AbstractC22954AuR.A04(c22953AuQ, c49632Go, htz2, htz, iA00, i7, i8, i5 ^ 1), htz2));
                            }
                            if (z3) {
                                return A0c(c22953AuQ, c49632Go, abstractC89014Dc, htz, arrayList, i2, i, i5, iA00, i6);
                            }
                            size = View.MeasureSpec.getSize(i2);
                            size2 = View.MeasureSpec.getSize(i);
                            c36824HdsA01 = C36767Hcx.A01(arrayList, htz.A04, htz.getBoolean(73, false));
                            if (c49632Go.A05 == null) {
                                throw AnonymousClass001.A0O();
                            }
                            c22865Asx = new C22865Asx(arrayList, size, size2);
                        }
                    }
                    C24750yX.A0F(c22749Aqz);
                    return c22749Aqz;
                }
                i5 = 0;
                if (iA00 != 1 ? mode != 0 : mode2 != 0) {
                    i6 = 0;
                }
                if (i5 != 0) {
                }
                C24750yX.A0F(c22749Aqz);
                return c22749Aqz;
            }
            int iA002 = AbstractC22864Asw.A00(htz);
            List<HTZ> listA0J2 = htz.A0J();
            int i9 = htz.A04;
            int size3 = htz.A0J().size();
            C49592Gk c49592Gk = (C49592Gk) c49632Go.A06.getValue();
            Map map = c49592Gk.A00;
            Long lValueOf = Long.valueOf(i9);
            Object obj = map.get(lValueOf);
            if (!(obj instanceof LongSparseArray) || (longSparseArray = (LongSparseArray) obj) == null) {
                longSparseArray = new LongSparseArray(size3);
                c49592Gk.A01(lValueOf, longSparseArray);
            }
            LongSparseArray longSparseArray3 = (LongSparseArray) c49592Gk.A00(lValueOf);
            ArrayList arrayList2 = new ArrayList(htz.A0J().size());
            C24750yX.A0F(listA0J2);
            for (HTZ htz3 : listA0J2) {
                C24750yX.A0F(htz3);
                int size4 = View.MeasureSpec.getSize(i2);
                if (iA002 != 1 || size4 == 0) {
                    iMakeMeasureSpec = AbstractC44311x6.A00;
                } else {
                    int i10 = AbstractC44311x6.A00;
                    iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(size4, Kaleidoscope.KS_CLASSIFY_ALLOW_STREAMING);
                }
                HTZ htzB0l = htz3.B0l(132);
                if (htzB0l != null && htzB0l.A05 == 13366) {
                    String strA0I = htzB0l.A0I();
                    if (iA002 == 0 && strA0I != null) {
                        try {
                            C22960AuX c22960AuXA0A = AbstractC22737Aql.A0A(strA0I);
                            float f = c22960AuXA0A.A00;
                            int iIntValue2 = c22960AuXA0A.A01.intValue();
                            if (iIntValue2 == 0) {
                                iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec((int) f, Kaleidoscope.KS_CLASSIFY_ALLOW_STREAMING);
                            } else if (iIntValue2 == 1) {
                                iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec((int) ((f * size4) / 100.0d), Kaleidoscope.KS_CLASSIFY_ALLOW_STREAMING);
                            }
                        } catch (C39712Ith unused) {
                            AbstractC36971HgL.A02("ListCollectionMeasureHelper", AbstractC10760Rg.A0Z("Error parsing style width: ", strA0I));
                        }
                    }
                }
                int size5 = View.MeasureSpec.getSize(i);
                int iA003 = (iA002 == 1 || size5 == 0) ? AbstractC44311x6.A00 : AbstractC22355AkG.A00(size5);
                HTZ htzB0l2 = htz3.B0l(132);
                if (htzB0l2 != null && htzB0l2.A05 == 13366) {
                    String strA0E = htzB0l2.A0E();
                    if (iA002 == 1 && strA0E != null) {
                        try {
                            C22960AuX c22960AuXA0A2 = AbstractC22737Aql.A0A(strA0E);
                            float f2 = c22960AuXA0A2.A00;
                            int iIntValue3 = c22960AuXA0A2.A01.intValue();
                            if (iIntValue3 == 0) {
                                iA003 = View.MeasureSpec.makeMeasureSpec((int) f2, Kaleidoscope.KS_CLASSIFY_ALLOW_STREAMING);
                            } else if (iIntValue3 == 1) {
                                iA003 = View.MeasureSpec.makeMeasureSpec((int) ((f2 * size5) / 100.0d), Kaleidoscope.KS_CLASSIFY_ALLOW_STREAMING);
                            }
                        } catch (C39712Ith unused2) {
                            AbstractC36971HgL.A02("ListCollectionMeasureHelper", AbstractC10760Rg.A0Z("Error parsing style height: ", strA0E));
                        }
                    }
                }
                C41973Jsq c41973Jsq = (C41973Jsq) HYU.A00.A01();
                long j = htz3.A04;
                C36819Hdn c36819Hdn2 = (C36819Hdn) longSparseArray.get(j);
                if (c41973Jsq == null) {
                    C36667HbG c36667HbGA022 = null;
                    if (c36819Hdn2 != null || (longSparseArray3 != null && (c36819Hdn2 = (C36819Hdn) longSparseArray3.get(j)) != null)) {
                        c36667HbGA022 = c36819Hdn2.A02();
                    }
                    C49502Gb c49502Gb = C49502Gb.$redex_init_class;
                    long jA00 = AbstractC49552Gg.A00(iMakeMeasureSpec, iA003);
                    c36819Hdn = new C36819Hdn(c36667HbGA022, new CallableC22878AtA(c49632Go, c36667HbGA022, htz3, jA00), jA00);
                } else {
                    if ((c36819Hdn2 == null && (longSparseArray3 == null || (c36819Hdn2 = (C36819Hdn) longSparseArray3.get(j)) == null)) || (c36667HbGA02 = c36819Hdn2.A02()) == null) {
                        c36667HbGA02 = null;
                    }
                    C49502Gb c49502Gb2 = C49502Gb.$redex_init_class;
                    long jA002 = AbstractC49552Gg.A00(iMakeMeasureSpec, iA003);
                    Object obj2 = c49632Go.A05;
                    if (obj2 == null) {
                        throw AnonymousClass001.A0O();
                    }
                    c36819Hdn = new C36819Hdn(c36667HbGA02, new CallableC28914Dip(c36667HbGA02, (C118825ig) obj2, htz3, c41973Jsq, jA002), jA002);
                }
                longSparseArray.put(j, c36819Hdn);
                arrayList2.add(new C36825Hdu(c36819Hdn, htz3));
            }
            if (!htz.getBoolean(63, false)) {
                int mode3 = View.MeasureSpec.getMode(i2);
                int mode4 = View.MeasureSpec.getMode(i);
                if ((mode3 == 1073741824 || mode3 == Integer.MIN_VALUE) && (mode4 == 1073741824 || mode4 == Integer.MIN_VALUE)) {
                    iArr = new int[]{View.MeasureSpec.getSize(i2), View.MeasureSpec.getSize(i)};
                } else {
                    try {
                        float fA00 = AbstractC36540HXt.A00(htz, 0.0f, 55);
                        int iA004 = (int) AbstractC36540HXt.A00(htz, 0.0f, 56);
                        int iA005 = (int) AbstractC36540HXt.A00(htz, 0.0f, 44);
                        int i11 = (int) fA00;
                        boolean z4 = htz.getBoolean(73, false);
                        int iMin = 0;
                        boolean z5 = false;
                        boolean z6 = true;
                        if (iA002 == 0) {
                            z5 = true;
                            z6 = false;
                        }
                        int mode5 = View.MeasureSpec.getMode(i2);
                        int mode6 = View.MeasureSpec.getMode(i);
                        iArr = new int[]{-1, -1};
                        int size6 = View.MeasureSpec.getSize(i2);
                        if (mode5 == 1073741824) {
                            iArr[0] = size6;
                        }
                        int size7 = View.MeasureSpec.getSize(i);
                        if (mode6 == 1073741824) {
                            iArr[1] = size7;
                        }
                        if (mode5 != 1073741824 || mode6 != 1073741824) {
                            int i12 = 0;
                            int i13 = 0;
                            int i14 = 0;
                            if (z5) {
                                i12 = iA004;
                                i13 = iA005;
                                i14 = i11;
                            }
                            int i15 = 0;
                            int i16 = 0;
                            int i17 = 0;
                            if (z6) {
                                i15 = iA004;
                                i16 = iA005;
                                i17 = i11;
                            }
                            int size8 = z4 ? arrayList2.size() - 1 : 0;
                            int i18 = 0;
                            int iMax = 0;
                            int i19 = 0;
                            while (true) {
                                if (!z4) {
                                    if (size8 >= arrayList2.size()) {
                                        break;
                                    }
                                    C2IB c2ib = ((C36667HbG) ((C36825Hdu) arrayList2.get(size8)).A00.A00()).A01;
                                    if (size8 == 0) {
                                    }
                                    if (size8 != arrayList2.size() + (-1)) {
                                    }
                                    int iA01 = c2ib.A01();
                                    if (z) {
                                    }
                                    iMin = Math.max(iMin, i3);
                                    i18 += i3;
                                    if (mode5 == Integer.MIN_VALUE) {
                                        iArr[0] = size6;
                                    }
                                    int iA006 = c2ib.A00();
                                    if (z) {
                                    }
                                    iMax = Math.max(iMax, i4);
                                    i19 += i4;
                                    if (mode6 == Integer.MIN_VALUE) {
                                        iArr[1] = size7;
                                    }
                                    if (iArr[0] <= -1) {
                                    }
                                    if (!z4) {
                                    }
                                } else {
                                    if (size8 < 0) {
                                        break;
                                    }
                                    C2IB c2ib2 = ((C36667HbG) ((C36825Hdu) arrayList2.get(size8)).A00.A00()).A01;
                                    boolean z7 = size8 == 0;
                                    z = size8 != arrayList2.size() + (-1);
                                    int iA012 = c2ib2.A01();
                                    if (z) {
                                        if (z7) {
                                            iA012 = i12 + iA012;
                                        }
                                        i3 = iA012 + i14;
                                    } else {
                                        if (z7) {
                                            iA012 = i12 + iA012;
                                        }
                                        i3 = iA012 + i13;
                                    }
                                    iMin = Math.max(iMin, i3);
                                    i18 += i3;
                                    if (mode5 == Integer.MIN_VALUE && ((z5 && i18 >= size6) || (z6 && iMin >= size6))) {
                                        iArr[0] = size6;
                                    }
                                    int iA0062 = c2ib2.A00();
                                    if (z) {
                                        if (z7) {
                                            iA0062 += i15;
                                        }
                                        i4 = iA0062 + i17;
                                    } else {
                                        if (z7) {
                                            iA0062 += i15;
                                        }
                                        i4 = iA0062 + i16;
                                    }
                                    iMax = Math.max(iMax, i4);
                                    i19 += i4;
                                    if (mode6 == Integer.MIN_VALUE && ((z6 && i19 >= size7) || (z5 && iMax >= size7))) {
                                        iArr[1] = size7;
                                    }
                                    if (iArr[0] <= -1 && iArr[1] > -1) {
                                        break;
                                    }
                                    size8 = !z4 ? size8 - 1 : size8 + 1;
                                }
                            }
                            if (mode5 != 0) {
                                if (mode5 == Integer.MIN_VALUE) {
                                    iMin = z5 ? Math.min(i18, size6) : Math.min(iMin, size6);
                                }
                                if (mode6 != 0) {
                                    if (z6) {
                                        iMax = i19;
                                    }
                                    iArr[1] = iMax;
                                } else if (mode6 == Integer.MIN_VALUE) {
                                    iArr[1] = z6 ? Math.min(i19, size7) : Math.min(iMax, size7);
                                }
                            } else if (z5) {
                                iMin = i18;
                            }
                            iArr[0] = iMin;
                            if (mode6 != 0) {
                            }
                        }
                    } catch (C39712Ith unused3) {
                        throw AnonymousClass001.A0T("Invalid pixel format for Collection spacing");
                    }
                }
                if (c49632Go.A05 == null) {
                    throw AnonymousClass001.A0O();
                }
                size = iArr[0];
                size2 = iArr[1];
                c36824HdsA01 = C36767Hcx.A01(arrayList2, i9, htz.getBoolean(73, false));
                c22865Asx = new C22865Asx(arrayList2, size, size2);
            }
            C24750yX.A0F(c22749Aqz);
            return c22749Aqz;
            c22869At1 = new C22869At1(c36824HdsA01, c22865Asx);
        } else {
            if (iIntValue != 1) {
                c22749Aqz = A0w(c49632Go, abstractC89014Dc, htz, i2, i);
                C24750yX.A0F(c22749Aqz);
                return c22749Aqz;
            }
            C22980Aur c22980Aur = C22980Aur.A00;
            Context context = c49632Go.A04;
            if (c22980Aur.A05(context, htz).A06 != C0RG.A00) {
                return A0X(context, c22980Aur, c49632Go, abstractC89014Dc, htz, i2, i);
            }
            C22981Aus c22981AusA05 = c22980Aur.A05(context, htz);
            int i20 = c22981AusA05.A01;
            int i21 = c22981AusA05.A02;
            int i22 = c22981AusA05.A00;
            int i23 = c22981AusA05.A03;
            Rect rect = c22981AusA05.A04;
            Object objA01 = HTZ.A01(c22981AusA05.A05, 35);
            Number number = objA01 instanceof Number ? (Number) objA01 : null;
            List listA0J3 = htz.A0J();
            C24750yX.A0C(listA0J3);
            ArrayList arrayListA06 = c22980Aur.A06(listA0J3, i21);
            int size9 = arrayListA06.size();
            ArrayList arrayList3 = new ArrayList(size9);
            ArrayList arrayList4 = new ArrayList(htz.A0J().size());
            int i24 = htz.A04;
            int size10 = htz.A0J().size();
            C49592Gk c49592Gk2 = (C49592Gk) c49632Go.A06.getValue();
            Map map2 = c49592Gk2.A00;
            Long lValueOf2 = Long.valueOf(i24);
            Object obj3 = map2.get(lValueOf2);
            if (!(obj3 instanceof LongSparseArray) || (longSparseArray2 = (LongSparseArray) obj3) == null) {
                longSparseArray2 = new LongSparseArray(size10);
                c49592Gk2.A01(lValueOf2, longSparseArray2);
            }
            LongSparseArray longSparseArray4 = (LongSparseArray) c49592Gk2.A00(lValueOf2);
            int size11 = (View.MeasureSpec.getSize(i2) - rect.left) - rect.right;
            int size12 = (View.MeasureSpec.getSize(i) - rect.top) - rect.bottom;
            if (i20 != 1) {
                size11 = size12;
            }
            int[] iArrA04 = C22980Aur.A04(size11, i21);
            ArrayList arrayList5 = new ArrayList(size9);
            ArrayList arrayList6 = new ArrayList(size9);
            C41973Jsq c41973Jsq2 = (C41973Jsq) HYU.A00.A01();
            ArrayList arrayList7 = new ArrayList(arrayListA06.size());
            int size13 = arrayListA06.size();
            for (int i25 = 0; i25 < size13; i25++) {
                List list = (List) arrayListA06.get(i25);
                ArrayList arrayList8 = new ArrayList(list.size());
                ArrayList arrayList9 = new ArrayList();
                ArrayList arrayListA01 = C22980Aur.A01(list, i20, i22, i23, size9, i21, i25, AbstractC36983HgX.A00(context));
                ArrayList arrayList10 = new ArrayList(list.size());
                ArrayList arrayList11 = new ArrayList(list.size());
                int size14 = list.size();
                for (int i26 = 0; i26 < size14; i26++) {
                    HTZ htz4 = (HTZ) list.get(i26);
                    boolean zA03 = C22980Aur.A03(htz4);
                    C03R c03rA02 = C22980Aur.A02((Rect) arrayListA01.get(i26), number != null ? Float.valueOf(number.floatValue()) : null, iArrA04, i20, i26, zA03 ? i21 : C22980Aur.A00(htz4), zA03);
                    int iIntValue4 = ((Number) c03rA02.first).intValue();
                    int iIntValue5 = ((Number) c03rA02.second).intValue();
                    arrayList8.add(new C36652Hb1(htz4, null, null));
                    C49502Gb c49502Gb3 = C49502Gb.$redex_init_class;
                    arrayList10.add(new C49502Gb(AbstractC49552Gg.A00(iIntValue4, iIntValue5)));
                    C24750yX.A0G(htz4, 0);
                    long j2 = htz4.A04;
                    C36819Hdn c36819Hdn3 = (C36819Hdn) longSparseArray2.get(j2);
                    C36667HbG c36667HbGA023 = null;
                    if (c36819Hdn3 != null || (longSparseArray4 != null && (c36819Hdn3 = (C36819Hdn) longSparseArray4.get(j2)) != null)) {
                        c36667HbGA023 = c36819Hdn3.A02();
                    }
                    arrayList11.add(c36667HbGA023);
                    arrayList9.add(new C22984Auv(iIntValue4, iIntValue5));
                }
                C118825ig c118825ig = (C118825ig) c49632Go.A05;
                arrayList7.add(new C22985Auw(context, c118825ig, c41973Jsq2, arrayList8, arrayList11, arrayList10, AbstractC36654Hb3.A00(c118825ig), i20, c49632Go.A03));
                arrayList6.add(arrayListA01);
                arrayList5.add(arrayList9);
            }
            int size15 = arrayListA06.size();
            for (int i27 = 0; i27 < size15; i27++) {
                List list2 = (List) arrayListA06.get(i27);
                ArrayList arrayList12 = new ArrayList();
                Object obj4 = arrayList5.get(i27);
                C24750yX.A0C(obj4);
                List list3 = (List) obj4;
                Object obj5 = arrayList7.get(i27);
                C24750yX.A0C(obj5);
                C22985Auw c22985Auw = (C22985Auw) obj5;
                int size16 = list2.size();
                for (int i28 = 0; i28 < size16; i28++) {
                    HTZ htz5 = (HTZ) list2.get(i28);
                    C22984Auv c22984Auv = (C22984Auv) list3.get(i28);
                    C24750yX.A0G(htz5, 0);
                    long j3 = htz5.A04;
                    C36819Hdn c36819Hdn4 = (C36819Hdn) longSparseArray2.get(j3);
                    C36667HbG c36667HbGA024 = null;
                    if (c36819Hdn4 != null || (longSparseArray4 != null && (c36819Hdn4 = (C36819Hdn) longSparseArray4.get(j3)) != null)) {
                        c36667HbGA024 = c36819Hdn4.A02();
                    }
                    long j4 = htz5.A04;
                    C36819Hdn c36819Hdn5 = (C36819Hdn) longSparseArray2.get(j4);
                    C36667HbG c36667HbGA025 = null;
                    if (c36819Hdn5 != null || (longSparseArray4 != null && (c36819Hdn5 = (C36819Hdn) longSparseArray4.get(j4)) != null)) {
                        c36667HbGA025 = c36819Hdn5.A02();
                    }
                    C49502Gb c49502Gb4 = C49502Gb.$redex_init_class;
                    C36819Hdn c36819Hdn6 = new C36819Hdn(c36667HbGA025, new CallableC22971Aui(c22985Auw, c49632Go, c36667HbGA024, htz5, c41973Jsq2, i28, i20), AbstractC49552Gg.A00(c22984Auv.A01, c22984Auv.A00));
                    longSparseArray2.put(htz5.A04, c36819Hdn6);
                    C36825Hdu c36825Hdu = new C36825Hdu(c36819Hdn6, htz5);
                    arrayList12.add(new C22983Auu((Rect) ((List) arrayList6.get(i27)).get(i28), c36825Hdu));
                    arrayList4.add(c36825Hdu);
                }
                arrayList3.add(arrayList12);
            }
            C118825ig c118825ig2 = (C118825ig) c49632Go.A05;
            if (c118825ig2 != null) {
                ((C22873At5) HYL.A07(htz, c118825ig2)).A0A = AnonymousClass177.A1T(arrayList6);
            }
            C03R c03rA07 = c22980Aur.A07(rect, arrayList3, i2, i, i20);
            size = ((Number) c03rA07.first).intValue();
            size2 = ((Number) c03rA07.second).intValue();
            List<HTZ> listA0J4 = htz.A0J();
            C24750yX.A0C(listA0J4);
            ArrayList arrayList13 = new ArrayList(AnonymousClass177.A1Q(listA0J4, 10));
            for (HTZ htz6 : listA0J4) {
                C24750yX.A0F(htz6);
                arrayList13.add(Integer.valueOf(C22980Aur.A03(htz6) ? i21 : C22980Aur.A00(htz6)));
            }
            C36767Hcx.A01(arrayList4, i24, htz.getBoolean(73, false));
            c22869At1 = new C22979Auq(arrayList4, arrayList13, size, size2);
        }
        c22749Aqz = new C22749Aqz(abstractC89014Dc, c22869At1, size, size2);
        C24750yX.A0F(c22749Aqz);
        return c22749Aqz;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException
     */
    /* JADX WARN: Removed duplicated region for block: B:441:0x0070  */
    /* JADX WARN: Removed duplicated region for block: B:473:0x00f1  */
    /* JADX WARN: Removed duplicated region for block: B:487:0x0132  */
    /* JADX WARN: Removed duplicated region for block: B:502:0x017a  */
    /* JADX WARN: Removed duplicated region for block: B:521:0x01cc  */
    /* JADX WARN: Removed duplicated region for block: B:524:0x01d8  */
    /* JADX WARN: Removed duplicated region for block: B:561:0x028f  */
    /* JADX WARN: Removed duplicated region for block: B:563:0x0294  */
    /* JADX WARN: Removed duplicated region for block: B:568:0x02a7 A[Catch: Ith -> 0x02fd, TryCatch #1 {Ith -> 0x02fd, blocks: (B:566:0x029b, B:568:0x02a7, B:570:0x02b3, B:571:0x02ce, B:572:0x02d5, B:574:0x02e1), top: B:757:0x029b }] */
    /* JADX WARN: Removed duplicated region for block: B:572:0x02d5 A[Catch: Ith -> 0x02fd, TryCatch #1 {Ith -> 0x02fd, blocks: (B:566:0x029b, B:568:0x02a7, B:570:0x02b3, B:571:0x02ce, B:572:0x02d5, B:574:0x02e1), top: B:757:0x029b }] */
    /* JADX WARN: Removed duplicated region for block: B:707:0x0688 A[Catch: Ith -> 0x06e2, TryCatch #0 {Ith -> 0x06e2, blocks: (B:619:0x03e5, B:621:0x03f3, B:623:0x03fd, B:704:0x0675, B:624:0x040d, B:626:0x0413, B:628:0x041d, B:629:0x042d, B:631:0x0439, B:633:0x044b, B:634:0x0453, B:636:0x045d, B:637:0x0466, B:638:0x046f, B:639:0x0478, B:640:0x0481, B:642:0x048f, B:644:0x0499, B:645:0x04a9, B:647:0x04b3, B:648:0x04c3, B:650:0x04d1, B:652:0x04db, B:653:0x04eb, B:655:0x04f5, B:656:0x0505, B:658:0x0513, B:660:0x051d, B:661:0x052d, B:663:0x0537, B:664:0x0547, B:666:0x0555, B:668:0x055f, B:669:0x056f, B:671:0x0579, B:672:0x0589, B:674:0x0594, B:675:0x059b, B:676:0x05a4, B:678:0x05af, B:679:0x05bf, B:681:0x05cd, B:683:0x05d7, B:684:0x05e7, B:686:0x05ed, B:688:0x05f7, B:690:0x0608, B:691:0x0611, B:692:0x061a, B:693:0x0623, B:694:0x062a, B:696:0x0635, B:697:0x063e, B:699:0x0649, B:700:0x0652, B:701:0x065b, B:703:0x0667, B:705:0x067f, B:706:0x0685, B:707:0x0688, B:708:0x068a, B:710:0x068e, B:711:0x06ab, B:713:0x06b3, B:714:0x06b6, B:716:0x06be, B:717:0x06c1, B:719:0x06c9, B:720:0x06cc, B:722:0x06d4, B:723:0x06d7, B:725:0x06df), top: B:755:0x03e5 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static InterfaceC44614KzY A0i(C49632Go c49632Go, AbstractC89014Dc abstractC89014Dc, HTZ htz, int i, int i2) {
        InterfaceC44614KzY c22748Aqx;
        C22742Aqq c22742Aqq;
        boolean z;
        Integer num;
        Integer num2;
        Integer num3;
        Integer num4;
        CK2 ck2;
        float fFloatValue;
        float[] fArr;
        int i3;
        int i4;
        float f;
        String string;
        Integer num5;
        String str;
        float fA02;
        float[] fArr2;
        int i5;
        CKF ckf;
        float[] fArr3;
        int i6;
        int iOrdinal;
        String str2;
        EnumC25910CJi enumC25910CJi;
        EnumC25952CKy enumC25952CKy;
        EnumC25937CKj enumC25937CKj;
        CLD cld;
        C22741Aqp c22741Aqp = AbstractC22764ArF.A00;
        String string2 = htz.getString(49);
        if (string2 == null || !string2.equals("gone")) {
            boolean z2 = !AbstractC36591Ha2.A00(c49632Go.A04);
            HTZ htzA03 = C22741Aqp.A03(htz);
            C22740Aqo c22740Aqo = new C22740Aqo();
            SparseArray sparseArray = htz.A06;
            int size = sparseArray.size();
            SparseArray sparseArray2 = (SparseArray) htz.A07.A00();
            int size2 = sparseArray2.size() + size;
            int i7 = 0;
            while (i7 < size2) {
                int iKeyAt = i7 <= size + (-1) ? sparseArray.keyAt(i7) : sparseArray2.keyAt(i7 - size);
                Object objA01 = HTZ.A01(htz, iKeyAt);
                if (objA01 != null) {
                    if (iKeyAt == 35) {
                        String str3 = (String) objA01;
                        switch (str3.hashCode()) {
                            case -1881872635:
                                if (str3.equals("stretch")) {
                                    ckf = CKF.STRETCH;
                                    break;
                                } else {
                                    ckf = CKF.FLEX_START;
                                    break;
                                }
                            case -1720785339:
                                if (str3.equals("baseline")) {
                                    ckf = CKF.BASELINE;
                                    break;
                                }
                                break;
                            case -1364013995:
                                if (str3.equals("center")) {
                                    ckf = CKF.CENTER;
                                    break;
                                }
                                break;
                            case -932331738:
                                if (str3.equals("space_around")) {
                                    ckf = CKF.SPACE_AROUND;
                                    break;
                                }
                                break;
                            case 1682480591:
                                if (str3.equals("space_between")) {
                                    ckf = CKF.SPACE_BETWEEN;
                                    break;
                                }
                                break;
                            case 1744442261:
                                if (str3.equals("flex_end")) {
                                    ckf = CKF.FLEX_END;
                                    break;
                                }
                                break;
                        }
                        if (ckf != C22740Aqo.A02) {
                            C22740Aqo.A00(c22740Aqo, 2);
                            fArr3 = c22740Aqo.A01;
                            int i8 = c22740Aqo.A00;
                            i6 = i8 + 1;
                            c22740Aqo.A00 = i6;
                            fArr3[i8] = 3.0f;
                            c22740Aqo.A00 = i6 + 1;
                            iOrdinal = ckf.ordinal();
                            fArr3[i6] = iOrdinal;
                        }
                    } else if (iKeyAt == 36) {
                        String str4 = (String) objA01;
                        switch (str4.hashCode()) {
                            case -1720785339:
                                if (str4.equals("baseline")) {
                                    enumC25910CJi = EnumC25910CJi.BASELINE;
                                    break;
                                } else {
                                    enumC25910CJi = EnumC25910CJi.STRETCH;
                                    break;
                                }
                            case -1364013995:
                                if (str4.equals("center")) {
                                    enumC25910CJi = EnumC25910CJi.CENTER;
                                    break;
                                }
                                break;
                            case -932331738:
                                str2 = "space_around";
                                if (!str4.equals(str2)) {
                                    enumC25910CJi = EnumC25910CJi.FLEX_END;
                                    break;
                                }
                                break;
                            case 3005871:
                                str2 = "auto";
                                if (!str4.equals(str2)) {
                                }
                                break;
                            case 1384876188:
                                if (str4.equals("flex_start")) {
                                    enumC25910CJi = EnumC25910CJi.FLEX_START;
                                    break;
                                }
                                break;
                            case 1682480591:
                                str2 = "space_between";
                                if (!str4.equals(str2)) {
                                }
                                break;
                            case 1744442261:
                                str2 = "flex_end";
                                if (!str4.equals(str2)) {
                                }
                                break;
                        }
                        if (enumC25910CJi != C22740Aqo.A03) {
                            C22740Aqo.A00(c22740Aqo, 2);
                            fArr3 = c22740Aqo.A01;
                            int i9 = c22740Aqo.A00;
                            i6 = i9 + 1;
                            c22740Aqo.A00 = i6;
                            fArr3[i9] = 4.0f;
                            c22740Aqo.A00 = i6 + 1;
                            iOrdinal = enumC25910CJi.ordinal();
                            fArr3[i6] = iOrdinal;
                        }
                    } else if (iKeyAt == 41) {
                        String str5 = (String) objA01;
                        switch (str5.hashCode()) {
                            case -1781065991:
                                if (str5.equals("column_reverse")) {
                                    enumC25952CKy = EnumC25952CKy.COLUMN_REVERSE;
                                    break;
                                } else {
                                    enumC25952CKy = EnumC25952CKy.ROW;
                                    break;
                                }
                            case -1354837162:
                                if (str5.equals("column")) {
                                    enumC25952CKy = EnumC25952CKy.COLUMN;
                                    break;
                                }
                                break;
                            case -207799939:
                                if (str5.equals("row_reverse")) {
                                    enumC25952CKy = EnumC25952CKy.ROW_REVERSE;
                                    break;
                                }
                                break;
                        }
                        if (enumC25952CKy != C22740Aqo.A04) {
                            C22740Aqo.A00(c22740Aqo, 2);
                            fArr3 = c22740Aqo.A01;
                            int i10 = c22740Aqo.A00;
                            i6 = i10 + 1;
                            c22740Aqo.A00 = i6;
                            fArr3[i10] = 1.0f;
                            c22740Aqo.A00 = i6 + 1;
                            iOrdinal = enumC25952CKy.mIntValue;
                            fArr3[i6] = iOrdinal;
                        }
                    } else if (iKeyAt == 42) {
                        String str6 = (String) objA01;
                        String string3 = htz.getString(36);
                        boolean z3 = string3 != null && (string3.equals("auto") || string3.equals("space_between") || string3.equals("space_around"));
                        switch (str6.hashCode()) {
                            case 3657802:
                                if (!str6.equals("wrap") || z3) {
                                    enumC25937CKj = EnumC25937CKj.NO_WRAP;
                                    break;
                                } else {
                                    enumC25937CKj = EnumC25937CKj.WRAP;
                                    break;
                                }
                            case 491642861:
                                if (str6.equals("wrap_reverse")) {
                                    enumC25937CKj = EnumC25937CKj.WRAP_REVERSE;
                                    break;
                                }
                                break;
                        }
                        if (enumC25937CKj != C22740Aqo.A06) {
                            C22740Aqo.A00(c22740Aqo, 2);
                            fArr3 = c22740Aqo.A01;
                            int i11 = c22740Aqo.A00;
                            i6 = i11 + 1;
                            c22740Aqo.A00 = i6;
                            fArr3[i11] = 5.0f;
                            c22740Aqo.A00 = i6 + 1;
                            iOrdinal = enumC25937CKj.mIntValue;
                            fArr3[i6] = iOrdinal;
                        }
                    } else if (iKeyAt == 44) {
                        String str7 = (String) objA01;
                        switch (str7.hashCode()) {
                            case -1364013995:
                                if (str7.equals("center")) {
                                    cld = CLD.CENTER;
                                    break;
                                } else {
                                    cld = CLD.FLEX_START;
                                    break;
                                }
                            case -932331738:
                                if (str7.equals("space_around")) {
                                    cld = CLD.SPACE_AROUND;
                                    break;
                                }
                                break;
                            case -814425728:
                                if (str7.equals("space_evenly")) {
                                    cld = CLD.SPACE_EVENLY;
                                    break;
                                }
                                break;
                            case 1682480591:
                                if (str7.equals("space_between")) {
                                    cld = CLD.SPACE_BETWEEN;
                                    break;
                                }
                                break;
                            case 1744442261:
                                if (str7.equals("flex_end")) {
                                    cld = CLD.FLEX_END;
                                    break;
                                }
                                break;
                        }
                        if (cld != C22740Aqo.A05) {
                            C22740Aqo.A00(c22740Aqo, 2);
                            fArr3 = c22740Aqo.A01;
                            int i12 = c22740Aqo.A00;
                            i6 = i12 + 1;
                            c22740Aqo.A00 = i6;
                            fArr3[i12] = 2.0f;
                            c22740Aqo.A00 = i6 + 1;
                            iOrdinal = cld.mIntValue;
                            fArr3[i6] = iOrdinal;
                        }
                    }
                }
                i7++;
            }
            if (!z2) {
                EnumC25936CKi enumC25936CKi = EnumC25936CKi.RTL;
                C22740Aqo.A00(c22740Aqo, 2);
                float[] fArr4 = c22740Aqo.A01;
                int i13 = c22740Aqo.A00;
                int i14 = i13 + 1;
                c22740Aqo.A00 = i14;
                fArr4[i13] = 0.0f;
                c22740Aqo.A00 = i14 + 1;
                fArr4[i14] = enumC25936CKi.mIntValue;
            }
            if (htzA03 != null) {
                SparseArray sparseArray3 = htzA03.A06;
                int size3 = sparseArray3.size();
                SparseArray sparseArray4 = (SparseArray) htzA03.A07.A00();
                int size4 = sparseArray4.size() + size3;
                int i15 = 0;
                while (i15 < size4) {
                    int iKeyAt2 = i15 <= size3 + (-1) ? sparseArray3.keyAt(i15) : sparseArray4.keyAt(i15 - size3);
                    Object objA012 = HTZ.A01(htzA03, iKeyAt2);
                    if (objA012 != null) {
                        switch (iKeyAt2) {
                            case 55:
                                num5 = C0RG.A0N;
                                str = (String) objA012;
                                try {
                                    C24750yX.A0G(str, 0);
                                    if (!str.endsWith("%")) {
                                        fA02 = AbstractC22737Aql.A01(str);
                                        if (Float.compare(fA02, Float.NaN) != 0) {
                                            C22740Aqo.A00(c22740Aqo, 3);
                                            fArr2 = c22740Aqo.A01;
                                            int i16 = c22740Aqo.A00;
                                            int i17 = i16 + 1;
                                            c22740Aqo.A00 = i17;
                                            fArr2[i16] = 8.0f;
                                            i5 = i17 + 1;
                                            c22740Aqo.A00 = i5;
                                            fArr2[i17] = C22741Aqp.A02(num5);
                                            c22740Aqo.A00 = i5 + 1;
                                            fArr2[i5] = fA02;
                                            break;
                                        } else {
                                            break;
                                        }
                                    } else {
                                        fA02 = AbstractC22737Aql.A02(str);
                                        if (Float.compare(fA02, Float.NaN) == 0) {
                                            break;
                                        } else {
                                            C22740Aqo.A00(c22740Aqo, 3);
                                            fArr2 = c22740Aqo.A01;
                                            int i18 = c22740Aqo.A00;
                                            int i19 = i18 + 1;
                                            c22740Aqo.A00 = i19;
                                            fArr2[i18] = 7.0f;
                                            i5 = i19 + 1;
                                            c22740Aqo.A00 = i5;
                                            fArr2[i19] = C22741Aqp.A02(num5);
                                            c22740Aqo.A00 = i5 + 1;
                                            fArr2[i5] = fA02;
                                        }
                                    }
                                } catch (C39712Ith e) {
                                    AbstractC36971HgL.A00(null, "BloksFlexLayoutProvider", "Error parsing padding value", e);
                                    break;
                                }
                            case C0251MC.android_payment.__CONFIG__ /* 56 */:
                                num5 = z2 ? C0RG.A0C : C0RG.A00;
                                str = (String) objA012;
                                C24750yX.A0G(str, 0);
                                if (!str.endsWith("%")) {
                                }
                                break;
                            case 59:
                                if (z2) {
                                }
                                str = (String) objA012;
                                C24750yX.A0G(str, 0);
                                if (!str.endsWith("%")) {
                                }
                                break;
                            case 61:
                                num5 = C0RG.A01;
                                str = (String) objA012;
                                C24750yX.A0G(str, 0);
                                if (!str.endsWith("%")) {
                                }
                                break;
                        }
                    }
                    i15++;
                }
            }
            float[] fArrCopyOf = Arrays.copyOf(c22740Aqo.A01, c22740Aqo.A00);
            List<InterfaceC89304El> listA0J = htz.A0J();
            float[][] fArr5 = new float[listA0J.size()][];
            C22747Aqw[] c22747AqwArr = new C22747Aqw[listA0J.size()];
            int i20 = 0;
            boolean z4 = false;
            for (InterfaceC89304El interfaceC89304El : listA0J) {
                if (interfaceC89304El instanceof HTZ) {
                    HTZ htz2 = (HTZ) interfaceC89304El;
                    if (htz2.A05 != 13320 || (string = htz2.getString(49)) == null || !string.equals("gone")) {
                    }
                }
                HTZ htzA032 = C22741Aqp.A03(interfaceC89304El);
                if (htzA032 != null) {
                    c22742Aqq = new C22742Aqq();
                    if (htzA032.getString(62) == null || !htzA032.getString(62).equals("absolute")) {
                        z = false;
                    } else {
                        z = true;
                        EnumC25934CKg enumC25934CKg = EnumC25934CKg.ABSOLUTE;
                        C22742Aqq.A00(c22742Aqq, 2);
                        float[] fArr6 = c22742Aqq.A01;
                        int i21 = c22742Aqq.A00;
                        int i22 = i21 + 1;
                        c22742Aqq.A00 = i22;
                        fArr6[i21] = 21.0f;
                        c22742Aqq.A00 = i22 + 1;
                        fArr6[i22] = enumC25934CKg.mIntValue;
                    }
                    if (z2) {
                        num = C0RG.A00;
                        num4 = num;
                        num3 = C0RG.A0C;
                        num2 = num3;
                    } else {
                        num = C0RG.A0C;
                        num2 = num;
                        num3 = C0RG.A00;
                        num4 = num3;
                    }
                    SparseArray sparseArray5 = htzA032.A06;
                    int size5 = sparseArray5.size();
                    SparseArray sparseArray6 = (SparseArray) htzA032.A07.A00();
                    int size6 = sparseArray6.size() + size5;
                    int i23 = 0;
                    while (i23 < size6) {
                        int iKeyAt3 = i23 <= size5 + (-1) ? sparseArray5.keyAt(i23) : sparseArray6.keyAt(i23 - size5);
                        Object objA013 = HTZ.A01(htzA032, iKeyAt3);
                        if (objA013 != null) {
                            if (iKeyAt3 == 35) {
                                String str8 = (String) objA013;
                                switch (str8.hashCode()) {
                                    case -1881872635:
                                        if (str8.equals("stretch")) {
                                            ck2 = CK2.STRETCH;
                                            break;
                                        } else {
                                            ck2 = CK2.AUTO;
                                            break;
                                        }
                                    case -1720785339:
                                        if (str8.equals("baseline")) {
                                            ck2 = CK2.BASELINE;
                                            break;
                                        }
                                        break;
                                    case -1364013995:
                                        if (str8.equals("center")) {
                                            ck2 = CK2.CENTER;
                                            break;
                                        }
                                        break;
                                    case 1384876188:
                                        if (str8.equals("flex_start")) {
                                            ck2 = CK2.FLEX_START;
                                            break;
                                        }
                                        break;
                                    case 1744442261:
                                        if (str8.equals("flex_end")) {
                                            ck2 = CK2.FLEX_END;
                                            break;
                                        }
                                        break;
                                }
                                if (ck2 != C22742Aqq.A02) {
                                    C22742Aqq.A00(c22742Aqq, 2);
                                    float[] fArr7 = c22742Aqq.A01;
                                    int i24 = c22742Aqq.A00;
                                    int i25 = i24 + 1;
                                    c22742Aqq.A00 = i25;
                                    fArr7[i24] = 20.0f;
                                    c22742Aqq.A00 = i25 + 1;
                                    fArr7[i25] = ck2.ordinal();
                                }
                            } else if (iKeyAt3 == 36) {
                                fFloatValue = ((Number) objA013).floatValue();
                                if (!C22742Aqq.A01(fFloatValue)) {
                                    C22742Aqq.A00(c22742Aqq, 2);
                                    fArr = c22742Aqq.A01;
                                    i3 = c22742Aqq.A00;
                                    i4 = i3 + 1;
                                    c22742Aqq.A00 = i4;
                                    f = 22.0f;
                                    fArr[i3] = f;
                                    c22742Aqq.A00 = i4 + 1;
                                    fArr[i4] = fFloatValue;
                                }
                            } else if (iKeyAt3 != 38) {
                                if (iKeyAt3 != 63) {
                                    switch (iKeyAt3) {
                                        case C0424R.styleable.mapbox_MapView_mapbox_uiRotateGestures /* 40 */:
                                            if (z) {
                                                C22741Aqp.A05(c22742Aqq, num3, (String) objA013);
                                                break;
                                            } else {
                                                AbstractC36971HgL.A02("BloksFlexLayoutProvider", "Ignoring 'end' value since 'position' is not 'absolute'");
                                                break;
                                            }
                                        case C0424R.styleable.mapbox_MapView_mapbox_uiScrollGestures /* 41 */:
                                            fFloatValue = ((Number) objA013).floatValue();
                                            if (fFloatValue != 0.0f) {
                                                C22742Aqq.A00(c22742Aqq, 2);
                                                fArr = c22742Aqq.A01;
                                                i3 = c22742Aqq.A00;
                                                i4 = i3 + 1;
                                                c22742Aqq.A00 = i4;
                                                f = 1.0f;
                                                fArr[i3] = f;
                                                c22742Aqq.A00 = i4 + 1;
                                                fArr[i4] = fFloatValue;
                                                break;
                                            } else {
                                                break;
                                            }
                                        case C0424R.styleable.mapbox_MapView_mapbox_uiTiltGestures /* 42 */:
                                            String str9 = (String) objA013;
                                            C24750yX.A0G(str9, 0);
                                            if (str9.endsWith("%")) {
                                                fFloatValue = AbstractC22737Aql.A01(str9);
                                                if (C22742Aqq.A01(fFloatValue)) {
                                                    break;
                                                } else {
                                                    C22742Aqq.A00(c22742Aqq, 2);
                                                    fArr = c22742Aqq.A01;
                                                    i3 = c22742Aqq.A00;
                                                    i4 = i3 + 1;
                                                    c22742Aqq.A00 = i4;
                                                    f = 14.0f;
                                                    fArr[i3] = f;
                                                    c22742Aqq.A00 = i4 + 1;
                                                    fArr[i4] = fFloatValue;
                                                    break;
                                                }
                                            } else if (str9.equals("auto")) {
                                                break;
                                            } else {
                                                fFloatValue = AbstractC22737Aql.A02(str9);
                                                if (C22742Aqq.A01(fFloatValue)) {
                                                    break;
                                                } else {
                                                    C22742Aqq.A00(c22742Aqq, 2);
                                                    fArr = c22742Aqq.A01;
                                                    i3 = c22742Aqq.A00;
                                                    i4 = i3 + 1;
                                                    c22742Aqq.A00 = i4;
                                                    f = 13.0f;
                                                    fArr[i3] = f;
                                                    c22742Aqq.A00 = i4 + 1;
                                                    fArr[i4] = fFloatValue;
                                                }
                                            }
                                        case C0424R.styleable.mapbox_MapView_mapbox_uiZoomGestures /* 43 */:
                                            if (z) {
                                                C22741Aqp.A05(c22742Aqq, num4, (String) objA013);
                                                break;
                                            } else {
                                                AbstractC36971HgL.A02("BloksFlexLayoutProvider", "Ignoring 'left' value since 'position' is not 'absolute'");
                                                break;
                                            }
                                        case 44:
                                            C22741Aqp.A04(c22742Aqq, C0RG.A0N, (String) objA013);
                                            break;
                                        case 45:
                                            C22741Aqp.A04(c22742Aqq, num3, (String) objA013);
                                            break;
                                        case 46:
                                            C22741Aqp.A04(c22742Aqq, num4, (String) objA013);
                                            break;
                                        default:
                                            switch (iKeyAt3) {
                                                case ReportFieldString.DEFAULT_STRING_FIELD_LENGTH /* 48 */:
                                                    C22741Aqp.A04(c22742Aqq, num2, (String) objA013);
                                                    break;
                                                case 49:
                                                    C22741Aqp.A04(c22742Aqq, num, (String) objA013);
                                                    break;
                                                case UnopenedContentPillController.PILL_APPEAR_ANIMATION_START_DIP /* 50 */:
                                                    C22741Aqp.A04(c22742Aqq, C0RG.A01, (String) objA013);
                                                    break;
                                                case 51:
                                                    String str10 = (String) objA013;
                                                    C24750yX.A0G(str10, 0);
                                                    if (str10.endsWith("%")) {
                                                        fFloatValue = AbstractC22737Aql.A01(str10);
                                                        if (C22742Aqq.A01(fFloatValue)) {
                                                            break;
                                                        } else {
                                                            C22742Aqq.A00(c22742Aqq, 2);
                                                            fArr = c22742Aqq.A01;
                                                            i3 = c22742Aqq.A00;
                                                            i4 = i3 + 1;
                                                            c22742Aqq.A00 = i4;
                                                            f = 19.0f;
                                                            fArr[i3] = f;
                                                            c22742Aqq.A00 = i4 + 1;
                                                            fArr[i4] = fFloatValue;
                                                            break;
                                                        }
                                                    } else {
                                                        fFloatValue = AbstractC22737Aql.A02(str10);
                                                        if (C22742Aqq.A01(fFloatValue)) {
                                                            break;
                                                        } else {
                                                            C22742Aqq.A00(c22742Aqq, 2);
                                                            fArr = c22742Aqq.A01;
                                                            i3 = c22742Aqq.A00;
                                                            i4 = i3 + 1;
                                                            c22742Aqq.A00 = i4;
                                                            f = 18.0f;
                                                            fArr[i3] = f;
                                                            c22742Aqq.A00 = i4 + 1;
                                                            fArr[i4] = fFloatValue;
                                                        }
                                                    }
                                                case 52:
                                                    String str11 = (String) objA013;
                                                    C24750yX.A0G(str11, 0);
                                                    if (str11.endsWith("%")) {
                                                        fFloatValue = AbstractC22737Aql.A01(str11);
                                                        if (C22742Aqq.A01(fFloatValue)) {
                                                            break;
                                                        } else {
                                                            C22742Aqq.A00(c22742Aqq, 2);
                                                            fArr = c22742Aqq.A01;
                                                            i3 = c22742Aqq.A00;
                                                            i4 = i3 + 1;
                                                            c22742Aqq.A00 = i4;
                                                            f = 12.0f;
                                                            fArr[i3] = f;
                                                            c22742Aqq.A00 = i4 + 1;
                                                            fArr[i4] = fFloatValue;
                                                            break;
                                                        }
                                                    } else {
                                                        fFloatValue = AbstractC22737Aql.A02(str11);
                                                        if (C22742Aqq.A01(fFloatValue)) {
                                                            break;
                                                        } else {
                                                            C22742Aqq.A00(c22742Aqq, 2);
                                                            fArr = c22742Aqq.A01;
                                                            i3 = c22742Aqq.A00;
                                                            i4 = i3 + 1;
                                                            c22742Aqq.A00 = i4;
                                                            f = 11.0f;
                                                            fArr[i3] = f;
                                                            c22742Aqq.A00 = i4 + 1;
                                                            fArr[i4] = fFloatValue;
                                                        }
                                                    }
                                                case 53:
                                                    String str12 = (String) objA013;
                                                    C24750yX.A0G(str12, 0);
                                                    if (str12.endsWith("%")) {
                                                        fFloatValue = AbstractC22737Aql.A01(str12);
                                                        if (C22742Aqq.A01(fFloatValue)) {
                                                            break;
                                                        } else {
                                                            C22742Aqq.A00(c22742Aqq, 2);
                                                            fArr = c22742Aqq.A01;
                                                            i3 = c22742Aqq.A00;
                                                            i4 = i3 + 1;
                                                            c22742Aqq.A00 = i4;
                                                            f = 17.0f;
                                                            fArr[i3] = f;
                                                            c22742Aqq.A00 = i4 + 1;
                                                            fArr[i4] = fFloatValue;
                                                            break;
                                                        }
                                                    } else {
                                                        fFloatValue = AbstractC22737Aql.A02(str12);
                                                        if (C22742Aqq.A01(fFloatValue)) {
                                                            break;
                                                        } else {
                                                            C22742Aqq.A00(c22742Aqq, 2);
                                                            fArr = c22742Aqq.A01;
                                                            i3 = c22742Aqq.A00;
                                                            i4 = i3 + 1;
                                                            c22742Aqq.A00 = i4;
                                                            f = 16.0f;
                                                            fArr[i3] = f;
                                                            c22742Aqq.A00 = i4 + 1;
                                                            fArr[i4] = fFloatValue;
                                                        }
                                                    }
                                                case 54:
                                                    String str13 = (String) objA013;
                                                    C24750yX.A0G(str13, 0);
                                                    if (str13.endsWith("%")) {
                                                        fFloatValue = AbstractC22737Aql.A01(str13);
                                                        if (C22742Aqq.A01(fFloatValue)) {
                                                            break;
                                                        } else {
                                                            C22742Aqq.A00(c22742Aqq, 2);
                                                            fArr = c22742Aqq.A01;
                                                            i3 = c22742Aqq.A00;
                                                            i4 = i3 + 1;
                                                            c22742Aqq.A00 = i4;
                                                            f = 10.0f;
                                                            fArr[i3] = f;
                                                            c22742Aqq.A00 = i4 + 1;
                                                            fArr[i4] = fFloatValue;
                                                            break;
                                                        }
                                                    } else {
                                                        fFloatValue = AbstractC22737Aql.A02(str13);
                                                        if (C22742Aqq.A01(fFloatValue)) {
                                                            break;
                                                        } else {
                                                            C22742Aqq.A00(c22742Aqq, 2);
                                                            fArr = c22742Aqq.A01;
                                                            i3 = c22742Aqq.A00;
                                                            i4 = i3 + 1;
                                                            c22742Aqq.A00 = i4;
                                                            f = 9.0f;
                                                            fArr[i3] = f;
                                                            c22742Aqq.A00 = i4 + 1;
                                                            fArr[i4] = fFloatValue;
                                                        }
                                                    }
                                                default:
                                                    switch (iKeyAt3) {
                                                        case 65:
                                                            fFloatValue = ((Number) objA013).floatValue();
                                                            if (fFloatValue != 1.0f) {
                                                                C22742Aqq.A00(c22742Aqq, 2);
                                                                fArr = c22742Aqq.A01;
                                                                i3 = c22742Aqq.A00;
                                                                i4 = i3 + 1;
                                                                c22742Aqq.A00 = i4;
                                                                f = 2.0f;
                                                                fArr[i3] = f;
                                                                c22742Aqq.A00 = i4 + 1;
                                                                fArr[i4] = fFloatValue;
                                                                break;
                                                            } else {
                                                                break;
                                                            }
                                                        case 66:
                                                            if (z) {
                                                                C22741Aqp.A05(c22742Aqq, num, (String) objA013);
                                                                break;
                                                            } else {
                                                                AbstractC36971HgL.A02("BloksFlexLayoutProvider", "Ignoring 'start' value since 'position' is not 'absolute'");
                                                                break;
                                                            }
                                                        case 67:
                                                            if (z) {
                                                                C22741Aqp.A05(c22742Aqq, C0RG.A01, (String) objA013);
                                                                break;
                                                            } else {
                                                                AbstractC36971HgL.A02("BloksFlexLayoutProvider", "Ignoring 'top' value since 'position' is not 'absolute'");
                                                                break;
                                                            }
                                                        case 68:
                                                            try {
                                                                String str14 = (String) objA013;
                                                                C24750yX.A0G(str14, 0);
                                                                if (str14.endsWith("%")) {
                                                                    fFloatValue = AbstractC22737Aql.A01(str14);
                                                                    if (C22742Aqq.A01(fFloatValue)) {
                                                                        break;
                                                                    } else {
                                                                        C22742Aqq.A00(c22742Aqq, 2);
                                                                        fArr = c22742Aqq.A01;
                                                                        i3 = c22742Aqq.A00;
                                                                        i4 = i3 + 1;
                                                                        c22742Aqq.A00 = i4;
                                                                        f = 7.0f;
                                                                        fArr[i3] = f;
                                                                        c22742Aqq.A00 = i4 + 1;
                                                                        fArr[i4] = fFloatValue;
                                                                        break;
                                                                    }
                                                                } else if (str14.equals("auto")) {
                                                                    break;
                                                                } else {
                                                                    fFloatValue = AbstractC22737Aql.A02(str14);
                                                                    if (C22742Aqq.A01(fFloatValue)) {
                                                                        break;
                                                                    } else {
                                                                        C22742Aqq.A00(c22742Aqq, 2);
                                                                        fArr = c22742Aqq.A01;
                                                                        i3 = c22742Aqq.A00;
                                                                        i4 = i3 + 1;
                                                                        c22742Aqq.A00 = i4;
                                                                        f = 6.0f;
                                                                        fArr[i3] = f;
                                                                        c22742Aqq.A00 = i4 + 1;
                                                                        fArr[i4] = fFloatValue;
                                                                    }
                                                                }
                                                            } catch (C39712Ith e2) {
                                                                AbstractC36971HgL.A00(null, "BloksFlexLayoutProvider", "Error parsing flexbox style value", e2);
                                                                break;
                                                            }
                                                    }
                                                    break;
                                            }
                                            break;
                                    }
                                } else if (z) {
                                    C22741Aqp.A05(c22742Aqq, num2, (String) objA013);
                                } else {
                                    AbstractC36971HgL.A02("BloksFlexLayoutProvider", "Ignoring 'right' value since 'position' is not 'absolute'");
                                }
                            } else if (z) {
                                C22741Aqp.A05(c22742Aqq, C0RG.A0N, (String) objA013);
                            } else {
                                AbstractC36971HgL.A02("BloksFlexLayoutProvider", "Ignoring 'bottom' value since 'position' is not 'absolute'");
                            }
                        }
                        i23++;
                    }
                } else {
                    c22742Aqq = C22741Aqp.A00;
                }
                fArr5[i20] = Arrays.copyOf(c22742Aqq.A01, c22742Aqq.A00);
                c22747AqwArr[i20] = new C22747Aqw(new C22746Aqv(c22741Aqp, c49632Go, interfaceC89304El, z2));
                HTZ htzA033 = C22741Aqp.A03(interfaceC89304El);
                if (htzA033 != null && htzA033.getInt(81, 0) != 0) {
                    z4 = true;
                }
                i20++;
            }
            if (listA0J.size() > i20) {
                fArr5 = (float[][]) Arrays.copyOf(fArr5, i20);
                c22747AqwArr = (C22747Aqw[]) Arrays.copyOf(c22747AqwArr, i20);
            }
            Integer[] numArr = null;
            if (z4) {
                numArr = new Integer[i20];
                for (int i26 = 0; i26 < i20; i26++) {
                    numArr[i26] = Integer.valueOf(i26);
                }
                Arrays.sort(numArr, new C22903Atb(c22741Aqp, listA0J, 5));
            }
            float[] fArrA01 = AbstractC22744Aqs.A01(i2);
            float[] fArrA012 = AbstractC22744Aqs.A01(i);
            float f2 = fArrA01[1];
            float f3 = fArrA012[1];
            HTZ htzA034 = C22741Aqp.A03(htz);
            float[] fArr8 = htzA034 == null ? null : new float[]{C22741Aqp.A00(htzA034, f2, 68, true), C22741Aqp.A00(htzA034, f3, 42, true), C22741Aqp.A00(htzA034, f2, 54, false), C22741Aqp.A00(htzA034, f3, 53, false), C22741Aqp.A00(htzA034, f2, 52, false), C22741Aqp.A00(htzA034, f3, 51, false)};
            if (fArr8 != null) {
                fArrA01 = AbstractC22744Aqs.A00(fArr8[0], fArr8[2], fArr8[4], fArrA01[0], fArrA01[1]);
                fArrA012 = AbstractC22744Aqs.A00(fArr8[1], fArr8[3], fArr8[5], fArrA012[0], fArrA012[1]);
            }
            float f4 = fArrA01[0];
            float f5 = fArrA01[1];
            float f6 = fArrA012[0];
            float f7 = fArrA012[1];
            LayoutOutput layoutOutput = new LayoutOutput(fArr5.length);
            FlexLayoutNative.jni_calculateLayout(fArrCopyOf, fArr5, f4, f5, f6, f7, f5, f7, layoutOutput, new C22745Aqu(layoutOutput, c22747AqwArr));
            c22748Aqx = new C22748Aqx(layoutOutput, abstractC89014Dc, numArr);
        } else {
            c22748Aqx = AbstractC22744Aqs.A00;
        }
        C24750yX.A0C(c22748Aqx);
        return c22748Aqx;
    }

    public static InterfaceC44614KzY A0j(C49632Go c49632Go, AbstractC89014Dc abstractC89014Dc, HTZ htz, int i, int i2) {
        Object obj = c49632Go.A05;
        C06D.A02(obj);
        C118825ig c118825ig = (C118825ig) obj;
        ComponentTree componentTree = (ComponentTree) HYL.A06(htz, c118825ig);
        C06D.A02(componentTree);
        C41681s6 c41681s6 = componentTree.A0V;
        MigColorScheme migColorSchemeA0T = A0T(c118825ig);
        FbUserSession fbUserSessionA00 = AbstractC36939Hfp.A00(c118825ig);
        boolean zA1a = AbstractC22361AkM.A1a(fbUserSessionA00, c41681s6, c118825ig);
        boolean z = htz.getBoolean(35, false);
        boolean z2 = htz.getBoolean(38, zA1a);
        InterfaceC44543KyP interfaceC44543KyPA0A = htz.A0A();
        DFJ dfjA01 = interfaceC44543KyPA0A != null ? DFJ.A01(c118825ig, htz, interfaceC44543KyPA0A, 6) : null;
        C24055BZc c24055BZcA05 = C25417BwH.A05(c41681s6);
        c24055BZcA05.A2P(fbUserSessionA00);
        c24055BZcA05.A2R(z);
        c24055BZcA05.A2Q(migColorSchemeA0T);
        c24055BZcA05.A01.A00 = dfjA01;
        c24055BZcA05.A2E(dfjA01 != null);
        c24055BZcA05.A2M(z2);
        C25417BwH c25417BwHA2N = c24055BZcA05.A2N();
        C24750yX.A0C(c25417BwHA2N);
        C22749Aqz c22749AqzA02 = AbstractC36812Hdg.A02(c25417BwHA2N, componentTree, c49632Go, abstractC89014Dc, i2, i);
        C24750yX.A0F(c22749AqzA02);
        return c22749AqzA02;
    }

    public static InterfaceC44614KzY A0k(C49632Go c49632Go, AbstractC89014Dc abstractC89014Dc, HTZ htz, int i, int i2) {
        Object obj = c49632Go.A05;
        Preconditions.checkNotNull(obj);
        C118825ig c118825ig = (C118825ig) obj;
        Object objA06 = HYL.A06(htz, c118825ig);
        Preconditions.checkNotNull(objA06);
        Pair pair = (Pair) objA06;
        ComponentTree componentTree = (ComponentTree) pair.first;
        MigColorScheme migColorSchemeA0T = A0T(c118825ig);
        Preconditions.checkNotNull(objA06);
        C57162hE c57162hE = (C57162hE) pair.second;
        C41681s6 c41681s6 = componentTree.A0V;
        HTZ htzA08 = htz.A08();
        Preconditions.checkNotNull(htzA08);
        AbstractC272018e.A05(147602);
        FbUserSession fbUserSessionA00 = AbstractC36939Hfp.A00(c118825ig);
        C24750yX.A0G(c118825ig, 0);
        InterfaceC44480KxM interfaceC44480KxM = c118825ig.A02;
        C24750yX.A0K(interfaceC44480KxM, AbstractC44809L6o.A00(25));
        C26T c26tA0I = A0I(((LD7) interfaceC44480KxM).A02, fbUserSessionA00, c41681s6, migColorSchemeA0T, c118825ig, htzA08, htz);
        C26u c26uA01 = C26D.A01(c41681s6, null, 0);
        c26uA01.A1m(c57162hE);
        C22749Aqz c22749AqzA02 = AbstractC36812Hdg.A02(AbstractC165607oQ.A0X(c26uA01, c26tA0I), componentTree, c49632Go, abstractC89014Dc, i2, i);
        C24750yX.A0F(c22749AqzA02);
        return c22749AqzA02;
    }

    public static InterfaceC44614KzY A0l(C49632Go c49632Go, AbstractC89014Dc abstractC89014Dc, HTZ htz, int i, int i2) {
        HTZ htz2 = (HTZ) HTZ.A01(htz, 35);
        if (htz2 == null) {
            throw AnonymousClass001.A0P("PTR container has no child");
        }
        C36667HbG c36667HbGA0y = A0y(c49632Go, htz2, i2, i);
        int iA01 = View.MeasureSpec.getMode(i2) == 0 ? c36667HbGA0y.A01.A01() : View.MeasureSpec.getSize(i2);
        int iA00 = View.MeasureSpec.getMode(i) == 0 ? c36667HbGA0y.A01.A00() : View.MeasureSpec.getSize(i);
        return new C22749Aqz(abstractC89014Dc, c36667HbGA0y.A01, new int[]{iA01, iA00}[0], iA00);
    }

    public static InterfaceC44614KzY A0m(C49632Go c49632Go, AbstractC89014Dc abstractC89014Dc, HTZ htz, int i, int i2) {
        Object obj = c49632Go.A05;
        Preconditions.checkNotNull(obj);
        C118825ig c118825ig = (C118825ig) obj;
        Object objA06 = HYL.A06(htz, c118825ig);
        Preconditions.checkNotNull(objA06);
        C28537DcR c28537DcR = (C28537DcR) objA06;
        ComponentTree componentTree = c28537DcR.A01;
        MigColorScheme migColorSchemeA0T = A0T(c118825ig);
        AbstractC272018e.A05(147602);
        C57162hE c57162hE = c28537DcR.A02;
        HTZ htzB0l = htz.B0l(44);
        Preconditions.checkNotNull(htzB0l);
        Preconditions.checkNotNull(htzB0l);
        C41681s6 c41681s6 = componentTree.A0V;
        C24750yX.A0G(c118825ig, 0);
        InterfaceC44480KxM interfaceC44480KxM = c118825ig.A02;
        C24750yX.A0K(interfaceC44480KxM, AbstractC44809L6o.A00(25));
        C22749Aqz c22749AqzA02 = AbstractC36812Hdg.A02(A0S(((LD7) interfaceC44480KxM).A02, c41681s6, c57162hE, migColorSchemeA0T, c118825ig, htzB0l, htz, false).A2N(), componentTree, c49632Go, abstractC89014Dc, i2, i);
        C24750yX.A0F(c22749AqzA02);
        return c22749AqzA02;
    }

    public static InterfaceC44614KzY A0n(C49632Go c49632Go, AbstractC89014Dc abstractC89014Dc, HTZ htz, int i, int i2) {
        Object obj = c49632Go.A05;
        Preconditions.checkNotNull(obj);
        C118825ig c118825ig = (C118825ig) obj;
        Pair pair = (Pair) HYL.A07(htz, c118825ig);
        ComponentTree componentTree = (ComponentTree) pair.first;
        MigColorScheme migColorSchemeA0T = A0T(c118825ig);
        AbstractC272018e.A05(147602);
        C57162hE c57162hE = (C57162hE) pair.second;
        HTZ htzA08 = htz.A08();
        Preconditions.checkNotNull(htzA08);
        C41681s6 c41681s6 = componentTree.A0V;
        C24750yX.A0G(c118825ig, 0);
        InterfaceC44480KxM interfaceC44480KxM = c118825ig.A02;
        C24750yX.A0K(interfaceC44480KxM, AbstractC44809L6o.A00(25));
        C22749Aqz c22749AqzA02 = AbstractC36812Hdg.A02(A0R(((LD7) interfaceC44480KxM).A02, c41681s6, c57162hE, migColorSchemeA0T, c118825ig, htzA08, htz, false).A2N(), componentTree, c49632Go, abstractC89014Dc, i2, i);
        C24750yX.A0F(c22749AqzA02);
        return c22749AqzA02;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:322:0x01f0 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:332:0x0051 A[SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r1v1, types: [X.DBB] */
    /* JADX WARN: Type inference failed for: r8v1, types: [java.lang.CharSequence] */
    /* JADX WARN: Type inference failed for: r8v2 */
    /* JADX WARN: Type inference failed for: r8v4, types: [android.text.SpannableStringBuilder] */
    /* JADX WARN: Type inference failed for: r8v5 */
    /* JADX WARN: Type inference failed for: r8v9 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static InterfaceC44614KzY A0o(C49632Go c49632Go, AbstractC89014Dc abstractC89014Dc, HTZ htz, int i, int i2) {
        ?? spannableStringBuilder;
        Object obj = c49632Go.A05;
        C06D.A02(obj);
        C118825ig c118825ig = (C118825ig) obj;
        ComponentTree componentTree = (ComponentTree) HYL.A06(htz, c118825ig);
        C06D.A02(componentTree);
        C41681s6 c41681s6 = componentTree.A0V;
        MigColorScheme migColorSchemeA0T = A0T(c118825ig);
        C51982Sb c51982Sb = D1Z.A00;
        C24750yX.A0I(c41681s6, c118825ig);
        ?? A002 = AbstractC22358AkJ.A0k().A00(c41681s6, migColorSchemeA0T);
        A002.A00 = D1Z.A00;
        HTZ htzB0l = htz.B0l(38);
        if (htzB0l != null) {
            DBB.A08(A002, new C1087959a(c118825ig, htzB0l, null));
        }
        List listAeZ = htz.AeZ(35);
        C24750yX.A0C(listAeZ);
        Iterator it = listAeZ.iterator();
        while (it.hasNext()) {
            HTZ htzA0s = AbstractC22358AkJ.A0s(it);
            C24750yX.A0G(htzA0s, 3);
            if (htzA0s.A05 != 15906) {
                throw C18N.A0k();
            }
            String strA0G = htzA0s.A0G();
            if (strA0G != null && strA0G.length() != 0) {
                A002.A0M(strA0G);
            }
            List listAeZ2 = htzA0s.AeZ(35);
            C24750yX.A0C(listAeZ2);
            Iterator it2 = listAeZ2.iterator();
            while (it2.hasNext()) {
                HTZ htzA0s2 = AbstractC22358AkJ.A0s(it2);
                C24750yX.A0G(htzA0s2, 2);
                if (htzA0s2.A05 != 15905) {
                    throw C18N.A0k();
                }
                HTZ htzB0l2 = htzA0s2.B0l(35);
                if (htzB0l2 == null) {
                    throw AnonymousClass001.A0O();
                }
                int i3 = htzB0l2.A05;
                if (i3 == 15904) {
                    HTZ htzB0l3 = htzB0l2.B0l(40);
                    if (htzB0l3 == null) {
                        throw AnonymousClass001.A0O();
                    }
                    int i4 = htzB0l3.A05;
                    if (i4 != 15938) {
                        switch (i4) {
                            case 15901:
                                boolean z = htzB0l3.getBoolean(35, false);
                                InterfaceC44543KyP interfaceC44543KyPA0C = htzB0l3.A0C();
                                String strA0H = htzB0l2.A0H();
                                if (strA0H == null) {
                                    strA0H = "";
                                }
                                String strA0G2 = htzB0l2.A0G();
                                if (strA0G2 == null) {
                                    strA0G2 = "";
                                }
                                DBB.A02(A0O(migColorSchemeA0T, htzB0l2), A002, new C22959AuW(c118825ig, htzB0l3, interfaceC44543KyPA0C, 5), strA0G2, strA0H, 0L, A1A(htzB0l2), z);
                                break;
                            case 15902:
                                InterfaceC44543KyP interfaceC44543KyPA0C2 = htzB0l3.A0C();
                                boolean z2 = htzB0l3.getBoolean(35, false);
                                String strA0H2 = htzB0l2.A0H();
                                if (strA0H2 == null) {
                                    strA0H2 = "";
                                }
                                String strA0G3 = htzB0l2.A0G();
                                if (strA0G3 == null) {
                                    strA0G3 = "";
                                }
                                DBB.A08(A002, A002.A09(new C27378Ctr(AbstractC26531CfF.A00(A002.A02, z2), null, new C22959AuW(c118825ig, htzB0l3, interfaceC44543KyPA0C2, 4), null, CJ8.REGULAR, strA0H2, strA0G3, C0RG.A00, "android.widget.CompoundButton", null, 0L, A1A(htzB0l2), true, z2)));
                                break;
                            case 15903:
                                InterfaceC44543KyP interfaceC44543KyPA0C3 = htzB0l3.A0C();
                                boolean zA1A = A1A(htzB0l2);
                                String str = null;
                                C22959AuW c22959AuW = null;
                                String strA0H3 = htzB0l2.A0H();
                                if (strA0H3 == null) {
                                    strA0H3 = "";
                                }
                                String strA0G4 = htzB0l2.A0G();
                                if (strA0G4 == null) {
                                    strA0G4 = "";
                                }
                                String string = htzB0l2.getString(42);
                                CJ8 cj8 = (string != null && string.hashCode() == 1889227099 && string.equals("destructive_title")) ? CJ8.DESTRUCTIVE : CJ8.REGULAR;
                                String string2 = htzB0l2.getString(42);
                                Integer num = (string2 != null && string2.hashCode() == 522656309 && string2.equals("destructive_subtitle")) ? C0RG.A01 : C0RG.A00;
                                C24750yX.A0G(num, 0);
                                C109605Cd c109605CdA0O = A0O(migColorSchemeA0T, htzB0l2);
                                if (zA1A) {
                                    c22959AuW = new C22959AuW(c118825ig, htzB0l3, interfaceC44543KyPA0C3, 3);
                                    str = "android.widget.Button";
                                }
                                A002.A0F(new C27378Ctr(c109605CdA0O, null, c22959AuW, null, cj8, strA0H3, strA0G4, num, str, null, 0L, zA1A, false, false));
                                break;
                            default:
                                throw AbstractC10760Rg.A03("Unrecognized model style id: ", i4);
                        }
                    } else {
                        D1Z.A00(A002, htzB0l3);
                    }
                } else {
                    if (i3 != 15938) {
                        throw AnonymousClass001.A0L("Unrecognized list item type!");
                    }
                    D1Z.A00(A002, htzB0l2);
                }
            }
            HTZ htzB0l4 = htzA0s.B0l(38);
            if (htzB0l4 != null) {
                if (htzB0l4.A05 != 15910) {
                    throw C18N.A0k();
                }
                HTZ htzB0l5 = htzB0l4.B0l(35);
                if (htzB0l5 == null) {
                    throw AnonymousClass001.A0O();
                }
                int i5 = htzB0l5.A05;
                if (i5 == 15912) {
                    String strA0G5 = htzB0l5.A0G();
                    if (strA0G5 != null && strA0G5.length() != 0) {
                        List listAeZ3 = htzB0l5.AeZ(35);
                        C24750yX.A0C(listAeZ3);
                        int size = listAeZ3.size();
                        CharSequence[] charSequenceArr = new CharSequence[size];
                        for (int i6 = 0; i6 < size; i6++) {
                            HTZ htz2 = (HTZ) AbstractC93744aC.A0g(listAeZ3, i6);
                            String strA0G6 = htz2.A0G();
                            if (strA0G6 == null) {
                                throw AnonymousClass001.A0O();
                            }
                            InterfaceC44543KyP interfaceC44543KyPAnO = htz2.AnO(38);
                            EFW efwA0p = AbstractC165627oS.A0p();
                            SpannableStringBuilder spannableStringBuilderA0A = AbstractC165607oQ.A0A(strA0G6);
                            spannableStringBuilderA0A.setSpan(AbstractC22352AkD.A0h(C41681s6.A00(c41681s6), DFJ.A01(c118825ig, htz2, interfaceC44543KyPAnO, 8), migColorSchemeA0T, efwA0p), 0, strA0G6.length(), 33);
                            charSequenceArr[i6] = spannableStringBuilderA0A;
                        }
                        String strA01 = AbstractC22352AkD.A0y("%[0-9]\\$@").A01(strA0G5, "%s");
                        CharSequence[] charSequenceArr2 = (CharSequence[]) Arrays.copyOf(charSequenceArr, size);
                        if (AbstractC18130li.A0V(strA01, "%s", false)) {
                            int iA05 = AbstractC22353AkE.A05(C18O.A0w(strA01, "%s", 0), 1);
                            if (charSequenceArr2.length != iA05) {
                                throw AbstractC10760Rg.A03("Invalid number of arguments. Required: ", iA05);
                            }
                            spannableStringBuilder = new SpannableStringBuilder();
                            int i7 = 0;
                            while (AbstractC18130li.A0V(strA01, "%s", false)) {
                                spannableStringBuilder.append(C24750yX.A05(strA01, 0, AbstractC18130li.A08(strA01, "%s", 0, false)));
                                spannableStringBuilder.append(charSequenceArr2[i7]);
                                strA01 = AbstractC93734aB.A18(strA01, AbstractC18130li.A08(strA01, "%s", 0, false) + 2);
                                i7++;
                            }
                            if (strA01.length() > 0) {
                                spannableStringBuilder.append(strA01);
                            }
                            if (spannableStringBuilder.length() == 0) {
                                A002.A0L(spannableStringBuilder);
                            }
                        } else {
                            spannableStringBuilder = strA01;
                        }
                    }
                } else {
                    if (i5 != 15935) {
                        throw AbstractC10760Rg.A03("Unrecognized footer type with style id: ", i5);
                    }
                    spannableStringBuilder = htzB0l5.getString(35);
                }
                if (spannableStringBuilder != 0) {
                    if (spannableStringBuilder.length() == 0) {
                    }
                }
            }
        }
        C22749Aqz c22749AqzA02 = AbstractC36812Hdg.A02(A002.A0A(), componentTree, c49632Go, abstractC89014Dc, i2, i);
        C24750yX.A0F(c22749AqzA02);
        return c22749AqzA02;
    }

    public static InterfaceC44614KzY A0p(C49632Go c49632Go, AbstractC89014Dc abstractC89014Dc, HTZ htz, int i, int i2) {
        AbstractC36523HXa abstractC36523HXa;
        ArrayList arrayListA0t;
        DFJ dfjA01;
        Object obj = c49632Go.A05;
        if (obj == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        C118825ig c118825ig = (C118825ig) obj;
        Object objA06 = HYL.A06(htz, c118825ig);
        if (objA06 == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        ComponentTree componentTree = (ComponentTree) objA06;
        C41681s6 c41681s6 = componentTree.A0V;
        C24750yX.A0C(c41681s6);
        if (c118825ig == null || (abstractC36523HXa = (AbstractC36523HXa) c118825ig.A02) == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        MigColorScheme migColorScheme = abstractC36523HXa.A02.A01;
        String strA0G = htz.A0G();
        if (strA0G == null || AbstractC18130li.A0Q(strA0G)) {
            throw new IllegalArgumentException();
        }
        String string = htz.getString(44);
        List<HTZ> listAwH = htz.AwH(40);
        if (AbstractC165607oQ.A1a(listAwH)) {
            arrayListA0t = null;
        } else {
            arrayListA0t = AnonymousClass001.A0t();
            for (HTZ htz2 : listAwH) {
                C24750yX.A0G(htz2, 0);
                String strA0I = htz2.A0I();
                String string2 = htz2.getString(40);
                HTZ htzB0l = htz2.B0l(36);
                if (htzB0l == null) {
                    throw new IllegalArgumentException();
                }
                arrayListA0t.add(new BSR(A0H(AbstractC22357AkI.A11(htzB0l, "", 35)), C29V.A09, C29T.A0D, strA0I, string2, null));
            }
        }
        HTZ htzB0l2 = htz.B0l(38);
        if (htzB0l2 == null) {
            throw new IllegalArgumentException();
        }
        String strA0I2 = htzB0l2.A0I();
        String strA0G2 = htzB0l2.A0G();
        if (strA0I2 == null || strA0G2 == null) {
            throw new IllegalArgumentException();
        }
        C33291be c33291beA0Z = AbstractC22352AkD.A0Z();
        C44899LBa c44899LBa = C44899LBa.A01;
        String strA0G3 = null;
        c33291beA0Z.A00 = C24750yX.A03(AbstractC44900LBb.A01(AbstractC93734aB.A0F(strA0G2), false));
        c33291beA0Z.A01 = C24750yX.A03(AbstractC44900LBb.A01(AbstractC93734aB.A0F(strA0I2), false));
        CAa cAa = new CAa(null, null, null, (String) migColorScheme.CsK(c33291beA0Z.A00()));
        HTZ htzB0l3 = htz.B0l(42);
        if (htzB0l3 == null) {
            throw new IllegalArgumentException();
        }
        String strA0G4 = htzB0l3.A0G();
        InterfaceC44543KyP interfaceC44543KyPAnO = htzB0l3.AnO(35);
        DFJ dfjA012 = interfaceC44543KyPAnO == null ? null : DFJ.A01(c118825ig, htz, interfaceC44543KyPAnO, 2);
        HTZ htzB0l4 = htz.B0l(43);
        boolean zEquals = AbstractC22357AkI.A11(htz, "stacked", 35).equals("stacked");
        if (htzB0l4 != null) {
            strA0G3 = htzB0l4.A0G();
            InterfaceC44543KyP interfaceC44543KyPAnO2 = htzB0l4.AnO(35);
            dfjA01 = interfaceC44543KyPAnO2 == null ? null : DFJ.A01(c118825ig, htz, interfaceC44543KyPAnO2, 2);
        } else {
            dfjA01 = null;
        }
        if (strA0G4 == null) {
            throw new IllegalArgumentException();
        }
        BW5 bw5 = new BW5(new BT7(dfjA012, dfjA01, strA0G4, strA0G3, zEquals), cAa, string, null, strA0G, arrayListA0t, true, true);
        BZ5 bz5A05 = C25451Bwp.A05(c41681s6);
        bz5A05.A01.A01 = bw5;
        bz5A05.A2P(migColorScheme);
        C25451Bwp c25451BwpA2N = bz5A05.A2N();
        C24750yX.A0C(c25451BwpA2N);
        C22749Aqz c22749AqzA02 = AbstractC36812Hdg.A02(c25451BwpA2N, componentTree, c49632Go, abstractC89014Dc, i2, i);
        C24750yX.A0F(c22749AqzA02);
        return c22749AqzA02;
    }

    public static InterfaceC44614KzY A0q(C49632Go c49632Go, AbstractC89014Dc abstractC89014Dc, HTZ htz, int i, int i2) {
        HTZ htzB0l = htz.B0l(41);
        if (htzB0l == null) {
            throw AnonymousClass001.A0L("Server should have ensured that the Tooltip always has a child.");
        }
        Object obj = c49632Go.A05;
        if (obj == null) {
            throw C18N.A0j();
        }
        CZA cza = ((CX8) AbstractC22353AkE.A0s(htz, (C118825ig) obj)).A01;
        if (cza == null) {
            return new C22835AsT(htzB0l.AD9(c49632Go, i2, i), abstractC89014Dc);
        }
        int i3 = AbstractC44311x6.A00;
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec((int) Math.ceil(cza.A01.width()), Kaleidoscope.KS_CLASSIFY_ALLOW_STREAMING);
        RectF rectF = cza.A01;
        InterfaceC44614KzY interfaceC44614KzYAD9 = htzB0l.AD9(c49632Go, iMakeMeasureSpec, View.MeasureSpec.makeMeasureSpec((int) Math.ceil(rectF.height()), Kaleidoscope.KS_CLASSIFY_ALLOW_STREAMING));
        C24750yX.A0C(interfaceC44614KzYAD9);
        RectF rectF2 = cza.A02;
        return new C22835AsT(interfaceC44614KzYAD9, abstractC89014Dc, null, (int) Math.ceil(rectF2.width()), (int) Math.ceil(rectF2.height()), (int) rectF.left, (int) rectF.top);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:710:0x0850, code lost:
    
        if (r6.equals("search") == false) goto L704;
     */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:526:0x02f3  */
    /* JADX WARN: Removed duplicated region for block: B:704:0x0839  */
    /* JADX WARN: Removed duplicated region for block: B:706:0x0840  */
    /* JADX WARN: Removed duplicated region for block: B:709:0x084a  */
    /* JADX WARN: Removed duplicated region for block: B:712:0x0853  */
    /* JADX WARN: Removed duplicated region for block: B:715:0x085d  */
    /* JADX WARN: Removed duplicated region for block: B:718:0x0867  */
    /* JADX WARN: Removed duplicated region for block: B:721:0x0871  */
    /* JADX WARN: Type inference failed for: r4v100, types: [X.DUh, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v289, types: [X.KzY] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static InterfaceC44614KzY A0r(C49632Go c49632Go, AbstractC89014Dc abstractC89014Dc, HTZ htz, int i, int i2, int i3) {
        C2JK c2jk;
        C1GB c1gbA2N;
        ComponentTree componentTree;
        ComponentTree componentTree2;
        InterfaceC84623wX interfaceC84623wX;
        Integer numValueOf;
        ComponentTree componentTree3;
        String strA11;
        String str;
        C120685mW c120685mW;
        ImmutableList immutableListA00;
        HTZ htzB0l;
        HTZ htzB0l2;
        String strA0E;
        int measuredHeight;
        BZF bzfA05;
        String str2;
        C22749Aqz c22749AqzA02;
        switch (i3) {
            case 13447:
                Object obj = c49632Go.A05;
                Preconditions.checkNotNull(obj);
                C118825ig c118825ig = (C118825ig) obj;
                componentTree3 = (ComponentTree) HYL.A06(htz, c118825ig);
                Preconditions.checkNotNull(componentTree3);
                AbstractC93744aC.A17(c49632Go.A04);
                C41681s6 c41681s6 = componentTree3.A0V;
                MigColorScheme migColorSchemeA0T = A0T(c118825ig);
                C24047BYu c24047BYuA05 = C25474BxC.A05(c41681s6);
                C25474BxC c25474BxC = c24047BYuA05.A01;
                c25474BxC.A08 = migColorSchemeA0T;
                c24047BYuA05.A02.set(0);
                c25474BxC.A01 = 2;
                InterfaceC44543KyP interfaceC44543KyPAnO = htz.AnO(41);
                Preconditions.checkNotNull(interfaceC44543KyPAnO);
                c24047BYuA05.A01.A07 = new C9w(c118825ig, htz, interfaceC44543KyPAnO);
                c24047BYuA05.A02.set(2);
                c1gbA2N = c24047BYuA05.A2N();
                componentTree = componentTree3;
                c22749AqzA02 = AbstractC36812Hdg.A02(c1gbA2N, componentTree, c49632Go, abstractC89014Dc, i2, i);
                C24750yX.A0F(c22749AqzA02);
                return c22749AqzA02;
            case 13588:
                Object obj2 = c49632Go.A05;
                Preconditions.checkNotNull(obj2);
                C118825ig c118825ig2 = (C118825ig) obj2;
                MigColorScheme migColorSchemeA0T2 = A0T(c118825ig2);
                Object objA06 = HYL.A06(htz, c118825ig2);
                Preconditions.checkNotNull(objA06);
                componentTree2 = (ComponentTree) ((Pair) objA06).first;
                FbUserSession fbUserSessionA0N = AbstractC22358AkJ.A0N(componentTree2.A0V.A0C);
                C24047BYu c24047BYuA052 = C25474BxC.A05(componentTree2.A0V);
                c24047BYuA052.A01.A03 = fbUserSessionA0N;
                c24047BYuA052.A02.set(1);
                c24047BYuA052.A01.A0A = htz.getString(42);
                String strA0E2 = htz.A0E();
                C25474BxC c25474BxC2 = c24047BYuA052.A01;
                c25474BxC2.A09 = strA0E2;
                c25474BxC2.A08 = migColorSchemeA0T2;
                c24047BYuA052.A02.set(0);
                String strA112 = AbstractC22357AkI.A11(htz, "text", 38);
                boolean z = htz.getBoolean(36, false);
                int i4 = 2;
                int i5 = 1;
                switch (strA112.hashCode()) {
                    case -1034364087:
                        if (strA112.equals("number")) {
                            if (z) {
                                i4 = 130;
                            }
                            i5 = i4;
                            c24047BYuA052.A01.A01 = i5;
                            strA11 = AbstractC22357AkI.A11(htz, "default", 41);
                            int i6 = 3;
                            switch (strA11.hashCode()) {
                                case -906336856:
                                    break;
                                case 3304:
                                    if (strA11.equals("go")) {
                                        i6 = 2;
                                        C25474BxC c25474BxC3 = c24047BYuA052.A01;
                                        c25474BxC3.A00 = i6;
                                        c25474BxC3.A07 = new C9v(c118825ig2, htz);
                                        c24047BYuA052.A02.set(2);
                                        c1gbA2N = c24047BYuA052.A2N();
                                        componentTree = componentTree2;
                                        c22749AqzA02 = AbstractC36812Hdg.A02(c1gbA2N, componentTree, c49632Go, abstractC89014Dc, i2, i);
                                        C24750yX.A0F(c22749AqzA02);
                                        return c22749AqzA02;
                                    }
                                    throw AbstractC10760Rg.A04("Unsupported return key type: ", strA11);
                                case 3089282:
                                    if (strA11.equals("done")) {
                                        i6 = 6;
                                        C25474BxC c25474BxC32 = c24047BYuA052.A01;
                                        c25474BxC32.A00 = i6;
                                        c25474BxC32.A07 = new C9v(c118825ig2, htz);
                                        c24047BYuA052.A02.set(2);
                                        c1gbA2N = c24047BYuA052.A2N();
                                        componentTree = componentTree2;
                                        c22749AqzA02 = AbstractC36812Hdg.A02(c1gbA2N, componentTree, c49632Go, abstractC89014Dc, i2, i);
                                        C24750yX.A0F(c22749AqzA02);
                                        return c22749AqzA02;
                                    }
                                    throw AbstractC10760Rg.A04("Unsupported return key type: ", strA11);
                                case 3377907:
                                    if (strA11.equals("next")) {
                                        i6 = 5;
                                        C25474BxC c25474BxC322 = c24047BYuA052.A01;
                                        c25474BxC322.A00 = i6;
                                        c25474BxC322.A07 = new C9v(c118825ig2, htz);
                                        c24047BYuA052.A02.set(2);
                                        c1gbA2N = c24047BYuA052.A2N();
                                        componentTree = componentTree2;
                                        c22749AqzA02 = AbstractC36812Hdg.A02(c1gbA2N, componentTree, c49632Go, abstractC89014Dc, i2, i);
                                        C24750yX.A0F(c22749AqzA02);
                                        return c22749AqzA02;
                                    }
                                    throw AbstractC10760Rg.A04("Unsupported return key type: ", strA11);
                                case 3526536:
                                    if (strA11.equals("send")) {
                                        i6 = 4;
                                        C25474BxC c25474BxC3222 = c24047BYuA052.A01;
                                        c25474BxC3222.A00 = i6;
                                        c25474BxC3222.A07 = new C9v(c118825ig2, htz);
                                        c24047BYuA052.A02.set(2);
                                        c1gbA2N = c24047BYuA052.A2N();
                                        componentTree = componentTree2;
                                        c22749AqzA02 = AbstractC36812Hdg.A02(c1gbA2N, componentTree, c49632Go, abstractC89014Dc, i2, i);
                                        C24750yX.A0F(c22749AqzA02);
                                        return c22749AqzA02;
                                    }
                                    throw AbstractC10760Rg.A04("Unsupported return key type: ", strA11);
                                case 1544803905:
                                    if (strA11.equals("default")) {
                                        i6 = 0;
                                        C25474BxC c25474BxC32222 = c24047BYuA052.A01;
                                        c25474BxC32222.A00 = i6;
                                        c25474BxC32222.A07 = new C9v(c118825ig2, htz);
                                        c24047BYuA052.A02.set(2);
                                        c1gbA2N = c24047BYuA052.A2N();
                                        componentTree = componentTree2;
                                        c22749AqzA02 = AbstractC36812Hdg.A02(c1gbA2N, componentTree, c49632Go, abstractC89014Dc, i2, i);
                                        C24750yX.A0F(c22749AqzA02);
                                        return c22749AqzA02;
                                    }
                                    throw AbstractC10760Rg.A04("Unsupported return key type: ", strA11);
                                default:
                                    throw AbstractC10760Rg.A04("Unsupported return key type: ", strA11);
                            }
                        }
                        throw AbstractC10760Rg.A04("Unsupported inputType: ", strA112);
                    case 3556653:
                        if (strA112.equals("text")) {
                            if (z) {
                                i5 = 129;
                            }
                            c24047BYuA052.A01.A01 = i5;
                            strA11 = AbstractC22357AkI.A11(htz, "default", 41);
                            int i62 = 3;
                            switch (strA11.hashCode()) {
                                case -906336856:
                                    break;
                                case 3304:
                                    break;
                                case 3089282:
                                    break;
                                case 3377907:
                                    break;
                                case 3526536:
                                    break;
                                case 1544803905:
                                    break;
                            }
                        }
                        throw AbstractC10760Rg.A04("Unsupported inputType: ", strA112);
                    case 106642798:
                        if (strA112.equals("phone")) {
                            i4 = 3;
                            i5 = i4;
                            c24047BYuA052.A01.A01 = i5;
                            strA11 = AbstractC22357AkI.A11(htz, "default", 41);
                            int i622 = 3;
                            switch (strA11.hashCode()) {
                                case -906336856:
                                    break;
                                case 3304:
                                    break;
                                case 3089282:
                                    break;
                                case 3377907:
                                    break;
                                case 3526536:
                                    break;
                                case 1544803905:
                                    break;
                            }
                        }
                        throw AbstractC10760Rg.A04("Unsupported inputType: ", strA112);
                    default:
                        throw AbstractC10760Rg.A04("Unsupported inputType: ", strA112);
                }
            case 13608:
                Object obj3 = c49632Go.A05;
                Preconditions.checkNotNull(obj3);
                C118825ig c118825ig3 = (C118825ig) obj3;
                Pair pair = (Pair) HYL.A06(htz, c118825ig3);
                Preconditions.checkNotNull(pair);
                ComponentTree componentTree4 = (ComponentTree) pair.first;
                Preconditions.checkNotNull(componentTree4);
                MigColorScheme migColorSchemeA0T3 = A0T(c118825ig3);
                C22722AqS c22722AqSA05 = C22723AqT.A05(componentTree4.A0V);
                c22722AqSA05.A2P(migColorSchemeA0T3);
                c1gbA2N = c22722AqSA05.A2N();
                componentTree = componentTree4;
                c22749AqzA02 = AbstractC36812Hdg.A02(c1gbA2N, componentTree, c49632Go, abstractC89014Dc, i2, i);
                C24750yX.A0F(c22749AqzA02);
                return c22749AqzA02;
            case 13691:
                Object obj4 = c49632Go.A05;
                Preconditions.checkNotNull(obj4);
                C118825ig c118825ig4 = (C118825ig) obj4;
                C27087Coe c27087Coe = (C27087Coe) HYL.A06(htz, c118825ig4);
                Preconditions.checkNotNull(c27087Coe);
                ComponentTree componentTree5 = c27087Coe.A00;
                Preconditions.checkNotNull(componentTree5);
                String strA0E3 = htz.A0E();
                List listEmptyList = Collections.emptyList();
                List listEmptyList2 = Collections.emptyList();
                DFJ dfjA01 = DFJ.A01(c118825ig4, c27087Coe, htz, 7);
                DFL dfl = new DFL(AbstractC36939Hfp.A00(c118825ig4), c27087Coe, c118825ig4, htz);
                C24750yX.A0G(listEmptyList, 6);
                C24750yX.A0G(listEmptyList2, 7);
                C25039BpU c25039BpU = new C25039BpU();
                c25039BpU.A03 = strA0E3;
                c25039BpU.A06 = true;
                c25039BpU.A00 = 4;
                c25039BpU.A04 = listEmptyList;
                c25039BpU.A05 = listEmptyList2;
                c25039BpU.A01 = dfjA01;
                c25039BpU.A02 = dfl;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                c22749AqzA02 = AbstractC36812Hdg.A02(c25039BpU, componentTree5, c49632Go, abstractC89014Dc, i2, i);
                C24750yX.A0F(c22749AqzA02);
                return c22749AqzA02;
            case 13695:
                Object obj5 = c49632Go.A05;
                if (obj5 == null) {
                    throw AnonymousClass001.A0P("Required value was null.");
                }
                C118825ig c118825ig5 = (C118825ig) obj5;
                ComponentTree componentTree6 = (ComponentTree) HYL.A06(htz, c118825ig5);
                if (componentTree6 == null) {
                    throw AnonymousClass001.A0P("Required value was null.");
                }
                C41681s6 c41681s62 = componentTree6.A0V;
                C24750yX.A0C(c41681s62);
                C24750yX.A0G(c118825ig5, 1);
                if (htz.A05 != 13695) {
                    throw C18N.A0k();
                }
                AbstractC36523HXa abstractC36523HXa = (AbstractC36523HXa) c118825ig5.A02;
                MigColorScheme migColorScheme = abstractC36523HXa.A02.A01;
                HTZ htzB0l3 = htz.B0l(44);
                InterfaceC44543KyP interfaceC44543KyPAnO2 = htz.AnO(43);
                DS7 ds7 = interfaceC44543KyPAnO2 != null ? new DS7(0, htz, c118825ig5, interfaceC44543KyPAnO2) : null;
                C25425BwP c25425BwP = new C25425BwP();
                C23983BWf c23983BWf = new C23983BWf(c25425BwP, c41681s62, 0, 0);
                c23983BWf.A03 = new String[]{"colorScheme", "fbUserSession", "iconName", "iconSize"};
                BitSet bitSetA1D = AbstractC93734aB.A1D(4);
                c23983BWf.A02 = bitSetA1D;
                c23983BWf.A00 = c25425BwP;
                c23983BWf.A01 = c41681s62;
                bitSetA1D.clear();
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                c25425BwP.A00 = abstractC36523HXa.A01;
                bitSetA1D.set(1);
                HTZ htzB0l4 = htz.B0l(40);
                if (htzB0l4 == null) {
                    throw AnonymousClass001.A0P("Required value was null.");
                }
                c23983BWf.A00.A01 = AbstractC22966Aud.A00(AbstractC22357AkI.A11(htzB0l4, "", 35));
                c23983BWf.A02.set(2);
                HTZ htzB0l5 = htz.B0l(36);
                if (htzB0l5 == null) {
                    throw AnonymousClass001.A0P("Required value was null.");
                }
                String strA113 = AbstractC22357AkI.A11(htzB0l5, "", 35);
                if ("size_32".equals(strA113)) {
                    c2jk = C2JK.SIZE_32;
                } else if ("size_36".equals(strA113)) {
                    c2jk = C2JK.SIZE_36;
                } else if ("size_40".equals(strA113)) {
                    c2jk = C2JK.SIZE_40;
                } else {
                    if (!"size_62".equals(strA113)) {
                        throw AbstractC10760Rg.A04("No button icon size found for name: ", strA113);
                    }
                    c2jk = C2JK.SIZE_62;
                }
                c23983BWf.A00.A02 = c2jk;
                c23983BWf.A02.set(3);
                c23983BWf.A00.A0C = htz.getBoolean(42, true);
                String string = htz.getString(35);
                C25425BwP c25425BwP2 = c23983BWf.A00;
                c25425BwP2.A0B = string;
                c25425BwP2.A09 = ds7;
                c25425BwP2.A0A = migColorScheme;
                c23983BWf.A02.set(0);
                HTZ htzB0l6 = htz.B0l(45);
                C4VK c4vk = null;
                if (htzB0l6 != null) {
                    if (htzB0l6.A05 != 16370) {
                        throw C18N.A0k();
                    }
                    String strA0F = htzB0l6.A0F();
                    boolean z2 = htzB0l6.getBoolean(35, false);
                    float fAp7 = htzB0l6.Ap7(41, AbstractC165607oQ.A02(EnumC45451zD.A07));
                    HTZ htzB0l7 = htzB0l6.B0l(38);
                    boolean z3 = htzB0l6.getBoolean(36, false);
                    if (strA0F != null && strA0F.length() != 0) {
                        c4vk = new C4VK(htzB0l7 == null ? C29T.A0A : A0M(htzB0l7), strA0F, fAp7, z3, z2);
                    }
                }
                c23983BWf.A00.A08 = c4vk;
                if (htzB0l3 != null) {
                    HTZ htzB0l8 = htzB0l3.B0l(35);
                    HTZ htzB0l9 = htzB0l3.B0l(140);
                    HTZ htzB0l10 = htzB0l3.B0l(38);
                    if (htzB0l8 != null) {
                        c23983BWf.A00.A04 = A0L(htzB0l8, C0RG.A00);
                        c23983BWf.A00.A03 = A0L(htzB0l8, C0RG.A0N);
                    }
                    if (htzB0l9 != null) {
                        c23983BWf.A00.A05 = A0L(htzB0l9, C0RG.A00);
                    }
                    if (htzB0l10 != null) {
                        c23983BWf.A00.A07 = A0L(htzB0l10, C0RG.A00);
                        c23983BWf.A00.A06 = A0L(htzB0l10, C0RG.A0N);
                    }
                }
                AbstractC88894Cm.A05(c23983BWf.A02, c23983BWf.A03, 4);
                c23983BWf.A0D();
                c1gbA2N = c23983BWf.A00;
                C24750yX.A0C(c1gbA2N);
                componentTree = componentTree6;
                c22749AqzA02 = AbstractC36812Hdg.A02(c1gbA2N, componentTree, c49632Go, abstractC89014Dc, i2, i);
                C24750yX.A0F(c22749AqzA02);
                return c22749AqzA02;
            case 13745:
                c22749AqzA02 = A0x(abstractC89014Dc, View.MeasureSpec.getSize(i2), View.MeasureSpec.getSize(i));
                C24750yX.A0F(c22749AqzA02);
                return c22749AqzA02;
            case 13778:
                Object obj6 = c49632Go.A05;
                Preconditions.checkNotNull(obj6);
                C118825ig c118825ig6 = (C118825ig) obj6;
                Pair pair2 = (Pair) HYL.A06(htz, c118825ig6);
                Preconditions.checkNotNull(pair2);
                componentTree2 = (ComponentTree) pair2.first;
                Preconditions.checkNotNull(componentTree2);
                C41681s6 c41681s63 = componentTree2.A0V;
                MigColorScheme migColorSchemeA0T4 = A0T(c118825ig6);
                C25318Bug c25318Bug = new C25318Bug();
                C23985BWh c23985BWh = new C23985BWh(c25318Bug, c41681s63, 0, 0);
                c23985BWh.A03 = new String[]{"badgeType", "colorScheme", "size", "url"};
                BitSet bitSetA1D2 = AbstractC93734aB.A1D(4);
                c23985BWh.A02 = bitSetA1D2;
                c23985BWh.A00 = c25318Bug;
                c23985BWh.A01 = c41681s63;
                bitSetA1D2.clear();
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                c25318Bug.A01 = migColorSchemeA0T4;
                bitSetA1D2.set(1);
                c23985BWh.A00.A03 = htz.A0H();
                c23985BWh.A02.set(2);
                c23985BWh.A00.A02 = AbstractC22357AkI.A11(htz, "none", 35);
                c23985BWh.A02.set(0);
                c23985BWh.A00.A04 = htz.A0F();
                c23985BWh.A02.set(3);
                InterfaceC44543KyP interfaceC44543KyPA0A = htz.A0A();
                c23985BWh.A00.A00 = interfaceC44543KyPA0A == null ? null : DFJ.A01(c118825ig6, htz, interfaceC44543KyPA0A, 0);
                AbstractC88894Cm.A05(c23985BWh.A02, c23985BWh.A03, 4);
                c23985BWh.A0D();
                c1gbA2N = c23985BWh.A00;
                componentTree = componentTree2;
                c22749AqzA02 = AbstractC36812Hdg.A02(c1gbA2N, componentTree, c49632Go, abstractC89014Dc, i2, i);
                C24750yX.A0F(c22749AqzA02);
                return c22749AqzA02;
            case 13814:
                Object obj7 = c49632Go.A05;
                Preconditions.checkNotNull(obj7);
                C118825ig c118825ig7 = (C118825ig) obj7;
                componentTree2 = (ComponentTree) HYL.A06(htz, c118825ig7);
                Preconditions.checkNotNull(componentTree2);
                C41681s6 c41681s64 = componentTree2.A0V;
                String strA0G = htz.A0G();
                Preconditions.checkArgument(!TextUtils.isEmpty(strA0G));
                HWR hwr = new HWR(AbstractC165607oQ.A09(c41681s64));
                try {
                    ImageView.ScaleType scaleTypeA09 = AbstractC22737Aql.A09(htz.A0E());
                    int i7 = AbstractC26628Cgt.A00[scaleTypeA09.ordinal()];
                    if (i7 == 1) {
                        interfaceC84623wX = InterfaceC84623wX.A09;
                    } else if (i7 == 2) {
                        interfaceC84623wX = InterfaceC84623wX.A05;
                    } else {
                        if (i7 != 3) {
                            throw AbstractC10760Rg.A04("Unsupported scale style: ", scaleTypeA09.toString());
                        }
                        interfaceC84623wX = InterfaceC84623wX.A01;
                    }
                    hwr.A09 = interfaceC84623wX;
                    HWS hwsA01 = hwr.A01();
                    IUK iuk = new IUK();
                    C23984BWg c23984BWg = new C23984BWg(iuk, c41681s64, 0, 0);
                    c23984BWg.A03 = new String[]{"fbUserSession", "hierarchy", TraceFieldType.Uri};
                    BitSet bitSetA1D3 = AbstractC93734aB.A1D(3);
                    c23984BWg.A02 = bitSetA1D3;
                    c23984BWg.A00 = iuk;
                    c23984BWg.A01 = c41681s64;
                    bitSetA1D3.clear();
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    FbUserSession fbUserSessionA00 = AbstractC36939Hfp.A00(c118825ig7);
                    IUK iuk2 = c23984BWg.A00;
                    iuk2.A01 = fbUserSessionA00;
                    BitSet bitSet = c23984BWg.A02;
                    bitSet.set(0);
                    c23984BWg.A0J();
                    iuk2.A02 = hwsA01;
                    bitSet.set(1);
                    c23984BWg.A00.A00 = C0C4.A04(strA0G);
                    BitSet bitSet2 = c23984BWg.A02;
                    bitSet2.set(2);
                    AbstractC88894Cm.A05(bitSet2, c23984BWg.A03, 3);
                    c23984BWg.A0D();
                    c1gbA2N = c23984BWg.A00;
                    componentTree = componentTree2;
                    c22749AqzA02 = AbstractC36812Hdg.A02(c1gbA2N, componentTree, c49632Go, abstractC89014Dc, i2, i);
                    C24750yX.A0F(c22749AqzA02);
                    return c22749AqzA02;
                } catch (C39712Ith unused) {
                    throw AbstractC10760Rg.A04("Unsupported scale style: ", htz.A0E());
                }
            case 13979:
                Object obj8 = c49632Go.A05;
                Preconditions.checkNotNull(obj8);
                C118825ig c118825ig8 = (C118825ig) obj8;
                Object objA062 = HYL.A06(htz, c118825ig8);
                Preconditions.checkNotNull(objA062);
                C28537DcR c28537DcR = (C28537DcR) objA062;
                ComponentTree componentTree7 = c28537DcR.A01;
                MigColorScheme migColorSchemeA0T5 = A0T(c118825ig8);
                C57162hE c57162hE = c28537DcR.A02;
                String strA0E4 = htz.A0E();
                int i8 = htz.getInt(45, 6);
                boolean z4 = htz.getBoolean(43, false);
                String strA0I = htz.A0I();
                int iA05 = strA0I != null ? A05(strA0I) : 2;
                String string2 = htz.getString(46);
                int iA04 = string2 != null ? A04(string2) : 268435456;
                String strA114 = AbstractC22357AkI.A11(htz, "", 48);
                InterfaceC44543KyP interfaceC44543KyPAnO3 = htz.AnO(44);
                C49332Fj c49332FjA0K = interfaceC44543KyPAnO3 != null ? A0K(c118825ig8, htz, interfaceC44543KyPAnO3, new DHO(htz, 0)) : null;
                FbUserSession fbUserSessionA0N2 = AbstractC22358AkJ.A0N(c118825ig8.A00);
                C24071BZs c24071BZsA05 = C25487BxP.A05(componentTree7.A0V);
                c24071BZsA05.A2P(fbUserSessionA0N2);
                c24071BZsA05.A1m(c57162hE);
                c24071BZsA05.A2L(strA0E4);
                c24071BZsA05.A2Q(migColorSchemeA0T5);
                C25487BxP c25487BxP = c24071BZsA05.A01;
                c25487BxP.A03 = i8;
                c25487BxP.A02 = iA05;
                c25487BxP.A0F = z4;
                c25487BxP.A00 = iA04;
                c25487BxP.A0B = strA114;
                c25487BxP.A06 = c49332FjA0K;
                c1gbA2N = c24071BZsA05.A2N();
                componentTree = componentTree7;
                c22749AqzA02 = AbstractC36812Hdg.A02(c1gbA2N, componentTree, c49632Go, abstractC89014Dc, i2, i);
                C24750yX.A0F(c22749AqzA02);
                return c22749AqzA02;
            case 14150:
                C24750yX.A0G(abstractC89014Dc, 2);
                Object obj9 = c49632Go.A05;
                if (obj9 == null) {
                    throw AnonymousClass001.A0P("Required value was null.");
                }
                C118825ig c118825ig9 = (C118825ig) obj9;
                Object objA063 = HYL.A06(htz, c118825ig9);
                if (objA063 == null) {
                    throw AnonymousClass001.A0P("Required value was null.");
                }
                componentTree2 = (ComponentTree) objA063;
                C41681s6 c41681s65 = componentTree2.A0V;
                C24750yX.A0C(c41681s65);
                AbstractC36523HXa abstractC36523HXa2 = (AbstractC36523HXa) c118825ig9.A02;
                BZY bzyA05 = C25498Bxa.A05(c41681s65);
                String strA0I2 = htz.A0I();
                Integer[] numArrA1b = AbstractC22354AkF.A1b();
                int length = numArrA1b.length;
                int i9 = 0;
                while (true) {
                    if (i9 < length) {
                        Integer num = numArrA1b[i9];
                        switch (num.intValue()) {
                            case 1:
                                str = "image";
                                break;
                            case 2:
                                str = "text_with_image";
                                break;
                            default:
                                str = "text";
                                break;
                        }
                        if (str.equals(strA0I2)) {
                            int iIntValue = num.intValue();
                            if (iIntValue == 0) {
                                c120685mW = new C120685mW();
                                List listAeZ = htz.AeZ(32);
                                if (listAeZ == null) {
                                    throw AnonymousClass001.A0P("Required value was null.");
                                }
                                Iterator it = listAeZ.iterator();
                                while (it.hasNext()) {
                                    HTZ htzA0s = AbstractC22358AkJ.A0s(it);
                                    C24750yX.A0G(htzA0s, 0);
                                    String strA0H = htzA0s.A0H();
                                    if (strA0H == null) {
                                        throw AnonymousClass001.A0P("Required value was null.");
                                    }
                                    c120685mW.A03(strA0H);
                                }
                            } else if (iIntValue == 1) {
                                ImmutableList.Builder builder = ImmutableList.builder();
                                List listAeZ2 = htz.AeZ(32);
                                if (listAeZ2 == null) {
                                    throw AnonymousClass001.A0P("Required value was null.");
                                }
                                Iterator it2 = listAeZ2.iterator();
                                while (it2.hasNext()) {
                                    HTZ htzA0s2 = AbstractC22358AkJ.A0s(it2);
                                    C24750yX.A0G(htzA0s2, 0);
                                    HTZ htzA08 = htzA0s2.A08();
                                    String strA0E5 = (htzA08 == null || (htzB0l = htzA08.B0l(36)) == null) ? null : htzB0l.A0E();
                                    HTZ htzB0l11 = htzA0s2.B0l(35);
                                    String string3 = htzB0l11 != null ? htzB0l11.getString(35) : null;
                                    if (strA0E5 == null) {
                                        throw AnonymousClass001.A0P("Required value was null.");
                                    }
                                    EnumC34131dQ enumC34131dQA0H = A0H(strA0E5);
                                    if (string3 == null) {
                                        throw AnonymousClass001.A0P("Required value was null.");
                                    }
                                    C24750yX.A0G(enumC34131dQA0H, 0);
                                    CYA cya = new CYA();
                                    cya.A01 = string3;
                                    cya.A00 = enumC34131dQA0H;
                                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                    DSX dsx = new DSX();
                                    dsx.A00 = cya;
                                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                    builder.add((Object) dsx);
                                }
                                immutableListA00 = C1C4.A01(builder);
                                bzyA05.A2Q(immutableListA00);
                                bzyA05.A01.A05 = new DSV(htz, c118825ig9, 0);
                                bzyA05.A2P(abstractC36523HXa2.A02.A01);
                                c1gbA2N = bzyA05.A2N();
                                C24750yX.A0C(c1gbA2N);
                                break;
                            } else if (iIntValue == 2) {
                                c120685mW = new C120685mW();
                                List listAeZ3 = htz.AeZ(32);
                                if (listAeZ3 == null) {
                                    throw AnonymousClass001.A0P("Required value was null.");
                                }
                                Iterator it3 = listAeZ3.iterator();
                                while (it3.hasNext()) {
                                    HTZ htzA0s3 = AbstractC22358AkJ.A0s(it3);
                                    C24750yX.A0G(htzA0s3, 0);
                                    String strA0H2 = htzA0s3.A0H();
                                    if (strA0H2 == null) {
                                        throw AnonymousClass001.A0P("Required value was null.");
                                    }
                                    HTZ htzA082 = htzA0s3.A08();
                                    if (htzA082 == null || (htzB0l2 = htzA082.B0l(36)) == null || (strA0E = htzB0l2.A0E()) == null) {
                                        throw AnonymousClass001.A0P("Required value was null.");
                                    }
                                    c120685mW.A01(A0H(strA0E), strA0H2);
                                }
                            }
                            immutableListA00 = c120685mW.A00();
                            bzyA05.A2Q(immutableListA00);
                            bzyA05.A01.A05 = new DSV(htz, c118825ig9, 0);
                            bzyA05.A2P(abstractC36523HXa2.A02.A01);
                            c1gbA2N = bzyA05.A2N();
                            C24750yX.A0C(c1gbA2N);
                        } else {
                            i9++;
                        }
                    }
                }
                throw AbstractC10760Rg.A04("Unsupported segmented control style: ", htz.A0I());
            case 15753:
                AbstractC48586NBb.A01 = htz;
                AbstractC48607NBz.A02 = htz;
                AbstractC48607NBz.A03 = htz.B0l(44);
                int iMin = Math.min(View.MeasureSpec.getSize(i2), View.MeasureSpec.getSize(i));
                c22749AqzA02 = new C22749Aqz(abstractC89014Dc, null, iMin, iMin);
                C24750yX.A0F(c22749AqzA02);
                return c22749AqzA02;
            case 15768:
                c22749AqzA02 = A0v(c49632Go, abstractC89014Dc, htz, i2, i);
                C24750yX.A0F(c22749AqzA02);
                return c22749AqzA02;
            case 15776:
                Object obj10 = c49632Go.A05;
                Preconditions.checkNotNull(obj10);
                C118825ig c118825ig10 = (C118825ig) obj10;
                componentTree3 = (ComponentTree) HYL.A06(htz, c118825ig10);
                Preconditions.checkNotNull(componentTree3);
                C41681s6 c41681s66 = componentTree3.A0V;
                MigColorScheme migColorSchemeA0T6 = A0T(c118825ig10);
                C18O.A1K(c41681s66, 0, c118825ig10);
                boolean z5 = htz.getBoolean(35, false);
                DFI dfiA01 = DFI.A01(c118825ig10, htz, 0);
                BZW bzwA05 = C25427BwR.A05(c41681s66);
                bzwA05.A2R(z5);
                bzwA05.A2P(migColorSchemeA0T6);
                bzwA05.A01.A00 = dfiA01;
                c1gbA2N = bzwA05.A2N();
                C24750yX.A0C(c1gbA2N);
                componentTree = componentTree3;
                c22749AqzA02 = AbstractC36812Hdg.A02(c1gbA2N, componentTree, c49632Go, abstractC89014Dc, i2, i);
                C24750yX.A0F(c22749AqzA02);
                return c22749AqzA02;
            case 15981:
                c22749AqzA02 = A0x(abstractC89014Dc, A00(i2), A00(i));
                C24750yX.A0F(c22749AqzA02);
                return c22749AqzA02;
            case 16071:
                c22749AqzA02 = AbstractC41155Jd5.A00(c49632Go, abstractC89014Dc, htz, i2, i);
                C24750yX.A0F(c22749AqzA02);
                return c22749AqzA02;
            case 16111:
                JBN.A00(htz);
                c22749AqzA02 = new C22749Aqz(abstractC89014Dc, new int[]{i2, i}, 1, 1);
                C24750yX.A0F(c22749AqzA02);
                return c22749AqzA02;
            case 16160:
                if (View.MeasureSpec.getMode(i) == 0) {
                    View view = (View) abstractC89014Dc.A0N().AJp(c49632Go.A04);
                    view.measure(i2, i);
                    measuredHeight = view.getMeasuredHeight();
                } else {
                    measuredHeight = 0;
                }
                c22749AqzA02 = A0x(abstractC89014Dc, A01(i2, 0), A01(i, measuredHeight));
                C24750yX.A0F(c22749AqzA02);
                return c22749AqzA02;
            case 16181:
                C41681s6 c41681s6A0L = AbstractC22352AkD.A0L(c49632Go.A04);
                ArrayList arrayListA0t = AnonymousClass001.A0t();
                Iterator it4 = htz.AwH(38).iterator();
                while (it4.hasNext()) {
                    HTZ htzA0s4 = AbstractC22358AkJ.A0s(it4);
                    Object obj11 = c49632Go.A05;
                    if (obj11 == null) {
                        throw AnonymousClass001.A0P("Required value was null.");
                    }
                    C2GO c2goA01 = AbstractC36812Hdg.A01(c41681s6A0L, (C118825ig) obj11, htzA0s4);
                    c2goA01.A0K();
                    arrayListA0t.add(c2goA01.A2N());
                }
                C83P c83pA05 = C83O.A05(c41681s6A0L);
                c83pA05.A2S(arrayListA0t);
                c83pA05.A2P(htz.Ap7(35, 0.0f));
                c83pA05.A2R(htz.Ap7(40, 0.0f));
                c83pA05.A2Q(htz.Ap7(36, 0.0f));
                c83pA05.A01.A03 = AbstractC22352AkD.A01(c83pA05, htz.Ap7(41, 0.0f));
                C83O c83oA2N = c83pA05.A2N();
                Object obj12 = c49632Go.A05;
                if (obj12 == null) {
                    throw AnonymousClass001.A0P("Required value was null.");
                }
                c22749AqzA02 = AbstractC36812Hdg.A02(c83oA2N, (ComponentTree) AbstractC22353AkE.A0s(htz, (C118825ig) obj12), c49632Go, abstractC89014Dc, i2, i);
                C24750yX.A0F(c22749AqzA02);
                return c22749AqzA02;
            case 16244:
                Object obj13 = c49632Go.A05;
                if (obj13 == null) {
                    throw AnonymousClass001.A0P("Required value was null.");
                }
                C118825ig c118825ig11 = (C118825ig) obj13;
                Object objA064 = HYL.A06(htz, c118825ig11);
                if (objA064 == null) {
                    throw AnonymousClass001.A0P("Required value was null.");
                }
                ComponentTree componentTree8 = (ComponentTree) objA064;
                C41681s6 c41681s67 = componentTree8.A0V;
                if (c41681s67 == null) {
                    throw AnonymousClass001.A0P("Required value was null.");
                }
                String strA0H3 = htz.A0H();
                String string4 = htz.getString(36);
                HTZ htzB0l12 = htz.B0l(35);
                MigColorScheme migColorSchemeA00 = ((C22839AsX) AbstractC272018e.A05(82017)).A00(c118825ig11);
                if (htzB0l12 != null) {
                    C49332Fj c49332FjA0K2 = null;
                    C49332Fj c49332FjA0K3 = null;
                    C49332Fj c49332FjA0K4 = null;
                    InterfaceC44543KyP interfaceC44543KyPAnO4 = htzB0l12.AnO(36);
                    if (interfaceC44543KyPAnO4 != null) {
                        C24750yX.A0F(c118825ig11);
                        c49332FjA0K4 = A0K(c118825ig11, htzB0l12, interfaceC44543KyPAnO4, new DHO(htz, 1));
                    }
                    InterfaceC44543KyP interfaceC44543KyPAnO5 = htzB0l12.AnO(40);
                    if (interfaceC44543KyPAnO5 != null) {
                        C24750yX.A0F(c118825ig11);
                        c49332FjA0K3 = A0K(c118825ig11, htzB0l12, interfaceC44543KyPAnO5, new DHP(c118825ig11, htz, 1));
                    }
                    InterfaceC44543KyP interfaceC44543KyPAnO6 = htzB0l12.AnO(35);
                    if (interfaceC44543KyPAnO6 != null) {
                        C24750yX.A0F(c118825ig11);
                        c49332FjA0K2 = A0K(c118825ig11, htzB0l12, interfaceC44543KyPAnO6, new DHP(c118825ig11, htz, 2));
                    }
                    InterfaceC44543KyP interfaceC44543KyPAnO7 = htzB0l12.AnO(41);
                    InterfaceC44543KyP interfaceC44543KyPAnO8 = htzB0l12.AnO(42);
                    C24750yX.A0F(c118825ig11);
                    C49332Fj c49332FjA0J = A0J(new DHP(c118825ig11, htz, 3), c118825ig11, htzB0l12, interfaceC44543KyPAnO7, interfaceC44543KyPAnO8);
                    bzfA05 = C25484BxM.A05(c41681s67);
                    bzfA05.A2P(AbstractC36939Hfp.A00(c118825ig11));
                    bzfA05.A2Q(migColorSchemeA00);
                    C25484BxM c25484BxM = bzfA05.A01;
                    c25484BxM.A09 = string4;
                    c25484BxM.A0A = strA0H3;
                    c25484BxM.A02 = c49332FjA0J;
                    c25484BxM.A03 = c49332FjA0K3;
                    c25484BxM.A04 = c49332FjA0K4;
                    c25484BxM.A01 = c49332FjA0K2;
                } else {
                    bzfA05 = C25484BxM.A05(c41681s67);
                    bzfA05.A2P(AbstractC36939Hfp.A00(c118825ig11));
                    bzfA05.A2Q(migColorSchemeA00);
                    C25484BxM c25484BxM2 = bzfA05.A01;
                    c25484BxM2.A09 = string4;
                    c25484BxM2.A0A = strA0H3;
                }
                c1gbA2N = bzfA05.A2N();
                C24750yX.A0C(c1gbA2N);
                componentTree = componentTree8;
                c22749AqzA02 = AbstractC36812Hdg.A02(c1gbA2N, componentTree, c49632Go, abstractC89014Dc, i2, i);
                C24750yX.A0F(c22749AqzA02);
                return c22749AqzA02;
            case 16260:
                HTZ htzA083 = htz.A08();
                if (htzA083 == null) {
                    AbstractC36971HgL.A02("BKBloksComponentsZoomableBinderUtil", "Zoomable container has empty content. Returning null layout");
                    c22749AqzA02 = new C22749Aqz(null, null, 0, 0);
                } else {
                    C2IB c2ib = A0y(c49632Go, htzA083, i2, i).A01;
                    c22749AqzA02 = new C22749Aqz(abstractC89014Dc, c2ib, c2ib.A01(), c2ib.A00());
                }
                C24750yX.A0F(c22749AqzA02);
                return c22749AqzA02;
            case 16278:
                C24750yX.A0G(abstractC89014Dc, 2);
                Context context = c49632Go.A04;
                float fAp72 = htz.Ap7(41, 0.0f);
                Activity activityA00 = D9T.A00(context);
                if (activityA00 == null) {
                    throw AnonymousClass001.A0P("Required value was null.");
                }
                if (fAp72 == 1.0f) {
                    String strA0F2 = htz.A0F();
                    Integer num2 = C0RG.A00;
                    if (strA0F2 != null) {
                        Integer[] numArrA1b2 = AbstractC22354AkF.A1b();
                        int length2 = numArrA1b2.length;
                        int i10 = 0;
                        while (true) {
                            if (i10 < length2) {
                                Integer num3 = numArrA1b2[i10];
                                switch (num3.intValue()) {
                                    case 1:
                                        str2 = "LANDSCAPE";
                                        break;
                                    case 2:
                                        str2 = "PORTRAIT";
                                        break;
                                    default:
                                        str2 = "AUTO";
                                        break;
                                }
                                if (str2.equals(AbstractC93754aD.A0t(strA0F2))) {
                                    num2 = num3;
                                } else {
                                    i10++;
                                }
                            }
                        }
                    }
                    int i11 = 0;
                    boolean zA1U = AbstractC93754aD.A1U(Settings.System.getInt(activityA00.getContentResolver(), AbstractC50862Ofx.A00(182), 0), 1);
                    int iIntValue2 = num2.intValue();
                    if (iIntValue2 != 0) {
                        if (iIntValue2 == 2) {
                            i11 = 1;
                        } else if (iIntValue2 != 1) {
                            throw C18N.A16();
                        }
                        activityA00.setRequestedOrientation(i11);
                    } else {
                        i11 = 10;
                        if (zA1U) {
                        }
                        activityA00.setRequestedOrientation(i11);
                    }
                    C24750yX.A0F(c22749AqzA02);
                    return c22749AqzA02;
                }
                HTZ htzA084 = htz.A08();
                if (htzA084 == null) {
                    throw AnonymousClass001.A0L("Required value was null.");
                }
                C36667HbG c36667HbGA0y = A0y(c49632Go, htzA084, i2, i);
                C2IB c2ib2 = c36667HbGA0y.A01;
                c22749AqzA02 = new C22749Aqz(abstractC89014Dc, c36667HbGA0y, c2ib2.A01(), c2ib2.A00());
                C24750yX.A0F(c22749AqzA02);
                return c22749AqzA02;
            case 16308:
                Object obj14 = c49632Go.A05;
                if (obj14 == null) {
                    throw AnonymousClass001.A0P("Required value was null.");
                }
                C118825ig c118825ig12 = (C118825ig) obj14;
                Object objA065 = HYL.A06(htz, c118825ig12);
                if (objA065 == null) {
                    throw AnonymousClass001.A0P("Required value was null.");
                }
                componentTree3 = (ComponentTree) objA065;
                C41681s6 c41681s68 = componentTree3.A0V;
                C24750yX.A0C(c41681s68);
                if (c118825ig12 == null) {
                    throw AnonymousClass001.A0P("Required value was null.");
                }
                MigColorScheme migColorSchemeA002 = ((C22839AsX) AbstractC272018e.A05(82017)).A00(c118825ig12);
                List listAwH = htz.AwH(35);
                C24750yX.A0C(listAwH);
                String strA115 = AbstractC22357AkI.A11(htz, SmartCaptureQpl.ANNOTATION_KEY_MEDIUM, 40);
                int i12 = htz.getInt(36, 3);
                if (i12 < 1) {
                    i12 = 1;
                } else if (i12 > 6) {
                    i12 = 6;
                }
                C56842ge c56842geA05 = C56832gd.A05(c41681s68);
                AbstractC22356AkH.A1M(c56842geA05, listAwH, null);
                c56842geA05.A2W(true);
                c56842geA05.A2S(i12);
                c56842geA05.A2R(AbstractC26229CZl.A00(strA115).A06);
                c56842geA05.A2U(migColorSchemeA002);
                AbstractC165617oR.A1L(c56842geA05, new C29972E3n(7, htz, c118825ig12, c41681s68));
                c1gbA2N = c56842geA05.A2N();
                componentTree = componentTree3;
                c22749AqzA02 = AbstractC36812Hdg.A02(c1gbA2N, componentTree, c49632Go, abstractC89014Dc, i2, i);
                C24750yX.A0F(c22749AqzA02);
                return c22749AqzA02;
            case 16534:
            case 16554:
            case 16556:
                c22749AqzA02 = A0x(abstractC89014Dc, A01(i2, 0), A01(i, 0));
                C24750yX.A0F(c22749AqzA02);
                return c22749AqzA02;
            case 16586:
                Object obj15 = c49632Go.A05;
                if (obj15 == null) {
                    throw AnonymousClass001.A0L("Required value was null.");
                }
                C2G2 c2g2 = ((C26096CRp) AbstractC22353AkE.A0s(htz, (C118825ig) obj15)).A01;
                if (c2g2 == null) {
                    throw AnonymousClass001.A0L("Required value was null.");
                }
                c22749AqzA02 = c2g2.AD9(c49632Go, i2, i);
                C24750yX.A0F(c22749AqzA02);
                return c22749AqzA02;
            case 16682:
                boolean zA1Y = AbstractC22357AkI.A1Y(abstractC89014Dc);
                C24750yX.A0C(C18O.A08(c49632Go.A04));
                c22749AqzA02 = A0x(abstractC89014Dc, A01(i2, zA1Y ? 1 : 0), A01(i, View.MeasureSpec.getMode(i) == 0 ? C09670Ly.A01(52.0f * (r4.densityDpi / 160.0f)) : 50));
                C24750yX.A0F(c22749AqzA02);
                return c22749AqzA02;
            case 16705:
                C24750yX.A0G(abstractC89014Dc, 2);
                int iA00 = A00(i2);
                int iA002 = A00(i);
                List<HTZ> listA0J = htz.A0J();
                C24750yX.A0C(listA0J);
                ?? c28313DUh = new C28313DUh();
                c28313DUh.A02 = c49632Go;
                c28313DUh.A03 = abstractC89014Dc;
                c28313DUh.A01 = iA00;
                c28313DUh.A00 = iA002;
                c28313DUh.A04 = C18O.A0r(listA0J);
                for (HTZ htz2 : listA0J) {
                    int i13 = c28313DUh.A01;
                    int i14 = c28313DUh.A00;
                    int i15 = AbstractC44311x6.A00;
                    int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(i13, Integer.MIN_VALUE);
                    int iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(i14, Integer.MIN_VALUE);
                    HTZ htzB0l13 = htz2.B0l(132);
                    if (htzB0l13 != null && htzB0l13.A05 == 16706) {
                        int iA003 = C28313DUh.A00(htzB0l13.A0F(), i13, 0);
                        if (iA003 != 0) {
                            iMakeMeasureSpec = AbstractC22355AkG.A00(iA003);
                        }
                        int iA004 = C28313DUh.A00(htzB0l13.A0E(), i14, 0);
                        if (iA004 != 0) {
                            iMakeMeasureSpec2 = AbstractC22355AkG.A00(iA004);
                        }
                    }
                    InterfaceC44614KzY interfaceC44614KzYAD9 = htz2.AD9(c28313DUh.A02, Integer.valueOf(iMakeMeasureSpec).intValue(), Integer.valueOf(iMakeMeasureSpec2).intValue());
                    C24750yX.A0C(interfaceC44614KzYAD9);
                    int i16 = c28313DUh.A01;
                    int i17 = c28313DUh.A00;
                    int width = (i16 / 2) - (interfaceC44614KzYAD9.getWidth() / 2);
                    if (width < 0) {
                        width = 0;
                    }
                    int height = (i17 / 2) - (interfaceC44614KzYAD9.getHeight() / 2);
                    if (height < 0) {
                        height = 0;
                    }
                    HTZ htzB0l14 = htz2.B0l(132);
                    if (htzB0l14 == null || htzB0l14.A05 != 16706) {
                        numValueOf = Integer.valueOf(width);
                    } else {
                        int iA005 = C28313DUh.A00(htzB0l14.A0I(), i16, width);
                        if (iA005 < 0) {
                            iA005 = 0;
                        }
                        height = C28313DUh.A00(htzB0l14.getString(42), i17, height);
                        if (height < 0) {
                            height = 0;
                        }
                        numValueOf = Integer.valueOf(iA005);
                    }
                    Integer numValueOf2 = Integer.valueOf(height);
                    ArrayList arrayList = c28313DUh.A04;
                    int iIntValue3 = numValueOf.intValue();
                    int iIntValue4 = numValueOf2.intValue();
                    CT8 ct8 = new CT8();
                    ct8.A02 = interfaceC44614KzYAD9;
                    ct8.A00 = iIntValue3;
                    ct8.A01 = iIntValue4;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    arrayList.add(ct8);
                }
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                c22749AqzA02 = c28313DUh;
                C24750yX.A0F(c22749AqzA02);
                return c22749AqzA02;
            case 16801:
                C24750yX.A0G(abstractC89014Dc, 2);
                c22749AqzA02 = A0x(abstractC89014Dc, C18O.A08(c49632Go.A04).widthPixels, (int) (C18O.A08(r2).heightPixels * 0.7000000000000001d));
                C24750yX.A0F(c22749AqzA02);
                return c22749AqzA02;
            case 16910:
                C24750yX.A0G(abstractC89014Dc, 2);
                C24750yX.A0C(C18O.A08(c49632Go.A04));
                float f = r0.densityDpi / 160.0f;
                c22749AqzA02 = A0x(abstractC89014Dc, A01(i2, C09670Ly.A01(343.0f * f)), A01(i, C09670Ly.A01(30.0f * f)));
                C24750yX.A0F(c22749AqzA02);
                return c22749AqzA02;
            case 16944:
            case 17096:
                C24750yX.A0G(abstractC89014Dc, 2);
                c22749AqzA02 = A0x(abstractC89014Dc, View.MeasureSpec.getSize(i2), View.MeasureSpec.getSize(i));
                C24750yX.A0F(c22749AqzA02);
                return c22749AqzA02;
            case 16974:
                C24750yX.A0G(abstractC89014Dc, 2);
                Object obj16 = c49632Go.A05;
                if (obj16 == null) {
                    throw AnonymousClass001.A0P("Required value was null.");
                }
                C118825ig c118825ig13 = (C118825ig) obj16;
                C28538DcS c28538DcS = (C28538DcS) AbstractC22353AkE.A0s(htz, c118825ig13);
                ComponentTree componentTree9 = c28538DcS.A01;
                C41681s6 c41681s69 = componentTree9.A0V;
                if (c41681s69 == null) {
                    throw AnonymousClass001.A0P("Required value was null.");
                }
                String strA0E6 = htz.A0E();
                if (strA0E6 == null) {
                    throw AnonymousClass001.A0P("Required value was null.");
                }
                L8D l8d = new L8D(3, c118825ig13, htz, htz.A0C());
                String strA0F3 = htz.A0F();
                double dAp7 = htz.Ap7(41, 2.1474836E9f);
                MigColorScheme migColorSchemeA003 = ((C22839AsX) AbstractC272018e.A05(82017)).A00(c118825ig13);
                NumberFormat currencyInstance = NumberFormat.getCurrencyInstance();
                Currency currency = Currency.getInstance(strA0E6);
                currencyInstance.setMaximumFractionDigits(currency.getDefaultFractionDigits());
                currencyInstance.setCurrency(currency);
                E49 e49 = new E49(0, c41681s69, l8d, c28538DcS.A02, c28538DcS);
                c28538DcS.A00 = currency.getDefaultFractionDigits();
                C49332Fj c49332FjA0b = AbstractC165607oQ.A0b(new C29718DxB(c28538DcS, currencyInstance, currency, e49, dAp7 + Math.pow(10.0d, (-currency.getDefaultFractionDigits()) - 1)));
                C24072BZt c24072BZtA05 = C25503Bxf.A05(c41681s69);
                c24072BZtA05.A2S(migColorSchemeA003);
                c24072BZtA05.A01.A04 = 8194;
                c24072BZtA05.A1m(c28538DcS.A02);
                c24072BZtA05.A2R(c49332FjA0b);
                if (strA0F3 == null) {
                    strA0F3 = "";
                }
                c24072BZtA05.A2T(strA0F3);
                c1gbA2N = C24072BZt.A06(c24072BZtA05);
                componentTree = componentTree9;
                c22749AqzA02 = AbstractC36812Hdg.A02(c1gbA2N, componentTree, c49632Go, abstractC89014Dc, i2, i);
                C24750yX.A0F(c22749AqzA02);
                return c22749AqzA02;
            case 17134:
                c22749AqzA02 = A0t(c49632Go, abstractC89014Dc, htz, i2, i);
                C24750yX.A0F(c22749AqzA02);
                return c22749AqzA02;
            case 17184:
                boolean zA1Y2 = AbstractC22357AkI.A1Y(abstractC89014Dc);
                HTZ htzA085 = htz.A08();
                if (htzA085 == null) {
                    c22749AqzA02 = new C22749Aqz(abstractC89014Dc, null, zA1Y2 ? 1 : 0, zA1Y2 ? 1 : 0);
                } else {
                    C36653Hb2 c36653Hb2 = C36667HbG.A04;
                    C49502Gb c49502Gb = C49502Gb.$redex_init_class;
                    C36667HbG c36667HbGA03 = c36653Hb2.A03(c49632Go, htzA085, null, AbstractC49552Gg.A00(i2, i));
                    C2IB c2ib3 = c36667HbGA03.A01;
                    c22749AqzA02 = new C22749Aqz(abstractC89014Dc, c36667HbGA03, c2ib3.A01(), c2ib3.A00());
                }
                C24750yX.A0F(c22749AqzA02);
                return c22749AqzA02;
            case 17190:
                C24750yX.A0G(abstractC89014Dc, 2);
                c22749AqzA02 = A0x(abstractC89014Dc, A01(i2, 0), A01(i, 0));
                C24750yX.A0F(c22749AqzA02);
                return c22749AqzA02;
            case 22690:
                c22749AqzA02 = A0u(c49632Go, abstractC89014Dc, htz, i2, i);
                C24750yX.A0F(c22749AqzA02);
                return c22749AqzA02;
            case 23164:
                boolean zA1Y3 = AbstractC22357AkI.A1Y(abstractC89014Dc);
                View viewA0O = ((AbstractC22836AsU) abstractC89014Dc).A0O(c49632Go.A04);
                C24750yX.A0C(viewA0O);
                viewA0O.measure(i2, View.MeasureSpec.makeMeasureSpec(zA1Y3 ? 1 : 0, zA1Y3 ? 1 : 0));
                c22749AqzA02 = A0x(abstractC89014Dc, i2, htz.getInt(31, viewA0O.getMeasuredHeight()));
                C24750yX.A0F(c22749AqzA02);
                return c22749AqzA02;
            default:
                throw AbstractC22362AkN.A0v(i3);
        }
    }

    public static InterfaceC44614KzY A0s(C49632Go c49632Go, AbstractC89014Dc abstractC89014Dc, HTZ htz, int i, int i2, int i3) {
        InterfaceC44614KzY c22749Aqz;
        int measuredWidth;
        int measuredHeight;
        ComponentTree componentTree;
        C1GB c1gbA2N;
        switch (i3) {
            case 13326:
                C24750yX.A0G(abstractC89014Dc, 2);
                Object objAJp = abstractC89014Dc.A0N().AJp(c49632Go.A04);
                C24750yX.A0K(objAJp, AbstractC36434HSp.A00(52));
                View view = (View) objAJp;
                view.measure(i2, i);
                measuredWidth = view.getMeasuredWidth();
                measuredHeight = view.getMeasuredHeight();
                c22749Aqz = A0x(abstractC89014Dc, measuredWidth, measuredHeight);
                C24750yX.A0F(c22749Aqz);
                return c22749Aqz;
            case 13327:
                return A0l(c49632Go, abstractC89014Dc, htz, i, i2);
            case 13334:
                if (abstractC89014Dc == null) {
                    throw AnonymousClass001.A0P("A render unit was defined for this component but none was found");
                }
                EAR ear = (EAR) abstractC89014Dc.A0N().AJp(c49632Go.A04);
                ear.measure(i2, i);
                measuredWidth = ear.getMeasuredWidth();
                measuredHeight = ear.getMeasuredHeight();
                c22749Aqz = A0x(abstractC89014Dc, measuredWidth, measuredHeight);
                C24750yX.A0F(c22749Aqz);
                return c22749Aqz;
            case 13336:
            case 16164:
            case 16927:
                c22749Aqz = new C22749Aqz(abstractC89014Dc, null, 0, 0);
                C24750yX.A0F(c22749Aqz);
                return c22749Aqz;
            case 13653:
                return A0j(c49632Go, abstractC89014Dc, htz, i, i2);
            case 13708:
                return A0q(c49632Go, abstractC89014Dc, htz, i, i2);
            case 13717:
                Object obj = c49632Go.A05;
                Preconditions.checkNotNull(obj);
                C118825ig c118825ig = (C118825ig) obj;
                Object objA06 = HYL.A06(htz, c118825ig);
                Preconditions.checkNotNull(objA06);
                C28537DcR c28537DcR = (C28537DcR) objA06;
                componentTree = c28537DcR.A01;
                MigColorScheme migColorSchemeA0T = A0T(c118825ig);
                C57162hE c57162hE = c28537DcR.A02;
                HTZ htzA08 = htz.A08();
                Preconditions.checkNotNull(htzA08);
                if (c28537DcR.A00 == null) {
                    c28537DcR.A00 = new C42141JyM();
                }
                Preconditions.checkNotNull(htzA08);
                c1gbA2N = A0Q(c28537DcR.A00, componentTree.A0V, c57162hE, migColorSchemeA0T, c118825ig, htzA08, htz, false).A2N();
                c22749Aqz = AbstractC36812Hdg.A02(c1gbA2N, componentTree, c49632Go, abstractC89014Dc, i2, i);
                C24750yX.A0F(c22749Aqz);
                return c22749Aqz;
            case 13732:
                Object obj2 = c49632Go.A05;
                Preconditions.checkNotNull(obj2);
                C118825ig c118825ig2 = (C118825ig) obj2;
                Object objA062 = HYL.A06(htz, c118825ig2);
                Preconditions.checkNotNull(objA062);
                C28537DcR c28537DcR2 = (C28537DcR) objA062;
                componentTree = c28537DcR2.A01;
                MigColorScheme migColorSchemeA0T2 = A0T(c118825ig2);
                C57162hE c57162hE2 = c28537DcR2.A02;
                HTZ htzA082 = htz.A08();
                Preconditions.checkNotNull(htzA082);
                Preconditions.checkNotNull(htzA082);
                c1gbA2N = A0P(componentTree.A0V, c57162hE2, migColorSchemeA0T2, c118825ig2, htzA082, htz, false).A2N();
                c22749Aqz = AbstractC36812Hdg.A02(c1gbA2N, componentTree, c49632Go, abstractC89014Dc, i2, i);
                C24750yX.A0F(c22749Aqz);
                return c22749Aqz;
            case 13744:
                return A0k(c49632Go, abstractC89014Dc, htz, i, i2);
            case 13826:
                return A0n(c49632Go, abstractC89014Dc, htz, i, i2);
            case 13850:
                return A0m(c49632Go, abstractC89014Dc, htz, i, i2);
            case 15907:
                return A0o(c49632Go, abstractC89014Dc, htz, i, i2);
            case 16140:
                return A0p(c49632Go, abstractC89014Dc, htz, i, i2);
            case 16444:
                HTZ htzB0l = htz.B0l(42);
                if (htzB0l == null) {
                    throw AnonymousClass001.A0L("Server should have ensured that the Tooltip Container always has a child.");
                }
                c22749Aqz = new C22835AsT(htzB0l.AD9(c49632Go, i2, i), abstractC89014Dc);
                C24750yX.A0F(c22749Aqz);
                return c22749Aqz;
            default:
                return A0r(c49632Go, abstractC89014Dc, htz, i, i2, i3);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:65:0x0070  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x00c0  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x00ea  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x0101  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x012d  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x0177  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final C22749Aqz A0t(C49632Go c49632Go, AbstractC89014Dc abstractC89014Dc, HTZ htz, int i, int i2) {
        float f;
        int iA01;
        ArrayList arrayListA0t;
        Iterator it;
        float f2;
        int iA012;
        C24750yX.A0G(abstractC89014Dc, 2);
        if (htz.B0l(38) == null || htz.B0l(36) == null) {
            return new C22749Aqz(abstractC89014Dc, null, 0, 0);
        }
        int iA013 = A01(i, 0);
        int iA014 = A01(i2, 0);
        HTZ htzB0l = htz.B0l(38);
        HTZ htzB0l2 = htz.B0l(36);
        String string = htz.getString(44);
        if (string == null) {
            f = iA014 * 0.4f;
        } else {
            if (!string.endsWith("%")) {
                iA01 = Math.max(0, C09670Ly.A01(AbstractC22737Aql.A02(string)));
                List listAwH = htz.AwH(45);
                C24750yX.A0C(listAwH);
                List listA0k = AbstractC12100Xa.A0k(listAwH);
                arrayListA0t = AnonymousClass001.A0t();
                it = listA0k.iterator();
                while (it.hasNext()) {
                    String strA0h = AnonymousClass001.A0h(it);
                    if (strA0h == null) {
                        f2 = iA014 * 0.0f;
                    } else if (strA0h.endsWith("%")) {
                        f2 = iA014 * (1.0f - (AbstractC22737Aql.A0A(strA0h).A00 * 0.01f));
                    } else {
                        iA012 = Math.max(0, iA014 - C09670Ly.A01(AbstractC22737Aql.A02(strA0h)));
                        AnonymousClass001.A1J(arrayListA0t, iA012);
                    }
                    iA012 = C09670Ly.A01(f2);
                    AnonymousClass001.A1J(arrayListA0t, iA012);
                }
                if (arrayListA0t.size() > 3) {
                    arrayListA0t = AbstractC16250gj.A1E((Integer) arrayListA0t.get(0), (Integer) arrayListA0t.get(arrayListA0t.size() / 2), (Integer) arrayListA0t.get(arrayListA0t.size() - 1));
                }
                if (arrayListA0t.isEmpty()) {
                    AnonymousClass001.A1J(arrayListA0t, C09670Ly.A01(iA014 * 0.6f));
                }
                int size = (arrayListA0t.size() - 1) - htz.getInt(40, arrayListA0t.size() > 1 ? 1 : 0);
                int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(Math.max(iA014 - AnonymousClass001.A01(arrayListA0t.get(size)), iA01), Kaleidoscope.KS_CLASSIFY_ALLOW_STREAMING);
                int iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(AnonymousClass001.A01(arrayListA0t.get(size)), Kaleidoscope.KS_CLASSIFY_ALLOW_STREAMING);
                if (htzB0l != null) {
                    throw AnonymousClass001.A0P("Required value was null.");
                }
                InterfaceC44614KzY interfaceC44614KzYAD9 = htzB0l.AD9(c49632Go, i, iMakeMeasureSpec);
                C24750yX.A0C(interfaceC44614KzYAD9);
                C49502Gb c49502Gb = C49502Gb.$redex_init_class;
                C36667HbG c36667HbGA00 = C36653Hb2.A00(c49632Go, interfaceC44614KzYAD9, htzB0l, null, AbstractC49552Gg.A00(i, iMakeMeasureSpec));
                if (htzB0l2 == null) {
                    throw AnonymousClass001.A0P("Required value was null.");
                }
                InterfaceC44614KzY interfaceC44614KzYAD92 = htzB0l2.AD9(c49632Go, i, iMakeMeasureSpec2);
                C24750yX.A0C(interfaceC44614KzYAD92);
                C36667HbG c36667HbGA002 = C36653Hb2.A00(c49632Go, interfaceC44614KzYAD92, htzB0l2, null, AbstractC49552Gg.A00(i, iMakeMeasureSpec2));
                CZD czd = new CZD();
                czd.A04 = c36667HbGA00;
                czd.A03 = c36667HbGA002;
                czd.A05 = arrayListA0t;
                czd.A00 = size;
                czd.A01 = iA01;
                czd.A02 = iA014;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return new C22749Aqz(abstractC89014Dc, czd, iA013, iA014);
            }
            f = iA014 * AbstractC22737Aql.A0A(string).A00 * 0.01f;
        }
        iA01 = C09670Ly.A01(f);
        List listAwH2 = htz.AwH(45);
        C24750yX.A0C(listAwH2);
        List listA0k2 = AbstractC12100Xa.A0k(listAwH2);
        arrayListA0t = AnonymousClass001.A0t();
        it = listA0k2.iterator();
        while (it.hasNext()) {
        }
        if (arrayListA0t.size() > 3) {
        }
        if (arrayListA0t.isEmpty()) {
        }
        int size2 = (arrayListA0t.size() - 1) - htz.getInt(40, arrayListA0t.size() > 1 ? 1 : 0);
        int iMakeMeasureSpec3 = View.MeasureSpec.makeMeasureSpec(Math.max(iA014 - AnonymousClass001.A01(arrayListA0t.get(size2)), iA01), Kaleidoscope.KS_CLASSIFY_ALLOW_STREAMING);
        int iMakeMeasureSpec22 = View.MeasureSpec.makeMeasureSpec(AnonymousClass001.A01(arrayListA0t.get(size2)), Kaleidoscope.KS_CLASSIFY_ALLOW_STREAMING);
        if (htzB0l != null) {
        }
    }

    public static final C22749Aqz A0u(C49632Go c49632Go, AbstractC89014Dc abstractC89014Dc, HTZ htz, int i, int i2) {
        boolean zA1Z = AbstractC22357AkI.A1Z(abstractC89014Dc);
        Object obj = c49632Go.A05;
        if (obj == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        Object objA06 = HYL.A06(htz, (C118825ig) obj);
        if (objA06 == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        ComponentTree componentTree = (ComponentTree) objA06;
        long j = htz.getLong(50, 0L);
        String string = htz.getString(52);
        String string2 = htz.getString(49);
        if (string2 == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        Uri uriA04 = null;
        try {
            uriA04 = C0C4.A04(string2);
        } catch (SecurityException | UnsupportedOperationException unused) {
        }
        String strA0I = htz.A0I();
        if (strA0I == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        Uri uriA042 = null;
        try {
            uriA042 = C0C4.A04(strA0I);
        } catch (SecurityException | UnsupportedOperationException unused2) {
        }
        int i3 = htz.getInt(48, 0);
        FragmentActivity fragmentActivity = (FragmentActivity) AnonymousClass039.A00(c49632Go.A04, FbFragmentActivity.class);
        C0X0 c0x0BH4 = fragmentActivity != null ? fragmentActivity.BH4() : null;
        FbUserSession fbUserSessionA0K = C18P.A0K();
        String strA0H = htz.A0H();
        if (strA0H == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        boolean zA1T = C18O.A1T(i3);
        String string3 = htz.getString(53);
        ThreadKey threadKeyA0N = ThreadKey.A0N(string3 != null ? Long.parseLong(string3) : -1L, AbstractC22355AkG.A06(fbUserSessionA0K));
        C6J1 c6j1 = new C6J1();
        Parcelable.Creator creator = VideoDataSource.CREATOR;
        C45V c45v = new C45V();
        c45v.A03 = uriA04;
        c45v.A04 = C4DM.A05;
        c6j1.A0Z = new VideoDataSource(c45v);
        c6j1.A0s = strA0H;
        c6j1.A0N = (int) j;
        c6j1.A1W = zA1Z;
        c6j1.A0v = zA1T;
        c6j1.A27 = zA1T;
        c6j1.A0C = i3;
        VideoPlayerParams videoPlayerParams = new VideoPlayerParams(c6j1);
        C6J8 c6j8 = new C6J8(fbUserSessionA0K);
        c6j8.A02 = videoPlayerParams;
        c6j8.A00 = 1.0d;
        C6J9 c6j9A01 = c6j8.A01();
        IQP iqp = new IQP();
        iqp.A06 = strA0H;
        iqp.A05 = string;
        iqp.A02 = fbUserSessionA0K;
        iqp.A09 = zA1Z;
        iqp.A07 = zA1Z;
        iqp.A04 = c6j9A01;
        iqp.A0A = zA1Z;
        iqp.A08 = zA1T;
        iqp.A01 = c0x0BH4;
        iqp.A03 = threadKeyA0N;
        iqp.A00 = uriA042;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return AbstractC36812Hdg.A02(iqp, componentTree, c49632Go, abstractC89014Dc, i, i2);
    }

    public static final C22749Aqz A0v(C49632Go c49632Go, AbstractC89014Dc abstractC89014Dc, HTZ htz, int i, int i2) {
        C118825ig c118825ig = (C118825ig) c49632Go.A05;
        if (c118825ig == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        C26094CRn c26094CRn = (C26094CRn) AbstractC22353AkE.A0s(htz, c118825ig);
        HTZ htzB0l = htz.B0l(61);
        if (htzB0l == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        String strA0E = htzB0l.A0E();
        String string = htzB0l.getString(36);
        String strA0H = htzB0l.A0H();
        String strA0E2 = htz.A0E();
        String strA0F = htz.A0F();
        boolean z = htz.getBoolean(52, true);
        boolean z2 = htz.getBoolean(56, true);
        boolean z3 = htz.getBoolean(58, false);
        boolean z4 = htz.getBoolean(59, false);
        int i3 = htz.getInt(42, 0);
        List<HTZ> listAwH = htz.AwH(44);
        C24750yX.A0C(listAwH);
        Uri uri = C0CP.A00;
        Uri uri2 = strA0F != null ? Uri.parse(strA0F) : null;
        InterfaceC44543KyP interfaceC44543KyPAnO = htz.AnO(55);
        InterfaceC44543KyP interfaceC44543KyPAnO2 = htz.AnO(54);
        List listAwH2 = htz.AwH(69);
        C24750yX.A0C(listAwH2);
        C77173i9 c77173i9A0A = C0FA.A0A(listAwH2);
        if (interfaceC44543KyPAnO == null && interfaceC44543KyPAnO2 == null) {
            c26094CRn.A00 = null;
        } else {
            CFT cft = c26094CRn.A00;
            if (cft == null) {
                PlayerOrigin playerOriginA00 = C7Zh.A00(string, strA0H);
                String str = strA0E;
                if (strA0E == null) {
                    str = "";
                }
                C167207rt c167207rt = new C167207rt(playerOriginA00, str);
                CFT cft2 = new CFT(false);
                cft2.A05 = htz;
                cft2.A04 = c118825ig;
                cft2.A02 = c167207rt;
                cft2.A07 = interfaceC44543KyPAnO;
                cft2.A07(interfaceC44543KyPAnO2);
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                c26094CRn.A00 = cft2;
            } else {
                cft.A07(interfaceC44543KyPAnO2);
                cft.A07 = interfaceC44543KyPAnO;
            }
        }
        int i4 = 0;
        int i5 = 0;
        Uri uri3 = null;
        Uri uri4 = null;
        for (HTZ htz2 : listAwH) {
            String strA11 = AbstractC22357AkI.A11(htz2, "regular", 36);
            String strA0H2 = htz2.A0H();
            if (strA0H2 != null) {
                C44899LBa c44899LBa = C44899LBa.A01;
                Uri uriA01 = AbstractC44900LBb.A01(AbstractC93734aB.A0F(strA0H2), false);
                if (strA11.equals("hd")) {
                    i4 = htz2.getInt(41, 0);
                    i5 = htz2.getInt(35, 0);
                    uri4 = uriA01;
                } else {
                    if (i4 == 0 || i5 == 0) {
                        i4 = htz2.getInt(41, 0);
                        i5 = htz2.getInt(35, 0);
                    }
                    uri3 = uriA01;
                }
            }
            if (uri4 != null && uri3 != null) {
                break;
            }
        }
        FbUserSession fbUserSessionA09 = AbstractC93764aE.A09(AbstractC22352AkD.A0L(c49632Go.A04));
        float f = i4 / i5;
        CFT cft3 = c26094CRn.A00;
        C24750yX.A0G(fbUserSessionA09, 1);
        IO2 io2 = new IO2();
        io2.A05 = fbUserSessionA09;
        io2.A0B = strA0E;
        io2.A00 = f;
        io2.A01 = i3;
        io2.A04 = uri3;
        io2.A03 = uri4;
        io2.A02 = uri2;
        io2.A0C = z;
        io2.A0D = z2;
        io2.A0E = z4;
        io2.A08 = strA0E2;
        io2.A09 = string;
        io2.A0A = strA0H;
        io2.A0F = z3;
        io2.A06 = cft3;
        io2.A07 = c77173i9A0A;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return AbstractC36812Hdg.A02(io2, c26094CRn.A01, c49632Go, abstractC89014Dc, i, i2);
    }

    /* JADX WARN: Removed duplicated region for block: B:281:0x01a7  */
    /* JADX WARN: Removed duplicated region for block: B:363:0x033e  */
    /* JADX WARN: Removed duplicated region for block: B:382:0x0387  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final C22749Aqz A0w(C49632Go c49632Go, AbstractC89014Dc abstractC89014Dc, HTZ htz, int i, int i2) {
        LongSparseArray longSparseArray;
        int i3;
        int i4;
        int i5;
        int size;
        int size2;
        Object next;
        int i6;
        int i7;
        int i8;
        int iA00;
        C36667HbG c36667HbGA02;
        C36819Hdn c36819Hdn;
        Object objA01;
        Number number;
        C22980Aur c22980Aur = C22980Aur.A00;
        Context context = c49632Go.A04;
        C22981Aus c22981AusA05 = c22980Aur.A05(context, htz);
        int i9 = c22981AusA05.A01;
        int i10 = c22981AusA05.A02;
        Rect rect = c22981AusA05.A04;
        int i11 = c22981AusA05.A00;
        int i12 = c22981AusA05.A03;
        boolean zA00 = AbstractC36983HgX.A00(context);
        ArrayList arrayListA0r = C18O.A0r(htz.A0J());
        int i13 = htz.A04;
        int size3 = htz.A0J().size();
        C49592Gk c49592Gk = (C49592Gk) c49632Go.A06.getValue();
        Map map = c49592Gk.A00;
        Long lA0l = C18N.A0l(i13);
        Object obj = map.get(lA0l);
        if (!(obj instanceof LongSparseArray) || (longSparseArray = (LongSparseArray) obj) == null) {
            longSparseArray = new LongSparseArray(size3);
            c49592Gk.A01(lA0l, longSparseArray);
        }
        LongSparseArray longSparseArray2 = (LongSparseArray) c49592Gk.A00(lA0l);
        int size4 = (View.MeasureSpec.getSize(i) - rect.left) - rect.right;
        int size5 = (View.MeasureSpec.getSize(i2) - rect.top) - rect.bottom;
        if (i9 != 1) {
            size4 = size5;
        }
        int[] iArrA04 = C22980Aur.A04(size4, i10);
        int i14 = i12;
        if (i9 == 1) {
            i14 = i11;
        }
        Rect[] rectArrA00 = AbstractC26219CZb.A00(i9, i14, i10, zA00);
        int i15 = i9 == 1 ? i12 / 2 : i11 / 2;
        C26097CRq[] c26097CRqArr = new C26097CRq[i10];
        for (int i16 = 0; i16 < i10; i16++) {
            C26097CRq c26097CRq = new C26097CRq();
            c26097CRq.A00 = 0;
            c26097CRq.A01 = null;
            c26097CRqArr[i16] = c26097CRq;
        }
        ArrayList arrayListA0r2 = C18O.A0r(htz.A0J());
        List listA0J = htz.A0J();
        C24750yX.A0C(listA0J);
        int i17 = 0;
        for (Object obj2 : listA0J) {
            int i18 = i17 + 1;
            if (i17 < 0) {
                AbstractC16250gj.A1L();
                throw C0RU.createAndThrow();
            }
            HTZ htz2 = (HTZ) obj2;
            C24750yX.A0F(htz2);
            HTZ htzB0l = htz2.B0l(132);
            boolean z = false;
            if (htzB0l != null && htzB0l.A05 == 16482) {
                z = htzB0l.getBoolean(36, false);
            }
            C0QW c0qw = new C0QW(C09T.A00(c26097CRqArr));
            boolean zHasNext = c0qw.hasNext();
            if (z) {
                if (zHasNext) {
                    next = c0qw.next();
                    if (c0qw.hasNext()) {
                        int i19 = ((C26097CRq) ((C0BU) next).A01).A00;
                        do {
                            Object next2 = c0qw.next();
                            int i20 = ((C26097CRq) ((C0BU) next2).A01).A00;
                            if (i19 < i20) {
                                i19 = i20;
                                next = next2;
                            }
                        } while (c0qw.hasNext());
                    }
                } else {
                    next = null;
                }
            } else if (zHasNext) {
                next = c0qw.next();
                if (c0qw.hasNext()) {
                    int i21 = ((C26097CRq) ((C0BU) next).A01).A00;
                    do {
                        Object next3 = c0qw.next();
                        int i22 = ((C26097CRq) ((C0BU) next3).A01).A00;
                        if (i21 > i22) {
                            i21 = i22;
                            next = next3;
                        }
                    } while (c0qw.hasNext());
                }
            }
            C0BU c0bu = (C0BU) next;
            if (c0bu != null) {
                int i23 = c0bu.A00;
                if (Integer.valueOf(i23) != null) {
                    Rect rect2 = z ? new Rect() : new Rect(rectArrA00[i23]);
                    arrayListA0r2.add(rect2);
                    HTZ htzB0l2 = htz2.B0l(132);
                    Float fValueOf = null;
                    if (htzB0l2 != null && htzB0l2.A05 == 16482 && (objA01 = HTZ.A01(htzB0l2, 35)) != null && (objA01 instanceof Number) && (number = (Number) objA01) != null) {
                        fValueOf = Float.valueOf(number.floatValue());
                    }
                    if (z) {
                        C24750yX.A0G(iArrA04, 0);
                        i6 = 0;
                        for (int i24 : iArrA04) {
                            i6 += i24;
                        }
                    } else {
                        i6 = iArrA04[i23];
                    }
                    if (i9 == 1) {
                        i7 = i6 - rect2.left;
                        i8 = rect2.right;
                    } else {
                        i7 = i6 - rect2.top;
                        i8 = rect2.bottom;
                    }
                    int i25 = i7 - i8;
                    if (fValueOf == null || z) {
                        iA00 = AbstractC44311x6.A00;
                    } else {
                        int iFloatValue = (int) (i25 * fValueOf.floatValue());
                        int i26 = AbstractC44311x6.A00;
                        iA00 = AbstractC22355AkG.A00(iFloatValue);
                    }
                    int iA002 = AbstractC22355AkG.A00(i25);
                    int i27 = iA002;
                    if (i9 == 0) {
                        i27 = iA00;
                        iA00 = iA002;
                    }
                    Integer numValueOf = Integer.valueOf(i27);
                    Integer numValueOf2 = Integer.valueOf(iA00);
                    int iIntValue = numValueOf.intValue();
                    int iIntValue2 = numValueOf2.intValue();
                    C41973Jsq c41973Jsq = (C41973Jsq) HYU.A00.A01();
                    long j = htz2.A04;
                    C36819Hdn c36819Hdn2 = (C36819Hdn) longSparseArray.get(j);
                    if (c41973Jsq == null) {
                        C36667HbG c36667HbGA022 = null;
                        if (c36819Hdn2 != null || (longSparseArray2 != null && (c36819Hdn2 = (C36819Hdn) longSparseArray2.get(j)) != null)) {
                            c36667HbGA022 = c36819Hdn2.A02();
                        }
                        C49502Gb c49502Gb = C49502Gb.$redex_init_class;
                        long jA00 = AbstractC49552Gg.A00(iIntValue, iIntValue2);
                        c36819Hdn = new C36819Hdn(c36667HbGA022, new CallableC22878AtA(c49632Go, c36667HbGA022, htz2, jA00), jA00);
                    } else {
                        if ((c36819Hdn2 == null && (longSparseArray2 == null || (c36819Hdn2 = (C36819Hdn) longSparseArray2.get(j)) == null)) || (c36667HbGA02 = c36819Hdn2.A02()) == null) {
                            c36667HbGA02 = null;
                        }
                        C49502Gb c49502Gb2 = C49502Gb.$redex_init_class;
                        long jA002 = AbstractC49552Gg.A00(iIntValue, iIntValue2);
                        Object obj3 = c49632Go.A05;
                        if (obj3 == null) {
                            throw AnonymousClass001.A0O();
                        }
                        c36819Hdn = new C36819Hdn(c36667HbGA02, new CallableC28914Dip(c36667HbGA02, (C118825ig) obj3, htz2, c41973Jsq, jA002), jA002);
                    }
                    longSparseArray.put(j, c36819Hdn);
                    C36825Hdu c36825Hdu = new C36825Hdu(c36819Hdn, htz2);
                    arrayListA0r.add(c36825Hdu);
                    C2IB c2ib = ((C36667HbG) c36825Hdu.A00.A00()).A01;
                    int iA003 = i9 == 1 ? c2ib.A00() : c2ib.A01();
                    C26097CRq c26097CRq2 = c26097CRqArr[i23];
                    int i28 = c26097CRq2.A00 + iA003;
                    if (c26097CRq2.A01 != null) {
                        i28 += i15 * 2;
                        for (int i29 = 0; i29 < i10; i29++) {
                            C26062CQf c26062CQf = c26097CRqArr[i29].A01;
                            if (c26062CQf != null) {
                                Rect rect3 = (Rect) arrayListA0r2.get(c26062CQf.A00);
                                if (i9 == 1) {
                                    rect3.bottom = i15;
                                } else if (zA00) {
                                    rect3.left = i15;
                                } else {
                                    rect3.right = i15;
                                }
                            }
                        }
                        Rect rect4 = (Rect) arrayListA0r2.get(i17);
                        if (i9 == 1) {
                            rect4.top = i15;
                        } else if (zA00) {
                            rect4.right = i15;
                        } else {
                            rect4.left = i15;
                        }
                    }
                    C26062CQf c26062CQf2 = new C26062CQf();
                    c26062CQf2.A00 = i17;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    if (z) {
                        for (int i30 = 0; i30 < i10; i30++) {
                            C26097CRq c26097CRq3 = c26097CRqArr[i30];
                            c26097CRq3.A01 = c26062CQf2;
                            c26097CRq3.A00 = i28;
                        }
                    } else {
                        c26097CRq2.A01 = c26062CQf2;
                        c26097CRq2.A00 = i28;
                    }
                    i17 = i18;
                }
            }
            throw new IllegalStateException();
        }
        C118825ig c118825ig = (C118825ig) c49632Go.A05;
        if (c118825ig != null) {
            ((C22873At5) AbstractC22353AkE.A0s(htz, c118825ig)).A0A = arrayListA0r2;
        }
        int mode = View.MeasureSpec.getMode(i);
        int mode2 = View.MeasureSpec.getMode(i2);
        if (i9 == 1) {
            if (mode == 0) {
                throw AnonymousClass001.A0P("StaggeredGridCollectionMeasureHelper: Width should be specified for vertical grid collection");
            }
        } else if (mode2 == 0) {
            throw AnonymousClass001.A0P("StaggeredGridCollectionMeasureHelper: Height should be specified for horizontal grid collection");
        }
        int i31 = 0;
        C26097CRq c26097CRq4 = c26097CRqArr[0];
        int i32 = i10 - 1;
        if (i32 == 0) {
            if (c26097CRq4 != null) {
            }
            if (i9 != 1) {
                i3 = rect.top;
                i4 = rect.bottom;
            } else {
                i3 = rect.left;
                i4 = rect.right;
            }
            i5 = i31 + i3 + i4;
            size = View.MeasureSpec.getSize(i);
            if (i9 == 0 && mode != 1073741824 && (mode != Integer.MIN_VALUE || i5 < size)) {
                size = i5;
            }
            size2 = View.MeasureSpec.getSize(i2);
            if (i9 == 1 && mode2 != 1073741824 && (mode2 != Integer.MIN_VALUE || i5 < size2)) {
                size2 = i5;
            }
            Integer numValueOf3 = Integer.valueOf(size);
            Integer numValueOf4 = Integer.valueOf(size2);
            int iIntValue3 = numValueOf3.intValue();
            int iIntValue4 = numValueOf4.intValue();
            return new C22749Aqz(abstractC89014Dc, new C22865Asx(arrayListA0r, iIntValue3, iIntValue4), iIntValue3, iIntValue4);
        }
        int i33 = c26097CRq4.A00;
        if (1 <= i32) {
            int i34 = 1;
            while (true) {
                C26097CRq c26097CRq5 = c26097CRqArr[i34];
                int i35 = c26097CRq5.A00;
                if (i33 < i35) {
                    c26097CRq4 = c26097CRq5;
                    i33 = i35;
                }
                if (i34 == i32) {
                    break;
                }
                i34++;
            }
        }
        i31 = c26097CRq4.A00;
        if (i9 != 1) {
        }
        i5 = i31 + i3 + i4;
        size = View.MeasureSpec.getSize(i);
        if (i9 == 0) {
            size = i5;
        }
        size2 = View.MeasureSpec.getSize(i2);
        if (i9 == 1) {
            size2 = i5;
        }
        Integer numValueOf32 = Integer.valueOf(size);
        Integer numValueOf42 = Integer.valueOf(size2);
        int iIntValue32 = numValueOf32.intValue();
        int iIntValue42 = numValueOf42.intValue();
        return new C22749Aqz(abstractC89014Dc, new C22865Asx(arrayListA0r, iIntValue32, iIntValue42), iIntValue32, iIntValue42);
    }

    public static C22749Aqz A0x(AbstractC89014Dc abstractC89014Dc, int i, int i2) {
        return new C22749Aqz(abstractC89014Dc, null, i, i2);
    }

    public static C36667HbG A0y(C49632Go c49632Go, HTZ htz, int i, int i2) {
        InterfaceC44614KzY interfaceC44614KzYAD9 = htz.AD9(c49632Go, i, i2);
        C24750yX.A0C(interfaceC44614KzYAD9);
        C49502Gb c49502Gb = C49502Gb.$redex_init_class;
        return C36653Hb2.A00(c49632Go, interfaceC44614KzYAD9, htz, null, AbstractC49552Gg.A00(i, i2));
    }

    public static AbstractC89014Dc A0z(C118825ig c118825ig, HTZ htz) {
        AbstractCollection abstractCollectionA00 = null;
        if (c118825ig.A00 != null) {
            InterfaceC89084Dk interfaceC89084Dk = (InterfaceC89084Dk) C272118f.A01(66262);
            C43Z c43z = (C43Z) AbstractC272018e.A05(32928);
            String str = interfaceC89084Dk.Ax1().mSessionCookiesString;
            if (c43z != null && str != null) {
                abstractCollectionA00 = c43z.A00(str);
            }
            AbstractCollection abstractCollectionA0t = AnonymousClass001.A0t();
            if (abstractCollectionA00 != null) {
                Iterator it = abstractCollectionA00.iterator();
                while (it.hasNext()) {
                    abstractCollectionA0t.add(C24750yX.A03(it.next()));
                }
            }
            abstractCollectionA00 = abstractCollectionA0t;
        }
        return new MEN(c118825ig, htz, abstractCollectionA00);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static AbstractC89014Dc A10(final C118825ig c118825ig, final HTZ htz, int i) {
        PaD paD;
        String strA0G;
        String strA0E;
        String string;
        InterfaceC44543KyP interfaceC44543KyPAnO;
        switch (i) {
            case 15768:
                C22837AsV c22837AsV = new C22837AsV(htz.A04);
                c22837AsV.A0I(new C49452Fw(new C28314DUi(c118825ig, htz), c22837AsV));
                return c22837AsV;
            case 15981:
                paD = new PaD(c118825ig, htz);
                break;
            case 16111:
                List listAwH = htz.AwH(32);
                if (listAwH.size() > 1) {
                    throw AnonymousClass001.A0T("Popup cannot have more than 1 child element");
                }
                if (listAwH.isEmpty()) {
                    return null;
                }
                return new C39351InY(c118825ig, htz);
            case 16160:
                return new C39350InX(c118825ig, htz);
            case 16164:
                AbstractC36523HXa abstractC36523HXa = (AbstractC36523HXa) c118825ig.A02;
                if ((abstractC36523HXa instanceof LD7) && !CQK.A00) {
                    C0X0 c0x0 = ((LD7) abstractC36523HXa).A02;
                    Context context = c118825ig.A00;
                    HRJ hrj = (HRJ) AbstractC165607oQ.A13(context, 65696);
                    String strA0H = htz.A0H();
                    if (strA0H != null && htz.getString(42) != null && (strA0G = htz.A0G()) != null && (strA0E = htz.A0E()) != null && (string = htz.getString(43)) != null && (interfaceC44543KyPAnO = htz.AnO(41)) != null) {
                        ThreadKey threadKeyA0N = ThreadKey.A0N(Long.parseLong(string), AbstractC93734aB.A09(((ViewerContext) AbstractC165607oQ.A13(context, 66264)).mUserId));
                        if (context instanceof InterfaceC36265HLr) {
                            hrj.D9q(c0x0, (InterfaceC36265HLr) context, new C28142DNs(c118825ig, htz, interfaceC44543KyPAnO), threadKeyA0N, strA0G, strA0E, strA0H);
                            c0x0.A0Z.add(DG4.A00);
                            c0x0.A1J(DG3.A00);
                        }
                    }
                }
                return null;
            case 16260:
                return new SSd(c118825ig, htz);
            case 16278:
                return new MEM((C27381Ctx) AbstractC22353AkE.A0s(htz, c118825ig), c118825ig, htz);
            case 16444:
                return new CHZ(c118825ig, htz);
            case 16534:
                C47889Mpz c47889Mpz = new C47889Mpz(c118825ig, htz);
                MEK mek = new MEK(c118825ig, htz);
                mek.A00 = c47889Mpz;
                mek.A02 = new C49306Nll();
                mek.A05 = htz.getBoolean(42, false);
                mek.A04 = htz.getBoolean(44, false);
                mek.A01 = new Application.ActivityLifecycleCallbacks() { // from class: com.bloks.components.bkcomponentsfoaavatareditorautogencameraview.BloksComponentFoaAvatarAutogenCameraViewRenderUnit$lifeCycleListener$1
                    public C0064xe04209eb() {
                    }

                    @Override // android.app.Application.ActivityLifecycleCallbacks
                    public void onActivityCreated(Activity activity, Bundle bundle) {
                    }

                    @Override // android.app.Application.ActivityLifecycleCallbacks
                    public void onActivityDestroyed(Activity activity) {
                    }

                    @Override // android.app.Application.ActivityLifecycleCallbacks
                    public void onActivityPaused(Activity activity) {
                        C24750yX.A0G(activity, 0);
                        N3K n3k = mek.A03;
                        if (n3k == null) {
                            C24750yX.A0O("selfieViewProvider");
                            throw C0RU.createAndThrow();
                        }
                        n3k.A02(activity);
                    }

                    @Override // android.app.Application.ActivityLifecycleCallbacks
                    public void onActivityResumed(Activity activity) {
                        C24750yX.A0G(activity, 0);
                        N3K n3k = mek.A03;
                        if (n3k == null) {
                            C24750yX.A0O("selfieViewProvider");
                            throw C0RU.createAndThrow();
                        }
                        if (activity.equals(n3k.A00)) {
                            R7L r7l = n3k.A07;
                            if (r7l != null) {
                                r7l.resume();
                            }
                            Activity activityA00 = N3K.A00(n3k.A00, n3k);
                            AbstractC63382tr abstractC63382tr = AbstractC42501to.A00;
                            C44832L7p.A01(activityA00, AbstractC42831uN.A02(AbstractC42631u1.A00), 41);
                        }
                    }

                    @Override // android.app.Application.ActivityLifecycleCallbacks
                    public void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
                    }

                    @Override // android.app.Application.ActivityLifecycleCallbacks
                    public void onActivityStarted(Activity activity) {
                    }

                    @Override // android.app.Application.ActivityLifecycleCallbacks
                    public void onActivityStopped(Activity activity) {
                    }
                };
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return mek;
            case 16554:
                return new PaC(c118825ig, htz);
            case 16556:
                CHV chv = new CHV(c118825ig, htz);
                D3E d3e = (D3E) HYL.A06(htz, c118825ig);
                if (d3e != null && C24750yX.areEqual(htz.A0G(), "GROUP_EFFECTS")) {
                    CHR chr = new CHR(c118825ig, htz);
                    chr.A00 = d3e;
                    paD = chr;
                    break;
                } else {
                    return chv;
                }
                break;
            case 16586:
                C26096CRp c26096CRp = (C26096CRp) AbstractC22353AkE.A0s(htz, c118825ig);
                C2G2 c2g2A00 = AbstractC26563Cfm.A00(new C29972E3n(8, c118825ig, c26096CRp, htz), -1, htz.A04);
                c26096CRp.A01 = c2g2A00;
                return c2g2A00.A01.A02;
            case 16682:
                return new C39347InU(c118825ig, htz);
            case 16705:
                CHT cht = new CHT(c118825ig, htz);
                cht.A05 = htz;
                cht.A04 = c118825ig;
                C27832D8p c27832D8p = (C27832D8p) HYL.A06(htz, c118825ig);
                if (c27832D8p == null) {
                    throw AnonymousClass001.A0T("Failed to obtain controller");
                }
                cht.A01 = c27832D8p;
                cht.A00 = new C06A(9);
                cht.A02 = new D2Z(cht);
                cht.A03 = new ViewGroupOnHierarchyChangeListenerC27927DFa(cht);
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return cht;
            case 16801:
                Context context2 = c118825ig.A00;
                C24750yX.A0C(context2);
                Object objA00 = AnonymousClass039.A00(context2, FbFragmentActivity.class);
                C24750yX.A0K(objA00, AbstractC165597oP.A00(101));
                LifecycleOwner lifecycleOwner = (LifecycleOwner) objA00;
                C24750yX.A0G(lifecycleOwner, 3);
                CHS chs = new CHS(c118825ig, htz);
                chs.A00 = lifecycleOwner;
                paD = chs;
                break;
            case 16910:
                C39353Ina c39353Ina = new C39353Ina(c118825ig, htz);
                c39353Ina.A01 = htz;
                c39353Ina.A00 = c118825ig;
                paD = c39353Ina;
                break;
            case 16944:
                final FbUserSession fbUserSessionA0G = AbstractC165637oT.A0G(c118825ig.A00);
                C24750yX.A0G(fbUserSessionA0G, 2);
                return new AbstractC22836AsU(c118825ig, htz) { // from class: X.9Xl
                    @Override // p000X.AbstractC22836AsU
                    public /* bridge */ /* synthetic */ View A0O(Context context3) {
                        C24750yX.A0G(context3, 0);
                        return new FrameLayout(context3);
                    }

                    @Override // p000X.AbstractC22836AsU
                    public /* bridge */ /* synthetic */ Object A0Q(View view, C118825ig c118825ig2, HTZ htz2, Object obj) {
                        FrameLayout frameLayout = (FrameLayout) view;
                        AbstractC93764aE.A13(frameLayout, c118825ig2, htz2);
                        C27297CsC c27297CsC = (C27297CsC) HYL.A07(htz2, c118825ig2);
                        C1GB c1gb = c27297CsC.A01;
                        if (c1gb != null) {
                            AbstractC26218CZa.A00(frameLayout, c27297CsC, c1gb, c118825ig2, htz2);
                        } else {
                            String strA0E2 = htz2.A0E();
                            if (strA0E2 != null) {
                                long j = htz2.getLong(36, 0L);
                                if (j > 0) {
                                    FbUserSession fbUserSession = fbUserSessionA0G;
                                    C208029u8 c208029u8 = new C208029u8(frameLayout, c27297CsC, fbUserSession, c118825ig2, htz2, strA0E2, j);
                                    ThreadKey threadKeyA05 = ThreadKey.A05(j);
                                    Context context3 = c118825ig2.A00;
                                    C24750yX.A0C(context3);
                                    C200719fh c200719fh = new C200719fh();
                                    c200719fh.A07 = threadKeyA05;
                                    c200719fh.A0B = strA0E2;
                                    c200719fh.A00 = context3;
                                    c200719fh.A02 = fbUserSession;
                                    c200719fh.A01 = c208029u8;
                                    c200719fh.A03 = AbstractC29061Hl.A02(fbUserSession, 65705);
                                    c200719fh.A04 = AbstractC29061Hl.A02(fbUserSession, 98354);
                                    c200719fh.A05 = C273518x.A00(68032);
                                    c200719fh.A09 = ((C2M5) C273418w.A0D(AbstractC29061Hl.A02(fbUserSession, 65965))).A01(threadKeyA05);
                                    c200719fh.A08 = ((C113105Sd) C273418w.A0D(AbstractC29061Hl.A02(fbUserSession, 65966))).A00(threadKeyA05);
                                    c200719fh.A06 = C273518x.A00(16436);
                                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                    c27297CsC.A00 = c200719fh;
                                    C2S9 c2s9 = (C2S9) C273418w.A0D(c200719fh.A03);
                                    ThreadKey threadKey = c200719fh.A07;
                                    long jA0x = threadKey.A0x();
                                    String str = c200719fh.A0B;
                                    c2s9.A02(new C187208rO(c200719fh, 1), Integer.valueOf(ThreadKey.A00(threadKey.A06)), str, jA0x);
                                    return null;
                                }
                            }
                        }
                        return null;
                    }

                    @Override // p000X.AbstractC22836AsU
                    public /* bridge */ /* synthetic */ void A0S(View view, C118825ig c118825ig2, HTZ htz2, Object obj) {
                        C5OS c5os;
                        ViewGroup viewGroup = (ViewGroup) view;
                        AbstractC93764aE.A13(viewGroup, c118825ig2, htz2);
                        viewGroup.removeAllViews();
                        C200719fh c200719fh = ((C27297CsC) HYL.A07(htz2, c118825ig2)).A00;
                        if (c200719fh == null || (c5os = c200719fh.A0A) == null) {
                            return;
                        }
                        c5os.DGk();
                    }

                    @Override // p000X.AbstractC22836AsU
                    public boolean A0T(HTZ htz2, HTZ htz3, Object obj, Object obj2) {
                        AbstractC93754aD.A1K(htz2, htz3);
                        return !htz2.equals(htz3);
                    }

                    @Override // p000X.C4E5
                    public /* bridge */ /* synthetic */ Object AJp(Context context3) {
                        C24750yX.A0G(context3, 0);
                        return new FrameLayout(context3);
                    }
                };
            case 17096:
                return new C39348InV(c118825ig, htz);
            case 17134:
                return new CHU(c118825ig, htz);
            case 17184:
                return new CHW(c118825ig, htz);
            case 17190:
                return new C39354Inb(c118825ig, htz);
            case 23164:
                FbUserSession fbUserSessionA0K = C18P.A0K();
                C24750yX.A0G(fbUserSessionA0K, 2);
                return new CHY(fbUserSessionA0K, c118825ig, htz);
            default:
                throw AbstractC22362AkN.A0v(i);
        }
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return paD;
    }

    public static AbstractC89014Dc A11(C118825ig c118825ig, HTZ htz, int i) {
        switch (i) {
            case 13326:
                return new CHX(c118825ig, htz);
            case 13327:
                return new CHa(c118825ig, htz);
            case 13334:
                return new C39352InZ(c118825ig, htz);
            case 13336:
            case 16927:
                return null;
            case 13708:
                return new C39349InW(c118825ig, htz);
            case 13745:
                return A0z(c118825ig, htz);
            case 15753:
                return new MEL(c118825ig, htz, htz);
            default:
                return A10(c118825ig, htz, i);
        }
    }

    public static final Integer A12(HTZ htz) {
        Integer num = C0RG.A00;
        String string = htz.getString(96);
        HTZ htzB0l = htz.B0l(94);
        if (string == null || htzB0l == null) {
            return num;
        }
        if (string.equals("grid")) {
            if (htzB0l.A05 == 16373) {
                return C0RG.A01;
            }
            throw AnonymousClass001.A0L("CollectionLayoutUtils: requested \"grid\" layout_config_type, but provided layout_config doesn't match bk.types.GridCollectionLayoutConfig");
        }
        if (!string.equals("staggered_grid")) {
            return num;
        }
        if (htzB0l.A05 == 16483) {
            return C0RG.A0C;
        }
        throw AnonymousClass001.A0L("CollectionLayoutUtils: requested \"staggered_grid\" layout_config_type, but provided layout_config doesn't match bk.types.StaggeredGridCollectionLayoutConfig");
    }

    public static String A13(HTZ htz, int i) {
        HTZ htzB0l = htz.B0l(i);
        if (htzB0l == null) {
            return null;
        }
        String strA0G = htzB0l.A0G();
        htzB0l.getBoolean(35, false);
        return strA0G;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:219:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final String A14(String str) {
        String str2;
        if (str != null) {
            switch (str.hashCode()) {
                case -2053263135:
                    if (str.equals("postal_code")) {
                        return "postalCode";
                    }
                    break;
                case -1688116723:
                    if (str.equals("given_name")) {
                        return "personGivenName";
                    }
                    break;
                case -1677176261:
                    if (str.equals("full_name")) {
                        return "name";
                    }
                    break;
                case -1163041205:
                    if (str.equals("address_country")) {
                        return "addressCountry";
                    }
                    break;
                case -1122949358:
                    if (str.equals(AbstractC44809L6o.A00(48))) {
                        return "creditCardNumber";
                    }
                    break;
                case -998549882:
                    if (str.equals("family_name")) {
                        return "personFamilyName";
                    }
                    break;
                case -769344850:
                    if (str.equals(C18M.A00(1043))) {
                        return "birthDateYear";
                    }
                    break;
                case -612351174:
                    if (str.equals(ECE.A00(3))) {
                        return "phone";
                    }
                    break;
                case -579027189:
                    if (str.equals(C18M.A00(1041))) {
                        return "birthDateDay";
                    }
                    break;
                case -397476730:
                    if (str.equals("address_state")) {
                        return "addressRegion";
                    }
                    break;
                case -392030630:
                    if (str.equals(AbstractC44809L6o.A00(478))) {
                        return "newPassword";
                    }
                    break;
                case -265713450:
                    str2 = "username";
                    if (str.equals(str2)) {
                        return str2;
                    }
                    break;
                case -177500692:
                    if (str.equals("address_street_line1")) {
                        return "streetAddress";
                    }
                    break;
                case -177500691:
                    if (str.equals("address_street_line2")) {
                        return "aptNumber";
                    }
                    break;
                case 3387192:
                    str2 = "none";
                    if (str.equals(str2)) {
                    }
                    break;
                case 21980740:
                    if (str.equals(AbstractC76793hO.A00(496))) {
                        return "postalAddress";
                    }
                    break;
                case 96619420:
                    if (str.equals("email")) {
                        return "emailAddress";
                    }
                    break;
                case 236409542:
                    if (str.equals("name_prefix")) {
                        return "personNamePrefix";
                    }
                    break;
                case 263786198:
                    if (str.equals("address_city")) {
                        return "addressLocality";
                    }
                    break;
                case 325097349:
                    if (str.equals("name_suffix")) {
                        return "personNameSuffix";
                    }
                    break;
                case 390008550:
                    if (str.equals("credit_card_card_security_code")) {
                        return "creditCardSecurityCode";
                    }
                    break;
                case 421072629:
                    if (str.equals(ECE.A00(32))) {
                        return "personMiddleName";
                    }
                    break;
                case 549989766:
                    if (str.equals("one_time_code")) {
                        return "smsOTPCode";
                    }
                    break;
                case 1168724782:
                    if (str.equals("birth_date")) {
                        return "birthDateFull";
                    }
                    break;
                case 1216985755:
                    str2 = "password";
                    if (str.equals(str2)) {
                    }
                    break;
                case 1729797393:
                    if (str.equals(AbstractC50862Ofx.A00(81))) {
                        return "creditCardExpirationDate";
                    }
                    break;
                case 1909341743:
                    if (str.equals(C18M.A00(1042))) {
                        return "birthDateMonth";
                    }
                    break;
            }
        }
        return null;
    }

    public static final Date A15(HTZ htz) {
        if (htz == null) {
            return null;
        }
        int i = htz.getInt(35, -1);
        int i2 = htz.getInt(36, -1);
        int i3 = htz.getInt(38, -1);
        if (i == -1 || i2 == -1 || i3 == -1) {
            return null;
        }
        Calendar calendar = Calendar.getInstance();
        calendar.set(i3, i2 - 1, i);
        return calendar.getTime();
    }

    public static void A16() {
        Preconditions.checkNotNull(null);
        throw C0RU.createAndThrow();
    }

    public static void A17() {
        C06D.A02(null);
        throw C0RU.createAndThrow();
    }

    public static final void A18(C36662HbB c36662HbB, Integer num) {
        if (num != null) {
            int iIntValue = num.intValue();
            c36662HbB.A0c = iIntValue == 1 ? EnumC65342xb.CENTER : (iIntValue == 8388611 || iIntValue != 8388613) ? EnumC65342xb.TEXT_START : EnumC65342xb.TEXT_END;
        }
    }

    public static boolean A19(int i) {
        switch (i) {
            case 13317:
            case 13320:
            case 13323:
            case 13326:
            case 13327:
            case 13329:
            case 13334:
            case 13335:
            case 13336:
            case 13447:
            case 13588:
            case 13608:
            case 13634:
            case 13653:
            case 13654:
            case 13666:
            case 13691:
            case 13693:
            case 13694:
            case 13695:
            case 13708:
            case 13717:
            case 13732:
            case 13744:
            case 13745:
            case 13778:
            case 13797:
            case 13814:
            case 13826:
            case 13850:
            case 13942:
            case 13979:
            case 13982:
            case 14081:
            case 14093:
            case 14150:
            case 15728:
            case 15753:
            case 15761:
            case 15768:
            case 15776:
            case 15778:
            case 15907:
            case 15981:
            case 16071:
            case 16111:
            case 16140:
            case 16160:
            case 16164:
            case 16181:
            case 16244:
            case 16260:
            case 16278:
            case 16308:
            case 16444:
            case 16534:
            case 16554:
            case 16556:
            case 16584:
            case 16586:
            case 16675:
            case 16682:
            case 16705:
            case 16801:
            case 16910:
            case 16927:
            case 16944:
            case 16974:
            case 17096:
            case 17134:
            case 17184:
            case 17190:
            case 22690:
            case 23164:
                return true;
            default:
                return false;
        }
    }

    public static final boolean A1A(HTZ htz) {
        if (htz.A05 != 15904) {
            throw C18N.A0k();
        }
        String strA0I = htz.A0I();
        return (strA0I != null && strA0I.hashCode() == 270940796 && strA0I.equals("disabled")) ? false : true;
    }

    public int A1B(HTZ htz) {
        int i = htz.A05;
        if (i == 13327) {
            return 35;
        }
        if (i == 13708) {
            return 41;
        }
        if (i == 13982) {
            return 35;
        }
        if (i == 14093) {
            return 36;
        }
        if (i == 16071 || i == 16278) {
            return 35;
        }
        if (i != 16444) {
            return i != 16675 ? 32 : 36;
        }
        return 42;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException
     */
    /* JADX WARN: Removed duplicated region for block: B:346:0x026d  */
    /* JADX WARN: Removed duplicated region for block: B:391:0x0310 A[Catch: Ith -> 0x0341, TryCatch #2 {Ith -> 0x0341, blocks: (B:373:0x02d5, B:374:0x02df, B:375:0x02e2, B:376:0x02e8, B:377:0x02e9, B:399:0x033c, B:380:0x02f0, B:389:0x030a, B:391:0x0310, B:384:0x02fe, B:393:0x031e, B:396:0x0329, B:398:0x0331), top: B:429:0x02d5 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Pair A1C(C36626Hab c36626Hab, HTZ htz, Object obj) throws C39712Ith {
        C22901AtZ c22901AtZ;
        Integer numValueOf;
        EnumC36892Hf1 enumC36892Hf1;
        EnumC22923Atv enumC22923Atv;
        String str;
        Integer numValueOf2;
        Typeface typefaceDefaultFromStyle;
        C36828Hdx c36828HdxA01;
        int i = htz.A05;
        if (!AbstractC33121bL.A0R(i)) {
            return null;
        }
        if (i == 13326) {
            return new Pair(new C2G2(C28333DVb.A00, new C49402Fq(AbstractC26626Cgr.A00, C29751Dxk.A00, htz.A04)), null);
        }
        if (i != 13336) {
            if (i == 16927) {
                return A07(c36626Hab, htz, obj);
            }
            throw AbstractC22362AkN.A0v(i);
        }
        C24750yX.A0G(c36626Hab, 0);
        Object obj2 = c36626Hab.A01;
        if (obj2 == null) {
            throw AnonymousClass001.A0O();
        }
        C118825ig c118825ig = (C118825ig) obj2;
        Object objA0s = AbstractC22353AkE.A0s(htz, c118825ig);
        Context context = c118825ig.A00;
        C24750yX.A0C(context);
        long j = htz.A04;
        HTZ htzB0l = htz.B0l(90);
        if (htzB0l != null) {
            HTZ htzA08 = htzB0l.A08();
            c22901AtZ = new C22901AtZ(AbstractC36540HXt.A00(htzB0l, 0.0f, 36), AbstractC36540HXt.A00(htzB0l, 0.0f, 38), AbstractC36540HXt.A00(htzB0l, 0.0f, 40), htzA08 != null ? AbstractC36660Hb9.A00(c118825ig, htzA08, 0) : 0, 1);
        } else {
            c22901AtZ = null;
        }
        try {
            HTZ htzB0l2 = htz.B0l(55);
            if (htzB0l2 != null) {
                numValueOf = Integer.valueOf(AbstractC36660Hb9.A00(c118825ig, htzB0l2, 0));
            } else {
                String string = htz.getString(52);
                numValueOf = string != null ? Integer.valueOf(AbstractC22737Aql.A04(string)) : null;
            }
        } catch (C39712Ith e) {
            AbstractC36971HgL.A00(c118825ig, "TextInputResolverUtils", "Error parsing text color for Text input", e);
            numValueOf = null;
        }
        L73 l73 = htz.AnO(42) != null ? new L73(16, htz, c118825ig) : null;
        L73 l732 = htz.AnO(45) != null ? new L73(17, htz, c118825ig) : null;
        C44048Kpk c44048Kpk = htz.AnO(46) != null ? new C44048Kpk(0, c118825ig, htz) : null;
        C22476AmG c22476AmG = (htz.getBoolean(99, false) || htz.AnO(62) == null) ? null : new C22476AmG(5, htz, c118825ig);
        L73 l733 = htz.AnO(48) != null ? new L73(18, htz, c118825ig) : null;
        htz.getBoolean(49, false);
        String string2 = htz.getString(51);
        Integer numValueOf3 = string2 != null ? Integer.valueOf(AbstractC22737Aql.A06(string2)) : null;
        String string3 = htz.getString(50);
        if (string3 == null) {
            string3 = "";
        }
        String string4 = htz.getString(53);
        C22891AtO c22891AtO = string4 != null ? new C22891AtO(2, 1, AbstractC22737Aql.A03(string4)) : null;
        int i2 = htz.getInt(40, -1);
        String strA0G = htz.A0G();
        HTZ htzB0l3 = htz.B0l(38);
        Integer numValueOf4 = htzB0l3 != null ? Integer.valueOf(AbstractC36660Hb9.A00(c118825ig, htzB0l3, 0)) : null;
        Rect rect = htz.getBoolean(59, false) ? new Rect(0, 0, 0, 0) : null;
        Float fA01 = AbstractC36540HXt.A01(htz, 91);
        HTZ htzB0l4 = htz.B0l(65);
        Integer numValueOf5 = htzB0l4 != null ? Integer.valueOf(AbstractC36660Hb9.A00(c118825ig, htzB0l4, 0)) : null;
        HTZ htzB0l5 = htz.B0l(140);
        Integer numValueOf6 = htzB0l5 != null ? Integer.valueOf(AbstractC36660Hb9.A00(c118825ig, htzB0l5, 0)) : null;
        String string5 = htz.getString(70);
        EnumC22924Atw enumC22924Atw = null;
        if (string5 != null) {
            switch (string5.hashCode()) {
                case -906336856:
                    if (string5.equals("search")) {
                        enumC22924Atw = EnumC22924Atw.A05;
                        break;
                    }
                    break;
                case 3304:
                    if (string5.equals("go")) {
                        enumC22924Atw = EnumC22924Atw.A03;
                        break;
                    }
                    break;
                case 3089282:
                    if (string5.equals("done")) {
                        enumC22924Atw = EnumC22924Atw.A02;
                        break;
                    }
                    break;
                case 3377907:
                    if (string5.equals("next")) {
                        enumC22924Atw = EnumC22924Atw.A04;
                        break;
                    }
                    break;
                case 3526536:
                    if (string5.equals("send")) {
                        enumC22924Atw = EnumC22924Atw.A06;
                        break;
                    }
                    break;
            }
        }
        String string6 = htz.getString(56);
        if (string6 != null) {
            switch (string6.hashCode()) {
                case -2141169668:
                    if (string6.equals("cap_words")) {
                        enumC36892Hf1 = EnumC36892Hf1.A05;
                        break;
                    }
                    throw AbstractC22357AkI.A0g("can't parse unknown inputType: ", string6);
                case -2066832464:
                    if (string6.equals("text_no_suggestion")) {
                        enumC36892Hf1 = EnumC36892Hf1.A0D;
                        break;
                    }
                    throw AbstractC22357AkI.A0g("can't parse unknown inputType: ", string6);
                case -1831299680:
                    if (string6.equals("cap_letters")) {
                        enumC36892Hf1 = EnumC36892Hf1.A03;
                        break;
                    }
                    throw AbstractC22357AkI.A0g("can't parse unknown inputType: ", string6);
                case -1413853096:
                    if (string6.equals("amount")) {
                        enumC36892Hf1 = EnumC36892Hf1.A02;
                        break;
                    }
                    throw AbstractC22357AkI.A0g("can't parse unknown inputType: ", string6);
                case -1034364087:
                    if (string6.equals("number")) {
                        enumC36892Hf1 = EnumC36892Hf1.A08;
                        break;
                    }
                    throw AbstractC22357AkI.A0g("can't parse unknown inputType: ", string6);
                case 116079:
                    if (string6.equals("url")) {
                        enumC36892Hf1 = EnumC36892Hf1.A0E;
                        break;
                    }
                    throw AbstractC22357AkI.A0g("can't parse unknown inputType: ", string6);
                case 3076014:
                    if (string6.equals("date")) {
                        enumC36892Hf1 = EnumC36892Hf1.A06;
                        break;
                    }
                    throw AbstractC22357AkI.A0g("can't parse unknown inputType: ", string6);
                case 3556653:
                    if (string6.equals("text")) {
                        enumC36892Hf1 = EnumC36892Hf1.A0C;
                        break;
                    }
                    throw AbstractC22357AkI.A0g("can't parse unknown inputType: ", string6);
                case 96619420:
                    if (string6.equals("email")) {
                        enumC36892Hf1 = EnumC36892Hf1.A07;
                        break;
                    }
                    throw AbstractC22357AkI.A0g("can't parse unknown inputType: ", string6);
                case 106642798:
                    if (string6.equals("phone")) {
                        enumC36892Hf1 = EnumC36892Hf1.A0B;
                        break;
                    }
                    throw AbstractC22357AkI.A0g("can't parse unknown inputType: ", string6);
                case 260133443:
                    if (string6.equals("cap_sentences")) {
                        enumC36892Hf1 = EnumC36892Hf1.A04;
                        break;
                    }
                    throw AbstractC22357AkI.A0g("can't parse unknown inputType: ", string6);
                case 1216389502:
                    if (string6.equals("passcode")) {
                        enumC36892Hf1 = EnumC36892Hf1.A09;
                        break;
                    }
                    throw AbstractC22357AkI.A0g("can't parse unknown inputType: ", string6);
                case 1216985755:
                    if (string6.equals("password")) {
                        enumC36892Hf1 = EnumC36892Hf1.A0A;
                        break;
                    }
                    throw AbstractC22357AkI.A0g("can't parse unknown inputType: ", string6);
                default:
                    throw AbstractC22357AkI.A0g("can't parse unknown inputType: ", string6);
            }
        }
        enumC36892Hf1 = null;
        boolean z = htz.getBoolean(49, false);
        boolean z2 = htz.getBoolean(74, true);
        String string7 = htz.getString(83);
        int i3 = htz.getInt(73, 0);
        if (i3 == 0) {
            enumC22923Atv = EnumC22923Atv.A02;
        } else if (i3 == 1) {
            enumC22923Atv = EnumC22923Atv.A03;
        } else if (i3 == 2) {
            enumC22923Atv = EnumC22923Atv.A04;
        }
        boolean z3 = htz.getBoolean(84, false);
        String string8 = htz.getString(54);
        String strA0E = htz.A0E();
        if (string8 != null) {
            try {
                int i4 = 0;
                switch (string8.hashCode()) {
                    case -1178781136:
                        if (string8.equals("italic")) {
                            i4 = 2;
                            numValueOf2 = Integer.valueOf(i4);
                            break;
                        }
                        throw AbstractC22357AkI.A0g("can't parse unknown typeface: ", string8);
                    case -1078030475:
                        str = SmartCaptureQpl.ANNOTATION_KEY_MEDIUM;
                        if (string8.equals(str)) {
                            AbstractC36971HgL.A02("text_style_ignored", AbstractC10760Rg.A0k(str, " is not supported, defaulting to ", "bold"));
                            i4 = 1;
                            numValueOf2 = Integer.valueOf(i4);
                            break;
                        }
                        throw AbstractC22357AkI.A0g("can't parse unknown typeface: ", string8);
                    case -1039745817:
                        if (string8.equals("normal")) {
                            numValueOf2 = Integer.valueOf(i4);
                            break;
                        }
                        throw AbstractC22357AkI.A0g("can't parse unknown typeface: ", string8);
                    case 3029637:
                        if (string8.equals("bold")) {
                            i4 = 1;
                            numValueOf2 = Integer.valueOf(i4);
                            break;
                        }
                        throw AbstractC22357AkI.A0g("can't parse unknown typeface: ", string8);
                    case 99152071:
                        str = "heavy";
                        if (string8.equals(str)) {
                        }
                        throw AbstractC22357AkI.A0g("can't parse unknown typeface: ", string8);
                    case 102970646:
                        if (string8.equals("light")) {
                            AbstractC36971HgL.A02("text_style_ignored", AbstractC10760Rg.A0k("light", " is not supported, defaulting to ", "normal"));
                            numValueOf2 = Integer.valueOf(i4);
                            break;
                        }
                        throw AbstractC22357AkI.A0g("can't parse unknown typeface: ", string8);
                    case 1223860979:
                        str = "semibold";
                        if (string8.equals(str)) {
                        }
                        throw AbstractC22357AkI.A0g("can't parse unknown typeface: ", string8);
                    case 1734741290:
                        if (string8.equals("bold_italic")) {
                            i4 = 3;
                            numValueOf2 = Integer.valueOf(i4);
                            break;
                        }
                        throw AbstractC22357AkI.A0g("can't parse unknown typeface: ", string8);
                    default:
                        throw AbstractC22357AkI.A0g("can't parse unknown typeface: ", string8);
                }
            } catch (C39712Ith e2) {
                AbstractC36971HgL.A00(c118825ig, "TextInputParseUtils", "Error parsing text style for text input", e2);
            }
        } else {
            numValueOf2 = null;
        }
        if (strA0E != null) {
            HY0.A00();
            typefaceDefaultFromStyle = AbstractC41133Jci.A00(strA0E, 0);
            c36828HdxA01 = HY0.A00().A04.A01(strA0E);
        } else {
            typefaceDefaultFromStyle = null;
            c36828HdxA01 = null;
        }
        if (string8 != null && string8.length() != 0) {
            try {
                typefaceDefaultFromStyle = AbstractC36664HbD.A01(typefaceDefaultFromStyle, c36828HdxA01, string8);
            } catch (C39712Ith e3) {
                AbstractC36971HgL.A00(c118825ig, "TextInputParseUtils", "Error parsing text style for text input", e3);
            }
        }
        if (typefaceDefaultFromStyle == null && numValueOf2 != null) {
            typefaceDefaultFromStyle = Typeface.defaultFromStyle(numValueOf2.intValue());
        }
        Rect rect2 = rect;
        Typeface typeface = typefaceDefaultFromStyle;
        C22893AtQ c22893AtQ = new C22893AtQ(rect2, typeface, c44048Kpk != null ? new C42274K1f(c44048Kpk, 1) : null, c22891AtO, c22901AtZ, enumC22923Atv, enumC22924Atw, enumC36892Hf1, string3, strA0G, null, fA01, null, numValueOf, Integer.valueOf(i2), numValueOf4, null, numValueOf3, numValueOf6, numValueOf5, null, string7, htz.A0I(), A14(htz.getString(75)), l73, l732, l733, c22476AmG, z, z2, z3, htz.getBoolean(63, false));
        C43772Kku c43772Kku = new C43772Kku(18, c36626Hab, htz);
        C24750yX.A0G(objA0s, 3);
        return new Pair(new C2G2(new C22892AtP(c22893AtQ, (CharSequence) obj), new C49402Fq(AbstractC22353AkE.A0o(C22898AtW.A00, 3, false), new C22428AlS(14, context, objA0s, c22893AtQ, c43772Kku), j)), obj);
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:1049:0x063f  */
    /* JADX WARN: Removed duplicated region for block: B:1341:0x0d25  */
    /* JADX WARN: Removed duplicated region for block: B:1379:0x0dcb  */
    /* JADX WARN: Removed duplicated region for block: B:1394:0x0e18  */
    /* JADX WARN: Removed duplicated region for block: B:1397:0x0e2a  */
    /* JADX WARN: Removed duplicated region for block: B:1410:0x0e57  */
    /* JADX WARN: Removed duplicated region for block: B:1413:0x0e63  */
    /* JADX WARN: Removed duplicated region for block: B:1416:0x0e70  */
    /* JADX WARN: Removed duplicated region for block: B:1419:0x0e7c  */
    /* JADX WARN: Removed duplicated region for block: B:1421:0x0e96  */
    /* JADX WARN: Removed duplicated region for block: B:845:0x0122 A[PHI: r6
      0x0122: PHI (r6v18 X.HTZ) = 
      (r6v16 X.HTZ)
      (r6v16 X.HTZ)
      (r6v16 X.HTZ)
      (r6v16 X.HTZ)
      (r6v16 X.HTZ)
      (r6v16 X.HTZ)
      (r6v16 X.HTZ)
      (r6v19 X.HTZ)
      (r6v19 X.HTZ)
     binds: [B:825:0x00b6, B:827:0x00c0, B:844:0x011b, B:831:0x00ce, B:833:0x00d4, B:1557:0x0122, B:842:0x00f0, B:814:0x007b, B:816:0x0085] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:955:0x03f0  */
    /* JADX WARN: Removed duplicated region for block: B:972:0x0443  */
    /* JADX WARN: Removed duplicated region for block: B:974:0x0449  */
    /* JADX WARN: Removed duplicated region for block: B:986:0x047c  */
    /* JADX WARN: Type inference failed for: r1v132, types: [X.AsT] */
    /* JADX WARN: Type inference failed for: r1v138, types: [X.Aqz] */
    /* JADX WARN: Type inference failed for: r1v139, types: [X.Aqz] */
    /* JADX WARN: Type inference failed for: r1v141, types: [X.Aqz] */
    /* JADX WARN: Type inference failed for: r1v149, types: [X.Aqz] */
    /* JADX WARN: Type inference failed for: r1v15, types: [X.Aqz] */
    /* JADX WARN: Type inference failed for: r1v151, types: [X.Aqz] */
    /* JADX WARN: Type inference failed for: r1v165, types: [X.AsT] */
    /* JADX WARN: Type inference failed for: r1v167, types: [X.AsT] */
    /* JADX WARN: Type inference failed for: r1v169, types: [X.KzY] */
    /* JADX WARN: Type inference failed for: r1v21, types: [X.Aqz] */
    /* JADX WARN: Type inference failed for: r1v47, types: [X.Aqz] */
    /* JADX WARN: Type inference failed for: r1v5, types: [X.Aqz] */
    /* JADX WARN: Type inference failed for: r1v57, types: [X.AtN] */
    /* JADX WARN: Type inference failed for: r1v61, types: [X.AtN] */
    /* JADX WARN: Type inference failed for: r1v7, types: [X.KzY, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v9, types: [X.Aqz] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public InterfaceC44614KzY A1D(C49632Go c49632Go, AbstractC89014Dc abstractC89014Dc, HTZ htz, int i, int i2) {
        ?? A0x;
        boolean z;
        CharSequence string;
        String string2;
        float fA03;
        int iA07;
        Typeface typefaceA01;
        float fA00;
        float fAp7;
        HTZ htzB0l;
        CharSequence charSequenceA06;
        C29V c29v;
        Layout.Alignment alignment;
        C1GB c1gbA2N;
        ComponentTree componentTree;
        ComponentTree componentTree2;
        EnumC45771zl enumC45771zl;
        Object obj;
        String string3;
        String string4;
        UBW ubw;
        Object obj2;
        String string5;
        Object objA00;
        C82663sU c82663sU;
        C22959AuW c22959AuW;
        C36667HbG c36667HbGA00;
        HTZ htzB0l2;
        int i3 = htz.A05;
        if (AbstractC33121bL.A0Q(i3)) {
            C41681s6 c41681s6A0L = AbstractC22352AkD.A0L(c49632Go.A04);
            C118825ig c118825ig = (C118825ig) c49632Go.A05;
            if (c118825ig == null) {
                throw AnonymousClass001.A0P("Null BloksContext.");
            }
            C1GB c1gbA02 = C36597Ha8.A02(c41681s6A0L, htz, c118825ig);
            Object objA01 = c118825ig.A01(htz, AbstractC26627Cgs.A00, R.id._name_removed__res_0x7f0b026a);
            C24750yX.A0C(objA01);
            C24750yX.A0F(c1gbA02);
            return AbstractC36812Hdg.A02(c1gbA02, (ComponentTree) objA01, c49632Go, abstractC89014Dc, i, i2);
        }
        if (A19(i3)) {
            switch (i3) {
                case 13317:
                    return A0h(c49632Go, abstractC89014Dc, htz, i2, i);
                case 13320:
                    return A0i(c49632Go, abstractC89014Dc, htz, i2, i);
                case 13323:
                    Context context = c49632Go.A04;
                    int iA00 = A00(i);
                    int iA002 = A00(i2);
                    if (!(abstractC89014Dc instanceof C22772ArP)) {
                        StringBuilder sbA0k = AnonymousClass001.A0k();
                        sbA0k.append("Expected FrescoRenderUnit (got ");
                        throw AnonymousClass001.A0P(AnonymousClass001.A0a(abstractC89014Dc != null ? abstractC89014Dc.getClass() : null, sbA0k));
                    }
                    C22772ArP c22772ArP = (C22772ArP) abstractC89014Dc;
                    InterfaceC162197iL interfaceC162197iL = c22772ArP.A06;
                    if (!(interfaceC162197iL instanceof AnonymousClass540)) {
                        if (interfaceC162197iL instanceof C1078054i) {
                            ((C1078054i) interfaceC162197iL).A01(C18N.A0F(context));
                        } else {
                            if (!(interfaceC162197iL instanceof InterfaceC1077253z)) {
                                StringBuilder sbA0k2 = AnonymousClass001.A0k();
                                sbA0k2.append("Expected SingleImageSource (got ");
                                throw AnonymousClass001.A0P(AnonymousClass001.A0a(AbstractC93734aB.A1G(interfaceC162197iL.getClass()), sbA0k2));
                            }
                            if (C1075053c.A00().A0E()) {
                                return A0Y(context, interfaceC162197iL, abstractC89014Dc, c22772ArP, iA002, iA00);
                            }
                            C1075053c.A02().CiK(((InterfaceC1077253z) interfaceC162197iL).BME(), c22772ArP.A02, c22772ArP.A05, c22772ArP.A07);
                        }
                    }
                    A0x = new C22749Aqz(abstractC89014Dc, new Rect(0, 0, iA00, iA002), iA00, iA002);
                    break;
                case 13329:
                    Context context2 = c49632Go.A04;
                    C118825ig c118825ig2 = (C118825ig) c49632Go.A05;
                    C36662HbB c36662HbBA00 = AbstractC36674HbN.A00(context2);
                    String string6 = htz.getString(42);
                    if (string6 != null) {
                        try {
                            A18(c36662HbBA00, Integer.valueOf(AbstractC22737Aql.A06(string6)));
                        } catch (C39712Ith e) {
                            throw AnonymousClass001.A0U(e);
                        }
                    }
                    int i4 = htz.getInt(40, -1);
                    if (i4 > -1) {
                        c36662HbBA00.A0O = i4;
                        c36662HbBA00.A0a = TextUtils.TruncateAt.END;
                    }
                    boolean z2 = htz.getBoolean(68, false);
                    List listAwH = htz.AwH(z2 ? 70 : 44);
                    C22841AsZ c22841AsZA02 = null;
                    if (!listAwH.isEmpty()) {
                        c22841AsZA02 = C36814Hdi.A02(c118825ig2, htz, listAwH, z2);
                        c36662HbBA00.A0f = c22841AsZA02.A00;
                    }
                    String string7 = htz.getString(54);
                    Preconditions.checkNotNull(c118825ig2);
                    Context context3 = c118825ig2.A00;
                    boolean zA00 = AbstractC36591Ha2.A00(context3);
                    if (string7 != null) {
                        c36662HbBA00.A0b = (string7.equals(C18M.A00(43)) || !string7.equals("text_first_strong")) ? AbstractC43861wL.A03 : zA00 ? AbstractC43861wL.A02 : AbstractC43861wL.A01;
                    }
                    HTZ htzB0l3 = htz.B0l(53);
                    c36662HbBA00.A0D = htzB0l3 != null ? AbstractC36660Hb9.A00(c118825ig2, htzB0l3, 0) : 0;
                    c36662HbBA00.A0E = htz.getInt(52, 0);
                    HTZ htzB0l4 = htz.B0l(72);
                    c36662HbBA00.A0J = htzB0l4 != null ? AbstractC36660Hb9.A00(c118825ig2, htzB0l4, 0) : 0;
                    int i5 = htz.getInt(46, Integer.MIN_VALUE);
                    int i6 = htz.getInt(48, Integer.MIN_VALUE);
                    if (i5 == Integer.MIN_VALUE || i6 == Integer.MIN_VALUE) {
                        z = false;
                    } else {
                        z = true;
                        float f = C18O.A08(context3).density;
                        c36662HbBA00.A0L = Math.round(i5 * f);
                        c36662HbBA00.A0M = Math.round(i6 * f);
                    }
                    float fA002 = AbstractC36540HXt.A00(htz, -1.0f, 67);
                    if (fA002 >= 0.0f) {
                        c36662HbBA00.A04 = fA002;
                    }
                    float fAp72 = htz.Ap7(38, -1.0f);
                    boolean z3 = !z;
                    if (fAp72 > 0.0f) {
                        c36662HbBA00.A0m = z3;
                        c36662HbBA00.A05 = fAp72;
                    }
                    C22841AsZ c22841AsZA022 = C36814Hdi.A02(c118825ig2, htz, htz.AwH(z2 ? 69 : 32), z2);
                    c36662HbBA00.A0h = c22841AsZA022.A01;
                    CharSequence charSequence = c22841AsZA022.A00;
                    SpannableString spannableStringValueOf = SpannableString.valueOf(charSequence);
                    if (htz.getBoolean(50, false)) {
                        HY0.A00();
                    }
                    HTZ htzB0l5 = htz.B0l(140);
                    if (htzB0l5 != null) {
                        return A0a(c22841AsZA02, c22841AsZA022, c49632Go, c36662HbBA00, c118825ig2, htz, htzB0l5, spannableStringValueOf, charSequence, abstractC89014Dc, i2, i, z2 ? 1 : 0);
                    }
                    C36588HZz c36588HZz = (C36588HZz) abstractC89014Dc;
                    A0x = AbstractC36661HbA.A03(c49632Go, c36588HZz, c36662HbBA00, spannableStringValueOf, i, i2);
                    if (c22841AsZA02 != null && !c22841AsZA02.A02.isEmpty()) {
                        return A0Z(c22841AsZA02, c22841AsZA022, c49632Go, A0x, c36588HZz, c36662HbBA00, charSequence, i2, i, z2 ? 1 : 0);
                    }
                    List list = c22841AsZA022.A02;
                    boolean z4 = list.isEmpty() ? false : true;
                    if (z2 && z4) {
                        return A0b(c22841AsZA02, c49632Go, A0x, c36588HZz, c36662HbBA00, charSequence, list, i2, i);
                    }
                    break;
                case 13335:
                    Context context4 = c49632Go.A04;
                    C118825ig c118825ig3 = (C118825ig) c49632Go.A05;
                    C36662HbB c36662HbBA002 = AbstractC36674HbN.A00(context4);
                    String string8 = htz.getString(42);
                    if (string8 != null) {
                        try {
                            A18(c36662HbBA002, Integer.valueOf(AbstractC22737Aql.A06(string8)));
                        } catch (C39712Ith e2) {
                            throw AnonymousClass001.A0U(e2);
                        }
                    }
                    int i7 = htz.getInt(38, -1);
                    if (i7 > -1) {
                        c36662HbBA002.A0O = i7;
                        c36662HbBA002.A0a = TextUtils.TruncateAt.END;
                    }
                    List listAwH2 = htz.AwH(51);
                    if (listAwH2.isEmpty()) {
                        string = htz.getString(49);
                        if (string != null) {
                        }
                        string2 = htz.getString(45);
                        if (string2 == null) {
                            String string9 = htz.getString(53);
                            try {
                                if (string9 != null) {
                                    String strReplaceAll = string2.replaceAll("[^0-9.]", "");
                                    if (strReplaceAll.length() != string2.length()) {
                                        AbstractC36971HgL.A02("text_size_ignored", "Only specify a size value for text_size if also specifying the text_size_unit property.");
                                    }
                                    fA03 = Float.parseFloat(strReplaceAll);
                                    iA07 = AbstractC22737Aql.A07(string9);
                                } else {
                                    fA03 = AbstractC22737Aql.A03(string2);
                                    iA07 = 2;
                                }
                                c36662HbBA002.A0W = (int) TypedValue.applyDimension(iA07, fA03, context4.getResources().getDisplayMetrics());
                            } catch (C39712Ith e3) {
                                throw AnonymousClass001.A0U(e3);
                            }
                        } else {
                            fA03 = -1.0f;
                            iA07 = -1;
                        }
                        String string10 = htz.getString(46);
                        String string11 = htz.getString(35);
                        Integer numValueOf = null;
                        if (c118825ig3 == null) {
                            if (string11 != null) {
                                HY0.A00();
                                C24750yX.A0G(c118825ig3.A00, 0);
                                typefaceA01 = AbstractC41133Jci.A00(string11, 0);
                            } else {
                                typefaceA01 = null;
                            }
                            if (string10 != null && !string10.isEmpty()) {
                                try {
                                    typefaceA01 = AbstractC36664HbD.A01(typefaceA01, null, string10);
                                } catch (C39712Ith e4) {
                                    AbstractC36971HgL.A00(c118825ig3, "BKBloksComponentsTextBinderUtil", "Error parsing typeface for Text", e4);
                                }
                            }
                            if (string11 != null && typefaceA01 != null) {
                                c36662HbBA002.A0Z = typefaceA01;
                            }
                        } else {
                            typefaceA01 = null;
                        }
                        fA00 = AbstractC36540HXt.A00(htz, -1.0f, 59);
                        if (fA00 >= 0.0f) {
                            c36662HbBA002.A04 = fA00;
                        }
                        fAp7 = htz.Ap7(36, -1.0f);
                        if (fAp7 > 0.0f) {
                            c36662HbBA002.A0m = true;
                            c36662HbBA002.A05 = fAp7;
                        }
                        htzB0l = htz.B0l(44);
                        if (htzB0l == null) {
                            return A0V(context4, typefaceA01, c49632Go, c36662HbBA002, c118825ig3, htz, htzB0l, abstractC89014Dc, fA03, i2, i, iA07);
                        }
                        String string12 = htz.getString(41);
                        String str = string12 != null ? string12 : "";
                        DisplayMetrics displayMetrics = context4.getResources().getDisplayMetrics();
                        HTZ htzB0l6 = htz.B0l(48);
                        if (htzB0l6 != null) {
                            numValueOf = Integer.valueOf(AbstractC36660Hb9.A00(c118825ig3, htzB0l6, 0));
                        } else {
                            String string13 = htz.getString(43);
                            if (string13 != null) {
                                try {
                                    numValueOf = Integer.valueOf(AbstractC22737Aql.A04(string13));
                                } catch (C39712Ith e5) {
                                    throw AnonymousClass001.A0U(e5);
                                }
                            }
                        }
                        boolean z5 = htz.getBoolean(50, false);
                        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                        int length = spannableStringBuilder.length();
                        spannableStringBuilder.append((CharSequence) str);
                        int length2 = spannableStringBuilder.length();
                        if (numValueOf != null) {
                            spannableStringBuilder.setSpan(new ForegroundColorSpan(numValueOf.intValue()), length, length2, 0);
                        }
                        if (fA03 > -1.0f) {
                            spannableStringBuilder.setSpan(new AbsoluteSizeSpan((int) TypedValue.applyDimension(iA07, fA03, displayMetrics)), length, length2, 0);
                        }
                        if (typefaceA01 != null) {
                            spannableStringBuilder.setSpan(new TypefaceSpan(typefaceA01), length, length2, 0);
                        }
                        if (z5) {
                            spannableStringBuilder.setSpan(new StrikethroughSpan(), length, length2, 0);
                        }
                        A0x = AbstractC36661HbA.A03(c49632Go, (C36588HZz) abstractC89014Dc, c36662HbBA002, spannableStringBuilder, i, i2);
                        break;
                    } else {
                        C24750yX.A0G(c118825ig3, 1);
                        string = C36814Hdi.A01(c118825ig3, htz, listAwH2).A00;
                    }
                    c36662HbBA002.A0f = string;
                    string2 = htz.getString(45);
                    if (string2 == null) {
                    }
                    String string102 = htz.getString(46);
                    String string112 = htz.getString(35);
                    Integer numValueOf2 = null;
                    if (c118825ig3 == null) {
                    }
                    fA00 = AbstractC36540HXt.A00(htz, -1.0f, 59);
                    if (fA00 >= 0.0f) {
                    }
                    fAp7 = htz.Ap7(36, -1.0f);
                    if (fAp7 > 0.0f) {
                    }
                    htzB0l = htz.B0l(44);
                    if (htzB0l == null) {
                    }
                    break;
                case 13634:
                    Object obj3 = c49632Go.A05;
                    if (obj3 == null) {
                        throw AnonymousClass001.A0P("Required value was null.");
                    }
                    C118825ig c118825ig4 = (C118825ig) obj3;
                    Object objA06 = HYL.A06(htz, c118825ig4);
                    if (objA06 == null) {
                        throw AnonymousClass001.A0P("Required value was null.");
                    }
                    ComponentTree componentTree3 = (ComponentTree) ((C82663sU) objA06).A00;
                    if (componentTree3 == null) {
                        throw AnonymousClass001.A0P("Required value was null.");
                    }
                    C41681s6 c41681s6 = componentTree3.A0V;
                    MigColorScheme migColorSchemeA00 = ((C22839AsX) AbstractC272018e.A05(82017)).A00(c118825ig4);
                    C2HE c2heA05 = C2H9.A05(c41681s6, 0);
                    C24750yX.A0F(c41681s6);
                    HTZ htzB0l7 = htz.B0l(44);
                    if (htzB0l7 != null) {
                        charSequenceA06 = A06(c41681s6, migColorSchemeA00, c118825ig4, htzB0l7);
                    } else {
                        charSequenceA06 = "";
                        String string14 = htz.getString(40);
                        if (string14 != null) {
                            charSequenceA06 = string14;
                        }
                    }
                    c2heA05.A2q(charSequenceA06);
                    HTZ htzB0l8 = htz.B0l(43);
                    if (htzB0l8 == null) {
                        throw AnonymousClass001.A0P("Required value was null.");
                    }
                    c2heA05.A2o(A0M(htzB0l8));
                    HTZ htzB0l9 = htz.B0l(42);
                    if (htzB0l9 == null) {
                        throw AnonymousClass001.A0P("Required value was null.");
                    }
                    String string15 = htzB0l9.getString(36);
                    if (string15 == null) {
                        throw AnonymousClass001.A0P("Required value was null.");
                    }
                    if ("primary".equals(string15)) {
                        c29v = C29V.A09;
                    } else if ("primaryOnMedia".equals(string15)) {
                        c29v = C29V.A0A;
                    } else if ("secondary".equals(string15)) {
                        c29v = C29V.A0B;
                    } else if ("secondaryEmphasized".equals(string15)) {
                        c29v = C29V.A0C;
                    } else if (!"tertiary".equals(string15)) {
                        if ("disabled".equals(string15)) {
                            c29v = C29V.A05;
                        } else if ("error".equals(string15)) {
                            c29v = C29V.A06;
                        } else if ("alwaysBlack".equals(string15)) {
                            c29v = C29V.A04;
                        } else if ("alwaysWhite".equals(string15)) {
                            c29v = C29V.A0G;
                        } else if ("placeholder".equals(string15)) {
                            c29v = C29V.A08;
                        } else {
                            if (!"link".equals(string15)) {
                                throw AbstractC10760Rg.A04("Unsupported text color: ", string15);
                            }
                            c29v = C29V.A07;
                        }
                    }
                    c2heA05.A2n(c29v);
                    int i8 = htz.getInt(38, Integer.MAX_VALUE);
                    c2heA05.A2g(i8 != 0 ? i8 : Integer.MAX_VALUE);
                    c2heA05.A2L(htz.getString(35));
                    HTZ htzB0l10 = htz.B0l(36);
                    if (htzB0l10 != null) {
                        return A0g(componentTree3, migColorSchemeA00, c2heA05, c49632Go, abstractC89014Dc, htz, htzB0l10, i2, i);
                    }
                    TextUtils.TruncateAt truncateAt = AbstractC22874At6.A01;
                    C24750yX.A0D(truncateAt);
                    c2heA05.A2i(truncateAt);
                    HTZ htzB0l11 = htz.B0l(41);
                    if (htzB0l11 == null) {
                        alignment = AbstractC22874At6.A00;
                        C24750yX.A0D(alignment);
                    } else {
                        String string16 = htzB0l11.getString(35);
                        if (string16 == null || string16.length() == 0) {
                            alignment = AbstractC22874At6.A00;
                            C24750yX.A0F(alignment);
                        } else if ("localized".equals(string16)) {
                            alignment = Layout.Alignment.ALIGN_NORMAL;
                        } else {
                            if (!"center".equals(string16)) {
                                throw AbstractC10760Rg.A04("Unsupported text alignment: ", string16);
                            }
                            alignment = Layout.Alignment.ALIGN_CENTER;
                        }
                    }
                    c2heA05.A2O(alignment);
                    c2heA05.A2s(true);
                    c2heA05.A2p(migColorSchemeA00);
                    c1gbA2N = c2heA05.A2N();
                    componentTree = componentTree3;
                    A0x = AbstractC36812Hdg.A02(c1gbA2N, componentTree, c49632Go, abstractC89014Dc, i, i2);
                    break;
                case 13654:
                    Object obj4 = c49632Go.A05;
                    if (obj4 == null) {
                        A17();
                        throw null;
                    }
                    C118825ig c118825ig5 = (C118825ig) obj4;
                    ComponentTree componentTree4 = (ComponentTree) HYL.A06(htz, c118825ig5);
                    if (componentTree4 == null) {
                        C06D.A02(componentTree4);
                        throw C0RU.createAndThrow();
                    }
                    C41681s6 c41681s62 = componentTree4.A0V;
                    MigColorScheme migColorSchemeA002 = ((C22839AsX) AbstractC272018e.A05(82017)).A00(c118825ig5);
                    C24750yX.A0G(c41681s62, 0);
                    C24750yX.A0G(c118825ig5, 1);
                    boolean z6 = htz.getBoolean(36, false);
                    boolean z7 = htz.getBoolean(40, true);
                    InterfaceC44543KyP interfaceC44543KyPAnO = htz.AnO(38);
                    DFJ dfj = interfaceC44543KyPAnO != null ? new DFJ(5, c118825ig5, htz, interfaceC44543KyPAnO) : null;
                    FbUserSession fbUserSessionA00 = AbstractC36939Hfp.A00(c118825ig5);
                    C22930Au2 c22930Au2A05 = C22932Au4.A05(c41681s62);
                    c22930Au2A05.A2P(fbUserSessionA00);
                    c22930Au2A05.A2S(z6);
                    c22930Au2A05.A2Q(migColorSchemeA002);
                    c22930Au2A05.A01.A00 = dfj;
                    c22930Au2A05.A2M(z7);
                    c1gbA2N = c22930Au2A05.A2N();
                    componentTree = componentTree4;
                    A0x = AbstractC36812Hdg.A02(c1gbA2N, componentTree, c49632Go, abstractC89014Dc, i, i2);
                    break;
                case 13666:
                    C24750yX.A0G(abstractC89014Dc, 2);
                    Object objAJp = abstractC89014Dc.A0N().AJp(c49632Go.A04);
                    if (objAJp == null) {
                        C24750yX.A0K(objAJp, "null cannot be cast to non-null type com.bloks.stdlib.components.bkcomponentsspinner.SpinnerImageView");
                        throw C0RU.createAndThrow();
                    }
                    View view = (View) objAJp;
                    view.measure(i, i2);
                    A0x = new C22749Aqz(abstractC89014Dc, null, view.getMeasuredWidth(), view.getMeasuredHeight());
                    break;
                case 13693:
                    Object obj5 = c49632Go.A05;
                    if (obj5 == null) {
                        A16();
                        throw null;
                    }
                    C118825ig c118825ig6 = (C118825ig) obj5;
                    componentTree2 = (ComponentTree) HYL.A06(htz, c118825ig6);
                    if (componentTree2 == null) {
                        Preconditions.checkNotNull(componentTree2);
                        throw C0RU.createAndThrow();
                    }
                    C41681s6 c41681s63 = componentTree2.A0V;
                    MigColorScheme migColorSchemeA003 = ((C22839AsX) AbstractC272018e.A05(82017)).A00(c118825ig6);
                    C22935Au7 c22935Au7A05 = C22936Au8.A05(c41681s63);
                    c22935Au7A05.A2S(htz.getString(41));
                    String string17 = htz.getString(40);
                    C22936Au8 c22936Au8 = c22935Au7A05.A01;
                    c22936Au8.A06 = string17;
                    c22935Au7A05.A2M(htz.getBoolean(36, true));
                    c22935Au7A05.A2L(htz.getString(35));
                    c22936Au8.A01 = htz.AnO(38) == null ? null : new DS3(c118825ig6, htz, 0);
                    c22935Au7A05.A2Q(migColorSchemeA003);
                    c1gbA2N = c22935Au7A05.A2N();
                    componentTree = componentTree2;
                    A0x = AbstractC36812Hdg.A02(c1gbA2N, componentTree, c49632Go, abstractC89014Dc, i, i2);
                    break;
                case 13694:
                    Object obj6 = c49632Go.A05;
                    if (obj6 != null) {
                        C118825ig c118825ig7 = (C118825ig) obj6;
                        ComponentTree componentTree5 = (ComponentTree) HYL.A06(htz, c118825ig7);
                        if (componentTree5 != null) {
                            C41681s6 c41681s64 = componentTree5.A0V;
                            MigColorScheme migColorSchemeA004 = ((C22839AsX) AbstractC272018e.A05(82017)).A00(c118825ig7);
                            String string18 = htz.getString(38);
                            String string19 = htz.getString(36);
                            if (string18.equals("filled")) {
                                int iHashCode = string19.hashCode();
                                switch (iHashCode) {
                                    case -314765822:
                                        if (!string19.equals("primary")) {
                                            throw AbstractC10760Rg.A04("Unsupported button type: ", AbstractC22357AkI.A11(htz, "", 38));
                                        }
                                        String string20 = htz.getString(43);
                                        String str2 = SmartCaptureQpl.ANNOTATION_KEY_MEDIUM;
                                        if (string20 != null) {
                                            str2 = string20;
                                        }
                                        switch (str2) {
                                            case "large":
                                            case "x_large":
                                                C22824AsI c22824AsIA05 = C22825AsJ.A05(c41681s64);
                                                String string21 = htz.getString(42);
                                                c22824AsIA05.A2T(string21 != null ? string21 : "");
                                                c22824AsIA05.A2M(htz.getBoolean(40, true));
                                                EnumC94054aj enumC94054ajA0N = A0N(htz);
                                                C22825AsJ c22825AsJ = c22824AsIA05.A01;
                                                c22825AsJ.A05 = enumC94054ajA0N;
                                                HTZ htzB0l12 = htz.B0l(44);
                                                Drawable drawableA0B = null;
                                                if (htzB0l12 != null) {
                                                    String string22 = htzB0l12.getString(35);
                                                    String str3 = string22 != null ? string22 : "";
                                                    int i9 = htz.getInt(45, Integer.MIN_VALUE);
                                                    if (!str3.equals("") && i9 != Integer.MIN_VALUE) {
                                                        C45761zk c45761zk = (C45761zk) C272118f.A01(16710);
                                                        try {
                                                            EnumC34131dQ enumC34131dQA0H = A0H(str3);
                                                            if (16 == i9) {
                                                                enumC45771zl = EnumC45771zl.SIZE_16;
                                                            } else if (20 == i9) {
                                                                enumC45771zl = EnumC45771zl.SIZE_20;
                                                            } else if (28 == i9) {
                                                                enumC45771zl = EnumC45771zl.SIZE_28;
                                                            } else if (32 == i9) {
                                                                enumC45771zl = EnumC45771zl.SIZE_32;
                                                            } else {
                                                                if (40 != i9) {
                                                                    throw AbstractC10760Rg.A03("No icon size found for name: ", i9);
                                                                }
                                                                enumC45771zl = EnumC45771zl.SIZE_40;
                                                            }
                                                            drawableA0B = c45761zk.A0B(enumC34131dQA0H, enumC45771zl, migColorSchemeA004.B7P());
                                                        } catch (IllegalArgumentException unused) {
                                                        }
                                                    }
                                                }
                                                c22825AsJ.A02 = drawableA0B;
                                                c22825AsJ.A01 = htz.getInt(45, Integer.MIN_VALUE);
                                                c22824AsIA05.A2R(migColorSchemeA004);
                                                c22825AsJ.A03 = A0U(c118825ig7, htz);
                                                c1gbA2N = c22824AsIA05.A2N();
                                                break;
                                            case "small":
                                            case "medium":
                                            default:
                                                return A0d(c41681s64, componentTree5, migColorSchemeA004, c49632Go, abstractC89014Dc, c118825ig7, htz, i2, i, r17);
                                        }
                                    default:
                                        return A0e(c41681s64, componentTree5, migColorSchemeA004, c49632Go, abstractC89014Dc, c118825ig7, htz, string19, i2, i, iHashCode);
                                }
                            } else {
                                if (!string18.equals("flat")) {
                                    throw AbstractC10760Rg.A04("Unsupported button type: ", string18);
                                }
                                int iHashCode2 = string19.hashCode();
                                switch (iHashCode2) {
                                    case -314765822:
                                        if (!string19.equals("primary")) {
                                            throw AbstractC10760Rg.A04("Unsupported button type: ", AbstractC22357AkI.A11(htz, "", 38));
                                        }
                                        C22934Au6 c22934Au6A05 = C22933Au5.A05(c41681s64);
                                        String string23 = htz.getString(42);
                                        c22934Au6A05.A2T(string23 != null ? string23 : "");
                                        c22934Au6A05.A2M(htz.getBoolean(40, true));
                                        c22934Au6A05.A01.A01 = A0N(htz);
                                        c22934Au6A05.A2R(migColorSchemeA004);
                                        c22934Au6A05.A2Q(A0U(c118825ig7, htz));
                                        c1gbA2N = c22934Au6A05.A2N();
                                        break;
                                    default:
                                        return A0f(c41681s64, componentTree5, migColorSchemeA004, c49632Go, abstractC89014Dc, c118825ig7, htz, string19, i2, i, iHashCode2);
                                }
                            }
                            componentTree = componentTree5;
                            A0x = AbstractC36812Hdg.A02(c1gbA2N, componentTree, c49632Go, abstractC89014Dc, i, i2);
                            break;
                        } else {
                            Preconditions.checkNotNull(componentTree5);
                        }
                    } else {
                        Preconditions.checkNotNull(obj6);
                    }
                    throw C0RU.createAndThrow();
                case 13797:
                    float fAp73 = htz.Ap7(35, 0.0f);
                    List listA0J = htz.A0J();
                    if (fAp73 != 0.0f) {
                        if (fAp73 != 1.0f) {
                            InterfaceC44614KzY interfaceC44614KzYAD9 = ((HTZ) listA0J.get(0)).AD9(c49632Go, i, i2);
                            InterfaceC44614KzY interfaceC44614KzYAD92 = ((HTZ) listA0J.get(1)).AD9(c49632Go, i, i2);
                            int width = (int) (interfaceC44614KzYAD9.getWidth() + ((interfaceC44614KzYAD92.getWidth() - r5) * fAp73));
                            int height = (int) (interfaceC44614KzYAD9.getHeight() + ((interfaceC44614KzYAD92.getHeight() - r8) * fAp73));
                            ArrayList arrayList = new ArrayList();
                            C118825ig c118825ig8 = (C118825ig) c49632Go.A05;
                            if (c118825ig8 == null) {
                                throw AnonymousClass001.A0P("Calculate layout was called without a valid BloksContext");
                            }
                            if (((Pair) HYL.A06(htz, c118825ig8)) == null) {
                                throw AnonymousClass001.A0P("Controller for component returned null but it should have returned a Pair<Integer, Integer>");
                            }
                            if (htz.getBoolean(36, false)) {
                                HZy hZy = new HZy(c118825ig8, null, ((Number) r8.first).intValue(), HYL.A09(c118825ig8));
                                hZy.A0I(new C49452Fw(new C22944AuH(), Float.valueOf(1.0f - fAp73)));
                                C22835AsT c22835AsT = new C22835AsT(interfaceC44614KzYAD9, hZy);
                                HZy hZy2 = new HZy(c118825ig8, null, ((Number) r8.second).intValue(), HYL.A09(c118825ig8));
                                hZy2.A0I(new C49452Fw(new C22944AuH(), Float.valueOf(fAp73)));
                                C22835AsT c22835AsT2 = new C22835AsT(interfaceC44614KzYAD92, hZy2);
                                arrayList.add(c22835AsT);
                                arrayList.add(c22835AsT2);
                            } else {
                                arrayList.add(interfaceC44614KzYAD9);
                                arrayList.add(interfaceC44614KzYAD92);
                            }
                            A0x = new C22890AtN(abstractC89014Dc, arrayList, width, height);
                            break;
                        } else {
                            obj = listA0J.get(1);
                        }
                    } else {
                        obj = listA0J.get(0);
                    }
                    InterfaceC44614KzY interfaceC44614KzYAD93 = ((HTZ) obj).AD9(c49632Go, i, i2);
                    ArrayList arrayList2 = new ArrayList();
                    arrayList2.add(interfaceC44614KzYAD93);
                    A0x = new C22890AtN(abstractC89014Dc, arrayList2, interfaceC44614KzYAD93.getWidth(), interfaceC44614KzYAD93.getHeight());
                    break;
                case 13942:
                    Object obj7 = c49632Go.A05;
                    C06D.A02(obj7);
                    C118825ig c118825ig9 = (C118825ig) obj7;
                    Object objA062 = HYL.A06(htz, c118825ig9);
                    C06D.A02(objA062);
                    componentTree2 = (ComponentTree) ((C82663sU) objA062).A00;
                    C06D.A02(componentTree2);
                    C41681s6 c41681s65 = componentTree2.A0V;
                    C45761zk c45761zk2 = (C45761zk) C272118f.A01(16710);
                    MigColorScheme migColorSchemeA005 = ((C22839AsX) AbstractC272018e.A05(82017)).A00(c118825ig9);
                    float fAp74 = htz.Ap7(40, 32.0f);
                    C49312Fh c49312FhA05 = C49302Fg.A05(c41681s65, 0);
                    HTZ htzB0l13 = htz.B0l(36);
                    EnumC34131dQ enumC34131dQA0H2 = (htzB0l13 == null || (string4 = htzB0l13.getString(35)) == null) ? EnumC34131dQ.A4X : A0H(string4);
                    HTZ htzB0l14 = htz.B0l(38);
                    c49312FhA05.A2S(c45761zk2.A0B(enumC34131dQA0H2, EnumC45771zl.SIZE_32, migColorSchemeA005.CsG((htzB0l14 == null || (string3 = htzB0l14.getString(35)) == null) ? EnumC84673wg.A0B : AbstractC22879AtB.A01(string3))));
                    c49312FhA05.A2L(htz.getString(35));
                    c49312FhA05.A0p(fAp74);
                    c49312FhA05.A0a(fAp74);
                    c1gbA2N = c49312FhA05.A2N();
                    componentTree = componentTree2;
                    A0x = AbstractC36812Hdg.A02(c1gbA2N, componentTree, c49632Go, abstractC89014Dc, i, i2);
                    break;
                case 13982:
                    htzB0l2 = htz.B0l(35);
                    if (htzB0l2 == null) {
                        throw AnonymousClass001.A0P("Screen wrapper has no child");
                    }
                    HTZ htzB0l15 = htz.B0l(36);
                    if (htzB0l15 != null) {
                        int i10 = htzB0l15.A05;
                        if (AnonymousClass001.A1P(i10, 13690)) {
                            A0x = new C22835AsT(htzB0l2.AD9(c49632Go, i, i2), abstractC89014Dc);
                            break;
                        } else {
                            if (i10 == 13785) {
                                List list2 = (List) HTZ.A01(htzB0l15, 40);
                                if (list2 != null && !list2.isEmpty()) {
                                    Iterator it = list2.iterator();
                                    while (true) {
                                        if (it.hasNext()) {
                                            HTZ htz2 = (HTZ) it.next();
                                            if (htz2 != null && htz2.A05 == 13839) {
                                                HTZ htzB0l16 = htz2.B0l(-1);
                                                if (htzB0l16 != null) {
                                                    C27260CrY c27260CrY = new C27260CrY(c49632Go.A04, (C118825ig) c49632Go.A05, htzB0l16, c49632Go.A07);
                                                    InterfaceC44614KzY interfaceC44614KzYAD94 = htzB0l2.AD9(c49632Go, i, i2);
                                                    A0x = new C22835AsT(interfaceC44614KzYAD94, abstractC89014Dc, c27260CrY, interfaceC44614KzYAD94.getWidth(), interfaceC44614KzYAD94.getHeight(), 0, 0);
                                                    break;
                                                }
                                            }
                                        }
                                    }
                                }
                            } else {
                                AbstractC36971HgL.A02("BloksScreenNavbarUtils", "Navbar should be an instance of BloksScreenNavbar or BloksScreenNavbarV2");
                            }
                            A0x = new C22835AsT(htzB0l2.AD9(c49632Go, i, i2), abstractC89014Dc);
                        }
                    }
                    break;
                case 14081:
                    Object obj8 = c49632Go.A05;
                    if (obj8 != null) {
                        C118825ig c118825ig10 = (C118825ig) obj8;
                        Object objA063 = HYL.A06(htz, c118825ig10);
                        if (objA063 != null) {
                            componentTree2 = (ComponentTree) ((C82663sU) objA063).A00;
                            if (componentTree2 != null) {
                                C41681s6 c41681s66 = componentTree2.A0V;
                                MigColorScheme migColorSchemeA006 = ((C22839AsX) AbstractC272018e.A05(82017)).A00(c118825ig10);
                                C22957AuU c22957AuUA05 = C22945AuI.A05(c41681s66);
                                C24750yX.A0G(c118825ig10, 0);
                                C24750yX.A0G(c41681s66, 1);
                                ImmutableList.Builder builder = ImmutableList.builder();
                                List<HTZ> listAeZ = htz.AeZ(35);
                                C24750yX.A0C(listAeZ);
                                for (HTZ htz3 : listAeZ) {
                                    ImmutableList.Builder builder2 = ImmutableList.builder();
                                    String string24 = htz3.getString(35);
                                    if (string24 != null && string24.length() != 0) {
                                        InterfaceC90634Ku interfaceC90634Ku = AbstractC43861wL.A04;
                                        C24750yX.A0D(interfaceC90634Ku);
                                        builder2.add((Object) new C1086258j(null, null, interfaceC90634Ku, null, migColorSchemeA006, string24, null, null, null, 1, 0L, true));
                                    }
                                    List<HTZ> listAeZ2 = htz3.AeZ(32);
                                    C24750yX.A0C(listAeZ2);
                                    for (HTZ htz4 : listAeZ2) {
                                        int i11 = htz4.A05;
                                        if (i11 == 14116) {
                                            HTZ htzB0l17 = htz4.B0l(38);
                                            if (htzB0l17 == null) {
                                                throw AnonymousClass001.A0O();
                                            }
                                            objA00 = new C1087959a(c118825ig10, htzB0l17, htz4.AnO(35));
                                        } else {
                                            HTZ htzB0l18 = htz4.B0l(41);
                                            if (htzB0l18 == null) {
                                                throw AnonymousClass001.A0O();
                                            }
                                            HTZ htzB0l19 = htz4.B0l(40);
                                            HTZ htzB0l20 = htz4.B0l(36);
                                            if (i11 != 14079) {
                                                throw C18N.A0k();
                                            }
                                            String string25 = htz4.getString(38);
                                            String str4 = string25 != null ? string25 : "regular";
                                            if (!str4.equals("disabled") && !str4.equals("regular")) {
                                                throw AnonymousClass001.A0L("The value of list item state isn't supported.");
                                            }
                                            boolean zEquals = str4.equals("regular");
                                            HTZ htzB0l21 = htz4.B0l(35);
                                            C82663sU c82663sU2 = null;
                                            c1083556vA00 = null;
                                            C1083556v c1083556vA00 = null;
                                            c82663sU2 = null;
                                            if (htzB0l21 != null) {
                                                int i12 = htzB0l21.A05;
                                                if (i12 == 14077) {
                                                    InterfaceC44543KyP interfaceC44543KyPAnO2 = htzB0l21.AnO(36);
                                                    c22959AuW = interfaceC44543KyPAnO2 == null ? null : new C22959AuW(c118825ig10, htzB0l21, interfaceC44543KyPAnO2, 2);
                                                } else {
                                                    if (i12 == 14076) {
                                                        boolean z8 = htzB0l21.getBoolean(35, false);
                                                        InterfaceC44543KyP interfaceC44543KyPAnO3 = htzB0l21.AnO(36);
                                                        c82663sU = new C82663sU(interfaceC44543KyPAnO3 != null ? new C22959AuW(c118825ig10, htzB0l21, interfaceC44543KyPAnO3, 0) : null, AbstractC26530CfE.A00(migColorSchemeA006, "", z8));
                                                    } else if (i12 == 16273) {
                                                        HTZ htzB0l22 = htzB0l21.B0l(35);
                                                        c82663sU = null;
                                                        if (htzB0l22 != null) {
                                                            if (htzB0l22.A05 != 14070) {
                                                                throw C18N.A0k();
                                                            }
                                                            HTZ htzB0l23 = htzB0l22.B0l(35);
                                                            if (htzB0l23 == null) {
                                                                throw AnonymousClass001.A0P("Required value was null.");
                                                            }
                                                            String string26 = htzB0l23.getString(35);
                                                            if (string26 == null) {
                                                                throw AnonymousClass001.A0P("Required value was null.");
                                                            }
                                                            EnumC34131dQ enumC34131dQA0H3 = A0H(string26);
                                                            HTZ htzB0l24 = htzB0l22.B0l(36);
                                                            if (htzB0l24 == null) {
                                                                throw AnonymousClass001.A0P("Required value was null.");
                                                            }
                                                            EnumC45781zm enumC45781zm = EnumC45781zm.A0J;
                                                            U9Q u9qA00 = AbstractC22879AtB.A00(htzB0l24);
                                                            if (u9qA00 instanceof EnumC45781zm) {
                                                                enumC45781zm = (EnumC45781zm) u9qA00;
                                                            }
                                                            C24750yX.A0G(enumC34131dQA0H3, 0);
                                                            EnumC45771zl enumC45771zl2 = EnumC45771zl.SIZE_32;
                                                            C24750yX.A0G(enumC45781zm, 0);
                                                            c1083556vA00 = AbstractC22601AoK.A00(enumC34131dQA0H3, enumC45771zl2, enumC45781zm, migColorSchemeA006, "");
                                                            InterfaceC44543KyP interfaceC44543KyPAnO4 = htzB0l21.AnO(36);
                                                            if (interfaceC44543KyPAnO4 != null) {
                                                                c22959AuW = new C22959AuW(c118825ig10, htzB0l21, interfaceC44543KyPAnO4, 1);
                                                            }
                                                        }
                                                    }
                                                    c82663sU2 = c82663sU;
                                                }
                                                c82663sU = new C82663sU(c22959AuW, c1083556vA00);
                                                c82663sU2 = c82663sU;
                                            }
                                            if (!zEquals || c82663sU2 == null) {
                                                ubw = null;
                                                if (c82663sU2 == null) {
                                                    obj2 = null;
                                                }
                                                ImmutableList.Builder builder3 = ImmutableList.builder();
                                                C5CF c5cf = C5CF.A0A;
                                                LinkedList linkedList = new LinkedList();
                                                E7D e7dA01 = null;
                                                e7dA01 = null;
                                                if (htzB0l20 != null) {
                                                    if (htzB0l20.A05 != 14067) {
                                                        throw C18N.A0k();
                                                    }
                                                    HTZ htzB0l25 = htzB0l20.B0l(40);
                                                    if (htzB0l25 == null) {
                                                        HTZ htzB0l26 = htzB0l20.B0l(38);
                                                        if (htzB0l26 == null) {
                                                            HTZ htzB0l27 = htzB0l20.B0l(41);
                                                            if (htzB0l27 != null) {
                                                                if (htzB0l27.A05 != 14071) {
                                                                    throw C18N.A0k();
                                                                }
                                                                String string27 = htzB0l27.getString(36);
                                                                if (string27 != null && string27.length() != 0) {
                                                                    float fAp75 = htzB0l27.Ap7(35, -1.0f);
                                                                    EnumC53302Zg enumC53302Zg = EnumC53302Zg.CIRCULAR;
                                                                    Uri uriA04 = C0C4.A04(string27);
                                                                    C53292Zf c53292Zf = AbstractC53282Ze.A09;
                                                                    if (fAp75 != -1.0f) {
                                                                        C2N6.A06(c53292Zf);
                                                                        c53292Zf = new C53292Zf(3.0f, 3.0f, fAp75, 30.0f, 2.25f, 10, 40, 15, 20, 26);
                                                                        enumC53302Zg = EnumC53302Zg.ROUND_RECT;
                                                                    }
                                                                    e7dA01 = AbstractC157497a8.A00(uriA04, c53292Zf, enumC53302Zg, migColorSchemeA006);
                                                                }
                                                            }
                                                        } else {
                                                            if (htzB0l26.A05 != 14074) {
                                                                throw C18N.A0k();
                                                            }
                                                            String string28 = htzB0l26.getString(38);
                                                            e7dA01 = (string28 == null || string28.length() == 0) ? null : AbstractC157497a8.A01(C0C4.A04(string28), AbstractC53282Ze.A09, EnumC53302Zg.CIRCULAR, migColorSchemeA006, "", 0);
                                                        }
                                                    } else {
                                                        if (htzB0l25.A05 != 14070) {
                                                            throw C18N.A0k();
                                                        }
                                                        HTZ htzB0l28 = htzB0l25.B0l(35);
                                                        if (htzB0l28 == null) {
                                                            throw AnonymousClass001.A0P("Required value was null.");
                                                        }
                                                        String string29 = htzB0l28.getString(35);
                                                        if (string29 == null) {
                                                            throw AnonymousClass001.A0P("Required value was null.");
                                                        }
                                                        EnumC34131dQ enumC34131dQA0H4 = A0H(string29);
                                                        HTZ htzB0l29 = htzB0l25.B0l(36);
                                                        if (htzB0l29 == null) {
                                                            throw AnonymousClass001.A0P("Required value was null.");
                                                        }
                                                        U9Q u9qA002 = AbstractC22879AtB.A00(htzB0l29);
                                                        HTZ htzB0l30 = htzB0l25.B0l(140);
                                                        if (htzB0l30 != null) {
                                                            C83K c83kA00 = C83J.A00(enumC34131dQA0H4, u9qA002, AbstractC22879AtB.A00(htzB0l30));
                                                            C109605Cd c109605Cd = new C109605Cd();
                                                            c109605Cd.A01 = migColorSchemeA006;
                                                            c109605Cd.A00 = c83kA00;
                                                            e7dA01 = c109605Cd;
                                                        } else {
                                                            C24750yX.A0G(enumC34131dQA0H4, 0);
                                                            EnumC45771zl enumC45771zl3 = EnumC45771zl.SIZE_32;
                                                            C24750yX.A0G(u9qA002, 0);
                                                            e7dA01 = new C57C(enumC34131dQA0H4, enumC45771zl3, u9qA002, migColorSchemeA006, "", 0);
                                                        }
                                                    }
                                                }
                                                string5 = htzB0l18.getString(41);
                                                if (string5 == null) {
                                                    int length3 = string5.length();
                                                    String strA06 = string5;
                                                    if (length3 == 0) {
                                                        HTZ htzB0l31 = htzB0l18.B0l(40);
                                                        strA06 = htzB0l31 != null ? A06(c41681s66, migColorSchemeA006, c118825ig10, htzB0l31) : "";
                                                    }
                                                    InterfaceC162287iU interfaceC162287iUA00 = htzB0l18.getInt(38, 1) == 1 ? AbstractC1083856y.A00(strA06) : AbstractC113435Tt.A00(strA06);
                                                    InterfaceC162297iV interfaceC162297iVA00 = null;
                                                    if (htzB0l19 != null) {
                                                        String string30 = htzB0l19.getString(41);
                                                        if (string30 != null) {
                                                            int length4 = string30.length();
                                                            String strA062 = string30;
                                                            if (length4 == 0) {
                                                                HTZ htzB0l32 = htzB0l19.B0l(40);
                                                                strA062 = htzB0l32 != null ? A06(c41681s66, migColorSchemeA006, c118825ig10, htzB0l32) : "";
                                                            }
                                                            interfaceC162297iVA00 = htzB0l19.getInt(38, 1) == 1 ? AnonymousClass570.A00(strA062) : AbstractC22743Aqr.A00(strA062);
                                                        }
                                                    }
                                                    if (obj2 != null) {
                                                        builder3.add(obj2);
                                                    }
                                                    Context context5 = c41681s66.A0C;
                                                    C24750yX.A0C(context5);
                                                    C79793nF c79793nF = C79793nF.A02;
                                                    C5CH c5ch = C5CH.A05;
                                                    if (htzB0l18.A05 != 14075) {
                                                        throw C18N.A0k();
                                                    }
                                                    HTZ htzB0l33 = htzB0l18.B0l(43);
                                                    if (htzB0l33 == null) {
                                                        throw AnonymousClass001.A0O();
                                                    }
                                                    C29T c29tA0M = A0M(htzB0l33);
                                                    Layout.Alignment alignment2 = Layout.Alignment.ALIGN_NORMAL;
                                                    int i13 = AbstractC49822Hj.A03(c29tA0M).textSizeSp;
                                                    Typeface typefaceA00 = AbstractC49822Hj.A04(c29tA0M).A00(context5);
                                                    HTZ htzB0l34 = htzB0l18.B0l(42);
                                                    if (htzB0l34 == null) {
                                                        throw AnonymousClass001.A0O();
                                                    }
                                                    int iCsG = zEquals ? migColorSchemeA006.CsG(AbstractC22879AtB.A00(htzB0l34)) : migColorSchemeA006.Ak8();
                                                    int i14 = htzB0l18.getInt(38, Integer.MAX_VALUE);
                                                    C5CG c5cg = new C5CG(typefaceA00, alignment2, i13, iCsG, i14 != 0 ? i14 : Integer.MAX_VALUE, true);
                                                    if (htzB0l19 != null) {
                                                        if (htzB0l19.A05 != 14075) {
                                                            throw C18N.A0k();
                                                        }
                                                        HTZ htzB0l35 = htzB0l19.B0l(43);
                                                        if (htzB0l35 == null) {
                                                            throw AnonymousClass001.A0O();
                                                        }
                                                        C29T c29tA0M2 = A0M(htzB0l35);
                                                        int i15 = AbstractC49822Hj.A03(c29tA0M2).textSizeSp;
                                                        Typeface typefaceA002 = AbstractC49822Hj.A04(c29tA0M2).A00(context5);
                                                        HTZ htzB0l36 = htzB0l19.B0l(42);
                                                        if (htzB0l36 == null) {
                                                            throw AnonymousClass001.A0O();
                                                        }
                                                        c5ch = new C5CH(typefaceA002, i15, zEquals ? migColorSchemeA006.CsG(AbstractC22879AtB.A00(htzB0l36)) : migColorSchemeA006.Ak8(), true, false);
                                                    }
                                                    C24750yX.A0B(c5ch);
                                                    C5CF c5cf2 = new C5CF(c5cg, c5ch, c79793nF, 56, 16, 16, 0, 0, 16, 0);
                                                    if (ubw != null) {
                                                        linkedList.add(C5Z0.A00(ubw, null, migColorSchemeA006, null, null, "android.widget.Button", false, false));
                                                    }
                                                    objA00 = C5CK.A00(interfaceC162287iUA00, interfaceC162297iVA00, e7dA01, c5cf2, builder3, null, linkedList, 0L);
                                                }
                                            } else {
                                                ubw = (UBW) c82663sU2.A00;
                                            }
                                            obj2 = c82663sU2.A01;
                                            ImmutableList.Builder builder32 = ImmutableList.builder();
                                            C5CF c5cf3 = C5CF.A0A;
                                            LinkedList linkedList2 = new LinkedList();
                                            E7D e7dA012 = null;
                                            e7dA012 = null;
                                            if (htzB0l20 != null) {
                                            }
                                            string5 = htzB0l18.getString(41);
                                            if (string5 == null) {
                                            }
                                        }
                                        builder2.add(objA00);
                                    }
                                    builder.add((Object) builder2.build());
                                }
                                ImmutableList immutableListBuild = builder.build();
                                C24750yX.A0C(immutableListBuild);
                                c22957AuUA05.A2P(immutableListBuild);
                                c22957AuUA05.A19(View.MeasureSpec.getSize(i2));
                                c22957AuUA05.A1J(View.MeasureSpec.getSize(i));
                                if (AnonymousClass050.isZeroAlphaLoggingEnabled) {
                                    c22957AuUA05.A0D();
                                }
                                c1gbA2N = c22957AuUA05.A01;
                                componentTree = componentTree2;
                                A0x = AbstractC36812Hdg.A02(c1gbA2N, componentTree, c49632Go, abstractC89014Dc, i, i2);
                                break;
                            } else {
                                C06D.A02(componentTree2);
                            }
                        } else {
                            C06D.A02(objA063);
                        }
                    } else {
                        C06D.A02(obj8);
                    }
                    throw C0RU.createAndThrow();
                case 14093:
                    HTZ htzB0l37 = htz.B0l(36);
                    if (htzB0l37 == null) {
                        throw AnonymousClass001.A0P("bk.cds.bottomsheet.Wrapper has no content.");
                    }
                    int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i2), Integer.MIN_VALUE);
                    HTZ htzB0l38 = htz.B0l(40);
                    if (htzB0l38 != null) {
                        InterfaceC44614KzY interfaceC44614KzYAD95 = htzB0l38.AD9(c49632Go, i, iMakeMeasureSpec);
                        C24750yX.A0C(interfaceC44614KzYAD95);
                        C49502Gb c49502Gb = C49502Gb.$redex_init_class;
                        c36667HbGA00 = C36653Hb2.A00(c49632Go, interfaceC44614KzYAD95, htzB0l38, null, AbstractC49552Gg.A00(i, iMakeMeasureSpec));
                    } else {
                        c36667HbGA00 = null;
                    }
                    int size = View.MeasureSpec.getSize(i2);
                    int iA003 = c36667HbGA00 != null ? c36667HbGA00.A01.A00() : 0;
                    InterfaceC44614KzY interfaceC44614KzYAD96 = htzB0l37.AD9(c49632Go, i, View.MeasureSpec.makeMeasureSpec(size - iA003, Integer.MIN_VALUE));
                    C24750yX.A0C(interfaceC44614KzYAD96);
                    A0x = new C22835AsT(interfaceC44614KzYAD96, abstractC89014Dc, c36667HbGA00, View.MeasureSpec.getSize(i), interfaceC44614KzYAD96.getHeight() + iA003, 0, iA003);
                    break;
                case 15728:
                    HTZ htzB0l39 = htz.B0l(35);
                    if (htzB0l39 == null) {
                        A0x = new C22749Aqz(abstractC89014Dc, null, 24, 24);
                        break;
                    } else {
                        int iA004 = (int) AbstractC36540HXt.A00(htzB0l39, 24.0f, 36);
                        A0x = new C22749Aqz(abstractC89014Dc, null, iA004, iA004);
                        break;
                    }
                case 15761:
                    Object obj9 = c49632Go.A05;
                    if (obj9 == null) {
                        throw AnonymousClass001.A0P("Required value was null.");
                    }
                    C118825ig c118825ig11 = (C118825ig) obj9;
                    ComponentTree componentTree6 = (ComponentTree) HYL.A06(htz, c118825ig11);
                    if (componentTree6 == null) {
                        throw AnonymousClass001.A0P("Required value was null.");
                    }
                    C41681s6 c41681s67 = componentTree6.A0V;
                    MigColorScheme migColorSchemeA007 = ((C22839AsX) AbstractC272018e.A05(82017)).A00(c118825ig11);
                    Context context6 = c41681s67.A0C;
                    C24750yX.A0C(context6);
                    GradientDrawable gradientDrawable = new GradientDrawable();
                    if (htz.B0l(140) != null) {
                        gradientDrawable.setColor(A02(migColorSchemeA007, htz, 140));
                    }
                    int iA005 = C0CS.A00(context6, htz.Ap7(36, 0.0f));
                    if (iA005 > 0 && htz.B0l(35) != null) {
                        gradientDrawable.setStroke(iA005, A02(migColorSchemeA007, htz, 35));
                    }
                    HTZ htzB0l40 = htz.B0l(40);
                    if (htzB0l40 != null) {
                        return A0W(context6, gradientDrawable, c41681s67, componentTree6, migColorSchemeA007, c49632Go, abstractC89014Dc, htz, htzB0l40, i2, i);
                    }
                    Object objA0F = gradientDrawable;
                    if (htz.B0l(38) != null) {
                        GradientDrawable gradientDrawable2 = new GradientDrawable();
                        gradientDrawable2.setColor(A02(migColorSchemeA007, htz, 38));
                        objA0F = AbstractC22358AkJ.A0F(gradientDrawable2, gradientDrawable);
                    }
                    AnonymousClass273 anonymousClass273A01 = AbstractC474926y.A01(c41681s67, null);
                    anonymousClass273A01.A1Q((Drawable) objA0F);
                    anonymousClass273A01.A19(View.MeasureSpec.getSize(i2));
                    anonymousClass273A01.A1J(View.MeasureSpec.getSize(i));
                    c1gbA2N = anonymousClass273A01.A00;
                    componentTree = componentTree6;
                    A0x = AbstractC36812Hdg.A02(c1gbA2N, componentTree, c49632Go, abstractC89014Dc, i, i2);
                    break;
                    break;
                case 15778:
                    A0x = new C22749Aqz(abstractC89014Dc, null, View.MeasureSpec.getMode(i) == 0 ? 0 : View.MeasureSpec.getSize(i), View.MeasureSpec.getMode(i2) == 0 ? 0 : View.MeasureSpec.getSize(i2));
                    break;
                case 16584:
                    int iA006 = A00(i);
                    int iA007 = A00(i2);
                    A0x = new C22749Aqz(abstractC89014Dc, new Rect(0, 0, iA006, iA007), iA006, iA007);
                    break;
                case 16675:
                    C24750yX.A0G(abstractC89014Dc, 2);
                    Object obj10 = c49632Go.A05;
                    if (obj10 == null) {
                        throw AnonymousClass001.A0O();
                    }
                    C118825ig c118825ig12 = (C118825ig) obj10;
                    htzB0l2 = htz.B0l(36);
                    if (htzB0l2 == null) {
                        throw AnonymousClass001.A0T("Expected content in screen wrapper but found none");
                    }
                    EBX ebx = (EBX) c118825ig12.A01.get(R.id._name_removed__res_0x7f0b0259);
                    if (ebx instanceof E9C) {
                        E9C e9c = (E9C) ebx;
                        if (htz.B0l(35) != null) {
                            A0x = e9c.Bda(c49632Go, abstractC89014Dc, htzB0l2, htz.B0l(35), i, i2);
                            break;
                        }
                    }
                    break;
                default:
                    return A0s(c49632Go, abstractC89014Dc, htz, i2, i, i3);
            }
        } else {
            AbstractC36971HgL.A02("ComponentMapper", String.format("Attempting to calculateLayoutForComponent for unrecognized component style id %s", Integer.valueOf(i3)));
            A0x = A0x(abstractC89014Dc, View.MeasureSpec.getMode(i) == 1073741824 ? View.MeasureSpec.getSize(i) : 0, View.MeasureSpec.getMode(i2) == 1073741824 ? View.MeasureSpec.getSize(i2) : 0);
        }
        C24750yX.A0F(A0x);
        return A0x;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:536:0x0279  */
    /* JADX WARN: Removed duplicated region for block: B:613:0x04be  */
    /* JADX WARN: Removed duplicated region for block: B:652:0x055e  */
    /* JADX WARN: Removed duplicated region for block: B:688:0x05f4  */
    /* JADX WARN: Removed duplicated region for block: B:739:0x070a  */
    /* JADX WARN: Removed duplicated region for block: B:776:0x07a8  */
    /* JADX WARN: Removed duplicated region for block: B:782:0x07bc  */
    /* JADX WARN: Removed duplicated region for block: B:785:0x07ca  */
    /* JADX WARN: Removed duplicated region for block: B:788:0x0810  */
    /* JADX WARN: Removed duplicated region for block: B:825:0x08b0  */
    /* JADX WARN: Removed duplicated region for block: B:842:0x090f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public AbstractC89014Dc A1E(C118825ig c118825ig, HTZ htz) throws C39712Ith {
        C4H0 c22875At7;
        AbstractC22866Asy c22868At0;
        Integer num;
        Object c22963Aua;
        HTZ htzB0l;
        String string;
        AbstractC36968HgI abstractC36968HgI;
        Rect rect;
        List arrayList;
        HZy hZy;
        C49452Fw c49452Fw;
        HTZ htzB0l2;
        String str;
        InterfaceC162197iL interfaceC162197iLA01;
        C36588HZz c36588HZz;
        C4H0 c22840AsY;
        HZy hZy2;
        HZy hZy3;
        String string2;
        C24750yX.A0G(c118825ig, 0);
        int i = htz.A05;
        if (AbstractC33121bL.A0Q(i)) {
            return new C22837AsV(htz.A04);
        }
        if (!A19(i)) {
            AbstractC36971HgL.A02("ComponentMapper", String.format("Attempting to createRenderUnit for unrecognized component style id %s", AnonymousClass001.A1Z(i)));
            return null;
        }
        switch (i) {
            case 13317:
                C22873At5 c22873At5 = (C22873At5) HYL.A06(htz, c118825ig);
                int iA00 = AbstractC22843Asb.A00(htz);
                long j = htz.A04;
                Preconditions.checkNotNull(c22873At5);
                C36821Hdp c36821Hdp = c22873At5.A01;
                Context context = c118825ig.A00;
                C24750yX.A0G(context, 1);
                int iIntValue = A12(htz).intValue();
                if (iIntValue != 0) {
                    C22981Aus c22981AusA05 = C22980Aur.A00.A05(context, htz);
                    if (iIntValue != 1) {
                        c22868At0 = new CEL(c22981AusA05.A01, c22981AusA05.A02);
                    } else {
                        List<HTZ> listA0J = htz.A0J();
                        C24750yX.A0C(listA0J);
                        ArrayList arrayList2 = new ArrayList(AnonymousClass177.A1Q(listA0J, 10));
                        for (HTZ htz2 : listA0J) {
                            if (htz2 == null) {
                                C24750yX.A0F(htz2);
                            }
                            arrayList2.add(Integer.valueOf(C22980Aur.A03(htz2) ? c22981AusA05.A02 : C22980Aur.A00(htz2)));
                        }
                        c22868At0 = new C22982Aut(new C36975HgP(arrayList2, 0), c22981AusA05.A01, c22981AusA05.A02);
                    }
                } else {
                    int iA002 = AbstractC22864Asw.A00(htz);
                    boolean z = false;
                    boolean z2 = htz.getBoolean(73, false);
                    List listA0J2 = htz.A0J();
                    C24750yX.A0C(listA0J2);
                    Iterator it = listA0J2.iterator();
                    while (true) {
                        if (it.hasNext()) {
                            Object next = it.next();
                            HTZ htz3 = (HTZ) next;
                            if (htz3 == null) {
                                C24750yX.A0F(htz3);
                            }
                            if (AbstractC22871At3.A00(htz3)) {
                                if (next != null) {
                                    z = true;
                                }
                            }
                        }
                    }
                    c22868At0 = new C22868At0(iA002, z2, z);
                }
                C22842Asa c22842Asa = new C22842Asa(c22868At0, c36821Hdp, j);
                Integer numA12 = A12(htz);
                Integer num2 = C0RG.A01;
                if (numA12 == num2) {
                    c22842Asa.A0I(new C49452Fw(new C22970Auh(), htz));
                }
                c22842Asa.A07 = c22873At5.A03;
                if (htz.getBoolean(67, false)) {
                    int iA003 = (int) AbstractC36540HXt.A00(htz, context.getResources().getDisplayMetrics().density * 4.0f, 71);
                    HTZ htzB0l3 = htz.B0l(70);
                    int iA004 = htzB0l3 != null ? AbstractC36660Hb9.A00(c118825ig, htzB0l3, 0) : -7829368;
                    HTZ htzB0l4 = htz.B0l(78);
                    int iA005 = htzB0l4 != null ? AbstractC36660Hb9.A00(c118825ig, htzB0l4, 0) : 0;
                    boolean z3 = htz.getBoolean(68, false);
                    int iA006 = (int) AbstractC36540HXt.A00(htz, 0.0f, 72);
                    C22992Av3 c22992Av3 = c22873At5.A08;
                    HTZ htzB0l5 = htz.B0l(87);
                    if (htzB0l5 != null) {
                        int iA007 = (int) AbstractC36540HXt.A00(htzB0l5, 0.0f, 42);
                        int iA008 = (int) AbstractC36540HXt.A00(htzB0l5, 0.0f, 40);
                        int iA009 = (int) AbstractC36540HXt.A00(htzB0l5, 0.0f, 41);
                        int iA0010 = (int) AbstractC36540HXt.A00(htzB0l5, 0.0f, 35);
                        int iA0011 = (int) AbstractC36540HXt.A00(htzB0l5, 0.0f, 36);
                        int iA0012 = (int) AbstractC36540HXt.A00(htzB0l5, 0.0f, 38);
                        if (iA007 == 0) {
                            iA007 = iA0011;
                        }
                        if (iA009 == 0) {
                            iA009 = iA0012;
                        }
                        rect = new Rect(iA007, iA008, iA009, iA0010);
                    } else {
                        int iA0013 = (int) AbstractC36540HXt.A00(htz, 0.0f, 76);
                        rect = new Rect(iA0013, iA0013, iA0013, iA0013);
                    }
                    if (htz.B0l(81) == null) {
                        boolean z4 = htz.B0l(87) != null;
                        float fA00 = AbstractC36540HXt.A00(htz, 0.0f, 90);
                        float fA002 = AbstractC36540HXt.A00(htz, 0.0f, 89);
                        float fA003 = AbstractC36540HXt.A00(htz, 0.0f, 93);
                        if (fA003 == 0.0f) {
                            fA003 = 0.5f;
                        }
                        float fAp7 = htz.Ap7(91, 0.0f);
                        if (fAp7 < 0.0f || fAp7 > 1.0f) {
                            throw AnonymousClass001.A0T("Error parsing scroll indicator's shadow opacity: it should be in range [0..1]");
                        }
                        HTZ htzB0l6 = htz.B0l(88);
                        C22989Av0 c22989Av0 = new C22989Av0(htzB0l6 != null ? AbstractC36660Hb9.A00(c118825ig, htzB0l6, 0) : 0, fA00, fA002, fAp7, fA003);
                        if (c22992Av3 != null && c22992Av3.A04 == iA004 && c22992Av3.A03 == iA005 && c22992Av3.A06 == iA003 && c22992Av3.A05 == iA006 && c22992Av3.A09 == z3 && c22992Av3.A07.equals(rect) && c22992Av3.A0A == z4) {
                            C22989Av0 c22989Av02 = c22992Av3.A08;
                            if (c22989Av02.A01 != c22989Av0.A01 || c22989Av02.A00 != c22989Av0.A00 || c22989Av02.A02 != c22989Av0.A02 || c22989Av02.A03 != c22989Av0.A03 || c22989Av02.A04 != c22989Av0.A04) {
                            }
                            c22842Asa.A0O(new C22990Av1(c22992Av3, htz.getBoolean(77, false)));
                            arrayList = c22842Asa.A08;
                            if (arrayList == null) {
                            }
                            arrayList.add(c22992Av3);
                        } else {
                            c22992Av3 = new C22992Av3(rect, c22989Av0, iA004, iA005, iA003, iA006, z3, z4);
                            c22873At5.A08 = c22992Av3;
                            c22842Asa.A0O(new C22990Av1(c22992Av3, htz.getBoolean(77, false)));
                            arrayList = c22842Asa.A08;
                            if (arrayList == null) {
                                arrayList = new ArrayList();
                                c22842Asa.A08 = arrayList;
                            }
                            arrayList.add(c22992Av3);
                        }
                    }
                    return hZy2;
                }
                InterfaceC44543KyP interfaceC44543KyPAnO = htz.AnO(50);
                if (interfaceC44543KyPAnO != null) {
                    c22842Asa.A0O(new C23208Az0(c118825ig, htz, interfaceC44543KyPAnO));
                }
                InterfaceC44543KyP interfaceC44543KyPAnO2 = htz.AnO(61);
                if (interfaceC44543KyPAnO2 != null) {
                    c22842Asa.A0O(new C23207Ayz(c118825ig, htz, interfaceC44543KyPAnO2));
                }
                InterfaceC44543KyP interfaceC44543KyPAnO3 = htz.AnO(49);
                if (interfaceC44543KyPAnO3 != null) {
                    ViewGroup.MarginLayoutParams marginLayoutParams = C22965Auc.A01;
                    C22968Auf c22968Auf = new C22968Auf(c118825ig, htz, interfaceC44543KyPAnO3);
                    C22965Auc c22965Auc = new C22965Auc();
                    c22965Auc.A00 = c22968Auf;
                    c22842Asa.A0O(c22965Auc);
                }
                String string3 = htz.getString(54);
                if (string3 != null) {
                    try {
                        switch (string3.hashCode()) {
                            case -1364013995:
                                if (string3.equals("center")) {
                                    num = num2;
                                    break;
                                }
                                throw AbstractC22357AkI.A0g("can't parse unknown snap gravity: ", string3);
                            case 100571:
                                if (string3.equals("end")) {
                                    num = C0RG.A0C;
                                    break;
                                }
                                throw AbstractC22357AkI.A0g("can't parse unknown snap gravity: ", string3);
                            case 3387192:
                                if (string3.equals("none")) {
                                    num = C0RG.A0N;
                                    break;
                                }
                                throw AbstractC22357AkI.A0g("can't parse unknown snap gravity: ", string3);
                            case 109757538:
                                if (string3.equals("start")) {
                                    num = C0RG.A00;
                                    break;
                                }
                                throw AbstractC22357AkI.A0g("can't parse unknown snap gravity: ", string3);
                            default:
                                throw AbstractC22357AkI.A0g("can't parse unknown snap gravity: ", string3);
                        }
                    } catch (C39712Ith unused) {
                        throw AnonymousClass001.A0T("Invalid snap gravity value");
                    }
                }
                num = C0RG.A0N;
                if (num != C0RG.A0N) {
                    String string4 = htz.getString(69);
                    if (string4 != null) {
                        try {
                            if (string4.equals(Property.RASTER_RESAMPLING_LINEAR)) {
                                num2 = C0RG.A00;
                            } else if (!string4.equals("pager")) {
                                throw AbstractC22357AkI.A0g("can't parse unknown snap style: ", string4);
                            }
                        } catch (C39712Ith unused2) {
                            throw AnonymousClass001.A0T("Invalid snap style value");
                        }
                    }
                    Float fValueOf = Float.valueOf(AbstractC36540HXt.A00(htz, 0.0f, 45));
                    AbstractC36968HgI abstractC36968HgI2 = c22873At5.A07;
                    int iIntValue2 = num2.intValue();
                    int iIntValue3 = num.intValue();
                    if (iIntValue2 != 0) {
                        if (iIntValue3 != 0 && iIntValue3 != 1 && iIntValue3 != 2) {
                            throw AbstractC10760Rg.A04("Invalid gravity type :", QAQ.A00(num));
                        }
                        if (abstractC36968HgI2 instanceof C22962AuZ) {
                            C51328Oqh c51328Oqh = ((C22962AuZ) abstractC36968HgI2).A00;
                            if (c51328Oqh.A03 == num) {
                                abstractC36968HgI = abstractC36968HgI2;
                                if (!AbstractC36679HbS.A00(c51328Oqh.A02, fValueOf)) {
                                    C22962AuZ c22962AuZ = new C22962AuZ();
                                    C51328Oqh c51328Oqh2 = new C51328Oqh();
                                    c51328Oqh2.A03 = num;
                                    c51328Oqh2.A02 = fValueOf;
                                    c22962AuZ.A00 = c51328Oqh2;
                                    abstractC36968HgI = c22962AuZ;
                                }
                            }
                        }
                        return hZy2;
                    }
                    if (iIntValue3 != 0 && iIntValue3 != 1 && iIntValue3 != 2) {
                        throw AbstractC10760Rg.A04("Invalid gravity type :", QAQ.A00(num));
                    }
                    if (abstractC36968HgI2 instanceof C23178AyW) {
                        C51328Oqh c51328Oqh3 = ((C23178AyW) abstractC36968HgI2).A00;
                        if (c51328Oqh3.A03 == num) {
                            abstractC36968HgI = abstractC36968HgI2;
                            if (!AbstractC36679HbS.A00(c51328Oqh3.A02, fValueOf)) {
                                C23178AyW c23178AyW = new C23178AyW();
                                C51328Oqh c51328Oqh4 = new C51328Oqh();
                                c51328Oqh4.A03 = num;
                                c51328Oqh4.A02 = fValueOf;
                                c23178AyW.A00 = c51328Oqh4;
                                abstractC36968HgI = c23178AyW;
                            }
                        }
                    }
                    return hZy2;
                    c22842Asa.A06 = abstractC36968HgI;
                    c22873At5.A07 = abstractC36968HgI;
                    c22873At5.A09 = num;
                    InterfaceC44543KyP interfaceC44543KyPAnO4 = htz.AnO(51);
                    InterfaceC44543KyP interfaceC44543KyPAnO5 = htz.AnO(97);
                    if (interfaceC44543KyPAnO4 != null || interfaceC44543KyPAnO5 != null) {
                        c22842Asa.A0O(new C23210Az2(abstractC36968HgI, c118825ig, htz));
                    }
                }
                if (A12(htz).intValue() != 0) {
                    Rect rect2 = C22980Aur.A00.A05(context, htz).A04;
                    if (rect2.left != 0 || rect2.top != 0 || rect2.right != 0 || rect2.bottom != 0) {
                        c22842Asa.A04 = rect2;
                    }
                }
                int iIntValue4 = A12(htz).intValue();
                if (iIntValue4 != 0) {
                    c22963Aua = iIntValue4 != 1 ? new C23196Ayo(c118825ig, htz) : new C22972Auj(c118825ig, htz);
                } else {
                    try {
                        float fA004 = AbstractC36540HXt.A00(htz, 0.0f, 55);
                        float fA005 = AbstractC36540HXt.A00(htz, 0.0f, 56);
                        float fA006 = AbstractC36540HXt.A00(htz, 0.0f, 44);
                        String string5 = htz.getString(100);
                        EnumC25910CJi enumC25910CJi = EnumC25910CJi.STRETCH;
                        EnumC25910CJi enumC25910CJiA00 = AbstractC22844Asc.A00(enumC25910CJi, string5);
                        boolean z5 = true;
                        if (enumC25910CJiA00 == enumC25910CJi) {
                            List listA0J3 = htz.A0J();
                            C24750yX.A0C(listA0J3);
                            if (!(listA0J3 instanceof Collection) || !listA0J3.isEmpty()) {
                                Iterator it2 = listA0J3.iterator();
                                int i2 = 0;
                                while (it2.hasNext()) {
                                    HTZ htzB0l7 = ((HTZ) it2.next()).B0l(132);
                                    if (AbstractC22844Asc.A00(enumC25910CJiA00, htzB0l7 != null ? htzB0l7.getString(42) : null) != enumC25910CJi && (i2 = i2 + 1) < 0) {
                                        AbstractC16250gj.A1K();
                                        throw C0RU.createAndThrow();
                                    }
                                }
                                if (i2 == 0) {
                                }
                            }
                            z5 = false;
                        }
                        if (fA004 == 0.0f) {
                            if (fA005 == 0.0f) {
                                if (fA006 == 0.0f) {
                                    if (z5) {
                                    }
                                    if (htz.getBoolean(43, false)) {
                                        C43621vt c43621vt = c22873At5.A06 != null ? c22873At5.A06 : new C43621vt();
                                        c22873At5.A06 = c43621vt;
                                        ((C4Hv) c43621vt).A00 = false;
                                        c22842Asa.A05 = c43621vt;
                                    }
                                    c22842Asa.A02 = htz.getBoolean(35, false) ? 0 : 2;
                                    htzB0l = htz.B0l(41);
                                    if (htzB0l != null) {
                                        c22842Asa.A00 = AbstractC36660Hb9.A00(c118825ig, htzB0l, 0);
                                    }
                                    c22842Asa.A01 = (int) AbstractC36540HXt.A00(htz, 0.0f, 75);
                                    c22842Asa.A03 = htz.getInt(66, -1);
                                    c22842Asa.A0B = htz.getBoolean(95, true);
                                    c22842Asa.A0A = htz.getBoolean(98, true);
                                    c22842Asa.A0I(new C49452Fw(new C22848Asg(new C22867Asz(c118825ig, iA00), c22873At5.A02), c22842Asa));
                                    string = htz.getString(65);
                                    hZy2 = c22842Asa;
                                    if (string != null) {
                                        hZy2 = c22842Asa;
                                        if (string.equalsIgnoreCase("on_drag")) {
                                            c22842Asa.A0O(new C22862Asu(c118825ig, 0));
                                            return c22842Asa;
                                        }
                                    }
                                    return hZy2;
                                }
                            }
                        }
                        c22963Aua = new C22963Aua(enumC25910CJiA00, fA005, fA006, fA004, AbstractC22864Asw.A00(htz));
                    } catch (C39712Ith unused3) {
                        throw AnonymousClass001.A0T("Invalid pixel format for Collection spacing");
                    }
                }
                List arrayList3 = c22842Asa.A08;
                if (arrayList3 == null) {
                    arrayList3 = new ArrayList();
                    c22842Asa.A08 = arrayList3;
                }
                arrayList3.add(c22963Aua);
                if (htz.getBoolean(43, false)) {
                }
                c22842Asa.A02 = htz.getBoolean(35, false) ? 0 : 2;
                htzB0l = htz.B0l(41);
                if (htzB0l != null) {
                }
                c22842Asa.A01 = (int) AbstractC36540HXt.A00(htz, 0.0f, 75);
                c22842Asa.A03 = htz.getInt(66, -1);
                c22842Asa.A0B = htz.getBoolean(95, true);
                c22842Asa.A0A = htz.getBoolean(98, true);
                c22842Asa.A0I(new C49452Fw(new C22848Asg(new C22867Asz(c118825ig, iA00), c22873At5.A02), c22842Asa));
                string = htz.getString(65);
                hZy2 = c22842Asa;
                if (string != null) {
                }
                return hZy2;
            case 13320:
                HTZ htzB0l8 = htz.B0l(38);
                boolean zA09 = HYL.A09(c118825ig);
                if (htzB0l8 != null) {
                    zA09 = htzB0l8.getBoolean(43, zA09);
                    hZy = new HZy(c118825ig, htzB0l8, htz.A04, zA09);
                } else {
                    hZy = null;
                }
                String string6 = htz.getString(49);
                if (string6 != null) {
                    Locale locale = Locale.US;
                    C24750yX.A0D(locale);
                    String lowerCase = string6.toLowerCase(locale);
                    C24750yX.A0C(lowerCase);
                    int iHashCode = lowerCase.hashCode();
                    if (iHashCode != -1901805651) {
                        if (iHashCode != 3178655) {
                            str = iHashCode == 466743410 ? Property.VISIBLE : "gone";
                            AbstractC36971HgL.A00(c118825ig, "Bloks Flexbox", AbstractC10760Rg.A0Z("unknown visibility ", string6), null);
                        }
                        if (!lowerCase.equals(str)) {
                            AbstractC36971HgL.A00(c118825ig, "Bloks Flexbox", AbstractC10760Rg.A0Z("unknown visibility ", string6), null);
                        }
                    } else if (lowerCase.equals("invisible")) {
                        if (hZy == null) {
                            hZy = new HZy(c118825ig, htzB0l8, htz.A04, zA09);
                        }
                        hZy.A01 = 4;
                    }
                    return hZy;
                }
                if (!htz.getBoolean(40, true)) {
                    if (hZy == null) {
                        hZy = new HZy(c118825ig, htzB0l8, htz.A04, zA09);
                    }
                    hZy.A06 = false;
                }
                InterfaceC44543KyP interfaceC44543KyPAnO6 = htz.AnO(45);
                if (interfaceC44543KyPAnO6 != null) {
                    if (hZy == null) {
                        hZy = new HZy(c118825ig, htzB0l8, htz.A04, zA09);
                    }
                    hZy.A04 = new DFJ(4, c118825ig, htz, interfaceC44543KyPAnO6);
                    hZy.A07 = true;
                }
                List<HTZ> listA0J4 = htz.A0J();
                C24750yX.A0C(listA0J4);
                ArrayList arrayList4 = new ArrayList();
                for (HTZ htz4 : listA0J4) {
                    C24750yX.A0G(htz4, 0);
                    HTZ htzB0l9 = htz4.B0l(132);
                    if (htzB0l9 != null && htzB0l9.A05 == 13368 && (htzB0l2 = htzB0l9.B0l(75)) != null) {
                        arrayList4.add(new C36832He1(AbstractC36540HXt.A00(htzB0l2, Float.MIN_VALUE, 42), AbstractC36540HXt.A00(htzB0l2, Float.MIN_VALUE, 35), AbstractC36540HXt.A00(htzB0l2, Float.MIN_VALUE, 41), AbstractC36540HXt.A00(htzB0l2, Float.MIN_VALUE, 36), htz4.A04, AbstractC36540HXt.A00(htzB0l2, Float.MIN_VALUE, 38), htzB0l9.getInt(81, 0), AbstractC36540HXt.A00(htzB0l2, Float.MIN_VALUE, 40)));
                    }
                }
                if (!arrayList4.isEmpty()) {
                    if (hZy == null) {
                        hZy = new HZy(c118825ig, htzB0l8, htz.A04, zA09);
                    }
                    c49452Fw = new C49452Fw(new C36831He0(), arrayList4);
                    hZy.A0I(c49452Fw);
                }
                return hZy;
            case 13323:
                SparseArray sparseArray = c118825ig.A01;
                sparseArray.get(R.id._name_removed__res_0x7f0b0235);
                HTZ htzB0l10 = htz.B0l(46);
                if (htzB0l10 != null) {
                    htzB0l10.getString(40);
                }
                C140046gx c140046gx = new Object(htzB0l10) { // from class: X.6gx
                    public final HTZ A00;

                    public C140046gx(HTZ htzB0l102) {
                        this.A00 = htzB0l102;
                    }

                    public String toString() {
                        return "BloksImageComponent";
                    }
                };
                Uri uriA00 = AbstractC22781ArY.A00(c118825ig, htz);
                if (uriA00 == null) {
                    interfaceC162197iLA01 = AbstractC22781ArY.A00;
                } else {
                    String string7 = htz.getString(58);
                    interfaceC162197iLA01 = C5LL.A01(uriA00, string7 != null ? C18O.A0x(C18M.A00(1402), string7) : null);
                }
                InterfaceC60151UAv interfaceC60151UAvA01 = AbstractC22781ArY.A01(c118825ig, htz);
                InterfaceC44543KyP interfaceC44543KyPAnO7 = htz.AnO(63);
                DIX dix = interfaceC44543KyPAnO7 == null ? null : new DIX(c118825ig, htz, interfaceC44543KyPAnO7);
                Object obj = sparseArray.get(R.id._name_removed__res_0x7f0b0240);
                C36742HcU c36742HcU = new C36742HcU();
                if (dix != null) {
                    c36742HcU.A00.add(dix);
                }
                if (obj != null) {
                    c36742HcU.A00.add(obj);
                }
                C53F c53fA02 = AbstractC22781ArY.A02(c118825ig, htz);
                boolean z6 = htz.getBoolean(74, false);
                ContextChain contextChain = new ContextChain((ContextChain) sparseArray.get(R.id._name_removed__res_0x7f0b023b), "i", "BloksImageComponent");
                long j2 = htz.A04;
                if (c36742HcU.A00.isEmpty()) {
                    c36742HcU = null;
                }
                String string8 = htz.getString(73);
                if (string8 != null) {
                    contextChain = new ContextChain(contextChain, string8, (Map) null);
                }
                return new C22772ArP(contextChain, c36742HcU, interfaceC60151UAvA01, c53fA02, interfaceC162197iLA01, c140046gx, "bloks", j2, z6);
            case 13329:
                long j3 = htz.A04;
                c36588HZz = new C36588HZz(C0RG.A01);
                c36588HZz.A00 = j3;
                c36588HZz.A0I(new C49452Fw(C36588HZz.A01, c36588HZz));
                InterfaceC44543KyP interfaceC44543KyPAnO8 = htz.AnO(41);
                if (interfaceC44543KyPAnO8 != null) {
                    c36588HZz.A0I(new C49452Fw(new C22958AuV(c118825ig, htz, interfaceC44543KyPAnO8), c36588HZz));
                }
                c22840AsY = new C22840AsY(c118825ig);
                c36588HZz.A0I(new C49452Fw(c22840AsY, c36588HZz));
                return c36588HZz;
            case 13335:
                long j4 = htz.A04;
                c36588HZz = new C36588HZz(C0RG.A01);
                c36588HZz.A00 = j4;
                c36588HZz.A0I(new C49452Fw(C36588HZz.A01, c36588HZz));
                InterfaceC44543KyP interfaceC44543KyPAnO9 = htz.AnO(40);
                if (interfaceC44543KyPAnO9 == null) {
                    return c36588HZz;
                }
                c22840AsY = new C22958AuV(c118825ig, htz, interfaceC44543KyPAnO9);
                c36588HZz.A0I(new C49452Fw(c22840AsY, c36588HZz));
                return c36588HZz;
            case 13447:
            case 13588:
            case 13608:
            case 13634:
            case 13653:
            case 13654:
            case 13691:
            case 13693:
            case 13694:
            case 13695:
            case 13717:
            case 13732:
            case 13744:
            case 13778:
            case 13814:
            case 13826:
            case 13850:
            case 13942:
            case 13979:
            case 14081:
            case 14150:
            case 15761:
            case 15776:
            case 15907:
            case 16071:
            case 16140:
            case 16181:
            case 16244:
            case 16308:
            case 16974:
            case 22690:
                return new C22837AsV(htz.A04);
            case 13666:
                return new C36889Hey(c118825ig, htz);
            case 13797:
                return new HZy(c118825ig, null, htz.A04, HYL.A09(c118825ig));
            case 13982:
                AbstractC36523HXa abstractC36523HXa = (AbstractC36523HXa) c118825ig.A02;
                if (abstractC36523HXa instanceof LD7) {
                    Fragment fragment = ((LD7) abstractC36523HXa).A01;
                    LDW ldw = fragment instanceof LDW ? (LDW) fragment : null;
                    HZy hZy4 = new HZy(c118825ig, null, htz.A04, HYL.A09(c118825ig));
                    c22875At7 = new C22875At7(ldw, c118825ig, c118825ig);
                    hZy3 = hZy4;
                    hZy3.A0I(new C49452Fw(c22875At7, htz));
                    hZy2 = hZy3;
                }
                return hZy2;
            case 14093:
                InterfaceC50568OZd interfaceC50568OZd = (InterfaceC50568OZd) c118825ig.A01.get(R.id._name_removed__res_0x7f0b0419);
                if (interfaceC50568OZd == null) {
                    AbstractC36971HgL.A02("CDSBottomSheetWrapperBinderUtils", "Rendering a bk.cds.bottomsheet.Wrapper outside of a CDS bottom sheet. The header will not render properly.");
                    return null;
                }
                HZy hZy5 = new HZy(c118825ig, null, htz.A04, HYL.A09(c118825ig));
                c22875At7 = new C22870At2(c118825ig, interfaceC50568OZd);
                hZy3 = hZy5;
                hZy3.A0I(new C49452Fw(c22875At7, htz));
                hZy2 = hZy3;
                return hZy2;
            case 15728:
                return new C36991Hgf(c118825ig, htz);
            case 15778:
                return new C36844HeE(c118825ig, htz);
            case 16584:
                C36979HgT c36979HgT = (C36979HgT) HYL.A07(htz, c118825ig);
                if ((!c118825ig.A05 || (string2 = htz.getString(42)) == null) && (string2 = htz.getString(41)) == null) {
                    AbstractC36971HgL.A00(c118825ig, "BKBloksComponentsKeyframeBinderUtil", "Error: URL and DARK_MODE_URL are both null", null);
                    return null;
                }
                long j5 = htz.A04;
                Uri uriA04 = C0C4.A04(string2);
                C37947I1r c37947I1r = new C37947I1r(c36979HgT, 0);
                C53G c53gA00 = C53T.A00(C53F.A0P);
                String string9 = htz.getString(40);
                InterfaceC84623wX interfaceC84623wX = InterfaceC84623wX.A05;
                if (string9 != null) {
                    try {
                        if (AbstractC26624Cgp.A00[AbstractC22737Aql.A09(string9).ordinal()] == 1) {
                            interfaceC84623wX = InterfaceC84623wX.A01;
                        }
                    } catch (C39712Ith unused4) {
                        AbstractC36971HgL.A02("BKBloksComponentsKeyframeBinderUtil", "Error parsing scale type");
                    }
                }
                c53gA00.A01(interfaceC84623wX);
                c53gA00.A0K = false;
                C22772ArP c22772ArP = new C22772ArP(null, null, c37947I1r, new C53F(c53gA00), C5LL.A01(uriA04, null), "BKBloksComponentsKeyframeBinderUtil", "rendercore", j5, false);
                String string10 = htz.getString(41);
                if (string10 == null) {
                    throw AnonymousClass001.A0O();
                }
                C49452Fw[] c49452FwArr = {new C49452Fw(new C36970HgK(c36979HgT, c118825ig, htz, string10), c22772ArP), new C49452Fw(new C22969Aug(c36979HgT), c22772ArP)};
                int i3 = 0;
                do {
                    c22772ArP.A0H(c49452FwArr[i3]);
                    i3++;
                } while (i3 < 2);
                return c22772ArP;
            case 16675:
                hZy = new HZy(c118825ig, null, htz.A04, HYL.A09(c118825ig));
                hZy.A0I(new C49452Fw(new C22889AtL(c118825ig), htz));
                HTZ htzB0l11 = htz.B0l(38);
                InterfaceC44543KyP interfaceC44543KyPAnO10 = htzB0l11 != null ? htzB0l11.AnO(36) : null;
                HTZ htzB0l12 = htz.B0l(38);
                InterfaceC44543KyP interfaceC44543KyPAnO11 = htzB0l12 != null ? htzB0l12.AnO(35) : null;
                if (interfaceC44543KyPAnO10 != null || interfaceC44543KyPAnO11 != null) {
                    hZy.A0I(new C49452Fw(new C22973Auk(c118825ig, htz, interfaceC44543KyPAnO11, interfaceC44543KyPAnO10), htz));
                }
                InterfaceC44543KyP interfaceC44543KyPAnO12 = htz.AnO(41);
                if (interfaceC44543KyPAnO12 != null) {
                    c49452Fw = new C49452Fw(new C42645KFo(c118825ig, htz, interfaceC44543KyPAnO12), htz);
                    hZy.A0I(c49452Fw);
                }
                return hZy;
            default:
                return A11(c118825ig, htz, i);
        }
    }

    public Object A1F(C118825ig c118825ig, HTZ htz) {
        int i = htz.A05;
        if (AbstractC33121bL.A0R(i)) {
            AbstractC33121bL.A0F(i);
            if (i == 13326) {
                return null;
            }
            if (i == 13336) {
                return new C36894Hf4();
            }
            if (i != 16927) {
                throw AbstractC22362AkN.A0v(i);
            }
            Context context = c118825ig.A00;
            C24750yX.A0C(context);
            D2H d2h = D2H.A00;
            C24750yX.A0C(d2h);
            return new ViewOnAttachStateChangeListenerC54165QxU(context, d2h);
        }
        if (!A19(i)) {
            return null;
        }
        switch (i) {
            case 13317:
                ViewGroup.MarginLayoutParams marginLayoutParams = C22873At5.A0B;
                return new C22873At5(new C22872At4(), new C27051Co2(), c118825ig, htz, AbstractC22843Asb.A00(htz));
            case 13320:
            case 13326:
            case 13329:
            case 13335:
            case 13336:
            case 13666:
            case 13982:
            case 14093:
            case 15728:
            case 15753:
            case 15778:
            case 15981:
            case 16164:
            case 16260:
            case 16534:
            case 16554:
            case 16675:
            case 16927:
            case 17096:
            case 17184:
            case 17190:
                return null;
            case 13323:
                return new S26();
            case 13327:
                boolean z = htz.getBoolean(38, false);
                C28536DcQ c28536DcQ = new C28536DcQ();
                c28536DcQ.A01 = z;
                return c28536DcQ;
            case 13334:
                return null;
            case 13447:
            case 13653:
            case 13654:
            case 13693:
            case 13694:
            case 13814:
            case 15776:
            case 15907:
                return AbstractC36812Hdg.A00(c118825ig, htz.A04, false);
            case 13588:
            case 13608:
            case 13744:
            case 13778:
            case 13826:
                return new Pair(AbstractC36812Hdg.A00(c118825ig, htz.A04, false), AbstractC22352AkD.A0Q());
            case 13634:
                return new C82663sU(AbstractC36812Hdg.A00(c118825ig, htz.A04, false), new C57162hE());
            case 13691:
                C27087Coe c27087Coe = new C27087Coe();
                c27087Coe.A00 = AbstractC36812Hdg.A00(c118825ig, htz.A04, false);
                return c27087Coe;
            case 13695:
                long j = htz.A04;
                C24750yX.A0F(c118825ig);
                return AbstractC36812Hdg.A00(c118825ig, j, false);
            case 13708:
                return A0E(c118825ig);
            case 13717:
            case 13732:
            case 13850:
            case 13979:
                ComponentTree componentTreeA00 = AbstractC36812Hdg.A00(c118825ig, htz.A04, false);
                C57162hE c57162hEA0Q = AbstractC22352AkD.A0Q();
                C24750yX.A0G(componentTreeA00, 1);
                C28537DcR c28537DcR = new C28537DcR();
                c28537DcR.A01 = componentTreeA00;
                c28537DcR.A02 = c57162hEA0Q;
                return c28537DcR;
            case 13745:
                C48082MtJ c48082MtJ = new C48082MtJ();
                c48082MtJ.A00 = new LJx();
                return c48082MtJ;
            case 13797:
                AtomicInteger atomicInteger = HYY.A00;
                return new Pair(Integer.valueOf(atomicInteger.incrementAndGet()), Integer.valueOf(atomicInteger.incrementAndGet()));
            case 13942:
            case 14081:
                return new C82663sU(AbstractC36812Hdg.A00(c118825ig, htz.A04, false), new C57162hE());
            case 14150:
            case 15761:
            case 16071:
            case 16140:
            case 16181:
            case 16244:
            case 16308:
            case 22690:
            case 23164:
                return AbstractC36812Hdg.A00(c118825ig, htz.A04, false);
            case 15768:
                return A0C(c118825ig, htz);
            case 16111:
                return A0A(c118825ig);
            case 16160:
                return AbstractC41940Js7.A01(htz);
            case 16278:
                return A08(c118825ig);
            case 16444:
                return A0F(c118825ig, htz);
            case 16556:
                return A09(c118825ig, htz);
            case 16584:
                return new C36979HgT();
            case 16586:
                return A0D();
            case 16682:
                return new JRD();
            case 16705:
                return new C27832D8p();
            case 16801:
                return A0G(c118825ig);
            case 16910:
                return new JPP();
            case 16944:
                C27297CsC c27297CsC = new C27297CsC();
                c27297CsC.A01 = null;
                c27297CsC.A00 = null;
                c27297CsC.A02 = null;
                c27297CsC.A04 = null;
                c27297CsC.A03 = null;
                return c27297CsC;
            case 16974:
                return A0B(c118825ig, htz);
            case 17134:
                C26708CiH c26708CiH = new C26708CiH();
                c26708CiH.A00 = -1;
                return c26708CiH;
            default:
                throw AbstractC22362AkN.A0v(i);
        }
    }

    public C22681Aph() {
    }
}
