package p000X;

import com.facebook.messaging.integrity.frx.model.FeedbackTag;
import com.google.common.collect.ImmutableList;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;

/* loaded from: classes7.dex */
public final class GDJ {
    public final FeedbackTag A00;
    public final ImmutableList A01;

    public GDJ(ImmutableList immutableList) {
        Object next;
        ImmutableList immutableListCopyOf;
        Iterator<E> it = immutableList.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            } else {
                next = it.next();
                if (((FeedbackTag) next).A05) {
                    break;
                }
            }
        }
        FeedbackTag feedbackTag = (FeedbackTag) next;
        this.A00 = feedbackTag;
        if (feedbackTag == null) {
            immutableListCopyOf = null;
        } else {
            ImmutableList immutableList2 = feedbackTag.A00;
            ArrayList arrayListA0y = AbstractC22356AkH.A0y(immutableList2);
            C4GG c4ggA0e = C18N.A0e(immutableList2);
            while (c4ggA0e.hasNext()) {
                FeedbackTag feedbackTag2 = (FeedbackTag) c4ggA0e.next();
                if (feedbackTag2.A05) {
                    arrayListA0y.add(feedbackTag2);
                }
            }
            immutableListCopyOf = ImmutableList.copyOf((Collection) arrayListA0y);
        }
        this.A01 = immutableListCopyOf;
    }

    public final ImmutableList A00() {
        ImmutableList immutableList = this.A01;
        if (immutableList == null) {
            return null;
        }
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        C4GG c4ggA0e = C18N.A0e(immutableList);
        while (c4ggA0e.hasNext()) {
            String str = ((FeedbackTag) c4ggA0e.next()).A02;
            C24750yX.A0C(str);
            arrayListA0t.add(str);
        }
        return ImmutableList.copyOf((Collection) arrayListA0t);
    }

    public final ArrayList A01() {
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        FeedbackTag feedbackTag = this.A00;
        if (feedbackTag != null) {
            String str = feedbackTag.A02;
            C24750yX.A0C(str);
            arrayListA0t.add(str);
        }
        ImmutableList immutableList = this.A01;
        if (immutableList != null) {
            C4GG c4ggA0e = C18N.A0e(immutableList);
            while (c4ggA0e.hasNext()) {
                String str2 = ((FeedbackTag) c4ggA0e.next()).A02;
                C24750yX.A0C(str2);
                arrayListA0t.add(str2);
            }
        }
        return arrayListA0t;
    }

    public final boolean A02() {
        Object next;
        FeedbackTag feedbackTag = this.A00;
        if (feedbackTag != null) {
            if (!feedbackTag.A06) {
                ImmutableList immutableList = feedbackTag.A00;
                C24750yX.A0C(immutableList);
                Iterator<E> it = immutableList.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it.next();
                    if (((FeedbackTag) next).A05) {
                        break;
                    }
                }
                FeedbackTag feedbackTag2 = (FeedbackTag) next;
                if (feedbackTag2 == null || !feedbackTag2.A06) {
                }
            }
            return true;
        }
        return false;
    }
}
