package p000X;

import com.facebook.xapp.messaging.composer.gif.event.GifImpressionEvent;
import com.facebook.xapp.messaging.contentsearch.messengerexternalmedia.model.MessengerExternalMediaResource;
import java.util.List;
import kotlin.jvm.functions.Function1;
import redex.C$StoreFenceHelper;

/* renamed from: X.DxV, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C29737DxV extends C0RQ implements Function1 {

    /* renamed from: $t */
    public final int f1545$t;
    public final int A00;
    public final int A01;
    public final Object A02;
    public final Object A03;
    public final Object A04;
    public final Object A05;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C29737DxV(C1075453g c1075453g, C25226Bsd c25226Bsd, InterfaceC30059E6w interfaceC30059E6w, List list, int i, int i2, int i3) {
        super(1);
        this.f1545$t = i3;
        this.A05 = c25226Bsd;
        this.A04 = interfaceC30059E6w;
        this.A00 = i;
        this.A03 = c1075453g;
        this.A01 = i2;
        this.A02 = list;
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        MessengerExternalMediaResource messengerExternalMediaResource;
        int i = this.f1545$t;
        C25226Bsd c25226Bsd = (C25226Bsd) this.A05;
        if (i != 0) {
            InterfaceC30059E6w interfaceC30059E6w = (InterfaceC30059E6w) this.A04;
            int i2 = this.A00;
            C1075453g c1075453g = (C1075453g) this.A03;
            int i3 = this.A01;
            List list = (List) this.A02;
            if ((interfaceC30059E6w instanceof MessengerExternalMediaResource) && (messengerExternalMediaResource = (MessengerExternalMediaResource) interfaceC30059E6w) != null) {
                COS cosA05 = C25226Bsd.A05(c1075453g, list, i3);
                Function1 function1 = c25226Bsd.A06;
                String str = messengerExternalMediaResource.A04;
                C24750yX.A0C(str);
                C24750yX.A0G(cosA05, 2);
                GifImpressionEvent gifImpressionEvent = new GifImpressionEvent();
                gifImpressionEvent.A02 = messengerExternalMediaResource;
                gifImpressionEvent.A00 = i2;
                gifImpressionEvent.A01 = cosA05;
                gifImpressionEvent.A03 = str;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                function1.invoke(gifImpressionEvent);
            }
        } else {
            C25226Bsd.A06((C1075453g) this.A03, c25226Bsd, (InterfaceC30059E6w) this.A04, (List) this.A02, this.A01);
        }
        return C0Es.A00;
    }
}
