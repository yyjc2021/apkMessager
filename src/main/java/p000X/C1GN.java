package p000X;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.XmlResourceParser;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.inject.FbInjector;
import com.facebook.orca.R;
import com.facebook.resources.impl.StringResourcesFetcher;
import com.facebook.resources.impl.logger.DrawableCounterLogger;
import com.google.common.util.concurrent.SettableFuture;
import dalvik.annotation.optimization.NeverInline;
import java.io.ByteArrayInputStream;
import java.io.InputStream;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.Arrays;
import java.util.IllegalFormatException;
import java.util.Locale;
import java.util.concurrent.Executor;
import redex.C$StoreFenceHelper;

/* renamed from: X.1GN */
/* loaded from: classes2.dex */
public final class C1GN extends HT1 {
    public boolean A00;
    public final C0M4 A01;
    public final C0M4 A02;
    public final C0M4 A03;
    public final C0M4 A04;
    public final C0M4 A05;
    public final C0M4 A06;

    public C1GN(Context context, Resources resources, C0M4 c0m4, C0M4 c0m42, C0M4 c0m43, C0M4 c0m44, C0M4 c0m45) {
        super(resources);
        this.A05 = c0m4;
        this.A02 = c0m42;
        this.A06 = c0m43;
        this.A03 = c0m44;
        this.A04 = c0m45;
        C24750yX.A0G(context, 0);
        this.A00 = C16320gt.A01(context).A8Z;
        if (C16320gt.A01(context).AAj) {
            try {
                C4CJ c4cjA01 = A01();
                C18O.A1K(context, 0, resources);
                if (C16320gt.A01(context).A9M) {
                    synchronized (c4cjA01) {
                        C4CJ.A00(context, resources, this, c4cjA01);
                    }
                } else {
                    C4CJ.A00(context, resources, this, c4cjA01);
                }
            } catch (Exception e) {
                C18960nH.A05(C1GN.class, "Failed to synchronize FbResources", e);
            }
        }
        c0m44.get();
        C1GS c1gs = (C1GS) c0m44.get();
        SettableFuture settableFuture = ((C1Ct) c0m42.get()).A0D;
        C24750yX.A0G(settableFuture, 0);
        C1E6.A0E(new C62922t0(c1gs, 0), settableFuture, (Executor) c1gs.A02.A00.get());
        this.A01 = new C056602h(new InterfaceC12750aj() { // from class: X.1Ge
            public final /* synthetic */ Context A00;
            public final /* synthetic */ Resources A01;
            public final /* synthetic */ C1GN A02;

            public C28771Ge(Context context2, Resources resources2, C1GN this) {
                c1gn = this;
                context = context2;
                resources = resources2;
            }

            @Override // p000X.InterfaceC12750aj
            public /* bridge */ /* synthetic */ Object get() {
                return new Object(context.getApplicationContext(), resources, new C28801Gh()) { // from class: X.1Gj
                    public final C28841Gl A00;
                    public final Context A01;
                    public final Resources A02;
                    public final C28801Gh A03;

                    @NeverInline
                    public C28821Gj(Context context2, Resources resources2, C28801Gh c28801Gh) {
                        C18P.A1I(context2, resources2);
                        this.A01 = context2;
                        this.A02 = resources2;
                        this.A03 = c28801Gh;
                        this.A00 = AbstractC28831Gk.A00(context2);
                    }
                };
            }
        });
    }

    private ColorDrawable A00(FbUserSession fbUserSession, int i) {
        ColorDrawable colorDrawable;
        DrawableCounterLogger drawableCounterLogger = (DrawableCounterLogger) this.A04.get();
        C24750yX.A0G(fbUserSession, 0);
        if (i != 0 && ((Boolean) AbstractC272018e.A05(65642)).booleanValue()) {
            synchronized (drawableCounterLogger.A06) {
                C56332fO c56332fO = drawableCounterLogger.A01;
                if (c56332fO == null) {
                    c56332fO = new C56332fO(C18O.A0A(AbstractC187008qz.A00(), "android_asset_usage"), 2);
                    drawableCounterLogger.A01 = c56332fO;
                }
                C24750yX.A0F(c56332fO);
                if (C0JZ.A00(c56332fO)) {
                    C56022ep c56022ep = (C56022ep) ((C2TX) C273418w.A0D(drawableCounterLogger.A04)).A00().orNull();
                    C70113Ji c70113Ji = new C70113Ji(c56022ep == null ? null : c56022ep.toString(), i);
                    if (drawableCounterLogger.A02.containsKey(c70113Ji)) {
                        Object obj = drawableCounterLogger.A02.get(c70113Ji);
                        C24750yX.A0F(obj);
                        C18N.A1N(c70113Ji, drawableCounterLogger.A02, AnonymousClass001.A01(obj) + 1);
                    } else {
                        C18N.A1N(c70113Ji, drawableCounterLogger.A02, 1);
                    }
                    drawableCounterLogger.A00++;
                    DrawableCounterLogger.A00(drawableCounterLogger);
                } else {
                    drawableCounterLogger.A01 = null;
                }
            }
        }
        int i2 = 0;
        while (true) {
            int[] iArr = AbstractC42221tH.A00;
            if (i2 >= 2) {
                colorDrawable = null;
                break;
            }
            if (iArr[i2] == i) {
                colorDrawable = new ColorDrawable(0);
                break;
            }
            i2++;
        }
        if (colorDrawable == null) {
            return null;
        }
        return colorDrawable;
    }

    public static final C4CJ A01() throws NoSuchFieldException, NoSuchMethodException, ClassNotFoundException, SecurityException {
        C4CJ c4cj = C4CJ.A04;
        if (c4cj != null) {
            return c4cj;
        }
        Class<?> cls = Class.forName("android.content.res.ResourcesImpl");
        Method declaredMethod = Resources.class.getDeclaredMethod("getImpl", null);
        declaredMethod.setAccessible(true);
        Method declaredMethod2 = Resources.class.getDeclaredMethod("setImpl", cls);
        declaredMethod2.setAccessible(true);
        Class<?> cls2 = Class.forName("android.app.ResourcesManager");
        Method declaredMethod3 = cls2.getDeclaredMethod("getInstance", null);
        declaredMethod3.setAccessible(true);
        Field declaredField = cls2.getDeclaredField("mResourceReferences");
        declaredField.setAccessible(true);
        C4CJ c4cj2 = new C4CJ();
        c4cj2.A02 = declaredMethod;
        c4cj2.A03 = declaredMethod2;
        c4cj2.A01 = declaredMethod3;
        c4cj2.A00 = declaredField;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        C4CJ.A04 = c4cj2;
        return c4cj2;
    }

    @Override // p000X.HT1
    public C1GN A05(Context context) {
        return new C1GN(context, context.getResources(), this.A05, this.A02, this.A06, this.A03, this.A04);
    }

    @Override // p000X.HT1
    public void A06(Locale locale) {
        super.A06(locale);
        ((C1Ct) this.A02.get()).A02();
    }

    @Override // android.content.res.Resources
    public Drawable getDrawable(int i) {
        C02M.A05("Resources.getDrawable", -96175841);
        try {
            InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) AbstractC272018e.A08(FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02, null, 65552);
            FbUserSession fbUserSession = C19p.A07;
            Drawable drawableA00 = A00(C1BN.A06(interfaceC90234Iy), i);
            if (drawableA00 == null) {
                drawableA00 = super.getDrawable(i);
            }
            C02M.A00(-918944036);
            return drawableA00;
        } catch (Throwable th) {
            C02M.A00(-2101061534);
            throw th;
        }
    }

    @Override // android.content.res.Resources
    public Drawable getDrawableForDensity(int i, int i2, Resources.Theme theme) {
        if (!this.A00) {
            return super.getDrawableForDensity(i, i2, theme);
        }
        C02M.A05("Resources.getDrawable_forDensity", -734885755);
        try {
            Drawable drawableA00 = A00(C1BN.A04(FbInjector.A00()), i);
            if (drawableA00 == null) {
                drawableA00 = super.getDrawableForDensity(i, i2, theme);
            }
            C02M.A00(-1075961278);
            return drawableA00;
        } catch (Throwable th) {
            C02M.A00(107082681);
            throw th;
        }
    }

    @Override // android.content.res.Resources
    public XmlResourceParser getLayout(int i) {
        try {
            C02M.A05("DownloadedFbResources::getLayout", 1809651211);
            this.A01.get();
            XmlResourceParser layout = super.getLayout(i);
            C02M.A00(-1312736757);
            return layout;
        } catch (Throwable th) {
            C02M.A00(-1128610304);
            throw th;
        }
    }

    @Override // android.content.res.Resources
    public String getQuantityString(int i, int i2) {
        return getQuantityText(i, i2).toString();
    }

    @Override // android.content.res.Resources
    public CharSequence getQuantityText(int i, int i2) throws Resources.NotFoundException {
        if (i == 0) {
            throw new Resources.NotFoundException("Resource id 0x0 requested, this probably means a string resource is missing");
        }
        int iCharAt = super.A02(i2).charAt(0) - '0';
        if (iCharAt >= 0) {
            EnumC94264b6[] enumC94264b6Arr = EnumC94264b6.A00;
            if (iCharAt < 6) {
                EnumC94264b6 enumC94264b6 = enumC94264b6Arr[iCharAt];
                StringResourcesFetcher stringResourcesFetcher = (StringResourcesFetcher) this.A06.get();
                if (((-65536) & i) != R.plurals._name_removed__res_0x7f120000) {
                    return ((Resources) stringResourcesFetcher.A01.get()).getQuantityString(i, i2);
                }
                int iA00 = StringResourcesFetcher.A00(stringResourcesFetcher);
                C1Ct c1Ct = (C1Ct) stringResourcesFetcher.A03.get();
                C1Ct.A01(c1Ct, "getActiveResources");
                C32821ap c32821ap = new C32821ap(c1Ct);
                while (c32821ap.hasNext()) {
                    C1G3 c1g3 = (C1G3) c32821ap.next();
                    if (c1g3 != null) {
                        try {
                            String strA01 = c1g3.A01(enumC94264b6, i, iA00, i2);
                            if (strA01 != null) {
                                return strA01;
                            }
                        } catch (IndexOutOfBoundsException e) {
                            C18960nH.A0H("i18n_StringResourcesFetcher", AbstractC10760Rg.A0J(iA00, "IndexOutOfBoundsException: (ID #0x", Integer.toHexString(i), ", gender : ", ")"), e);
                        }
                    }
                }
                try {
                    String quantityString = ((Resources) stringResourcesFetcher.A01.get()).getQuantityString(i, i2);
                    ((C4DJ) stringResourcesFetcher.A02.get()).Bf8(i, iA00, i2, "arsc");
                    return quantityString;
                } catch (Resources.NotFoundException e2) {
                    ((C4DJ) stringResourcesFetcher.A02.get()).Bf8(i, iA00, i2, "not_found_error");
                    throw e2;
                }
            }
        }
        throw AnonymousClass001.A0T("Requesting a PluralCategory that does not exists");
    }

    @Override // android.content.res.Resources
    public String getString(int i) {
        return getText(i).toString();
    }

    @Override // android.content.res.Resources
    public String[] getStringArray(int i) throws Resources.NotFoundException {
        if (i == 0) {
            throw new Resources.NotFoundException("Resource id 0x0 requested, this probably means a string resource is missing");
        }
        StringResourcesFetcher stringResourcesFetcher = (StringResourcesFetcher) this.A06.get();
        if (((-16777216) & i) != 2130706432) {
            return ((Resources) stringResourcesFetcher.A01.get()).getStringArray(i);
        }
        int iA00 = StringResourcesFetcher.A00(stringResourcesFetcher);
        C1Ct c1Ct = (C1Ct) stringResourcesFetcher.A03.get();
        C1Ct.A01(c1Ct, "getActiveResources");
        C32821ap c32821ap = new C32821ap(c1Ct);
        while (c32821ap.hasNext()) {
            C1G3 c1g3 = (C1G3) c32821ap.next();
            if (c1g3 != null) {
                try {
                    String[] strArrA02 = c1g3.A02(i, iA00);
                    if (strArrA02 != null) {
                        return strArrA02;
                    }
                } catch (IndexOutOfBoundsException e) {
                    C18960nH.A0H("i18n_StringResourcesFetcher", AbstractC10760Rg.A0J(iA00, "IndexOutOfBoundsException: (ID #0x", Integer.toHexString(i), ", gender : ", ")"), e);
                }
            }
        }
        try {
            String[] stringArray = ((Resources) stringResourcesFetcher.A01.get()).getStringArray(i);
            ((C4DJ) stringResourcesFetcher.A02.get()).BfA(i, iA00, "arsc");
            return stringArray;
        } catch (Resources.NotFoundException e2) {
            ((C4DJ) stringResourcesFetcher.A02.get()).BfA(i, iA00, "not_found_error");
            throw e2;
        }
    }

    @Override // android.content.res.Resources
    public CharSequence getText(int i) {
        if (i != 0) {
            return ((StringResourcesFetcher) this.A06.get()).A01(i);
        }
        throw new Resources.NotFoundException("Resource id 0x0 requested, this probably means a string resource is missing");
    }

    @Override // android.content.res.Resources
    public CharSequence[] getTextArray(int i) {
        return getStringArray(i);
    }

    @Override // android.content.res.Resources
    public InputStream openRawResource(int i) {
        int[] iArr = ((C1GS) this.A03.get()).A00;
        if (iArr == null || Arrays.binarySearch(iArr, i) < 0) {
            return super.openRawResource(i);
        }
        byte[] bytes = AbstractC10760Rg.A0V("CD_", i).getBytes(AnonymousClass062.A05);
        C24750yX.A0C(bytes);
        return new ByteArrayInputStream(bytes);
    }

    @Override // android.content.res.Resources
    public Drawable getDrawable(int i, Resources.Theme theme) {
        Context contextA00;
        C02M.A05("Resources.getDrawable_withTheme", -1394909793);
        try {
            if (FbInjector.A02 == null) {
                contextA00 = FbInjector.A00();
            } else {
                contextA00 = FbInjector.A02;
            }
            InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) AbstractC272018e.A08(contextA00, null, 65552);
            FbUserSession fbUserSession = C19p.A07;
            Drawable drawableA00 = A00(C1BN.A06(interfaceC90234Iy), i);
            if (drawableA00 == null) {
                drawableA00 = super.getDrawable(i, theme);
            }
            C02M.A00(1432549323);
            return drawableA00;
        } catch (Throwable th) {
            C02M.A00(-821438232);
            throw th;
        }
    }

    @Override // android.content.res.Resources
    public String getQuantityString(int i, int i2, Object... objArr) {
        String string = getQuantityText(i, i2).toString();
        try {
            C1Ct c1Ct = (C1Ct) this.A02.get();
            C1Ct.A01(c1Ct, "getLocale");
            return String.format(c1Ct.A0F, string, objArr);
        } catch (IllegalFormatException e) {
            StringBuilder sbA0k = AnonymousClass001.A0k();
            sbA0k.append("IllegalFormat: (ID #0x");
            C18N.A1Q(sbA0k, i);
            sbA0k.append(" : ");
            sbA0k.append(i2);
            throw C18N.A0r(C18P.A0n(") ", string, sbA0k), e);
        }
    }

    @Override // android.content.res.Resources
    public String getString(int i, Object... objArr) {
        String string = getText(i).toString();
        C1Ct c1Ct = (C1Ct) this.A02.get();
        C1Ct.A01(c1Ct, "getLocale");
        return String.format(c1Ct.A0F, string, objArr);
    }

    @Override // android.content.res.Resources
    public CharSequence getText(int i, CharSequence charSequence) {
        String strA01;
        if (i != 0 && (strA01 = ((StringResourcesFetcher) this.A06.get()).A01(i)) != null) {
            return strA01;
        }
        return charSequence;
    }
}
