package p000X;

import android.app.Activity;
import android.app.DatePickerDialog;
import android.app.Dialog;
import android.content.Context;
import android.content.Intent;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.text.TextUtils;
import android.view.ContextThemeWrapper;
import android.view.Window;
import android.widget.DatePicker;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.Toast;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.facebook.acra.util.minidump.MinidumpReader;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.cameracore.ardelivery.xplat.models.XplatRemoteAsset;
import com.facebook.fbui.widget.contentview.ContentView;
import com.facebook.fury.context.ReqContext;
import com.facebook.fury.context.ReqContextTypeResolver;
import com.facebook.graphql.enums.EnumHelper;
import com.facebook.graphql.modelutil.BaseModelWithTree;
import com.facebook.graphservice.interfaces.Tree;
import com.facebook.java2js.JSContext;
import com.facebook.java2js.JSException;
import com.facebook.java2js.JSExecutionScope;
import com.facebook.java2js.JSValue;
import com.facebook.java2js.LocalJSRef;
import com.facebook.litho.ComponentTree;
import com.facebook.litho.ComponentsSystrace;
import com.facebook.litho.LithoView;
import com.facebook.media.attachment.Kaleidoscope;
import com.facebook.messaging.business.common.calltoaction.model.CallToAction;
import com.facebook.nativetemplates.p080fb.shell.messenger.NativeTemplatesMessengerActivity;
import com.facebook.nativetemplates.p080fb.state.NTStateJSVM;
import com.facebook.orca.R;
import com.facebook.orca.R$drawable.C01892;
import com.facebook.orca.R$drawable.C01903;
import com.facebook.orca.R$style.C01942;
import com.facebook.quicklog.MarkerEditor;
import com.facebook.quicksilver.model.QuicksilverIntentExtras;
import com.facebookpay.offsite.models.message.OffsiteInitAvailabilityRequestKt;
import com.google.common.base.Platform;
import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableList;
import java.io.IOException;
import java.lang.ref.WeakReference;
import java.lang.reflect.InvocationTargetException;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Collections;
import java.util.Date;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Random;
import java.util.Stack;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Future;
import org.json.JSONException;
import org.json.JSONObject;
import redex.C$StoreFenceHelper;

/* renamed from: X.JtO */
/* loaded from: classes8.dex */
public abstract class AbstractC41993JtO {
    public final WeakReference A00;
    public final int A01;
    public final L02 A02;
    public static final Random A04 = new Random();
    public static final Handler A03 = AnonymousClass001.A09();

    public AbstractC41993JtO(L02 l02, C118825ig c118825ig) {
        this.A00 = AbstractC93734aB.A1C(c118825ig);
        this.A01 = l02.BGX();
        this.A02 = l02;
    }

    public static IUY A03(II8 ii8, C118825ig c118825ig, String str, List list) {
        C118825ig c118825igA00 = AbstractC40439JEi.A00(c118825ig, str);
        AbstractC42032JuC.A03(c118825igA00).A05(null, c118825igA00, list);
        ii8.A01.A01 = c118825igA00;
        ii8.A02.set(0);
        AbstractC88894Cm.A01(ii8.A02, ii8.A03);
        ii8.A0D();
        return ii8.A01;
    }

    public static C40813JTo A04(C273418w c273418w) {
        return ((JYE) c273418w.A00.get()).A04;
    }

    private final boolean A05(C118825ig c118825ig, int i, int i2) {
        L00 l00A06 = AbstractC42032JuC.A06(c118825ig);
        if (!l00A06.ASP(i, i2)) {
            return false;
        }
        if (AbstractC42032JuC.A09(c118825ig) != null) {
            l00A06.ASI(i, i2, "logging_id", AbstractC42032JuC.A09(c118825ig));
        }
        l00A06.ASI(i, i2, AbstractC165597oP.A00(16), AbstractC34521e6.A01(this));
        l00A06.ASH(i, i2, "style_id", this.A01);
        return true;
    }

    public final void A06() {
        Random random = A04;
        int iNextInt = random.nextInt();
        boolean zBc3 = ComponentsSystrace.A00.Bc3();
        if (zBc3) {
            ComponentsSystrace.A01(AbstractC10760Rg.A0V("NTAction performAction styleId:", this.A01));
        }
        try {
            C118825ig c118825ig = (C118825ig) this.A00.get();
            if (c118825ig != null) {
                int i = this.A01;
                AbstractC41934Js0.A03(c118825ig, AbstractC10760Rg.A0V("action: ", i));
                C36600HaB c36600HaB = AbstractC42032JuC.A01(c118825ig).A02;
                c36600HaB.A01.get();
                c36600HaB.A02.get();
                L00 l00A06 = AbstractC42032JuC.A06(c118825ig);
                AbstractC93764aE.A0i();
                boolean zA1O = AnonymousClass001.A1O(random.nextInt(C18N.A08(C1CO.A08(), 36592245197505157L)));
                if (zA1O) {
                    try {
                        if (A05(c118825ig, 106, iNextInt)) {
                            A05(c118825ig, MinidumpReader.MODULE_FULL_SIZE, iNextInt);
                            l00A06.ASM(MinidumpReader.MODULE_FULL_SIZE, iNextInt);
                            if (A05(c118825ig, 107, iNextInt)) {
                                A03.postDelayed(new RunnableC43061KWj(this, l00A06, iNextInt), 3000L);
                            }
                        }
                    } catch (Exception e) {
                        if (zA1O) {
                            l00A06.ASI(106, iNextInt, "error_class", AbstractC34521e6.A01(e));
                            l00A06.ASI(106, iNextInt, "error_message", e.toString());
                            l00A06.ASL(106, iNextInt);
                        }
                        AbstractC41934Js0.A00(c118825ig, new Exception(AbstractC10760Rg.A0V("Exception within action with styleId: ", i), e));
                    }
                }
                C42033JuD.A05();
                A07(c118825ig);
                if (zA1O) {
                    l00A06.ASM(106, iNextInt);
                }
            }
        } finally {
            if (zBc3) {
                ComponentsSystrace.A00();
            }
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Finally extract failed */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:2419:0x03a1  */
    /* JADX WARN: Removed duplicated region for block: B:2480:0x0607  */
    /* JADX WARN: Removed duplicated region for block: B:2483:0x0616  */
    /* JADX WARN: Removed duplicated region for block: B:2484:0x062a  */
    /* JADX WARN: Removed duplicated region for block: B:2842:0x1059 A[LOOP:19: B:2840:0x1053->B:2842:0x1059, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:2849:0x10c3  */
    /* JADX WARN: Removed duplicated region for block: B:2866:0x112d  */
    /* JADX WARN: Removed duplicated region for block: B:2868:0x113f  */
    /* JADX WARN: Removed duplicated region for block: B:2884:0x11b7  */
    /* JADX WARN: Removed duplicated region for block: B:2892:0x11ed  */
    /* JADX WARN: Removed duplicated region for block: B:2976:0x13a2 A[Catch: JSONException -> 0x1afc, TRY_ENTER, TryCatch #7 {JSONException -> 0x1afc, blocks: (B:2966:0x1378, B:2968:0x137c, B:2970:0x1388, B:2972:0x1390, B:2974:0x139c, B:2977:0x13a8, B:2976:0x13a2), top: B:3290:0x1378 }] */
    /* JADX WARN: Removed duplicated region for block: B:3057:0x15ce A[Catch: all -> 0x1b31, TryCatch #13 {all -> 0x1b31, blocks: (B:3014:0x1479, B:3015:0x1492, B:3017:0x1498, B:3018:0x14a4, B:3019:0x14b2, B:3021:0x14b8, B:3022:0x14c4, B:3024:0x1502, B:3025:0x1506, B:3028:0x152a, B:3029:0x152f, B:3030:0x153c, B:3031:0x153f, B:3032:0x154d, B:3034:0x1555, B:3055:0x15a7, B:3057:0x15ce, B:3059:0x15f3, B:3060:0x15f7, B:3062:0x15fd, B:3065:0x1611, B:3067:0x161f, B:3245:0x1b2a, B:3246:0x1b30, B:3068:0x1633, B:3070:0x1644, B:3071:0x1653, B:3072:0x165b, B:3074:0x1661, B:3075:0x1681, B:3077:0x168b, B:3078:0x1691, B:3083:0x169d, B:3082:0x1699, B:3084:0x16a2, B:3035:0x155a, B:3037:0x1562, B:3039:0x156a, B:3041:0x1570, B:3042:0x157b, B:3043:0x157f, B:3045:0x1587, B:3048:0x1592, B:3052:0x159b, B:3054:0x15a3), top: B:3302:0x1479, inners: #3, #12 }] */
    /* JADX WARN: Removed duplicated region for block: B:3070:0x1644 A[Catch: all -> 0x1b31, TRY_LEAVE, TryCatch #13 {all -> 0x1b31, blocks: (B:3014:0x1479, B:3015:0x1492, B:3017:0x1498, B:3018:0x14a4, B:3019:0x14b2, B:3021:0x14b8, B:3022:0x14c4, B:3024:0x1502, B:3025:0x1506, B:3028:0x152a, B:3029:0x152f, B:3030:0x153c, B:3031:0x153f, B:3032:0x154d, B:3034:0x1555, B:3055:0x15a7, B:3057:0x15ce, B:3059:0x15f3, B:3060:0x15f7, B:3062:0x15fd, B:3065:0x1611, B:3067:0x161f, B:3245:0x1b2a, B:3246:0x1b30, B:3068:0x1633, B:3070:0x1644, B:3071:0x1653, B:3072:0x165b, B:3074:0x1661, B:3075:0x1681, B:3077:0x168b, B:3078:0x1691, B:3083:0x169d, B:3082:0x1699, B:3084:0x16a2, B:3035:0x155a, B:3037:0x1562, B:3039:0x156a, B:3041:0x1570, B:3042:0x157b, B:3043:0x157f, B:3045:0x1587, B:3048:0x1592, B:3052:0x159b, B:3054:0x15a3), top: B:3302:0x1479, inners: #3, #12 }] */
    /* JADX WARN: Removed duplicated region for block: B:3086:0x16e2  */
    /* JADX WARN: Removed duplicated region for block: B:3204:0x1a2f  */
    /* JADX WARN: Removed duplicated region for block: B:3403:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r11v16, types: [X.Hzg, android.app.Dialog] */
    /* JADX WARN: Type inference failed for: r11v17, types: [android.app.DatePickerDialog] */
    /* JADX WARN: Type inference failed for: r11v22, types: [android.app.Dialog] */
    /* JADX WARN: Type inference failed for: r11v23, types: [X.Hzi] */
    /* JADX WARN: Type inference failed for: r11v30, types: [android.app.Dialog] */
    /* JADX WARN: Type inference failed for: r11v31, types: [android.app.Dialog] */
    /* JADX WARN: Type inference failed for: r11v7, types: [X.Hzi, android.app.Dialog] */
    /* JADX WARN: Type inference failed for: r2v1, types: [X.HsK, X.Hzv, android.view.Menu, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v105, types: [X.HsK] */
    /* JADX WARN: Type inference failed for: r2v108, types: [X.HsK, X.Hzt] */
    /* JADX WARN: Type inference failed for: r2v123 */
    /* JADX WARN: Type inference failed for: r2v125, types: [X.Ac1, android.view.View] */
    /* JADX WARN: Type inference failed for: r2v129 */
    /* JADX WARN: Type inference failed for: r6v39, types: [X.8r0] */
    /* JADX WARN: Type inference failed for: r6v54 */
    /* JADX WARN: Type inference failed for: r6v55 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void A07(final C118825ig c118825ig) throws IllegalAccessException, JSONException, IllegalArgumentException, ParseException, InvocationTargetException {
        Context context;
        ?? A0B;
        Iterator it;
        C40209J4x c40209J4x;
        Integer num;
        int iIntValue;
        C1GB c1gbA2N;
        C38379IJc c38379IJcA05;
        AbstractC36708Hbw abstractC36708HbwA0x;
        Runnable ksp;
        AbstractC41993JtO abstractC41993JtOA04;
        ?? dialogC37892Hzi;
        LithoView lithoViewA0h;
        String str;
        String string;
        String string2;
        L02 l02;
        Context context2;
        String string3;
        long time;
        String str2;
        String str3;
        EnumC40051IzR enumC40051IzR;
        EnumC39969Ixq enumC39969Ixq;
        C48215Mw4 c48215Mw4;
        C41911Jra c41911Jra;
        C48215Mw4 c48215Mw42;
        C48215Mw4 c48215Mw43;
        String strOptString;
        JSONObject jSONObjectOptJSONObject;
        C41911Jra c41911Jra2;
        EnumC40051IzR enumC40051IzR2;
        C41911Jra c41911Jra3;
        C41911Jra c41911Jra4;
        C48215Mw4 c48215Mw44;
        MJ1 mj1;
        N36 n36;
        NH0 nh0;
        NH0 nh02;
        NH0 nh03;
        MJ1 mj12;
        int i;
        QuicksilverIntentExtras quicksilverIntentExtras;
        InterfaceC187018r0 interfaceC187018r0;
        C121885oW c121885oW;
        String strA07;
        Bundle bundleA01;
        String str4;
        ?? r2;
        ?? r6;
        InterfaceC187018r0 interfaceC187018r02;
        C199909ch c199909ch;
        int length;
        Activity activityA0C;
        boolean z;
        String jSONNative;
        int length2;
        C42024Ju1 c42024Ju1;
        JQL jqlA01;
        if (this instanceof C38897Ic3) {
            final C38897Ic3 c38897Ic3 = (C38897Ic3) this;
            L02 l022 = c38897Ic3.A04;
            if (Platform.stringIsNullOrEmpty(l022.BGC(36, ""))) {
                C18960nH.A02(C38897Ic3.class, "Event is required for log action");
                AbstractC41934Js0.A00(c118825ig, AnonymousClass001.A0P("Missing event name for log-event action"));
                return;
            }
            final long jCurrentTimeMillis = System.currentTimeMillis();
            boolean z2 = l022.getBoolean(50, true);
            final FbUserSession fbUserSessionA00 = AbstractC36939Hfp.A00(c118825ig);
            Runnable runnable = new Runnable() { // from class: X.4Y0
                public static final String __redex_internal_original_name = "NTLogEventAction$1";

                @Override // java.lang.Runnable
                public void run() {
                    AbstractC38141kx abstractC38141kx;
                    try {
                        C38897Ic3 c38897Ic32 = c38897Ic3;
                        C118825ig c118825ig2 = c118825ig;
                        long j = jCurrentTimeMillis;
                        FbUserSession fbUserSession = fbUserSessionA00;
                        L02 l023 = c38897Ic32.A04;
                        String strBGC = l023.BGC(36, "");
                        String string4 = l023.getString(38);
                        String string5 = l023.getString(40);
                        boolean z3 = l023.getBoolean(49, false);
                        AbstractC42032JuC.A01(c118825ig2).A00(InterfaceC93704a8.class);
                        C63082tI c63082tIA02 = C1MV.A02(c38897Ic32.A00, C0RG.A00, null, strBGC, z3);
                        if (c63082tIA02.A0F()) {
                            c63082tIA02.A0A(j);
                            c63082tIA02.A0D("pigeon_reserved_keyword_module", string5);
                            c63082tIA02.A03 = C1SA.A00(C0RG.A0C) | c63082tIA02.A03;
                            if (!Platform.stringIsNullOrEmpty(string4)) {
                                try {
                                    C83013t6 c83013t6 = (C83013t6) c38897Ic32.A03.get();
                                    try {
                                        if (string4 == null) {
                                            throw C18O.A0T("argument \"%s\" is null", new Object[]{"content"});
                                        }
                                        C38921mD c38921mD = c83013t6._config;
                                        AbstractC78133k5 abstractC78133k5A05 = c83013t6._parserFactory.A05(string4);
                                        int i2 = c38921mD._parserFeaturesToChange;
                                        if (i2 != 0) {
                                            abstractC78133k5A05.A1M(c38921mD._parserFeatures, i2);
                                        }
                                        AbstractC78133k5 abstractC78133k5A00 = C83013t6.A00(abstractC78133k5A05, c83013t6);
                                        try {
                                            Object obj = c83013t6._valueToUpdate;
                                            if (obj != null) {
                                                abstractC38141kx = (AbstractC38141kx) C83013t6.A07(abstractC78133k5A00, c83013t6, obj);
                                            } else {
                                                C38921mD c38921mD2 = c83013t6._config;
                                                int i3 = c38921mD2._parserFeaturesToChange;
                                                if (i3 != 0) {
                                                    abstractC78133k5A00.A1M(c38921mD2._parserFeatures, i3);
                                                }
                                                EnumC39391nP enumC39391nPA2C = abstractC78133k5A00.A2C();
                                                if (enumC39391nPA2C == null && (enumC39391nPA2C = abstractC78133k5A00.A22()) == null) {
                                                    abstractC38141kx = C126875yP.A00;
                                                } else {
                                                    C39081mW c39081mW = new C39081mW(abstractC78133k5A00, c83013t6._config, c83013t6._context);
                                                    abstractC38141kx = enumC39391nPA2C == EnumC39391nP.A09 ? C105504xM.A00 : (AbstractC38141kx) c39081mW.A0s(abstractC78133k5A00, C83013t6.A02(c83013t6), C83013t6.A04(c39081mW, c83013t6), null);
                                                    abstractC78133k5A00.A1J();
                                                    if (c83013t6._config.A0G(EnumC38931mE.A0E)) {
                                                        C83013t6.A08(abstractC78133k5A00, C83013t6.A02(c83013t6), c83013t6);
                                                    }
                                                }
                                            }
                                            abstractC78133k5A00.close();
                                            Iterator itA0Q = abstractC38141kx.A0Q();
                                            while (itA0Q.hasNext()) {
                                                Map.Entry entryA13 = AnonymousClass001.A13(itA0Q);
                                                AbstractC56002en.A01(c63082tIA02.A07(), (AbstractC38141kx) entryA13.getValue(), AnonymousClass001.A0j(entryA13));
                                            }
                                        } catch (Throwable th) {
                                            try {
                                                throw th;
                                            } catch (Throwable th2) {
                                                try {
                                                    abstractC78133k5A00.close();
                                                    throw th2;
                                                } catch (Throwable th3) {
                                                    Throwable.class.getDeclaredMethod("addSuppressed", Throwable.class).invoke(th, th3);
                                                    throw th2;
                                                }
                                            }
                                        }
                                    } catch (AbstractC79203mA e) {
                                        throw e;
                                    } catch (IOException e2) {
                                        throw C79333mP.A01(e2);
                                    }
                                } catch (IOException e3) {
                                    C18960nH.A08(C38897Ic3.class, "Error parsing extras", e3, new Object[0]);
                                    AbstractC41934Js0.A00(c118825ig2, e3);
                                }
                            }
                            AbstractC42032JuC.A01(c118825ig2).A00(InterfaceC93694a7.class);
                            if (l023.getBoolean(44, false)) {
                                c63082tIA02.A0D(C18M.A00(256), c38897Ic32.A01.A03());
                            }
                            if (l023.getBoolean(51, false)) {
                                c63082tIA02.A0D("attribution_id_v2", ((C55592e6) C1C7.A04(fbUserSession, 65831)).A0A());
                            }
                            c63082tIA02.A09();
                        }
                    } catch (Exception e4) {
                        AbstractC41934Js0.A00(c118825ig, e4);
                    }
                }
            };
            if (z2) {
                C18N.A14(c38897Ic3.A02).execute(runnable);
                return;
            } else {
                runnable.run();
                return;
            }
        }
        if (this instanceof C38876Ibi) {
            C38876Ibi c38876Ibi = (C38876Ibi) this;
            L02 l023 = c38876Ibi.A00;
            Object objA07 = AbstractC42032JuC.A07(l023, c118825ig);
            C0CO.A02(objA07);
            JO3 jo3 = (JO3) objA07;
            if (jo3.A00 < l023.getInt(36, 1)) {
                Iterator it2 = c38876Ibi.A01.iterator();
                while (it2.hasNext()) {
                    ((AbstractC41993JtO) it2.next()).A06();
                }
                jo3.A00++;
                return;
            }
            return;
        }
        if (!(this instanceof C38881Ibn)) {
            if (this instanceof C38875Ibh) {
                C38875Ibh c38875Ibh = (C38875Ibh) this;
                L02 l024 = c38875Ibh.A00;
                if (c38875Ibh.A01 == null) {
                    List listA09 = L02.A09(l024);
                    c38875Ibh.A01 = new AbstractC41993JtO[listA09.size()];
                    for (int i2 = 0; i2 < listA09.size(); i2++) {
                        c38875Ibh.A01[i2] = C36597Ha8.A04(AbstractC36435HSq.A15(listA09, i2), c118825ig);
                    }
                }
                AbstractC41993JtO[] abstractC41993JtOArr = c38875Ibh.A01;
                abstractC36708HbwA0x = AbstractC36435HSq.A0x(c118825ig);
                ksp = new RunnableC43025KUz(c38875Ibh, abstractC41993JtOArr);
            } else {
                if (this instanceof C38873Ibf) {
                    L02 l025 = ((C38873Ibf) this).A00;
                    String strA05 = L02.A05(l025);
                    if (strA05 != null) {
                        String strBGC = l025.BGC(35, "RIGHT");
                        JQL jqlA012 = AbstractC36435HSq.A0x(c118825ig).A01(c118825ig, strA05, AbstractC10760Rg.A0Z("NTHScrollScrollToNextAction", ".controllerForModel"));
                        C38947Icr c38947Icr = (C38947Icr) (jqlA012 != null ? AbstractC42032JuC.A07(jqlA012.A00, jqlA012.A01) : null);
                        if (c38947Icr != null) {
                            C52082Sn c52082Sn = c38947Icr.A00;
                            C0CO.A02(c52082Sn);
                            try {
                                if (strBGC.length() == 5) {
                                    int iMax = Math.max(0, c52082Sn.A01 + 1);
                                    C52082Sn.A01(c52082Sn, iMax, C52082Sn.A00(c52082Sn, iMax, true), true);
                                    return;
                                }
                            } catch (Exception unused) {
                            }
                            int iMax2 = Math.max(0, c52082Sn.A00 - 1);
                            C52082Sn.A01(c52082Sn, iMax2, C52082Sn.A00(c52082Sn, iMax2, false), true);
                            return;
                        }
                        return;
                    }
                    return;
                }
                if (this instanceof C38872Ibe) {
                    L02 l026 = ((C38872Ibe) this).A00;
                    String string4 = l026.getString(36);
                    if (AbstractC36435HSq.A0x(c118825ig).A02(c118825ig, string4, "NTHScrollOnEmptyAction") == null) {
                        C18960nH.A0C(C38872Ibe.class, "Cannot find HScroll target: %s", l026.getString(36));
                        return;
                    }
                    L02 l02A02 = L02.A02(l026);
                    if (l02A02 != null) {
                        AbstractC41993JtO abstractC41993JtOA042 = C36597Ha8.A04(l02A02, c118825ig);
                        Object objA072 = null;
                        if (string4 != null && (jqlA01 = AbstractC36435HSq.A0x(c118825ig).A01(c118825ig, string4, AbstractC10760Rg.A0Z("NTHScrollOnEmptyAction", ".controllerForModel"))) != null) {
                            objA072 = AbstractC42032JuC.A07(jqlA01.A00, jqlA01.A01);
                        }
                        C38947Icr c38947Icr2 = (C38947Icr) objA072;
                        if (c38947Icr2 != null) {
                            C40770JRp c40770JRp = c38947Icr2.A01;
                            C24750yX.A0C(c40770JRp);
                            synchronized (c40770JRp) {
                                c40770JRp.A00 = abstractC41993JtOA042;
                                if (c40770JRp.A02) {
                                    C42033JuD.A07(new KV2(abstractC41993JtOA042, c40770JRp));
                                    c40770JRp.A02 = false;
                                }
                            }
                            return;
                        }
                        return;
                    }
                    return;
                }
                if (this instanceof C38871Ibd) {
                    c42024Ju1 = ((C38871Ibd) this).A00;
                } else if (this instanceof C38890Ibw) {
                    C38890Ibw c38890Ibw = (C38890Ibw) this;
                    String strA052 = L02.A05(c38890Ibw.A02);
                    if (strA052 != null) {
                        Intent intent = new Intent("android.intent.action.VIEW", C0C4.A04(strA052));
                        intent.putExtra(AbstractC44809L6o.A00(22), AbstractC93724aA.A00(68));
                        ((C06I) C273418w.A0D(c38890Ibw.A00)).A05().A0B(c118825ig.A00, intent);
                        return;
                    }
                    c42024Ju1 = c38890Ibw.A01;
                } else if (this instanceof C38870Ibc) {
                    c42024Ju1 = ((C38870Ibc) this).A00;
                } else {
                    if (!(this instanceof C38869Ibb)) {
                        if (this instanceof C38880Ibm) {
                            C38880Ibm c38880Ibm = (C38880Ibm) this;
                            String strA04 = L02.A04(c38880Ibm.A01);
                            if (strA04 != null) {
                                C140926iV c140926iV = (C140926iV) C273418w.A0D(c38880Ibm.A00);
                                FbUserSession fbUserSessionA002 = AbstractC36939Hfp.A00(c118825ig);
                                Context context3 = c118825ig.A00;
                                C24750yX.A0C(context3);
                                c140926iV.A0M(context3, AbstractC93734aB.A0F(strA04), fbUserSessionA002, "NTMessegerUrlSingleAction.constructor");
                                return;
                            }
                            return;
                        }
                        if (this instanceof C38889Ibv) {
                            C38889Ibv c38889Ibv = (C38889Ibv) this;
                            L02 l027 = c38889Ibv.A02;
                            Iterator it3 = JG7.A00(l027, 36).iterator();
                            while (it3.hasNext()) {
                                String strA0h = AnonymousClass001.A0h(it3);
                                String string5 = l027.getString(236);
                                if (string5 != null) {
                                    AbstractC40449JEs.A00(c118825ig, string5, "NTUrlAction.performActionInternal", AnonymousClass001.A0w());
                                }
                                A22.A01.A00(C0RG.A01);
                                C0M4 c0m4 = c38889Ibv.A00;
                                if (((C34383GKy) c0m4.get()).A01(strA0h)) {
                                    ((C34383GKy) c0m4.get()).A00();
                                    return;
                                }
                                GJA gja = (GJA) C272118f.A01(101178);
                                HQV hqv = (HQV) c38889Ibv.A01.get();
                                Context context4 = c118825ig.A00;
                                Intent intentAu1 = hqv.Au1(context4, strA0h);
                                if (intentAu1 != null && EnumC83853uz.A05.toString().equals(intentAu1.getStringExtra(AnonymousClass000.A00(284)))) {
                                    AbstractC42032JuC.A06(c118825ig).Bfm(AbstractC93724aA.A00(1440), AbstractC42032JuC.A08(c118825ig), l027.getString(249));
                                }
                                AbstractC36939Hfp.A00(c118825ig);
                                if (GJA.A00(context4, C0C4.A04(strA0h), gja, l027.getString(241), l027.getString(242), false)) {
                                    return;
                                }
                            }
                            return;
                        }
                        if (this instanceof C38868Iba) {
                            Iterator it4 = JG7.A00(((C38868Iba) this).A00, 36).iterator();
                            while (it4.hasNext()) {
                                String strA0h2 = AnonymousClass001.A0h(it4);
                                GJA gja2 = (GJA) C272118f.A01(101178);
                                Uri uriA04 = C0C4.A04(strA0h2);
                                Context context5 = c118825ig.A00;
                                AbstractC93744aC.A17(context5);
                                if (GJA.A00(context5, uriA04, gja2, null, null, true)) {
                                    return;
                                }
                            }
                            return;
                        }
                        if (this instanceof C38893Ibz) {
                            C38893Ibz c38893Ibz = (C38893Ibz) this;
                            try {
                                length2 = c38893Ibz.A01.length();
                            } catch (Exception unused2) {
                                length2 = 0;
                            }
                            int i3 = 1;
                            if (length2 != 4 && length2 == 5) {
                                i3 = 0;
                            }
                            Context context6 = c118825ig.A00;
                            Context applicationContext = context6.getApplicationContext();
                            String str5 = c38893Ibz.A02;
                            Toast toastMakeText = Toast.makeText(applicationContext, str5, i3);
                            if (c38893Ibz.A03) {
                                toastMakeText.setGravity(17, 0, 0);
                            }
                            L02 l02B0l = c38893Ibz.A00.B0l(42);
                            if (l02B0l != null) {
                                C41681s6 c41681s6A0L = AbstractC22352AkD.A0L(context6);
                                IUY iuyA03 = A03(IUY.A05(c41681s6A0L), c118825ig, "toast", ImmutableList.m411of((Object) l02B0l));
                                C24750yX.A0C(iuyA03);
                                LithoView lithoViewA0h2 = AbstractC36438HSt.A0h(iuyA03, c41681s6A0L);
                                AbstractC22355AkG.A15(lithoViewA0h2, -2);
                                toastMakeText.setView(lithoViewA0h2);
                            }
                            if (str5.length() != 0) {
                                toastMakeText.show();
                                return;
                            }
                            return;
                        }
                        if (this instanceof C38867IbZ) {
                            L02 l028 = ((C38867IbZ) this).A00;
                            String strA06 = L02.A06(l028);
                            List listAwH = l028.AwH(35);
                            Object objBLy = l028.BLy(40);
                            if (objBLy instanceof String) {
                                Map mapA04 = C42033JuD.A04((String) objBLy);
                                if (!mapA04.isEmpty()) {
                                    objBLy = mapA04.get("__ntvalue__");
                                }
                            }
                            AbstractC40438JEh.A00(c118825ig, objBLy, strA06, listAwH);
                            return;
                        }
                        if (!(this instanceof C38904IcA)) {
                            if (this instanceof C38866IbY) {
                                L02 l029 = ((C38866IbY) this).A00;
                                List listA092 = L02.A09(l029);
                                C24750yX.A0C(listA092);
                                boolean z3 = l029.getBoolean(36, false);
                                L02 l02B0l2 = l029.B0l(38);
                                int iAeo = l029.Aeo();
                                AbstractC41942Js9.A01();
                                Stack stack = AbstractC41942Js9.A00;
                                if (stack != null) {
                                    int size = stack.size();
                                    int i4 = 0;
                                    while (true) {
                                        if (i4 >= size) {
                                            break;
                                        }
                                        J4U j4u = (J4U) AbstractC41942Js9.A00.elementAt(i4);
                                        if (j4u.A00 == iAeo) {
                                            Dialog dialog = (Dialog) j4u.A02.get();
                                            if (dialog != null && dialog.isShowing()) {
                                                str2 = "FBOpenDialogAction";
                                                str3 = "Ignoring open for shown dialog";
                                            }
                                        } else {
                                            i4++;
                                        }
                                    }
                                }
                                C41681s6 c41681s6A0L2 = AbstractC22352AkD.A0L(c118825ig.A00);
                                IUY iuyA032 = A03(IUY.A05(c41681s6A0L2), c118825ig, "openDialog", listA092);
                                C24750yX.A0C(iuyA032);
                                ComponentTree componentTreeA00 = ComponentTree.A01(iuyA032, c41681s6A0L2).A00();
                                Context contextA00 = C41681s6.A00(c41681s6A0L2);
                                LithoView lithoViewA04 = LithoView.A04(AbstractC22352AkD.A0L(contextA00), componentTreeA00);
                                dialogC37892Hzi = new Dialog(contextA00, C01942._name_removed__res_0x7f1f0286);
                                lithoViewA04.setLayoutParams(new LinearLayout.LayoutParams(-1, -1));
                                dialogC37892Hzi.setContentView(lithoViewA04);
                                dialogC37892Hzi.setCancelable(!z3);
                                AbstractC41942Js9.A03(dialogC37892Hzi, L02.A03(l029), l029.Aeo());
                                dialogC37892Hzi.setOnDismissListener(DialogInterfaceOnDismissListenerC42106JvZ.A00);
                                if (l02B0l2 != null) {
                                    dialogC37892Hzi.setOnCancelListener(new DialogInterfaceOnCancelListenerC42078Jv7(c118825ig, l02B0l2, 2));
                                }
                                dialogC37892Hzi.show();
                                return;
                            }
                            if (this instanceof C38888Ibu) {
                                C38888Ibu c38888Ibu = (C38888Ibu) this;
                                L02 l0210 = c38888Ibu.A02;
                                String strA08 = L02.A08(l0210, "PUSH", 36);
                                String strA062 = L02.A06(l0210);
                                String strA082 = L02.A08(l0210, "", 41);
                                boolean z4 = l0210.getBoolean(35, false);
                                boolean z5 = l0210.getBoolean(42, false);
                                boolean z6 = l0210.getBoolean(43, false);
                                boolean z7 = l0210.getBoolean(44, false);
                                try {
                                    length = strA08.length();
                                    if (length == 12 && (activityA0C = ((C1GO) C273418w.A0D(c38888Ibu.A00)).A0C()) != null) {
                                        Fragment fragmentInstantiate = Fragment.instantiate(c118825ig.A00, C39308Img.class.getName(), C37779HxK.A01(strA062, strA082, strA08, !z4, z5));
                                        C24750yX.A0K(fragmentInstantiate, "null cannot be cast to non-null type com.facebook.messaging.nativetemplates.bottomsheet.NTControllerContainerBottomSheetDialogFragment");
                                        ((C09Z) fragmentInstantiate).A0x(((FragmentActivity) activityA0C).BH4(), "NT_OPEN_CONTROLLER");
                                        return;
                                    }
                                } catch (Exception unused3) {
                                    length = 0;
                                }
                                Intent intent2 = new Intent();
                                intent2.putExtra("target_fragment", 305);
                                intent2.putExtras(C37779HxK.A01(strA062, strA082, strA08, !z4, z5));
                                if (length == 5) {
                                    intent2.putExtra("enter_animation_override_id", R.anim._name_removed__res_0x7f01005c);
                                    C24750yX.A0F(intent2.putExtra("exit_animation_override_id", R.anim._name_removed__res_0x7f01005a));
                                }
                                Context context7 = c118825ig.A00;
                                intent2.setClass(context7, NativeTemplatesMessengerActivity.class);
                                intent2.putExtra("disable_hardware_back_button", z6);
                                intent2.putExtra("title_bar_is_present", !z5);
                                intent2.setFlags(intent2.getFlags() | 67108864 | (z7 ? Kaleidoscope.KS_CLASSIFY_ALLOW_STREAMING : 0));
                                C273418w.A0G(c38888Ibu.A01);
                                AbstractC22359AkK.A16(context7, intent2);
                                return;
                            }
                            if (this instanceof C38850IbI) {
                                boolean zA1S = AnonymousClass001.A1S(AbstractC42032JuC.A01(c118825ig).A00(AFJ.class));
                                Handler handler = C42033JuD.A00;
                                C0CO.A06(zA1S, "Must be in xma context.");
                                AFJ afj = (AFJ) AbstractC42032JuC.A01(c118825ig).A00(AFJ.class);
                                if (afj == null || (c199909ch = afj.A02) == null) {
                                    return;
                                }
                                c199909ch.A01.A01(c199909ch.A00);
                                return;
                            }
                            if (this instanceof C38865IbX) {
                                L02 l0211 = ((C38865IbX) this).A00;
                                String strA083 = L02.A08(l0211, "", 35);
                                String strA084 = L02.A08(l0211, "", 38);
                                int i5 = l0211.getInt(43, 0);
                                String strA085 = L02.A08(l0211, "-1", 44);
                                String strA086 = L02.A08(l0211, "-1", 42);
                                String strA087 = L02.A08(l0211, "-1", 45);
                                String strA088 = L02.A08(l0211, "", 46);
                                AFJ afj2 = (AFJ) AbstractC42032JuC.A01(c118825ig).A00(AFJ.class);
                                if (afj2 == null || (interfaceC187018r02 = afj2.A03) == null) {
                                    return;
                                }
                                bundleA01 = C18N.A0G();
                                bundleA01.putString(AbstractC93724aA.A00(338), strA084);
                                bundleA01.putString(AbstractC93724aA.A00(1154), strA083);
                                bundleA01.putString(AbstractC93724aA.A00(1152), String.valueOf(i5));
                                bundleA01.putString(AbstractC93724aA.A00(1153), strA085);
                                bundleA01.putString(AbstractC93724aA.A00(1151), strA086);
                                bundleA01.putString(AbstractC93724aA.A00(1150), strA087);
                                bundleA01.putString(AbstractC93724aA.A00(1149), strA088);
                                r2 = 0;
                                str4 = "xma_action_open_reply_composer_for_image";
                                r6 = interfaceC187018r02;
                            } else {
                                if (!(this instanceof C38864IbW)) {
                                    if (this instanceof C38892Iby) {
                                        C38892Iby c38892Iby = (C38892Iby) this;
                                        L02 l0212 = c38892Iby.A02;
                                        String strA042 = L02.A04(l0212);
                                        String strA053 = L02.A05(l0212);
                                        String strA063 = L02.A06(l0212);
                                        String strA072 = L02.A07(l0212);
                                        boolean z8 = l0212.getBoolean(42, false);
                                        if (strA072 != null) {
                                            JYE jye = (JYE) c38892Iby.A03.get();
                                            if (z8) {
                                                if (strA053 == null) {
                                                    strA053 = "";
                                                }
                                                if (strA042 == null) {
                                                    strA042 = OffsiteInitAvailabilityRequestKt.DEFAULT_PARTNER_ID;
                                                }
                                                jye.A02(strA072, strA053, strA042);
                                                return;
                                            }
                                            JSONObject jSONObjectA15 = AnonymousClass001.A15();
                                            if (strA063 != null) {
                                                try {
                                                    jSONObjectA15 = C18N.A18(strA063);
                                                } catch (JSONException e) {
                                                    NP2 np2 = c38892Iby.A01;
                                                    if (np2 != null) {
                                                        np2.A0L("json_exception", "Error parsing payload in NT Handle Promise Action", e);
                                                    }
                                                }
                                            }
                                            jye.A01(strA072, jSONObjectA15);
                                            return;
                                        }
                                        return;
                                    }
                                    if (this instanceof C38887Ibt) {
                                        C38887Ibt c38887Ibt = (C38887Ibt) this;
                                        L02 l0213 = c38887Ibt.A01;
                                        long j = l0213.getLong(35, -1L);
                                        String string6 = l0213.getString(42);
                                        String string7 = l0213.getString(44);
                                        if (j != -1) {
                                            InterfaceC12750aj interfaceC12750aj = c38887Ibt.A02;
                                            ((JYE) interfaceC12750aj.get()).A05 = string6;
                                            ((JYE) interfaceC12750aj.get()).A06 = string7;
                                            JYE jye2 = (JYE) interfaceC12750aj.get();
                                            String strValueOf = String.valueOf(j);
                                            InterfaceC44532KyE interfaceC44532KyEA00 = JYE.A00(jye2);
                                            if (interfaceC44532KyEA00 != null) {
                                                if (strValueOf == null) {
                                                    throw AnonymousClass001.A0O();
                                                }
                                                interfaceC44532KyEA00.C7Q(strValueOf, jye2.A05, jye2.A06);
                                                return;
                                            }
                                            return;
                                        }
                                        return;
                                    }
                                    if (this instanceof C38896Ic2) {
                                        C38896Ic2 c38896Ic2 = (C38896Ic2) this;
                                        String strValueOf2 = String.valueOf(c38896Ic2.A02.getLong(35, -1L));
                                        NH0 nh04 = c38896Ic2.A01;
                                        int i6 = -1;
                                        if (nh04 != null && (quicksilverIntentExtras = nh04.A0A) != null) {
                                            i = quicksilverIntentExtras.A00;
                                            if (i == -1 || i == 0 || i == 1 || i == 2) {
                                            }
                                            Context context8 = c118825ig.A00;
                                            C24750yX.A0C(context8);
                                            ((C48377N0v) c38896Ic2.A03.get()).A01(new C42637KFg(context8, c38896Ic2, strValueOf2, i6), strValueOf2, null, null, null, null, null, "STANDARD", null, null);
                                            return;
                                        }
                                        i = -1;
                                        i6 = i;
                                        Context context82 = c118825ig.A00;
                                        C24750yX.A0C(context82);
                                        ((C48377N0v) c38896Ic2.A03.get()).A01(new C42637KFg(context82, c38896Ic2, strValueOf2, i6), strValueOf2, null, null, null, null, null, "STANDARD", null, null);
                                        return;
                                    }
                                    if (this instanceof C38886Ibs) {
                                        C38886Ibs c38886Ibs = (C38886Ibs) this;
                                        L02 l0214 = c38886Ibs.A02;
                                        long j2 = l0214.getLong(40, -1L);
                                        String strA043 = L02.A04(l0214);
                                        int i7 = l0214.getInt(36, -1);
                                        String strA064 = L02.A06(l0214);
                                        String string8 = l0214.getString(41);
                                        if (string8 == null || (mj12 = (MJ1) EnumHelper.A00(string8, MJ1.UNSET_OR_UNRECOGNIZED_ENUM_VALUE)) == null) {
                                            n36 = null;
                                        } else {
                                            N00 n00 = new N00();
                                            n00.A00(mj12);
                                            n00.A01 = strA064;
                                            n36 = new N36(n00);
                                        }
                                        if (i7 >= 0 && (nh03 = c38886Ibs.A01) != null) {
                                            nh03.A0D = Integer.valueOf(i7);
                                        }
                                        if (strA043 != null && (nh02 = c38886Ibs.A01) != null) {
                                            nh02.A0F = strA043;
                                        }
                                        if (n36 != null && (nh0 = c38886Ibs.A01) != null) {
                                            nh0.A0B = n36;
                                        }
                                        Context context9 = c118825ig.A00;
                                        C24750yX.A0C(context9);
                                        C27801Bb c27801BbA0U = ECF.A0U(context9, 115275);
                                        if (j2 != -1) {
                                            JYE jye3 = (JYE) c27801BbA0U.get();
                                            String strValueOf3 = String.valueOf(j2);
                                            InterfaceC44532KyE interfaceC44532KyEA002 = JYE.A00(jye3);
                                            if (interfaceC44532KyEA002 != null) {
                                                if (strValueOf3 == null) {
                                                    throw AnonymousClass001.A0O();
                                                }
                                                interfaceC44532KyEA002.ByE(MI4.A0C, strValueOf3);
                                                return;
                                            }
                                            return;
                                        }
                                        return;
                                    }
                                    if (this instanceof C38903Ic9) {
                                        C38903Ic9 c38903Ic9 = (C38903Ic9) this;
                                        L02 l0215 = c38903Ic9.A05;
                                        long j3 = l0215.getLong(35, -1L);
                                        L02 l02B0l3 = l0215.B0l(41);
                                        L02 l02B0l4 = l0215.B0l(40);
                                        String strA054 = L02.A05(l0215);
                                        String strA065 = L02.A06(l0215);
                                        C48382N1l c48382N1l = c38903Ic9.A02;
                                        if (c48382N1l != null) {
                                            if (strA065 != null) {
                                                mj1 = (MJ1) EnumHelper.A00(strA065, MJ1.UNSET_OR_UNRECOGNIZED_ENUM_VALUE);
                                                C24750yX.A0C(mj1);
                                            } else {
                                                mj1 = MJ1.UNSET_OR_UNRECOGNIZED_ENUM_VALUE;
                                            }
                                            N00 n002 = new N00();
                                            n002.A00(mj1);
                                            n002.A01 = strA054;
                                            c48382N1l.A00(AbstractC36939Hfp.A00(c118825ig), new C42635KFe(mj1, c38903Ic9, l02B0l4, l02B0l3, c118825ig, strA054), new N36(n002), String.valueOf(j3));
                                            return;
                                        }
                                        return;
                                    }
                                    if (!(this instanceof C38901Ic7)) {
                                        if (this instanceof C38863IbV) {
                                            List listAeZ = ((C38863IbV) this).A00.AeZ(35);
                                            C24750yX.A0C(listAeZ);
                                            C41681s6 c41681s6A0L3 = AbstractC22352AkD.A0L(c118825ig.A00);
                                            IUY iuyA033 = A03(IUY.A05(c41681s6A0L3), c118825ig, "gdprModal", listAeZ);
                                            C24750yX.A0C(iuyA033);
                                            Context contextA002 = C41681s6.A00(c41681s6A0L3);
                                            LithoView lithoViewA042 = LithoView.A04(AbstractC22352AkD.A0L(contextA002), ComponentTree.A01(iuyA033, AbstractC22352AkD.A0L(contextA002)).A00());
                                            dialogC37892Hzi = new Dialog(contextA002);
                                            Window window = dialogC37892Hzi.getWindow();
                                            if (window == null) {
                                                throw AnonymousClass001.A0O();
                                            }
                                            window.clearFlags(2);
                                            lithoViewA042.setLayoutParams(new LinearLayout.LayoutParams(-1, -1));
                                            dialogC37892Hzi.setContentView(lithoViewA042);
                                        } else {
                                            if (this instanceof C38895Ic1) {
                                                C38895Ic1 c38895Ic1 = (C38895Ic1) this;
                                                L02 l0216 = c38895Ic1.A02;
                                                String strValueOf4 = String.valueOf(l0216.getLong(35, -1L));
                                                int i8 = l0216.getInt(36, -1);
                                                l0216.getString(38);
                                                Context context10 = c118825ig.A00;
                                                C24750yX.A0C(context10);
                                                J4S j4s = new J4S();
                                                j4s.A02 = strValueOf4;
                                                j4s.A00 = i8;
                                                j4s.A01 = context10;
                                                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                                C40860JVm c40860JVm = new C40860JVm(c38895Ic1);
                                                JRQ jrq = (JRQ) C273418w.A0D(c38895Ic1.A01);
                                                if (jrq.A00) {
                                                    c40860JVm.A00(j4s);
                                                    return;
                                                }
                                                C3U4 c3u4 = new C3U4(0, jrq, c40860JVm, j4s);
                                                C273418w.A0G(jrq.A02);
                                                Executor executorA0E = C273418w.A0E(jrq.A01);
                                                C24750yX.A0G(executorA0E, 1);
                                                C3KM.A00().A06(c3u4, executorA0E);
                                                return;
                                            }
                                            if (this instanceof C38891Ibx) {
                                                C38891Ibx c38891Ibx = (C38891Ibx) this;
                                                C56332fO c56332fO = new C56332fO(C18O.A0A(C273418w.A03(c38891Ibx.A00), "games_custom_updates"), 63);
                                                L02 l0217 = c38891Ibx.A03;
                                                l0217.getString(38);
                                                String string9 = l0217.getString(41);
                                                String strA044 = L02.A04(l0217);
                                                Long lA0g = strA044 != null ? AbstractC18180ln.A0g(strA044) : null;
                                                String strA073 = L02.A07(l0217);
                                                EnumC40051IzR[] enumC40051IzRArrValues = EnumC40051IzR.values();
                                                int length3 = enumC40051IzRArrValues.length;
                                                int i9 = 0;
                                                while (true) {
                                                    if (i9 >= length3) {
                                                        enumC40051IzR2 = null;
                                                        break;
                                                    }
                                                    enumC40051IzR2 = enumC40051IzRArrValues[i9];
                                                    if (AbstractC18140lj.A0c(enumC40051IzR2.toString(), strA073, true)) {
                                                        break;
                                                    } else {
                                                        i9++;
                                                    }
                                                }
                                                if (lA0g == null) {
                                                    J03 j03 = new J03("Could not send open thread invite from client");
                                                    if (C0JZ.A00(c56332fO)) {
                                                        c56332fO.A0A("client_enable_e2ee", true);
                                                        c56332fO.A0C("custom_update_event", "message_send_failure");
                                                        C40813JTo c40813JToA04 = A04(c38891Ibx.A01);
                                                        c56332fO.A0C("game_id", (c40813JToA04 == null || (c48215Mw44 = c40813JToA04.A05.A09) == null) ? null : c48215Mw44.A0f);
                                                        c56332fO.A0A("is_e2ee", false);
                                                        c56332fO.A0C("media_type", "IMAGE");
                                                        C40813JTo c40813JToA042 = A04(c38891Ibx.A01);
                                                        c56332fO.A0C("session_id", c40813JToA042 != null ? c40813JToA042.A05.A0K : null);
                                                        AbstractC36441HSw.A0T(enumC40051IzR2, c56332fO, j03);
                                                    }
                                                    NP2 np22 = (NP2) C273418w.A0D(c38891Ibx.A02);
                                                    String message = j03.getMessage();
                                                    if (message == null) {
                                                        message = "Unknown error";
                                                    }
                                                    np22.A0L("client_open_thread_custom_update_error", message, j03);
                                                    return;
                                                }
                                                C40813JTo c40813JToA043 = A04(c38891Ibx.A01);
                                                if (c40813JToA043 != null && (c41911Jra4 = (C41911Jra) C273418w.A0D(c40813JToA043.A01)) != null && string9 != null) {
                                                    strA0c = AnonymousClass001.A0c(string9, c41911Jra4.A07);
                                                }
                                                C40813JTo c40813JToA044 = A04(c38891Ibx.A01);
                                                if (c40813JToA044 == null || (c41911Jra3 = (C41911Jra) C273418w.A0D(c40813JToA044.A01)) == null) {
                                                    return;
                                                }
                                                FbUserSession fbUserSessionA003 = AbstractC36939Hfp.A00(c118825ig);
                                                String string10 = lA0g.toString();
                                                if (strA073 == null || TextUtils.isEmpty(strA073)) {
                                                    strA073 = "CUSTOM_INVITE";
                                                }
                                                JSONObject jSONObject = c41911Jra3.A08;
                                                if (jSONObject != null) {
                                                    try {
                                                        NH0 nh05 = c41911Jra3.A05;
                                                        C48215Mw4 c48215Mw45 = nh05.A09;
                                                        String str6 = c48215Mw45 == null ? null : c48215Mw45.A0f;
                                                        String string11 = jSONObject.getString("text");
                                                        String string12 = jSONObject.getString("image");
                                                        String strOptString2 = jSONObject.optString("cta");
                                                        String strOptString3 = jSONObject.optString("data");
                                                        String strOptString4 = jSONObject.optString("extra");
                                                        Integer numA00 = JF8.A00(jSONObject.optString("strategy"));
                                                        String str7 = nh05.A0K;
                                                        String strOptString5 = jSONObject.optString("notificationText");
                                                        J6Y j6y = new J6Y();
                                                        j6y.A01 = string10;
                                                        j6y.A05 = str6;
                                                        j6y.A0B = string11;
                                                        j6y.A06 = string12;
                                                        j6y.A02 = strOptString2;
                                                        j6y.A03 = strOptString3;
                                                        j6y.A04 = strOptString4;
                                                        j6y.A0A = str7;
                                                        j6y.A08 = strOptString5;
                                                        j6y.A00 = numA00;
                                                        j6y.A07 = strA0c;
                                                        j6y.A09 = null;
                                                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                                        c41911Jra3.A02.get();
                                                        c41911Jra3.A03.get();
                                                        C41721JmR.A00(fbUserSessionA003, j6y, strA073, NPR.A06());
                                                        return;
                                                    } catch (JSONException unused4) {
                                                        ((NP2) c41911Jra3.A04.get()).A0J("client_open_thread_custom_update_error", "Could not parse cached payload data to trigger open thread custom update from client");
                                                        return;
                                                    }
                                                }
                                                return;
                                            }
                                            if (this instanceof C38902Ic8) {
                                                C38902Ic8 c38902Ic8 = (C38902Ic8) this;
                                                C56332fO c56332fO2 = new C56332fO(C18O.A0A(C273418w.A03(c38902Ic8.A00), "games_custom_updates"), 63);
                                                L02 l0218 = c38902Ic8.A04;
                                                l0218.B0l(40);
                                                l0218.getString(49);
                                                String string13 = l0218.getString(46);
                                                Long lA0g2 = string13 != null ? AbstractC18180ln.A0g(string13) : null;
                                                String string14 = l0218.getString(53);
                                                String string15 = l0218.getString(57);
                                                EnumC40051IzR[] enumC40051IzRArrValues2 = EnumC40051IzR.values();
                                                int length4 = enumC40051IzRArrValues2.length;
                                                int i10 = 0;
                                                int i11 = 0;
                                                while (true) {
                                                    if (i11 >= length4) {
                                                        enumC40051IzR = null;
                                                        break;
                                                    }
                                                    enumC40051IzR = enumC40051IzRArrValues2[i11];
                                                    if (AbstractC18140lj.A0c(enumC40051IzR.toString(), string14, true)) {
                                                        break;
                                                    } else {
                                                        i11++;
                                                    }
                                                }
                                                String string16 = l0218.getString(52);
                                                Long lA0g3 = string16 != null ? AbstractC18180ln.A0g(string16) : null;
                                                String string17 = l0218.getString(48);
                                                EnumC39969Ixq[] enumC39969IxqArrValues = EnumC39969Ixq.values();
                                                int length5 = enumC39969IxqArrValues.length;
                                                while (true) {
                                                    if (i10 >= length5) {
                                                        enumC39969Ixq = null;
                                                        break;
                                                    }
                                                    enumC39969Ixq = enumC39969IxqArrValues[i10];
                                                    if (AbstractC18140lj.A0c(enumC39969Ixq.toString(), string17, true)) {
                                                        break;
                                                    } else {
                                                        i10++;
                                                    }
                                                }
                                                String string18 = l0218.getString(44);
                                                String string19 = l0218.getString(54);
                                                if (string19 == null) {
                                                    string19 = "data:image/png;base64,iVBORw0KGgoAAAANSUhEUgAAAMgAAADICAQAAAAHUWYVAAABKUlEQVR42u3RMQEAAAjDMOZf9DDBwZFKaNKOHhUgQAQEiIAAERAgAgJEQAQEiIAAERAgAgJEQAQEiIAAERAgAgJEQAQEiIAAERAgAgJEQAQEiIAAERAgAgJEQAQEiIAAERAgAgJEQAQEiIAAERAgAgJEQAQEiIAAERAgAgJEQAQEiIAAERAgAgJEQAQEiIAAERAgAgJEQICYAERAgAgIEAEBIiBABERAgAgIEAEBIiBABERAgAgIEAEBIiBABERAgAgIEAEBIiBABERAgAgIEAEBIiBABERAgAgIEAEBIiBABERAgAgIEAEBIiBABERAgAgIEAEBIiBABERAgAgIEAEBIiBABAQIECACAkRAgAgIEAEBIiACAkRAgAgIEAEBIiACAkRAgOiyBdIBj0hI3a/GAAAAAElFTkSuQmCC";
                                                }
                                                C40813JTo c40813JToA045 = A04(c38902Ic8.A01);
                                                JSONObject jSONObject2 = (c40813JToA045 == null || (c41911Jra2 = (C41911Jra) C273418w.A0D(c40813JToA045.A01)) == null) ? null : c41911Jra2.A08;
                                                String strA066 = L02.A06(l0218);
                                                String string20 = l0218.getString(50);
                                                String string21 = l0218.getString(51);
                                                if (lA0g2 == null || enumC39969Ixq == null || string18 == null || string21 == null || jSONObject2 == null) {
                                                    C38902Ic8.A00(c56332fO2, enumC40051IzR, c38902Ic8, null, new J03("Could not retrieve details to send e2ee custom update"));
                                                    return;
                                                }
                                                try {
                                                    if (enumC40051IzR != EnumC40051IzR.TOURNAMENT_RESHARE) {
                                                        C273418w.A0G(c38902Ic8.A03);
                                                        C24750yX.A0C(c118825ig.A00);
                                                        if (strA066 == null || (strOptString = jSONObject2.optString("extra", null)) == null) {
                                                            string20 = jSONObject2.optString("text", null);
                                                            string19 = jSONObject2.optString("image");
                                                        } else {
                                                            try {
                                                                jSONObjectOptJSONObject = C18N.A18(strOptString).optJSONObject("text_localizations");
                                                            } catch (JSONException unused5) {
                                                            }
                                                            if (jSONObjectOptJSONObject != null) {
                                                                string20 = jSONObjectOptJSONObject.optString(strA066, null);
                                                                if (string20 == null) {
                                                                }
                                                                string19 = jSONObject2.optString("image");
                                                            }
                                                        }
                                                    }
                                                    if (string20 == null || string19 == null) {
                                                        return;
                                                    }
                                                    try {
                                                        FbUserSession fbUserSessionA0G = AbstractC165637oT.A0G(c118825ig.A00);
                                                        C32893FeD c32893FeD = (C32893FeD) C273418w.A0D(c38902Ic8.A03);
                                                        long jLongValue = lA0g2.longValue();
                                                        C40813JTo c40813JToA046 = A04(c38902Ic8.A01);
                                                        String str8 = (c40813JToA046 == null || (c48215Mw43 = c40813JToA046.A05.A09) == null) ? null : c48215Mw43.A0g;
                                                        C40813JTo c40813JToA047 = A04(c38902Ic8.A01);
                                                        String str9 = (c40813JToA047 == null || (c48215Mw42 = c40813JToA047.A05.A09) == null) ? null : c48215Mw42.A0i;
                                                        C40813JTo c40813JToA048 = A04(c38902Ic8.A01);
                                                        String strA0c = (c40813JToA048 == null || (c41911Jra = (C41911Jra) C273418w.A0D(c40813JToA048.A01)) == null || string15 == null) ? null : AnonymousClass001.A0c(string15, c41911Jra.A07);
                                                        c32893FeD.A00(enumC39969Ixq, fbUserSessionA0G, null, string20, string19, string18, string21, str8, str9, null, strA0c, null, jLongValue);
                                                        if (C0JZ.A00(c56332fO2)) {
                                                            c56332fO2.A0A("client_enable_e2ee", true);
                                                            c56332fO2.A0C("custom_update_event", AbstractC76793hO.A00(14));
                                                            C40813JTo c40813JToA049 = A04(c38902Ic8.A01);
                                                            c56332fO2.A0C("game_id", (c40813JToA049 == null || (c48215Mw4 = c40813JToA049.A05.A09) == null) ? null : c48215Mw4.A0f);
                                                            c56332fO2.A0A("is_e2ee", true);
                                                            c56332fO2.A0B(AbstractC76793hO.A00(27), lA0g3);
                                                            c56332fO2.A0C("media_type", "IMAGE");
                                                            C40813JTo c40813JToA0410 = A04(c38902Ic8.A01);
                                                            c56332fO2.A0C("session_id", c40813JToA0410 != null ? c40813JToA0410.A05.A0K : null);
                                                            c56332fO2.A08(enumC40051IzR, "update_trigger");
                                                            c56332fO2.Beo();
                                                            return;
                                                        }
                                                        return;
                                                    } catch (Throwable th) {
                                                        C38902Ic8.A00(c56332fO2, enumC40051IzR, c38902Ic8, null, th);
                                                        return;
                                                    }
                                                } catch (JSONException e2) {
                                                    C38902Ic8.A00(c56332fO2, enumC40051IzR, c38902Ic8, "Invalid JSON payload data in InviteAsync", e2);
                                                    ((NP2) C273418w.A0D(c38902Ic8.A02)).A0J("update_decode_error", AnonymousClass001.A0Z(e2, "Invalid JSON payload data in InviteAsync: ", AnonymousClass001.A0k()));
                                                    return;
                                                }
                                            }
                                            if (this instanceof C38879Ibl) {
                                                C38879Ibl c38879Ibl = (C38879Ibl) this;
                                                L02 l0219 = c38879Ibl.A01;
                                                String strA089 = L02.A08(l0219, XplatRemoteAsset.UNKNOWN, 36);
                                                boolean z9 = l0219.getBoolean(35, false);
                                                if (l0219.getBoolean(38, false)) {
                                                    ((C50e) C273418w.A0D(c38879Ibl.A00)).A0C(AbstractC165637oT.A0G(c118825ig.A00), "fb.action.fosheaderrefresh");
                                                }
                                                C50e c50e = (C50e) C273418w.A0D(c38879Ibl.A00);
                                                if (z9) {
                                                    c50e.A0E(strA089);
                                                    return;
                                                } else {
                                                    c50e.A0F(strA089);
                                                    return;
                                                }
                                            }
                                            if (this instanceof C38862IbU) {
                                                String strA055 = L02.A05(((C38862IbU) this).A00);
                                                abstractC36708HbwA0x = AbstractC36435HSq.A0x(c118825ig);
                                                ksp = new KV1(c118825ig, strA055);
                                            } else {
                                                if (this instanceof C38861IbT) {
                                                    String strA056 = L02.A05(((C38861IbT) this).A00);
                                                    str2 = "FBDismissDialogAction";
                                                    if (strA056 == null) {
                                                        str3 = "Can't find targetId of dialog to dismiss";
                                                    } else {
                                                        Dialog dialogA00 = AbstractC41942Js9.A00(strA056);
                                                        if (dialogA00 != null && dialogA00.isShowing()) {
                                                            dialogA00.dismiss();
                                                            return;
                                                        }
                                                        str3 = "Can't find dialog";
                                                    }
                                                    C18960nH.A0F(str2, str3);
                                                    return;
                                                }
                                                if (this instanceof C38860IbS) {
                                                    C38860IbS c38860IbS = (C38860IbS) this;
                                                    L02 l0220 = c38860IbS.A00;
                                                    String strBGC2 = l0220.BGC(35, null);
                                                    String strBGC3 = l0220.BGC(36, null);
                                                    String strBGC4 = l0220.BGC(38, null);
                                                    L02 l02B0l5 = l0220.B0l(42);
                                                    AbstractC41993JtO abstractC41993JtOA043 = l02B0l5 != null ? C36597Ha8.A04(l02B0l5, c118825ig) : null;
                                                    Object obj = AbstractC22363AkO.A0X(l0220, c118825ig).A00[1];
                                                    Calendar calendar = Calendar.getInstance();
                                                    SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd");
                                                    try {
                                                        if (obj != null) {
                                                            Date date = simpleDateFormat.parse(obj.toString());
                                                            Preconditions.checkNotNull(date);
                                                            time = date.getTime();
                                                        } else if (strBGC2 == null) {
                                                            time = System.currentTimeMillis();
                                                        } else {
                                                            Date date2 = simpleDateFormat.parse(strBGC2);
                                                            Preconditions.checkNotNull(date2);
                                                            time = date2.getTime();
                                                        }
                                                        calendar.setTimeInMillis(time);
                                                        dialogC37892Hzi = new DatePickerDialog(c118825ig.A00, C01942._name_removed__res_0x7f1f015e, new C42070Jux(abstractC41993JtOA043, c38860IbS, calendar), calendar.get(1), calendar.get(2), calendar.get(5));
                                                        if (strBGC4 != null) {
                                                            DatePicker datePicker = dialogC37892Hzi.getDatePicker();
                                                            Date date3 = simpleDateFormat.parse(strBGC4);
                                                            Preconditions.checkNotNull(date3);
                                                            datePicker.setMinDate(date3.getTime());
                                                        }
                                                        if (strBGC3 != null) {
                                                            DatePicker datePicker2 = dialogC37892Hzi.getDatePicker();
                                                            Date date4 = simpleDateFormat.parse(strBGC3);
                                                            Preconditions.checkNotNull(date4);
                                                            datePicker2.setMaxDate(date4.getTime());
                                                        }
                                                    } catch (ParseException | Exception e3) {
                                                        e = e3;
                                                    }
                                                } else {
                                                    if (!(this instanceof C38878Ibk)) {
                                                        if (this instanceof C38859IbR) {
                                                            l02 = ((C38859IbR) this).A00;
                                                            String strA057 = L02.A05(l02);
                                                            if (strA057 == null) {
                                                                AbstractC41934Js0.A01(c118825ig, AnonymousClass001.A0P("The Close BottomSheet Action has no target id."));
                                                                return;
                                                            }
                                                            Dialog dialogA002 = AbstractC41942Js9.A00(strA057);
                                                            if (dialogA002 == null || !dialogA002.isShowing()) {
                                                                return;
                                                            } else {
                                                                dialogA002.dismiss();
                                                            }
                                                        } else {
                                                            if (this instanceof C38894Ic0) {
                                                                C38894Ic0 c38894Ic0 = (C38894Ic0) this;
                                                                L02 l0221 = c38894Ic0.A04;
                                                                L02 l02A022 = AbstractC36435HSq.A0x(c118825ig).A02(c118825ig, L02.A05(l0221), "NTCopyToClipboardAction.performActionInternal");
                                                                if (l02A022 == null) {
                                                                    string3 = L02.A06(l0221);
                                                                    if (string3 == null) {
                                                                        return;
                                                                    } else {
                                                                        context2 = c118825ig.A00;
                                                                    }
                                                                } else {
                                                                    CharSequence charSequenceA06 = C38694IVj.A06((C1D3) C273418w.A0D(c38894Ic0.A02), (C78543ks) C273418w.A0D(c38894Ic0.A03), (GSD) C273418w.A0D(c38894Ic0.A00), (C41876Jqw) C273418w.A0D(c38894Ic0.A01), l02A022, c118825ig, true);
                                                                    if (charSequenceA06 == null) {
                                                                        return;
                                                                    }
                                                                    context2 = c118825ig.A00;
                                                                    string3 = charSequenceA06.toString();
                                                                }
                                                                AbstractC18000lS.A02(context2, string3, null);
                                                                return;
                                                            }
                                                            if (this instanceof C38858IbQ) {
                                                                C38858IbQ c38858IbQ = (C38858IbQ) this;
                                                                Context context11 = c118825ig.A00;
                                                                C24750yX.A0C(context11);
                                                                Activity activityA00 = C0A0.A00(context11);
                                                                if (activityA00 == null) {
                                                                    return;
                                                                }
                                                                Intent intent3 = activityA00.getIntent();
                                                                l02 = c38858IbQ.A00;
                                                                if (l02.getBoolean(36, false)) {
                                                                    intent3.putExtra(C18M.A00(402), true);
                                                                } else {
                                                                    intent3.putExtra("exit_animation_override_id", AbstractC41541rq.A00(activityA00, C0RG.A15));
                                                                }
                                                                activityA00.setIntent(intent3);
                                                                activityA00.finish();
                                                            } else {
                                                                if (this instanceof C38857IbP) {
                                                                    L02 l0222 = ((C38857IbP) this).A00;
                                                                    String strA045 = L02.A04(l0222);
                                                                    if (strA045 != null) {
                                                                        AbstractC36766Hcw.A01(l0222, c118825ig, new C44871L9k(C24750yX.A07(c118825ig)), new HY9(null, strA045, null, -1));
                                                                        return;
                                                                    }
                                                                    return;
                                                                }
                                                                if (this instanceof C38856IbO) {
                                                                    L02 l0223 = ((C38856IbO) this).A00;
                                                                    String strA046 = L02.A04(l0223);
                                                                    if (strA046 != null) {
                                                                        HY9 hy9 = new HY9(null, strA046, null, -1);
                                                                        C36443HSz c36443HSz = new C36443HSz();
                                                                        c36443HSz.A04(c118825ig, 0);
                                                                        AbstractC36766Hcw.A03(l0223, c118825ig, c36443HSz, hy9);
                                                                        return;
                                                                    }
                                                                    return;
                                                                }
                                                                if (this instanceof C38855IbN) {
                                                                    C38855IbN c38855IbN = (C38855IbN) this;
                                                                    ReqContext reqContextA04 = C03H.A04("NTAsyncAction", 0);
                                                                    try {
                                                                        L02 l0224 = c38855IbN.A00;
                                                                        C42010Jtj c42010Jtj = (C42010Jtj) AbstractC42032JuC.A07(l0224, c118825ig);
                                                                        C0CO.A02(c42010Jtj);
                                                                        List listAeZ2 = l0224.AeZ(44);
                                                                        ArrayList arrayListA0t = AnonymousClass001.A0t();
                                                                        Iterator it5 = listAeZ2.iterator();
                                                                        while (it5.hasNext()) {
                                                                            arrayListA0t.add(C36597Ha8.A04(AbstractC36435HSq.A14(it5), c118825ig));
                                                                        }
                                                                        List listAeZ3 = l0224.AeZ(40);
                                                                        ArrayList arrayListA0t2 = AnonymousClass001.A0t();
                                                                        Iterator it6 = listAeZ3.iterator();
                                                                        while (it6.hasNext()) {
                                                                            arrayListA0t2.add(C36597Ha8.A04(AbstractC36435HSq.A14(it6), c118825ig));
                                                                        }
                                                                        List listAeZ4 = l0224.AeZ(50);
                                                                        int i12 = l0224.getInt(61, C42010Jtj.A0C.nextInt());
                                                                        int i13 = l0224.getInt(51, 62717953);
                                                                        C0M4 c0m42 = c42010Jtj.A09;
                                                                        C18N.A0V(c0m42).markerStart(i13, i12);
                                                                        MarkerEditor markerEditorWithMarker = C18N.A0V(c0m42).withMarker(i13, i12);
                                                                        String strBGC5 = l0224.BGC(36, "");
                                                                        int iIndexOf = strBGC5.indexOf(63);
                                                                        markerEditorWithMarker.annotate("endpoint", iIndexOf >= 0 ? strBGC5.substring(0, iIndexOf) : XplatRemoteAsset.UNKNOWN);
                                                                        markerEditorWithMarker.annotate("async_payload", l0224.BGC(36, ""));
                                                                        markerEditorWithMarker.annotate("nt_callsite", AbstractC42032JuC.A09(c118825ig));
                                                                        markerEditorWithMarker.markerEditingCompleted();
                                                                        int i14 = c42010Jtj.A00;
                                                                        if (!l0224.getBoolean(38, false)) {
                                                                            String strBGC6 = l0224.BGC(45, "FIRE_ONCE");
                                                                            switch (strBGC6.hashCode()) {
                                                                                case -1765190934:
                                                                                    if (strBGC6.equals("FIRE_ONCE")) {
                                                                                        if (i14 != 0) {
                                                                                            str = "repeat of fire once action";
                                                                                            break;
                                                                                        }
                                                                                        AnonymousClass001.A1J(c42010Jtj.A02, i14);
                                                                                        C42010Jtj.A03(c118825ig, arrayListA0t);
                                                                                        C58472je c58472jeA0H = AbstractC22352AkD.A0H(74);
                                                                                        c58472jeA0H.A06(((C84883x4) c42010Jtj.A07.get()).A00(), "nt_context");
                                                                                        string = l0224.getString(41);
                                                                                        if (string != null) {
                                                                                            ArrayList arrayListA0t3 = AnonymousClass001.A0t();
                                                                                            ArrayList arrayListA0t4 = AnonymousClass001.A0t();
                                                                                            if (AbstractC36435HSq.A0x(c118825ig).A08(new JWE(AbstractC42032JuC.A01(c118825ig).A00, arrayListA0t4), c118825ig, string, AbstractC10760Rg.A0Z("NTFormUtil.list.", "NTAsyncActionController.getFromData"))) {
                                                                                                Iterator it7 = arrayListA0t4.iterator();
                                                                                                while (it7.hasNext()) {
                                                                                                    arrayListA0t3.add(((J2G) it7.next()).A00);
                                                                                                }
                                                                                                try {
                                                                                                    String strA03 = ((C82973t2) c42010Jtj.A08.get()).A03(arrayListA0t3);
                                                                                                    if (strA03 != null) {
                                                                                                        C58472je c58472jeA0H2 = AbstractC22352AkD.A0H(97);
                                                                                                        c58472jeA0H2.A0A(AbstractC22351AkC.A00(29), strA03);
                                                                                                        c58472jeA0H.A06(c58472jeA0H2, "client_data");
                                                                                                    }
                                                                                                } catch (IOException e4) {
                                                                                                    throw C18N.A0r("Could not parse clientData", e4);
                                                                                                }
                                                                                            }
                                                                                        }
                                                                                        c58472jeA0H.A0A("payload", l0224.BGC(36, ""));
                                                                                        string2 = l0224.getString(48);
                                                                                        if (string2 != null) {
                                                                                            HashMap mapA0w = AnonymousClass001.A0w();
                                                                                            C37991kY c37991kYA00 = C37991kY.A00();
                                                                                            C82973t2 c82973t2 = new C82973t2(c37991kYA00, c37991kYA00._serializationConfig);
                                                                                            try {
                                                                                                AbstractC38141kx abstractC38141kxA0F = c37991kYA00.A0F(string2);
                                                                                                Iterator itA0P = abstractC38141kxA0F.A0P();
                                                                                                while (itA0P.hasNext()) {
                                                                                                    String strA0h3 = AnonymousClass001.A0h(itA0P);
                                                                                                    mapA0w.put(strA0h3, AbstractC42032JuC.A04(c118825ig).A01(c118825ig, abstractC38141kxA0F.A0G(strA0h3).A0L()).Asd(AbstractC42032JuC.A01(c118825ig)));
                                                                                                }
                                                                                                EnumC38901mB enumC38901mB = EnumC38901mB.FAIL_ON_EMPTY_BEANS;
                                                                                                C38791m0 c38791m0 = c82973t2._config;
                                                                                                C38791m0 c38791m0A0F = c38791m0.A0F(enumC38901mB);
                                                                                                if (c38791m0A0F != c38791m0) {
                                                                                                    c82973t2 = new C82973t2(c82973t2, c38791m0A0F);
                                                                                                }
                                                                                                String strA032 = c82973t2.A03(mapA0w);
                                                                                                if (strA032 != null) {
                                                                                                    c58472jeA0H.A0A("state_data", strA032);
                                                                                                }
                                                                                            } catch (IOException e5) {
                                                                                                AbstractC41934Js0.A00(c118825ig, e5);
                                                                                            }
                                                                                        }
                                                                                        AbstractC42032JuC.A01(c118825ig).A00(L6F.class);
                                                                                        c42010Jtj.A03 = ((ExecutorService) c42010Jtj.A06.get()).submit(C0w1.A02("NTAsyncActionController_performActionImpl", new Kb2(c58472jeA0H, c42010Jtj, l0224, c118825ig, arrayListA0t2, listAeZ4, i14, i12), ReqContextTypeResolver.resolveName("nt_async_action_controller")));
                                                                                        c42010Jtj.A00++;
                                                                                        if (reqContextA04 == null) {
                                                                                            reqContextA04.close();
                                                                                            return;
                                                                                        }
                                                                                        return;
                                                                                    }
                                                                                    String strA0Z = AbstractC10760Rg.A0Z("unrecognized async action type: ", strBGC6);
                                                                                    C42010Jtj.A01(c42010Jtj, l0224, strA0Z, i12);
                                                                                    AbstractC41934Js0.A02(c118825ig, strA0Z);
                                                                                    if (reqContextA04 == null) {
                                                                                    }
                                                                                case 118053941:
                                                                                    if (strBGC6.equals("BLOCKING")) {
                                                                                        c42010Jtj.A04 = true;
                                                                                        c42010Jtj.A05 = false;
                                                                                        if (c42010Jtj.A03 != null) {
                                                                                            str = "blocking action already in progress";
                                                                                            break;
                                                                                        }
                                                                                        AnonymousClass001.A1J(c42010Jtj.A02, i14);
                                                                                        C42010Jtj.A03(c118825ig, arrayListA0t);
                                                                                        C58472je c58472jeA0H3 = AbstractC22352AkD.A0H(74);
                                                                                        c58472jeA0H3.A06(((C84883x4) c42010Jtj.A07.get()).A00(), "nt_context");
                                                                                        string = l0224.getString(41);
                                                                                        if (string != null) {
                                                                                        }
                                                                                        c58472jeA0H3.A0A("payload", l0224.BGC(36, ""));
                                                                                        string2 = l0224.getString(48);
                                                                                        if (string2 != null) {
                                                                                        }
                                                                                        AbstractC42032JuC.A01(c118825ig).A00(L6F.class);
                                                                                        c42010Jtj.A03 = ((ExecutorService) c42010Jtj.A06.get()).submit(C0w1.A02("NTAsyncActionController_performActionImpl", new Kb2(c58472jeA0H3, c42010Jtj, l0224, c118825ig, arrayListA0t2, listAeZ4, i14, i12), ReqContextTypeResolver.resolveName("nt_async_action_controller")));
                                                                                        c42010Jtj.A00++;
                                                                                        if (reqContextA04 == null) {
                                                                                        }
                                                                                    }
                                                                                    String strA0Z2 = AbstractC10760Rg.A0Z("unrecognized async action type: ", strBGC6);
                                                                                    C42010Jtj.A01(c42010Jtj, l0224, strA0Z2, i12);
                                                                                    AbstractC41934Js0.A02(c118825ig, strA0Z2);
                                                                                    if (reqContextA04 == null) {
                                                                                    }
                                                                                    break;
                                                                                case 1453483771:
                                                                                    if (strBGC6.equals("ANY_ORDER")) {
                                                                                        c42010Jtj.A04 = true;
                                                                                        c42010Jtj.A05 = false;
                                                                                        AnonymousClass001.A1J(c42010Jtj.A02, i14);
                                                                                        C42010Jtj.A03(c118825ig, arrayListA0t);
                                                                                        C58472je c58472jeA0H32 = AbstractC22352AkD.A0H(74);
                                                                                        c58472jeA0H32.A06(((C84883x4) c42010Jtj.A07.get()).A00(), "nt_context");
                                                                                        string = l0224.getString(41);
                                                                                        if (string != null) {
                                                                                        }
                                                                                        c58472jeA0H32.A0A("payload", l0224.BGC(36, ""));
                                                                                        string2 = l0224.getString(48);
                                                                                        if (string2 != null) {
                                                                                        }
                                                                                        AbstractC42032JuC.A01(c118825ig).A00(L6F.class);
                                                                                        c42010Jtj.A03 = ((ExecutorService) c42010Jtj.A06.get()).submit(C0w1.A02("NTAsyncActionController_performActionImpl", new Kb2(c58472jeA0H32, c42010Jtj, l0224, c118825ig, arrayListA0t2, listAeZ4, i14, i12), ReqContextTypeResolver.resolveName("nt_async_action_controller")));
                                                                                        c42010Jtj.A00++;
                                                                                        if (reqContextA04 == null) {
                                                                                        }
                                                                                    }
                                                                                    String strA0Z22 = AbstractC10760Rg.A0Z("unrecognized async action type: ", strBGC6);
                                                                                    C42010Jtj.A01(c42010Jtj, l0224, strA0Z22, i12);
                                                                                    AbstractC41934Js0.A02(c118825ig, strA0Z22);
                                                                                    if (reqContextA04 == null) {
                                                                                    }
                                                                                    break;
                                                                                case 1479778654:
                                                                                    if (strBGC6.equals("REQUEST_ORDER")) {
                                                                                        c42010Jtj.A04 = true;
                                                                                        c42010Jtj.A05 = true;
                                                                                        AnonymousClass001.A1J(c42010Jtj.A02, i14);
                                                                                        C42010Jtj.A03(c118825ig, arrayListA0t);
                                                                                        C58472je c58472jeA0H322 = AbstractC22352AkD.A0H(74);
                                                                                        c58472jeA0H322.A06(((C84883x4) c42010Jtj.A07.get()).A00(), "nt_context");
                                                                                        string = l0224.getString(41);
                                                                                        if (string != null) {
                                                                                        }
                                                                                        c58472jeA0H322.A0A("payload", l0224.BGC(36, ""));
                                                                                        string2 = l0224.getString(48);
                                                                                        if (string2 != null) {
                                                                                        }
                                                                                        AbstractC42032JuC.A01(c118825ig).A00(L6F.class);
                                                                                        c42010Jtj.A03 = ((ExecutorService) c42010Jtj.A06.get()).submit(C0w1.A02("NTAsyncActionController_performActionImpl", new Kb2(c58472jeA0H322, c42010Jtj, l0224, c118825ig, arrayListA0t2, listAeZ4, i14, i12), ReqContextTypeResolver.resolveName("nt_async_action_controller")));
                                                                                        c42010Jtj.A00++;
                                                                                        if (reqContextA04 == null) {
                                                                                        }
                                                                                    }
                                                                                    String strA0Z222 = AbstractC10760Rg.A0Z("unrecognized async action type: ", strBGC6);
                                                                                    C42010Jtj.A01(c42010Jtj, l0224, strA0Z222, i12);
                                                                                    AbstractC41934Js0.A02(c118825ig, strA0Z222);
                                                                                    if (reqContextA04 == null) {
                                                                                    }
                                                                                    break;
                                                                                case 1729348786:
                                                                                    if (strBGC6.equals("CANCEL_PENDING")) {
                                                                                        c42010Jtj.A04 = false;
                                                                                        c42010Jtj.A05 = false;
                                                                                        Future future = c42010Jtj.A03;
                                                                                        if (future != null) {
                                                                                            try {
                                                                                                if (!future.cancel(false)) {
                                                                                                    ((C85303yD) c42010Jtj.A03.get()).cancel(false);
                                                                                                }
                                                                                            } catch (Exception unused6) {
                                                                                            }
                                                                                            c42010Jtj.A03 = null;
                                                                                        }
                                                                                        AnonymousClass001.A1J(c42010Jtj.A02, i14);
                                                                                        C42010Jtj.A03(c118825ig, arrayListA0t);
                                                                                        C58472je c58472jeA0H3222 = AbstractC22352AkD.A0H(74);
                                                                                        c58472jeA0H3222.A06(((C84883x4) c42010Jtj.A07.get()).A00(), "nt_context");
                                                                                        string = l0224.getString(41);
                                                                                        if (string != null) {
                                                                                        }
                                                                                        c58472jeA0H3222.A0A("payload", l0224.BGC(36, ""));
                                                                                        string2 = l0224.getString(48);
                                                                                        if (string2 != null) {
                                                                                        }
                                                                                        AbstractC42032JuC.A01(c118825ig).A00(L6F.class);
                                                                                        c42010Jtj.A03 = ((ExecutorService) c42010Jtj.A06.get()).submit(C0w1.A02("NTAsyncActionController_performActionImpl", new Kb2(c58472jeA0H3222, c42010Jtj, l0224, c118825ig, arrayListA0t2, listAeZ4, i14, i12), ReqContextTypeResolver.resolveName("nt_async_action_controller")));
                                                                                        c42010Jtj.A00++;
                                                                                        if (reqContextA04 == null) {
                                                                                        }
                                                                                    }
                                                                                    String strA0Z2222 = AbstractC10760Rg.A0Z("unrecognized async action type: ", strBGC6);
                                                                                    C42010Jtj.A01(c42010Jtj, l0224, strA0Z2222, i12);
                                                                                    AbstractC41934Js0.A02(c118825ig, strA0Z2222);
                                                                                    if (reqContextA04 == null) {
                                                                                    }
                                                                                    break;
                                                                                default:
                                                                                    String strA0Z22222 = AbstractC10760Rg.A0Z("unrecognized async action type: ", strBGC6);
                                                                                    C42010Jtj.A01(c42010Jtj, l0224, strA0Z22222, i12);
                                                                                    AbstractC41934Js0.A02(c118825ig, strA0Z22222);
                                                                                    if (reqContextA04 == null) {
                                                                                    }
                                                                                    break;
                                                                            }
                                                                        } else {
                                                                            str = "action cancelled";
                                                                        }
                                                                        C42010Jtj.A01(c42010Jtj, l0224, str, i12);
                                                                        if (reqContextA04 == null) {
                                                                        }
                                                                    } catch (Throwable th2) {
                                                                        if (reqContextA04 != null) {
                                                                            try {
                                                                                reqContextA04.close();
                                                                                throw th2;
                                                                            } catch (Throwable th3) {
                                                                                Throwable.class.getDeclaredMethod("addSuppressed", Throwable.class).invoke(th2, th3);
                                                                                throw th2;
                                                                            }
                                                                        }
                                                                        throw th2;
                                                                    }
                                                                } else {
                                                                    if (this instanceof C38885Ibr) {
                                                                        C38885Ibr c38885Ibr = (C38885Ibr) this;
                                                                        AbstractC62972t5 abstractC62972t5 = (AbstractC62972t5) C28231Dh.A01(c38885Ibr.A00, 100793);
                                                                        L02 l0225 = c38885Ibr.A02;
                                                                        abstractC62972t5.A05(L02.A05(l0225), Collections.singleton(L02.A06(l0225)), C18N.A14(c38885Ibr.A01));
                                                                        return;
                                                                    }
                                                                    if (this instanceof C38884Ibq) {
                                                                        C38884Ibq c38884Ibq = (C38884Ibq) this;
                                                                        C0M4 c0m43 = c38884Ibq.A00;
                                                                        if (c0m43.get() == null || !c38884Ibq.A02.getBoolean(36, true)) {
                                                                            return;
                                                                        }
                                                                        ((AbstractC41993JtO) c0m43.get()).A06();
                                                                        return;
                                                                    }
                                                                    if (this instanceof C38900Ic6) {
                                                                        C38900Ic6 c38900Ic6 = (C38900Ic6) this;
                                                                        Context context12 = c118825ig.A00;
                                                                        Activity activity = (Activity) AnonymousClass039.A00(context12, Activity.class);
                                                                        if (activity == null) {
                                                                            C18960nH.A0E("NTAlertAction", "Firing alert action with a non-activity context");
                                                                            return;
                                                                        }
                                                                        if (activity.isFinishing()) {
                                                                            C18960nH.A0N("NTAlertAction", "Firing alert action on a finishing activity %s", activity);
                                                                            return;
                                                                        }
                                                                        L02 l0226 = c38900Ic6.A02;
                                                                        if (l0226.BGC(36, "").length() != 12) {
                                                                            if (l0226.AeZ(32).size() <= 3) {
                                                                                int iA00 = DialogC37024HhJ.A00(context12, 0);
                                                                                JXT jxt = new JXT(new ContextThemeWrapper(context12, DialogC37024HhJ.A00(context12, iA00)));
                                                                                L02 l0227 = c38900Ic6.A02;
                                                                                jxt.A0G = l0227.getString(40);
                                                                                jxt.A0C = l0227.getString(38);
                                                                                List listAeZ5 = c38900Ic6.A02.AeZ(229);
                                                                                if (listAeZ5.isEmpty()) {
                                                                                    lithoViewA0h = null;
                                                                                } else {
                                                                                    C41681s6 c41681s6A0L4 = AbstractC22352AkD.A0L(context12);
                                                                                    lithoViewA0h = AbstractC36438HSt.A0h(A03(IUY.A05(c41681s6A0L4), c118825ig, "alert", listAeZ5), c41681s6A0L4);
                                                                                }
                                                                                jxt.A08 = lithoViewA0h;
                                                                                DialogC37894Hzk dialogC37894HzkA00 = AbstractC40404JCv.A00(jxt, iA00);
                                                                                L02 l02B0l6 = l0227.B0l(232);
                                                                                if (l02B0l6 != null) {
                                                                                    DialogInterfaceOnCancelListenerC42074Jv2 dialogInterfaceOnCancelListenerC42074Jv2 = new DialogInterfaceOnCancelListenerC42074Jv2();
                                                                                    dialogInterfaceOnCancelListenerC42074Jv2.A00 = C36597Ha8.A04(l02B0l6, c118825ig);
                                                                                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                                                                    dialogC37894HzkA00.setOnCancelListener(dialogInterfaceOnCancelListenerC42074Jv2);
                                                                                }
                                                                                if (!l0227.getBoolean(228, true)) {
                                                                                    dialogC37894HzkA00.setCanceledOnTouchOutside(false);
                                                                                }
                                                                                List listAeZ6 = l0227.AeZ(32);
                                                                                Preconditions.checkState(AbstractC36437HSs.A1Z(listAeZ6.size(), 3));
                                                                                int i15 = 0;
                                                                                for (int i16 = 0; i16 < listAeZ6.size(); i16++) {
                                                                                    C38884Ibq c38884Ibq2 = (C38884Ibq) C36597Ha8.A04(AbstractC36435HSq.A15(listAeZ6, i16), c118825ig);
                                                                                    if (c38884Ibq2.A02.getBoolean(36, true)) {
                                                                                        char c = '\ufffe';
                                                                                        if ("CANCEL".equals(c38884Ibq2.A02.BGC(38, "DEFAULT"))) {
                                                                                            String string22 = c38884Ibq2.A02.getString(40);
                                                                                            Message messageObtainMessage = C38900Ic6.A03.obtainMessage(1, c38884Ibq2);
                                                                                            C41642Jky c41642Jky = dialogC37894HzkA00.A00;
                                                                                            c41642Jky.A0P = string22;
                                                                                            c41642Jky.A08 = messageObtainMessage;
                                                                                        } else {
                                                                                            if (i15 == 0) {
                                                                                                c = '\uffff';
                                                                                            } else if (i15 == 1) {
                                                                                                c = '\ufffd';
                                                                                            }
                                                                                            String string23 = c38884Ibq2.A02.getString(40);
                                                                                            Message messageObtainMessage2 = C38900Ic6.A03.obtainMessage(1, c38884Ibq2);
                                                                                            C41642Jky c41642Jky2 = dialogC37894HzkA00.A00;
                                                                                            if (c == '\ufffd') {
                                                                                                c41642Jky2.A0Q = string23;
                                                                                                c41642Jky2.A09 = messageObtainMessage2;
                                                                                            } else if (c != '\ufffe') {
                                                                                                c41642Jky2.A0R = string23;
                                                                                                c41642Jky2.A0A = messageObtainMessage2;
                                                                                            } else {
                                                                                                c41642Jky2.A0P = string23;
                                                                                                c41642Jky2.A08 = messageObtainMessage2;
                                                                                            }
                                                                                            i15++;
                                                                                        }
                                                                                    }
                                                                                }
                                                                                dialogC37894HzkA00.show();
                                                                                return;
                                                                            }
                                                                        }
                                                                        C37905Hzv c37905HzvA0B = c38900Ic6.A01.A0B(context12);
                                                                        L02 l0228 = c38900Ic6.A02;
                                                                        c37905HzvA0B.A06 = !l0228.getBoolean(42, true);
                                                                        String strA074 = L02.A07(l0228);
                                                                        String strA067 = L02.A06(l0228);
                                                                        if (strA074 != null || strA067 != null) {
                                                                            ContentView contentView = new ContentView(context12, null);
                                                                            if (contentView.A07) {
                                                                                contentView.A07 = false;
                                                                                ContentView.A01(contentView);
                                                                                contentView.requestLayout();
                                                                                contentView.invalidate();
                                                                            }
                                                                            contentView.A05.A0B(strA074);
                                                                            contentView.requestLayout();
                                                                            contentView.invalidate();
                                                                            contentView.A04.A0B(strA067);
                                                                            contentView.requestLayout();
                                                                            contentView.invalidate();
                                                                            c37905HzvA0B.A0S(contentView);
                                                                        }
                                                                        List listA093 = L02.A09(l0228);
                                                                        for (int i17 = 0; i17 < listA093.size(); i17++) {
                                                                            C38884Ibq c38884Ibq3 = (C38884Ibq) C36597Ha8.A04(AbstractC36435HSq.A15(listA093, i17), c118825ig);
                                                                            if (c38884Ibq3.A02.getBoolean(36, true)) {
                                                                                HTL htl = c38900Ic6.A00;
                                                                                String strA075 = L02.A07(c38884Ibq3.A02);
                                                                                AbstractC272018e.A0F(htl);
                                                                                try {
                                                                                    C37943I1n c37943I1n = new C37943I1n(c37905HzvA0B, strA075, 0, 0);
                                                                                    ((AbstractC37944I1o) c37943I1n).A00 = C18O.A0D();
                                                                                    C7n7 c7n7 = (C7n7) C1075053c.A01().AK9(null);
                                                                                    C53G c53gA0E = AbstractC165607oQ.A0E();
                                                                                    c53gA0E.A01 = 0;
                                                                                    c53gA0E.A07(AbstractC22352AkD.A06(0));
                                                                                    ((AbstractC37944I1o) c37943I1n).A01 = new C64U(context12.getResources(), c7n7, null, c53gA0E, C5LL.A02, AbstractC37944I1o.A02);
                                                                                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                                                                    c37943I1n.A00 = c38884Ibq3;
                                                                                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                                                                    AbstractC272018e.A0D();
                                                                                    c37943I1n.A04 = C38900Ic6.A04;
                                                                                    L02 l0229 = c38884Ibq3.A01;
                                                                                    if (l0229 != null) {
                                                                                        C36597Ha8.A06(l0229, c118825ig).Cj1(new KEN(c37943I1n, c118825ig, 5));
                                                                                    }
                                                                                    c37905HzvA0B.A0O(c37943I1n);
                                                                                } catch (Throwable th4) {
                                                                                    AbstractC272018e.A0D();
                                                                                    throw th4;
                                                                                }
                                                                            }
                                                                        }
                                                                        dialogC37892Hzi = new DialogC37892Hzi(context12, c37905HzvA0B);
                                                                        L02 l02B0l7 = l0228.B0l(232);
                                                                        if (l02B0l7 != null) {
                                                                            DialogInterfaceOnCancelListenerC42074Jv2 dialogInterfaceOnCancelListenerC42074Jv22 = new DialogInterfaceOnCancelListenerC42074Jv2();
                                                                            dialogInterfaceOnCancelListenerC42074Jv22.A00 = C36597Ha8.A04(l02B0l7, c118825ig);
                                                                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                                                            dialogC37892Hzi.setOnCancelListener(dialogInterfaceOnCancelListenerC42074Jv22);
                                                                        }
                                                                        if (!l0228.getBoolean(228, true)) {
                                                                            dialogC37892Hzi.setCanceledOnTouchOutside(false);
                                                                        }
                                                                    } else {
                                                                        if (this instanceof C38849IbH) {
                                                                            return;
                                                                        }
                                                                        if (this instanceof C38877Ibj) {
                                                                            C38877Ibj c38877Ibj = (C38877Ibj) this;
                                                                            L02 l0230 = c38877Ibj.A01;
                                                                            Object objBLy2 = l0230.BLy(36);
                                                                            List listA094 = L02.A09(l0230);
                                                                            L02 l02B0l8 = l0230.B0l(35);
                                                                            L02 l02A00 = c38877Ibj.A00.A00(l02B0l8, c118825ig, objBLy2, listA094);
                                                                            if (l02A00 != null) {
                                                                                l02B0l8 = l02A00;
                                                                            } else if (l02B0l8 == null) {
                                                                                return;
                                                                            }
                                                                            C36597Ha8.A0A(l02B0l8, c118825ig);
                                                                            return;
                                                                        }
                                                                        if (this instanceof C38854IbM) {
                                                                            C38854IbM c38854IbM = (C38854IbM) this;
                                                                            L02 l0231 = c38854IbM.A00;
                                                                            String strBGC7 = l0231.BGC(MinidumpReader.MODULE_FULL_SIZE, "");
                                                                            String string24 = l0231.getString(113);
                                                                            if (AbstractC36435HSq.A0x(c118825ig).A02(c118825ig, strBGC7, string24) == null) {
                                                                                return;
                                                                            }
                                                                            int i18 = l0231.getInt(106, Integer.MAX_VALUE);
                                                                            Integer numValueOf = Integer.valueOf(i18);
                                                                            if (i18 == Integer.MAX_VALUE) {
                                                                                return;
                                                                            }
                                                                            String string25 = l0231.getString(109);
                                                                            Object objBLy3 = string25 != null ? l0231.BLy(string25.charAt(0)) : null;
                                                                            abstractC36708HbwA0x = AbstractC36435HSq.A0x(c118825ig);
                                                                            ksp = new KZT(c38854IbM, c118825ig, numValueOf, objBLy3, strBGC7, string24);
                                                                        } else {
                                                                            if (this instanceof C38853IbL) {
                                                                                Iterator it8 = AbstractC41936Js2.A01(c118825ig, L02.A09(((C38853IbL) this).A00)).iterator();
                                                                                while (it8.hasNext()) {
                                                                                    L02 l02A14 = AbstractC36435HSq.A14(it8);
                                                                                    C36597Ha8.A0A(l02A14, c118825ig);
                                                                                    AbstractC41936Js2.A02(l02A14, c118825ig);
                                                                                }
                                                                                return;
                                                                            }
                                                                            if (this instanceof C38883Ibp) {
                                                                                abstractC36708HbwA0x = AbstractC36435HSq.A0x(c118825ig);
                                                                                ksp = new KV0((C38883Ibp) this, c118825ig);
                                                                            } else {
                                                                                if (this instanceof C38898Ic4) {
                                                                                    C38898Ic4 c38898Ic4 = (C38898Ic4) this;
                                                                                    abstractC41993JtOA04 = c38898Ic4.A00;
                                                                                    if (abstractC41993JtOA04 == null) {
                                                                                        abstractC41993JtOA04 = C36597Ha8.A04(c38898Ic4.A01, c118825ig);
                                                                                        c38898Ic4.A00 = abstractC41993JtOA04;
                                                                                    }
                                                                                    abstractC41993JtOA04.A06();
                                                                                    return;
                                                                                }
                                                                                if (this instanceof C38882Ibo) {
                                                                                    C38882Ibo c38882Ibo = (C38882Ibo) this;
                                                                                    AbstractC41993JtO abstractC41993JtO = c38882Ibo.A00;
                                                                                    if (abstractC41993JtO != null) {
                                                                                        C40787JSh c40787JSh = c38882Ibo.A01;
                                                                                        AbstractC36939Hfp.A00(c118825ig);
                                                                                        long j4 = c38882Ibo.A02.getInt(38, 0);
                                                                                        KY0 ky0 = new KY0(abstractC41993JtO, c40787JSh, ((AbstractC41993JtO) c38882Ibo).A00, c40787JSh.A00);
                                                                                        c40787JSh.A01 = ky0;
                                                                                        c40787JSh.A03.postDelayed(ky0, j4);
                                                                                        return;
                                                                                    }
                                                                                    return;
                                                                                }
                                                                                if (this instanceof C38852IbK) {
                                                                                    L02 l02A03 = AbstractC42032JuC.A03(c118825ig).A03(c118825ig, ((C38852IbK) this).A00);
                                                                                    if (l02A03 != null) {
                                                                                        Object objA073 = AbstractC42032JuC.A07(l02A03, c118825ig);
                                                                                        C0CO.A02(objA073);
                                                                                        C40787JSh c40787JSh2 = (C40787JSh) objA073;
                                                                                        if (l02A03.getBoolean(38, false)) {
                                                                                            c40787JSh2.A02 = true;
                                                                                            return;
                                                                                        } else {
                                                                                            c40787JSh2.A00++;
                                                                                            return;
                                                                                        }
                                                                                    }
                                                                                    return;
                                                                                }
                                                                                if (this instanceof C38874Ibg) {
                                                                                    C38874Ibg c38874Ibg = (C38874Ibg) this;
                                                                                    L02 l0232 = c38874Ibg.A01;
                                                                                    L02 l0233 = (L02) C18N.A0p(l0232.AeZ(36));
                                                                                    Object objA02 = AbstractC42032JuC.A01(c118825ig).A00.A00.A03(c118825ig.A00, l0233.BGX()).A02(AbstractC42032JuC.A04(c118825ig), l0233, c118825ig);
                                                                                    List listA095 = L02.A09(l0232);
                                                                                    L02 l02B0l9 = l0232.B0l(35);
                                                                                    L02 l02A002 = c38874Ibg.A00.A00(l02B0l9, c118825ig, objA02, listA095);
                                                                                    if (l02A002 != null) {
                                                                                        l02B0l9 = l02A002;
                                                                                    } else if (l02B0l9 == null) {
                                                                                        return;
                                                                                    }
                                                                                    C36597Ha8.A0A(l02B0l9, c118825ig);
                                                                                    return;
                                                                                }
                                                                                if (this instanceof C38851IbJ) {
                                                                                    abstractC36708HbwA0x = AbstractC36435HSq.A0x(c118825ig);
                                                                                    ksp = new KSP((C38851IbJ) this);
                                                                                } else {
                                                                                    C38899Ic5 c38899Ic5 = (C38899Ic5) this;
                                                                                    context = c118825ig.A00;
                                                                                    C24750yX.A0C(context);
                                                                                    A0B = c38899Ic5.A00.A0B(context);
                                                                                    C24750yX.A0F(A0B);
                                                                                    L02 l0234 = c38899Ic5.A01;
                                                                                    String string26 = l0234.getString(48);
                                                                                    String string27 = l0234.getString(46);
                                                                                    C118825ig c118825ig2 = c38899Ic5.A02;
                                                                                    C41681s6 c41681s6A0L5 = AbstractC22352AkD.A0L(c118825ig2.A00);
                                                                                    L02 l02B0l10 = l0234.B0l(40);
                                                                                    Drawable drawableA00 = AbstractC40405JCw.A00(c41681s6A0L5, l0234, c118825ig2, 44);
                                                                                    if ((string26 == null || string26.length() == 0) && (string27 == null || string27.length() == 0)) {
                                                                                        if (l02B0l10 != null) {
                                                                                            IUY iuyA034 = A03(IUY.A05(c41681s6A0L5), c118825ig2, "figBottomsheet", C24750yX.A07(l02B0l10));
                                                                                            C24750yX.A0C(iuyA034);
                                                                                            LithoView lithoViewA0h3 = AbstractC36438HSt.A0h(iuyA034, c41681s6A0L5);
                                                                                            A0B.A0S(lithoViewA0h3);
                                                                                            lithoViewA0h3.Bmq();
                                                                                        }
                                                                                        List listAeZ7 = c38899Ic5.A01.AeZ(49);
                                                                                        C24750yX.A0C(listAeZ7);
                                                                                        it = listAeZ7.iterator();
                                                                                        while (it.hasNext()) {
                                                                                            L02 l02A142 = AbstractC36435HSq.A14(it);
                                                                                            AbstractC41993JtO abstractC41993JtOA05 = C36597Ha8.A05(l02A142, c118825ig, 35);
                                                                                            C41681s6 c41681s6A0L6 = AbstractC22352AkD.A0L(context);
                                                                                            C37907Hzx c37907Hzx = new C37907Hzx(A0B, null, 0, 0);
                                                                                            c37907Hzx.A00 = abstractC41993JtOA05;
                                                                                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                                                                            C24750yX.A0F(l02A142);
                                                                                            c37907Hzx.A03(AbstractC40405JCw.A00(c41681s6A0L6, l02A142, c118825ig, 41));
                                                                                            c37907Hzx.A05(l02A142.getString(45));
                                                                                            c37907Hzx.A06(L02.A05(l02A142));
                                                                                            c37907Hzx.A07(l02A142.getBoolean(40, true));
                                                                                            c37907Hzx.A04 = C38899Ic5.A03;
                                                                                            A0B.A0O(c37907Hzx);
                                                                                        }
                                                                                    } else {
                                                                                        if (l02B0l10 == null) {
                                                                                            if (drawableA00 == null) {
                                                                                                if (string26 != null) {
                                                                                                    Integer num2 = C0RG.A0N;
                                                                                                    c40209J4x = new C40209J4x();
                                                                                                    c40209J4x.A01 = num2;
                                                                                                    c40209J4x.A03 = string26;
                                                                                                    c40209J4x.A02 = string27;
                                                                                                    Context context13 = A0B.A01;
                                                                                                    C41681s6 c41681s6A0L7 = AbstractC22352AkD.A0L(context13);
                                                                                                    FbUserSession fbUserSessionA0N = AbstractC93754aD.A0N(context13);
                                                                                                    num = c40209J4x.A01;
                                                                                                    iIntValue = num.intValue();
                                                                                                    if (iIntValue == 2) {
                                                                                                        if (iIntValue == 3 || iIntValue == 4) {
                                                                                                            c38379IJcA05 = IVR.A05(c41681s6A0L7);
                                                                                                            c38379IJcA05.A2P(fbUserSessionA0N);
                                                                                                            c38379IJcA05.A00.A02 = 0;
                                                                                                            if (!TextUtils.isEmpty(c40209J4x.A03)) {
                                                                                                                String str10 = c40209J4x.A03;
                                                                                                                IVR ivr = c38379IJcA05.A00;
                                                                                                                ivr.A0D = str10;
                                                                                                                ivr.A03 = 2;
                                                                                                            }
                                                                                                            if (!TextUtils.isEmpty(c40209J4x.A02)) {
                                                                                                                String str11 = c40209J4x.A02;
                                                                                                                IVR ivr2 = c38379IJcA05.A00;
                                                                                                                ivr2.A0C = str11;
                                                                                                                ivr2.A01 = 3;
                                                                                                                ivr2.A00 = 13;
                                                                                                                ivr2.A05 = 4;
                                                                                                            }
                                                                                                            if (num == C0RG.A0Y) {
                                                                                                                Drawable drawable = c40209J4x.A00;
                                                                                                                if (drawable != null) {
                                                                                                                    c38379IJcA05.A00.A06 = drawable;
                                                                                                                } else {
                                                                                                                    c38379IJcA05.A00.A06 = ((AbstractC88894Cm) c38379IJcA05).A02.A00.getDrawable(-1);
                                                                                                                }
                                                                                                                c38379IJcA05.A00.A04 = 3;
                                                                                                            }
                                                                                                        } else if (iIntValue == 5) {
                                                                                                            c38379IJcA05 = IVR.A05(c41681s6A0L7);
                                                                                                            c38379IJcA05.A2P(fbUserSessionA0N);
                                                                                                            String str12 = c40209J4x.A03;
                                                                                                            IVR ivr3 = c38379IJcA05.A00;
                                                                                                            ivr3.A0C = str12;
                                                                                                            ivr3.A00 = 13;
                                                                                                            ivr3.A03 = 0;
                                                                                                            ivr3.A02 = 0;
                                                                                                        } else {
                                                                                                            if (iIntValue != 6) {
                                                                                                                throw AnonymousClass001.A0q("Title type not supported");
                                                                                                            }
                                                                                                            c38379IJcA05 = IVR.A05(c41681s6A0L7);
                                                                                                            c38379IJcA05.A2P(fbUserSessionA0N);
                                                                                                            c38379IJcA05.A00.A02 = 0;
                                                                                                            if (!TextUtils.isEmpty(c40209J4x.A03)) {
                                                                                                                String str13 = c40209J4x.A03;
                                                                                                                IVR ivr4 = c38379IJcA05.A00;
                                                                                                                ivr4.A0D = str13;
                                                                                                                ivr4.A03 = 2;
                                                                                                                ivr4.A05 = 4;
                                                                                                            }
                                                                                                            Drawable drawable2 = c40209J4x.A00;
                                                                                                            if (drawable2 != null) {
                                                                                                                c38379IJcA05.A00.A06 = drawable2;
                                                                                                            } else {
                                                                                                                c38379IJcA05.A00.A06 = ((AbstractC88894Cm) c38379IJcA05).A02.A00.getDrawable(-1);
                                                                                                            }
                                                                                                            c38379IJcA05.A00.A04 = 4;
                                                                                                        }
                                                                                                        c1gbA2N = c38379IJcA05.A2N();
                                                                                                    } else {
                                                                                                        Drawable drawable3 = c40209J4x.A00;
                                                                                                        C49312Fh c49312FhA05 = C49302Fg.A05(c41681s6A0L7, 0);
                                                                                                        if (drawable3 != null) {
                                                                                                            c49312FhA05.A2S(c40209J4x.A00);
                                                                                                        } else {
                                                                                                            c49312FhA05.A2R(-1);
                                                                                                        }
                                                                                                        c49312FhA05.A20(AnonymousClass277.ALL, AbstractC165627oS.A02(context13));
                                                                                                        c1gbA2N = c49312FhA05.A2N();
                                                                                                    }
                                                                                                    C26u c26uA0g = AbstractC36436HSr.A0g(c41681s6A0L7, 0);
                                                                                                    c26uA0g.A2P(c1gbA2N);
                                                                                                    C24750yX.A0G(c41681s6A0L7, 0);
                                                                                                    AbstractC42040JuP.A0B(C37905Hzv.A07, new C37912I0f(c41681s6A0L7), c26uA0g);
                                                                                                    C26T c26t = c26uA0g.A00;
                                                                                                    LithoView lithoView = new LithoView(c41681s6A0L7);
                                                                                                    A0B.A00 = -2.0f;
                                                                                                    AbstractC165627oS.A1J(ComponentTree.A01(c26t, c41681s6A0L7), lithoView, false);
                                                                                                    ECG.A1A(lithoView, -1, (int) A0B.A00);
                                                                                                    if (num != C0RG.A0j) {
                                                                                                        FrameLayout frameLayoutA08 = AbstractC22352AkD.A08(context13);
                                                                                                        frameLayoutA08.addView(lithoView);
                                                                                                        K0A.A02(frameLayoutA08, c40209J4x, A0B, 19);
                                                                                                        A0B.A03 = frameLayoutA08;
                                                                                                    } else {
                                                                                                        A0B.A03 = lithoView;
                                                                                                    }
                                                                                                    A0B.A05 = num;
                                                                                                }
                                                                                            } else if (string26 != null && string27 != null) {
                                                                                                Integer num3 = C0RG.A0Y;
                                                                                                c40209J4x = new C40209J4x();
                                                                                                c40209J4x.A01 = num3;
                                                                                                c40209J4x.A03 = string26;
                                                                                                c40209J4x.A02 = string27;
                                                                                                c40209J4x.A00 = drawableA00;
                                                                                                Context context132 = A0B.A01;
                                                                                                C41681s6 c41681s6A0L72 = AbstractC22352AkD.A0L(context132);
                                                                                                FbUserSession fbUserSessionA0N2 = AbstractC93754aD.A0N(context132);
                                                                                                num = c40209J4x.A01;
                                                                                                iIntValue = num.intValue();
                                                                                                if (iIntValue == 2) {
                                                                                                }
                                                                                                C26u c26uA0g2 = AbstractC36436HSr.A0g(c41681s6A0L72, 0);
                                                                                                c26uA0g2.A2P(c1gbA2N);
                                                                                                C24750yX.A0G(c41681s6A0L72, 0);
                                                                                                AbstractC42040JuP.A0B(C37905Hzv.A07, new C37912I0f(c41681s6A0L72), c26uA0g2);
                                                                                                C26T c26t2 = c26uA0g2.A00;
                                                                                                LithoView lithoView2 = new LithoView(c41681s6A0L72);
                                                                                                A0B.A00 = -2.0f;
                                                                                                AbstractC165627oS.A1J(ComponentTree.A01(c26t2, c41681s6A0L72), lithoView2, false);
                                                                                                ECG.A1A(lithoView2, -1, (int) A0B.A00);
                                                                                                if (num != C0RG.A0j) {
                                                                                                }
                                                                                                A0B.A05 = num;
                                                                                            }
                                                                                        }
                                                                                        List listAeZ72 = c38899Ic5.A01.AeZ(49);
                                                                                        C24750yX.A0C(listAeZ72);
                                                                                        it = listAeZ72.iterator();
                                                                                        while (it.hasNext()) {
                                                                                        }
                                                                                    }
                                                                                }
                                                                            }
                                                                        }
                                                                    }
                                                                }
                                                            }
                                                        }
                                                        abstractC41993JtOA04 = C36597Ha8.A05(l02, c118825ig, 38);
                                                        if (abstractC41993JtOA04 == null) {
                                                            return;
                                                        }
                                                        abstractC41993JtOA04.A06();
                                                        return;
                                                    }
                                                    C38878Ibk c38878Ibk = (C38878Ibk) this;
                                                    L02 l0235 = c38878Ibk.A01;
                                                    L02 l02B0l11 = l0235.B0l(40);
                                                    if (l02B0l11 == null) {
                                                        return;
                                                    }
                                                    boolean z10 = l0235.getBoolean(58, false);
                                                    C36600HaB.A01(c118825ig);
                                                    C41575Jjr c41575Jjr = new C41575Jjr(c118825ig);
                                                    C36597Ha8 c36597Ha8 = AbstractC42032JuC.A01(c118825ig).A00;
                                                    Context context14 = c118825ig.A00;
                                                    C37247Hlo c37247HloA04 = c36597Ha8.A00.A04(context14, new JO5(!z10), c41575Jjr, l02B0l11, c118825ig);
                                                    C0CO.A02(c37247HloA04);
                                                    C24750yX.A0F(c37247HloA04);
                                                    int i19 = DialogC37890Hzg.A08;
                                                    C24750yX.A0C(context14);
                                                    L02 l0236 = c38878Ibk.A01;
                                                    dialogC37892Hzi = new DialogC37890Hzg(context14, (C113595Um) C273418w.A0D(c38878Ibk.A00), l0236, c118825ig, L02.A03(l0236));
                                                    dialogC37892Hzi.setContentView(c37247HloA04, AbstractC36438HSt.A0T());
                                                }
                                            }
                                        }
                                        dialogC37892Hzi.show();
                                        return;
                                    }
                                    C38901Ic7 c38901Ic7 = (C38901Ic7) this;
                                    L02 l0237 = c38901Ic7.A03;
                                    String strA0810 = L02.A08(l0237, "", 35);
                                    String strA0811 = L02.A08(l0237, strA0810, 41);
                                    float fAp7 = l0237.Ap7(38, 0.0f);
                                    float fAp72 = l0237.Ap7(40, 0.0f);
                                    boolean z11 = l0237.getBoolean(43, false);
                                    FbUserSession fbUserSessionA0G2 = AbstractC165637oT.A0G(c118825ig.A00);
                                    if (z11) {
                                        C38901Ic7.A00(fbUserSessionA0G2, c38901Ic7, strA0810, fAp7, fAp72);
                                        return;
                                    }
                                    context = c38901Ic7.A00;
                                    A0B = new C37903Hzt(context);
                                    MenuItemC42184Jz3 menuItemC42184Jz3Add = A0B.add(2132025133);
                                    menuItemC42184Jz3Add.A02(C01892.msgr_ic_directions);
                                    menuItemC42184Jz3Add.A04 = new MenuItemOnMenuItemClickListenerC42181Jz0(fbUserSessionA0G2, c38901Ic7, strA0810, strA0811, fAp7, fAp72);
                                    MenuItemC42184Jz3 menuItemC42184Jz3Add2 = A0B.add(2132025132);
                                    menuItemC42184Jz3Add2.A02(C01903.fb_ic_link_24);
                                    menuItemC42184Jz3Add2.A04 = new MenuItemOnMenuItemClickListenerC42177Jyw(c38901Ic7, strA0810);
                                    dialogC37892Hzi = new DialogC37892Hzi(context, A0B);
                                    dialogC37892Hzi.show();
                                    return;
                                }
                                C38864IbW c38864IbW = (C38864IbW) this;
                                boolean zA1S2 = AnonymousClass001.A1S(AbstractC42032JuC.A01(c118825ig).A00(AFJ.class));
                                Handler handler2 = C42033JuD.A00;
                                C0CO.A06(zA1S2, "Must be in xma context.");
                                AFJ afj3 = (AFJ) AbstractC42032JuC.A01(c118825ig).A00(AFJ.class);
                                if (afj3 == null || (interfaceC187018r0 = afj3.A03) == null) {
                                    return;
                                }
                                L02 l0238 = c38864IbW.A00;
                                Object objBLy4 = l0238.BLy(35);
                                if (objBLy4 instanceof L0Q) {
                                    objBLy4 = ((HT4) ((L0Q) objBLy4)).A0L(361275013, C121885oW.class, 423528630);
                                } else if (objBLy4 instanceof BaseModelWithTree) {
                                    objBLy4 = AbstractC41082Jbr.A00((Tree) objBLy4, C121885oW.class, 423528630);
                                } else {
                                    if (!(objBLy4 instanceof C121885oW)) {
                                        c121885oW = null;
                                    }
                                    CallToAction callToActionA00 = AbstractC121895oX.A00(c121885oW);
                                    AFJ afj4 = (AFJ) AbstractC42032JuC.A01(c118825ig).A00(AFJ.class);
                                    C30851Pw c30851Pw = afj4 == null ? afj4.A00 : null;
                                    l0238.getBoolean(41, true);
                                    C6ZP c6zp = C6ZO.A09;
                                    strA07 = L02.A07(l0238);
                                    if (strA07 != null) {
                                        throw AnonymousClass001.A0O();
                                    }
                                    String strA068 = L02.A06(l0238);
                                    C24750yX.A0F(c30851Pw);
                                    bundleA01 = c6zp.A01(callToActionA00, strA07, strA068, c30851Pw.A03());
                                    str4 = "xma_action_cta_clicked";
                                    r2 = 0;
                                    r6 = interfaceC187018r0;
                                }
                                c121885oW = (C121885oW) objBLy4;
                                CallToAction callToActionA002 = AbstractC121895oX.A00(c121885oW);
                                AFJ afj42 = (AFJ) AbstractC42032JuC.A01(c118825ig).A00(AFJ.class);
                                if (afj42 == null) {
                                }
                                l0238.getBoolean(41, true);
                                C6ZP c6zp2 = C6ZO.A09;
                                strA07 = L02.A07(l0238);
                                if (strA07 != null) {
                                }
                            }
                            r6.Ch1(r2, new C209359xQ(bundleA01, r2, str4));
                            return;
                        }
                        C38904IcA c38904IcA = (C38904IcA) this;
                        try {
                            NTStateJSVM nTStateJSVM = c38904IcA.A01;
                            Context context15 = c118825ig.A00;
                            JSContext jSContextA00 = NTStateJSVM.A00(context15, nTStateJSVM);
                            FbUserSession fbUserSessionA004 = AbstractC36939Hfp.A00(c118825ig);
                            L00 l00A06 = AbstractC42032JuC.A06(c118825ig);
                            L02 l0239 = c38904IcA.A02;
                            int iHashCode = l0239.hashCode();
                            l00A06.ASO(102, iHashCode);
                            String string28 = l0239.getString(45);
                            List listAeZ8 = l0239.AeZ(46);
                            String strA047 = L02.A04(l0239);
                            String string29 = l0239.getString(43);
                            String string30 = l0239.getString(42);
                            boolean z12 = l0239.getBoolean(41, false);
                            l00A06.ASI(102, iHashCode, "callsite", AbstractC42032JuC.A09(c118825ig));
                            l00A06.ASI(102, iHashCode, "js_module", string30);
                            ImmutableList immutableListA01 = C38904IcA.A01(l0239, 38);
                            ImmutableList immutableListA012 = C38904IcA.A01(l0239, 40);
                            ImmutableList immutableListA013 = C38904IcA.A01(l0239, 36);
                            if (immutableListA013 != null) {
                                z = immutableListA013.size() > 0;
                            }
                            Handler handler3 = C42033JuD.A00;
                            C0CO.A06(z, "Expected at least one JS module.");
                            Map mapA042 = C42033JuD.A04(string28);
                            Map mapA043 = C42033JuD.A04(strA047);
                            Map mapA044 = C42033JuD.A04(string29);
                            HashSet hashSetA0x = AnonymousClass001.A0x();
                            HashMap mapA0w2 = AnonymousClass001.A0w();
                            Iterator itA12 = AnonymousClass001.A12(mapA042);
                            while (itA12.hasNext()) {
                                Map.Entry entryA13 = AnonymousClass001.A13(itA12);
                                Object key = entryA13.getKey();
                                String str14 = (String) entryA13.getValue();
                                InterfaceC44590KzA interfaceC44590KzAA01 = AbstractC42032JuC.A04(c118825ig).A01(c118825ig, str14);
                                if (interfaceC44590KzAA01 == null) {
                                    return;
                                }
                                if (interfaceC44590KzAA01 instanceof C42617KEm) {
                                    hashSetA0x.add(str14);
                                }
                                mapA0w2.put(key, interfaceC44590KzAA01.Asd(AbstractC42032JuC.A01(c118825ig)));
                            }
                            HashMap mapA0w3 = AnonymousClass001.A0w();
                            Iterator it9 = listAeZ8.iterator();
                            while (it9.hasNext()) {
                                L02 l02A143 = AbstractC36435HSq.A14(it9);
                                mapA0w3.put(L02.A04(l02A143), L02.A02(l02A143));
                            }
                            l00A06.ASN(102, iHashCode, "prep_state");
                            HashMap mapA0w4 = AnonymousClass001.A0w();
                            Iterator itA122 = AnonymousClass001.A12(mapA043);
                            while (itA122.hasNext()) {
                                Map.Entry entryA132 = AnonymousClass001.A13(itA122);
                                Object key2 = entryA132.getKey();
                                String strA0i = AnonymousClass001.A0i(entryA132);
                                HashMap mapA0w5 = AnonymousClass001.A0w();
                                if (!AbstractC40449JEs.A00(c118825ig, strA0i, "NTStateEvalJsAction.runEvalJs", mapA0w5)) {
                                    AbstractC41934Js0.A01(c118825ig, AnonymousClass001.A0P(AbstractC10760Rg.A0k("Error while invoking JS: Cannot find form with id ", strA0i, ". See https://fburl.com/nt_state_debug for tips to resolve this bug.")));
                                }
                                mapA0w4.put(key2, mapA0w5);
                            }
                            l00A06.ASN(102, iHashCode, "prep_forms");
                            try {
                                JSExecutionScope jSExecutionScope = jSContextA00.mGlobalScope;
                                jSExecutionScope.enter();
                                try {
                                    LocalJSRef localJSRefA00 = C38904IcA.A00(jSExecutionScope, mapA0w2);
                                    LocalJSRef localJSRefA002 = string29 != null ? C38904IcA.A00(jSExecutionScope, mapA044) : new LocalJSRef(-4222124650659839L);
                                    LocalJSRef localJSRefA003 = C38904IcA.A00(jSExecutionScope, mapA0w4);
                                    C41855Jqa c41855Jqa = c38904IcA.A00;
                                    if (!c41855Jqa.A01) {
                                        JSExecutionScope jSExecutionScope2 = jSContextA00.mGlobalScope;
                                        LocalJSRef localJSRefA004 = C41855Jqa.A00(jSContextA00, jSExecutionScope2, "NativeTemplatesStateUtil");
                                        long j5 = localJSRefA004.mEncoded;
                                        if (j5 == -4222124650659840L || j5 == -4222124650659839L) {
                                            localJSRefA004 = new LocalJSRef(LocalJSRef.createJavaScriptObject(jSExecutionScope2.jsContext.mNativeCtx));
                                        }
                                        localJSRefA004.setPropertyByName(jSExecutionScope2, LocalJSRef.makeJavaScriptString(jSExecutionScope2, "enqueueAction"), LocalJSRef.wrapJavaObject(jSExecutionScope2, c41855Jqa.A03));
                                        jSContextA00.getGlobalObject(jSExecutionScope2).setPropertyByName(jSExecutionScope2, LocalJSRef.makeJavaScriptString(jSExecutionScope2, "NativeTemplatesStateUtil"), localJSRefA004);
                                        JSExecutionScope jSExecutionScope3 = jSContextA00.mGlobalScope;
                                        LocalJSRef localJSRefA005 = C41855Jqa.A00(jSContextA00, jSExecutionScope3, "console");
                                        if (localJSRefA005.mEncoded == -4222124650659840L) {
                                            localJSRefA005 = new LocalJSRef(LocalJSRef.createJavaScriptObject(jSExecutionScope3.jsContext.mNativeCtx));
                                            jSContextA00.getGlobalObject(jSExecutionScope3).setPropertyByName(jSExecutionScope3, LocalJSRef.makeJavaScriptString(jSExecutionScope3, "console"), localJSRefA005);
                                        }
                                        localJSRefA005.setPropertyByName(jSExecutionScope3, LocalJSRef.makeJavaScriptString(jSExecutionScope3, "log"), LocalJSRef.wrapJavaObject(jSExecutionScope3, new K9Z(context15, fbUserSessionA004, c41855Jqa)));
                                        c41855Jqa.A01 = true;
                                    }
                                    c41855Jqa.A00 = ((FbUserSessionImpl) fbUserSessionA004).A00;
                                    c41855Jqa.A02 = z12;
                                    C38904IcA.A02(jSContextA00, immutableListA01);
                                    l00A06.ASN(102, iHashCode, "js_setup");
                                    C38904IcA.A02(jSContextA00, immutableListA013);
                                    l00A06.ASN(102, iHashCode, "load_modules");
                                    JSValue jSValueEscape = C41855Jqa.A00(jSContextA00, jSExecutionScope, "require").call(jSExecutionScope, LocalJSRef.makeJavaScriptString(jSExecutionScope, string30)).call(jSExecutionScope, localJSRefA00, localJSRefA003, localJSRefA002).escape(jSExecutionScope);
                                    if (jSValueEscape != null) {
                                        JSExecutionScope jSExecutionScope4 = jSValueEscape.mScope;
                                        jSExecutionScope4.enter();
                                        try {
                                            jSONNative = jSValueEscape.toJSONNative(2);
                                            jSExecutionScope4.close();
                                        } finally {
                                        }
                                    } else {
                                        jSONNative = null;
                                    }
                                    l00A06.ASN(102, iHashCode, "run_function");
                                    C38904IcA.A02(jSContextA00, immutableListA012);
                                    l00A06.ASN(102, iHashCode, "js_teardown");
                                    jSExecutionScope.close();
                                    if (jSONNative != null) {
                                        Map mapA045 = C42033JuD.A04(jSONNative);
                                        HashMap map = new HashMap(mapA045.size());
                                        HashMap mapA0w6 = AnonymousClass001.A0w();
                                        Iterator itA123 = AnonymousClass001.A12(mapA045);
                                        while (itA123.hasNext()) {
                                            Map.Entry entryA133 = AnonymousClass001.A13(itA123);
                                            Object obj2 = mapA042.get(entryA133.getKey());
                                            boolean zContains = hashSetA0x.contains(obj2);
                                            Object value = entryA133.getValue();
                                            if (zContains) {
                                                mapA0w6.put(obj2, value);
                                            } else {
                                                map.put(obj2, value);
                                            }
                                        }
                                        AbstractC36435HSq.A0x(c118825ig).A06(c118825ig, new RunnableC43147KZr(c38904IcA, c118825ig, l00A06, mapA0w3, mapA0w6, map, iHashCode));
                                    }
                                    l00A06.ASM(102, iHashCode);
                                    return;
                                } catch (Throwable th5) {
                                    try {
                                        jSExecutionScope.close();
                                    } catch (Throwable th6) {
                                        Throwable.class.getDeclaredMethod("addSuppressed", Throwable.class).invoke(th5, th6);
                                    }
                                    throw th5;
                                }
                            } catch (JSException e6) {
                                C0NH c0nhA0O = C18P.A0O();
                                if (z12) {
                                    try {
                                        C41855Jqa.A01(fbUserSessionA004, c38904IcA.A00, "exception", e6.getMessage());
                                    } catch (Exception e7) {
                                        AbstractC41934Js0.A00(c118825ig, e7);
                                    }
                                }
                                c0nhA0O.Cqp(e6);
                                l00A06.ASL(102, iHashCode);
                                return;
                            }
                        } catch (Exception e8) {
                            e = C18N.A0r("Error initializing JS VM", e8);
                        }
                        AbstractC41934Js0.A00(c118825ig, e);
                        return;
                    }
                    c42024Ju1 = ((C38869Ibb) this).A00;
                }
                L0J l0j = c42024Ju1.A01;
                if (l0j != null) {
                    l0j.Bt5();
                }
            }
            abstractC36708HbwA0x.A06(c118825ig, ksp);
            return;
        }
        C38881Ibn c38881Ibn = (C38881Ibn) this;
        ((C40691qE) C273418w.A0D(c38881Ibn.A00)).A00();
        C42024Ju1 c42024Ju12 = (C42024Ju1) C273418w.A0D(c38881Ibn.A01);
        L0J l0j2 = c42024Ju12.A01;
        Object obj3 = c42024Ju12.A06;
        if (l0j2 != null) {
            l0j2.BxF(obj3);
        }
        c42024Ju1 = (C42024Ju1) C273418w.A0D(c38881Ibn.A01);
        c42024Ju1.A06();
    }
}
