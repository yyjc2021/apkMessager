package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.xapp.messaging.capability.vector.Capabilities;
import com.facebook.xapp.messaging.composer.autocomplete.event.SuggestionErrorEvent;
import com.facebook.xapp.messaging.composer.autocomplete.event.SuggestionEvent;
import com.facebook.xapp.messaging.composer.autocomplete.event.SuggestionInputChangeEvent;
import com.facebook.xapp.messaging.composer.autocomplete.event.SuggestionQueryEvent;
import com.facebook.xapp.messaging.composer.autocomplete.event.SuggestionSelectEvent;
import com.facebook.xapp.messaging.composer.event.ComposerEvent;
import com.google.common.base.Preconditions;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import redex.C$StoreFenceHelper;

/* loaded from: classes6.dex */
public final class DZH implements InterfaceC164527mK {
    public HashSet A00;
    public boolean A01;
    public final ThreadKey A02;
    public final InterfaceC30104E8q A03;
    public final C146906tL A04 = new C146906tL();
    public final Map A05;

    public DZH(C27226Cqv c27226Cqv) {
        Map map = c27226Cqv.A02;
        Preconditions.checkNotNull(map);
        this.A05 = map;
        this.A02 = c27226Cqv.A00;
        this.A03 = c27226Cqv.A01;
        this.A00 = null;
    }

    @Override // p000X.InterfaceC164527mK
    public /* bridge */ /* synthetic */ Set Aqu() {
        HashSet hashSet = this.A00;
        if (hashSet != null) {
            return hashSet;
        }
        HashSet hashSetA0y = AnonymousClass001.A0y(new Class[]{SuggestionQueryEvent.class, C74n.class, SuggestionErrorEvent.class, SuggestionEvent.class, SuggestionSelectEvent.class, SuggestionInputChangeEvent.class});
        this.A00 = hashSetA0y;
        return hashSetA0y;
    }

    @Override // p000X.InterfaceC164527mK
    public String BKa() {
        return "AutoCompleteActionLoggerPlugin";
    }

    @Override // p000X.InterfaceC164527mK
    public void BPn(Capabilities capabilities, InterfaceC1518978u interfaceC1518978u, C137236bs c137236bs, ComposerEvent composerEvent) {
        D3Y d3y;
        BTM btm;
        Integer num;
        Integer num2;
        if (composerEvent instanceof SuggestionErrorEvent) {
            SuggestionErrorEvent suggestionErrorEvent = (SuggestionErrorEvent) composerEvent;
            D3Y d3y2 = (D3Y) this.A04.A00;
            C24750yX.A0I(suggestionErrorEvent, d3y2);
            D3Y.A00(null, d3y2, C0RG.A0N, null, suggestionErrorEvent.A00);
            return;
        }
        if (composerEvent instanceof SuggestionEvent) {
            SuggestionEvent suggestionEvent = (SuggestionEvent) composerEvent;
            d3y = (D3Y) this.A04.A00;
            C24750yX.A0I(suggestionEvent, d3y);
            Integer num3 = C0RG.A01;
            btm = suggestionEvent.A00;
            D3Y.A00(btm, d3y, num3, null, null);
            String str = suggestionEvent.A02;
            d3y.A07 = str != null ? AbstractC10760Rg.A0Z(suggestionEvent.A01, str) : null;
        } else {
            if (composerEvent instanceof SuggestionQueryEvent) {
                SuggestionQueryEvent suggestionQueryEvent = (SuggestionQueryEvent) composerEvent;
                D3Y d3y3 = (D3Y) this.A04.A00;
                C24750yX.A0I(suggestionQueryEvent, d3y3);
                D3Y.A00(suggestionQueryEvent.A00, d3y3, C0RG.A00, null, null);
                return;
            }
            if (composerEvent instanceof SuggestionSelectEvent) {
                d3y = (D3Y) this.A04.A00;
                C24750yX.A0I(composerEvent, d3y);
                num = C0RG.A0C;
                num2 = C0RG.A00;
            } else if (composerEvent instanceof SuggestionInputChangeEvent) {
                d3y = (D3Y) this.A04.A00;
                SuggestionInputChangeEvent suggestionInputChangeEvent = (SuggestionInputChangeEvent) composerEvent;
                C24750yX.A0I(d3y, suggestionInputChangeEvent);
                String str2 = suggestionInputChangeEvent.A00;
                C24750yX.A0G(str2, 0);
                D3Y.A01(d3y);
                if (!C24750yX.areEqual(d3y.A07, str2)) {
                    return;
                }
                num = C0RG.A0C;
                num2 = C0RG.A01;
            } else {
                if (!(composerEvent instanceof C74n)) {
                    return;
                }
                d3y = (D3Y) this.A04.A00;
                C24750yX.A0G(d3y, 0);
                d3y.A08 = C18O.A0e();
                d3y.A08 = C18O.A0e();
                btm = null;
                d3y.A07 = null;
            }
            btm = null;
            D3Y.A00(d3y.A03, d3y, num, num2, null);
            d3y.A07 = null;
        }
        d3y.A03 = btm;
    }

    @Override // p000X.InterfaceC164527mK
    public void BU1(Capabilities capabilities, InterfaceC1518978u interfaceC1518978u, C137236bs c137236bs, boolean z) {
        if (this.A01) {
            return;
        }
        InterfaceC30104E8q c148706wT = this.A03;
        ThreadKey threadKey = this.A02;
        Map map = this.A05;
        C146906tL c146906tL = this.A04;
        AbstractC93764aE.A0k(0, c137236bs, map, c146906tL);
        Context context = c137236bs.A00;
        FbUserSession fbUserSessionA0M = AbstractC93754aD.A0M(context);
        if (c148706wT == null) {
            c148706wT = threadKey != null ? new C148706wT(threadKey) : null;
        }
        C24750yX.A0G(fbUserSessionA0M, 1);
        D3Y d3y = new D3Y();
        d3y.A01 = fbUserSessionA0M;
        d3y.A00 = context;
        d3y.A05 = c148706wT;
        d3y.A09 = map;
        d3y.A02 = AbstractC93734aB.A0d();
        String strA0c = AnonymousClass001.A0c("modelId", map);
        if (strA0c == null) {
            strA0c = "";
        }
        d3y.A06 = strA0c;
        d3y.A08 = C18P.A0i();
        d3y.A04 = c148706wT != null ? c148706wT.BIw() : null;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c146906tL.A00 = d3y;
        this.A01 = true;
    }
}
