package com.facebook.xapp.messaging.threadview.renderer.xma.customtemplate.richresponse.section;

import android.content.Context;
import android.graphics.Bitmap;
import java.util.Iterator;
import java.util.List;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.functions.Function2;
import p000X.AbstractC08010Dg;
import p000X.AbstractC22353AkE;
import p000X.AbstractC40254J6r;
import p000X.AbstractC41987JtI;
import p000X.AnonymousClass001;
import p000X.C0AX;
import p000X.C0AY;
import p000X.C0Es;
import p000X.C0NU;
import p000X.C155057Ma;
import p000X.C22419AlJ;
import p000X.C2JG;
import p000X.C40344JAn;
import p000X.C41681s6;
import p000X.C479229a;
import p000X.C9OO;
import p000X.InterfaceC09350Kg;

@DebugMetadata(m488c = "com.facebook.xapp.messaging.threadview.renderer.xma.customtemplate.richresponse.section.RichResponseRichTextSectionComponent$useInlineEntitiesSpannable$1", m489f = "RichResponseRichTextSectionComponent.kt", i = {0}, m490l = {186}, m491m = "invokeSuspend", n = {"entity"}, s = {"L$5"})
/* renamed from: com.facebook.xapp.messaging.threadview.renderer.xma.customtemplate.richresponse.section.RichResponseRichTextSectionComponent$useInlineEntitiesSpannable$1 */
/* loaded from: classes8.dex */
public final class C0374xfa461fb0 extends C0NU implements Function2 {
    public final /* synthetic */ CharSequence $richText;
    public final /* synthetic */ List $richTextEntities;
    public final /* synthetic */ C2JG $spannableState;
    public final /* synthetic */ C479229a $this_useInlineEntitiesSpannable;
    public Object L$0;
    public Object L$1;
    public Object L$2;
    public Object L$3;
    public Object L$4;
    public Object L$5;
    public int label;
    public final /* synthetic */ C9OO this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0374xfa461fb0(C479229a c479229a, C2JG c2jg, C9OO c9oo, CharSequence charSequence, List list, InterfaceC09350Kg interfaceC09350Kg) {
        super(2, interfaceC09350Kg);
        this.$richTextEntities = list;
        this.$this_useInlineEntitiesSpannable = c479229a;
        this.$spannableState = c2jg;
        this.this$0 = c9oo;
        this.$richText = charSequence;
    }

    @Override // p000X.AbstractC09620Lt
    public final InterfaceC09350Kg create(Object obj, InterfaceC09350Kg interfaceC09350Kg) {
        return new C0374xfa461fb0(this.$this_useInlineEntitiesSpannable, this.$spannableState, this.this$0, this.$richText, this.$richTextEntities, interfaceC09350Kg);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((C0374xfa461fb0) AbstractC22353AkE.A13(obj2, obj, this)).invokeSuspend(C0Es.A00);
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0039  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:20:0x007a -> B:23:0x0080). Please report as a decompilation issue!!! */
    @Override // p000X.AbstractC09620Lt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        C479229a c479229a;
        C2JG c2jg;
        Object obj2;
        Object obj3;
        Iterator it;
        Object objA03 = obj;
        C0AY c0ay = C0AY.A02;
        int i = this.label;
        if (i == 0) {
            C0AX.A01(obj);
            List list = this.$richTextEntities;
            c479229a = this.$this_useInlineEntitiesSpannable;
            c2jg = this.$spannableState;
            obj2 = this.this$0;
            obj3 = this.$richText;
            it = list.iterator();
            while (it.hasNext()) {
            }
            return C0Es.A00;
        }
        if (i != 1) {
            throw AnonymousClass001.A0N();
        }
        Object obj4 = this.L$5;
        it = (Iterator) this.L$4;
        obj3 = this.L$3;
        obj2 = this.L$2;
        c2jg = (C2JG) this.L$1;
        c479229a = (C479229a) this.L$0;
        try {
            C0AX.A01(obj);
        } catch (Exception unused) {
        }
        c2jg.A05(new C22419AlJ(48, obj2, obj4, (Bitmap) objA03, obj3, c479229a));
        while (it.hasNext()) {
            obj4 = (AbstractC40254J6r) it.next();
            if (obj4 instanceof C155057Ma) {
                C40344JAn c40344JAn = ((C155057Ma) obj4).A00;
                if (c40344JAn.A07 != null) {
                    Context contextA00 = C41681s6.A00(c479229a.A06);
                    String strValueOf = String.valueOf(c40344JAn.A00);
                    Long l = c40344JAn.A05;
                    long jLongValue = l != null ? l.longValue() : AbstractC08010Dg.A01.A08();
                    this.L$0 = c479229a;
                    this.L$1 = c2jg;
                    this.L$2 = obj2;
                    this.L$3 = obj3;
                    this.L$4 = it;
                    this.L$5 = obj4;
                    this.label = 1;
                    objA03 = AbstractC41987JtI.A03(contextA00, strValueOf, this, jLongValue);
                    if (objA03 == c0ay) {
                        return c0ay;
                    }
                    c2jg.A05(new C22419AlJ(48, obj2, obj4, (Bitmap) objA03, obj3, c479229a));
                    while (it.hasNext()) {
                    }
                }
            }
        }
        return C0Es.A00;
    }
}
