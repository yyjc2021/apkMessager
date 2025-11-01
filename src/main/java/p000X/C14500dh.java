package p000X;

import android.content.ComponentName;
import android.content.Intent;
import kotlin.jvm.functions.Function1;

/* renamed from: X.0dh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C14500dh extends C0RQ implements Function1 {
    public static final C14500dh A00 = new C14500dh();

    public C14500dh() {
        super(1);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        Intent intent = (Intent) obj;
        if (intent == null || intent.getComponent() == null) {
            return "(null)";
        }
        ComponentName component = intent.getComponent();
        if (component != null) {
            return component.getShortClassName();
        }
        return null;
    }
}
