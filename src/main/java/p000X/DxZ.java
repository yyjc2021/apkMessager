package p000X;

import android.content.Context;
import com.facebook.xapp.messaging.composer.gif.event.GifLongPressEvent;
import com.facebook.xapp.messaging.contentsearch.messengerexternalmedia.model.MessengerExternalMediaResource;
import java.util.List;
import kotlin.jvm.functions.Function1;
import redex.C$StoreFenceHelper;

/* loaded from: classes6.dex */
public final class DxZ extends C0RQ implements Function1 {
    public final /* synthetic */ List $gifCategoriesTabs;
    public final /* synthetic */ C1075453g $hasSearchText;
    public final /* synthetic */ int $index;
    public final /* synthetic */ InterfaceC30059E6w $model;
    public final /* synthetic */ int $selectedTab;
    public final /* synthetic */ boolean $supportLongPressPreview;
    public final /* synthetic */ C2H4 $this_Row;
    public final /* synthetic */ C25226Bsd this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DxZ(C2H4 c2h4, C1075453g c1075453g, C25226Bsd c25226Bsd, InterfaceC30059E6w interfaceC30059E6w, List list, int i, int i2, boolean z) {
        super(1);
        this.this$0 = c25226Bsd;
        this.$model = interfaceC30059E6w;
        this.$index = i;
        this.$hasSearchText = c1075453g;
        this.$selectedTab = i2;
        this.$this_Row = c2h4;
        this.$supportLongPressPreview = z;
        this.$gifCategoriesTabs = list;
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        boolean z;
        C25226Bsd c25226Bsd = this.this$0;
        EAP eap = c25226Bsd.A05;
        InterfaceC30059E6w interfaceC30059E6w = this.$model;
        C24750yX.A0K(interfaceC30059E6w, "null cannot be cast to non-null type com.facebook.xapp.messaging.contentsearch.messengerexternalmedia.model.MessengerExternalMediaResource");
        MessengerExternalMediaResource messengerExternalMediaResource = (MessengerExternalMediaResource) interfaceC30059E6w;
        int i = this.$index;
        C1075453g c1075453g = this.$hasSearchText;
        int i2 = this.$selectedTab;
        Context contextA09 = AbstractC22353AkE.A09(this.$this_Row);
        C25226Bsd c25226Bsd2 = this.this$0;
        InterfaceC22548AnS interfaceC22548AnS = c25226Bsd2.A03;
        C0X0 c0x0 = c25226Bsd2.A00;
        boolean z2 = this.$supportLongPressPreview;
        InterfaceC44541KyN interfaceC44541KyN = c25226Bsd2.A04;
        List list = this.$gifCategoriesTabs;
        if (!z2 || eap == null || c0x0 == null || eap.BaG()) {
            z = false;
        } else {
            eap.BdH(contextA09, c0x0, interfaceC22548AnS, interfaceC44541KyN, messengerExternalMediaResource, new C29121DnU(i, i2, 2, c1075453g, list, messengerExternalMediaResource, c25226Bsd));
            COS cosA05 = C25226Bsd.A05(c1075453g, list, i2);
            Function1 function1 = c25226Bsd.A06;
            String str = messengerExternalMediaResource.A04;
            C24750yX.A0C(str);
            C24750yX.A0G(cosA05, 0);
            GifLongPressEvent gifLongPressEvent = new GifLongPressEvent();
            gifLongPressEvent.A00 = cosA05;
            gifLongPressEvent.A01 = str;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            function1.invoke(gifLongPressEvent);
            z = true;
        }
        return Boolean.valueOf(z);
    }
}
