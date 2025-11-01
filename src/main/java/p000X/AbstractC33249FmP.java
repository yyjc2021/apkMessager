package p000X;

import android.content.Intent;

/* renamed from: X.FmP, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public abstract class AbstractC33249FmP {
    public static final Pj8 A00(Intent intent) {
        if (intent.getBooleanExtra(AbstractC76793hO.A00(74), false)) {
            return Pj8.A0d;
        }
        if (intent.getBooleanExtra(AbstractC76793hO.A00(36), false)) {
            return Pj8.A0l;
        }
        String stringExtra = intent.getStringExtra("extra_mdotme_source");
        if (C24750yX.areEqual(stringExtra, "messenger_link_handler")) {
            return Pj8.A0s;
        }
        Pj8 pj8 = Pj8.A0m;
        return !C24750yX.areEqual(stringExtra, pj8.mValue) ? Pj8.A0j : pj8;
    }
}
