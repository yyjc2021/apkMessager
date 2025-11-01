package p000X;

import android.content.Context;
import androidx.fragment.app.Fragment;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.LithoView;
import com.facebook.messaging.highlightstab.model.HighlightsFeedContent;
import com.facebook.messaging.highlightstab.xsharelibraries.composer.layouts.HighlightsTabComposerMode;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.send.trigger.NavigationTrigger;
import com.facebook.xapp.messaging.capability.vector.Capabilities;
import com.facebook.xapp.messaging.composer.rowselector.event.ActivateRowSelectorPluginEvent;
import redex.C$StoreFenceHelper;

/* renamed from: X.Ctm */
/* loaded from: classes6.dex */
public final class C27373Ctm {
    public final C137236bs A00;
    public final Context A01;
    public final Fragment A02;
    public final FbUserSession A03;
    public final C89744Gn A04;
    public final LithoView A05;
    public final HighlightsFeedContent A06;
    public final DWs A07;
    public final InterfaceC30145EAf A08;
    public final ThreadKey A09;
    public final NavigationTrigger A0A;
    public final C4H5 A0B;
    public final Object A0C;

    public C27373Ctm(Context context, Fragment fragment, FbUserSession fbUserSession, LithoView lithoView, HighlightsFeedContent highlightsFeedContent, DWs dWs, HighlightsTabComposerMode highlightsTabComposerMode, InterfaceC30145EAf interfaceC30145EAf, ThreadKey threadKey, NavigationTrigger navigationTrigger, C137236bs c137236bs, Object obj, String str, String str2) {
        InterfaceC163957lL c147736uj;
        int i;
        InterfaceC30112E8y c71p;
        AbstractC165617oR.A1W(interfaceC30145EAf, 9, fbUserSession);
        this.A01 = context;
        this.A02 = fragment;
        this.A00 = c137236bs;
        this.A05 = lithoView;
        this.A09 = threadKey;
        this.A06 = highlightsFeedContent;
        this.A07 = dWs;
        this.A08 = interfaceC30145EAf;
        this.A03 = fbUserSession;
        this.A0A = navigationTrigger;
        this.A0C = obj;
        C49332Fj c49332FjA0b = AbstractC165607oQ.A0b(new C22370AkW(this, 40));
        this.A04 = c49332FjA0b;
        DXU dxu = new DXU(this);
        this.A0B = dxu;
        C146836tE c146836tEA0p = AbstractC22354AkF.A0p(c137236bs);
        DXF dxf = new DXF();
        dxf.A01 = context;
        dxf.A02 = fragment;
        dxf.A0C = lithoView;
        dxf.A0H = threadKey;
        dxf.A0D = highlightsFeedContent;
        dxf.A0E = dWs;
        dxf.A0B = c49332FjA0b;
        dxf.A0G = interfaceC30145EAf;
        dxf.A0F = highlightsTabComposerMode;
        dxf.A0R = str;
        dxf.A03 = fbUserSession;
        dxf.A0K = dxu;
        dxf.A0I = navigationTrigger;
        dxf.A0S = str2;
        dxf.A0Q = obj;
        dxf.A09 = C273318u.A01(context, 98415);
        C41681s6 c41681s6A0L = AbstractC22352AkD.A0L(context);
        dxf.A0A = c41681s6A0L;
        dxf.A0N = new C146356sR(c41681s6A0L);
        dxf.A0O = AbstractC147176tm.A00(((C146756t5) C273418w.A0D(C273318u.A01(context, 81960))).A00());
        dxf.A04 = C273318u.A01(context, 82801);
        dxf.A07 = C273318u.A00(69006);
        dxf.A08 = AbstractC165607oQ.A0M();
        dxf.A05 = C273518x.A00(83235);
        dxf.A06 = C273318u.A00(83234);
        dxf.A0L = new C146366sS();
        if (threadKey.A15()) {
            c147736uj = new C147496uK();
        } else {
            AbstractC272018e.A05(68970);
            c147736uj = new C147736uj(fbUserSession, context);
        }
        dxf.A0M = c147736uj;
        dxf.A0J = Capabilities.A01.A02(3, 4);
        boolean zA1T = threadKey.A1T();
        if (zA1T && C18N.A1X(AbstractC165617oR.A0Q(dxf.A06), 72342801341228183L)) {
            i = 2132032704;
        } else {
            i = 2132032701;
            if (zA1T) {
                i = 2132032703;
            }
        }
        dxf.A00 = i;
        if (zA1T) {
            HTL htlA0H = AbstractC22355AkG.A0H(152);
            int iA02 = AbstractC22360AkL.A02(context);
            int iOrdinal = highlightsTabComposerMode.ordinal();
            c71p = htlA0H.A1Y(context, fbUserSession, null, null, "MESSENGER_INTERFACE", null, iOrdinal != 1 ? iOrdinal != 2 ? null : "" : "birthday", iA02, false, true);
            C24750yX.A0F(c71p);
        } else {
            c71p = new C71P(fbUserSession, context);
        }
        dxf.A0P = c71p;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c146836tEA0p.A02 = dxf;
        c146836tEA0p.A00(context);
        if (highlightsTabComposerMode == HighlightsTabComposerMode.A02 || highlightsTabComposerMode == HighlightsTabComposerMode.A05) {
            AbstractC167517se.A02(this.A00, ActivateRowSelectorPluginEvent.A03);
        }
    }
}
