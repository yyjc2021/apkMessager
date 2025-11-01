package p000X;

import android.content.Context;
import android.net.Uri;
import android.view.View;
import com.facebook.messaging.communitymessaging.plugins.ccdeprecation.threadbanner.MessengerCommunitiesCCDeprecationLegacyOrcaThreadBannerImpl;
import com.mapbox.mapboxsdk.style.layers.Property;

/* renamed from: X.NbH, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class ViewOnClickListenerC48804NbH implements View.OnClickListener {

    /* renamed from: $t */
    public final int f2830$t;
    public final long A00;
    public final Object A01;
    public final Object A02;
    public final String A03;

    public ViewOnClickListenerC48804NbH(Object obj, Object obj2, String str, int i, long j) {
        this.f2830$t = i;
        this.A01 = obj;
        this.A02 = obj2;
        this.A03 = str;
        this.A00 = j;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int iA05;
        int i;
        if (this.f2830$t != 0) {
            iA05 = C0DX.A05(-1976157855);
            MessengerCommunitiesCCDeprecationLegacyOrcaThreadBannerImpl messengerCommunitiesCCDeprecationLegacyOrcaThreadBannerImpl = (MessengerCommunitiesCCDeprecationLegacyOrcaThreadBannerImpl) this.A02;
            long j = this.A00;
            ((LC1) this.A01).A00();
            C273418w.A0G(messengerCommunitiesCCDeprecationLegacyOrcaThreadBannerImpl.A03);
            C209749yV.A00(messengerCommunitiesCCDeprecationLegacyOrcaThreadBannerImpl.A02, "THREAD_VIEW", j);
            AbstractC47185Mdt.A00(messengerCommunitiesCCDeprecationLegacyOrcaThreadBannerImpl.A01, this.A03);
            i = -1099298698;
        } else {
            iA05 = C0DX.A05(458321290);
            Context context = (Context) this.A01;
            String str = this.A03;
            long j2 = this.A00;
            C27800D4x c27800D4x = (C27800D4x) AbstractC272018e.A05(83051);
            String strValueOf = String.valueOf(j2);
            String strA00 = AbstractC76793hO.A00(387);
            Uri.Builder builderAppendQueryParameter = new Uri.Builder().scheme("fb-messenger").authority(ECE.A00(146)).appendPath(AbstractC10760Rg.A0Z(AbstractC56223RyW.A00(20), strValueOf)).appendQueryParameter("message_id", str);
            if (!AbstractC18130li.A0Q(strA00)) {
                builderAppendQueryParameter.appendQueryParameter(Property.SYMBOL_Z_ORDER_SOURCE, strA00);
            }
            ((InterfaceC15950gF) C273418w.A0D(c27800D4x.A02)).Bd4(context, ECG.A06(builderAppendQueryParameter));
            i = -692489314;
        }
        C0DX.A0B(i, iA05);
    }
}
