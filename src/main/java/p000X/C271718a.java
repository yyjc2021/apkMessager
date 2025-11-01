package p000X;

import android.app.Activity;
import android.app.Service;
import android.content.Context;
import com.facebook.inject.FbInjector;

/* renamed from: X.18a, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C271718a extends AnonymousClass477 implements InterfaceC76673fl {
    public Boolean A00;
    public final Context A01;

    public C271718a(Context context, FbInjector fbInjector) {
        super(fbInjector);
        this.A00 = null;
        this.A01 = context;
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0017  */
    @Override // p000X.AnonymousClass477, p000X.InterfaceC76673fl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean AI8() {
        Boolean boolValueOf = this.A00;
        if (boolValueOf == null) {
            Context context = this.A01;
            if (AnonymousClass039.A00(context, Activity.class) == null) {
                boolean z = AnonymousClass039.A00(context, Service.class) != null;
                boolValueOf = Boolean.valueOf(z);
                this.A00 = boolValueOf;
            }
        }
        return !boolValueOf.booleanValue();
    }

    @Override // p000X.InterfaceC90134Il
    public /* bridge */ /* synthetic */ C272318h ARv() {
        C272318h c272318hAtA = AtA();
        c272318hAtA.A00.add(this);
        return c272318hAtA;
    }

    @Override // p000X.InterfaceC90134Il
    public void ASm(Object obj) {
        ((C272318h) obj).A01();
    }

    @Override // p000X.InterfaceC76673fl
    public Context At9() {
        return this.A01;
    }
}
