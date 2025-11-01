package com.facebook.messaging.powerups.plugins.fire.bubble;

import com.facebook.messaging.model.messages.Message;
import p000X.C1290065y;
import p000X.C181488gO;
import p000X.C195369Jj;
import p000X.C24750yX;
import p000X.C272118f;
import p000X.C8YL;
import redex.C$StoreFenceHelper;

/* loaded from: classes5.dex */
public abstract class FirePowerUpTextBubble {
    public static final C195369Jj A00(C1290065y c1290065y, C181488gO c181488gO) {
        C24750yX.A0G(c181488gO, 2);
        C272118f.A01(68075);
        Message message = c181488gO.A03;
        C24750yX.A0B(message);
        if (!C8YL.A00(message)) {
            return null;
        }
        C195369Jj c195369Jj = new C195369Jj();
        c195369Jj.A00 = c1290065y;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c195369Jj;
    }
}
