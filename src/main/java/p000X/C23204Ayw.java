package p000X;

import android.view.View;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.facebook.xapp.messaging.composer.emoji.event.EmojiLoggingEvent;
import com.google.common.collect.RegularImmutableMap;
import dalvik.annotation.optimization.NeverInline;
import redex.C$StoreFenceHelper;

/* renamed from: X.Ayw, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C23204Ayw extends AbstractC89334Eq {

    /* renamed from: $t */
    public final int f1048$t;
    public final Object A00;
    public final Object A01;
    public final Object A02;

    @NeverInline
    public C23204Ayw(int i, Object obj, Object obj2, Object obj3) {
        this.f1048$t = i;
        this.A02 = obj3;
        this.A00 = obj2;
        this.A01 = obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000X.AbstractC89334Eq
    public void A06(RecyclerView recyclerView, int i) {
        AbstractC882949k abstractC882949k;
        C4H5 c4h5;
        EmojiLoggingEvent emojiLoggingEventA00;
        Object parent;
        if (this.f1048$t != 0) {
            C24750yX.A0G(recyclerView, 0);
            C24859Bma c24859Bma = (C24859Bma) this.A02;
            c24859Bma.A06.A06(recyclerView, i);
            RecyclerView recyclerViewA00 = ((C120855mo) this.A00).A00();
            float height = ((recyclerViewA00 == null || (parent = recyclerViewA00.getParent()) == null) ? 0 : ((View) parent).getHeight()) * 0.1f;
            AbstractC882949k abstractC882949k2 = recyclerViewA00 != null ? recyclerViewA00.A0K : null;
            C24750yX.A0K(abstractC882949k2, "null cannot be cast to non-null type androidx.recyclerview.widget.LinearLayoutManager");
            LinearLayoutManager linearLayoutManager = (LinearLayoutManager) abstractC882949k2;
            int iA1r = linearLayoutManager.A1r();
            int iA1t = linearLayoutManager.A1t();
            int i2 = (iA1r + iA1t) / 2;
            if (iA1r <= iA1t) {
                while (true) {
                    if (linearLayoutManager.A17(iA1r) != null && r1.getTop() <= height && r1.getBottom() >= height) {
                        i2 = iA1r;
                        break;
                    } else if (iA1r == iA1t) {
                        break;
                    } else {
                        iA1r++;
                    }
                }
            }
            if (i2 < 0) {
                i2 = 0;
            }
            if (i == 0) {
                AbstractC22353AkE.A1N((C2JG) this.A01, i2);
                return;
            }
            if (i != 1) {
                return;
            }
            C4H5 c4h52 = c24859Bma.A0B;
            C155027Lx c155027Lx = new C155027Lx();
            c155027Lx.A00 = i2;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            emojiLoggingEventA00 = c155027Lx;
            c4h5 = c4h52;
        } else {
            C24750yX.A0G(recyclerView, 0);
            Bs8 bs8 = (Bs8) this.A02;
            bs8.A03.A06(recyclerView, i);
            if (i == 0) {
                RecyclerView recyclerViewA002 = ((C120855mo) this.A00).A00();
                if (recyclerViewA002 == null || (abstractC882949k = recyclerViewA002.A0K) == null) {
                    return;
                }
                C2JG c2jg = (C2JG) this.A01;
                if (abstractC882949k instanceof LinearLayoutManager) {
                    int iA1r2 = ((LinearLayoutManager) abstractC882949k).A1r();
                    Integer numValueOf = Integer.valueOf(iA1r2);
                    if (iA1r2 == -1 || numValueOf == null) {
                        return;
                    }
                    if (iA1r2 < 0) {
                        iA1r2 = 0;
                    }
                    AbstractC22353AkE.A1N(c2jg, iA1r2);
                    return;
                }
                return;
            }
            if (i != 1) {
                return;
            }
            C4H5 c4h53 = bs8.A07;
            emojiLoggingEventA00 = C7VI.A00(COO.A03, RegularImmutableMap.A03);
            c4h5 = c4h53;
        }
        c4h5.ARf(emojiLoggingEventA00);
    }
}
