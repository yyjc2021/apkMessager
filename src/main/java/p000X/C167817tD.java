package p000X;

import com.facebook.xapp.messaging.threadpre.events.events.common.messagelist.MediaMessageOnRendered;

/* renamed from: X.7tD */
/* loaded from: classes5.dex */
public final class C167817tD extends C0RQ implements C08Q {
    public final /* synthetic */ boolean $photoLoadedReportEnabled;
    public final /* synthetic */ C140626hx $this_photoMessageFeature;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C167817tD(C140626hx c140626hx, boolean z) {
        super(4);
        this.$photoLoadedReportEnabled = z;
        this.$this_photoMessageFeature = c140626hx;
    }

    @Override // p000X.C08Q
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
        String str = (String) obj;
        String str2 = (String) obj2;
        boolean zBooleanValue = ((Boolean) obj3).booleanValue();
        String str3 = (String) obj4;
        C24750yX.A0G(str, 0);
        if (this.$photoLoadedReportEnabled) {
            C25W.A01(null, new MediaMessageOnRendered(C18O.A03(this.$this_photoMessageFeature.BIw()), str));
        }
        AbstractC169187vW.A01(this.$this_photoMessageFeature.Adn(), str2, "image", str3, zBooleanValue);
        return C0Es.A00;
    }
}
