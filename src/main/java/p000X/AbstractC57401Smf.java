package p000X;

import android.graphics.Outline;

/* renamed from: X.Smf, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public abstract class AbstractC57401Smf {
    public static final void A00(Outline outline, UBQ ubq) {
        if (!(ubq instanceof C58657TaU)) {
            throw AnonymousClass001.A0q("Unable to obtain android.graphics.Path");
        }
        outline.setPath(((C58657TaU) ubq).A00);
    }
}
