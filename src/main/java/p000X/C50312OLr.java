package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.interstitial.triggers.InterstitialTrigger;
import com.facebook.quickpromotion.tooltip.QPTooltipImpl;
import kotlin.jvm.functions.Function2;

/* renamed from: X.OLr */
/* loaded from: classes9.dex */
public final class C50312OLr extends C0NU implements Function2 {

    /* renamed from: $t */
    public final int f3046$t;
    public int A00;
    public final Object A01;
    public final Object A02;
    public final Object A03;
    public final Object A04;
    public final Object A05;
    public final Object A06;
    public final boolean A07;
    public final boolean A08;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C50312OLr(Context context, FbUserSession fbUserSession, InterstitialTrigger interstitialTrigger, Mp4 mp4, QPTooltipImpl qPTooltipImpl, InterfaceC09350Kg interfaceC09350Kg, C4D0 c4d0, int i, boolean z, boolean z2) {
        super(2, interfaceC09350Kg);
        this.f3046$t = i;
        this.A06 = qPTooltipImpl;
        this.A03 = fbUserSession;
        this.A02 = context;
        this.A04 = c4d0;
        this.A05 = interstitialTrigger;
        this.A01 = mp4;
        this.A08 = z;
        this.A07 = z2;
    }

    @Override // p000X.AbstractC09620Lt
    public final InterfaceC09350Kg create(Object obj, InterfaceC09350Kg interfaceC09350Kg) {
        int i;
        int i2 = this.f3046$t;
        QPTooltipImpl qPTooltipImpl = (QPTooltipImpl) this.A06;
        FbUserSession fbUserSession = (FbUserSession) this.A03;
        Context context = (Context) this.A02;
        C4D0 c4d0 = (C4D0) this.A04;
        InterstitialTrigger interstitialTrigger = (InterstitialTrigger) this.A05;
        Mp4 mp4 = (Mp4) this.A01;
        boolean z = this.A08;
        boolean z2 = this.A07;
        switch (i2) {
            case 0:
                i = 0;
                break;
            case 1:
                i = 1;
                break;
            default:
                i = 2;
                break;
        }
        return new C50312OLr(context, fbUserSession, interstitialTrigger, mp4, qPTooltipImpl, interfaceC09350Kg, c4d0, i, z, z2);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((C50312OLr) AbstractC22353AkE.A13(obj2, obj, this)).invokeSuspend(C0Es.A00);
    }

    @Override // p000X.AbstractC09620Lt
    public final Object invokeSuspend(Object obj) {
        C0AY c0ay = C0AY.A02;
        if (this.A00 != 0) {
            C0AX.A01(obj);
            return obj;
        }
        C0AX.A01(obj);
        QPTooltipImpl qPTooltipImpl = (QPTooltipImpl) this.A06;
        FbUserSession fbUserSession = (FbUserSession) this.A03;
        Context context = (Context) this.A02;
        C4D0 c4d0 = (C4D0) this.A04;
        InterstitialTrigger interstitialTrigger = (InterstitialTrigger) this.A05;
        Mp4 mp4 = (Mp4) this.A01;
        boolean z = this.A08;
        boolean z2 = this.A07;
        this.A00 = 1;
        Object objA00 = qPTooltipImpl.A00(context, fbUserSession, interstitialTrigger, mp4, this, c4d0, z, z2);
        return objA00 == c0ay ? c0ay : objA00;
    }
}
