package p000X;

import androidx.compose.foundation.AndroidEdgeEffectOverscrollEffect;
import androidx.compose.foundation.gestures.ScrollableNestedScrollConnection;
import androidx.compose.p002ui.input.nestedscroll.NestedScrollNode;
import com.facebook.presence.note.msys.mutator.MsysNotesMutator;

/* loaded from: classes11.dex */
public final class U0P extends C0M7 {

    /* renamed from: $t */
    public final int f3463$t;
    public int A00;
    public long A01;
    public Object A02;
    public final Object A03;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public U0P(Object obj, InterfaceC09350Kg interfaceC09350Kg, int i) {
        super(interfaceC09350Kg);
        this.f3463$t = i;
        this.A03 = obj;
    }

    public static boolean A00(int i, Object obj) {
        return (obj instanceof U0P) && ((U0P) obj).f3463$t == i;
    }

    @Override // p000X.AbstractC09620Lt
    public final Object invokeSuspend(Object obj) {
        int i = this.f3463$t;
        this.A02 = obj;
        this.A00 |= Integer.MIN_VALUE;
        switch (i) {
            case 0:
                return ((AndroidEdgeEffectOverscrollEffect) this.A03).A9I(this, null, 0L);
            case 1:
                return ((ScrollableNestedScrollConnection) this.A03).CLP(this, 0L, 0L);
            case 2:
                return ((NestedScrollNode) this.A03).CLW(this, 0L);
            default:
                return ((MsysNotesMutator) this.A03).A01(this, 0L);
        }
    }
}
