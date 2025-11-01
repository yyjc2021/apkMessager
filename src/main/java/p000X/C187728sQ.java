package p000X;

import android.content.Context;
import android.graphics.Color;
import android.graphics.Point;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.text.SpannableString;
import android.util.LruCache;
import android.view.Display;
import android.view.View;
import android.view.WindowManager;
import android.widget.ImageView;
import androidx.core.view.inputmethod.EditorInfoCompat;
import androidx.lifecycle.LifecycleOwner;
import com.airbnb.lottie.LottieAnimationView;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.distribgw.client.regionhint.DGWRegionHintManager;
import com.facebook.errorreporting.field.ReportFieldString;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.orca.R$dimen.C01882;
import com.facebook.privacy.zone.api.ZonedValue;
import com.facebook.privacy.zone.policy.ZonePolicy;
import com.facebook.video.engine.api.VideoDataSource;
import com.facebook.video.engine.api.VideoPlayerParams;
import com.facebook.wearable.common.comms.hera.host.applinks.AppLinksTransportProvider;
import com.facebook.xapp.messaging.threadview.model.photo.Photo;
import com.facebook.xapp.messaging.threadview.model.video.VideoAttachment;
import com.google.common.collect.ImmutableMap;
import com.mapbox.mapboxsdk.C0424R;
import dalvik.annotation.optimization.NeverInline;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Set;
import java.util.Timer;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* renamed from: X.8sQ */
/* loaded from: classes5.dex */
public final class C187728sQ extends C0RQ implements Function0 {

    /* renamed from: $t */
    public final int f526$t;
    public final Object A00;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @NeverInline
    public C187728sQ(Object obj, int i) {
        super(0);
        this.f526$t = i;
        this.A00 = obj;
    }

    public static Object A00(C479229a c479229a, Object obj, Object[] objArr, int i) {
        return C2J4.A00(c479229a, new C187728sQ(obj, i), objArr);
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x0058  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Object A01(C188218tu c188218tu) {
        boolean z;
        FbUserSession fbUserSession = c188218tu.A00;
        C188738uz c188738uz = c188218tu.A0B;
        VideoAttachment videoAttachment = c188218tu.A09;
        int i = videoAttachment.A06;
        int i2 = videoAttachment.A03;
        C273418w.A0G(c188738uz.A00);
        C188158tn c188158tn = new C188158tn(i, i2);
        C188168to c188168to = C188168to.A00;
        C140766iF c140766iF = c188218tu.A0D;
        C6BA c6ba = c188218tu.A04;
        EnumC132026Jf enumC132026Jf = c188218tu.A05;
        C2CD c2cd = c188218tu.A01;
        ImmutableMap.Builder builderA0O = C18O.A0O();
        boolean z2 = c188218tu.A0L;
        if (z2) {
            builderA0O.put("HidePreviewPlayButton", Boolean.valueOf(z2));
        }
        boolean z3 = c188218tu.A0M;
        if (z3) {
            builderA0O.put("HideVideoCoverImage", Boolean.valueOf(z3));
        }
        CallerContext callerContext = C188218tu.A0W;
        C24750yX.A0D(callerContext);
        Map map = c188218tu.A0H;
        boolean z4 = c188218tu.A0J;
        boolean z5 = c188218tu.A0I;
        C4ZN c4zn = c188218tu.A02;
        Boolean bool = c188218tu.A0E;
        String str = c188218tu.A0F;
        if (str != null) {
            z = str.length() == 0;
        }
        return c188168to.A02(fbUserSession, callerContext, c2cd, c4zn, c6ba, enumC132026Jf, c188158tn, videoAttachment, c140766iF, builderA0O, bool, Boolean.valueOf(!z), map, z4, z5);
    }

    public static Object A02(C187728sQ c187728sQ) {
        C196349Nd c196349Nd = (C196349Nd) c187728sQ.A00;
        FbUserSession fbUserSession = c196349Nd.A00;
        String str = c196349Nd.A05;
        String str2 = c196349Nd.A04;
        C6BA c6ba = c196349Nd.A01;
        InterfaceC22177Ah5 interfaceC22177Ah5 = c196349Nd.A02;
        CallerContext callerContext = C196349Nd.A08;
        C24750yX.A0D(callerContext);
        Map map = c196349Nd.A06;
        boolean z = c196349Nd.A07;
        AbstractC93764aE.A0j(0, str, c6ba, interfaceC22177Ah5);
        C24750yX.A0G(fbUserSession, 5);
        ZonePolicy zonePolicy = ZonePolicy.A0F;
        ZonedValue zonedValueA00 = AbstractC130916Dv.A00(new C188348uL(str, c6ba, 2), zonePolicy);
        Integer num = C0RG.A0H;
        Uri uri = (Uri) C6E1.A00(zonedValueA00, num);
        if (uri != null && C24750yX.A03(uri).length() > 0 && C24750yX.areEqual(uri.getScheme(), DGWRegionHintManager.SERVICE_KEY_MSYS)) {
            try {
                Uri uriA04 = C0C4.A04(AbstractC18140lj.A0Y(C24750yX.A03(uri), AbstractC10760Rg.A0Z(uri.getScheme(), "://"), "content://"));
                if (uriA04 != null) {
                    uri = uriA04;
                }
            } catch (SecurityException | UnsupportedOperationException unused) {
            }
        }
        C45V c45v = new C45V();
        c45v.A03 = uri;
        c45v.A04 = C4DM.A05;
        VideoDataSource videoDataSource = new VideoDataSource(c45v);
        String strA01 = C188168to.A01(uri, c6ba);
        C6J1 c6j1 = new C6J1();
        c6j1.A0Z = videoDataSource;
        c6j1.A27 = true;
        c6j1.A0v = true;
        c6j1.A1D = true;
        c6j1.A03(strA01);
        VideoPlayerParams videoPlayerParams = new VideoPlayerParams(c6j1);
        Object objA00 = C6E1.A00(AbstractC130916Dv.A00(new C188208tt(null, c6ba, interfaceC22177Ah5, str2, str), zonePolicy), num);
        ImmutableMap.Builder builderA0O = C18O.A0O();
        builderA0O.put("CoverImageParamsKey", objA00);
        C6J8 c6j8 = new C6J8(fbUserSession);
        c6j8.A02 = videoPlayerParams;
        c6j8.A00 = interfaceC22177Ah5.getAspectRatio();
        ImmutableMap immutableMapBuild = builderA0O.build();
        Map map2 = c6j8.A08;
        map2.clear();
        map2.putAll(immutableMapBuild);
        c6j8.A01 = callerContext;
        c6j8.A03 = map;
        c6j8.A06 = z;
        return c6j8.A01();
    }

    public static Object A03(C187728sQ c187728sQ) {
        C190398xt c190398xt = (C190398xt) c187728sQ.A00;
        InterfaceC22192AhL interfaceC22192AhL = c190398xt.A04;
        if (interfaceC22192AhL != null) {
            List<Photo> list = c190398xt.A07;
            Map map = c190398xt.A08;
            String str = c190398xt.A06;
            boolean z = c190398xt.A0D;
            Long l = c190398xt.A05;
            C149496xo c149496xo = (C149496xo) interfaceC22192AhL;
            C24750yX.A0G(list, 0);
            ThreadKey threadKey = c149496xo.A01;
            C2M9 c2m9 = threadKey.A06;
            if (c2m9 != null && C5OR.A06(ThreadKey.A00(c2m9)) && C149496xo.A02(c149496xo, l, false)) {
                long jA0x = threadKey.A0x();
                if (map == null || map.size() == 0) {
                    for (Photo photo : list) {
                        if (photo != null) {
                            C149496xo.A01(c149496xo, photo, null, str, null, jA0x, z, false);
                        }
                    }
                } else {
                    Iterator itA12 = AnonymousClass001.A12(map);
                    while (itA12.hasNext()) {
                        Map.Entry entryA13 = AnonymousClass001.A13(itA12);
                        if (entryA13 != null) {
                            C149496xo.A01(c149496xo, (Photo) entryA13.getValue(), (Long) entryA13.getKey(), str, null, jA0x, z, false);
                        }
                    }
                }
            }
        }
        return AbstractC165627oS.A0S(35);
    }

    public static Object A04(C187728sQ c187728sQ) {
        C5w7 c5w7 = (C5w7) C272118f.A01(66024);
        C200749fl c200749fl = (C200749fl) c187728sQ.A00;
        FbUserSession fbUserSession = c200749fl.A01;
        C113955Wf c113955Wf = c200749fl.A05;
        c5w7.A0H(c200749fl.A00, EnumC125845w6.A0Q, fbUserSession, c200749fl.A03, null, c113955Wf);
        int iOrdinal = ((C9YG) c200749fl.A0B.getValue()).ordinal();
        if (iOrdinal == 0) {
            c200749fl.A09.D60(C9YG.A04);
            String str = ((AbstractC187088rA) c113955Wf).A08;
            C24750yX.A0G(str, 0);
            C167327sI c167327sIA04 = AbstractC165627oS.A0z().A07(C196219Mq.A02, str).A04();
            if (c167327sIA04 != null) {
                c167327sIA04.Cgd(EnumC105054wK.A2g);
            }
        } else if (iOrdinal == 1) {
            if (c200749fl.A0A.getValue() == null) {
                c200749fl.A09.D60(C9YG.A02);
                AbstractC42681u7.A02(null, null, new C36563HYq(c200749fl, null, 26), AbstractC93754aD.A10(), 3);
            } else {
                C196219Mq.A03.A00(((AbstractC187088rA) c113955Wf).A08);
            }
        }
        return C0Es.A00;
    }

    public static Object A05(C187728sQ c187728sQ) {
        int iA00;
        int i = ((C9MC) c187728sQ.A00).A00;
        if (AbstractC43351vP.A00(i) < 0.1d) {
            float f = 1.0f - 0.65f;
            iA00 = Color.rgb(Math.round(Color.red(i) + ((255 - r0) * f)), Math.round(Color.green(i) + ((255 - r2) * f)), Math.round(Color.blue(i) + ((255 - r5) * f)));
        } else {
            iA00 = C0BV.A00(i, 0.8f);
        }
        return Integer.valueOf(iA00);
    }

    /* JADX WARN: Code restructure failed: missing block: B:285:0x0183, code lost:
    
        if (r0 != null) goto L288;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:253:0x00f8  */
    /* JADX WARN: Removed duplicated region for block: B:306:0x01f0  */
    /* JADX WARN: Removed duplicated region for block: B:309:0x01fc  */
    /* JADX WARN: Removed duplicated region for block: B:353:0x036a  */
    /* JADX WARN: Type inference failed for: r7v1, types: [java.util.LinkedHashMap, java.util.Map] */
    /* JADX WARN: Type inference failed for: r7v5, types: [X.6J9] */
    @Override // kotlin.jvm.functions.Function0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ Object invoke() {
        int i;
        Uri uriA04;
        Object linkedHashMap;
        InterfaceC22180Ah9 interfaceC22180Ah9;
        InterfaceC17500kW interfaceC17500kWB3X;
        Context context;
        Integer num;
        Object objValueOf;
        boolean z;
        switch (this.f526$t) {
            case 0:
                Context context2 = ((C27510CwR) this.A00).A00;
                return new DU4(context2.getResources().getDimension(C01882._name_removed__res_0x7f19013b), context2.getResources().getDimension(2132344901));
            case 1:
                i = 855638016;
                if (AbstractC43351vP.A00(((C9MC) this.A00).A00) < 0.1d) {
                    i = 1509949439;
                }
                return Integer.valueOf(i);
            case 2:
                return A05(this);
            case 3:
                ImageView imageView = (ImageView) ((View) this.A00).findViewWithTag("AudioMessageAvatarPosePrimitiveComponent");
                if (imageView != null) {
                    imageView.setImageDrawable(null);
                }
                return C0Es.A00;
            case 4:
                return new C1931399g(this.A00, 7);
            case 5:
                return ((C186188pa) AbstractC272018e.A05(65538)).A00((Context) this.A00);
            case 6:
                return null;
            case 7:
                C9MW c9mw = (C9MW) this.A00;
                return AbstractC12100Xa.A0e(c9mw.A0E, AbstractC12100Xa.A0f(c9mw.A09, c9mw.A0D));
            case 8:
                C113905Vz c113905Vz = new C113905Vz();
                C9MW c9mw2 = (C9MW) this.A00;
                c113905Vz.A02 = c9mw2.A0B;
                InterfaceC164647mX interfaceC164647mX = c9mw2.A06;
                c113905Vz.A03(((AbstractC187088rA) interfaceC164647mX).A08);
                AbstractC187088rA abstractC187088rA = (AbstractC187088rA) interfaceC164647mX;
                c113905Vz.A0A = abstractC187088rA.A0A;
                c113905Vz.A02(abstractC187088rA.A05);
                c113905Vz.A0G = abstractC187088rA.A0F;
                ((AbstractC187598s8) c113905Vz).A02 = abstractC187088rA.A02;
                ((AbstractC187598s8) c113905Vz).A01 = abstractC187088rA.A01;
                C2ZY c2zy = abstractC187088rA.A04;
                C24750yX.A0G(c2zy, 0);
                c113905Vz.A04 = c2zy;
                C5W1 c5w1 = abstractC187088rA.A03;
                C24750yX.A0G(c5w1, 0);
                ((AbstractC187598s8) c113905Vz).A03 = c5w1;
                c113905Vz.A04(abstractC187088rA.A0C);
                ((AbstractC187598s8) c113905Vz).A00 = abstractC187088rA.A00;
                c113905Vz.A09 = abstractC187088rA.A09;
                return new C5W2(c113905Vz);
            case 9:
            case 14:
                Object obj = (Drawable) this.A00;
                if (obj instanceof C85K) {
                    C170637xv c170637xv = (C170637xv) ((C85K) obj);
                    C144736pJ c144736pJ = c170637xv.A06;
                    String str = c170637xv.A07;
                    C170657xx c170657xx = c170637xv.A05;
                    C24750yX.A0G(str, 0);
                    C24750yX.A0G(c170657xx, 1);
                    C4B1 c4b1 = c144736pJ.A05;
                    Set<C170757y8> setAWR = c4b1.AWR(str);
                    C24750yX.A0C(setAWR);
                    for (C170757y8 c170757y8 : setAWR) {
                        if (C24750yX.areEqual(c170757y8.A01, c170657xx)) {
                            c4b1.remove(str, c170757y8);
                        }
                    }
                    throw new NoSuchElementException(AbstractC22351AkC.A00(5));
                }
                return C0Es.A00;
            case 10:
                C1075453g c1075453g = (C1075453g) this.A00;
                AbstractC42311tU.A00();
                Timer timer = (Timer) c1075453g.A00;
                if (timer != null) {
                    timer.cancel();
                }
                return C0Es.A00;
            case 11:
                return Boolean.valueOf(!AnonymousClass001.A1O(((AbstractC187088rA) ((C9OL) this.A00).A03).A08.length()));
            case 12:
                C9OL c9ol = (C9OL) this.A00;
                InterfaceC164647mX interfaceC164647mX2 = c9ol.A03;
                if (interfaceC164647mX2 instanceof C5WZ) {
                    C5WZ c5wz = (C5WZ) interfaceC164647mX2;
                    if (!c5wz.A01.isEmpty()) {
                        Photo photoA08 = c5wz.A08();
                        if (photoA08 == null) {
                            throw AnonymousClass001.A0O();
                        }
                        InterfaceC22192AhL interfaceC22192AhL = c9ol.A05;
                        if (interfaceC22192AhL != null) {
                            AbstractC187088rA abstractC187088rA2 = (AbstractC187088rA) interfaceC164647mX2;
                            interfaceC22192AhL.Bj7(photoA08, Long.valueOf(abstractC187088rA2.A02), abstractC187088rA2.A08, abstractC187088rA2.A0A, abstractC187088rA2.A0F);
                        }
                    }
                }
                return AbstractC165627oS.A0S(33);
            case 13:
                return A02(this);
            case 15:
                AbstractC272018e.A05(68696);
                return ((C196329Nb) this.A00).A04.A09;
            case 16:
                C146146rz c146146rz = ((C196329Nb) this.A00).A04;
                String str2 = c146146rz.A0A;
                String str3 = c146146rz.A0B;
                AbstractC272018e.A05(68696);
                C51162Od c51162Od = new C51162Od();
                c51162Od.A02(str2);
                if (str3 != null) {
                    try {
                        uriA04 = C0C4.A04(str3);
                    } catch (SecurityException | UnsupportedOperationException unused) {
                    }
                    if (uriA04 == null) {
                        uriA04 = Uri.EMPTY;
                    }
                }
                c51162Od.A01 = uriA04;
                return c51162Od.A00();
            case 17:
                C21450ANe.A01((C21450ANe) this.A00);
                return C0Es.A00;
            case 18:
            case 20:
            case 24:
            case 26:
            default:
                AbstractC42831uN.A04(null, (C4D0) this.A00);
                return C0Es.A00;
            case 19:
                linkedHashMap = new LinkedHashMap();
                C188308uH c188308uH = (C188308uH) this.A00;
                for (Photo photo : c188308uH.A0K) {
                    if (c188308uH.A0A != null) {
                        C24750yX.A0G(photo, 0);
                        String str4 = photo.A0G;
                        LruCache lruCache = C0C4.A00;
                        Uri uri = Uri.parse(str4);
                        C24750yX.A0C(uri);
                        long jA00 = C66I.A00(uri);
                        if (jA00 != -1) {
                            linkedHashMap.put(Long.valueOf(jA00), photo);
                        }
                    }
                }
                return linkedHashMap;
            case 21:
                return A03(this);
            case 22:
                C10700Qz c10700Qz = new C10700Qz();
                C10700Qz c10700Qz2 = new C10700Qz();
                C0BN c0bn = new C0BN();
                ((C190398xt) this.A00).A09.forEach(new C50217OHc(new C22608AoS(39, c10700Qz, c10700Qz2, c0bn), 1));
                if (c0bn.element) {
                    return Float.valueOf(c10700Qz.element / c10700Qz2.element);
                }
                return null;
            case 23:
                C189378w3 c189378w3 = (C189378w3) this.A00;
                return new C189398w5(c189378w3.A05, c189378w3.A08, c189378w3.A09, c189378w3.A0A, c189378w3.A0B, c189378w3.A0J, c189378w3.A0K, c189378w3.A0M, c189378w3.A01, c189378w3.A00, c189378w3.A0O);
            case 25:
                C43081up c43081upA01 = AbstractC42831uN.A01();
                C189418w7 c189418w7 = (C189418w7) this.A00;
                Long l = c189418w7.A0D;
                if (l != null && c189418w7.A0J != null && (interfaceC22180Ah9 = c189418w7.A05) != null && (interfaceC17500kWB3X = interfaceC22180Ah9.B3X(l.longValue())) != null) {
                    C0B1.A03(c43081upA01, new AnonymousClass189((Function2) new C36497HVq(c189418w7, null, 6), interfaceC17500kWB3X, 4));
                }
                return new C2JO(new C187728sQ(c43081upA01, 24));
            case 27:
                float[] fArr = new float[8];
                C18Q.A0b(fArr, AbstractC165627oS.A04(((C479229a) this.A00).A06.A0C));
                return fArr;
            case 28:
                Display defaultDisplay = ((WindowManager) C273418w.A0D(((C189158vg) this.A00).A01)).getDefaultDisplay();
                C24750yX.A0C(defaultDisplay);
                Point point = new Point();
                defaultDisplay.getRealSize(point);
                int i2 = point.x;
                int i3 = point.y;
                if (i2 <= i3) {
                    return point;
                }
                point.set(i3, i2);
                return point;
            case 29:
            case 30:
                Point point2 = (Point) ((C189158vg) this.A00).A02.getValue();
                int iMax = Math.max(point2.x, point2.y);
                i = AppLinksTransportProvider.DATAX_OUTGOING_MTU;
                if (iMax > 960) {
                    i = EditorInfoCompat.MEMORY_EFFICIENT_TEXT_LENGTH;
                }
                return Integer.valueOf(i);
            case 31:
                context = ((C189158vg) this.A00).A00;
                num = C0RG.A0C;
                return Integer.valueOf(C0CS.A00(context, 2 - num.intValue() != 0 ? 320 : 280));
            case 32:
                context = ((C189158vg) this.A00).A00;
                num = C0RG.A0Y;
                return Integer.valueOf(C0CS.A00(context, 2 - num.intValue() != 0 ? 320 : 280));
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogo /* 33 */:
                context = ((C189158vg) this.A00).A00;
                num = C0RG.A0N;
                return Integer.valueOf(C0CS.A00(context, 2 - num.intValue() != 0 ? 320 : 280));
            case 34:
                C196489Nr c196489Nr = (C196489Nr) this.A00;
                return c196489Nr.A04.Aas(c196489Nr.A07, c196489Nr.A0A, 255);
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginBottom /* 35 */:
                LottieAnimationView lottieAnimationView = (LottieAnimationView) this.A00;
                lottieAnimationView.A04();
                lottieAnimationView.setImageResource(0);
                return C0Es.A00;
            case 36:
                return new C21433AMn(((C188748v0) this.A00).A00);
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginRight /* 37 */:
                C188748v0 c188748v0 = (C188748v0) this.A00;
                return new C188768v2(AbstractC148466w3.A00(c188748v0.A01, c188748v0.A0A), c188748v0.A03, c188748v0.A04, c188748v0.A05, c188748v0.A06, c188748v0.A07, c188748v0.A08, c188748v0.A09, c188748v0.A0B);
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginTop /* 38 */:
                LifecycleOwner lifecycleOwner = ((AN6) this.A00).A00;
                if (lifecycleOwner != null) {
                    return new C21428AMi(lifecycleOwner);
                }
                return null;
            case C0424R.styleable.mapbox_MapView_mapbox_uiQuickZoomGestures /* 39 */:
                AN6 an6 = (AN6) this.A00;
                return new AN0(an6.A02, an6.A03, an6.A04, an6.A05);
            case C0424R.styleable.mapbox_MapView_mapbox_uiRotateGestures /* 40 */:
                C9OV c9ov = (C9OV) this.A00;
                CharSequence charSequence = c9ov.A04;
                if (charSequence == null || (objValueOf = SpannableString.valueOf(charSequence)) == null) {
                    AbstractC187958sr abstractC187958sr = c9ov.A03;
                    if (abstractC187958sr != null) {
                        AbstractC187088rA abstractC187088rAA01 = abstractC187958sr.A01(c9ov.A01, c9ov.A02);
                        if (abstractC187088rAA01 != null) {
                            C130956Dz c130956DzA04 = AbstractC187088rA.A04(abstractC187088rAA01);
                            if (c130956DzA04 != null) {
                                objValueOf = c130956DzA04.A00;
                                break;
                            }
                        }
                    }
                    return SpannableString.valueOf(c9ov.A02.A03);
                }
                return objValueOf;
            case C0424R.styleable.mapbox_MapView_mapbox_uiScrollGestures /* 41 */:
                return Boolean.valueOf(((AbstractC187088rA) this.A00).A0F);
            case C0424R.styleable.mapbox_MapView_mapbox_uiTiltGestures /* 42 */:
                C188218tu c188218tu = (C188218tu) this.A00;
                linkedHashMap = c188218tu.A07;
                if (linkedHashMap == 0) {
                    return A01(c188218tu);
                }
                return linkedHashMap;
            case C0424R.styleable.mapbox_MapView_mapbox_uiZoomGestures /* 43 */:
                C196529Nv c196529Nv = (C196529Nv) this.A00;
                C113945We c113945We = c196529Nv.A0A;
                Uri uri2 = c113945We.A00.A0C;
                if (uri2 == null) {
                    return null;
                }
                String strA18 = AbstractC165607oQ.A18(c196529Nv.A04, uri2.toString());
                Uri uriA042 = null;
                try {
                    uriA042 = C0C4.A04(c196529Nv.A09.AWc(c113945We.A04, strA18, c113945We.A0A));
                } catch (SecurityException | UnsupportedOperationException unused2) {
                }
                C24750yX.A0C(uriA042);
                return uriA042;
            case 44:
                return C18N.A0g();
            case 45:
                C196529Nv c196529Nv2 = (C196529Nv) this.A00;
                return Boolean.valueOf(C188178tp.A03(c196529Nv2.A04, c196529Nv2.A0A.A00));
            case 46:
                C196529Nv c196529Nv3 = (C196529Nv) this.A00;
                FbUserSession fbUserSession = c196529Nv3.A00;
                C113945We c113945We2 = c196529Nv3.A0A;
                C140766iF c140766iF = c196529Nv3.A0E;
                C6BA c6ba = c196529Nv3.A04;
                EnumC132026Jf enumC132026Jf = c196529Nv3.A05;
                boolean z2 = c196529Nv3.A0H;
                C24750yX.A0G(fbUserSession, 0);
                C18P.A1J(c113945We2, c6ba);
                VideoAttachment videoAttachment = c113945We2.A00;
                Boolean boolValueOf = Boolean.valueOf(c113945We2.A0F);
                String str5 = c113945We2.A0A;
                if (str5 != null) {
                    z = str5.length() == 0;
                }
                return C188168to.A00(c6ba, enumC132026Jf, videoAttachment, c140766iF, boolValueOf, Boolean.valueOf(!z), false, z2);
            case 47:
                return A04(this);
            case ReportFieldString.DEFAULT_STRING_FIELD_LENGTH /* 48 */:
                C24162BbL c24162BbL = (C24162BbL) this.A00;
                return new C38573IQp(c24162BbL.A00, c24162BbL.A01);
            case 49:
                C24310Bdj c24310Bdj = (C24310Bdj) this.A00;
                return new IRO(c24310Bdj.A01, c24310Bdj.A00, c24310Bdj.A02);
        }
    }
}
