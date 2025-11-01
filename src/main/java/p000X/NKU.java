package p000X;

import android.content.Context;
import android.content.Intent;
import android.util.Log;
import com.google.android.gms.common.GooglePlayServicesUtil;
import java.lang.reflect.Method;
import redex.C$StoreFenceHelper;

/* loaded from: classes9.dex */
public final class NKU {
    public static String A00 = "0";
    public static C48737NPs A01;
    public static final L7F A03 = L7F.A00;
    public static final Object A02 = AnonymousClass001.A0S();

    @Deprecated
    public static void A00(Context context) throws C46470M7i {
        synchronized (A02) {
            try {
                if (A01 == null) {
                    C1ZW.A03(context, "Context must not be null");
                    ClassLoader classLoader = NKU.class.getClassLoader();
                    C1ZW.A02(classLoader);
                    try {
                        classLoader.loadClass("org.chromium.net.CronetEngine");
                        L7F l7f = A03;
                        GooglePlayServicesUtil.A02(context, 11925000);
                        try {
                            C48737NPs c48737NPsA05 = C48737NPs.A05(context, C48737NPs.A0A, "com.google.android.gms.cronet_dynamite");
                            try {
                                Class<?> clsLoadClass = c48737NPsA05.A00.getClassLoader().loadClass("org.chromium.net.impl.ImplVersion");
                                if (clsLoadClass.getClassLoader() == NKU.class.getClassLoader()) {
                                    Log.e("CronetProviderInstaller", "ImplVersion class is missing from Cronet module.");
                                    throw new MMB(8);
                                }
                                Method method = clsLoadClass.getMethod("getApiLevel", null);
                                Method method2 = clsLoadClass.getMethod("getCronetVersion", null);
                                Integer num = (Integer) method.invoke(null, null);
                                C1ZW.A02(num);
                                int iIntValue = num.intValue();
                                String str = (String) method2.invoke(null, null);
                                C1ZW.A02(str);
                                A00 = str;
                                if (3 > iIntValue) {
                                    Intent intentA06 = l7f.A06(context, "cr", 2);
                                    if (intentA06 == null) {
                                        Log.e("CronetProviderInstaller", "Unable to fetch error resolution intent");
                                        throw new MMB(2);
                                    }
                                    String str2 = A00;
                                    StringBuilder sbA0l = AnonymousClass001.A0l(C18O.A04(str2) + 174);
                                    sbA0l.append("Google Play Services update is required. The API Level of the client is ");
                                    sbA0l.append(3);
                                    sbA0l.append(". The API Level of the implementation is ");
                                    sbA0l.append(iIntValue);
                                    C46470M7i c46470M7i = new C46470M7i(C18P.A0n(". The Cronet implementation version is ", str2, sbA0l));
                                    ((AbstractC46693MLx) c46470M7i).zza = intentA06;
                                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                    c46470M7i.zza = 2;
                                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                    throw c46470M7i;
                                }
                                A01 = c48737NPsA05;
                            } catch (Exception e) {
                                Log.e("CronetProviderInstaller", "Unable to read Cronet version from the Cronet module ", e);
                                throw ((MMB) new MMB(8).initCause(e));
                            }
                        } catch (C46679MLh e2) {
                            Log.e("CronetProviderInstaller", "Unable to load Cronet module", e2);
                            throw ((MMB) new MMB(8).initCause(e2));
                        }
                    } catch (ClassNotFoundException e3) {
                        Log.e("CronetProviderInstaller", "Cronet API is not available. Have you included all required dependencies?");
                        throw ((MMB) new MMB(10).initCause(e3));
                    }
                }
            } catch (Throwable th) {
            }
        }
    }
}
