package p000X;

import android.app.Application;
import android.content.Context;
import android.os.UserManager;
import com.google.firebase.FirebaseCommonRegistrar;
import com.google.firebase.components.ComponentDiscoveryService;
import com.google.firebase.components.ComponentRegistrar;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicBoolean;

/* renamed from: X.1Zf */
/* loaded from: classes2.dex */
public final class C32301Zf {
    public final Context A00;
    public final C32291Zb A01;
    public final C32571aG A02;
    public final C33041bD A03;
    public final String A04;
    public static final Object A09 = new Object();
    public static final Executor A0B = new ExecutorC32311Zg();
    public static final Map A0A = new C06A(0);
    public final AtomicBoolean A07 = new AtomicBoolean(false);
    public final AtomicBoolean A08 = new AtomicBoolean();
    public final List A05 = new CopyOnWriteArrayList();
    public final List A06 = new CopyOnWriteArrayList();

    public C32301Zf(Context context, C32291Zb c32291Zb, String str) {
        this.A00 = context;
        C1ZW.A04(str);
        this.A04 = str;
        this.A01 = c32291Zb;
        ArrayList arrayList = new ArrayList();
        Iterator it = C1a4.A00(ComponentDiscoveryService.class, context).iterator();
        while (it.hasNext()) {
            arrayList.add(new C32521aA((String) it.next()));
        }
        Executor executor = A0B;
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        arrayList2.addAll(arrayList);
        arrayList2.add(new C4LU(new FirebaseCommonRegistrar()) { // from class: X.1aC
            public final ComponentRegistrar A00;

            public C32531aC(ComponentRegistrar componentRegistrar) {
                this.A00 = componentRegistrar;
            }

            @Override // p000X.C4LU
            public Object get() {
                return this.A00;
            }
        });
        arrayList3.add(C32541aD.A00(Context.class, context, new Class[0]));
        arrayList3.add(C32541aD.A00(C32301Zf.class, this, new Class[0]));
        arrayList3.add(C32541aD.A00(C32291Zb.class, c32291Zb, new Class[0]));
        this.A02 = new C32571aG(arrayList2, arrayList3, executor);
        this.A03 = new C33041bD(new C62322s2(context, this, 0));
    }

    public static C32301Zf A00() {
        C32301Zf c32301Zf;
        synchronized (A09) {
            c32301Zf = (C32301Zf) A0A.get("[DEFAULT]");
            if (c32301Zf == null) {
                String processName = C3AH.A01;
                if (processName == null) {
                    processName = Application.getProcessName();
                    C3AH.A01 = processName;
                }
                throw C18O.A0X("Default FirebaseApp is not initialized in this process ", processName, ". Make sure to call FirebaseApp.initializeApp(Context) first.");
            }
        }
        return c32301Zf;
    }

    public static void A01(C32301Zf c32301Zf) {
        boolean z = !c32301Zf.A08.get();
        if (z) {
            return;
        }
        C1ZW.A09(z, "FirebaseApp was deleted");
        throw C0RU.createAndThrow();
    }

    public static void A02(C32301Zf c32301Zf) {
        Context context = c32301Zf.A00;
        if (!((UserManager) context.getSystemService(UserManager.class)).isUserUnlocked()) {
            A01(c32301Zf);
            C65862ya.A00(context);
        } else {
            A01(c32301Zf);
            C32571aG c32571aG = c32301Zf.A02;
            A01(c32301Zf);
            c32571aG.A06("[DEFAULT]".equals(c32301Zf.A04));
        }
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof C32301Zf)) {
            return false;
        }
        String str = this.A04;
        C32301Zf c32301Zf = (C32301Zf) obj;
        A01(c32301Zf);
        return str.equals(c32301Zf.A04);
    }

    public int hashCode() {
        return this.A04.hashCode();
    }

    public String toString() {
        C7TJ c7tjA00 = AbstractC94814cG.A00(this);
        c7tjA00.A00(this.A04, "name");
        c7tjA00.A00(this.A01, "options");
        return c7tjA00.toString();
    }
}
