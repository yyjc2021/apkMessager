package p000X;

import android.content.res.Resources;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.LithoView;
import com.facebook.messaging.photos.editing.photolayer.PhotoLayer;

/* renamed from: X.IaA */
/* loaded from: classes8.dex */
public final class C38795IaA extends AbstractC42001JtZ {
    public FbUserSession A00;
    public C273418w A01;
    public LithoView A02;
    public C40659JNb A03;
    public PhotoLayer A04;

    @Override // p000X.AbstractC42001JtZ
    public void A0D() {
        super.A0D();
        A0K();
    }

    @Override // p000X.AbstractC42001JtZ
    public void A0J(Object obj) {
        C24750yX.A0G(obj, 0);
        super.A0J(obj);
        if (obj instanceof EnumC39725Itu) {
            if (((EnumC39725Itu) obj).ordinal() != 0) {
                throw C18N.A16();
            }
            A0K();
        } else if ((obj instanceof EnumC39832Ivd) && ((EnumC39832Ivd) obj).ordinal() == 4) {
            this.A02.post(new KSC(this));
        }
    }

    public final void A0K() {
        this.A02.post(new KSD(this));
        PhotoLayer photoLayer = this.A04;
        float f = photoLayer.A02;
        float f2 = photoLayer.A01;
        float f3 = photoLayer.A03;
        float f4 = photoLayer.A00;
        LithoView lithoView = this.A02;
        Resources resourcesA08 = AbstractC165607oQ.A08(lithoView);
        int iA04 = AbstractC81593qX.A04(resourcesA08, f3);
        int iA042 = AbstractC81593qX.A04(resourcesA08, f4);
        AbstractC36438HSt.A0V(lithoView).setMargins(AbstractC81593qX.A04(resourcesA08, f), iA04, AbstractC81593qX.A04(resourcesA08, f2), iA042);
    }
}
