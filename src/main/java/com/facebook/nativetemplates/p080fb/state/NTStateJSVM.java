package com.facebook.nativetemplates.p080fb.state;

import android.content.Context;
import android.os.Build;
import com.facebook.java2js.JSContext;
import dalvik.annotation.optimization.NeverInline;
import java.util.concurrent.atomic.AtomicBoolean;
import p000X.AbstractC272018e;
import p000X.AbstractC93734aB;
import p000X.AnonymousClass001;
import p000X.C104284ub;
import p000X.C44825L7h;
import p000X.InterfaceC12750aj;

/* loaded from: classes4.dex */
public final class NTStateJSVM {
    public volatile JSContext A03;
    public final C104284ub A00 = (C104284ub) AbstractC272018e.A05(49419);
    public final InterfaceC12750aj A02 = new C44825L7h(this, 12);
    public final AtomicBoolean A01 = new AtomicBoolean(false);

    @NeverInline
    public NTStateJSVM() {
    }

    public static JSContext A00(Context context, NTStateJSVM nTStateJSVM) {
        if (nTStateJSVM.A03 == null) {
            C104284ub c104284ub = nTStateJSVM.A00;
            int id = (int) Thread.currentThread().getId();
            c104284ub.ASO(101, id);
            JSContext jSContext = JSContext.$redex_init_class;
            String packageName = context.getPackageName();
            StringBuilder sbA0k = AnonymousClass001.A0k();
            sbA0k.append(Build.MODEL);
            sbA0k.append(" - ");
            sbA0k.append(Build.VERSION.RELEASE);
            sbA0k.append(" - API ");
            JSContext jSContext2 = new JSContext("Global", packageName, AbstractC93734aB.A1A(sbA0k, Build.VERSION.SDK_INT), "NT:State", null, null, false, false, 33554432, 67108864, 0L, null);
            c104284ub.ASM(101, id);
            nTStateJSVM.A03 = jSContext2;
        }
        return nTStateJSVM.A03;
    }
}
