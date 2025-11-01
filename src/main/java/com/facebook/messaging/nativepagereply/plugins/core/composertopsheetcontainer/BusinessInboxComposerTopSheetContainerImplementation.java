package com.facebook.messaging.nativepagereply.plugins.core.composertopsheetcontainer;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.LithoView;
import com.facebook.messaging.composer.model.ComposerTopSheetOpenParams;
import com.facebook.messaging.nativepagereply.keyboard.topsheet.model.BusinessInboxComposerTopSheetOpenParams;
import com.facebook.messaging.threadview.scheme.interfaces.ThreadViewColorScheme;
import java.util.BitSet;
import p000X.AbstractC22352AkD;
import p000X.AbstractC88894Cm;
import p000X.AbstractC93744aC;
import p000X.BXF;
import p000X.C25464Bx2;
import p000X.DFH;
import p000X.EBB;
import p000X.EnumC45451zD;

/* loaded from: classes6.dex */
public final class BusinessInboxComposerTopSheetContainerImplementation {
    public Context A00;
    public LithoView A01;
    public EBB A02;
    public ThreadViewColorScheme A03;

    public static void A00(FbUserSession fbUserSession, ComposerTopSheetOpenParams composerTopSheetOpenParams, BusinessInboxComposerTopSheetContainerImplementation businessInboxComposerTopSheetContainerImplementation) {
        if (composerTopSheetOpenParams instanceof BusinessInboxComposerTopSheetOpenParams) {
            BusinessInboxComposerTopSheetOpenParams businessInboxComposerTopSheetOpenParams = (BusinessInboxComposerTopSheetOpenParams) composerTopSheetOpenParams;
            BXF bxfA05 = C25464Bx2.A05(AbstractC22352AkD.A0L(businessInboxComposerTopSheetContainerImplementation.A00));
            C25464Bx2 c25464Bx2 = bxfA05.A01;
            c25464Bx2.A03 = fbUserSession;
            BitSet bitSet = bxfA05.A02;
            bitSet.set(0);
            c25464Bx2.A04 = businessInboxComposerTopSheetContainerImplementation.A03.A0E;
            bitSet.set(1);
            c25464Bx2.A02 = DFH.A01(businessInboxComposerTopSheetContainerImplementation, 50);
            AbstractC93744aC.A1D(bxfA05, EnumC45451zD.A04);
            String str = businessInboxComposerTopSheetOpenParams.A02;
            if (str != null) {
                bxfA05.A01.A07 = str;
            }
            String str2 = businessInboxComposerTopSheetOpenParams.A01;
            if (str2 != null) {
                bxfA05.A01.A06 = str2;
            }
            String str3 = businessInboxComposerTopSheetOpenParams.A00;
            if (str3 != null) {
                bxfA05.A01.A05 = str3;
            }
            LithoView lithoView = businessInboxComposerTopSheetContainerImplementation.A01;
            if (lithoView != null) {
                lithoView.setVisibility(0);
                LithoView lithoView2 = businessInboxComposerTopSheetContainerImplementation.A01;
                AbstractC88894Cm.A00(bxfA05.A02, bxfA05.A03);
                bxfA05.A0D();
                lithoView2.A10(bxfA05.A01);
            }
        }
    }
}
