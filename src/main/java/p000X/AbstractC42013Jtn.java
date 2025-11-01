package p000X;

import android.app.Activity;
import android.content.ComponentName;
import android.content.Context;
import android.content.pm.PackageItemInfo;
import android.content.pm.PackageManager;
import android.content.res.Configuration;
import android.os.Build;
import android.os.Bundle;
import android.os.LocaleList;
import android.util.Log;
import android.util.Xml;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.appcompat.app.AppLocalesMetadataHolderService;
import androidx.appcompat.widget.ActionBarOverlayLayout;
import androidx.appcompat.widget.Toolbar;
import com.facebook.orca.R;
import com.facebook.wearable.common.comms.hera.shared.host.HeraHostSharedImplKt;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.lang.ref.WeakReference;
import java.util.ArrayDeque;
import java.util.Iterator;
import org.xmlpull.v1.XmlSerializer;
import redex.C$StoreFenceHelper;

/* renamed from: X.Jtn, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public abstract class AbstractC42013Jtn {
    public static ExecutorC43220Kb7 A00;
    public static C09460Kw A01;
    public static C09460Kw A02;
    public static Boolean A03;
    public static boolean A04;
    public static final C0SN A05;
    public static final Object A06;
    public static final Object A07;

    static {
        Kb5 kb5 = new Kb5();
        ExecutorC43220Kb7 executorC43220Kb7 = new ExecutorC43220Kb7();
        executorC43220Kb7.A00 = AnonymousClass001.A0S();
        executorC43220Kb7.A02 = new ArrayDeque();
        executorC43220Kb7.A03 = kb5;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        A00 = executorC43220Kb7;
        A05 = AbstractC93744aC.A0A();
        A06 = AnonymousClass001.A0S();
        A07 = AnonymousClass001.A0S();
    }

    public static Object A0E() {
        Context context;
        Iterator it = A05.iterator();
        while (it.hasNext()) {
            AbstractC42013Jtn abstractC42013Jtn = (AbstractC42013Jtn) AbstractC36438HSt.A0t(it);
            if (abstractC42013Jtn != null && (context = ((HZ0) abstractC42013Jtn).A0j) != null) {
                return context.getSystemService("locale");
            }
        }
        return null;
    }

    public static void A0F(final Context context) {
        if (A0I(context)) {
            if (Build.VERSION.SDK_INT >= 33) {
                if (A04) {
                    return;
                }
                A00.execute(new Runnable() { // from class: X.KQI
                    public static final String __redex_internal_original_name = "AppCompatDelegate$$ExternalSyntheticLambda0";

                    @Override // java.lang.Runnable
                    public final void run() {
                        AbstractC42013Jtn.A0G(context);
                    }
                });
                return;
            }
            synchronized (A07) {
                C09460Kw c09460Kw = A01;
                if (c09460Kw == null) {
                    C09460Kw c09460KwA00 = A02;
                    if (c09460KwA00 == null) {
                        c09460KwA00 = C09460Kw.A00(AbstractC41154Jd4.A00(context));
                        A02 = c09460KwA00;
                    }
                    if (!((C09730Mi) c09460KwA00.A00).A00.isEmpty()) {
                        A01 = A02;
                    }
                } else if (!c09460Kw.equals(A02)) {
                    C09460Kw c09460Kw2 = A01;
                    A02 = c09460Kw2;
                    String languageTags = ((C09730Mi) c09460Kw2.A00).A00.toLanguageTags();
                    synchronized (AbstractC41154Jd4.A00) {
                        if (languageTags.equals("")) {
                            context.deleteFile("androidx.appcompat.app.AppCompatDelegate.application_locales_record_file");
                        } else {
                            try {
                                FileOutputStream fileOutputStreamOpenFileOutput = context.openFileOutput("androidx.appcompat.app.AppCompatDelegate.application_locales_record_file", 0);
                                XmlSerializer xmlSerializerNewSerializer = Xml.newSerializer();
                                try {
                                    try {
                                        xmlSerializerNewSerializer.setOutput(fileOutputStreamOpenFileOutput, null);
                                        xmlSerializerNewSerializer.startDocument("UTF-8", true);
                                        xmlSerializerNewSerializer.startTag(null, "locales");
                                        xmlSerializerNewSerializer.attribute(null, "application_locales", languageTags);
                                        xmlSerializerNewSerializer.endTag(null, "locales");
                                        xmlSerializerNewSerializer.endDocument();
                                    } catch (Exception e) {
                                        Log.w("AppLocalesStorageHelper", "Storing App Locales : Failed to persist app-locales in storage ", e);
                                    }
                                    if (fileOutputStreamOpenFileOutput != null) {
                                        try {
                                            fileOutputStreamOpenFileOutput.close();
                                        } catch (IOException unused) {
                                        }
                                    }
                                } catch (Throwable th) {
                                    if (fileOutputStreamOpenFileOutput != null) {
                                        try {
                                            fileOutputStreamOpenFileOutput.close();
                                        } catch (IOException unused2) {
                                        }
                                    }
                                    throw th;
                                }
                            } catch (FileNotFoundException unused3) {
                                Log.w("AppLocalesStorageHelper", String.format("Storing App Locales : FileNotFoundException: Cannot open file %s for writing ", "androidx.appcompat.app.AppCompatDelegate.application_locales_record_file"));
                            }
                        }
                    }
                }
            }
        }
    }

    public static /* synthetic */ void A0G(Context context) {
        C09460Kw c09460Kw;
        if (Build.VERSION.SDK_INT >= 33) {
            ComponentName componentName = new ComponentName(context, "androidx.appcompat.app.AppLocalesMetadataHolderService");
            if (context.getPackageManager().getComponentEnabledSetting(componentName) != 1) {
                Object objA0E = A0E();
                if (objA0E != null) {
                    LocaleList localeListA00 = AbstractC40996JaT.A00(objA0E);
                    C09460Kw c09460Kw2 = C09460Kw.A01;
                    c09460Kw = new C09460Kw(new C09730Mi(localeListA00));
                } else {
                    c09460Kw = C09460Kw.A01;
                }
                if (((C09730Mi) c09460Kw.A00).A00.isEmpty()) {
                    String strA00 = AbstractC41154Jd4.A00(context);
                    Object systemService = context.getSystemService("locale");
                    if (systemService != null) {
                        AbstractC40996JaT.A01(LocaleList.forLanguageTags(strA00), systemService);
                    }
                }
                context.getPackageManager().setComponentEnabledSetting(componentName, 1, 1);
            }
        }
        A04 = true;
    }

    public static void A0H(AbstractC42013Jtn abstractC42013Jtn) {
        synchronized (A06) {
            Iterator it = A05.iterator();
            while (it.hasNext()) {
                AbstractC42013Jtn abstractC42013Jtn2 = (AbstractC42013Jtn) ((WeakReference) it.next()).get();
                if (abstractC42013Jtn2 == abstractC42013Jtn || abstractC42013Jtn2 == null) {
                    it.remove();
                }
            }
        }
    }

    public static boolean A0I(Context context) {
        if (A03 == null) {
            try {
                Bundle bundle = ((PackageItemInfo) context.getPackageManager().getServiceInfo(new ComponentName(context, (Class<?>) AppLocalesMetadataHolderService.class), HeraHostSharedImplKt.DEFAULT_RECV_VIDEO_INIT_HEIGHT)).metaData;
                if (bundle != null) {
                    A03 = Boolean.valueOf(bundle.getBoolean("autoStoreLocales"));
                }
            } catch (PackageManager.NameNotFoundException unused) {
                A03 = C18N.A0g();
            }
        }
        return A03.booleanValue();
    }

    public void A0J() {
        HZ0 hz0 = (HZ0) this;
        if (hz0.A0E != null) {
            HZ0.A0A(hz0);
            JB6 jb6 = hz0.A0E;
            if (jb6 instanceof C37354Hoc) {
                C37354Hoc c37354Hoc = (C37354Hoc) jb6;
                Toolbar toolbar = ((K27) c37354Hoc.A02).A09;
                Runnable runnable = c37354Hoc.A04;
                toolbar.removeCallbacks(runnable);
                toolbar.postOnAnimation(runnable);
                return;
            }
            hz0.A01 = (1 << 0) | hz0.A01;
            if (hz0.A0Y) {
                return;
            }
            hz0.A0A.getDecorView().postOnAnimation(hz0.A0m);
            hz0.A0Y = true;
        }
    }

    public void A0K() {
        HZ0 hz0 = (HZ0) this;
        if (hz0.A0X && hz0.A0d) {
            HZ0.A0A(hz0);
            JB6 jb6 = hz0.A0E;
            if (jb6 != null && (jb6 instanceof C37355Hod)) {
                C37355Hod c37355Hod = (C37355Hod) jb6;
                c37355Hod.A01.getResources().getBoolean(R.bool._name_removed__res_0x7f050000);
                ((K27) c37355Hod.A0B).A09.requestLayout();
            }
        }
        AnonymousClass525 anonymousClass525A01 = AnonymousClass525.A01();
        Context context = hz0.A0j;
        synchronized (anonymousClass525A01) {
            C1072551z c1072551z = anonymousClass525A01.A00;
            synchronized (c1072551z) {
                AnonymousClass033 anonymousClass033 = (AnonymousClass033) c1072551z.A04.get(context);
                if (anonymousClass033 != null) {
                    anonymousClass033.A08();
                }
            }
        }
        hz0.A04 = new Configuration(AbstractC165617oR.A0A(context));
        HZ0.A0C(hz0, false, false);
    }

    public void A0L() {
        HZ0 hz0 = (HZ0) this;
        hz0.A0S = true;
        HZ0.A0C(hz0, false, true);
        if (hz0.A0A == null) {
            HZ0.A09(hz0);
        }
        Object obj = hz0.A0l;
        if (obj instanceof Activity) {
            try {
                Activity activity = (Activity) obj;
                try {
                    if (AbstractC41925Jrq.A02(activity.getComponentName(), activity) != null) {
                        JB6 jb6 = hz0.A0E;
                        if (jb6 == null) {
                            hz0.A0V = true;
                        } else if (jb6 instanceof C37355Hod) {
                            C37355Hod c37355Hod = (C37355Hod) jb6;
                            if (!c37355Hod.A0E) {
                                c37355Hod.A05(AbstractC36437HSs.A03(1), 4);
                            }
                        }
                    }
                } catch (PackageManager.NameNotFoundException e) {
                    throw new IllegalArgumentException(e);
                }
            } catch (IllegalArgumentException unused) {
            }
            synchronized (A06) {
                A0H(hz0);
                A05.add(AbstractC93734aB.A1C(hz0));
            }
        }
        hz0.A04 = new Configuration(AbstractC165617oR.A0A(hz0.A0j));
        hz0.A0T = true;
    }

    public void A0M() {
        HZ0 hz0 = (HZ0) this;
        Object obj = hz0.A0l;
        boolean z = obj instanceof Activity;
        if (z) {
            synchronized (A06) {
                A0H(hz0);
            }
        }
        if (hz0.A0Y) {
            hz0.A0A.getDecorView().removeCallbacks(hz0.A0m);
        }
        hz0.A0U = true;
        int i = hz0.A02;
        if (i != -100 && z && ((Activity) obj).isChangingConfigurations()) {
            HZ0.A0n.put(AnonymousClass001.A0Y(obj), Integer.valueOf(i));
        } else {
            HZ0.A0n.remove(AnonymousClass001.A0Y(obj));
        }
        JB6 jb6 = hz0.A0E;
        if (jb6 != null && (jb6 instanceof C37354Hoc)) {
            C37354Hoc c37354Hoc = (C37354Hoc) jb6;
            ((K27) c37354Hoc.A02).A09.removeCallbacks(c37354Hoc.A04);
        }
        AbstractC40908JXl abstractC40908JXl = hz0.A0H;
        if (abstractC40908JXl != null) {
            abstractC40908JXl.A00();
        }
        AbstractC40908JXl abstractC40908JXl2 = hz0.A0G;
        if (abstractC40908JXl2 != null) {
            abstractC40908JXl2.A00();
        }
    }

    public void A0N() {
        HZ0.A08((HZ0) this);
    }

    public void A0O() {
        HZ0 hz0 = (HZ0) this;
        HZ0.A0A(hz0);
        JB6 jb6 = hz0.A0E;
        if (jb6 == null || !(jb6 instanceof C37355Hod)) {
            return;
        }
        ((C37355Hod) jb6).A0J = true;
    }

    public void A0P() {
        HZ0.A0C((HZ0) this, true, false);
    }

    public void A0Q() {
        HZ0 hz0 = (HZ0) this;
        HZ0.A0A(hz0);
        JB6 jb6 = hz0.A0E;
        if (jb6 == null || !(jb6 instanceof C37355Hod)) {
            return;
        }
        C37355Hod c37355Hod = (C37355Hod) jb6;
        c37355Hod.A0J = false;
        JY8 jy8 = c37355Hod.A07;
        if (jy8 != null) {
            jy8.A00();
        }
    }

    public void A0R(int i) {
        HZ0 hz0 = (HZ0) this;
        ViewGroup viewGroupA0H = AbstractC36440HSv.A0H(hz0);
        viewGroupA0H.removeAllViews();
        LayoutInflater.from(hz0.A0j).inflate(i, viewGroupA0H);
        HZa.A00(hz0);
    }

    public void A0S(CharSequence charSequence) {
        InterfaceC44595KzF interfaceC44595KzF;
        HZ0 hz0 = (HZ0) this;
        hz0.A0P = charSequence;
        InterfaceC44409KwD interfaceC44409KwD = hz0.A0N;
        if (interfaceC44409KwD != null) {
            ActionBarOverlayLayout actionBarOverlayLayout = (ActionBarOverlayLayout) interfaceC44409KwD;
            ActionBarOverlayLayout.A01(actionBarOverlayLayout);
            interfaceC44595KzF = actionBarOverlayLayout.A06;
        } else {
            JB6 jb6 = hz0.A0E;
            if (jb6 == null) {
                TextView textView = hz0.A0C;
                if (textView != null) {
                    textView.setText(charSequence);
                    return;
                }
                return;
            }
            interfaceC44595KzF = jb6 instanceof C37355Hod ? ((C37355Hod) jb6).A0B : ((C37354Hoc) jb6).A02;
        }
        interfaceC44595KzF.D6r(charSequence);
    }
}
