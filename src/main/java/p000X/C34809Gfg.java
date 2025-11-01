package p000X;

import android.app.Activity;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageItemInfo;
import androidx.fragment.app.Fragment;
import com.facebook.content.SecureContextHelper;
import com.facebook.inject.FbInjector;
import com.google.common.base.Preconditions;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Set;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import redex.C$StoreFenceHelper;

@Deprecated
/* renamed from: X.Gfg */
/* loaded from: classes7.dex */
public final class C34809Gfg implements SecureContextHelper {
    public C10E A00;
    public C10E A01;
    public C10E A02;
    public final String A0B = (String) C272118f.A01(131198);
    public final C0M4 A06 = C271818c.A00(100777);
    public final C0M4 A0A = AbstractC93744aC.A0G();
    public final Set A04 = AbstractC272018e.A0A(313);
    public final Set A05 = AbstractC272018e.A0A(383);
    public final Set A0C = AbstractC272018e.A0B(FbInjector.A00(), 332);
    public final Set A0D = AbstractC272018e.A0A(384);
    public final C0M4 A08 = C271918d.A00(115235);
    public final C0M4 A07 = C271918d.A00(115236);
    public final C0M4 A09 = C271918d.A00(286);
    public final C0M4 A03 = C271818c.A00(147529);

    /* JADX WARN: Multi-variable type inference failed */
    public static Intent A00(Intent intent, C34809Gfg c34809Gfg) {
        String str;
        String str2;
        String str3 = c34809Gfg.A0B;
        GI2 gi2 = (GI2) c34809Gfg.A06.get();
        C0NH c0nhA0I = C18N.A0I(c34809Gfg.A0A);
        if (intent == null) {
            return null;
        }
        ComponentName component = intent.getComponent();
        if (component != null && component.getPackageName().equals(str3)) {
            return intent;
        }
        C08060Dl<PackageItemInfo> c08060DlA00 = GI2.A00(intent, gi2.A00, gi2.A01);
        if (!c08060DlA00.isEmpty()) {
            if (c08060DlA00.size() > 1) {
                for (PackageItemInfo packageItemInfo : c08060DlA00) {
                    if (str3.equals(packageItemInfo.packageName)) {
                    }
                }
                str = GPM.A00;
                str2 = "multiple activities registered";
            } else {
                packageItemInfo = (PackageItemInfo) c08060DlA00.get(0);
            }
            intent.setComponent(new ComponentName(packageItemInfo.packageName, packageItemInfo.name));
            return intent;
        }
        str = GPM.A01;
        str2 = "no activities registered";
        StringBuilder sbA0n = AnonymousClass001.A0n(str2);
        sbA0n.append(" (intent:");
        if (intent.getAction() != null) {
            sbA0n.append(" action=");
            sbA0n.append(intent.getAction());
        }
        if (intent.getComponent() != null) {
            sbA0n.append(" component=");
            sbA0n.append(intent.getComponent());
        }
        c0nhA0I.DBI(str, AnonymousClass001.A0e(")", sbA0n));
        return null;
    }

    private C10A A01(boolean z) {
        Context contextA00 = FbInjector.A00();
        ArrayList arrayListA0v = AnonymousClass001.A0v(this.A0C);
        arrayListA0v.addAll(C28231Dh.A02(contextA00, 382));
        Collections.sort(arrayListA0v, new C36130HFu(this, 0));
        ArrayList arrayListA0u = AnonymousClass001.A0u(arrayListA0v.size() + 1);
        arrayListA0u.addAll(arrayListA0v);
        C10E c10e = (C10E) (z ? this.A07 : this.A08).get();
        C0NH c0nhA0I = C18N.A0I(this.A0A);
        FDY fdy = new FDY();
        fdy.A01 = c10e;
        fdy.A00 = c0nhA0I;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        arrayListA0u.add(fdy);
        GzL gzL = new GzL(this);
        AnonymousClass107 anonymousClass107 = new AnonymousClass107();
        anonymousClass107.A00 = arrayListA0u;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        C24570yA c24570yA = new C24570yA();
        c24570yA.A01 = gzL;
        c24570yA.A00 = anonymousClass107;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        C10A c10a = new C10A();
        c10a.A00 = c24570yA;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c10a;
    }

    @Override // com.facebook.content.SecureContextHelper
    public C10E AT7() {
        C10E c10e = this.A00;
        if (c10e != null) {
            return c10e;
        }
        Set set = this.A0D;
        ArrayList arrayListA0u = AnonymousClass001.A0u(set.size() + 1);
        arrayListA0u.addAll(set);
        arrayListA0u.add(this.A09.get());
        GzK gzK = new GzK(this);
        AnonymousClass107 anonymousClass107 = new AnonymousClass107();
        anonymousClass107.A00 = arrayListA0u;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        final C24570yA c24570yA = new C24570yA();
        c24570yA.A01 = gzK;
        c24570yA.A00 = anonymousClass107;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        FDZ fdz = new FDZ(this, new C10E(c24570yA) { // from class: X.35X
            public final C10E A00;

            {
                this.A00 = c24570yA;
            }

            @Override // p000X.C10E
            public boolean A0A(Activity activity, Intent intent, int i) {
                return this.A00.A0A(activity, intent, i);
            }

            @Override // p000X.C10E
            public boolean A0B(Context context, Intent intent) throws ClassNotFoundException {
                try {
                    final Class<?> cls = Class.forName(intent.getComponent().getClassName());
                    if (InterfaceC89384Ew.class.isAssignableFrom(cls)) {
                        final C41471rj c41471rj = (C41471rj) this.A01.A03.get();
                        if (((C1CI) c41471rj.A03.get()).A0A()) {
                            boolean zA1T = AnonymousClass001.A1T(c41471rj.A00);
                            Object obj = c41471rj.A01;
                            if (zA1T != AnonymousClass001.A1T(obj)) {
                                Preconditions.checkState(false);
                                throw C0RU.createAndThrow();
                            }
                            c41471rj.A00 = cls;
                            if (obj != null) {
                                ((C30041Ly) c41471rj.A04.get()).A02(c41471rj.A01);
                            }
                            c41471rj.A01 = AnonymousClass001.A0S();
                            ((C30041Ly) c41471rj.A04.get()).A03(c41471rj.A01);
                            c41471rj.A02 = ((ScheduledExecutorService) c41471rj.A05.get()).schedule(new Runnable() { // from class: X.3XW
                                public static final String __redex_internal_original_name = "ActivityChoreographerImpl$1";

                                @Override // java.lang.Runnable
                                public void run() {
                                    C41471rj c41471rj2 = c41471rj;
                                    c41471rj2.A02 = null;
                                    c41471rj2.A00(cls);
                                }
                            }, 5L, TimeUnit.SECONDS);
                        }
                    }
                } catch (ClassNotFoundException e) {
                    C18960nH.A0I("DefaultSecureContextHelper", "Unable to track activity launch.", e);
                }
                return this.A00.A0B(context, intent);
            }

            @Override // p000X.C10E
            public boolean A0D(Intent intent, Fragment fragment, int i) {
                return this.A00.A0D(intent, fragment, i);
            }
        });
        this.A00 = fdz;
        C10A c10a = new C10A();
        c10a.A00 = fdz;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A00 = c10a;
        return c10a;
    }

    @Override // com.facebook.content.SecureContextHelper
    public synchronized C10E BlX() {
        C10E c10eA01;
        c10eA01 = this.A01;
        if (c10eA01 == null) {
            c10eA01 = A01(false);
            this.A01 = c10eA01;
        }
        return c10eA01;
    }

    @Override // com.facebook.content.SecureContextHelper
    public synchronized C10E BlY() {
        C10E c10eA01;
        c10eA01 = this.A02;
        if (c10eA01 == null) {
            c10eA01 = A01(true);
            this.A02 = c10eA01;
        }
        return c10eA01;
    }

    @Override // com.facebook.content.SecureContextHelper
    public void startFacebookActivity(Intent intent, Context context) {
        AT7().A0B(context, intent);
    }
}
