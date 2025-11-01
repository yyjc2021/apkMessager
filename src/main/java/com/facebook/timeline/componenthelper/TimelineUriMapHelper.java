package com.facebook.timeline.componenthelper;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.inject.FbInjector;
import p000X.AbstractC272018e;
import p000X.AbstractC57752iI;
import p000X.C18N;
import p000X.C18P;
import p000X.C1CO;
import p000X.C24750yX;
import p000X.C4T5;

/* loaded from: classes8.dex */
public final class TimelineUriMapHelper extends C4T5 {
    /* JADX WARN: Removed duplicated region for block: B:37:0x005a  */
    @Override // p000X.C4T5
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Intent A00(Context context, Intent intent) {
        boolean zA0Q = C24750yX.A0Q(0, context, intent);
        int intExtra = intent.getIntExtra("target_fragment", -1);
        String str = ((FbUserSessionImpl) C18P.A0K()).A00;
        if (intExtra != 8) {
            if (intExtra == 42) {
                intent.putExtra("com.facebook.katana.profile.id", str);
            } else if (intExtra == 119) {
            }
            if (C18N.A1X(C1CO.A03(), 72341710422416921L)) {
                intent.setComponent(new ComponentName(FbInjector.A00(), "com.facebook.katana.immersiveactivity.ImmersivePortraitActivity"));
            }
            return intent;
        }
        Bundle extras = intent.getExtras();
        if (extras != null) {
            AbstractC272018e.A05(147506);
            AbstractC57752iI.A00(str, extras.containsKey("com.facebook.katana.profile.id") ? String.valueOf(extras.getLong("com.facebook.katana.profile.id")) : str);
            intent.putExtra("parallel_fetch_started", zA0Q);
        }
        intent.putExtra("inflate_fragment_before_animation", zA0Q);
        intent.putExtra("title_bar_search_button_visible", false);
        intent.putExtra("extra_parent_activity", zA0Q);
        if (C18N.A1X(C1CO.A03(), 72341710422416921L)) {
        }
        return intent;
    }

    @Override // p000X.C4T5
    public boolean A01() {
        return C18P.A1P(82074);
    }
}
