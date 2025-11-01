package p000X;

import android.content.Context;
import android.util.LruCache;
import com.meta.metaai.coreux.richresponse.inlineentity.RichResponseCitationInlineEntitySpanHandler;
import com.meta.metaai.coreux.richresponse.inlineentity.RichResponseInlineEntityManagerImpl;
import com.meta.metaai.coreux.richresponse.inlineentity.RichResponseLatexInlineEntitySpanHandler;
import kotlin.jvm.functions.Function0;
import redex.C$StoreFenceHelper;

/* renamed from: X.Keg */
/* loaded from: classes8.dex */
public final class C43394Keg extends C0RQ implements Function0 {
    public final /* synthetic */ int $citationBackgroundColor;
    public final /* synthetic */ int $citationTextColor;
    public final /* synthetic */ int $citationTintColor;
    public final /* synthetic */ int $deepLinkTextColor;
    public final /* synthetic */ int $latexColor;
    public final /* synthetic */ C479229a $this_render;
    public final /* synthetic */ IR3 this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C43394Keg(C479229a c479229a, IR3 ir3, int i, int i2, int i3, int i4, int i5) {
        super(0);
        this.$this_render = c479229a;
        this.this$0 = ir3;
        this.$latexColor = i;
        this.$citationTextColor = i2;
        this.$citationBackgroundColor = i3;
        this.$citationTintColor = i4;
        this.$deepLinkTextColor = i5;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        KLY kly;
        KOP kop;
        C479229a c479229a = this.$this_render;
        EnumC40028Iys enumC40028Iys = this.this$0.A04;
        C24750yX.A0I(c479229a, enumC40028Iys);
        float f = AbstractC41986JtH.A01(c479229a, enumC40028Iys).A00 * AbstractC22358AkJ.A0J(this.$this_render.A06).scaledDensity;
        int i = this.$latexColor;
        RichResponseLatexInlineEntitySpanHandler richResponseLatexInlineEntitySpanHandler = new RichResponseLatexInlineEntitySpanHandler();
        richResponseLatexInlineEntitySpanHandler.A01 = i;
        richResponseLatexInlineEntitySpanHandler.A00 = (int) f;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        Context contextA00 = C41681s6.A00(this.$this_render.A06);
        int i2 = this.$citationTextColor;
        int i3 = this.$citationBackgroundColor;
        int i4 = this.$citationTintColor;
        IR3 ir3 = this.this$0;
        AnonymousClass473 anonymousClass473 = ir3.A00;
        InterfaceC44640Kzz interfaceC44640Kzz = ir3.A02;
        float fA02 = AbstractC42038JuL.A02(this.$this_render, EnumC40030Iyu.A0E);
        Context contextA002 = C41681s6.A00(this.$this_render.A06);
        C24750yX.A0G(contextA002, 1);
        int iA01 = C09670Ly.A01(fA02 * AbstractC36438HSt.A05(contextA002));
        boolean z = this.this$0.A08;
        C479229a c479229a2 = this.$this_render;
        C24750yX.A0G(c479229a2, 0);
        JPD jpd = (JPD) c479229a2.AgU().A0M(JPD.class);
        if (z) {
            if (interfaceC44640Kzz != null) {
                C141626jv c141626jvA00 = AbstractC41826JoJ.A00(IR3.A0A);
                c141626jvA00.A05(jpd);
                kop = new KOP();
                kop.A01 = interfaceC44640Kzz;
                kop.A00 = c141626jvA00;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            } else {
                kop = null;
            }
            C24750yX.A0G(anonymousClass473, 5);
            RichResponseCitationInlineEntitySpanHandler richResponseCitationInlineEntitySpanHandler = new RichResponseCitationInlineEntitySpanHandler();
            richResponseCitationInlineEntitySpanHandler.A04 = contextA00;
            richResponseCitationInlineEntitySpanHandler.A02 = i2;
            richResponseCitationInlineEntitySpanHandler.A00 = i3;
            richResponseCitationInlineEntitySpanHandler.A03 = i4;
            richResponseCitationInlineEntitySpanHandler.A06 = anonymousClass473;
            richResponseCitationInlineEntitySpanHandler.A07 = kop;
            richResponseCitationInlineEntitySpanHandler.A01 = iA01;
            richResponseCitationInlineEntitySpanHandler.A05 = new LruCache(10);
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            kly = richResponseCitationInlineEntitySpanHandler;
        } else {
            kly = new KLY(4);
        }
        Context contextA003 = AbstractC480329m.A00(this.$this_render);
        AnonymousClass473 anonymousClass4732 = this.this$0.A00;
        int i5 = this.$deepLinkTextColor;
        C24750yX.A0G(anonymousClass4732, 2);
        KLZ klz = new KLZ();
        klz.A01 = contextA003;
        klz.A02 = anonymousClass4732;
        klz.A00 = i5;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return new RichResponseInlineEntityManagerImpl(richResponseLatexInlineEntitySpanHandler, kly, klz, 9);
    }
}
