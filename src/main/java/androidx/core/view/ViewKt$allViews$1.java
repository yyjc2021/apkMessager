package androidx.core.view;

import android.view.View;
import android.view.ViewGroup;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.functions.Function2;
import p000X.AnonymousClass001;
import p000X.C0AK;
import p000X.C0AX;
import p000X.C0AY;
import p000X.C0Es;
import p000X.C0PY;
import p000X.C0PZ;
import p000X.C0V6;
import p000X.C10280Oz;
import p000X.C10290Pa;
import p000X.InterfaceC09350Kg;

@DebugMetadata(m488c = "androidx.core.view.ViewKt$allViews$1", m489f = "View.kt", i = {0}, m490l = {409, 411}, m491m = "invokeSuspend", n = {"$this$sequence"}, s = {"L$0"})
/* loaded from: classes.dex */
public final class ViewKt$allViews$1 extends C0V6 implements Function2 {
    public final /* synthetic */ View $this_allViews;
    public /* synthetic */ Object L$0;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ViewKt$allViews$1(View view, InterfaceC09350Kg interfaceC09350Kg) {
        super(2, interfaceC09350Kg);
        this.$this_allViews = view;
    }

    @Override // p000X.AbstractC09620Lt
    public final InterfaceC09350Kg create(Object obj, InterfaceC09350Kg interfaceC09350Kg) {
        ViewKt$allViews$1 viewKt$allViews$1 = new ViewKt$allViews$1(this.$this_allViews, interfaceC09350Kg);
        viewKt$allViews$1.L$0 = obj;
        return viewKt$allViews$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((ViewKt$allViews$1) create(obj, (InterfaceC09350Kg) obj2)).invokeSuspend(C0Es.A00);
    }

    @Override // p000X.AbstractC09620Lt
    public final Object invokeSuspend(Object obj) {
        C0PY c0py;
        C0AY c0ay = C0AY.A02;
        int i = this.label;
        if (i == 0) {
            if (obj instanceof C0AK) {
                C0AX.A01(obj);
            }
            c0py = (C0PY) this.L$0;
            View view = this.$this_allViews;
            this.L$0 = c0py;
            this.label = 1;
            if (c0py.A00(view, this) == c0ay) {
                return c0ay;
            }
        } else {
            if (i != 1) {
                if (i != 2) {
                    throw AnonymousClass001.A0N();
                }
                if (obj instanceof C0AK) {
                    C0AX.A01(obj);
                }
                return C0Es.A00;
            }
            c0py = (C0PY) this.L$0;
            if (obj instanceof C0AK) {
                C0AX.A01(obj);
            }
        }
        View view2 = this.$this_allViews;
        if (view2 instanceof ViewGroup) {
            this.L$0 = null;
            this.label = 2;
            C10290Pa c10290Pa = new C10290Pa(new C10280Oz((ViewGroup) view2), C0PZ.A00);
            if (c10290Pa.hasNext()) {
                c0py.A01 = c10290Pa;
                c0py.A00 = 2;
                c0py.A02 = this;
                return c0ay;
            }
        }
        return C0Es.A00;
    }
}
