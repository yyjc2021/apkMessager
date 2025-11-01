package com.facebook.messaging.threadview.plugins.interfaceextensions.pill;

import android.content.res.Resources;
import p000X.C0CS;
import p000X.C183708kg;
import p000X.C24750yX;
import p000X.C272118f;

/* loaded from: classes5.dex */
public abstract class MessagePillsDecoration {
    public static final int A00(Resources resources, int i) {
        C24750yX.A0G(resources, 0);
        int iA03 = C0CS.A03(resources, ((Boolean) ((C183708kg) C272118f.A01(100166)).A00.A00.get()).booleanValue() ^ true ? -20.0f : -21.5f) + i;
        if (iA03 < 0) {
            return -iA03;
        }
        return 0;
    }
}
