package androidx.compose.foundation.gestures;

import androidx.compose.p002ui.input.nestedscroll.NestedScrollDispatcher;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.functions.Function2;
import p000X.AnonymousClass001;
import p000X.C0AX;
import p000X.C0AY;
import p000X.C0Es;
import p000X.C0NU;
import p000X.C58566TSu;
import p000X.InterfaceC09350Kg;

@DebugMetadata(m488c = "androidx.compose.foundation.gestures.ScrollingLogic$onScrollStopped$performFling$1", m489f = "Scrollable.kt", i = {0, 1, 1, 2, 2}, m490l = {765, 768, 771}, m491m = "invokeSuspend", n = {"velocity", "velocity", "available", "velocity", "velocityLeft"}, s = {"J$0", "J$0", "J$1", "J$0", "J$1"})
/* loaded from: classes11.dex */
public final class ScrollingLogic$onScrollStopped$performFling$1 extends C0NU implements Function2 {
    public /* synthetic */ long J$0;
    public long J$1;
    public int label;
    public final /* synthetic */ ScrollingLogic this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ScrollingLogic$onScrollStopped$performFling$1(ScrollingLogic scrollingLogic, InterfaceC09350Kg interfaceC09350Kg) {
        super(2, interfaceC09350Kg);
        this.this$0 = scrollingLogic;
    }

    @Override // p000X.AbstractC09620Lt
    public final InterfaceC09350Kg create(Object obj, InterfaceC09350Kg interfaceC09350Kg) {
        ScrollingLogic$onScrollStopped$performFling$1 scrollingLogic$onScrollStopped$performFling$1 = new ScrollingLogic$onScrollStopped$performFling$1(this.this$0, interfaceC09350Kg);
        scrollingLogic$onScrollStopped$performFling$1.J$0 = ((C58566TSu) obj).A00;
        return scrollingLogic$onScrollStopped$performFling$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((ScrollingLogic$onScrollStopped$performFling$1) create(new C58566TSu(((C58566TSu) obj).A00), (InterfaceC09350Kg) obj2)).invokeSuspend(C0Es.A00);
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0078 A[RETURN] */
    @Override // p000X.AbstractC09620Lt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        long j;
        long jA01;
        long j2;
        C0AY c0ay = C0AY.A02;
        int i = this.label;
        if (i == 0) {
            C0AX.A01(obj);
            j = this.J$0;
            NestedScrollDispatcher nestedScrollDispatcher = this.this$0.A08;
            this.J$0 = j;
            this.label = 1;
            obj = nestedScrollDispatcher.A01(this, j);
            if (obj == c0ay) {
                return c0ay;
            }
        } else {
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        throw AnonymousClass001.A0N();
                    }
                    j2 = this.J$1;
                    j = this.J$0;
                    C0AX.A01(obj);
                    return new C58566TSu(C58566TSu.A01(j, C58566TSu.A01(j2, ((C58566TSu) obj).A00)));
                }
                jA01 = this.J$1;
                j = this.J$0;
                C0AX.A01(obj);
                j2 = ((C58566TSu) obj).A00;
                NestedScrollDispatcher nestedScrollDispatcher2 = this.this$0.A08;
                long jA012 = C58566TSu.A01(jA01, j2);
                this.J$0 = j;
                this.J$1 = j2;
                this.label = 3;
                obj = nestedScrollDispatcher2.A02(this, jA012, j2);
                if (obj == c0ay) {
                    return c0ay;
                }
                return new C58566TSu(C58566TSu.A01(j, C58566TSu.A01(j2, ((C58566TSu) obj).A00)));
            }
            j = this.J$0;
            C0AX.A01(obj);
        }
        jA01 = C58566TSu.A01(j, ((C58566TSu) obj).A00);
        ScrollingLogic scrollingLogic = this.this$0;
        this.J$0 = j;
        this.J$1 = jA01;
        this.label = 2;
        obj = scrollingLogic.AP8(this, jA01);
        if (obj == c0ay) {
            return c0ay;
        }
        j2 = ((C58566TSu) obj).A00;
        NestedScrollDispatcher nestedScrollDispatcher22 = this.this$0.A08;
        long jA0122 = C58566TSu.A01(jA01, j2);
        this.J$0 = j;
        this.J$1 = j2;
        this.label = 3;
        obj = nestedScrollDispatcher22.A02(this, jA0122, j2);
        if (obj == c0ay) {
        }
        return new C58566TSu(C58566TSu.A01(j, C58566TSu.A01(j2, ((C58566TSu) obj).A00)));
    }
}
