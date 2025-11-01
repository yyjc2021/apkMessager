package p000X;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.Looper;
import android.view.View;
import com.facebook.acra.util.minidump.MinidumpReader;
import com.facebook.litho.ComponentTree;
import com.facebook.litho.LithoView;
import com.facebook.media.attachment.Kaleidoscope;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.secure.strictmodedi.StrictModeDI;
import dalvik.annotation.optimization.NeverInline;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicReference;

/* renamed from: X.NLv */
/* loaded from: classes9.dex */
public final class C48708NLv {
    public int A00;
    public int A01;
    public C0M4 A02;
    public LithoView A03;
    public AbstractC120455m1 A04;
    public int A05;
    public int A06;
    public final AtomicReference A08 = new AtomicReference(null);
    public final InterfaceC50849OfL A07 = AbstractC84203vl.A08;

    @NeverInline
    public C48708NLv(C0M4 c0m4) {
        this.A02 = c0m4;
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x0083  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x0087 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:94:0x006f  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x0072 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:99:0x007e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static LithoView A00(Context context, C48708NLv c48708NLv) {
        int i;
        int i2;
        ComponentTree componentTree;
        O0T o0t = (O0T) c48708NLv.A08.get();
        if (o0t == null) {
            throw AnonymousClass001.A0P("SurfaceManager is null in createLithoView().");
        }
        if (c48708NLv.A03 == null) {
            LithoView lithoView = new LithoView(context);
            lithoView.setTag(AbstractC36436HSr.A0m());
            c48708NLv.A03 = lithoView;
            int i3 = c48708NLv.A06;
            int i4 = c48708NLv.A05;
            Object obj = o0t.A09;
            synchronized (obj) {
                i = o0t.A01;
                i2 = o0t.A00;
                componentTree = o0t.A02;
            }
            if (componentTree == null) {
                o0t.A04.AQK(o0t.A0R, "Create_ComponentTree");
                ComponentTree componentTreeA00 = O0T.A00(o0t, i3, i4);
                synchronized (obj) {
                    componentTree = o0t.A02;
                    if (componentTree == null) {
                        o0t.A01 = i3;
                        o0t.A00 = i4;
                        o0t.A02 = componentTreeA00;
                    } else {
                        i = o0t.A01;
                        i2 = o0t.A00;
                        if (i != -1 || i2 == -1) {
                            if (i3 != -1 && i4 != -1) {
                                if (Looper.getMainLooper() == Looper.myLooper()) {
                                    componentTree.A0Q(null, i3, i4);
                                } else {
                                    componentTree.A0K(i3, i4);
                                }
                            }
                            synchronized (obj) {
                                componentTreeA00 = o0t.A02;
                                if (componentTreeA00 == componentTree) {
                                    o0t.A01 = i3;
                                    o0t.A00 = i4;
                                    componentTreeA00 = componentTree;
                                }
                            }
                        } else {
                            if (i != i3 || i2 != i4) {
                                InterfaceC50849OfL interfaceC50849OfL = o0t.A04;
                                interfaceC50849OfL.AQK(o0t.A0R, "wrong_size_spec");
                                interfaceC50849OfL.AQK(o0t.A0R, AbstractC10760Rg.A0C(i2, i4, "given_height: ", " required_height: "));
                                if (i3 != -1) {
                                    if (Looper.getMainLooper() == Looper.myLooper()) {
                                    }
                                }
                            }
                            synchronized (obj) {
                            }
                        }
                    }
                }
                lithoView.A12(componentTreeA00);
            } else if (i != -1) {
                if (i3 != -1) {
                }
                synchronized (obj) {
                }
            }
        }
        return c48708NLv.A03;
    }

    public static void A01(Activity activity, C48708NLv c48708NLv, int i) {
        int iA01 = NMh.A01(activity, c48708NLv.A04);
        c48708NLv.A01 = iA01;
        c48708NLv.A06 = View.MeasureSpec.makeMeasureSpec(iA01, Kaleidoscope.KS_CLASSIFY_ALLOW_STREAMING);
        int iA02 = NMh.A02(activity, c48708NLv.A04, i);
        c48708NLv.A00 = iA02;
        c48708NLv.A05 = View.MeasureSpec.makeMeasureSpec(iA02, Kaleidoscope.KS_CLASSIFY_ALLOW_STREAMING);
    }

    public C46135Lrp A02() {
        O0T o0t = (O0T) this.A08.get();
        if (o0t != null) {
            return o0t.A0Q.A02;
        }
        throw AnonymousClass001.A0P("mSurfaceManager is null in getContext(); did you call onDestroy() twice, or without calling onCreate()?");
    }

    public void A03(Activity activity, Bundle bundle, AbstractC120455m1 abstractC120455m1, int i) {
        Bundle bundle2;
        MobileConfigUnsafeContext mobileConfigUnsafeContext = (MobileConfigUnsafeContext) C1CO.A08();
        if (mobileConfigUnsafeContext.Ac4(36317792484733842L)) {
            Intent intent = activity.getIntent();
            if (bundle != null && (bundle2 = bundle.getBundle(AbstractC76793hO.A00(667))) != null) {
                C061604x c061604x = new C061604x();
                c061604x.A01 = AbstractC061404v.A00();
                if (!c061604x.A00().A04(activity, intent, null)) {
                    if (mobileConfigUnsafeContext.Ac4(36317792484799379L)) {
                        throw AnonymousClass001.A0P("Untrusted caller detected");
                    }
                    InterfaceC09250Jq interfaceC09250JqACl = ((C0NX) this.A02.get()).ACl("SurfaceDelegateUntrustedCaller", 817890422);
                    interfaceC09250JqACl.A8c(AnonymousClass000.A00(MinidumpReader.MODULE_FULL_SIZE), activity.getComponentName().flattenToString());
                    Iterator itA0z = AnonymousClass001.A0z(bundle2);
                    while (itA0z.hasNext()) {
                        String strA0h = AnonymousClass001.A0h(itA0z);
                        Object obj = bundle2.get(strA0h);
                        interfaceC09250JqACl.A8c(AbstractC10760Rg.A0Z("surface_bundle_key_", strA0h), obj != null ? obj.toString() : StrictModeDI.empty);
                    }
                    C0H5 c0h5A00 = AbstractC07730Ca.A00(activity, intent);
                    if (c0h5A00 != null && c0h5A00.toString() != null) {
                        C0H5 c0h5A002 = AbstractC07730Ca.A00(activity, intent);
                        String str = c0h5A002 != null ? c0h5A002.A01 : null;
                        C0H5 c0h5A003 = AbstractC07730Ca.A00(activity, intent);
                        String str2 = c0h5A003 != null ? c0h5A003.A02 : null;
                        C0H5 c0h5A004 = AbstractC07730Ca.A00(activity, intent);
                        List list = c0h5A004 != null ? c0h5A004.A03 : null;
                        if (str == null) {
                            str = "";
                        }
                        interfaceC09250JqACl.A8c("domain_name", str);
                        interfaceC09250JqACl.A8c("package_names", list != null ? Arrays.toString(list.toArray()) : "");
                        if (str2 == null) {
                            str2 = "";
                        }
                        interfaceC09250JqACl.A8c(AbstractC22351AkC.A00(777), str2);
                    }
                    interfaceC09250JqACl.report();
                }
            }
        }
        if (Boolean.TRUE.equals(abstractC120455m1.A02("only_prepare_data"))) {
            Intent intent2 = activity.getIntent();
            InterfaceC50849OfL interfaceC50849OfL = AbstractC84203vl.A08;
            C1279160u.A00();
            AbstractC84203vl.A07(AbstractC84203vl.A03(activity, intent2, bundle, abstractC120455m1));
            C1279160u.A00();
            return;
        }
        AtomicReference atomicReference = this.A08;
        if (atomicReference.get() == null) {
            this.A04 = abstractC120455m1;
            this.A07.CVz(abstractC120455m1, "SurfaceDelegate");
            atomicReference.set(AbstractC84203vl.A01(activity, activity.getIntent(), bundle, abstractC120455m1));
            A01(activity, this, i);
            A00(activity, this);
        }
    }

    public void A04(Activity activity, AbstractC120455m1 abstractC120455m1, int i) {
        A03(activity, null, abstractC120455m1, i);
    }
}
