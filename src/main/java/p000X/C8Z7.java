package p000X;

import com.facebook.messaging.model.messages.ReactionMetaData;
import dalvik.annotation.optimization.NeverInline;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;

@Deprecated
/* renamed from: X.8Z7 */
/* loaded from: classes5.dex */
public final class C8Z7 {
    public int A00 = 0;
    public ReactionMetaData A01;
    public CopyOnWriteArrayList A02;
    public boolean A03;
    public boolean A04;
    public boolean A05;
    public boolean A06;

    public synchronized void A00() {
        ReactionMetaData reactionMetaData;
        CopyOnWriteArrayList copyOnWriteArrayList = this.A02;
        if (copyOnWriteArrayList != null) {
            Iterator it = copyOnWriteArrayList.iterator();
            while (it.hasNext()) {
                C184078lJ c184078lJ = (C184078lJ) it.next();
                synchronized (c184078lJ) {
                    C181488gO c181488gO = c184078lJ.A01;
                    if (c181488gO != null) {
                        C41681s6 c41681s6 = c184078lJ.A00;
                        C8Z7 c8z7 = c181488gO.A06;
                        synchronized (c8z7) {
                            reactionMetaData = c8z7.A01;
                            c8z7.A01 = null;
                        }
                        if (c41681s6.A02 != null) {
                            c41681s6.A0T(new C52122Sr(new Object[]{reactionMetaData}, 0), "updateState:ReactionsAnimationComponent.onReactionChanged");
                        }
                    }
                }
            }
        }
    }

    public synchronized void A01(int i) {
        this.A00 = i;
    }

    public synchronized void A02(boolean z) {
        this.A06 = z;
    }

    @NeverInline
    public synchronized boolean A03() {
        return this.A06;
    }
}
