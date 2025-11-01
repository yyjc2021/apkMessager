package p000X;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import androidx.fragment.app.Fragment;

/* renamed from: X.HyX, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C37837HyX extends FDX {
    public C41655JlE A00;
    public C0V8 A01;

    @Override // p000X.C10E
    public boolean A0A(Activity activity, Intent intent, int i) {
        Intent intentA0G = AbstractC36436HSr.A0G(activity, intent, this.A01);
        if (intentA0G == null) {
            return false;
        }
        this.A00.A01(intentA0G);
        activity.startActivityForResult(intentA0G, i);
        return true;
    }

    @Override // p000X.C10E
    public boolean A0B(Context context, Intent intent) {
        Intent intentA0G = AbstractC36436HSr.A0G(context, intent, this.A01);
        if (intentA0G == null) {
            return false;
        }
        this.A00.A01(intentA0G);
        context.startActivity(intentA0G);
        return true;
    }

    @Override // p000X.C10E
    public boolean A0D(Intent intent, Fragment fragment, int i) {
        Intent intentA0G = AbstractC36436HSr.A0G(fragment.getContext(), intent, this.A01);
        if (intentA0G == null) {
            return false;
        }
        this.A00.A01(intentA0G);
        fragment.startActivityForResult(intentA0G, i);
        return true;
    }
}
