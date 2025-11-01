package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.aibot.botpicker.ugcbot.immersive.services.AiBotImmersivePreviewFetchService;
import com.facebook.messaging.aibot.botpicker.ugcbot.immersive.services.AiBotImmersivePreviewFetchService$fetchActivityInfo$1;
import com.facebook.messaging.model.threadkey.ThreadKey;
import java.util.Collection;
import java.util.List;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* renamed from: X.Dlr, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C29029Dlr extends C0NU implements Function2 {

    /* renamed from: $t */
    public final int f1449$t = 1;
    public int A00;
    public Object A01;
    public final long A02;
    public final Object A03;
    public final Object A04;
    public final Object A05;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C29029Dlr(Context context, C27840D9e c27840D9e, ThreadKey threadKey, InterfaceC09350Kg interfaceC09350Kg, long j) {
        super(2, interfaceC09350Kg);
        this.A05 = c27840D9e;
        this.A02 = j;
        this.A03 = context;
        this.A04 = threadKey;
    }

    @Override // p000X.AbstractC09620Lt
    public final InterfaceC09350Kg create(Object obj, InterfaceC09350Kg interfaceC09350Kg) {
        int i = this.f1449$t;
        Object obj2 = this.A05;
        if (i != 0) {
            Context context = (Context) this.A04;
            long j = this.A02;
            return new C29029Dlr(context, (C27305CsL) obj2, (List) this.A01, interfaceC09350Kg, (Function1) this.A03, j);
        }
        long j2 = this.A02;
        C29029Dlr c29029Dlr = new C29029Dlr((Context) this.A03, (C27840D9e) obj2, (ThreadKey) this.A04, interfaceC09350Kg, j2);
        c29029Dlr.A01 = obj;
        return c29029Dlr;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((C29029Dlr) AbstractC22353AkE.A13(obj2, obj, this)).invokeSuspend(C0Es.A00);
    }

    @Override // p000X.AbstractC09620Lt
    public final Object invokeSuspend(Object obj) throws Throwable {
        if (this.f1449$t != 0) {
            C0AY c0ay = C0AY.A02;
            if (this.A00 != 0) {
                C0AX.A01(obj);
            } else {
                C0AX.A01(obj);
                C27305CsL c27305CsL = (C27305CsL) this.A05;
                long j = this.A02;
                this.A00 = 1;
                C0PP c0ppA15 = AbstractC22357AkI.A15(this);
                C22388Ako.A04(((CBO) AbstractC29061Hl.A06(c27305CsL.A00, 99773)).A00(null, j), c0ppA15, 53);
                obj = c0ppA15.A00();
                if (obj == c0ay) {
                    return c0ay;
                }
            }
            ECS ecs = (ECS) obj;
            int iA07 = 0;
            if (ecs != null && C18N.A04(ecs) > 0) {
                iA07 = (int) AbstractC22353AkE.A07(ecs, 0, 1);
            }
            ((Function1) this.A03).invoke(AbstractC12100Xa.A0f(C27305CsL.A00((Context) this.A04, C9YZ.A0B, AbstractC22352AkD.A0k(iA07)), (Collection) this.A01));
            return C0Es.A00;
        }
        C0AY c0ay2 = C0AY.A02;
        if (this.A00 != 0) {
            C0AX.A01(obj);
        } else {
            C0AX.A01(obj);
            InterfaceC17470kT interfaceC17470kT = (InterfaceC17470kT) this.A01;
            C27840D9e c27840D9e = (C27840D9e) this.A05;
            AbstractC22357AkI.A0O(c27840D9e.A03).A0C("graphql_query_start");
            AbstractC22357AkI.A0O(c27840D9e.A03).A0D("graphql_query_start");
            C81093pf c81093pfA0O = AbstractC22357AkI.A0O(c27840D9e.A03);
            String strValueOf = String.valueOf(this.A02);
            c81093pfA0O.A0G("activity_id", strValueOf);
            AiBotImmersivePreviewFetchService aiBotImmersivePreviewFetchService = c27840D9e.A05;
            Context context = (Context) this.A03;
            FbUserSession fbUserSession = c27840D9e.A00;
            ThreadKey threadKey = (ThreadKey) this.A04;
            C24750yX.A0G(context, 0);
            AbstractC93764aE.A0j(1, fbUserSession, threadKey, strValueOf);
            C0G7 c0g7A00 = C0G6.A00(new AiBotImmersivePreviewFetchService$fetchActivityInfo$1(context, fbUserSession, aiBotImmersivePreviewFetchService, threadKey, strValueOf, null, true));
            C22376Akc c22376Akc = new C22376Akc(c27840D9e, interfaceC17470kT, 7);
            this.A00 = 1;
            if (c0g7A00.collect(c22376Akc, this) == c0ay2) {
                return c0ay2;
            }
        }
        return C0Es.A00;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C29029Dlr(Context context, C27305CsL c27305CsL, List list, InterfaceC09350Kg interfaceC09350Kg, Function1 function1, long j) {
        super(2, interfaceC09350Kg);
        this.A05 = c27305CsL;
        this.A04 = context;
        this.A02 = j;
        this.A03 = function1;
        this.A01 = list;
    }
}
