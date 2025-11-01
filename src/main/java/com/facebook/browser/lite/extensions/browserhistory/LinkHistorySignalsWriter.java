package com.facebook.browser.lite.extensions.browserhistory;

import android.os.Bundle;
import com.facebook.iabeventlogging.model.IABEvent;
import com.facebook.iabeventlogging.model.IABHistoryEvent;
import com.facebook.privacy.zone.policy.ZonePolicy;
import java.util.LinkedHashSet;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p000X.AbstractC165607oQ;
import p000X.AnonymousClass002;
import p000X.C17980lP;
import p000X.C18O;
import p000X.C24750yX;
import p000X.C48130MuI;
import p000X.C48408N3o;
import p000X.InterfaceC50561OYr;
import p000X.InterfaceC50581Oax;
import p000X.InterfaceC50582Oay;
import p000X.InterfaceC50583Oaz;
import p000X.InterfaceC50584Ob0;
import p000X.LLK;
import p000X.LU7;
import p000X.LVK;
import p000X.MJe;
import p000X.NH4;
import p000X.NOT;
import redex.C$StoreFenceHelper;

/* loaded from: classes9.dex */
public final class LinkHistorySignalsWriter extends NH4 implements InterfaceC50584Ob0, InterfaceC50583Oaz, InterfaceC50582Oay, InterfaceC50581Oax {
    public NOT callbacker;
    public final C17980lP clock;
    public C48130MuI currentNavigationData;
    public final String tabId;

    public LinkHistorySignalsWriter(String str) {
        this.tabId = str;
        this.callbacker = NOT.A00();
        C17980lP c17980lP = C17980lP.A00;
        C24750yX.A0C(c17980lP);
        this.clock = c17980lP;
    }

    private final void addUrl(String str) {
        LinkedHashSet linkedHashSet;
        C48130MuI c48130MuI = this.currentNavigationData;
        if (c48130MuI == null || (linkedHashSet = c48130MuI.A03) == null) {
            return;
        }
        linkedHashSet.add(str);
    }

    private final void createNewEventIfNull() {
        if (this.currentNavigationData == null) {
            Long lA06 = AnonymousClass002.A06();
            LinkedHashSet linkedHashSetA1B = AbstractC165607oQ.A1B();
            C48130MuI c48130MuI = new C48130MuI();
            c48130MuI.A03 = linkedHashSetA1B;
            c48130MuI.A02 = lA06;
            c48130MuI.A01 = null;
            c48130MuI.A00 = null;
            c48130MuI.A04 = false;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            this.currentNavigationData = c48130MuI;
        }
    }

    public static /* synthetic */ void getCallbacker$annotations() {
    }

    private final void logEvent() {
        C48408N3o c48408N3o;
        IABEvent iABEvent;
        C48130MuI c48130MuI = this.currentNavigationData;
        if (c48130MuI != null) {
            String[] strArr = (String[]) c48130MuI.A03.toArray(new String[0]);
            InterfaceC50561OYr interfaceC50561OYr = this.mFragmentController;
            if (interfaceC50561OYr != null && (c48408N3o = ((LLK) interfaceC50561OYr).A0f) != null) {
                Long l = c48130MuI.A02;
                Long l2 = c48130MuI.A01;
                Long l3 = c48130MuI.A00;
                boolean z = c48130MuI.A04;
                String str = this.tabId;
                if (c48408N3o.A0g) {
                    long jA00 = C48408N3o.A00(c48408N3o);
                    IABHistoryEvent iABHistoryEvent = new IABHistoryEvent(MJe.A0D, c48408N3o.A0a, jA00, jA00);
                    iABHistoryEvent.A05 = strArr;
                    iABHistoryEvent.A02 = l;
                    iABHistoryEvent.A01 = l2;
                    iABHistoryEvent.A00 = l3;
                    iABHistoryEvent.A04 = z;
                    iABHistoryEvent.A03 = str;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    iABEvent = iABHistoryEvent;
                } else {
                    iABEvent = IABEvent.A04;
                }
                if (!c48130MuI.A03.isEmpty()) {
                    LLK llk = (LLK) interfaceC50561OYr;
                    Bundle bundle = llk.A0A;
                    ZonePolicy zonePolicy = llk.A0g;
                    if (zonePolicy == null) {
                        zonePolicy = ZonePolicy.A03;
                    }
                    NOT notA00 = NOT.A00();
                    NOT.A01(new LU7(bundle, notA00, iABEvent, zonePolicy), notA00);
                }
            }
            this.currentNavigationData = null;
        }
    }

    private final void setInteractive(long j) {
        C48130MuI c48130MuI = this.currentNavigationData;
        if (c48130MuI == null || c48130MuI.A01 != null) {
            return;
        }
        c48130MuI.A01 = Long.valueOf(j);
    }

    public static /* synthetic */ void setInteractive$default(LinkHistorySignalsWriter linkHistorySignalsWriter, long j, int i, Object obj) {
        if ((i & 1) != 0) {
            j = System.currentTimeMillis();
        }
        linkHistorySignalsWriter.setInteractive(j);
    }

    @Override // p000X.NH4, p000X.OW1
    public void destroy() {
        logEvent();
        super.destroy();
    }

    @Override // p000X.NH4, p000X.InterfaceC50582Oay
    public void doUpdateVisitedHistory(LVK lvk, String str, boolean z) {
        boolean zA0V = C24750yX.A0V(lvk, str);
        C48130MuI c48130MuI = this.currentNavigationData;
        if (c48130MuI == null) {
            Long lA06 = AnonymousClass002.A06();
            LinkedHashSet linkedHashSetA1B = AbstractC165607oQ.A1B();
            c48130MuI = new C48130MuI();
            c48130MuI.A03 = linkedHashSetA1B;
            c48130MuI.A02 = lA06;
            c48130MuI.A01 = null;
            c48130MuI.A00 = null;
            c48130MuI.A04 = zA0V;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            this.currentNavigationData = c48130MuI;
        }
        if (c48130MuI.A04 == zA0V) {
            addUrl(str);
        }
    }

    public final NOT getCallbacker() {
        return this.callbacker;
    }

    @Override // p000X.NH4, p000X.InterfaceC50583Oaz
    public void onDomLoaded(LVK lvk) {
        setInteractive(System.currentTimeMillis());
    }

    @Override // p000X.NH4, p000X.InterfaceC50582Oay
    public void onPageFinished(LVK lvk, String str) {
        C48130MuI c48130MuI = this.currentNavigationData;
        if (c48130MuI == null || c48130MuI.A01 == null) {
            return;
        }
        c48130MuI.A00 = AnonymousClass002.A06();
        logEvent();
    }

    @Override // p000X.NH4, p000X.InterfaceC50583Oaz
    public void onPageInteractive(LVK lvk, long j) {
        setInteractive(j);
    }

    @Override // p000X.NH4, p000X.InterfaceC50582Oay
    public void onPageStart(String str) {
        C24750yX.A0G(str, 0);
        C48130MuI c48130MuI = this.currentNavigationData;
        if (c48130MuI != null && c48130MuI.A01 != null) {
            logEvent();
        }
        createNewEventIfNull();
        addUrl(str);
    }

    @Override // p000X.NH4, p000X.InterfaceC50584Ob0
    public void onPause(boolean z) {
        logEvent();
    }

    @Override // p000X.NH4, p000X.InterfaceC50581Oax
    public void onProgressChanged(int i) {
        if (i == 100) {
            C48130MuI c48130MuI = this.currentNavigationData;
            if (c48130MuI != null) {
                c48130MuI.A00 = AnonymousClass002.A06();
            }
            logEvent();
        }
    }

    public final void setCallbacker(NOT not) {
        C24750yX.A0G(not, 0);
        this.callbacker = not;
    }

    @Override // p000X.NH4, p000X.InterfaceC50582Oay
    public void shouldOverrideUrlLoading(LVK lvk, String str, Boolean bool, Boolean bool2) {
        C24750yX.A0G(str, 1);
        if (C18O.A1Y(bool, false)) {
            return;
        }
        C48130MuI c48130MuI = this.currentNavigationData;
        if (c48130MuI != null && c48130MuI.A01 != null) {
            logEvent();
        }
        createNewEventIfNull();
        if (C18O.A1Y(bool2, true)) {
            addUrl(str);
        }
    }

    public /* synthetic */ LinkHistorySignalsWriter(String str, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : str);
    }

    public LinkHistorySignalsWriter() {
        this(null);
    }
}
