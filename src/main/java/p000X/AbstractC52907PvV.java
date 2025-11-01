package p000X;

import android.content.Context;
import android.content.res.Resources;

/* renamed from: X.PvV, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public abstract class AbstractC52907PvV {
    public static final String A00(C52360Ply c52360Ply, int i) {
        C24750yX.A0G(c52360Ply, 0);
        if (i <= 16777215) {
            return String.valueOf(i);
        }
        try {
            Context context = c52360Ply.A00;
            C24750yX.A0F(context);
            String resourceName = context.getResources().getResourceName(i);
            C24750yX.A0F(resourceName);
            return resourceName;
        } catch (Resources.NotFoundException unused) {
            return String.valueOf(i);
        }
    }
}
