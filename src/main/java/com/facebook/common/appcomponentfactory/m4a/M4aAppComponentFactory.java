package com.facebook.common.appcomponentfactory.m4a;

import android.app.Activity;
import android.app.AppComponentFactory;
import android.app.Application;
import android.app.Service;
import android.content.BroadcastReceiver;
import android.content.ContentProvider;
import android.content.Intent;
import android.content.pm.ApplicationInfo;
import android.os.ConditionVariable;
import android.os.SystemClock;
import com.facebook.base.receiver.AppInitReplayBroadcastReceiver;
import com.facebook.common.appcomponentfactory.doppelganger.DoppelDexStatus;
import com.facebook.common.dextricks.Experiments;
import com.facebook.common.dextricks.MultiDexClassLoaderLight;
import com.facebook.common.dextricks.ReflectionClassLoader;
import com.facebook.katana.app.mainactivity.FbMainActivity;
import com.facebook.perf.background.BackgroundStartupDetector;
import dalvik.system.DelegateLastClassLoader;
import java.util.concurrent.atomic.AtomicBoolean;
import p000X.AbstractC07660Bt;
import p000X.AbstractC08610Ge;
import p000X.AbstractC08670Gk;
import p000X.AbstractC10760Rg;
import p000X.AbstractC14380dV;
import p000X.AbstractC14640dw;
import p000X.AbstractC23920wa;
import p000X.AnonymousClass001;
import p000X.C08600Gd;
import p000X.C08620Gf;
import p000X.C08680Gl;
import p000X.C0RG;
import p000X.C0RJ;
import p000X.C0RU;
import p000X.C0w6;
import p000X.C15940gD;
import p000X.C16320gt;
import p000X.C17E;
import p000X.C18960nH;
import p000X.C24750yX;

/* loaded from: classes.dex */
public final class M4aAppComponentFactory extends AppComponentFactory {
    public static final C15940gD Companion = new C15940gD();
    public static final String REPLAY_BROADCAST_RECEIVER = "com.facebook.base.receiver.AppInitReplayBroadcastReceiver";
    public static Application messengerApp;
    public final String tag = "AppComponentFactory";

    @Override // android.app.AppComponentFactory
    public ContentProvider instantiateProvider(ClassLoader classLoader, String str) throws IllegalAccessException, InstantiationException, ClassNotFoundException {
        C24750yX.A0G(classLoader, 0);
        C24750yX.A0G(str, 1);
        AbstractC14640dw.A00(str, false);
        C18960nH.A0F(this.tag, "Instantiating ContentProvider");
        ContentProvider contentProviderInstantiateProvider = super.instantiateProvider(classLoader, str);
        C24750yX.A0C(contentProviderInstantiateProvider);
        return contentProviderInstantiateProvider;
    }

    static {
        long jUptimeMillis = DoppelDexStatus.A00;
        if (jUptimeMillis <= 0) {
            jUptimeMillis = SystemClock.uptimeMillis();
        }
        C17E.A01 = jUptimeMillis;
    }

    @Override // android.app.AppComponentFactory
    public Activity instantiateActivity(ClassLoader classLoader, String str, Intent intent) throws IllegalAccessException, InstantiationException, ClassNotFoundException {
        Activity activityInstantiateActivity;
        boolean zA0V = C24750yX.A0V(classLoader, str);
        C08600Gd c08600Gd = C08600Gd.A00;
        AtomicBoolean atomicBoolean = AbstractC08670Gk.A01;
        boolean z = atomicBoolean.get();
        C08600Gd c08600Gd2 = C08600Gd.A00;
        C08680Gl c08680GlAF6 = c08600Gd.A04.AF6(intent, classLoader, z);
        c08600Gd2.A0C = c08680GlAF6 != null ? c08680GlAF6.A00 : null;
        if (c08680GlAF6 != null) {
            c08680GlAF6.A00(c08600Gd2.A07);
        }
        AbstractC23920wa.A02(intent, c08600Gd2, C0RG.A00, str);
        BackgroundStartupDetector backgroundStartupDetector = BackgroundStartupDetector.backgroundStartupDetector;
        if (backgroundStartupDetector != null) {
            backgroundStartupDetector.activityCreateInternal(str);
        }
        Application application = messengerApp;
        if (application == null) {
            C24750yX.A0O("messengerApp");
            throw C0RU.createAndThrow();
        }
        long j = C16320gt.A01(application).A2C;
        if (!atomicBoolean.get() && j > 0) {
            C18960nH.A0F(this.tag, AbstractC10760Rg.A0X("Delaying splash screen for ", j, "ms"));
            AbstractC14640dw.A00("DelayingSplashScreen", zA0V);
            AbstractC08670Gk.A00.block(j);
        }
        AbstractC14640dw.A00(atomicBoolean.get() ? str : "FbMainActivity", zA0V);
        C18960nH.A0F(this.tag, "Instantiating Activity");
        if (atomicBoolean.get()) {
            c08600Gd2.A03(intent);
            activityInstantiateActivity = super.instantiateActivity(classLoader, str, intent);
        } else {
            C08620Gf c08620Gf = AbstractC08610Ge.A00;
            int i = c08600Gd2.A00;
            c08600Gd2.A00 = i + 1;
            c08620Gf.Bin(AbstractC10760Rg.A0V("splash", i), str);
            AbstractC07660Bt.A02 = str;
            String canonicalName = FbMainActivity.class.getCanonicalName();
            if (canonicalName == null) {
                throw AnonymousClass001.A0O();
            }
            activityInstantiateActivity = super.instantiateActivity(classLoader, canonicalName, intent);
        }
        C24750yX.A0F(activityInstantiateActivity);
        return activityInstantiateActivity;
    }

    @Override // android.app.AppComponentFactory
    public Application instantiateApplication(ClassLoader classLoader, String str) throws IllegalAccessException, InstantiationException, ClassNotFoundException {
        C24750yX.A0I(classLoader, str);
        AbstractC14640dw.A00(str, false);
        C18960nH.A0F(this.tag, "Instantiating Application");
        Application applicationInstantiateApplication = super.instantiateApplication(classLoader, str);
        messengerApp = applicationInstantiateApplication;
        if (applicationInstantiateApplication != null) {
            return applicationInstantiateApplication;
        }
        C24750yX.A0O("messengerApp");
        throw C0RU.createAndThrow();
    }

    @Override // android.app.AppComponentFactory
    public ClassLoader instantiateClassLoader(ClassLoader classLoader, ApplicationInfo applicationInfo) {
        boolean zA0U = C24750yX.A0U(classLoader, applicationInfo);
        if ((classLoader instanceof DelegateLastClassLoader) && ReflectionClassLoader.install() != null) {
            ClassLoader classLoaderInstantiateClassLoader = super.instantiateClassLoader(classLoader, applicationInfo);
            C24750yX.A0C(classLoaderInstantiateClassLoader);
            return classLoaderInstantiateClassLoader;
        }
        if (C0w6.A05(applicationInfo, Experiments.ENABLE_MDCLL, zA0U)) {
            MultiDexClassLoaderLight.install(applicationInfo, classLoader);
        }
        ClassLoader classLoaderInstantiateClassLoader2 = super.instantiateClassLoader(classLoader, applicationInfo);
        C24750yX.A0C(classLoaderInstantiateClassLoader2);
        return classLoaderInstantiateClassLoader2;
    }

    @Override // android.app.AppComponentFactory
    public BroadcastReceiver instantiateReceiver(ClassLoader classLoader, String str, Intent intent) throws IllegalAccessException, InstantiationException, ClassNotFoundException {
        C24750yX.A0I(classLoader, str);
        ConditionVariable conditionVariable = AbstractC14380dV.A00;
        AbstractC14640dw.A00(conditionVariable.block(-1L) ? str : "AppInitReplayBroadcastReceiver", false);
        C08600Gd c08600Gd = C08600Gd.A00;
        C08680Gl c08680GlAF6 = c08600Gd.A05.AF6(intent, null, false);
        if (c08680GlAF6 != null) {
            c08600Gd.A0C = c08680GlAF6.A00;
            c08680GlAF6.A00(c08600Gd.A07);
        }
        AbstractC23920wa.A01(intent, c08600Gd);
        c08600Gd.A07.Bia("intentFlags", AbstractC23920wa.A00(intent, c08600Gd.A03));
        AbstractC23920wa.A02(intent, c08600Gd, C0RG.A0C, str);
        if (!conditionVariable.block(-1L)) {
            AppInitReplayBroadcastReceiver.A00.push(str);
            str = REPLAY_BROADCAST_RECEIVER;
        }
        C18960nH.A0F(this.tag, "Instantiating BroadcastReceiver");
        BroadcastReceiver broadcastReceiverInstantiateReceiver = super.instantiateReceiver(classLoader, str, intent);
        C24750yX.A0C(broadcastReceiverInstantiateReceiver);
        return broadcastReceiverInstantiateReceiver;
    }

    @Override // android.app.AppComponentFactory
    public Service instantiateService(ClassLoader classLoader, String str, Intent intent) throws IllegalAccessException, InstantiationException, ClassNotFoundException {
        C24750yX.A0I(classLoader, str);
        AbstractC14640dw.A00(str, false);
        if (!C0RJ.A00.block(-1L)) {
            C0RJ.A00();
        }
        C08600Gd c08600Gd = C08600Gd.A00;
        C08680Gl c08680GlAF6 = c08600Gd.A06.AF6(intent, null, false);
        if (c08680GlAF6 != null) {
            c08600Gd.A0C = c08680GlAF6.A00;
            c08680GlAF6.A00(c08600Gd.A07);
        }
        AbstractC23920wa.A01(intent, c08600Gd);
        AbstractC23920wa.A02(intent, c08600Gd, C0RG.A01, str);
        C18960nH.A0F(this.tag, "Instantiating Service");
        Service serviceInstantiateService = super.instantiateService(classLoader, str, intent);
        C24750yX.A0C(serviceInstantiateService);
        return serviceInstantiateService;
    }
}
