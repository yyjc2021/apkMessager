package com.facebook.quickpromotion;

import com.facebook.quicklog.MarkerEditor;
import com.facebook.quicklog.QuickPerformanceLogger;
import com.facebook.quickpromotion.model.QuickPromotionDefinition;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import p000X.AbstractC105714xv;
import p000X.AbstractC12100Xa;
import p000X.AbstractC165607oQ;
import p000X.AbstractC44811L6q;
import p000X.AbstractC93754aD;
import p000X.AbstractC96434fP;
import p000X.AnonymousClass001;
import p000X.AnonymousClass177;
import p000X.C0M4;
import p000X.C18N;
import p000X.C18O;
import p000X.C24750yX;
import p000X.C273418w;
import p000X.C273518x;
import p000X.C7ZJ;
import p000X.MZ8;

/* loaded from: classes9.dex */
public final class QpClientMetadataAppJob {
    public boolean A00;
    public final C273418w A02 = AbstractC165607oQ.A0L();
    public final C273418w A01 = C273518x.A00(99743);

    public final void A00() {
        if (this.A00) {
            return;
        }
        this.A00 = true;
        C0M4 c0m4 = this.A02.A00;
        C18N.A0W(c0m4).markerStart(716773772);
        QuickPerformanceLogger quickPerformanceLoggerA0W = C18N.A0W(c0m4);
        if (quickPerformanceLoggerA0W.isMarkerOn(716773772)) {
            MarkerEditor markerEditorWithMarker = quickPerformanceLoggerA0W.withMarker(716773772);
            C24750yX.A0F(markerEditorWithMarker);
            ArrayList arrayListA00 = ((C7ZJ) C273418w.A0D(this.A01)).A00();
            ArrayList arrayListA1R = AnonymousClass177.A1R(arrayListA00);
            Iterator it = arrayListA00.iterator();
            while (it.hasNext()) {
                arrayListA1R.add(((QuickPromotionDefinition.ContextualFilter.Type) it.next()).name());
            }
            markerEditorWithMarker.annotate("client_filters", C18O.A1b(arrayListA1R, 0));
            markerEditorWithMarker.annotate("nux_ids", AbstractC44811L6q.A1b(AbstractC12100Xa.A0x(((MZ8) AbstractC93754aD.A0l(16989)).A01()), 0));
            markerEditorWithMarker.markerEditingCompleted();
        }
        C18N.A0W(c0m4).markerEnd(716773772, (short) 2);
        Set set = AbstractC96434fP.A00;
        String strA0X = AnonymousClass001.A0X(this);
        if (!strA0X.equals("BgAudioPlayerService")) {
            throw AnonymousClass001.A0L(strA0X);
        }
        Map map = AbstractC105714xv.A00;
        if (map.containsKey(null)) {
            C18N.A1O(null, false, map);
        }
    }
}
