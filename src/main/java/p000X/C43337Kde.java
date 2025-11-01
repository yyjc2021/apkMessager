package p000X;

import android.content.ContentResolver;
import android.content.Context;
import android.database.ContentObserver;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.Typeface;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.net.Uri;
import android.provider.Settings;
import android.widget.FrameLayout;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleCoroutineScope;
import androidx.lifecycle.LifecycleOwner;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.fbavatar.cdsavatareditor.richavatarretextureview.impl.AvatarRetextureSparkPreviewController;
import com.facebook.messaging.encryptedbackups.onetimecode.restoreflow.fragment.EbOneTimeCodeVerifiedDevicesBottomSheet;
import com.facebook.messaging.encryptedbackups.onetimecode.restoreflow.model.BottomSheetState;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.msys.thread.writewithai.service.WriteWithAiService;
import com.facebook.stash.core.Stash;
import com.facebookpay.offsite.models.message.OffsiteInitAvailabilityRequestKt;
import com.meta.metaai.imagine.memu.impl.data.MEmuDataRepository;
import com.meta.metaai.task.core.data.TaskRepository;
import com.meta.metaai.task.core.viewmodel.TaskViewModel;
import dalvik.annotation.optimization.NeverInline;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import org.json.JSONObject;
import redex.C$StoreFenceHelper;

/* renamed from: X.Kde */
/* loaded from: classes8.dex */
public final class C43337Kde extends C0NU implements Function2 {

    /* renamed from: $t */
    public final int f2527$t;
    public int A00;
    public Object A01;
    public Object A02;
    public Object A03;
    public Object A04;
    public Object A05;
    public Object A06;
    public final Object A07;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C43337Kde(C39563Ir4 c39563Ir4, List list, InterfaceC09350Kg interfaceC09350Kg) {
        super(2, interfaceC09350Kg);
        this.f2527$t = 8;
        this.A07 = list;
        this.A06 = c39563Ir4;
    }

    public static void A00(Object obj, Object obj2, Object obj3, C43337Kde c43337Kde, int i) {
        c43337Kde.A03 = obj;
        c43337Kde.A04 = obj2;
        c43337Kde.A05 = obj3;
        c43337Kde.A00 = i;
    }

    @Override // p000X.AbstractC09620Lt
    public final InterfaceC09350Kg create(Object obj, InterfaceC09350Kg interfaceC09350Kg) {
        Object obj2;
        Object obj3;
        Object obj4;
        int i;
        C43337Kde c43337Kde;
        Object obj5;
        Object obj6;
        Object obj7;
        Object obj8;
        Object obj9;
        Object obj10;
        Object obj11;
        int i2;
        Object obj12;
        Object obj13;
        Object obj14;
        int i3;
        switch (this.f2527$t) {
            case 0:
                obj2 = this.A01;
                obj3 = this.A06;
                obj4 = this.A07;
                i = 0;
                C43337Kde c43337Kde2 = new C43337Kde(obj2, obj3, obj4, interfaceC09350Kg, i);
                c43337Kde2.A02 = obj;
                return c43337Kde2;
            case 1:
                c43337Kde = new C43337Kde((ContentResolver) this.A04, (Context) this.A01, (Uri) this.A07, (C37037HhW) this.A03, interfaceC09350Kg, (InterfaceC43091uq) this.A02);
                c43337Kde.A05 = obj;
                return c43337Kde;
            case 2:
                Object obj15 = this.A01;
                Object obj16 = this.A06;
                Object obj17 = this.A07;
                Object obj18 = this.A04;
                return new C43337Kde(obj16, this.A03, obj17, this.A02, obj15, obj18, interfaceC09350Kg, 2);
            case 3:
                c43337Kde = new C43337Kde(this.A06, this.A03, this.A07, this.A02, this.A01, this.A04, interfaceC09350Kg, 3);
                c43337Kde.A05 = obj;
                return c43337Kde;
            case 4:
                obj5 = this.A06;
                obj6 = this.A07;
                obj7 = this.A03;
                obj8 = this.A05;
                obj9 = this.A02;
                obj10 = this.A04;
                obj11 = this.A01;
                i2 = 4;
                return new C43337Kde(obj5, obj6, obj7, obj8, obj9, obj10, obj11, interfaceC09350Kg, i2);
            case 5:
                C40962JZr c40962JZr = (C40962JZr) this.A07;
                return new C43337Kde((Context) this.A01, (Drawable) this.A04, (FbUserSession) this.A02, (C273418w) this.A03, (ThreadKey) this.A05, c40962JZr, interfaceC09350Kg);
            case 6:
                obj5 = this.A06;
                obj6 = this.A07;
                obj10 = this.A04;
                obj9 = this.A02;
                obj8 = this.A05;
                obj11 = this.A01;
                obj7 = this.A03;
                i2 = 6;
                return new C43337Kde(obj5, obj6, obj7, obj8, obj9, obj10, obj11, interfaceC09350Kg, i2);
            case 7:
                obj2 = this.A01;
                obj3 = this.A06;
                obj4 = this.A07;
                i = 7;
                C43337Kde c43337Kde22 = new C43337Kde(obj2, obj3, obj4, interfaceC09350Kg, i);
                c43337Kde22.A02 = obj;
                return c43337Kde22;
            case 8:
                return new C43337Kde((C39563Ir4) this.A06, (List) this.A07, interfaceC09350Kg);
            case 9:
                obj12 = this.A06;
                obj13 = this.A01;
                obj14 = this.A07;
                i3 = 9;
                return new C43337Kde(obj13, obj12, obj14, interfaceC09350Kg, i3);
            default:
                obj12 = this.A06;
                obj13 = this.A01;
                obj14 = this.A07;
                i3 = 10;
                return new C43337Kde(obj13, obj12, obj14, interfaceC09350Kg, i3);
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((C43337Kde) AbstractC22353AkE.A13(obj2, obj, this)).invokeSuspend(C0Es.A00);
    }

    /* JADX WARN: Code restructure failed: missing block: B:697:0x0452, code lost:
    
        if (r2 == r1) goto L698;
     */
    /* JADX WARN: Code restructure failed: missing block: B:730:0x061c, code lost:
    
        if (p000X.AbstractC42681u7.A00(r21, r2, r4) != r3) goto L824;
     */
    /* JADX WARN: Code restructure failed: missing block: B:968:0x03d2, code lost:
    
        p000X.C41916Jrg.A02(p000X.EnumC40075Izp.A0M, r4.A04);
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Not initialized variable reg: 10, insn: 0x0a5d: INVOKE (r10 I:X.48M), (r5 I:java.lang.Object) INTERFACE call: X.48M.DGa(java.lang.Object):void A[MD:(java.lang.Object):void (m)], block:B:913:0x0a5d */
    /* JADX WARN: Not initialized variable reg: 10, insn: 0x0b23: INVOKE (r10 I:X.48M), (r6 I:java.lang.Object) INTERFACE call: X.48M.DGa(java.lang.Object):void A[MD:(java.lang.Object):void (m)], block:B:950:0x0b23 */
    /* JADX WARN: Removed duplicated region for block: B:548:0x00da  */
    /* JADX WARN: Removed duplicated region for block: B:556:0x00f0  */
    /* JADX WARN: Removed duplicated region for block: B:573:0x011e  */
    /* JADX WARN: Removed duplicated region for block: B:611:0x023d  */
    /* JADX WARN: Removed duplicated region for block: B:622:0x0274  */
    /* JADX WARN: Removed duplicated region for block: B:628:0x02a1  */
    /* JADX WARN: Removed duplicated region for block: B:630:0x02a7  */
    /* JADX WARN: Removed duplicated region for block: B:631:0x02aa  */
    /* JADX WARN: Removed duplicated region for block: B:684:0x03cb  */
    /* JADX WARN: Removed duplicated region for block: B:688:0x03e5  */
    /* JADX WARN: Removed duplicated region for block: B:694:0x0403  */
    /* JADX WARN: Removed duplicated region for block: B:704:0x0489 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:713:0x04a9  */
    /* JADX WARN: Removed duplicated region for block: B:716:0x04b3  */
    /* JADX WARN: Removed duplicated region for block: B:726:0x05e7  */
    /* JADX WARN: Removed duplicated region for block: B:735:0x0628  */
    /* JADX WARN: Removed duplicated region for block: B:746:0x0661  */
    /* JADX WARN: Removed duplicated region for block: B:749:0x067a  */
    /* JADX WARN: Removed duplicated region for block: B:796:0x07ca  */
    /* JADX WARN: Removed duplicated region for block: B:798:0x07cd  */
    /* JADX WARN: Removed duplicated region for block: B:808:0x081a  */
    /* JADX WARN: Removed duplicated region for block: B:868:0x0956 A[Catch: all -> 0x098f, TryCatch #8 {all -> 0x098f, blocks: (B:856:0x090f, B:862:0x0940, B:866:0x0950, B:868:0x0956, B:865:0x094d, B:861:0x0938), top: B:966:0x0901 }] */
    /* JADX WARN: Removed duplicated region for block: B:873:0x0981  */
    /* JADX WARN: Removed duplicated region for block: B:991:? A[LOOP:8: B:801:0x07ed->B:991:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r3v29, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v30, types: [java.util.Collection] */
    /* JADX WARN: Type inference failed for: r3v31 */
    /* JADX WARN: Type inference failed for: r3v32 */
    /* JADX WARN: Type inference failed for: r3v68 */
    /* JADX WARN: Type inference failed for: r3v69 */
    /* JADX WARN: Type inference failed for: r3v70 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:692:0x0400 -> B:682:0x03c7). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:869:0x097c -> B:862:0x0940). Please report as a decompilation issue!!! */
    @Override // p000X.AbstractC09620Lt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) throws Throwable {
        C48M c48mDGa;
        AtomicReference atomicReference;
        C40178J3s c40178J3s;
        C40753JQy c40753JQy;
        C48M c48m;
        Function1 function1;
        Object obj2;
        Object obj3;
        C48M c48mDGa2;
        AtomicReference atomicReference2;
        C40144J2i c40144J2i;
        JPN jpn;
        C48M c48m2;
        Function1 function12;
        Object obj4;
        Object obj5;
        InterfaceC17470kT interfaceC17470kT;
        C43161ux c43161uxBcq;
        C40945JZa c40945JZaA00;
        TaskViewModel taskViewModel;
        C08Q c08q;
        Function0 function0;
        List listA07;
        C40982JaC c40982JaC;
        boolean z;
        C0WC c0wc;
        Object value;
        KPL kpl;
        BTP btp;
        Drawable drawable;
        Bitmap bitmap;
        Bitmap bitmapCreateScaledBitmap;
        Bitmap bitmap2;
        C0AY c0ay;
        C0AY c0ay2;
        C39563Ir4 c39563Ir4;
        Iterator it;
        ?? r3;
        Object objA00;
        Map mapA0E;
        Map mapA0E2;
        C38286IEv c38286IEv;
        boolean z2;
        Integer num;
        R34 r34;
        Map mapA0E3;
        C40945JZa c40945JZaA002;
        TaskViewModel taskViewModel2;
        Function1 function13;
        Object objInvoke = obj;
        switch (this.f2527$t) {
            case 0:
                C0AY c0ay3 = C0AY.A02;
                int i = this.A00;
                try {
                    try {
                        if (i == 0) {
                            C0AX.A01(objInvoke);
                            C4D0 c4d0 = (C4D0) this.A02;
                            EnumC39728Itx enumC39728Itx = (EnumC39728Itx) this.A01;
                            C0LZ c0lz = c4d0.getCoroutineContext().get(InterfaceC880948m.A00);
                            C24750yX.A0F(c0lz);
                            C40144J2i c40144J2i2 = new C40144J2i();
                            c40144J2i2.A00 = enumC39728Itx;
                            c40144J2i2.A01 = (InterfaceC880948m) c0lz;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            JPN jpn2 = (JPN) this.A06;
                            do {
                                atomicReference2 = jpn2.A00;
                                c40144J2i = (C40144J2i) atomicReference2.get();
                                if (c40144J2i != null && c40144J2i2.A00.compareTo(c40144J2i.A00) < 0) {
                                    throw new CancellationException("Current mutation had a higher priority");
                                }
                            } while (!C1GT.A00(atomicReference2, c40144J2i, c40144J2i2));
                            if (c40144J2i != null) {
                                c40144J2i.A01.ADv(new C37393HpW());
                            }
                            jpn = (JPN) this.A06;
                            c48m2 = jpn.A01;
                            function12 = (Function1) this.A07;
                            this.A02 = c40144J2i2;
                            A00(c48m2, function12, jpn, this, 1);
                            obj4 = c40144J2i2;
                            if (c48m2.Bej(this) == c0ay3) {
                                return c0ay3;
                            }
                        } else {
                            if (i != 1) {
                                if (i != 2) {
                                    throw AnonymousClass001.A0N();
                                }
                                jpn = (JPN) this.A04;
                                c48m2 = (C48M) this.A03;
                                obj4 = this.A02;
                                try {
                                    C0AX.A01(objInvoke);
                                    obj5 = obj4;
                                    C1GT.A00(jpn.A00, obj5, null);
                                    c48m2.DGa(null);
                                    return objInvoke;
                                } catch (Throwable th) {
                                    th = th;
                                    C1GT.A00(jpn.A00, obj4, null);
                                    throw th;
                                }
                            }
                            jpn = (JPN) this.A05;
                            function12 = (Function1) this.A04;
                            c48m2 = (C48M) this.A03;
                            Object obj6 = this.A02;
                            C0AX.A01(objInvoke);
                            obj4 = obj6;
                        }
                        this.A02 = obj4;
                        A00(c48m2, jpn, null, this, 2);
                        objInvoke = function12.invoke(this);
                        obj5 = obj4;
                        if (objInvoke == c0ay3) {
                            return c0ay3;
                        }
                        C1GT.A00(jpn.A00, obj5, null);
                        c48m2.DGa(null);
                        return objInvoke;
                    } catch (Throwable th2) {
                        th = th2;
                        C1GT.A00(jpn.A00, obj4, null);
                        throw th;
                    }
                } catch (Throwable th3) {
                    c48mDGa2.DGa(null);
                    throw th3;
                }
            case 1:
                C0AY c0ay4 = C0AY.A02;
                int i2 = this.A00;
                try {
                    if (i2 == 0) {
                        C0AX.A01(objInvoke);
                        interfaceC17470kT = (InterfaceC17470kT) this.A05;
                        ((ContentResolver) this.A04).registerContentObserver((Uri) this.A07, false, (ContentObserver) this.A03);
                        c43161uxBcq = ((InterfaceC43091uq) this.A02).Bcq();
                    } else if (i2 == 1) {
                        c43161uxBcq = (C43161ux) this.A06;
                        interfaceC17470kT = (InterfaceC17470kT) this.A05;
                        C0AX.A01(objInvoke);
                        if (AnonymousClass001.A1U(objInvoke)) {
                            ((ContentResolver) this.A04).unregisterContentObserver((ContentObserver) this.A03);
                            return C0Es.A00;
                        }
                        c43161uxBcq.A00();
                        Float f = new Float(Settings.Global.getFloat(((Context) this.A01).getContentResolver(), AbstractC93724aA.A00(29), 1.0f));
                        this.A05 = interfaceC17470kT;
                        this.A06 = c43161uxBcq;
                        this.A00 = 2;
                        if (interfaceC17470kT.emit(f, this) == c0ay4) {
                            return c0ay4;
                        }
                    } else {
                        if (i2 != 2) {
                            throw AnonymousClass001.A0N();
                        }
                        c43161uxBcq = (C43161ux) this.A06;
                        interfaceC17470kT = (InterfaceC17470kT) this.A05;
                        C0AX.A01(objInvoke);
                    }
                    this.A05 = interfaceC17470kT;
                    this.A06 = c43161uxBcq;
                    this.A00 = 1;
                    objInvoke = c43161uxBcq.A01(this);
                    if (objInvoke == c0ay4) {
                        return c0ay4;
                    }
                    if (AnonymousClass001.A1U(objInvoke)) {
                    }
                } catch (Throwable th4) {
                    ((ContentResolver) this.A04).unregisterContentObserver((ContentObserver) this.A03);
                    throw th4;
                }
            case 2:
                C0AY c0ay5 = C0AY.A02;
                int i3 = this.A00;
                if (i3 == 0) {
                    C0AX.A01(objInvoke);
                    boolean z3 = ((HTZ) this.A01).getBoolean(38, false);
                    String strA11 = AbstractC22357AkI.A11((HTZ) this.A01, "", 44);
                    HTZ htz = (HTZ) this.A01;
                    C118825ig c118825ig = (C118825ig) this.A07;
                    InterfaceC44543KyP interfaceC44543KyPAnO = htz.AnO(43);
                    C44871L9k c44871L9k = C44871L9k.A01;
                    Object objA01 = AbstractC36766Hcw.A01(htz, c118825ig, c44871L9k, interfaceC44543KyPAnO);
                    if (!(objA01 instanceof Map) || (mapA0E = (Map) objA01) == null) {
                        mapA0E = C05A.A0E();
                    }
                    String strA112 = AbstractC22357AkI.A11((HTZ) this.A01, "", 42);
                    String strA113 = AbstractC22357AkI.A11((HTZ) this.A01, "", 41);
                    String strA114 = AbstractC22357AkI.A11((HTZ) this.A01, "", 36);
                    String strA115 = AbstractC22357AkI.A11((HTZ) this.A01, "LIGHT", 45);
                    HTZ htz2 = (HTZ) this.A01;
                    Object objA012 = AbstractC36766Hcw.A01(htz2, c118825ig, c44871L9k, htz2.AnO(46));
                    if (!(objA012 instanceof Map) || (mapA0E2 = (Map) objA012) == null) {
                        mapA0E2 = C05A.A0E();
                    }
                    c38286IEv = new C38286IEv();
                    c38286IEv.A07 = z3;
                    c38286IEv.A03 = strA11;
                    c38286IEv.A06 = mapA0E;
                    c38286IEv.A02 = strA112;
                    c38286IEv.A01 = strA113;
                    c38286IEv.A00 = strA114;
                    c38286IEv.A04 = strA115;
                    c38286IEv.A05 = mapA0E2;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    AvatarRetextureSparkPreviewController avatarRetextureSparkPreviewController = (AvatarRetextureSparkPreviewController) this.A04;
                    if (avatarRetextureSparkPreviewController != null) {
                        FrameLayout frameLayout = (FrameLayout) this.A02;
                        HTZ htz3 = (HTZ) this.A01;
                        LifecycleCoroutineScope lifecycleCoroutineScope = (LifecycleCoroutineScope) this.A03;
                        LifecycleOwner lifecycleOwner = ((CHS) this.A06).A00;
                        this.A05 = c38286IEv;
                        this.A00 = 1;
                        if (avatarRetextureSparkPreviewController.A02(frameLayout, lifecycleOwner, c38286IEv, c118825ig, htz3, this, lifecycleCoroutineScope) == c0ay5) {
                            return c0ay5;
                        }
                    }
                } else {
                    if (i3 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    c38286IEv = (C38286IEv) this.A05;
                    C0AX.A01(objInvoke);
                }
                AvatarRetextureSparkPreviewController avatarRetextureSparkPreviewController2 = (AvatarRetextureSparkPreviewController) this.A04;
                if (avatarRetextureSparkPreviewController2 != null) {
                    C24750yX.A0G(c38286IEv, 0);
                    if (avatarRetextureSparkPreviewController2.A00 != null) {
                        C38286IEv c38286IEv2 = avatarRetextureSparkPreviewController2.A01;
                        String str = c38286IEv.A03;
                        if (!C24750yX.areEqual(str, c38286IEv2 != null ? c38286IEv2.A03 : null)) {
                            boolean z4 = str.length() > 0;
                            C38286IEv c38286IEv3 = avatarRetextureSparkPreviewController2.A01;
                            Map map = c38286IEv.A06;
                            if (!C24750yX.areEqual(map, c38286IEv3 != null ? c38286IEv3.A06 : null)) {
                                boolean z5 = map.isEmpty() ? false : true;
                                if (z4) {
                                    String str2 = c38286IEv.A03;
                                    String str3 = "START";
                                    if (str2.equals("START")) {
                                        num = C0RG.A00;
                                    } else if (str2.equals("COMPLETE")) {
                                        num = C0RG.A01;
                                    } else if (str2.equals("SAVE")) {
                                        num = C0RG.A0C;
                                    } else if (str2.equals("ERROR")) {
                                        num = C0RG.A0N;
                                    } else {
                                        if (!str2.equals(OffsiteInitAvailabilityRequestKt.DEFAULT_PARTNER_ID)) {
                                            throw AnonymousClass001.A0L(str2);
                                        }
                                        num = C0RG.A0Y;
                                    }
                                    if (num != C0RG.A00 && num != C0RG.A0N) {
                                        if (num == C0RG.A01) {
                                            r34 = avatarRetextureSparkPreviewController2.A00;
                                            if (r34 != null) {
                                                mapA0E3 = c38286IEv.A06;
                                                C24750yX.A0G(num, 0);
                                                JSONObject jSONObjectA15 = AnonymousClass001.A15();
                                                if (mapA0E3 != null) {
                                                }
                                                JSONObject jSONObjectA152 = AnonymousClass001.A15();
                                                switch (num.intValue()) {
                                                }
                                                jSONObjectA152.put("status", str3);
                                                jSONObjectA152.put("textures", jSONObjectA15);
                                                JSONObject jSONObjectA153 = AnonymousClass001.A15();
                                                jSONObjectA153.put("type", "textureGenerationStatus");
                                                jSONObjectA153.put("data", jSONObjectA152);
                                                r34.A01.A00(jSONObjectA153);
                                            }
                                        }
                                        C24750yX.A0O("platformEventsController");
                                        throw C0RU.createAndThrow();
                                    }
                                    r34 = avatarRetextureSparkPreviewController2.A00;
                                    if (r34 != null) {
                                        mapA0E3 = C05A.A0E();
                                        C24750yX.A0G(num, 0);
                                        JSONObject jSONObjectA154 = AnonymousClass001.A15();
                                        if (mapA0E3 != null) {
                                            Iterator itA12 = AnonymousClass001.A12(mapA0E3);
                                            while (itA12.hasNext()) {
                                                Map.Entry entryA13 = AnonymousClass001.A13(itA12);
                                                jSONObjectA154.put(AnonymousClass001.A0j(entryA13), entryA13.getValue());
                                            }
                                        }
                                        JSONObject jSONObjectA1522 = AnonymousClass001.A15();
                                        switch (num.intValue()) {
                                            case 0:
                                                break;
                                            case 1:
                                                str3 = "COMPLETE";
                                                break;
                                            case 2:
                                                str3 = "SAVE";
                                                break;
                                            default:
                                                str3 = "ERROR";
                                                break;
                                        }
                                        jSONObjectA1522.put("status", str3);
                                        jSONObjectA1522.put("textures", jSONObjectA154);
                                        JSONObject jSONObjectA1532 = AnonymousClass001.A15();
                                        jSONObjectA1532.put("type", "textureGenerationStatus");
                                        jSONObjectA1532.put("data", jSONObjectA1522);
                                        r34.A01.A00(jSONObjectA1532);
                                    }
                                    C24750yX.A0O("platformEventsController");
                                    throw C0RU.createAndThrow();
                                }
                                C38286IEv c38286IEv4 = avatarRetextureSparkPreviewController2.A01;
                                String str4 = c38286IEv.A02;
                                if (!C24750yX.areEqual(str4, c38286IEv4 != null ? c38286IEv4.A02 : null)) {
                                    z2 = true;
                                    if (AbstractC18130li.A0Q(str4)) {
                                    }
                                    if (z2) {
                                        R34 r342 = avatarRetextureSparkPreviewController2.A00;
                                        if (r342 != null) {
                                            String str5 = c38286IEv.A02;
                                            C24750yX.A0G(str5, 0);
                                            JSONObject jSONObjectA155 = AnonymousClass001.A15();
                                            jSONObjectA155.put("selected", str5);
                                            JSONObject jSONObjectA156 = AnonymousClass001.A15();
                                            jSONObjectA156.put("type", "selectTexture");
                                            jSONObjectA156.put("data", jSONObjectA155);
                                            r342.A01.A00(jSONObjectA156);
                                        }
                                        C24750yX.A0O("platformEventsController");
                                        throw C0RU.createAndThrow();
                                    }
                                    if (!z5 || z2 || z4) {
                                        avatarRetextureSparkPreviewController2.A01 = c38286IEv;
                                    }
                                }
                                z2 = false;
                                if (z2) {
                                }
                                if (!z5) {
                                    avatarRetextureSparkPreviewController2.A01 = c38286IEv;
                                }
                            }
                        }
                    }
                }
                return C0Es.A00;
            case 3:
                if (this.A00 != 0) {
                    throw AnonymousClass001.A0N();
                }
                C0AX.A01(objInvoke);
                BottomSheetState bottomSheetState = (BottomSheetState) this.A05;
                if (bottomSheetState instanceof BottomSheetState.Hidden) {
                    C27613Cyc c27613Cyc = (C27613Cyc) this.A06;
                    Fragment fragment = (Fragment) this.A03;
                    AtomicReference atomicReference3 = (AtomicReference) this.A07;
                    synchronized (c27613Cyc.A06) {
                        EbOneTimeCodeVerifiedDevicesBottomSheet ebOneTimeCodeVerifiedDevicesBottomSheet = (EbOneTimeCodeVerifiedDevicesBottomSheet) atomicReference3.get();
                        if (ebOneTimeCodeVerifiedDevicesBottomSheet != null) {
                            AbstractC22359AkK.A1D(ebOneTimeCodeVerifiedDevicesBottomSheet, fragment.getParentFragmentManager());
                            atomicReference3.set(null);
                        }
                    }
                    return C0Es.A00;
                }
                if (!(bottomSheetState instanceof BottomSheetState.LoadingDeviceList) && !(bottomSheetState instanceof BottomSheetState.Visible) && !(bottomSheetState instanceof BottomSheetState.Error)) {
                    throw C18N.A16();
                }
                C27613Cyc c27613Cyc2 = (C27613Cyc) this.A06;
                Fragment fragment2 = (Fragment) this.A03;
                AtomicReference atomicReference4 = (AtomicReference) this.A07;
                Function0 function02 = (Function0) this.A02;
                synchronized (c27613Cyc2.A06) {
                    if (atomicReference4.get() == null) {
                        C0A7 c0a7 = new C0A7(fragment2.getParentFragmentManager());
                        EbOneTimeCodeVerifiedDevicesBottomSheet ebOneTimeCodeVerifiedDevicesBottomSheet2 = (EbOneTimeCodeVerifiedDevicesBottomSheet) function02.invoke();
                        c0a7.A0R(ebOneTimeCodeVerifiedDevicesBottomSheet2, "bottom_sheet");
                        c0a7.A06();
                        atomicReference4.set(ebOneTimeCodeVerifiedDevicesBottomSheet2);
                    }
                }
                EbOneTimeCodeVerifiedDevicesBottomSheet ebOneTimeCodeVerifiedDevicesBottomSheet3 = (EbOneTimeCodeVerifiedDevicesBottomSheet) atomicReference4.get();
                if (ebOneTimeCodeVerifiedDevicesBottomSheet3 != null) {
                    EAA eaa = (EAA) this.A01;
                    C24750yX.A0I(bottomSheetState, eaa);
                    ebOneTimeCodeVerifiedDevicesBottomSheet3.A01 = bottomSheetState;
                    ebOneTimeCodeVerifiedDevicesBottomSheet3.A00 = eaa;
                    if (ebOneTimeCodeVerifiedDevicesBottomSheet3.getLifecycle().getCurrentState() == Lifecycle.State.RESUMED) {
                        ebOneTimeCodeVerifiedDevicesBottomSheet3.A1d().A11(EbOneTimeCodeVerifiedDevicesBottomSheet.A06(eaa, ebOneTimeCodeVerifiedDevicesBottomSheet3, bottomSheetState));
                    }
                }
                function0 = (Function0) this.A04;
                function0.invoke();
                return C0Es.A00;
            case 4:
                c0ay2 = C0AY.A02;
                int i4 = this.A00;
                if (i4 == 0) {
                    C0AX.A01(objInvoke);
                    C166767qn c166767qn = (C166767qn) C273418w.A0D(((CWZ) this.A06).A01);
                    Context context = (Context) this.A07;
                    C0X0 c0x0 = (C0X0) this.A03;
                    ThreadKey threadKey = (ThreadKey) this.A05;
                    C2ON c2on = (C2ON) this.A02;
                    EnumC25928CKa enumC25928CKa = EnumC25928CKa.A02;
                    EnumC170477xf enumC170477xf = EnumC170477xf.A03;
                    this.A00 = 1;
                    objInvoke = C0G6.A00(new C29044Dm6(context, c0x0, c2on, enumC25928CKa, c166767qn, threadKey, enumC170477xf, null, getContext()));
                    break;
                } else {
                    if (i4 != 1) {
                        if (i4 != 2) {
                            throw AnonymousClass001.A0N();
                        }
                        C0AX.A01(objInvoke);
                        return C0Es.A00;
                    }
                    C0AX.A01(objInvoke);
                }
                C187218rP c187218rP = new C187218rP(this.A01, this.A04, 3);
                this.A00 = 2;
                objA00 = ((InterfaceC17500kW) objInvoke).collect(c187218rP, this);
                if (objA00 == c0ay2) {
                    return c0ay2;
                }
                return C0Es.A00;
            case 5:
                C0AY c0ay6 = C0AY.A02;
                int i5 = this.A00;
                if (i5 == 0) {
                    C0AX.A01(objInvoke);
                    Uri uri = ((C40962JZr) this.A07).A00;
                    if (uri != null) {
                        this.A00 = 1;
                        C2CD c2cdA0J = AbstractC22364AkP.A0J(uri);
                        C41739Jmk c41739Jmk = (C41739Jmk) AbstractC272018e.A05(101086);
                        C24750yX.A0F(c2cdA0J);
                        objInvoke = c41739Jmk.A01(c2cdA0J, this);
                        if (objInvoke == c0ay6) {
                            return c0ay6;
                        }
                    } else {
                        btp = null;
                        drawable = (Drawable) this.A04;
                        if (drawable instanceof C2FW) {
                            bitmap = drawable instanceof BitmapDrawable ? ((BitmapDrawable) drawable).getBitmap() : null;
                            Context context2 = (Context) this.A01;
                            if (btp != null) {
                            }
                            C24750yX.A0G(context2, 0);
                            if (bitmap != null) {
                            }
                            bitmapCreateScaledBitmap = null;
                            String strA00 = GM2.A00(Bitmap.CompressFormat.JPEG, bitmapCreateScaledBitmap, (C37781kC) AbstractC165617oR.A0o(this.A03), 80);
                            if (btp != null) {
                            }
                            AbstractC63382tr abstractC63382trA05 = AbstractC43031uk.A05(false);
                            C29051DmD c29051DmD = new C29051DmD(this.A01, this.A05, this.A07, f, this.A03, strA00, null, 6);
                            this.A06 = null;
                            this.A00 = 3;
                            c0ay = c0ay6;
                        } else {
                            C2FW c2fw = (C2FW) drawable;
                            this.A06 = btp;
                            this.A00 = 2;
                            C0PP c0ppA15 = AbstractC22357AkI.A15(this);
                            c2fw.A0C(new C37899Hzp(c2fw, c0ppA15));
                            objInvoke = c0ppA15.A00();
                            if (objInvoke == c0ay6) {
                                return c0ay6;
                            }
                            bitmap = (Bitmap) objInvoke;
                            Context context22 = (Context) this.A01;
                            if (btp != null) {
                            }
                            C24750yX.A0G(context22, 0);
                            if (bitmap != null) {
                            }
                            bitmapCreateScaledBitmap = null;
                            String strA002 = GM2.A00(Bitmap.CompressFormat.JPEG, bitmapCreateScaledBitmap, (C37781kC) AbstractC165617oR.A0o(this.A03), 80);
                            if (btp != null) {
                            }
                            AbstractC63382tr abstractC63382trA052 = AbstractC43031uk.A05(false);
                            C29051DmD c29051DmD2 = new C29051DmD(this.A01, this.A05, this.A07, f, this.A03, strA002, null, 6);
                            this.A06 = null;
                            this.A00 = 3;
                            c0ay = c0ay6;
                        }
                    }
                } else {
                    if (i5 != 1) {
                        if (i5 == 2) {
                            btp = (BTP) this.A06;
                            C0AX.A01(objInvoke);
                            bitmap = (Bitmap) objInvoke;
                            Context context222 = (Context) this.A01;
                            Bitmap bitmap3 = btp != null ? (Bitmap) btp.A00 : null;
                            C24750yX.A0G(context222, 0);
                            if (bitmap != null) {
                                int iMax = Math.max(AbstractC81593qX.A04(C18N.A0F(context222), 170.0f), Math.min(AbstractC81593qX.A04(C18N.A0F(context222), 300.0f), bitmap3 != null ? (bitmap3.getHeight() * AbstractC81593qX.A04(C18N.A0F(context222), 240.0f)) / bitmap3.getWidth() : 0));
                                if (bitmap3 != null) {
                                    int width = (bitmap3.getWidth() * iMax) / bitmap3.getHeight();
                                    AbstractC11090Sv.A00(bitmap3);
                                    bitmapCreateScaledBitmap = Bitmap.createScaledBitmap(bitmap3, width, iMax, true);
                                    if (bitmapCreateScaledBitmap != null) {
                                        Canvas canvasA0S = AbstractC36435HSq.A0S(bitmapCreateScaledBitmap);
                                        Paint paintA0U = AbstractC36435HSq.A0U();
                                        int iA04 = AbstractC81593qX.A04(C18N.A0F(context222), 20.0f);
                                        int iA042 = AbstractC81593qX.A04(C18N.A0F(context222), 12.0f);
                                        int iA043 = AbstractC81593qX.A04(C18N.A0F(context222), 6.0f);
                                        int iA03 = AbstractC81593qX.A03(C18N.A0F(context222));
                                        String strA0t = C18N.A0t(context222, 2132035608);
                                        int iA06 = AbstractC81593qX.A06(C18N.A0F(context222), 13.0f);
                                        GradientDrawable gradientDrawable = new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{Color.argb(128, 0, 0, 0), Color.argb(0, 0, 0, 0)});
                                        gradientDrawable.setBounds(0, 0, bitmapCreateScaledBitmap.getWidth(), (iA042 * 2) + iA04);
                                        gradientDrawable.draw(canvasA0S);
                                        Drawable drawableMutate = new BitmapDrawable(C18N.A0F(context222), bitmap).mutate();
                                        int i6 = iA042 + iA04;
                                        drawableMutate.setBounds(iA042, iA042, i6, i6);
                                        PorterDuff.Mode mode = PorterDuff.Mode.SRC_ATOP;
                                        AbstractC165617oR.A10(mode, drawableMutate, -1);
                                        drawableMutate.draw(canvasA0S);
                                        paintA0U.setColor(-1);
                                        paintA0U.setTextSize(iA06);
                                        paintA0U.setShadowLayer(5.0f, 0.0f, 0.0f, Color.argb(128, 0, 0, 0));
                                        paintA0U.setTypeface(Typeface.create(Typeface.DEFAULT, 600, false));
                                        int i7 = i6 + iA043;
                                        canvasA0S.drawText(strA0t, i7, (iA042 + (iA04 / 2.0f)) - ((paintA0U.ascent() + paintA0U.descent()) / 2.0f), paintA0U);
                                        Drawable drawableA09 = AbstractC93754aD.A0O().A09(EnumC34131dQ.A0x);
                                        float fMeasureText = paintA0U.measureText(strA0t);
                                        int i8 = (iA04 / 2) + iA042;
                                        int i9 = i7 + ((int) fMeasureText);
                                        int i10 = iA03 / 2;
                                        int i11 = i8 - i10;
                                        int i12 = i8 + i10;
                                        Drawable drawableMutate2 = drawableA09.mutate();
                                        drawableMutate2.setBounds(i9, i11, iA03 + i9, i12);
                                        AbstractC165617oR.A10(mode, drawableMutate2, -1);
                                        drawableMutate2.draw(canvasA0S);
                                    }
                                    String strA0022 = GM2.A00(Bitmap.CompressFormat.JPEG, bitmapCreateScaledBitmap, (C37781kC) AbstractC165617oR.A0o(this.A03), 80);
                                    Float f2 = (btp != null || (bitmap2 = (Bitmap) btp.A00) == null) ? null : new Float(bitmap2.getWidth() / bitmap2.getHeight());
                                    AbstractC63382tr abstractC63382trA0522 = AbstractC43031uk.A05(false);
                                    C29051DmD c29051DmD22 = new C29051DmD(this.A01, this.A05, this.A07, f2, this.A03, strA0022, null, 6);
                                    this.A06 = null;
                                    this.A00 = 3;
                                    c0ay = c0ay6;
                                    break;
                                }
                            }
                            bitmapCreateScaledBitmap = null;
                            String strA00222 = GM2.A00(Bitmap.CompressFormat.JPEG, bitmapCreateScaledBitmap, (C37781kC) AbstractC165617oR.A0o(this.A03), 80);
                            if (btp != null) {
                            }
                            AbstractC63382tr abstractC63382trA05222 = AbstractC43031uk.A05(false);
                            C29051DmD c29051DmD222 = new C29051DmD(this.A01, this.A05, this.A07, f2, this.A03, strA00222, null, 6);
                            this.A06 = null;
                            this.A00 = 3;
                            c0ay = c0ay6;
                        }
                        C0AX.A01(objInvoke);
                        return C0Es.A00;
                    }
                    C0AX.A01(objInvoke);
                }
                btp = (BTP) objInvoke;
                drawable = (Drawable) this.A04;
                if (drawable instanceof C2FW) {
                }
            case 6:
                c0ay2 = C0AY.A02;
                int i13 = this.A00;
                if (i13 == 0) {
                    C0AX.A01(objInvoke);
                    WriteWithAiService writeWithAiService = (WriteWithAiService) C273418w.A0D(((CU2) this.A06).A01);
                    Context context3 = (Context) this.A07;
                    BRD brd = (BRD) this.A04;
                    FbUserSession fbUserSession = (FbUserSession) this.A02;
                    ThreadKey threadKey2 = (ThreadKey) this.A05;
                    C70z c70z = (C70z) this.A01;
                    this.A00 = 1;
                    objInvoke = writeWithAiService.A0B(context3, fbUserSession, threadKey2, c70z, brd, this);
                    if (objInvoke == c0ay2) {
                        return c0ay2;
                    }
                } else {
                    if (i13 != 1) {
                        if (i13 != 2) {
                            throw AnonymousClass001.A0N();
                        }
                        C0AX.A01(objInvoke);
                        return C0Es.A00;
                    }
                    C0AX.A01(objInvoke);
                }
                AbstractC63382tr abstractC63382trA00 = AbstractC43031uk.A00();
                C29049DmB c29049DmB = new C29049DmB(this.A03, this.A06, this.A04, objInvoke, null, 13);
                this.A00 = 2;
                objA00 = AbstractC42681u7.A00(this, abstractC63382trA00, c29049DmB);
                if (objA00 == c0ay2) {
                }
                return C0Es.A00;
            case 7:
                C0AY c0ay7 = C0AY.A02;
                int i14 = this.A00;
                try {
                    try {
                        if (i14 == 0) {
                            C0AX.A01(objInvoke);
                            C4D0 c4d02 = (C4D0) this.A02;
                            EnumC39729Ity enumC39729Ity = (EnumC39729Ity) this.A01;
                            C0LZ c0lz2 = c4d02.getCoroutineContext().get(InterfaceC880948m.A00);
                            C24750yX.A0F(c0lz2);
                            InterfaceC880948m interfaceC880948m = (InterfaceC880948m) c0lz2;
                            C24750yX.A0G(enumC39729Ity, 1);
                            C24750yX.A0G(interfaceC880948m, 2);
                            C40178J3s c40178J3s2 = new C40178J3s();
                            c40178J3s2.A00 = enumC39729Ity;
                            c40178J3s2.A01 = interfaceC880948m;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            C40753JQy c40753JQy2 = (C40753JQy) this.A06;
                            do {
                                atomicReference = c40753JQy2.A00;
                                c40178J3s = (C40178J3s) atomicReference.get();
                                if (c40178J3s != null && c40178J3s2.A00.compareTo(c40178J3s.A00) < 0) {
                                    throw new CancellationException("Current mutation had a higher priority");
                                }
                            } while (!C1GT.A00(atomicReference, c40178J3s, c40178J3s2));
                            if (c40178J3s != null) {
                                c40178J3s.A01.ADv(null);
                            }
                            c40753JQy = (C40753JQy) this.A06;
                            c48m = c40753JQy.A01;
                            function1 = (Function1) this.A07;
                            this.A02 = c40178J3s2;
                            A00(c48m, function1, c40753JQy, this, 1);
                            obj2 = c40178J3s2;
                            if (c48m.Bej(this) == c0ay7) {
                                return c0ay7;
                            }
                        } else {
                            if (i14 != 1) {
                                if (i14 != 2) {
                                    throw AnonymousClass001.A0N();
                                }
                                c40753JQy = (C40753JQy) this.A04;
                                c48m = (C48M) this.A03;
                                obj2 = this.A02;
                                try {
                                    C0AX.A01(objInvoke);
                                    obj3 = obj2;
                                    C1GT.A00(c40753JQy.A00, obj3, null);
                                    c48m.DGa(null);
                                    return objInvoke;
                                } catch (Throwable th5) {
                                    th = th5;
                                    C1GT.A00(c40753JQy.A00, obj2, null);
                                    throw th;
                                }
                            }
                            c40753JQy = (C40753JQy) this.A05;
                            function1 = (Function1) this.A04;
                            c48m = (C48M) this.A03;
                            Object obj7 = this.A02;
                            C0AX.A01(objInvoke);
                            obj2 = obj7;
                        }
                        this.A02 = obj2;
                        A00(c48m, c40753JQy, null, this, 2);
                        objInvoke = function1.invoke(this);
                        obj3 = obj2;
                        if (objInvoke == c0ay7) {
                            return c0ay7;
                        }
                        C1GT.A00(c40753JQy.A00, obj3, null);
                        c48m.DGa(null);
                        return objInvoke;
                    } catch (Throwable th6) {
                        th = th6;
                        C1GT.A00(c40753JQy.A00, obj2, null);
                        throw th;
                    }
                } catch (Throwable th7) {
                    c48mDGa.DGa(null);
                    throw th7;
                }
            case 8:
                c0ay2 = C0AY.A02;
                int i15 = this.A00;
                if (i15 == 0) {
                    C0AX.A01(objInvoke);
                    List list = (List) this.A07;
                    c39563Ir4 = (C39563Ir4) this.A06;
                    ArrayList arrayListA1R = AnonymousClass177.A1R(list);
                    it = list.iterator();
                    r3 = arrayListA1R;
                    c0ay = r3;
                    if (it.hasNext()) {
                    }
                    return c0ay;
                }
                if (i15 != 1) {
                    throw AnonymousClass001.A0N();
                }
                Collection collection = (Collection) this.A05;
                C41749Jmu c41749Jmu = (C41749Jmu) this.A04;
                it = (Iterator) this.A03;
                Collection collection2 = (Collection) this.A02;
                c39563Ir4 = (C39563Ir4) this.A01;
                C0AX.A01(objInvoke);
                r3 = collection;
                String str6 = (String) objInvoke;
                if (str6 != null) {
                    C41916Jrg.A02(EnumC40075Izp.A0L, c39563Ir4.A04);
                } else {
                    C41916Jrg.A02(EnumC40075Izp.A0M, c39563Ir4.A04);
                }
                r3.add(new C41749Jmu(c41749Jmu.A00, c41749Jmu.A01, str6));
                r3 = collection2;
                c0ay = r3;
                if (it.hasNext()) {
                    c41749Jmu = (C41749Jmu) it.next();
                    str6 = c41749Jmu.A02;
                    if (str6 == null) {
                        MEmuDataRepository mEmuDataRepository = c39563Ir4.A05;
                        Bitmap bitmap4 = c41749Jmu.A00;
                        this.A01 = c39563Ir4;
                        this.A02 = r3;
                        A00(it, c41749Jmu, r3, this, 1);
                        objInvoke = mEmuDataRepository.A03(bitmap4, this);
                        if (objInvoke != c0ay2) {
                            collection2 = r3;
                            r3 = r3;
                            String str62 = (String) objInvoke;
                            if (str62 != null) {
                            }
                            r3.add(new C41749Jmu(c41749Jmu.A00, c41749Jmu.A01, str62));
                            r3 = collection2;
                            c0ay = r3;
                            if (it.hasNext()) {
                            }
                        }
                        return c0ay2;
                    }
                    collection2 = r3;
                    C41916Jrg.A02(EnumC40075Izp.A0M, c39563Ir4.A04);
                    r3.add(new C41749Jmu(c41749Jmu.A00, c41749Jmu.A01, str62));
                    r3 = collection2;
                    c0ay = r3;
                    if (it.hasNext()) {
                    }
                }
                return c0ay;
            case 9:
                C0AY c0ay8 = C0AY.A02;
                int i16 = this.A00;
                if (i16 == 0) {
                    C0AX.A01(objInvoke);
                    c40945JZaA00 = HT5.A00(((TaskViewModel) this.A06).A06);
                    if (c40945JZaA00 != null) {
                        taskViewModel = (TaskViewModel) this.A06;
                        c08q = (C08Q) this.A01;
                        function0 = (Function0) this.A07;
                        Calendar calendar = Calendar.getInstance();
                        long time = c40945JZaA00.A05.getTime();
                        long time2 = calendar.getTime().getTime();
                        C0WC c0wc2 = taskViewModel.A05;
                        if (time < time2) {
                            do {
                            } while (!C41972Jsm.A01(C0RG.A0N, c0wc2.getValue(), C43745KkT.A00(c08q, 25), function0, c0wc2));
                        } else {
                            while (!c0wc2.AH4(c0wc2.getValue(), new KPN(2132026731))) {
                            }
                            TaskRepository taskRepository = taskViewModel.A03;
                            String strA003 = (taskViewModel.A0D() && C18O.A1W(c40945JZaA00.A02, EnumC39752IuL.A02)) ? taskViewModel.A04.A08 : taskViewModel.A04.A00();
                            this.A02 = taskViewModel;
                            A00(c08q, function0, c40945JZaA00, this, 1);
                            objInvoke = taskRepository.A04(c40945JZaA00, strA003, this);
                            if (objInvoke == c0ay8) {
                                return c0ay8;
                            }
                        }
                    }
                    return C0Es.A00;
                }
                if (i16 != 1) {
                    throw AnonymousClass001.A0N();
                }
                c40945JZaA00 = (C40945JZa) this.A05;
                function0 = (Function0) this.A04;
                c08q = (C08Q) this.A03;
                taskViewModel = (TaskViewModel) this.A02;
                C0AX.A01(objInvoke);
                String str7 = (String) objInvoke;
                if (str7 == null) {
                    C0WC c0wc3 = taskViewModel.A05;
                    do {
                    } while (!C41972Jsm.A01(C0RG.A00, c0wc3.getValue(), C43745KkT.A00(c08q, 26), function0, c0wc3));
                    function0.invoke();
                    return C0Es.A00;
                }
                C0WC c0wc4 = taskViewModel.A06;
                boolean z6 = ((HT5) c0wc4.getValue()).A05 instanceof C39685ItD;
                J1H j1h = ((HT5) c0wc4.getValue()).A05;
                if (!z6) {
                    if (j1h instanceof C39686ItE) {
                        listA07 = C24750yX.A07(C40945JZa.A00(c40945JZaA00.A01, c40945JZaA00.A02, str7, c40945JZaA00.A04, c40945JZaA00.A05, c40945JZaA00.A00));
                    }
                    c40982JaC = taskViewModel.A04;
                    z = false;
                    if (!c40982JaC.A0G && c40982JaC.A0H) {
                        C24750yX.A0G(taskViewModel.A01, 0);
                        C1BN.A0A();
                        if (C18N.A1X(C1CO.A03(), 72341736189795927L)) {
                            z = true;
                        }
                    }
                    if (z) {
                        AnonymousClass473 anonymousClass473 = taskViewModel.A01;
                        C24750yX.A0G(anonymousClass473, 0);
                        C166737qk c166737qk = (C166737qk) C1C7.A02(null, anonymousClass473, 68534);
                        if (str7.length() != 0) {
                            ((Stash) c166737qk.A01.getValue()).write(str7);
                        }
                    }
                    while (!c0wc4.AH4(c0wc4.getValue(), HT5.A01(null, null, null, null, null, AbstractC36436HSr.A0l(c0wc4), null, null, 507))) {
                    }
                    c0wc = taskViewModel.A05;
                    do {
                        value = c0wc.getValue();
                        kpl = new KPL();
                        kpl.A00 = str7;
                    } while (!AbstractC36436HSr.A1Z(value, kpl, c0wc));
                    c08q.invoke(str7, Boolean.valueOf(c40945JZaA00.A02 == EnumC39752IuL.A02), c40945JZaA00.A01.toString(), c40945JZaA00.A04);
                    return C0Es.A00;
                }
                C24750yX.A0K(j1h, "null cannot be cast to non-null type com.meta.metaai.task.core.viewmodel.TaskManagementState.Active");
                List<InterfaceC44398Kw1> list2 = ((C39685ItD) j1h).A00;
                ArrayList arrayListA0t = AnonymousClass001.A0t();
                for (InterfaceC44398Kw1 interfaceC44398Kw1 : list2) {
                    if (interfaceC44398Kw1 instanceof KPK) {
                        arrayListA0t.add(((KPK) interfaceC44398Kw1).A01);
                    }
                }
                listA07 = AbstractC12100Xa.A0f(C40945JZa.A00(c40945JZaA00.A01, c40945JZaA00.A02, str7, c40945JZaA00.A04, c40945JZaA00.A05, c40945JZaA00.A00), arrayListA0t);
                TaskViewModel.A08(taskViewModel, listA07);
                c40982JaC = taskViewModel.A04;
                z = false;
                if (!c40982JaC.A0G) {
                    C24750yX.A0G(taskViewModel.A01, 0);
                    C1BN.A0A();
                    if (C18N.A1X(C1CO.A03(), 72341736189795927L)) {
                    }
                }
                if (z) {
                }
                while (!c0wc4.AH4(c0wc4.getValue(), HT5.A01(null, null, null, null, null, AbstractC36436HSr.A0l(c0wc4), null, null, 507))) {
                }
                c0wc = taskViewModel.A05;
                do {
                    value = c0wc.getValue();
                    kpl = new KPL();
                    kpl.A00 = str7;
                } while (!AbstractC36436HSr.A1Z(value, kpl, c0wc));
                c08q.invoke(str7, Boolean.valueOf(c40945JZaA00.A02 == EnumC39752IuL.A02), c40945JZaA00.A01.toString(), c40945JZaA00.A04);
                return C0Es.A00;
            default:
                C0AY c0ay9 = C0AY.A02;
                int i17 = this.A00;
                if (i17 == 0) {
                    C0AX.A01(objInvoke);
                    c40945JZaA002 = HT5.A00(((TaskViewModel) this.A06).A06);
                    if (c40945JZaA002 != null) {
                        taskViewModel2 = (TaskViewModel) this.A06;
                        function13 = (Function1) this.A01;
                        function0 = (Function0) this.A07;
                        Calendar calendar2 = Calendar.getInstance();
                        long time3 = c40945JZaA002.A05.getTime();
                        long time4 = calendar2.getTime().getTime();
                        C0WC c0wc5 = taskViewModel2.A05;
                        if (time3 < time4) {
                            do {
                            } while (!C41972Jsm.A01(C0RG.A0Y, c0wc5.getValue(), C43745KkT.A00(function13, 27), function0, c0wc5));
                        } else {
                            while (!c0wc5.AH4(c0wc5.getValue(), new KPN(2132026775))) {
                            }
                            TaskRepository taskRepository2 = taskViewModel2.A03;
                            this.A02 = taskViewModel2;
                            A00(function13, function0, c40945JZaA002, this, 1);
                            objInvoke = taskRepository2.A05(c40945JZaA002, this);
                            if (objInvoke == c0ay9) {
                                return c0ay9;
                            }
                        }
                    }
                    return C0Es.A00;
                }
                if (i17 != 1) {
                    throw AnonymousClass001.A0N();
                }
                c40945JZaA002 = (C40945JZa) this.A05;
                function0 = (Function0) this.A04;
                function13 = (Function1) this.A03;
                taskViewModel2 = (TaskViewModel) this.A02;
                C0AX.A01(objInvoke);
                C03R c03r = (C03R) objInvoke;
                if (!AnonymousClass001.A1U(c03r.first)) {
                    C0WC c0wc6 = taskViewModel2.A05;
                    while (!c0wc6.AH4(c0wc6.getValue(), new KPM(new C41972Jsm(C0RG.A0C, (String) c03r.second, C43745KkT.A00(function13, 28), function0)))) {
                    }
                    function0.invoke();
                    return C0Es.A00;
                }
                C0WC c0wc7 = taskViewModel2.A06;
                if (((HT5) c0wc7.getValue()).A05 != null) {
                    List<Object> listA04 = HT5.A04(c0wc7);
                    ArrayList arrayListA1R2 = AnonymousClass177.A1R(listA04);
                    for (Object kpk : listA04) {
                        if (kpk instanceof KPK) {
                            KPK kpk2 = (KPK) kpk;
                            if (C24750yX.areEqual(kpk2.A01.A03, c40945JZaA002.A03)) {
                                kpk = new KPK(c40945JZaA002, kpk2.A00, kpk2.A02);
                            }
                        }
                        arrayListA1R2.add(kpk);
                    }
                    do {
                    } while (!c0wc7.AH4(c0wc7.getValue(), HT5.A01(null, null, null, null, new C39685ItD(arrayListA1R2), AbstractC36436HSr.A0l(c0wc7), null, null, 506)));
                }
                C0WC c0wc8 = taskViewModel2.A05;
                while (!c0wc8.AH4(c0wc8.getValue(), KPO.A00)) {
                }
                AbstractC165617oR.A1Z(function13, c40945JZaA002.A02 == EnumC39752IuL.A02);
                return C0Es.A00;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @NeverInline
    public C43337Kde(Object obj, Object obj2, Object obj3, InterfaceC09350Kg interfaceC09350Kg, int i) {
        super(2, interfaceC09350Kg);
        this.f2527$t = i;
        this.A01 = obj;
        this.A06 = obj2;
        this.A07 = obj3;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C43337Kde(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, Object obj7, InterfaceC09350Kg interfaceC09350Kg, int i) {
        super(2, interfaceC09350Kg);
        this.f2527$t = i;
        this.A06 = obj;
        this.A07 = obj2;
        this.A03 = obj3;
        this.A05 = obj4;
        this.A02 = obj5;
        this.A04 = obj6;
        this.A01 = obj7;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C43337Kde(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, InterfaceC09350Kg interfaceC09350Kg, int i) {
        super(2, interfaceC09350Kg);
        this.f2527$t = i;
        this.A06 = obj;
        this.A03 = obj2;
        this.A07 = obj3;
        this.A02 = obj4;
        this.A01 = obj5;
        this.A04 = obj6;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C43337Kde(Context context, Drawable drawable, FbUserSession fbUserSession, C273418w c273418w, ThreadKey threadKey, C40962JZr c40962JZr, InterfaceC09350Kg interfaceC09350Kg) {
        super(2, interfaceC09350Kg);
        this.f2527$t = 5;
        this.A07 = c40962JZr;
        this.A04 = drawable;
        this.A01 = context;
        this.A02 = fbUserSession;
        this.A03 = c273418w;
        this.A05 = threadKey;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C43337Kde(ContentResolver contentResolver, Context context, Uri uri, C37037HhW c37037HhW, InterfaceC09350Kg interfaceC09350Kg, InterfaceC43091uq interfaceC43091uq) {
        super(2, interfaceC09350Kg);
        this.f2527$t = 1;
        this.A04 = contentResolver;
        this.A07 = uri;
        this.A03 = c37037HhW;
        this.A02 = interfaceC43091uq;
        this.A01 = context;
    }
}
