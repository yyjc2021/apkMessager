package p000X;

import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageItemInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.os.Bundle;
import com.google.firebase.iid.FirebaseInstanceId;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.Executor;

/* renamed from: X.1if, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C36961if {
    public C37411jT A00;
    public Boolean A01;
    public final InterfaceC876746h A02;
    public final boolean A03;
    public final /* synthetic */ FirebaseInstanceId A04;

    /* JADX WARN: Type inference failed for: r4v1, types: [X.1jT, java.lang.Object] */
    public C36961if(InterfaceC876746h interfaceC876746h, FirebaseInstanceId firebaseInstanceId) throws ClassNotFoundException {
        boolean z;
        Boolean boolValueOf;
        PackageManager packageManager;
        ApplicationInfo applicationInfo;
        Bundle bundle;
        this.A04 = firebaseInstanceId;
        this.A02 = interfaceC876746h;
        try {
            Class.forName("com.google.firebase.messaging.FirebaseMessaging");
        } catch (ClassNotFoundException unused) {
            C32301Zf c32301Zf = firebaseInstanceId.A02;
            C32301Zf.A01(c32301Zf);
            Context context = c32301Zf.A00;
            Intent intentA08 = AnonymousClass001.A08(AbstractC76793hO.A00(24));
            intentA08.setPackage(context.getPackageName());
            ResolveInfo resolveInfoResolveService = context.getPackageManager().resolveService(intentA08, 0);
            z = (resolveInfoResolveService == null || resolveInfoResolveService.serviceInfo == null) ? false : true;
        }
        this.A03 = z;
        C32301Zf c32301Zf2 = this.A04.A02;
        C32301Zf.A01(c32301Zf2);
        Context context2 = c32301Zf2.A00;
        SharedPreferences sharedPreferences = context2.getSharedPreferences("com.google.firebase.messaging", 0);
        if (sharedPreferences.contains("auto_init")) {
            boolValueOf = Boolean.valueOf(sharedPreferences.getBoolean("auto_init", false));
        } else {
            try {
                packageManager = context2.getPackageManager();
            } catch (PackageManager.NameNotFoundException unused2) {
            }
            boolValueOf = (packageManager == null || (applicationInfo = packageManager.getApplicationInfo(context2.getPackageName(), 128)) == null || (bundle = ((PackageItemInfo) applicationInfo).metaData) == null || !bundle.containsKey("firebase_messaging_auto_init_enabled")) ? null : Boolean.valueOf(((PackageItemInfo) applicationInfo).metaData.getBoolean("firebase_messaging_auto_init_enabled"));
        }
        this.A01 = boolValueOf;
        if (boolValueOf == null && z) {
            ?? r4 = new Object(this) { // from class: X.1jT
                public final C36961if A00;

                {
                    this.A00 = this;
                }
            };
            this.A00 = r4;
            C32591aI c32591aI = (C32591aI) interfaceC876746h;
            Executor executor = c32591aI.A02;
            synchronized (c32591aI) {
                Map map = c32591aI.A01;
                if (!map.containsKey(AbstractC37451jX.class)) {
                    map.put(AbstractC37451jX.class, new ConcurrentHashMap());
                }
                ((ConcurrentHashMap) map.get(AbstractC37451jX.class)).put(r4, executor);
            }
        }
    }

    public final synchronized boolean A00() {
        boolean z;
        Boolean bool = this.A01;
        if (bool != null) {
            return bool.booleanValue();
        }
        if (this.A03) {
            C32301Zf c32301Zf = this.A04.A02;
            C32301Zf.A01(c32301Zf);
            C37491jb c37491jb = (C37491jb) c32301Zf.A03.get();
            synchronized (c37491jb) {
                z = c37491jb.A00;
            }
            if (z) {
                return true;
            }
        }
        return false;
    }
}
