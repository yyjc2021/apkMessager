package p000X;

import android.app.Activity;
import android.content.Context;
import android.content.pm.PackageItemInfo;
import android.content.pm.PackageManager;
import android.content.pm.Signature;
import android.os.Build;
import android.os.Bundle;
import android.util.Base64;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Set;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;
import org.xmlpull.v1.XmlPullParserFactory;
import redex.C$StoreFenceHelper;

/* renamed from: X.2oh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C60452oh implements InterfaceC75473d7 {
    public final InterfaceC76073eS A00;
    public final InterfaceC76073eS A01;
    public final InterfaceC76073eS A02;
    public final InterfaceC76073eS A03;
    public final InterfaceC76073eS A04;
    public final InterfaceC76073eS A05;
    public final InterfaceC76073eS A06;
    public final InterfaceC76073eS A07;
    public final InterfaceC76073eS A08;
    public final InterfaceC76073eS A09;
    public final InterfaceC76073eS A0A;
    public final C60452oh A0B = this;

    public /* synthetic */ C60452oh(final C60442og c60442og) {
        final C60462oi c60462oi = new C60462oi(c60442og);
        this.A01 = c60462oi;
        final C60482ok c60482ok = new C60482ok(new InterfaceC76073eS(c60462oi) { // from class: X.2oj
            public final InterfaceC76073eS A00;

            {
                this.A00 = c60462oi;
            }

            @Override // p000X.InterfaceC76073eS
            public final /* bridge */ /* synthetic */ Object DNX() throws NoSuchAlgorithmException {
                int length;
                String strEncodeToString;
                Context context = ((C60462oi) this.A00).A00.A00;
                if (context == null) {
                    throw AnonymousClass001.A0R("Cannot return null from a non-@Nullable @Provides method");
                }
                C60612ox c60612ox = C60602ow.A02;
                context.getPackageName();
                C60602ow c60602ow = new C60602ow();
                int i = 0;
                try {
                    if (context.getPackageManager().getApplicationInfo("com.android.vending", 0).enabled) {
                        Signature[] signatureArr = context.getPackageManager().getPackageInfo("com.android.vending", 64).signatures;
                        if (signatureArr == null || (length = signatureArr.length) == 0) {
                            AbstractC69293Fe.A00.A04(AbstractC44809L6o.A00(260), new Object[0]);
                            return c60602ow;
                        }
                        do {
                            byte[] byteArray = signatureArr[i].toByteArray();
                            try {
                                MessageDigest messageDigest = MessageDigest.getInstance("SHA-256");
                                messageDigest.update(byteArray);
                                strEncodeToString = Base64.encodeToString(messageDigest.digest(), 11);
                            } catch (NoSuchAlgorithmException unused) {
                                strEncodeToString = "";
                            }
                            if (!"8P1sW0EPJcslw7UzRsiXL64w-O50Ed-RBICtay1g24M".equals(strEncodeToString)) {
                                String str = Build.TAGS;
                                if ((!str.contains("dev-keys") && !str.contains("test-keys")) || !"GXWy8XF3vIml3_MfnmSmyuKBpT3B0dWbHRR_4cgq-gA".equals(strEncodeToString)) {
                                    i++;
                                }
                            }
                            Context applicationContext = context.getApplicationContext();
                            if (applicationContext != null) {
                                context = applicationContext;
                            }
                            c60602ow.A00 = new C60632oz(context, C60602ow.A01, C60602ow.A02, C60622oy.A00);
                            return c60602ow;
                        } while (i < length);
                    }
                } catch (PackageManager.NameNotFoundException unused2) {
                }
                return c60602ow;
            }
        });
        this.A02 = c60482ok;
        final C60482ok c60482ok2 = new C60482ok(new InterfaceC76073eS(c60442og) { // from class: X.2ol
            public final C60442og A00;

            {
                this.A00 = c60442og;
            }

            @Override // p000X.InterfaceC76073eS
            public final /* synthetic */ Object DNX() {
                C60652p1 c60652p1;
                Context context = this.A00.A00;
                synchronized (C60652p1.class) {
                    c60652p1 = C60652p1.A08;
                    if (c60652p1 == null) {
                        c60652p1 = new C60652p1(context, EnumC60662p2.A02);
                        C60652p1.A08 = c60652p1;
                    }
                }
                return c60652p1;
            }
        });
        this.A03 = c60482ok2;
        final C60482ok c60482ok3 = new C60482ok(new InterfaceC76073eS(c60462oi) { // from class: X.2om
            public final InterfaceC76073eS A00;

            {
                this.A00 = c60462oi;
            }

            @Override // p000X.InterfaceC76073eS
            public final /* bridge */ /* synthetic */ Object DNX() {
                Context context = ((C60462oi) this.A00).A00.A00;
                if (context != null) {
                    return new C60672p3(context);
                }
                throw AnonymousClass001.A0R("Cannot return null from a non-@Nullable @Provides method");
            }
        });
        this.A04 = c60482ok3;
        final C60482ok c60482ok4 = new C60482ok(new InterfaceC76073eS(c60462oi) { // from class: X.2on
            public final InterfaceC76073eS A00;

            {
                this.A00 = c60462oi;
            }

            @Override // p000X.InterfaceC76073eS
            public final /* bridge */ /* synthetic */ Object DNX() {
                Context context = ((C60462oi) this.A00).A00.A00;
                if (context != null) {
                    return new C60682p4(context);
                }
                throw AnonymousClass001.A0R("Cannot return null from a non-@Nullable @Provides method");
            }
        });
        this.A05 = c60482ok4;
        final C60482ok c60482ok5 = new C60482ok(new InterfaceC76073eS(c60482ok, c60482ok2, c60482ok3, c60482ok4) { // from class: X.2oo
            public final InterfaceC76073eS A00;
            public final InterfaceC76073eS A01;
            public final InterfaceC76073eS A02;
            public final InterfaceC76073eS A03;

            {
                this.A00 = c60482ok;
                this.A01 = c60482ok2;
                this.A02 = c60482ok3;
                this.A03 = c60482ok4;
            }

            @Override // p000X.InterfaceC76073eS
            public final /* bridge */ /* synthetic */ Object DNX() {
                Object objDNX = this.A00.DNX();
                C60652p1 c60652p1 = (C60652p1) this.A01.DNX();
                return new C60692p5((C60602ow) objDNX, (C60682p4) this.A03.DNX(), (C60672p3) this.A02.DNX(), c60652p1);
            }
        });
        this.A06 = c60482ok5;
        final C60482ok c60482ok6 = new C60482ok(new InterfaceC76073eS(c60462oi) { // from class: X.2op
            public final InterfaceC76073eS A00;

            {
                this.A00 = c60462oi;
            }

            @Override // p000X.InterfaceC76073eS
            public final /* bridge */ /* synthetic */ Object DNX() {
                String string;
                Context context = ((C60462oi) this.A00).A00.A00;
                if (context == null) {
                    throw AnonymousClass001.A0R("Cannot return null from a non-@Nullable @Provides method");
                }
                try {
                    Bundle bundle = ((PackageItemInfo) context.getPackageManager().getApplicationInfo(context.getPackageName(), 128)).metaData;
                    if (bundle != null && (string = bundle.getString("local_testing_dir")) != null) {
                        return AnonymousClass001.A0F(context.getExternalFilesDir(null), string);
                    }
                } catch (PackageManager.NameNotFoundException unused) {
                }
                return null;
            }
        });
        this.A07 = c60482ok6;
        final InterfaceC76073eS interfaceC76073eS = new InterfaceC76073eS(c60482ok6) { // from class: X.2oq
            public final InterfaceC76073eS A00;

            {
                this.A00 = c60482ok6;
            }

            /* JADX WARN: Code restructure failed: missing block: B:124:?, code lost:
            
                throw new org.xmlpull.v1.XmlPullParserException(java.lang.String.format("'%s' element does not contain 'module'/'errorCode' attributes.", "split-install-error"), r3, null);
             */
            /* JADX WARN: Code restructure failed: missing block: B:128:?, code lost:
            
                throw p000X.AnonymousClass001.A0R("Null splitInstallErrorCodeByModule");
             */
            /* JADX WARN: Code restructure failed: missing block: B:68:0x0156, code lost:
            
                r0 = java.util.Collections.unmodifiableMap(r16);
             */
            /* JADX WARN: Code restructure failed: missing block: B:69:0x015a, code lost:
            
                if (r0 == null) goto L73;
             */
            /* JADX WARN: Code restructure failed: missing block: B:70:0x015c, code lost:
            
                r1 = new p000X.C37J();
                r1.A00 = r7;
                r1.A01 = r0;
                redex.C$StoreFenceHelper.DUMMY_VOLATILE = 0;
             */
            /* JADX WARN: Code restructure failed: missing block: B:71:0x0168, code lost:
            
                r2.close();
             */
            /* JADX WARN: Code restructure failed: missing block: B:72:0x016b, code lost:
            
                return r1;
             */
            @Override // p000X.InterfaceC76073eS
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public final /* bridge */ /* synthetic */ Object DNX() throws XmlPullParserException, IllegalAccessException, IOException, IllegalArgumentException, InvocationTargetException {
                File file = (File) this.A00.DNX();
                if (file == null) {
                    return null;
                }
                File fileA0F = AnonymousClass001.A0F(file, "local_testing_config.xml");
                if (fileA0F.exists()) {
                    try {
                        FileReader fileReader = new FileReader(fileA0F);
                        try {
                            XmlPullParser xmlPullParserNewPullParser = XmlPullParserFactory.newInstance().newPullParser();
                            xmlPullParserNewPullParser.setInput(fileReader);
                            AbstractC69313Fg abstractC69313Fg = AbstractC69313Fg.A00;
                            Integer numValueOf = null;
                            HashMap mapA0w = AnonymousClass001.A0w();
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            loop0: while (true) {
                                int next = xmlPullParserNewPullParser.next();
                                if (next == 3 || next == 1) {
                                    break;
                                }
                                if (xmlPullParserNewPullParser.getEventType() == 2) {
                                    if (!xmlPullParserNewPullParser.getName().equals("local-testing-config")) {
                                        throw new XmlPullParserException(String.format("Expected '%s' tag but found '%s'.", "local-testing-config", xmlPullParserNewPullParser.getName()), xmlPullParserNewPullParser, null);
                                    }
                                    while (true) {
                                        int next2 = xmlPullParserNewPullParser.next();
                                        if (next2 == 3 || next2 == 1) {
                                            break;
                                        }
                                        if (xmlPullParserNewPullParser.getEventType() == 2) {
                                            if (!xmlPullParserNewPullParser.getName().equals("split-install-errors")) {
                                                throw new XmlPullParserException(String.format("Expected '%s' tag but found '%s'.", "split-install-errors", xmlPullParserNewPullParser.getName()), xmlPullParserNewPullParser, null);
                                            }
                                            for (int i = 0; i < xmlPullParserNewPullParser.getAttributeCount(); i++) {
                                                if ("defaultErrorCode".equals(xmlPullParserNewPullParser.getAttributeName(i))) {
                                                    String attributeValue = xmlPullParserNewPullParser.getAttributeValue(i);
                                                    Integer num = (Integer) AbstractC47614MlJ.A02.get(attributeValue);
                                                    if (num == null) {
                                                        throw AnonymousClass001.A0L(String.valueOf(attributeValue).concat(" is unknown error."));
                                                    }
                                                    numValueOf = Integer.valueOf(num.intValue());
                                                }
                                            }
                                            while (true) {
                                                int next3 = xmlPullParserNewPullParser.next();
                                                if (next3 == 3 || next3 == 1) {
                                                    break;
                                                }
                                                if (xmlPullParserNewPullParser.getEventType() == 2) {
                                                    if (!xmlPullParserNewPullParser.getName().equals("split-install-error")) {
                                                        throw new XmlPullParserException(String.format("Expected '%s' tag but found '%s'.", "split-install-error", xmlPullParserNewPullParser.getName()), xmlPullParserNewPullParser, null);
                                                    }
                                                    String attributeValue2 = null;
                                                    String attributeValue3 = null;
                                                    for (int i2 = 0; i2 < xmlPullParserNewPullParser.getAttributeCount(); i2++) {
                                                        if ("module".equals(xmlPullParserNewPullParser.getAttributeName(i2))) {
                                                            attributeValue2 = xmlPullParserNewPullParser.getAttributeValue(i2);
                                                        }
                                                        if ("errorCode".equals(xmlPullParserNewPullParser.getAttributeName(i2))) {
                                                            attributeValue3 = xmlPullParserNewPullParser.getAttributeValue(i2);
                                                        }
                                                    }
                                                    if (attributeValue2 == null || attributeValue3 == null) {
                                                        break loop0;
                                                    }
                                                    Integer num2 = (Integer) AbstractC47614MlJ.A02.get(attributeValue3);
                                                    if (num2 == null) {
                                                        throw AnonymousClass001.A0L(String.valueOf(attributeValue3).concat(" is unknown error."));
                                                    }
                                                    mapA0w.put(attributeValue2, num2);
                                                    while (xmlPullParserNewPullParser.next() != 3) {
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        } catch (Throwable th) {
                            try {
                                fileReader.close();
                            } catch (Throwable th2) {
                                try {
                                    Throwable.class.getDeclaredMethod(AnonymousClass000.A00(286), Throwable.class).invoke(th, th2);
                                } catch (Exception unused) {
                                }
                            }
                            throw th;
                        }
                    } catch (IOException | RuntimeException | XmlPullParserException e) {
                        AbstractC69303Ff.A00.A04("%s can not be parsed, using default. Error: %s", "local_testing_config.xml", e.getMessage());
                    }
                }
                return AbstractC69313Fg.A00;
            }
        };
        this.A08 = interfaceC76073eS;
        final C60482ok c60482ok7 = new C60482ok(new InterfaceC76073eS(c60462oi, c60482ok6, c60482ok3, interfaceC76073eS) { // from class: X.2or
            public final InterfaceC76073eS A00;
            public final InterfaceC76073eS A01;
            public final InterfaceC76073eS A02;
            public final InterfaceC76073eS A03;

            {
                this.A00 = c60462oi;
                this.A01 = c60482ok6;
                this.A02 = c60482ok3;
                this.A03 = interfaceC76073eS;
            }

            @Override // p000X.InterfaceC76073eS
            public final /* bridge */ /* synthetic */ Object DNX() {
                Context context = ((C60462oi) this.A00).A00.A00;
                if (context == null) {
                    throw AnonymousClass001.A0R("Cannot return null from a non-@Nullable @Provides method");
                }
                File file = (File) this.A01.DNX();
                C60672p3 c60672p3 = (C60672p3) this.A02.DNX();
                C60482ok c60482ok8 = new C60482ok(this.A03);
                if (C3A6.A00 == null) {
                    ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(1, 1, 10L, TimeUnit.SECONDS, new LinkedBlockingQueue(), new ThreadFactoryC74173ag());
                    C3A6.A00 = threadPoolExecutor;
                    threadPoolExecutor.allowCoreThreadTimeOut(true);
                }
                ThreadPoolExecutor threadPoolExecutor2 = C3A6.A00;
                C68513Ak c68513Ak = new C68513Ak();
                c68513Ak.A00 = context;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                C70303Ki c70303Ki = C70303Ki.A00;
                C72493Uu c72493Uu = new C72493Uu();
                c72493Uu.A01 = AnonymousClass001.A09();
                c72493Uu.A0E = new AtomicReference();
                c72493Uu.A0A = Collections.synchronizedSet(AnonymousClass001.A0x());
                c72493Uu.A0B = Collections.synchronizedSet(AnonymousClass001.A0x());
                c72493Uu.A0D = new AtomicBoolean(false);
                c72493Uu.A00 = context;
                c72493Uu.A09 = file;
                c72493Uu.A08 = c60672p3;
                c72493Uu.A03 = c60482ok8;
                c72493Uu.A0C = threadPoolExecutor2;
                c72493Uu.A02 = c68513Ak;
                c72493Uu.A06 = c70303Ki;
                c72493Uu.A05 = new C3JD();
                c72493Uu.A04 = new C3JD();
                c72493Uu.A07 = EnumC60662p2.A02;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return c72493Uu;
            }
        });
        this.A09 = c60482ok7;
        final C60482ok c60482ok8 = new C60482ok(new InterfaceC76073eS(c60482ok5, c60482ok7, c60482ok6) { // from class: X.2os
            public final InterfaceC76073eS A00;
            public final InterfaceC76073eS A01;
            public final InterfaceC76073eS A02;

            {
                this.A00 = c60482ok5;
                this.A01 = c60482ok7;
                this.A02 = c60482ok6;
            }

            @Override // p000X.InterfaceC76073eS
            public final /* bridge */ /* synthetic */ Object DNX() {
                final InterfaceC76063eR interfaceC76063eR = (InterfaceC76063eR) this.A00;
                final InterfaceC76063eR interfaceC76063eR2 = (InterfaceC76063eR) this.A01;
                final InterfaceC76063eR interfaceC76063eR3 = (InterfaceC76063eR) this.A02;
                return new InterfaceC76513fS(interfaceC76063eR, interfaceC76063eR2, interfaceC76063eR3) { // from class: X.2ou
                    public final InterfaceC76063eR A00;
                    public final InterfaceC76063eR A01;
                    public final InterfaceC76063eR A02;

                    {
                        this.A00 = interfaceC76063eR;
                        this.A01 = interfaceC76063eR2;
                        this.A02 = interfaceC76063eR3;
                    }

                    private final InterfaceC76513fS A00() {
                        return (InterfaceC76513fS) (this.A02.DNX() != null ? this.A01 : this.A00).DNX();
                    }

                    @Override // p000X.InterfaceC76513fS
                    public final AnonymousClass416 AE9(int i) {
                        return A00().AE9(i);
                    }

                    @Override // p000X.InterfaceC76513fS
                    public final AnonymousClass416 ANR(List list) {
                        return A00().ANR(list);
                    }

                    @Override // p000X.InterfaceC76513fS
                    public final AnonymousClass416 ANS(List list) {
                        return A00().ANS(list);
                    }

                    @Override // p000X.InterfaceC76513fS
                    public final Set Atn() {
                        return A00().Atn();
                    }

                    @Override // p000X.InterfaceC76513fS
                    public final AnonymousClass416 BDP() {
                        return A00().BDP();
                    }

                    @Override // p000X.InterfaceC76513fS
                    public final void CmQ(InterfaceC76733fw interfaceC76733fw) {
                        A00().CmQ(interfaceC76733fw);
                    }

                    @Override // p000X.InterfaceC76513fS
                    public final boolean DBx(Activity activity, C3LD c3ld) {
                        return A00().DBx(activity, c3ld);
                    }

                    @Override // p000X.InterfaceC76513fS
                    public final AnonymousClass416 DCG(C68643Cd c68643Cd) {
                        return A00().DCG(c68643Cd);
                    }
                };
            }
        });
        this.A0A = c60482ok8;
        this.A00 = new C60482ok(new InterfaceC76073eS(c60482ok8, c60442og) { // from class: X.2ot
            public final InterfaceC76073eS A00;
            public final C60442og A01;

            {
                this.A01 = c60442og;
                this.A00 = c60482ok8;
            }

            @Override // p000X.InterfaceC76073eS
            public final /* bridge */ /* synthetic */ Object DNX() {
                Object objDNX = this.A00.DNX();
                if (objDNX != null) {
                    return objDNX;
                }
                throw AnonymousClass001.A0R("Cannot return null from a non-@Nullable @Provides method");
            }
        });
    }
}
