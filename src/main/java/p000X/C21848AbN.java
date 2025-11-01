package p000X;

import com.facebook.xapp.messaging.threadpre.events.events.common.messagelist.MediaMessageOnRendered;
import java.lang.ref.WeakReference;
import redex.C$StoreFenceHelper;

/* renamed from: X.AbN */
/* loaded from: classes5.dex */
public final class C21848AbN extends C0RQ implements C08Q {
    public final /* synthetic */ WeakReference $canEnqueueComposerEventWeak;
    public final /* synthetic */ boolean $photoLoadedReportEnabled;
    public final /* synthetic */ C140626hx $this_photoMessageFeature;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C21848AbN(C140626hx c140626hx, WeakReference weakReference, boolean z) {
        super(4);
        this.$photoLoadedReportEnabled = z;
        this.$this_photoMessageFeature = c140626hx;
        this.$canEnqueueComposerEventWeak = weakReference;
    }

    @Override // p000X.C08Q
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
        String str = (String) obj;
        String str2 = (String) obj2;
        boolean zA1U = AnonymousClass001.A1U(obj3);
        String str3 = (String) obj4;
        C24750yX.A0G(str, 0);
        if (this.$photoLoadedReportEnabled) {
            MediaMessageOnRendered mediaMessageOnRendered = new MediaMessageOnRendered(C18O.A03(this.$this_photoMessageFeature.BIw()));
            mediaMessageOnRendered.A00 = str;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            C25W.A01(null, mediaMessageOnRendered);
        }
        WeakReference weakReference = this.$canEnqueueComposerEventWeak;
        C24750yX.A0G(weakReference, 1);
        if (str2 != null && str2.length() != 0) {
            int iHashCode = str2.hashCode();
            C4H5 c4h5 = (C4H5) weakReference.get();
            if (c4h5 != null) {
                C170907yP c170907yP = new C170907yP();
                c170907yP.A01(iHashCode);
                new C186808qe("image", 2).invoke(c170907yP);
                c170907yP.A02 = zA1U;
                new C186808qe(str3, 1).invoke(c170907yP);
                c4h5.ARf(new C72k(c170907yP));
            }
        }
        return C0Es.A00;
    }
}
