package com.facebook.messaging.powerupsavatar.plugins.common.textbubble;

import com.facebook.auth.usersession.FbUserSession;
import p000X.AbstractC93754aD;
import p000X.C1290065y;
import p000X.C181488gO;
import p000X.C195379Jk;
import p000X.C195499Jw;
import p000X.C195509Jx;
import p000X.C1H4;
import p000X.C272118f;
import p000X.C273418w;
import p000X.C6X6;
import p000X.C8YO;
import p000X.C9KN;
import p000X.EnumC113145Sj;
import redex.C$StoreFenceHelper;

/* loaded from: classes5.dex */
public abstract class AvatarPowerUpTextBubble {
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0036  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x004f  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x006a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final C1H4 A00(FbUserSession fbUserSession, C1290065y c1290065y, C181488gO c181488gO) {
        C195379Jk c195379Jk;
        AbstractC93754aD.A1L(fbUserSession, c181488gO);
        C8YO c8yo = (C8YO) C272118f.A01(68071);
        String strA00 = C8YO.A00(c181488gO);
        EnumC113145Sj enumC113145SjA00 = c181488gO.A03.A0B().A00();
        if (enumC113145SjA00 == EnumC113145Sj.A08) {
            C273418w.A0G(c8yo.A00);
            if (C6X6.A00()) {
                C195499Jw c195499Jw = new C195499Jw();
                c195499Jw.A00 = fbUserSession;
                c195499Jw.A01 = c1290065y;
                c195379Jk = c195499Jw;
            } else if (enumC113145SjA00 == EnumC113145Sj.A0A) {
                C273418w.A0G(c8yo.A00);
                if (C6X6.A00()) {
                    C195509Jx c195509Jx = new C195509Jx();
                    c195509Jx.A00 = fbUserSession;
                    c195509Jx.A01 = c1290065y;
                    c195379Jk = c195509Jx;
                } else if (enumC113145SjA00 == EnumC113145Sj.A07) {
                    C273418w.A0G(c8yo.A00);
                    if (C6X6.A00()) {
                        C9KN c9kn = new C9KN();
                        c9kn.A00 = fbUserSession;
                        c9kn.A01 = c1290065y;
                        c9kn.A02 = strA00;
                        c195379Jk = c9kn;
                    } else {
                        if (enumC113145SjA00 != EnumC113145Sj.A09) {
                            return null;
                        }
                        C273418w.A0G(c8yo.A00);
                        if (!C6X6.A00()) {
                            return null;
                        }
                        C195379Jk c195379Jk2 = new C195379Jk();
                        c195379Jk2.A00 = c1290065y;
                        c195379Jk = c195379Jk2;
                    }
                }
            }
        }
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c195379Jk;
    }
}
