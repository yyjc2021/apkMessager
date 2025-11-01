package com.facebook.messaging.communitymessaging.plugins.takedowns.threadsnippet;

import android.content.Context;
import com.facebook.messaging.model.threads.ThreadSummary;
import p000X.AbstractC52392Tx;
import p000X.C18N;
import p000X.C24750yX;
import p000X.C2TG;
import p000X.C2TH;
import p000X.C2Z3;
import p000X.InterfaceC89574Fu;

/* loaded from: classes2.dex */
public final class TakedownThreadSnippetImplementation {
    public final Context A00;

    public TakedownThreadSnippetImplementation(Context context) {
        C24750yX.A0G(context, 1);
        this.A00 = context;
    }

    /* JADX WARN: Type inference failed for: r0v4, types: [X.2Z3] */
    public final C2Z3 A00(ThreadSummary threadSummary) {
        C24750yX.A0G(threadSummary, 0);
        Object obj = C2TG.A00.get(threadSummary.A1T);
        if (!AbstractC52392Tx.A02(threadSummary)) {
            if (!C2TH.A04(threadSummary)) {
                return null;
            }
            if (obj != C2TG.A05 && obj != C2TG.A03) {
                return null;
            }
        }
        final String strA0t = C18N.A0t(this.A00, 2132033879);
        return new InterfaceC89574Fu(strA0t) { // from class: X.2Z3
            public final String A00;

            {
                this.A00 = strA0t;
            }

            public boolean equals(Object obj2) {
                return (obj2 instanceof C2Z3) && C24750yX.areEqual(this.A00, ((C2Z3) obj2).A00);
            }

            @Override // p000X.InterfaceC89574Fu
            public /* bridge */ /* synthetic */ CharSequence getText() {
                return this.A00;
            }

            public int hashCode() {
                return this.A00.hashCode();
            }

            public String toString() {
                return AbstractC10760Rg.A0a("TakedownThreadSnippet(text=", this.A00, ')');
            }
        };
    }
}
