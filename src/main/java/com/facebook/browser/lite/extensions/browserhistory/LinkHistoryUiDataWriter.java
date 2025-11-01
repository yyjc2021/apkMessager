package com.facebook.browser.lite.extensions.browserhistory;

import android.net.Uri;
import com.facebook.iabeventlogging.model.IABEvent;
import com.facebook.iabeventlogging.model.IABHistoryDataWriterEvent;
import java.lang.ref.WeakReference;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p000X.AbstractC44812L6r;
import p000X.AbstractC93734aB;
import p000X.C17980lP;
import p000X.C24750yX;
import p000X.C46830MRv;
import p000X.C48408N3o;
import p000X.C48706NLt;
import p000X.InterfaceC50561OYr;
import p000X.InterfaceC50581Oax;
import p000X.InterfaceC50582Oay;
import p000X.InterfaceC50583Oaz;
import p000X.InterfaceC50584Ob0;
import p000X.LLK;
import p000X.LVK;
import p000X.MJe;
import p000X.NH4;
import p000X.NOT;
import p000X.NQ1;
import redex.C$StoreFenceHelper;

/* loaded from: classes9.dex */
public final class LinkHistoryUiDataWriter extends NH4 implements InterfaceC50584Ob0, InterfaceC50583Oaz, InterfaceC50582Oay, InterfaceC50581Oax {
    public final NOT callbacker;
    public final C17980lP clock;
    public C46830MRv currentNavigationData;
    public final String tabId;
    public WeakReference weakReference;

    public LinkHistoryUiDataWriter(String str) {
        this.tabId = str;
        this.callbacker = NOT.A00();
        C17980lP c17980lP = C17980lP.A00;
        C24750yX.A0C(c17980lP);
        this.clock = c17980lP;
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x0078 A[PHI: r6
      0x0078: PHI (r6v4 X.OYr) = (r6v1 X.OYr), (r6v1 X.OYr), (r6v5 X.OYr) binds: [B:9:0x0017, B:11:0x001e, B:30:0x0077] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final void writeData() {
        C48408N3o c48408N3o;
        IABEvent iABEvent;
        String str;
        Uri uriA0D;
        C46830MRv c46830MRv = this.currentNavigationData;
        if (c46830MRv != null) {
            String str2 = c46830MRv.A02;
            InterfaceC50561OYr interfaceC50561OYr = this.mFragmentController;
            if (interfaceC50561OYr == null) {
                WeakReference weakReference = this.weakReference;
                if (weakReference != null) {
                    interfaceC50561OYr = (InterfaceC50561OYr) weakReference.get();
                    if (interfaceC50561OYr != null) {
                        iABEvent = null;
                    }
                } else {
                    interfaceC50561OYr = null;
                    iABEvent = null;
                }
            } else if (interfaceC50561OYr != null || (c48408N3o = ((LLK) interfaceC50561OYr).A0f) == null) {
                iABEvent = null;
            } else {
                long j = c46830MRv.A00;
                long jCurrentTimeMillis = System.currentTimeMillis();
                String str3 = c46830MRv.A01;
                String str4 = this.tabId;
                if (c48408N3o.A0g) {
                    long jA00 = C48408N3o.A00(c48408N3o);
                    IABHistoryDataWriterEvent iABHistoryDataWriterEvent = new IABHistoryDataWriterEvent(MJe.A0E, c48408N3o.A0a, jA00, jA00);
                    iABHistoryDataWriterEvent.A04 = str2;
                    iABHistoryDataWriterEvent.A01 = j;
                    iABHistoryDataWriterEvent.A00 = jCurrentTimeMillis;
                    iABHistoryDataWriterEvent.A03 = str3;
                    iABHistoryDataWriterEvent.A02 = str4;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    iABEvent = iABHistoryDataWriterEvent;
                } else {
                    iABEvent = IABEvent.A04;
                }
            }
            boolean zA07 = (str2 == null || (uriA0D = AbstractC44812L6r.A0D(str2)) == null) ? false : NQ1.A07(uriA0D);
            if (iABEvent != null && (str = c46830MRv.A02) != null && str.length() > 0 && !zA07) {
                LLK llk = (LLK) interfaceC50561OYr;
                this.callbacker.A04(llk.A0A, iABEvent, llk.A0g);
            }
            this.currentNavigationData = null;
        }
    }

    @Override // p000X.NH4, p000X.OW1
    public void destroy() {
        this.weakReference = AbstractC93734aB.A1C(this.mFragmentController);
        super.destroy();
    }

    @Override // p000X.NH4, p000X.InterfaceC50582Oay
    public void doUpdateVisitedHistory(LVK lvk, String str, boolean z) {
        C24750yX.A0I(lvk, str);
        C48706NLt c48706NLt = C48706NLt.A08;
        if (c48706NLt != null && c48706NLt.A03() && (str = c48706NLt.A03.A02) == null) {
            str = "";
        }
        C46830MRv c46830MRv = this.currentNavigationData;
        if (c46830MRv != null && !C24750yX.areEqual(c46830MRv.A02, str)) {
            writeData();
        }
        C46830MRv c46830MRv2 = this.currentNavigationData;
        if (c46830MRv2 == null) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            c46830MRv2 = new C46830MRv();
            c46830MRv2.A00 = jCurrentTimeMillis;
            c46830MRv2.A02 = null;
            c46830MRv2.A01 = null;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            this.currentNavigationData = c46830MRv2;
        }
        c46830MRv2.A02 = str;
    }

    public final NOT getCallbacker() {
        return this.callbacker;
    }

    @Override // p000X.NH4, p000X.InterfaceC50584Ob0
    public void onPause(boolean z) {
        writeData();
    }

    @Override // p000X.NH4, p000X.InterfaceC50584Ob0
    public void onSetChromeTitle(String str) {
        C24750yX.A0G(str, 0);
        C46830MRv c46830MRv = this.currentNavigationData;
        if (c46830MRv != null) {
            c46830MRv.A01 = str;
        }
    }

    public /* synthetic */ LinkHistoryUiDataWriter(String str, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : str);
    }

    public LinkHistoryUiDataWriter() {
        this(null);
    }
}
