package p000X;

import android.content.Context;
import android.content.ContextWrapper;
import android.content.res.Resources;

/* renamed from: X.1Yt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C32251Yt extends ContextWrapper {
    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.content.ContextWrapper, android.content.Context
    public Resources getResources() {
        Context baseContext = getBaseContext();
        return !(baseContext instanceof InterfaceC14120d2) ? C18N.A0F(baseContext) : ((InterfaceC14120d2) baseContext).AbI();
    }
}
