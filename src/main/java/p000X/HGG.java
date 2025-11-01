package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.google.common.base.Preconditions;
import com.mapbox.mapboxsdk.style.layers.Property;
import java.util.concurrent.Callable;

/* loaded from: classes7.dex */
public final class HGG implements Callable {
    public final /* synthetic */ int A00;
    public final /* synthetic */ int A01;
    public final /* synthetic */ GKS A02;
    public final /* synthetic */ Integer A03;

    public HGG(GKS gks, Integer num, int i, int i2) {
        this.A02 = gks;
        this.A03 = num;
        this.A00 = i;
        this.A01 = i2;
    }

    @Override // java.util.concurrent.Callable
    public /* bridge */ /* synthetic */ Object call() throws Exception {
        GKS gks;
        FXC fxc;
        Integer num;
        int i;
        int i2;
        EnumC1080255i enumC1080255i;
        Integer num2;
        try {
            gks = this.A02;
            fxc = gks.A09;
            num = this.A03;
            i = this.A00;
            i2 = this.A01;
            C1080155h c1080155h = fxc.A02;
            enumC1080255i = EnumC1080255i.A08;
            if (c1080155h.A02(enumC1080255i)) {
                num = C0RG.A00;
            }
            num2 = C0RG.A00;
        } catch (FQK e) {
            gks = this.A02;
            synchronized (gks) {
                gks.A08 = null;
                AbstractC93754aD.A1H((C0NX) gks.A07.get(), AbstractC10760Rg.A1C("Fetch Messenger Kids Error. ", e), e, 17901865);
            }
        }
        if (num != num2 && num != C0RG.A01) {
            throw C18O.A0W("invalid fetch type", 1 - num.intValue() != 0 ? "FORCED_SERVER_FETCH" : "USE_CACHE_IF_NOT_STALE");
        }
        FbUserSession fbUserSession = fxc.A01;
        C64352vo c64352voA00 = C64352vo.A00(56);
        c64352voA00.A09(Property.ICON_TEXT_FIT_HEIGHT, i);
        c64352voA00.A09(Property.ICON_TEXT_FIT_WIDTH, i2);
        c64352voA00.A07("scale", Double.valueOf(1.0d));
        C84793wt c84793wtA00 = C84793wt.A00(c64352voA00);
        if (num == C0RG.A01) {
            c84793wtA00.A0C(604800L);
            c84793wtA00.A0B(604800L);
        }
        C1OB c1obA02 = C1O9.A02(fbUserSession);
        AbstractC93734aB.A1N(c84793wtA00, 335144434347286L);
        Object objA01 = AbstractC100424mS.A01(FQK.class, c1obA02.A03(c84793wtA00));
        if (num == num2) {
            fxc.A02.A03(enumC1080255i, C18N.A0g());
        }
        Preconditions.checkNotNull(objA01);
        C58462jc c58462jc = (C58462jc) ((AbstractC1519679d) objA01).A03;
        synchronized (gks) {
            gks.A05 = c58462jc;
            gks.A00 = C18P.A0D(gks.A06);
            gks.A08 = null;
            gks.A0A = false;
        }
        if (gks.A02()) {
            return gks.A05;
        }
        return null;
    }
}
