package p000X;

import android.content.Context;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.common.callercontext.CallerContextable;
import com.facebook.fbservice.ops.BlueServiceOperationFactory;
import com.facebook.litho.LithoView;
import com.facebook.messaging.model.messages.Message;
import com.facebook.messaging.model.messages.ParticipantInfo;
import com.facebook.messaging.reactions.model.ReactionsSet;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.traffic.knob.InbandTelemetryBweEstimate;
import com.facebook.xapp.messaging.capability.vector.Capabilities;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.common.collect.ImmutableList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.ListIterator;
import redex.C$StoreFenceHelper;

/* loaded from: classes6.dex */
public final class DHY implements CallerContextable {
    public static final CallerContext A0e = CallerContext.A06(DHY.class);
    public static final String __redex_internal_original_name = "CustomReactionsController";
    public int A00;
    public int A01;
    public Context A02;
    public ViewGroup A03;
    public ViewTreeObserver.OnGlobalLayoutListener A04;
    public EnumC52332Tp A05;
    public FbUserSession A06;
    public C475727j A07;
    public C273418w A08;
    public C273418w A09;
    public C273418w A0A;
    public C273418w A0B;
    public LithoView A0C;
    public LithoView A0D;
    public E7X A0E;
    public E9O A0F;
    public C209289xI A0G;
    public Message A0H;
    public CJ3 A0I;
    public C169507w4 A0J;
    public C26991Cmt A0K;
    public C26992Cmu A0L;
    public C165697oZ A0M;
    public C8VR A0N;
    public ReactionsSet A0O;
    public MigColorScheme A0P;
    public Capabilities A0Q;
    public InterfaceC22346Ak7 A0R;
    public BottomSheetBehavior A0S;
    public ImmutableList A0T;
    public Boolean A0U;
    public Integer A0V;
    public String A0W;
    public boolean A0X;
    public boolean A0Y;
    public boolean A0Z;
    public CL1[] A0a;
    public String[] A0b;
    public String[] A0c;
    public boolean[] A0d;

    public static final C25481BxJ A00(LithoView lithoView, C209289xI c209289xI, DHY dhy, int i) {
        ReactionsSet reactionsSet;
        Integer numA0s = null;
        if (dhy.A0I == CJ3.A02) {
            C18170lm c18170lm = C18170lm.A00;
            reactionsSet = new ReactionsSet(c18170lm, c18170lm);
        } else {
            reactionsSet = dhy.A0O;
        }
        C24066BZn c24066BZnA05 = C25481BxJ.A05(lithoView.A0A);
        FbUserSession fbUserSession = dhy.A06;
        c24066BZnA05.A2O(fbUserSession);
        c24066BZnA05.A2Q(dhy.A0P);
        C273418w.A0G(dhy.A09);
        C25481BxJ c25481BxJ = c24066BZnA05.A01;
        c25481BxJ.A0F = true;
        c25481BxJ.A05 = dhy.A0L;
        c25481BxJ.A06 = reactionsSet;
        c25481BxJ.A07 = new DQA(dhy, 0);
        c24066BZnA05.A2P(dhy.A0E);
        ImmutableList immutableList = dhy.A0T;
        C273418w.A0G(dhy.A09);
        CJ3 cj3 = dhy.A0I;
        C24750yX.A0G(cj3, 1);
        c24066BZnA05.A2R(c209289xI.A01(fbUserSession, immutableList, C18N.A0c(), dhy.A02(), C18O.A1W(cj3, CJ3.A03)));
        C25481BxJ c25481BxJ2 = c24066BZnA05.A01;
        c25481BxJ2.A00 = i;
        c25481BxJ2.A04 = dhy.A0F;
        c24066BZnA05.A01.A0C = dhy.A02();
        if (dhy.A0M != null && C18N.A1X(C1CO.A03(), 72343402636715954L)) {
            numA0s = AbstractC22354AkF.A0s();
        }
        c24066BZnA05.A01.A0A = numA0s;
        C25481BxJ c25481BxJA06 = C24066BZn.A06(c24066BZnA05);
        C24750yX.A0C(c25481BxJA06);
        return c25481BxJA06;
    }

    public static final String A01(DHY dhy) {
        ParticipantInfo participantInfo = dhy.A0H.A0L;
        if (participantInfo != null) {
            return participantInfo.A0G.f3830id;
        }
        return null;
    }

    private final HashSet A02() {
        List listA0t;
        C273418w c273418wA00 = C273518x.A00(68618);
        if (this.A05 != EnumC52332Tp.A07) {
            return null;
        }
        C0M4 c0m4 = c273418wA00.A00;
        if (!C18N.A1X(C53222Yx.A00((C53222Yx) c0m4.get()), 36318990783822647L)) {
            return null;
        }
        List listA04 = AbstractC22352AkD.A0y(InbandTelemetryBweEstimate.COMPACT_DEBUG_STR_DELIMITER_LEVEL_1).A04(C18O.A0k(C53222Yx.A00((C53222Yx) c0m4.get()), 36881940737164595L), 0);
        if (listA04.isEmpty()) {
            listA0t = C17700kr.A00;
        } else {
            ListIterator listIteratorA0z = AbstractC93744aC.A0z(listA04);
            while (listIteratorA0z.hasPrevious()) {
                if (C18P.A09(listIteratorA0z) != 0) {
                    listA0t = C18P.A0t(listA04, listIteratorA0z);
                    break;
                }
            }
            listA0t = C17700kr.A00;
        }
        String[] strArrA1b = C18N.A1b(listA0t, 0);
        return new HashSet(AbstractC16250gj.A1H(Arrays.copyOf(strArrA1b, strArrA1b.length)));
    }

    public static final void A03(DHY dhy) {
        LithoView lithoView = dhy.A0C;
        if (lithoView != null) {
            C26u c26uA00 = C26D.A00(lithoView.A0A);
            c26uA00.A2V();
            C24750yX.A0C(lithoView.A0A);
            FbUserSession fbUserSession = dhy.A06;
            DSI dsiA01 = DSI.A01(dhy, 83);
            DSI dsiA012 = DSI.A01(dhy, 84);
            C29Y c29y = C29X.A02;
            Integer num = C0RG.A01;
            C29X c29xA00 = C61672qw.A00(null, num, 0.0f, 1);
            C24413BfO c24413BfO = new C24413BfO();
            c24413BfO.A00 = fbUserSession;
            c24413BfO.A03 = dsiA01;
            c24413BfO.A02 = dsiA012;
            c24413BfO.A01 = c29xA00;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            c26uA00.A2P(c24413BfO);
            FbUserSession fbUserSession2 = dhy.A06;
            MigColorScheme migColorScheme = dhy.A0P;
            String[] strArr = dhy.A0b;
            int i = dhy.A00;
            C26993Cmv c26993Cmv = new C26993Cmv(dhy);
            C29X c29xA0O = AbstractC22361AkM.A0O(null, num, 1);
            AbstractC93764aE.A0j(1, fbUserSession2, strArr, migColorScheme);
            C24634Bix c24634Bix = new C24634Bix();
            c24634Bix.A01 = fbUserSession2;
            c24634Bix.A05 = strArr;
            c24634Bix.A04 = migColorScheme;
            c24634Bix.A03 = c26993Cmv;
            c24634Bix.A00 = i;
            c24634Bix.A02 = c29xA0O;
            lithoView.A11(AbstractC165617oR.A0G(c26uA00, c24634Bix));
        }
    }

    public final void A04(LithoView lithoView, C209289xI c209289xI, int i) {
        boolean zA0Q = C24750yX.A0Q(0, lithoView, c209289xI);
        this.A0D = lithoView;
        this.A0G = c209289xI;
        this.A01 = i;
        ImmutableList immutableListSubList = ((C7z8) AbstractC29061Hl.A06(this.A06, 68482)).A00;
        if (immutableListSubList != null) {
            if (immutableListSubList.size() > 18) {
                immutableListSubList = immutableListSubList.subList(0, 18);
                C24750yX.A0C(immutableListSubList);
            }
            this.A0T = immutableListSubList;
            lithoView.A11(A00(lithoView, c209289xI, this, i));
            return;
        }
        BlueServiceOperationFactory blueServiceOperationFactory = (BlueServiceOperationFactory) C273418w.A0D(this.A08);
        C1EZ c1ezA00 = C1ER.A00(C1EO.A00(C18N.A0G(), this.A06, A0e, blueServiceOperationFactory, C18M.A00(89), 1846670486), zA0Q);
        C24750yX.A0C(c1ezA00);
        B6J b6j = new B6J(lithoView, c209289xI, this, i);
        this.A07 = new C475727j(b6j, c1ezA00);
        C273418w.A0J(this.A0B, b6j, c1ezA00);
    }
}
