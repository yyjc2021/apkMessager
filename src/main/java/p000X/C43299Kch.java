package p000X;

import android.content.Context;
import android.graphics.Bitmap;
import android.text.SpannableStringBuilder;
import com.meta.metaai.coreux.richresponse.inlineentity.RichResponseCitationInlineEntitySpanHandler;
import com.meta.metaai.coreux.richresponse.inlineentity.RichResponseLatexInlineEntitySpanHandler;

/* renamed from: X.Kch */
/* loaded from: classes8.dex */
public final class C43299Kch extends C0M7 {

    /* renamed from: $t */
    public final int f2492$t;
    public int A00;
    public int A01;
    public int A02;
    public int A03;
    public Object A04;
    public Object A05;
    public Object A06;
    public Object A07;
    public final Object A08;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C43299Kch(Object obj, InterfaceC09350Kg interfaceC09350Kg, int i) {
        super(interfaceC09350Kg);
        this.f2492$t = i;
        this.A08 = obj;
    }

    @Override // p000X.AbstractC09620Lt
    public final Object invokeSuspend(Object obj) {
        C43299Kch c43299Kch;
        int i = this.f2492$t;
        this.A07 = obj;
        if (i == 0) {
            this.A03 |= Integer.MIN_VALUE;
            return ((RichResponseCitationInlineEntitySpanHandler) this.A08).A02(null, null, this, 0, 0, 0);
        }
        int i2 = this.A03 | Integer.MIN_VALUE;
        this.A03 = i2;
        Object obj2 = this.A08;
        if (i == 1) {
            c43299Kch = this;
            this.A03 = i2 - Integer.MIN_VALUE;
        } else {
            c43299Kch = new C43299Kch(obj2, this, 1);
        }
        Object obj3 = c43299Kch.A07;
        int i3 = c43299Kch.A03;
        if (i3 == 0) {
            C0AX.A01(obj3);
            c43299Kch.A04 = obj2;
            c43299Kch.A05 = null;
            c43299Kch.A06 = null;
            c43299Kch.A00 = 0;
            c43299Kch.A01 = 0;
            c43299Kch.A02 = 0;
            c43299Kch.A03 = 1;
            throw AnonymousClass001.A0R("latex");
        }
        if (i3 != 1) {
            throw AnonymousClass001.A0N();
        }
        int i4 = c43299Kch.A02;
        int i5 = c43299Kch.A01;
        int i6 = c43299Kch.A00;
        SpannableStringBuilder spannableStringBuilder = (SpannableStringBuilder) c43299Kch.A06;
        Context context = (Context) c43299Kch.A05;
        RichResponseLatexInlineEntitySpanHandler richResponseLatexInlineEntitySpanHandler = (RichResponseLatexInlineEntitySpanHandler) c43299Kch.A04;
        C0AX.A01(obj3);
        Bitmap bitmap = (Bitmap) obj3;
        if (bitmap != null) {
            spannableStringBuilder.setSpan(new C37184Hk2(context, bitmap, AbstractC22352AkD.A0k(richResponseLatexInlineEntitySpanHandler.A01)), i6, i5, i4);
        }
        return C0Es.A00;
    }
}
