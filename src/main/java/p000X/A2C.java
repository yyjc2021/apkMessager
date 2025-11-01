package p000X;

import android.graphics.drawable.ColorDrawable;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import androidx.lifecycle.ViewModelKt;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.LithoView;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.common.collect.ImmutableList;
import java.util.BitSet;
import java.util.List;
import java.util.Set;
import kotlin.jvm.functions.Function1;
import redex.C$StoreFenceHelper;

/* loaded from: classes5.dex */
public final class A2C {
    public int A00;
    public ViewGroup A01;
    public ViewTreeObserver.OnGlobalLayoutListener A02;
    public FbUserSession A03;
    public LithoView A04;
    public LithoView A05;
    public C165697oZ A06;
    public InterfaceC22284Aj4 A07;
    public InterfaceC22207Ahi A08;
    public C206569qw A09;
    public C23132Axj A0A;
    public C206589qy A0B;
    public C169537w7 A0C;
    public C146636st A0D;
    public InterfaceC22056Aes A0E;
    public InterfaceC22056Aes A0F;
    public InterfaceC22057Aet A0G;
    public InterfaceC22346Ak7 A0H;
    public C1ZJ A0I;
    public BottomSheetBehavior A0J;
    public List A0K;
    public List A0L;
    public List A0M;
    public List A0N;
    public Set A0O;
    public Function1 A0P;
    public Function1 A0Q;
    public Function1 A0R;
    public boolean A0S;
    public boolean A0T;
    public boolean A0U;
    public boolean A0V;
    public boolean A0W;
    public boolean A0X;
    public boolean A0Y;
    public boolean A0Z;

    public static final void A00(LithoView lithoView, A2C a2c, String str, boolean z) {
        C24750yX.A0G(lithoView, 0);
        a2c.A04 = lithoView;
        if (a2c.A0Z && str.length() == 0) {
            ImmutableList immutableListA00 = a2c.A0U ? null : AbstractC07670Bu.A00(a2c.A0K);
            FbUserSession fbUserSession = a2c.A03;
            if (!C18N.A1X(C1CO.A0B(fbUserSession, 0), 36325549195156067L)) {
                a2c.A0C.A01(fbUserSession, new ALC(lithoView, a2c, immutableListA00));
                return;
            }
            C23132Axj c23132Axj = a2c.A0A;
            boolean z2 = a2c.A0U;
            if (z) {
                AbstractC42681u7.A02(null, null, new C29040Dm2(c23132Axj, immutableListA00, null, 8, z2), ViewModelKt.getViewModelScope(c23132Axj), 3);
                return;
            } else {
                AbstractC42681u7.A02(null, AbstractC43031uk.A03(C0RG.A0C), new C29040Dm2(c23132Axj, immutableListA00, null, 7, z2), ViewModelKt.getViewModelScope(c23132Axj), 2);
                return;
            }
        }
        if (str.length() > 0) {
            FbUserSession fbUserSession2 = a2c.A03;
            if (!C18N.A1X(C1CO.A0B(fbUserSession2, 0), 36325549195156067L)) {
                a2c.A0D.A00(fbUserSession2, new ALE(lithoView, a2c, 1), str, C18170lm.A00);
                return;
            } else {
                C23132Axj c23132Axj2 = a2c.A0A;
                AbstractC42681u7.A02(null, AbstractC43031uk.A03(C0RG.A0C), new C29025Dln(c23132Axj2, str, null, 1, false), ViewModelKt.getViewModelScope(c23132Axj2), 2);
                return;
            }
        }
        ImmutableList immutableListA002 = a2c.A0U ? null : AbstractC07670Bu.A00(a2c.A0K);
        if (!C18N.A1X(C1CO.A0B(a2c.A03, 0), 36325549195156067L)) {
            a2c.A03(lithoView, null, a2c.A0A.A00.A04(immutableListA002, C18N.A0c(), a2c.A0U));
            return;
        }
        C23132Axj c23132Axj3 = a2c.A0A;
        boolean z3 = a2c.A0U;
        if (z) {
            AbstractC42681u7.A02(null, null, new C29040Dm2(c23132Axj3, immutableListA002, null, 6, z3), ViewModelKt.getViewModelScope(c23132Axj3), 3);
        } else {
            AbstractC42681u7.A02(null, AbstractC43031uk.A03(C0RG.A0C), new C29040Dm2(c23132Axj3, immutableListA002, null, 5, z3), ViewModelKt.getViewModelScope(c23132Axj3), 2);
        }
    }

    public static final void A01(A2C a2c) {
        LithoView lithoView = a2c.A05;
        if (lithoView != null) {
            C41681s6 c41681s6 = lithoView.A0A;
            C24750yX.A0C(c41681s6);
            List list = a2c.A0U ? a2c.A0N : a2c.A0K;
            LithoView lithoView2 = a2c.A05;
            if (lithoView2 == null) {
                C24750yX.A0O("customReactionsTrayContainerView");
                throw C0RU.createAndThrow();
            }
            C26u c26uA00 = C26D.A00(c41681s6);
            c26uA00.A2V();
            FbUserSession fbUserSession = a2c.A03;
            Function1 function1 = a2c.A0Q;
            Function1 function12 = a2c.A0R;
            C18Q.A0W(fbUserSession, function1, function12);
            C195579Ke c195579Ke = new C195579Ke();
            c195579Ke.A00 = fbUserSession;
            c195579Ke.A01 = function1;
            c195579Ke.A02 = function12;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            c26uA00.A2P(c195579Ke);
            InterfaceC22207Ahi interfaceC22207Ahi = a2c.A08;
            ImmutableList immutableListA00 = AbstractC07670Bu.A00(list);
            C206579qx c206579qx = new C206579qx(a2c);
            boolean z = a2c.A0X;
            C24750yX.A0G(interfaceC22207Ahi, 2);
            C195939Lo c195939Lo = new C195939Lo();
            c195939Lo.A00 = fbUserSession;
            c195939Lo.A02 = interfaceC22207Ahi;
            c195939Lo.A04 = immutableListA00;
            c195939Lo.A03 = c206579qx;
            c195939Lo.A05 = z;
            c195939Lo.A01 = C273518x.A00(66289);
            lithoView2.A11(AbstractC165617oR.A0G(c26uA00, c195939Lo));
        }
    }

    public final void A02() {
        if ((this.A0Y || !this.A0U) && !C24750yX.areEqual(this.A0K, this.A0M)) {
            this.A0H.DIw(this.A0K);
            this.A0G.CcN(AbstractC12100Xa.A0m(this.A0K));
        }
    }

    public final void A03(LithoView lithoView, C206599qz c206599qz, ImmutableList immutableList) {
        boolean zA0Q = C24750yX.A0Q(0, lithoView, immutableList);
        this.A04 = lithoView;
        Integer num = null;
        C41681s6 c41681s6 = lithoView.A0A;
        C9PA c9pa = new C9PA();
        C9JJ c9jj = new C9JJ(c9pa, c41681s6, 0, 0);
        c9jj.A03 = new String[]{"colorStrategy", "customizeClick", "enableSearch", "fbUserSession", "pickerBackground", "reactionClickListener", "reactionSetList", "searchTrayListener", "selectedEmojis", "shouldShowRecentEmojis"};
        BitSet bitSetA1D = AbstractC93734aB.A1D(10);
        c9jj.A02 = bitSetA1D;
        c9jj.A01 = c9pa;
        c9jj.A00 = c41681s6;
        bitSetA1D.clear();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        FbUserSession fbUserSession = this.A03;
        c9pa.A01 = fbUserSession;
        bitSetA1D.set(3);
        InterfaceC22207Ahi interfaceC22207Ahi = this.A08;
        c9pa.A02 = interfaceC22207Ahi;
        bitSetA1D.set(0);
        c9pa.A08 = this.A0U ? C18170lm.A00 : this.A0O;
        bitSetA1D.set(8);
        c9pa.A09 = this.A0P;
        bitSetA1D.set(zA0Q ? 1 : 0);
        c9pa.A05 = this.A0E;
        bitSetA1D.set(5);
        c9pa.A0C = this.A0Z;
        bitSetA1D.set(9);
        c9pa.A06 = immutableList;
        bitSetA1D.set(6);
        c9pa.A0A = this.A0T;
        bitSetA1D.set(2);
        c9pa.A04 = c206599qz;
        c9jj.A01.A0B = C18N.A1X(C1CO.A0B(fbUserSession, 0), 36325549195221604L);
        c9jj.A01.A00 = new ColorDrawable(interfaceC22207Ahi.B8m(AbstractC93734aB.A0B(lithoView)));
        c9jj.A02.set(4);
        if (this.A06 != null && C18N.A1X(C1CO.A03(), 72343402636715954L) == zA0Q) {
            num = 50;
        }
        C9PA c9pa2 = c9jj.A01;
        c9pa2.A07 = num;
        c9pa2.A03 = this.A09;
        BitSet bitSet = c9jj.A02;
        bitSet.set(7);
        AbstractC88894Cm.A05(bitSet, c9jj.A03, 10);
        c9jj.A0D();
        lithoView.A11(c9jj.A01);
    }
}
