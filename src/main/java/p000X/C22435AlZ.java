package p000X;

import android.content.Context;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LiveData;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.communitymessaging.model.Community;
import com.facebook.messaging.data.communitymessaging.memberlist.model.CommunityMemberListSource;
import com.facebook.messaging.highlightstab.model.HighlightsFeedContent;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import dalvik.annotation.optimization.NeverInline;
import kotlin.jvm.functions.Function1;

/* renamed from: X.AlZ, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C22435AlZ extends C0RQ implements Function1 {

    /* renamed from: $t */
    public final int f908$t;
    public final Object A00;
    public final Object A01;
    public final Object A02;
    public final Object A03;
    public final Object A04;
    public final Object A05;
    public final Object A06;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @NeverInline
    public C22435AlZ(int i, Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, Object obj7) {
        super(1);
        this.f908$t = i;
        this.A06 = obj;
        this.A01 = obj2;
        this.A00 = obj3;
        this.A03 = obj4;
        this.A02 = obj5;
        this.A04 = obj6;
        this.A05 = obj7;
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        CLU cluA00;
        CO2 co2A00;
        switch (this.f908$t) {
            case 0:
                ((G9L) C273418w.A0D(((D3K) this.A06).A01)).A00((Context) this.A01, (C0X0) this.A03, (ThreadSummary) this.A05, C22408Al8.A08(this.A00, this.A04, 26), AnonymousClass001.A1U(obj));
                break;
            case 1:
                C22711AqC c22711AqC = (C22711AqC) this.A04;
                Context context = (Context) this.A00;
                C22710AqA c22710AqAA00 = c22711AqC.A00(context);
                FbUserSession fbUserSession = (FbUserSession) this.A01;
                HighlightsFeedContent highlightsFeedContent = (HighlightsFeedContent) this.A03;
                synchronized (c22710AqAA00) {
                    boolean zA0V = C24750yX.A0V(fbUserSession, highlightsFeedContent);
                    if (!C22710AqA.A0C(highlightsFeedContent) && (cluA00 = AbstractC27691D0a.A00(highlightsFeedContent)) != null && (co2A00 = AbstractC26420CdB.A00(cluA00)) != null) {
                        C22710AqA.A07(c22710AqAA00, C22383Akj.A0B(co2A00, c22710AqAA00, 22), zA0V ? 1 : 0);
                    }
                }
                C22485AmP c22485AmP = (C22485AmP) this.A02;
                c22485AmP.A00(context, highlightsFeedContent, new C28458Db8(context, fbUserSession, (BTN) this.A06, c22485AmP, c22711AqC, highlightsFeedContent, (InterfaceC30145EAf) this.A05));
                break;
            case 2:
            case 3:
            default:
                Iterable iterable = (Iterable) obj;
                C24750yX.A0G(iterable, 0);
                C140626hx c140626hx = (C140626hx) this.A06;
                C7t9 c7t9 = new C7t9(c140626hx.AZ5(), (InterfaceC22181AhA) AbstractC165607oQ.A14(this.A05), (InterfaceC22136AgM) ((C149256xQ) c140626hx.A07).A0H.getValue(), null, false, false);
                AnonymousClass709 anonymousClass709 = AnonymousClass709.A0K;
                FbUserSession fbUserSession2 = (FbUserSession) this.A01;
                return AbstractC12100Xa.A0e(iterable, AbstractC16250gj.A1F(C186848qi.A02(anonymousClass709, new C167957tR(fbUserSession2), new HVK(1, fbUserSession2, this.A02, this.A00, this.A03, c140626hx, this.A04, c7t9))));
            case 4:
                Community community = (Community) obj;
                C24750yX.A0G(community, 0);
                Context context2 = (Context) this.A01;
                ThreadKey threadKey = (ThreadKey) this.A04;
                long jA09 = AbstractC22358AkJ.A09(community);
                LifecycleOwner lifecycleOwner = (LifecycleOwner) this.A03;
                Object obj2 = this.A05;
                FbUserSession fbUserSession3 = (FbUserSession) this.A02;
                C273418w c273418wA00 = C273518x.A00(82556);
                C23116AxS c23116AxSA0N = AbstractC22355AkG.A0H(488).A0N(context2, fbUserSession3, jA09);
                c23116AxSA0N.A03(new BTQ(threadKey, C24750yX.A07(CL8.A03), 4), null, null, CommunityMemberListSource.A0M.value, true);
                DGL.A00(lifecycleOwner, c23116AxSA0N, new C22419AlJ(32, obj2, lifecycleOwner, fbUserSession3, c23116AxSA0N, c273418wA00), 115);
                c23116AxSA0N.A02();
                ((LiveData) this.A00).removeObservers(lifecycleOwner);
                break;
        }
        return C0Es.A00;
    }
}
